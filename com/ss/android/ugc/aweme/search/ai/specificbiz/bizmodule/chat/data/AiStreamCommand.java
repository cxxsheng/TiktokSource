package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import X.C1205890hNQ;
import X.C2061107va;
import X.C898510Z6o;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryAppendInfo;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

/* loaded from: classes20.dex */
public final class AiStreamCommand {

    @SerializedName("append_query_info")
    public AiQueryAppendInfo appendQueryInfo;
    public AiStreamCommandArgs args;
    public String cmd;

    @SerializedName("container_info")
    public C898510Z6o containerInfo;
    public transient Integer dataToken;
    public JsonObject display;
    public transient C1205890hNQ displayMsg;
    public transient String displayStr;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C2061107va extra;

    @SerializedName("intention_contains_canvas")
    public Boolean intentionContainsCanvas;

    @SerializedName("server_log")
    public Map<String, String> serverLog;

    @SerializedName("tab_config")
    public SwitchButtonTabConfig tabConfig;

    @SerializedName("voice_cmd")
    public String voiceCMD;

    public final AiQueryAppendInfo getAppendQueryInfo() {
        return this.appendQueryInfo;
    }

    public final AiStreamCommandArgs getArgs() {
        return this.args;
    }

    public final String getCmd() {
        return this.cmd;
    }

    public final C898510Z6o getContainerInfo() {
        return this.containerInfo;
    }

    public final Integer getDataToken() {
        return this.dataToken;
    }

    public final JsonObject getDisplay() {
        return this.display;
    }

    public final C1205890hNQ getDisplayMsg() {
        return this.displayMsg;
    }

    public final C2061107va getExtra() {
        return this.extra;
    }

    public final Boolean getIntentionContainsCanvas() {
        return this.intentionContainsCanvas;
    }

    public final Map<String, String> getServerLog() {
        return this.serverLog;
    }

    public final SwitchButtonTabConfig getTabConfig() {
        return this.tabConfig;
    }

    public final String getVoiceCMD() {
        return this.voiceCMD;
    }

    public final String getDisplayStr() {
        String string;
        if (this.displayStr == null) {
            JsonObject jsonObject = this.display;
            if (jsonObject != null) {
                string = jsonObject.toString();
            } else {
                string = null;
            }
            this.displayStr = string;
        }
        return this.displayStr;
    }

    public String toString() {
        Integer numValueOf;
        boolean z;
        List<FeedStructModel> flatList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiStreamCommand(cmd=");
        sb.append(this.cmd);
        sb.append(", args=");
        sb.append(this.args);
        sb.append(", containerInfoSize=");
        C898510Z6o c898510Z6o = this.containerInfo;
        if (c898510Z6o != null && (flatList = c898510Z6o.getFlatList()) != null) {
            numValueOf = Integer.valueOf(flatList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", displayExist=");
        if (this.display != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAppendQueryInfo(AiQueryAppendInfo aiQueryAppendInfo) {
        this.appendQueryInfo = aiQueryAppendInfo;
    }

    public final void setArgs(AiStreamCommandArgs aiStreamCommandArgs) {
        this.args = aiStreamCommandArgs;
    }

    public final void setCmd(String str) {
        this.cmd = str;
    }

    public final void setContainerInfo(C898510Z6o c898510Z6o) {
        this.containerInfo = c898510Z6o;
    }

    public final void setDataToken(Integer num) {
        this.dataToken = num;
    }

    public final void setDisplay(JsonObject jsonObject) {
        this.display = jsonObject;
    }

    public final void setDisplayMsg(C1205890hNQ c1205890hNQ) {
        this.displayMsg = c1205890hNQ;
    }

    public final void setDisplayStr(String str) {
        this.displayStr = str;
    }

    public final void setExtra(C2061107va c2061107va) {
        this.extra = c2061107va;
    }

    public final void setIntentionContainsCanvas(Boolean bool) {
        this.intentionContainsCanvas = bool;
    }

    public final void setServerLog(Map<String, String> map) {
        this.serverLog = map;
    }

    public final void setTabConfig(SwitchButtonTabConfig switchButtonTabConfig) {
        this.tabConfig = switchButtonTabConfig;
    }

    public final void setVoiceCMD(String str) {
        this.voiceCMD = str;
    }
}
