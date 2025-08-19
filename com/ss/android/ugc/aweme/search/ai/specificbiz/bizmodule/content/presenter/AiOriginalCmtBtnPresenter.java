package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter;

import X.C0K24;
import X.C0Z6W;
import X.C0Z9U;
import X.C0ZHL;
import X.C1016103rQ;
import X.C1048150dH0;
import X.C1068390dne;
import X.C1068530dns;
import X.C1068590dny;
import X.C1072130dtg;
import X.InterfaceC1068550dnu;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AiOriginalCmtBtnPresenter implements C0Z9U {
    public final InterfaceC1068550dnu a;
    public LinearLayout b;
    public DuxTextView c;
    public ConstraintLayout d;
    public Aweme e;
    public C0ZHL f;
    public C1068530dns g;
    public C1068390dne h;

    public final void LIZIZ(long j) {
        DuxTextView duxTextView = this.c;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTv");
            duxTextView = null;
        }
        duxTextView.setText(CommonUtilsKt.LJFF(Long.valueOf(j), new ALambdaS855S0100000_24(this, 697)));
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentContainer");
            linearLayout = null;
        }
        C0ZHL c0zhl = this.f;
        if (c0zhl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
            c0zhl = null;
        }
        Context context = c0zhl.LIZ;
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.c;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTv");
        } else {
            duxTextView2 = duxTextView3;
        }
        objArr[0] = duxTextView2.getText();
        linearLayout.setContentDescription(context.getString(R.string.__res_0x7f117810, objArr));
    }

    public AiOriginalCmtBtnPresenter(String enterFrom, C0Z6W c0z6w) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = c0z6w;
    }

    @Override // X.C0Z9U
    public final void LIZ(C0ZHL context, Aweme aweme, ConstraintLayout constraintLayout) {
        long commentCount;
        Intrinsics.checkNotNullParameter(context, "context");
        C0ZHL c0zhl = null;
        if ((constraintLayout instanceof ConstraintLayout) && constraintLayout != null) {
            this.d = constraintLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.pfk);
            LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNull(linearLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS37S0200000_24(this, linearLayout, 84));
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            this.b = linearLayout;
            ConstraintLayout constraintLayout2 = this.d;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout2 = null;
            }
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.mr4), "findViewById(...)");
            ConstraintLayout constraintLayout3 = this.d;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id._1y6_res_0x7f0ab5b5);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (aweme == null) {
                return;
            }
            this.e = aweme;
            this.f = context;
            C1068530dns c1068530dnsLIZ = C1068590dny.LIZ(context.LIZJ);
            if (c1068530dnsLIZ == null) {
                return;
            }
            this.g = c1068530dnsLIZ;
            C0ZHL c0zhl2 = this.f;
            if (c0zhl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                c0zhl2 = null;
            }
            C1068390dne c1068390dneLIZ = C1016103rQ.LIZ(c0zhl2.LIZJ);
            if (c1068390dneLIZ == null) {
                return;
            }
            this.h = c1068390dneLIZ;
            Aweme aweme2 = this.e;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme2 = null;
            }
            AwemeStatistics statistics = aweme2.getStatistics();
            if (statistics != null) {
                commentCount = statistics.getCommentCount();
            } else {
                commentCount = 0;
            }
            LIZIZ(commentCount);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLJ();
            C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
            C0ZHL c0zhl3 = this.f;
            if (c0zhl3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                c0zhl3 = null;
            }
            c1048150dH0.LIZJ(c0zhl3.LIZIZ.getViewLifecycleOwner(), new AObjectS162S0100000_24(this, 128));
            C1068390dne c1068390dne = this.h;
            if (c1068390dne == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                c1068390dne = null;
            }
            C1072130dtg<Integer> c1072130dtg = c1068390dne.j;
            C0ZHL c0zhl4 = this.f;
            if (c0zhl4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
            } else {
                c0zhl = c0zhl4;
            }
            LifecycleOwner viewLifecycleOwner = c0zhl.LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1072130dtg.LJI(viewLifecycleOwner, new ALambdaS908S0100000_24(this, 609), new C0K24(new ALambdaS908S0100000_24(this, 610)));
        }
    }
}
