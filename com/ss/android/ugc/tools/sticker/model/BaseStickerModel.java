package com.ss.android.ugc.tools.sticker.model;

import X.InterfaceC726530SVc;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use StickerUIConfig and StickerBizModel instead")
/* loaded from: classes10.dex */
public class BaseStickerModel implements Cloneable, InterfaceC726530SVc {

    @SerializedName("x")
    public float centerX;

    @SerializedName("y")
    public float centerY;

    @SerializedName("mEndTime")
    public int endTime;

    @SerializedName("r")
    public float rotation;

    @SerializedName("s")
    public float scale;

    @SerializedName("mStartTime")
    public int startTime;

    @SerializedName("mUIEndTime")
    public int uiEndTime;

    @SerializedName("mUIStartTime")
    public int uiStartTime;

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getCenterX$annotations() {
    }

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getCenterY$annotations() {
    }

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getEndTime$annotations() {
    }

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getRotation$annotations() {
    }

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getScale$annotations() {
    }

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getStartTime$annotations() {
    }

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getUiEndTime$annotations() {
    }

    @Deprecated(message = "use StickerUIConfig instead，废弃原因：为了保持数据源唯一性，坐标这些位置信息理应由coreView来作为数据源，而不是同时维护一个model")
    public static /* synthetic */ void getUiStartTime$annotations() {
    }

    public float getCenterX() {
        return this.centerX;
    }

    public float getCenterY() {
        return this.centerY;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public float getRotation() {
        return this.rotation;
    }

    public float getScale() {
        return this.scale;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public int getUiEndTime() {
        return this.uiEndTime;
    }

    public int getUiStartTime() {
        return this.uiStartTime;
    }

    public BaseStickerModel() {
        this(0.0f, 0.0f, 0.0f, 1.0f, 0, 0, 0, 0);
    }

    public final boolean hasTimeData() {
        if (getEndTime() != 0) {
            return true;
        }
        return false;
    }

    @Override // 
    /* renamed from: clone */
    public BaseStickerModel mo991clone() {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.model.BaseStickerModel");
            return (BaseStickerModel) objClone;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.mo.bas115", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new BaseStickerModel(0.0f, 0.0f, 0.0f, 1.0f, 0, 0, 0, 0);
        }
    }

    public void setCenterX(float f) {
        this.centerX = f;
    }

    public void setCenterY(float f) {
        this.centerY = f;
    }

    public void setEndTime(int i) {
        this.endTime = i;
    }

    public void setRotation(float f) {
        this.rotation = f;
    }

    public void setScale(float f) {
        this.scale = f;
    }

    public void setStartTime(int i) {
        this.startTime = i;
    }

    public void setUiEndTime(int i) {
        this.uiEndTime = i;
    }

    public void setUiStartTime(int i) {
        this.uiStartTime = i;
    }

    public BaseStickerModel(float f, float f2, float f3, float f4, int i, int i2, int i3, int i4) {
        this.centerX = f;
        this.centerY = f2;
        this.rotation = f3;
        this.scale = f4;
        this.startTime = i;
        this.endTime = i2;
        this.uiStartTime = i3;
        this.uiEndTime = i4;
    }
}
