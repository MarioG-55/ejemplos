import os
import discord
import requests

client = discord.Client()
@client.event
async def on_ready():
    print('Am Redi')
    await MayorChecking()



async def MayorChecking():
  URLMayor = "https://api.hypixel.net/resources/skyblock/election"
  while(True):
    MayorResponse = requests.get(URLMayor)
    MayorData = MayorResponse.json()
    mayorChannel= await client.fetch_channel(1022108347299811328)
    message = await mayorChannel.fetch_message(1022172214260420738)
    await message.edit(content="Editado")

    


try:
  client.run("")
except:
  os.system("kill 1")
  print("RESETTING")