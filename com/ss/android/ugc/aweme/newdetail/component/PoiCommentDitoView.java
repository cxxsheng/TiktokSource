package com.ss.android.ugc.aweme.newdetail.component;

import X.C095L;
import X.C0XNL;
import X.C1019590cWw;
import X.C1494905mS;
import X.C1909150zfi;
import X.C1909420zg9;
import X.C2226408h9;
import X.RunnableC1980707ic;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiCommentLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS130S0201000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiCommentDitoView extends BaseDitoView<C1909150zfi> {
    public C1909420zg9 v;
    public C2226408h9 w;
    public final Lazy x;
    public boolean y;

    public final boolean getHasBind() {
        return this.y;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final PoiCommentLayout getCommentLayout() {
        return (PoiCommentLayout) this.x.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        String str;
        DitoViewModel ditoViewModel = getDitoViewModel();
        C1909150zfi model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        C1019590cWw.LIZ(ditoViewModel, str, new ALambdaS926S0100000_42(this, 321));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        C1909420zg9 c1909420zg9;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("card_style");
        if (obj instanceof C1909420zg9) {
            c1909420zg9 = (C1909420zg9) obj;
        } else {
            c1909420zg9 = null;
        }
        this.v = c1909420zg9;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        int[] iArrLIZ = C095L.LIZ(this.v);
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        addView(getCommentLayout(), layoutParams);
        EventBusWrapper.register(this);
    }

    public final void setHasBind(boolean z) {
        this.y = z;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommentEvent(C1494905mS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiCommentLayout commentLayout = getCommentLayout();
        commentLayout.getClass();
        TimonTransmit.android_view_View_post(commentLayout, new RunnableC1980707ic(commentLayout));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiCommentDitoView", "com_ss_android_ugc_aweme_newdetail_component_PoiCommentDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(int r9) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiCommentDitoView.LJJJJZI(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS130S0201000_42(context, attributeSet, i, 1));
    }
}
