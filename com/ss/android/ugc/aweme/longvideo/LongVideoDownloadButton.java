package com.ss.android.ugc.aweme.longvideo;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class LongVideoDownloadButton extends View implements DownloadStatusChangeListener {
    public final int a;
    public final int b;
    public final float c;
    public String d;
    public int e;
    public int f;
    public String g;
    public final Lazy h;
    public final Lazy i;

    public final int getBgColor() {
        return this.e;
    }

    public final String getIdleText() {
        return this.g;
    }

    public final int getPercent() {
        return this.f;
    }

    public final String getText() {
        return this.d;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        LIZ(this.a, this.g);
    }

    private final Paint getRectPaint() {
        return (Paint) this.h.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.i.getValue();
    }

    public final void setBgColor(int i) {
        this.e = i;
    }

    public final void setPercent(int i) {
        this.f = i;
    }

    public final void setText(String str) {
        this.d = str;
    }

    public final void setIdleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int i = this.b;
        String string = getContext().getResources().getString(R.string.__res_0x7f11733e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(i, string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int i = this.a;
        String string = getContext().getResources().getString(R.string.__res_0x7f114dde);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(i, string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int i = this.a;
        String string = getContext().getResources().getString(R.string.__res_0x7f114de1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(i, string);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.LongVideoDownloadButton", "com_ss_android_ugc_aweme_longvideo_LongVideoDownloadButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.e = i;
        this.d = text;
        invalidate();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        LIZ(this.a, this.g);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        this.e = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        this.d = StringBuilderCache.release(sb);
        this.f = i;
        invalidate();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws Resources.NotFoundException {
        int i2 = this.b;
        String string = getContext().getResources().getString(R.string.__res_0x7f111f0a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(i2, string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoDownloadButton(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        UIUtils.dip2Px(context, 15.0f);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06175d);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061726);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        this.c = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.d = "";
        this.e = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        String string = context.getResources().getString(R.string.__res_0x7f114ddf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.g = string;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(155));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 342));
    }
}
