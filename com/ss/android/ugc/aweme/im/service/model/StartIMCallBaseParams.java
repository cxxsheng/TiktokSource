package com.ss.android.ugc.aweme.im.service.model;

import X.C1837790xoc;
import com.bd.im.model.xr.StartCallPointer;
import com.bd.im.model.xr.XrMobParams;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class StartIMCallBaseParams implements Serializable {
    public static final C1837790xoc Companion = new Object() { // from class: X.0xoc
    };
    public final String callEndEventParams;
    public final int cameraOffStatus;
    public final String clickFrom;
    public final String enterFrom;
    public final HashMap<String, Object> eventExt;
    public final boolean inChatRoomUseDialogFragment;
    public final boolean isGameCall;
    public final Integer onlineDot;
    public final String onlineStatus;

    @SerializedName("start_call_pointer")
    public final StartCallPointer startCallPointer;
    public final XrMobParams xrMobParams;

    public final String getCallEndEventParams() {
        return this.callEndEventParams;
    }

    public final int getCameraOffStatus() {
        return this.cameraOffStatus;
    }

    public final String getClickFrom() {
        return this.clickFrom;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final HashMap<String, Object> getEventExt() {
        return this.eventExt;
    }

    public final boolean getInChatRoomUseDialogFragment() {
        return this.inChatRoomUseDialogFragment;
    }

    public final Integer getOnlineDot() {
        return this.onlineDot;
    }

    public final String getOnlineStatus() {
        return this.onlineStatus;
    }

    public final StartCallPointer getStartCallPointer() {
        return this.startCallPointer;
    }

    public final XrMobParams getXrMobParams() {
        return this.xrMobParams;
    }

    public final boolean isGameCall() {
        return this.isGameCall;
    }

    public StartIMCallBaseParams(String enterFrom, String clickFrom, boolean z, int i, Integer num, String str, boolean z2, HashMap<String, Object> map, String str2, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.enterFrom = enterFrom;
        this.clickFrom = clickFrom;
        this.inChatRoomUseDialogFragment = z;
        this.cameraOffStatus = i;
        this.onlineDot = num;
        this.onlineStatus = str;
        this.isGameCall = z2;
        this.eventExt = map;
        this.callEndEventParams = str2;
        this.xrMobParams = xrMobParams;
        this.startCallPointer = new StartCallPointer();
    }
}
