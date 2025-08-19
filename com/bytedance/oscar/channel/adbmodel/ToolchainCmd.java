package com.bytedance.oscar.channel.adbmodel;

/* loaded from: classes50.dex */
public final class ToolchainCmd {
    public int id;
    public int index;
    public String type = "";
    public String cmd = "";
    public CmdData data = new CmdData();
    public String cid = "";

    public final String getCid() {
        return this.cid;
    }

    public final String getCmd() {
        return this.cmd;
    }

    public final CmdData getData() {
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

    public final void setData(CmdData cmdData) {
        this.data = cmdData;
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
