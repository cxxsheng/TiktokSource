package com.bytedance.oscar.channel.model;

/* loaded from: classes14.dex */
public final class ServerCmd {
    public int id;
    public int index;
    public String type = "";
    public String cmd = "";
    public ServerCmdData data = new ServerCmdData();
    public String cid = "";

    public final String getCid() {
        return this.cid;
    }

    public final String getCmd() {
        return this.cmd;
    }

    public final ServerCmdData getData() {
        return this.data;
    }

    public final int getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getType() {
        return this.type;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setCmd(String str) {
        this.cmd = str;
    }

    public final void setData(ServerCmdData serverCmdData) {
        this.data = serverCmdData;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
