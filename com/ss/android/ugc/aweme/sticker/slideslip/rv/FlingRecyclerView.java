package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import X.C0XNL;
import X.C2289061Ec1;
import X.C2301131EvU;
import X.C2301191Eva;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class FlingRecyclerView extends RecyclerView {
    public final Lazy a;
    public IActionConfig b;
    public UIConfig c;
    public C2301191Eva d;
    public String e;
    public String f;
    public boolean g;
    public float h;
    public int i;
    public int j;
    public int k;

    public final IActionConfig getActionConfig() {
        return this.b;
    }

    public final C2301191Eva getSlideConfig() {
        return this.d;
    }

    public final float getSlideSlipBottomFlingScale() {
        return this.h;
    }

    public final String getStartAction() {
        return this.e;
    }

    public final String getStopAction() {
        return this.f;
    }

    public final UIConfig getUiConfig() {
        return this.c;
    }

    private final int getScreenWidth() {
        return ((Number) this.a.getValue()).intValue();
    }

    public final void setActionConfig(IActionConfig iActionConfig) {
        this.b = iActionConfig;
    }

    public final void setRecordingFPS(boolean z) {
        this.g = z;
    }

    public final void setSlideConfig(C2301191Eva c2301191Eva) {
        this.d = c2301191Eva;
    }

    public final void setSlideSlipBottomFlingScale(float f) {
        this.h = f;
    }

    public final void setUiConfig(UIConfig uIConfig) {
        this.c = uIConfig;
    }

    public final void setStartAction(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void setStopAction(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        C2301191Eva c2301191Eva;
        C2301131EvU c2301131EvU;
        Function0<Boolean> function0;
        Function0<Boolean> function02;
        super.onScrollStateChanged(i);
        UIConfig uIConfig = this.c;
        if (((uIConfig != null && (function02 = uIConfig.LJJIZ) != null && function02.invoke().booleanValue()) || ((c2301191Eva = this.d) != null && (c2301131EvU = c2301191Eva.LIZIZ) != null && (function0 = c2301131EvU.LJIIIIZZ) != null && function0.invoke().booleanValue())) && i == 0) {
            IActionConfig iActionConfig = this.b;
            if (iActionConfig != null) {
                iActionConfig.LJJIII(this.f);
            }
            this.g = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.rv.FlingRecyclerView", "com_ss_android_ugc_aweme_sticker_slideslip_rv_FlingRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlingRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i, int i2) {
        C2301191Eva c2301191Eva;
        C2301131EvU c2301131EvU;
        Function0<Boolean> function0;
        Function0<Boolean> function02;
        super.onScrolled(i, i2);
        UIConfig uIConfig = this.c;
        if (((uIConfig != null && (function02 = uIConfig.LJJIZ) != null && function02.invoke().booleanValue()) || ((c2301191Eva = this.d) != null && (c2301131EvU = c2301191Eva.LIZIZ) != null && (function0 = c2301131EvU.LJIIIIZZ) != null && function0.invoke().booleanValue())) && !this.g) {
            this.g = true;
            IActionConfig iActionConfig = this.b;
            if (iActionConfig != null) {
                iActionConfig.startMonitorFps(this.e);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        C2289061Ec1 c2289061Ec1;
        View viewFindSnapView;
        int i3;
        int[] iArrCalculateDistanceToFinalSnap;
        int i4 = this.i;
        int i5 = -1;
        if (i4 != 0) {
            if (i4 == 1) {
                float fAbs = Math.abs(i);
                if (i >= 0) {
                    i5 = 1;
                }
                return super.fling((int) (fAbs * (0.8f - (((float) Math.pow(fAbs / 10000.0d, 0.7d)) * 0.3f)) * i5), i2);
            }
        } else if (this.j > 0) {
            int iAbs = Math.abs(i);
            int i6 = this.k + 1;
            if (iAbs < this.j && i6 <= iAbs) {
                RecyclerView.OnFlingListener onFlingListener = getOnFlingListener();
                if ((onFlingListener instanceof C2289061Ec1) && (c2289061Ec1 = (C2289061Ec1) onFlingListener) != null) {
                    float f = i * (-1.0f);
                    c2289061Ec1.LIZJ.invoke();
                    RecyclerView.LayoutManager layoutManager = getLayoutManager();
                    if (layoutManager != null && (viewFindSnapView = c2289061Ec1.findSnapView(layoutManager)) != null) {
                        int position = layoutManager.getPosition(viewFindSnapView);
                        if (f > 0.0f) {
                            i3 = position - 1;
                        } else {
                            i3 = position + 1;
                        }
                        View viewFindViewByPosition = layoutManager.findViewByPosition(i3);
                        if (viewFindViewByPosition != null && (iArrCalculateDistanceToFinalSnap = c2289061Ec1.calculateDistanceToFinalSnap(layoutManager, viewFindViewByPosition)) != null) {
                            smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
                        }
                    }
                    if (f <= 0.0f) {
                        i5 = 1;
                    }
                    smoothScrollBy(i5 * 300, 0);
                    return true;
                }
                return true;
            }
        }
        return super.fling((int) (i * this.h), i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlingRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 224));
        this.e = "scroll";
        this.f = "scroll_idle";
        this.h = 0.5f;
        this.j = -1;
        this.k = -1;
    }

    public static void LJIJJLI(FlingRecyclerView flingRecyclerView, IActionConfig actionConfig, UIConfig uIConfig, C2301191Eva c2301191Eva, int i) {
        int iIntValue;
        int i2;
        int iIntValue2;
        C2301131EvU c2301131EvU;
        Integer num;
        C2301131EvU c2301131EvU2;
        C2301131EvU c2301131EvU3;
        Integer num2;
        if ((i & 2) != 0) {
            uIConfig = null;
        }
        if ((i & 4) != 0) {
            c2301191Eva = null;
        }
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        flingRecyclerView.b = actionConfig;
        if (c2301191Eva != null && (c2301131EvU3 = c2301191Eva.LIZIZ) != null && (num2 = c2301131EvU3.LJIL) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        flingRecyclerView.j = iIntValue;
        if (c2301191Eva != null && (c2301131EvU2 = c2301191Eva.LIZIZ) != null) {
            i2 = c2301131EvU2.LJJ;
        } else {
            i2 = 0;
        }
        flingRecyclerView.i = i2;
        if (iIntValue > 0) {
            float f = flingRecyclerView.getContext().getResources().getDisplayMetrics().density;
            flingRecyclerView.j = (int) (flingRecyclerView.j * f);
            if (c2301191Eva != null && (c2301131EvU = c2301191Eva.LIZIZ) != null && (num = c2301131EvU.LJJI) != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = CameraPositionSearchWaitTime.DEFAULT;
            }
            flingRecyclerView.k = (int) (iIntValue2 * f);
        }
        if (uIConfig != null) {
            flingRecyclerView.c = uIConfig;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scroll_with_");
            sb.append(uIConfig.LJJIJL.invoke().booleanValue());
            flingRecyclerView.e = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scroll_idle_with_");
            sb2.append(uIConfig.LJJIJL.invoke().booleanValue());
            flingRecyclerView.f = StringBuilderCache.release(sb2);
            flingRecyclerView.h = uIConfig.LJJJJZI;
            return;
        }
        if (c2301191Eva == null) {
            return;
        }
        flingRecyclerView.d = c2301191Eva;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("scroll_with_");
        sb3.append(c2301191Eva.LIZIZ.LJFF.invoke().booleanValue());
        flingRecyclerView.e = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("scroll_idle_with_");
        sb4.append(c2301191Eva.LIZIZ.LJFF.invoke().booleanValue());
        flingRecyclerView.f = StringBuilderCache.release(sb4);
        flingRecyclerView.h = c2301191Eva.LIZIZ.LJIILLIIL;
    }
}
