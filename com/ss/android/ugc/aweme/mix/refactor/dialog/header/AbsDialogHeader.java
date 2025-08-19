package com.ss.android.ugc.aweme.mix.refactor.dialog.header;

import X.AbstractC841160WsR;
import X.C094Y;
import X.C094Z;
import X.C1501905na;
import X.C21620319cc;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public abstract class AbsDialogHeader extends AbstractC841160WsR {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final Lazy LJII;

    public void LJI() {
    }

    public abstract int LJIIIIZZ();

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return LJII();
    }

    public final View LJII() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public void LJFF(Aweme aweme, MixStruct mixStruct) {
        LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDialogHeader(Context context, boolean z, Function1<? super View, Unit> function1) {
        GradientDrawable gradientDrawable;
        float fLIZJ;
        super(context, z, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(this, context, 78));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.bjq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, function1, 799));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.c_x_res_0x7f0a19ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, function1, 798));
            Drawable background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                int i = C094Y.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            fLIZJ = C1501905na.LIZLLL(MathKt__MathJVMKt.roundToInt(18.199999f));
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        fLIZJ = C1501905na.LIZLLL(MathKt__MathJVMKt.roundToInt(16.1f));
                    }
                } else {
                    fLIZJ = C1501905na.LIZJ(14.0f);
                }
                gradientDrawable.setCornerRadius(fLIZJ);
            }
            C094Z.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 28, 28, 1.15f, 1.3f);
        }
        if (z) {
            LJII().setBackgroundResource(R.color.__res_0x7f060004);
        } else {
            LJII().setBackgroundResource(R.color.__res_0x7f06011b);
        }
    }
}
