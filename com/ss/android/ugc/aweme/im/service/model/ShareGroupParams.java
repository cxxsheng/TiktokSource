package com.ss.android.ugc.aweme.im.service.model;

import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ShareGroupParams implements Serializable {
    public boolean isGroupOwner;
    public boolean newGroupFrame;
    public boolean supportGroupNum;
    public boolean supportGroupQr;
    public boolean supportPassword;

    public final boolean getNewGroupFrame() {
        return this.newGroupFrame;
    }

    public final boolean getSupportGroupNum() {
        return this.supportGroupNum;
    }

    public final boolean getSupportGroupQr() {
        return this.supportGroupQr;
    }

    public final boolean getSupportPassword() {
        return this.supportPassword;
    }

    public final boolean isGroupOwner() {
        return this.isGroupOwner;
    }

    public ShareGroupParams() {
        this(false, false, false, false, false);
    }

    public final void setGroupOwner(boolean z) {
        this.isGroupOwner = z;
    }

    public final void setNewGroupFrame(boolean z) {
        this.newGroupFrame = z;
    }

    public final void setSupportGroupNum(boolean z) {
        this.supportGroupNum = z;
    }

    public final void setSupportGroupQr(boolean z) {
        this.supportGroupQr = z;
    }

    public final void setSupportPassword(boolean z) {
        this.supportPassword = z;
    }

    public ShareGroupParams(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.newGroupFrame = z;
        this.isGroupOwner = z2;
        this.supportGroupQr = z3;
        this.supportPassword = z4;
        this.supportGroupNum = z5;
    }
}
