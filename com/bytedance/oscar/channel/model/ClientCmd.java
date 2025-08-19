package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* loaded from: classes14.dex */
public final class ClientCmd {
    public BDRRUIGesture data;

    @SerializedName("error_code")
    public int errorCode;
    public int id;
    public int index;
    public boolean isCaseAIReplaying;

    @SerializedName("log_path")
    public String logPath;

    @SerializedName("log_url")
    public String logUrl;

    @SerializedName("network_size")
    public Integer networkSize;

    @SerializedName("replay_path")
    public String replayPath;

    @SerializedName("sandbox_files")
    public String sandboxFiles;
    public String type = "";
    public String cmd = "";
    public String cid = "";
    public boolean success = true;
    public int oscarVersion = 3;

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public String errorMessage = "";
    public String buildJenkinsUrl = "";

    public final String getBuildJenkinsUrl() {
        return this.buildJenkinsUrl;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getCmd() {
        return this.cmd;
    }

    public final BDRRUIGesture getData() {
        return this.data;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getLogPath() {
        return this.logPath;
    }

    public final String getLogUrl() {
        return this.logUrl;
    }

    public final Integer getNetworkSize() {
        return this.networkSize;
    }

    public final int getOscarVersion() {
        return this.oscarVersion;
    }

    public final String getReplayPath() {
        return this.replayPath;
    }

    public final String getSandboxFiles() {
        return this.sandboxFiles;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean isCaseAIReplaying() {
        return this.isCaseAIReplaying;
    }

    public final void setBuildJenkinsUrl(String str) {
        this.buildJenkinsUrl = str;
    }

    public final void setCaseAIReplaying(boolean z) {
        this.isCaseAIReplaying = z;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setCmd(String str) {
        this.cmd = str;
    }

    public final void setData(BDRRUIGesture bDRRUIGesture) {
        this.data = bDRRUIGesture;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setLogPath(String str) {
        this.logPath = str;
    }

    public final void setLogUrl(String str) {
        this.logUrl = str;
    }

    public final void setNetworkSize(Integer num) {
        this.networkSize = num;
    }

    public final void setOscarVersion(int i) {
        this.oscarVersion = i;
    }

    public final void setReplayPath(String str) {
        this.replayPath = str;
    }

    public final void setSandboxFiles(String str) {
        this.sandboxFiles = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
