package com.ss.android.ugc.aweme.mate.storytab;

import X.C0XNL;
import X.C19380210lB;
import X.C19452010wl;
import X.InterfaceC1383690m0C;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateCustomDialogPanelView extends FrameLayout implements IDuxInfoPanelActionView {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView
    public View getView() {
        return this;
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.a.getValue();
    }

    private final TextView getTvDesc() {
        return (TextView) this.c.getValue();
    }

    private final TextView getTvLeft() {
        return (TextView) this.d.getValue();
    }

    private final TextView getTvRight() {
        return (TextView) this.e.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.b.getValue();
    }

    public final void LIZ(C19380210lB config) {
        Intrinsics.checkNotNullParameter(config, "config");
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setText(config.LIZ);
        }
        TextView tvDesc = getTvDesc();
        if (tvDesc != null) {
            tvDesc.setText(config.LIZIZ);
        }
        ImageView ivIcon = getIvIcon();
        String str = config.LIZJ;
        if (str != null && str.length() != 0 && ivIcon != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(config.LIZJ);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.intoImageView(ivIcon);
            lightenImageRequestBuilderLoad.display();
        }
    }

    public final void LIZIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TextView tvLeft = getTvLeft();
        if (tvLeft != null) {
            tvLeft.setText("我知道了");
        }
        TextView tvLeft2 = getTvLeft();
        if (tvLeft2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, tvLeft2, new ALambdaS885S0100000_1(block, (Function1<? super Boolean, Unit>) 202));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.sto6.MateCustomDialogPanelView", "com_ss_android_ugc_aweme_mate_storytab_MateCustomDialogPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateCustomDialogPanelView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 449));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 453));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 450));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 451));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 452));
        View.inflate(context, R.layout.__res_0x7f0d132c, this);
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = C19452010wl.LIZIZ.LIZIZ();
        TextView tvLeft = getTvLeft();
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        interfaceC1383690m0CLIZIZ.LIZIZ(tvLeft, 15, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getTvRight(), 15, largeFontRule);
    }

    public final void LIZJ(String text, Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(block, "block");
        TextView tvRight = getTvRight();
        if (tvRight != null) {
            tvRight.setText(text);
        }
        TextView tvRight2 = getTvRight();
        if (tvRight2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, tvRight2, new ALambdaS885S0100000_1(block, (Function1<? super Boolean, Unit>) 203));
        }
    }
}
