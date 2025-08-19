package com.tt.miniapp.monitor.performance.dialog;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.monitor.performance.dialog.MiniAppPerformanceDialogImpl;
import com.tt.miniapp.storage.Storage;
import defpackage.v2;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PerfDebugView extends LinearLayout {
    public static final Companion Companion = new Companion();
    public final String appId;
    public TextView downloadTimeTextView;
    public TextView launchTimeTextView;
    public TextView mCpuTextView;
    public TextView mFpsTextView;
    public TextView mLastPageRouterTextView;
    public TextView mMemoryTextView;
    public LinearLayout mRootView;
    public TextView reRenderTimeTextView;
    public TextView renderTimeTextView;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_monitor_performance_dialog_PerfDebugView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_monitor_performance_dialog_PerfDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final String getAppId() {
        return this.appId;
    }

    private final void initView() {
        this.mRootView = this;
        setShowDividers(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(getContext(), 38.0f));
        layoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), 14.0f);
        TextView textView = new TextView(getContext());
        this.mCpuTextView = textView;
        Intrinsics.checkNotNull(textView);
        formatTextView(textView);
        LinearLayout linearLayout = this.mRootView;
        TextView textView2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout = null;
        }
        linearLayout.addView(this.mCpuTextView, layoutParams);
        TextView textView3 = new TextView(getContext());
        this.mMemoryTextView = textView3;
        Intrinsics.checkNotNull(textView3);
        formatTextView(textView3);
        LinearLayout linearLayout2 = this.mRootView;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout2 = null;
        }
        linearLayout2.addView(this.mMemoryTextView, layoutParams);
        TextView textView4 = new TextView(getContext());
        this.mLastPageRouterTextView = textView4;
        Intrinsics.checkNotNull(textView4);
        formatTextView(textView4);
        LinearLayout linearLayout3 = this.mRootView;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout3 = null;
        }
        linearLayout3.addView(this.mLastPageRouterTextView, layoutParams);
        TextView textView5 = new TextView(getContext());
        this.mFpsTextView = textView5;
        Intrinsics.checkNotNull(textView5);
        formatTextView(textView5);
        LinearLayout linearLayout4 = this.mRootView;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout4 = null;
        }
        linearLayout4.addView(this.mFpsTextView, layoutParams);
        TextView textView6 = new TextView(getContext());
        this.launchTimeTextView = textView6;
        formatTextView(textView6);
        LinearLayout linearLayout5 = this.mRootView;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout5 = null;
        }
        TextView textView7 = this.launchTimeTextView;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchTimeTextView");
            textView7 = null;
        }
        linearLayout5.addView(textView7, layoutParams);
        TextView textView8 = new TextView(getContext());
        this.downloadTimeTextView = textView8;
        formatTextView(textView8);
        LinearLayout linearLayout6 = this.mRootView;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout6 = null;
        }
        TextView textView9 = this.downloadTimeTextView;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadTimeTextView");
            textView9 = null;
        }
        linearLayout6.addView(textView9, layoutParams);
        TextView textView10 = new TextView(getContext());
        this.renderTimeTextView = textView10;
        formatTextView(textView10);
        LinearLayout linearLayout7 = this.mRootView;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout7 = null;
        }
        TextView textView11 = this.renderTimeTextView;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderTimeTextView");
            textView11 = null;
        }
        linearLayout7.addView(textView11, layoutParams);
        TextView textView12 = new TextView(getContext());
        this.reRenderTimeTextView = textView12;
        formatTextView(textView12);
        LinearLayout linearLayout8 = this.mRootView;
        if (linearLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout8 = null;
        }
        TextView textView13 = this.reRenderTimeTextView;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reRenderTimeTextView");
            textView13 = null;
        }
        linearLayout8.addView(textView13, layoutParams);
        TextView textView14 = new TextView(getContext());
        StringBuffer stringBuffer = new StringBuffer(getContext().getString(R.string.__res_0x7f115a54));
        stringBuffer.append(Storage.getStorage(this.appId).getCurrentSize());
        stringBuffer.append(" B");
        formatTextView(textView14);
        textView14.setText(stringBuffer);
        LinearLayout linearLayout9 = this.mRootView;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            linearLayout9 = null;
        }
        linearLayout9.addView(textView14, layoutParams);
        StringBuffer stringBuffer2 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a4f));
        stringBuffer2.append(" --");
        TextView textView15 = this.launchTimeTextView;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchTimeTextView");
            textView15 = null;
        }
        textView15.setText(stringBuffer2);
        StringBuffer stringBuffer3 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a4e));
        stringBuffer3.append(" --");
        TextView textView16 = this.downloadTimeTextView;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadTimeTextView");
            textView16 = null;
        }
        textView16.setText(stringBuffer3);
        StringBuffer stringBuffer4 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a52));
        stringBuffer4.append(" --");
        TextView textView17 = this.renderTimeTextView;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderTimeTextView");
            textView17 = null;
        }
        textView17.setText(stringBuffer4);
        StringBuffer stringBuffer5 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a51));
        stringBuffer5.append(" --");
        TextView textView18 = this.reRenderTimeTextView;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reRenderTimeTextView");
        } else {
            textView2 = textView18;
        }
        textView2.setText(stringBuffer5);
        StringBuffer stringBuffer6 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a4d));
        stringBuffer6.append(" --");
        TextView textView19 = this.mCpuTextView;
        Intrinsics.checkNotNull(textView19);
        textView19.setText(stringBuffer6);
        StringBuffer stringBuffer7 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a56));
        stringBuffer7.append(" --");
        TextView textView20 = this.mMemoryTextView;
        Intrinsics.checkNotNull(textView20);
        textView20.setText(stringBuffer7);
        StringBuffer stringBuffer8 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a53));
        stringBuffer8.append(" --");
        TextView textView21 = this.mLastPageRouterTextView;
        Intrinsics.checkNotNull(textView21);
        textView21.setText(stringBuffer8);
        StringBuffer stringBuffer9 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a50));
        stringBuffer9.append(" --");
        TextView textView22 = this.mFpsTextView;
        Intrinsics.checkNotNull(textView22);
        textView22.setText(stringBuffer9);
    }

    private final void formatTextView(TextView textView) {
        textView.setTextSize(14.0f);
        textView.setGravity(8388627);
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f061372));
    }

    private final String getFloatTwoDigits(float f) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat("#.##");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            String str = decimalFormat.format(Float.valueOf(f));
            Intrinsics.checkNotNullExpressionValue(str, "{\n            val decima….format(number)\n        }");
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.di.per51", "gfltwodig4", "java/lang/Exception", ProfileManager.VERSION);
            return "0.00";
        }
    }

    public final void updatePerformanceInfo(MiniAppPerformanceDialogImpl.PerfUIEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PerfDebugView", "performance", entity);
        }
        Long l = entity.launchDuration;
        TextView textView = null;
        if (l != null) {
            long jLongValue = l.longValue();
            StringBuffer stringBuffer = new StringBuffer(getContext().getString(R.string.__res_0x7f115a4f));
            if (jLongValue > 0) {
                stringBuffer.append(jLongValue);
                stringBuffer.append(" ms");
                TextView textView2 = this.launchTimeTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("launchTimeTextView");
                    textView2 = null;
                }
                textView2.setText(stringBuffer);
            }
        }
        Long l2 = entity.downloadDuration;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            StringBuffer stringBuffer2 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a4e));
            if (jLongValue2 > 0) {
                stringBuffer2.append(jLongValue2);
                stringBuffer2.append(" ms");
                TextView textView3 = this.downloadTimeTextView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadTimeTextView");
                    textView3 = null;
                }
                textView3.setText(stringBuffer2);
            }
        }
        Long l3 = entity.renderDuration;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            StringBuffer stringBuffer3 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a52));
            if (jLongValue3 >= 0) {
                stringBuffer3.append(jLongValue3);
                stringBuffer3.append(" ms");
                TextView textView4 = this.renderTimeTextView;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("renderTimeTextView");
                    textView4 = null;
                }
                textView4.setText(stringBuffer3);
            }
        }
        Long l4 = entity.reRenderDuration;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            StringBuffer stringBuffer4 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a51));
            if (jLongValue4 >= 0) {
                stringBuffer4.append(jLongValue4);
                stringBuffer4.append(" ms");
                TextView textView5 = this.reRenderTimeTextView;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reRenderTimeTextView");
                } else {
                    textView = textView5;
                }
                textView.setText(stringBuffer4);
            }
        }
        PerformanceEntity performanceEntity = entity.perfEntity;
        if (performanceEntity != null) {
            if (this.mCpuTextView != null) {
                StringBuffer stringBuffer5 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a4d));
                PerformanceEntity.CpuInfo cpuInfo = performanceEntity.cpuInfo;
                if (cpuInfo != null) {
                    double d = cpuInfo.cpuRate;
                    if (d > 0.0d) {
                        stringBuffer5.append(PerfDataPacker.Companion.keepTwoSignificantDigits(d * 100));
                        stringBuffer5.append(" %");
                        TextView textView6 = this.mCpuTextView;
                        Intrinsics.checkNotNull(textView6);
                        textView6.setText(stringBuffer5);
                    }
                }
            }
            if (this.mMemoryTextView != null) {
                StringBuffer stringBuffer6 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a56));
                if (performanceEntity.memoryInfo != null) {
                    stringBuffer6.append(getFloatTwoDigits((r0.javaHeapUsedSize * 1.0f) / 1024));
                    stringBuffer6.append(" MB");
                    TextView textView7 = this.mMemoryTextView;
                    Intrinsics.checkNotNull(textView7);
                    textView7.setText(stringBuffer6);
                }
            }
            if (this.mLastPageRouterTextView != null) {
                StringBuffer stringBuffer7 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a53));
                PerformanceEntity.RouteRenderInfo routeRenderInfo = performanceEntity.routerRenderInfo;
                if (routeRenderInfo != null) {
                    stringBuffer7.append(routeRenderInfo.renderTime());
                    stringBuffer7.append(" ms");
                    TextView textView8 = this.mLastPageRouterTextView;
                    Intrinsics.checkNotNull(textView8);
                    textView8.setText(stringBuffer7);
                }
            }
            if (this.mFpsTextView != null) {
                StringBuffer stringBuffer8 = new StringBuffer(getContext().getString(R.string.__res_0x7f115a50));
                PerformanceEntity.FpsInfo fpsInfo = performanceEntity.fpsInfo;
                if (fpsInfo != null) {
                    stringBuffer8.append(fpsInfo.fps());
                    stringBuffer8.append(" fps");
                    TextView textView9 = this.mFpsTextView;
                    Intrinsics.checkNotNull(textView9);
                    textView9.setText(stringBuffer8);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerfDebugView(Context context, String appId) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060e1a));
        setOrientation(1);
        initView();
    }

    public static boolean com_tt_miniapp_monitor_performance_dialog_PerfDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PerfDebugView perfDebugView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(perfDebugView.com_tt_miniapp_monitor_performance_dialog_PerfDebugView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, perfDebugView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.di.per51", "com_tt_miniapp_monitor_performance_dialog_PerfDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
