package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter;

import X.C0Z9U;
import X.C0ZHL;
import X.C1016103rQ;
import X.C1068590dny;
import X.C1EIE;
import X.InterfaceC1341470ku6;
import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AiOriginalCollectPresenter implements C0Z9U, InterfaceC1341470ku6, C1EIE {
    public final String a;
    public final Lazy b;
    public final CollectActionPresenter c;
    public LinearLayout d;
    public DuxImageView e;
    public DuxTextView f;
    public Aweme g;
    public ConstraintLayout h;
    public C0ZHL i;

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
    }

    public final void LIZIZ() {
        Long lValueOf;
        int i;
        DuxImageView duxImageView = this.e;
        DuxTextView duxTextView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIv");
            duxImageView = null;
        }
        Aweme aweme = this.g;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        duxImageView.setSelected(aweme.isCollected());
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectTv");
            duxTextView2 = null;
        }
        Aweme aweme2 = this.g;
        if (aweme2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme2 = null;
        }
        AwemeStatistics statistics = aweme2.getStatistics();
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getCollectCount());
        } else {
            lValueOf = null;
        }
        duxTextView2.setText(CommonUtilsKt.LJFF(lValueOf, new ALambdaS852S0100000_21(this, 833)));
        DuxImageView duxImageView2 = this.e;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIv");
            duxImageView2 = null;
        }
        if (duxImageView2.isSelected()) {
            i = R.string.__res_0x7f11780e;
        } else {
            i = R.string.__res_0x7f11781a;
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
            linearLayout = null;
        }
        C0ZHL c0zhl = this.i;
        if (c0zhl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
            c0zhl = null;
        }
        Context context = c0zhl.LIZ;
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.f;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectTv");
        } else {
            duxTextView = duxTextView3;
        }
        objArr[0] = duxTextView.getText();
        linearLayout.setContentDescription(context.getString(i, objArr));
    }

    public AiOriginalCollectPresenter(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = enterFrom;
        this.b = CommonUtilsKt.LJJIIZ(AFLambdaS326S0000000_28.get$arr$(490));
        this.c = new CollectActionPresenter();
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        Aweme aweme = this.g;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (aweme.isCollected()) {
            aweme.setCollectStatus(0);
        } else {
            DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
            aweme.setCollectStatus(1);
        }
        AwemeService.LJIJI().LJIIJ(aweme.getCollectStatus(), aweme);
    }

    @Override // X.C1EIE
    public final void K(String awemeId, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        LIZIZ();
    }

    @Override // X.C0Z9U
    public final void LIZ(C0ZHL context, Aweme aweme, ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0ZHL c0zhl = null;
        if ((constraintLayout instanceof ConstraintLayout) && constraintLayout != null) {
            this.h = constraintLayout;
            this.c.appendExtraParam("no_extra_height", Boolean.FALSE);
            this.c.setEnterFrom("ai_original_page");
            this.c.setShowUnCollectToast(false);
            this.c.LJJ(this);
            ConstraintLayout constraintLayout2 = this.h;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.pfa);
            LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNull(linearLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS34S0200000_21(linearLayout, this, 43));
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            this.d = linearLayout;
            ConstraintLayout constraintLayout3 = this.h;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.mrv);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.e = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            ConstraintLayout constraintLayout4 = this.h;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout4 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout4, R.id._1yo_res_0x7f0ab5a3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (aweme == null) {
                return;
            }
            this.g = aweme;
            if (C1068590dny.LIZ(context.LIZJ) == null || C1016103rQ.LIZ(context.LIZJ) == null) {
                return;
            }
            this.i = context;
            LIZIZ();
            IAwemeCollectEventDispatcher iAwemeCollectEventDispatcher = (IAwemeCollectEventDispatcher) this.b.getValue();
            Aweme aweme2 = this.g;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme2 = null;
            }
            String aid = aweme2.getAid();
            if (aid == null) {
                aid = "";
            }
            C0ZHL c0zhl2 = this.i;
            if (c0zhl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
            } else {
                c0zhl = c0zhl2;
            }
            LifecycleOwner viewLifecycleOwner = c0zhl.LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            iAwemeCollectEventDispatcher.LIZIZ(aid, this, viewLifecycleOwner);
        }
    }
}
