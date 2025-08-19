package com.bytedance.android.livesdk.model;

import X.C21040617Fh;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevSeiRegion {
    public static final C21040617Fh Companion = new Object() { // from class: X.17Fh
    };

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

    @SerializedName("p")
    public int position;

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

    @SerializedName("w_type")
    public int windowType;

    @SerializedName("x")
    public double x;

    @SerializedName("y")
    public double y;

    @SerializedName("zorder")
    public int zOrder;

    public final String getAccount() {
        return this.account;
    }

    public final int getAlpha() {
        return this.alpha;
    }

    public final double getHeight() {
        return this.height;
    }

    public final int getMuteAudio() {
        return this.muteAudio;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getTalk() {
        return this.talk;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUid() {
        return this.uid;
    }

    public final String getUidStr() {
        return this.uidStr;
    }

    public final double getWidth() {
        return this.width;
    }

    public final int getWindowType() {
        return this.windowType;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final int getZOrder() {
        return this.zOrder;
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public final boolean isMuteAudio() {
        if (this.muteAudio == 1) {
            return true;
        }
        return false;
    }

    public final boolean isTalking() {
        if (this.talk > 0) {
            return true;
        }
        return false;
    }

    public final String getInteractId() {
        String str = this.uidStr;
        if (str != null && str.length() != 0 && !isExceptionData(this.uidStr)) {
            return this.uidStr;
        }
        return String.valueOf(this.uid);
    }

    public final void setAccount(String str) {
        this.account = str;
    }

    public final void setAlpha(int i) {
        this.alpha = i;
    }

    public final void setHeight(double d) {
        this.height = d;
    }

    public final void setLocal(boolean z) {
        this.isLocal = z;
    }

    public final void setMuteAudio(int i) {
        this.muteAudio = i;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTalk(int i) {
        this.talk = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final void setUidStr(String str) {
        this.uidStr = str;
    }

    public final void setWidth(double d) {
        this.width = d;
    }

    public final void setWindowType(int i) {
        this.windowType = i;
    }

    public final void setX(double d) {
        this.x = d;
    }

    public final void setY(double d) {
        this.y = d;
    }

    public final void setZOrder(int i) {
        this.zOrder = i;
    }

    private final boolean isExceptionData(String str) {
        if (!Intrinsics.areEqual("null", str) && !Intrinsics.areEqual("nil", str)) {
            return false;
        }
        return true;
    }
}
