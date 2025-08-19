package com.ss.android.ugc.aweme.mate.common.guide;

import X.C0FRM;
import X.C0XNL;
import X.C19452010wl;
import X.InterfaceC1383690m0C;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MateListGuideCardView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    private final TextView getBtnAdd() {
        return (TextView) this.c.getValue();
    }

    private final TextView getBtnIgnore() {
        return (TextView) this.d.getValue();
    }

    private final CardView getCardView() {
        return (CardView) this.g.getValue();
    }

    private final View getIvClose() {
        return (View) this.e.getValue();
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.f.getValue();
    }

    private final TextView getTvSubtitle() {
        return (TextView) this.b.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.a.getValue();
    }

    public final void setCardMarginTop(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qlz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExKt.LIZJ(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    public final void setOnAddMateClick(View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        TextView btnAdd = getBtnAdd();
        if (btnAdd != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnAdd, new ALambdaS903S0100000_19(onClick, 518));
        }
    }

    public final void setOnCloseClick(View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        View ivClose = getIvClose();
        if (ivClose != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, ivClose, new ALambdaS903S0100000_19(onClick, 519));
        }
    }

    public final void setOnGotItClick(View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        TextView btnIgnore = getBtnIgnore();
        if (btnIgnore != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnIgnore, new ALambdaS903S0100000_19(onClick, 520));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.com.gu.MateListGuideCardView", "com_ss_android_ugc_aweme_mate_common_guide_MateListGuideCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C0FRM config) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(config, "config");
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setText(config.LJI());
        }
        TextView tvSubtitle = getTvSubtitle();
        if (tvSubtitle != null) {
            tvSubtitle.setText(config.LJFF());
        }
        if (TiktokSkinHelper.isNightMode()) {
            strLIZLLL = config.LIZJ();
        } else {
            strLIZLLL = config.LIZLLL();
        }
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        if (strLIZLLL.length() > 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZLLL);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.intoImageView(getIvIcon());
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListGuideCardView(Context context, AttributeSet attributeSet) {
        CardView cardView;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 456));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 455));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 450));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 451));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 453));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 454));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 452));
        View.inflate(context, R.layout.__res_0x7f0d132e, this);
        if (TiktokSkinHelper.isNightMode() && (cardView = getCardView()) != null && Build.VERSION.SDK_INT >= 28) {
            cardView.setOutlineSpotShadowColor(0);
        }
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = C19452010wl.LIZIZ.LIZIZ();
        TextView tvTitle = getTvTitle();
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        interfaceC1383690m0CLIZIZ.LIZIZ(tvTitle, 17, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getTvSubtitle(), 14, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getBtnIgnore(), 13, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getBtnAdd(), 13, largeFontRule);
    }
}
