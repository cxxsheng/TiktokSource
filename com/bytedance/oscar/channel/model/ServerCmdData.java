package com.bytedance.oscar.channel.model;

import com.bytedance.oscar.channel.NetFilterList;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class ServerCmdData {
    public boolean absolute;
    public int actionId;

    @SerializedName("from_x")
    public double fromX;

    @SerializedName("from_y")
    public double fromY;
    public boolean info;
    public NetFilterList netFilter;
    public int sessionType;

    @SerializedName("to_x")
    public double toX;

    @SerializedName("to_y")
    public double toY;
    public boolean toolchain;

    @SerializedName("UI")
    public boolean ui;
    public float x;
    public float y;
    public String sessionId = "";
    public String caseId = "";
    public String caseVersion = "";
    public String url = "";
    public String path = "";
    public double duration = 0.7d;
    public String text = "";
    public int id = -1;
    public String resourceName = "";
    public String[] arguments = new String[0];
    public String launchGesture = "";
    public String phone = "";
    public String code = "";
    public String password = "";

    public final boolean getAbsolute() {
        return this.absolute;
    }

    public final int getActionId() {
        return this.actionId;
    }

    public final String[] getArguments() {
        return this.arguments;
    }

    public final String getCaseId() {
        return this.caseId;
    }

    public final String getCaseVersion() {
        return this.caseVersion;
    }

    public final String getCode() {
        return this.code;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final double getFromX() {
        return this.fromX;
    }

    public final double getFromY() {
        return this.fromY;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getInfo() {
        return this.info;
    }

    public final String getLaunchGesture() {
        return this.launchGesture;
    }

    public final NetFilterList getNetFilter() {
        return this.netFilter;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getResourceName() {
        return this.resourceName;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getSessionType() {
        return this.sessionType;
    }

    public final String getText() {
        return this.text;
    }

    public final double getToX() {
        return this.toX;
    }

    public final double getToY() {
        return this.toY;
    }

    public final boolean getToolchain() {
        return this.toolchain;
    }

    public final boolean getUi() {
        return this.ui;
    }

    public final String getUrl() {
        return this.url;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final void setAbsolute(boolean z) {
        this.absolute = z;
    }

    public final void setActionId(int i) {
        this.actionId = i;
    }

    public final void setArguments(String[] strArr) {
        this.arguments = strArr;
    }

    public final void setCaseId(String str) {
        this.caseId = str;
    }

    public final void setCaseVersion(String str) {
        this.caseVersion = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setDuration(double d) {
        this.duration = d;
    }

    public final void setFromX(double d) {
        this.fromX = d;
    }

    public final void setFromY(double d) {
        this.fromY = d;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setInfo(boolean z) {
        this.info = z;
    }

    public final void setLaunchGesture(String str) {
        this.launchGesture = str;
    }

    public final void setNetFilter(NetFilterList netFilterList) {
        this.netFilter = netFilterList;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setPhone(String str) {
        this.phone = str;
    }

    public final void setResourceName(String str) {
        this.resourceName = str;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setSessionType(int i) {
        this.sessionType = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setToX(double d) {
        this.toX = d;
    }

    public final void setToY(double d) {
        this.toY = d;
    }

    public final void setToolchain(boolean z) {
        this.toolchain = z;
    }

    public final void setUi(boolean z) {
        this.ui = z;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }
}
