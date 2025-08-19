package com.tt.miniapp.view;

import X.C0XNL;
import X.InterfaceC472760IZb;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BaseAnniePageView extends BaseRenderView {
    public long afterWaitAppServiceTs;
    public long beforeWaitAppServiceTs;
    public long createEndTimestamp;
    public long createStartTimestamp;
    public String errorMsg;
    public long loadEndTimeStamp;
    public long loadStartTimeStamp;
    public boolean usePreloadModel;

    public boolean com_tt_miniapp_view_BaseAnniePageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract void logInfo(String str, String str2);

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_BaseAnniePageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void tryToLoad();

    public final long getAfterWaitAppServiceTs() {
        return this.afterWaitAppServiceTs;
    }

    public final long getBeforeWaitAppServiceTs() {
        return this.beforeWaitAppServiceTs;
    }

    public final long getCreateEndTimestamp() {
        return this.createEndTimestamp;
    }

    public final long getCreateStartTimestamp() {
        return this.createStartTimestamp;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final long getLoadEndTimeStamp() {
        return this.loadEndTimeStamp;
    }

    public final long getLoadStartTimeStamp() {
        return this.loadStartTimeStamp;
    }

    public final boolean getUsePreloadModel() {
        return this.usePreloadModel;
    }

    public final void setAfterWaitAppServiceTs(long j) {
        this.afterWaitAppServiceTs = j;
    }

    public final void setBeforeWaitAppServiceTs(long j) {
        this.beforeWaitAppServiceTs = j;
    }

    public final void setCreateEndTimestamp(long j) {
        this.createEndTimestamp = j;
    }

    public final void setCreateStartTimestamp(long j) {
        this.createStartTimestamp = j;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setLoadEndTimeStamp(long j) {
        this.loadEndTimeStamp = j;
    }

    public final void setLoadStartTimeStamp(long j) {
        this.loadStartTimeStamp = j;
    }

    public final void setUsePreloadModel(boolean z) {
        this.usePreloadModel = z;
    }

    public static boolean com_tt_miniapp_view_BaseAnniePageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseAnniePageView baseAnniePageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseAnniePageView.com_tt_miniapp_view_BaseAnniePageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseAnniePageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.BaseAnniePageView", "com_tt_miniapp_view_BaseAnniePageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAnniePageView(BdpAppContext appContext, InterfaceC472760IZb debugger, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate, boolean z) {
        super(appContext, debugger, loadingViewDelegate);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(debugger, "debugger");
        this.usePreloadModel = z;
    }
}
