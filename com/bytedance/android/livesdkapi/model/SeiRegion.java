package com.bytedance.android.livesdkapi.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes39.dex */
public class SeiRegion {

    @SerializedName("account")
    public String account;

    @SerializedName("alpha")
    public int alpha;

    @SerializedName("h")
    public double height;

    @SerializedName("loading")
    public boolean isLocal;

    @SerializedName("mute_audio")
    public int muteAudio;

    @SerializedName("stat")
    public int status;

    @SerializedName("talk")
    public int talk;

    @SerializedName("type")
    public int type;

    @SerializedName("uid")
    public long uid;

    @SerializedName("uid_str")
    public String uidStr;

    @SerializedName("w")
    public double width;

    @SerializedName("x")
    public double x;

    @SerializedName("y")
    public double y;

    @SerializedName("zorder")
    public int zOrder;

    @SerializedName("is_visible")
    public boolean isVisible = true;

    @SerializedName("p")
    public int position = -2;

    public String getAccount() {
        return this.account;
    }

    public int getAlpha() {
        return this.alpha;
    }

    public double getHeight() {
        return this.height;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTalk() {
        return this.talk;
    }

    public int getType() {
        return this.type;
    }

    public long getUid() {
        return this.uid;
    }

    public double getWidth() {
        return this.width;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public int getzOrder() {
        return this.zOrder;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public boolean isMuteAudio() {
        if (this.muteAudio == 1) {
            return true;
        }
        return false;
    }

    public boolean isTalking() {
        if (this.talk > 0) {
            return true;
        }
        return false;
    }

    public String getInteractId() {
        if (!TextUtils.isEmpty(this.uidStr) && !isExceptionData(this.uidStr)) {
            return this.uidStr;
        }
        return String.valueOf(this.uid);
    }

    public SeiRegion setAccount(String str) {
        this.account = str;
        return this;
    }

    public SeiRegion setAlpha(int i) {
        this.alpha = i;
        return this;
    }

    public SeiRegion setHeight(double d) {
        this.height = d;
        return this;
    }

    public void setIsLocal(boolean z) {
        this.isLocal = z;
    }

    public void setMuteAudio(int i) {
        this.muteAudio = i;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public SeiRegion setStatus(int i) {
        this.status = i;
        return this;
    }

    public SeiRegion setTalk(int i) {
        this.talk = i;
        return this;
    }

    public SeiRegion setType(int i) {
        this.type = i;
        return this;
    }

    public SeiRegion setUid(long j) {
        this.uid = j;
        return this;
    }

    public SeiRegion setUidStr(String str) {
        this.uidStr = str;
        return this;
    }

    public void setVisible(boolean z) {
        this.isVisible = z;
    }

    public SeiRegion setWidth(double d) {
        this.width = d;
        return this;
    }

    public SeiRegion setX(double d) {
        this.x = d;
        return this;
    }

    public SeiRegion setY(double d) {
        this.y = d;
        return this;
    }

    public SeiRegion setzOrder(int i) {
        this.zOrder = i;
        return this;
    }

    public SeiRegion setAccount(long j) {
        this.account = String.valueOf(j);
        return this;
    }

    private boolean isExceptionData(String str) {
        if (!"null".equals(str) && !"nil".equals(str)) {
            return false;
        }
        return true;
    }
}
