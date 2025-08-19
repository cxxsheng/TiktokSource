package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C290140BIr;
import X.C777202tz;
import X.C818160VwR;
import X.InterfaceC285470B0s;
import X.RunnableC1653840t1v;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes28.dex */
public final class AwemeIntroInfoLayout extends LinearLayout {
    public static InterfaceC285470B0s f;
    public FeedItemFragmentVM a;
    public String b;
    public final RunnableC1653840t1v c;
    public final boolean d;
    public boolean e;

    public final String getAwemeInfo() {
        return this.b;
    }

    public final FeedItemFragmentVM getFeedVM() {
        return this.a;
    }

    public final boolean getIntercept() {
        return this.e;
    }

    public final Runnable getRunnable() {
        return this.c;
    }

    @Override // android.view.View
    public float getY() {
        if (getParent() instanceof View) {
            Object parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return ((View) parent).getY();
        }
        return super.getY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" onAttachedToWindow");
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" onDetachedFromWindow");
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
        }
    }

    public final void setFeedVM(FeedItemFragmentVM feedItemFragmentVM) {
        this.a = feedItemFragmentVM;
    }

    public final void setIntercept(boolean z) {
        this.e = z;
    }

    @JvmStatic
    public static final void setHookDrawChild(InterfaceC285470B0s hookDrawChild) {
        Intrinsics.checkNotNullParameter(hookDrawChild, "hookDrawChild");
        f = hookDrawChild;
    }

    public final void setAwemeInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.e && !super.onInterceptTouchEvent(motionEvent)) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AwemeIntroInfoLayout", "com_ss_android_ugc_aweme_feed_ui_AwemeIntroInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AwemeIntroInfoLayout", "com_ss_android_ugc_aweme_feed_ui_AwemeIntroInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Integer numValueOf;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
        if (this.d) {
            if (layoutParams == null || layoutParams.height == 0 || layoutParams == null || layoutParams.width == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append(" setLayoutParams() height:");
                Integer numValueOf2 = null;
                if (layoutParams != null) {
                    numValueOf = Integer.valueOf(layoutParams.height);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" width:");
                if (layoutParams != null) {
                    numValueOf2 = Integer.valueOf(layoutParams.width);
                }
                sb.append(numValueOf2);
                sb.append(" the stacktrace:");
                sb.append(Log.getStackTraceString(new Throwable()));
                CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f2) {
        if (this.d && f2 == 0.0f && getScaleY() != 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" setScaleY: ");
            sb.append(f2);
            sb.append(' ');
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
        } else if (this.d && getScaleY() == 0.0f && f2 != 0.0f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append(" setScaleY: ");
            sb2.append(f2);
            sb2.append(' ');
            sb2.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb2));
        }
        super.setScaleY(f2);
    }

    @Override // android.view.View
    public void setTranslationX(float f2) {
        super.setTranslationX(f2);
        if (this.d && Math.abs(f2) >= UIUtils.getScreenWidth(getContext())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" setTranslationX() ");
            sb.append(f2);
            sb.append(' ');
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f2) {
        super.setTranslationY(f2);
        if (this.d && Math.abs(f2) >= UIUtils.getScreenHeight(getContext())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" setTranslationY() ");
            sb.append(f2);
            sb.append(' ');
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t1v] */
    public AwemeIntroInfoLayout(Context context) {
        super(context);
        this.b = "";
        this.c = new Runnable() { // from class: X.0t1v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<Boolean> qLiveData;
                FeedItemFragmentVM feedVM = this.a.getFeedVM();
                if (feedVM != null && (qLiveData = feedVM.u6) != null) {
                    qLiveData.setValue(Boolean.TRUE);
                }
            }
        };
        int iLIZ = C777202tz.LIZ().LIZ();
        boolean zAreEqual = true;
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ == 3) {
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    if (!Intrinsics.areEqual(appContextManager.getChannel(), "douyin_outer_test") && !StringsKt__StringsJVMKt.startsWith$default(appContextManager.getChannel(), "gray_", false, 2, null)) {
                    }
                }
                zAreEqual = false;
            } else {
                zAreEqual = StringsKt__StringsJVMKt.startsWith$default(AppContextManager.INSTANCE.getChannel(), "gray_", false, 2, null);
            }
        } else {
            zAreEqual = Intrinsics.areEqual(AppContextManager.INSTANCE.getChannel(), "douyin_outer_test");
        }
        this.d = zAreEqual;
    }

    @Override // android.view.View
    public void setAlpha(float f2) {
        if (this.d && getAlpha() != 0.0f && f2 == 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" origin value ");
            sb.append(getAlpha());
            sb.append(" setAlpha() alpha: ");
            sb.append(f2);
            sb.append(" the stacktrace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
        } else if (this.d && getAlpha() == 0.0f && f2 != 0.0f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append(" origin value ");
            sb2.append(getAlpha());
            sb2.append(" setAlpha() alpha: ");
            sb2.append(f2);
            sb2.append(" the stacktrace:");
            sb2.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb2));
        }
        super.setAlpha(f2);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.d && getVisibility() == 0 && i != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" origin value ");
            sb.append(getVisibility());
            sb.append(" setVisibility() visibility: ");
            sb.append(i);
            sb.append(" the stacktrace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb));
        } else if (this.d && getVisibility() != 0 && i == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append(" origin value ");
            sb2.append(getVisibility());
            sb2.append(" setVisibility() visibility: ");
            sb2.append(i);
            sb2.append(" the stacktrace:");
            sb2.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(4, "AwemeIntroInfoLayout", StringBuilderCache.release(sb2));
        }
        super.setVisibility(i);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t1v] */
    public AwemeIntroInfoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = "";
        this.c = new Runnable() { // from class: X.0t1v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<Boolean> qLiveData;
                FeedItemFragmentVM feedVM = this.a.getFeedVM();
                if (feedVM != null && (qLiveData = feedVM.u6) != null) {
                    qLiveData.setValue(Boolean.TRUE);
                }
            }
        };
        int iLIZ = C777202tz.LIZ().LIZ();
        boolean zAreEqual = true;
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ == 3) {
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    if (!Intrinsics.areEqual(appContextManager.getChannel(), "douyin_outer_test") && !StringsKt__StringsJVMKt.startsWith$default(appContextManager.getChannel(), "gray_", false, 2, null)) {
                    }
                }
                zAreEqual = false;
            } else {
                zAreEqual = StringsKt__StringsJVMKt.startsWith$default(AppContextManager.INSTANCE.getChannel(), "gray_", false, 2, null);
            }
        } else {
            zAreEqual = Intrinsics.areEqual(AppContextManager.INSTANCE.getChannel(), "douyin_outer_test");
        }
        this.d = zAreEqual;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        InterfaceC285470B0s interfaceC285470B0s = f;
        if (interfaceC285470B0s != null) {
            Intrinsics.checkNotNull(interfaceC285470B0s);
            if (interfaceC285470B0s.LIZ(this, child, j)) {
                return false;
            }
        }
        if (!C290140BIr.LIZ(child) || !super.drawChild(canvas, child, j)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        super.onLayout(z, i, i2, i3, i4);
        FeedItemFragmentVM feedItemFragmentVM2 = this.a;
        if ((feedItemFragmentVM2 == null || (qLiveData2 = feedItemFragmentVM2.u6) == null || !Intrinsics.areEqual(qLiveData2.getValue(), Boolean.TRUE)) && (feedItemFragmentVM = this.a) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            QmiHandler.removeCallbacks2(getHandler(), this.c);
            getHandler().sendMessageDelayed(Message.obtain(getHandler(), this.c), 300L);
        }
    }
}
