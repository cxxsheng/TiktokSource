package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.vp;

import X.AbstractC19258810Fz;
import X.C0VSS;
import X.C14KB;
import X.C16EP;
import X.C19257710Fo;
import X.C19258010Fr;
import X.C19258310Fu;
import X.C1AI0;
import X.C1AIX;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ActionVHPresenter extends AbstractC19258810Fz {
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f7731m;
    public final DuxTextView n;
    public final Lazy o;
    public final Lazy p;

    @Override // X.AbstractC19258810Fz
    public final void LJFF() {
        super.LJFF();
        ViewExtensionsKt.makeGone(this.l);
        ((C19257710Fo) this.o.getValue()).a.removeObserver((Observer) this.p.getValue());
    }

    @Override // X.AbstractC19258810Fz
    public final void LIZLLL() {
        Long lValueOf;
        ViewExtensionsKt.LJIIIIZZ(this.l);
        ViewExtensionsKt.LJIIIIZZ(this.f7731m);
        ViewExtensionsKt.LJIIIIZZ(this.n);
        if (this.c.isDarkMode()) {
            ViewUtilsKt.LJI(R.color.__res_0x7f061197, this.n);
        } else {
            ViewUtilsKt.LJI(R.color.__res_0x7f061187, this.n);
        }
        Aweme aweme = this.i;
        if (aweme != null) {
            ImageView imageView = this.f7731m;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 226));
            DuxTextView duxTextView = this.n;
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                lValueOf = Long.valueOf(statistics.getDiggCount());
            } else {
                lValueOf = null;
            }
            duxTextView.setText(CommonUtilsKt.LJFF(lValueOf, AFLambdaS324S0000000_26.get$arr$(17)));
            this.f7731m.setVisibility(0);
            this.f7731m.setBackground(ContextCompat.getDrawable(this.b.getContext(), R.drawable.__res_0x7f0841d0));
            LJIIIIZZ(C19258010Fr.LIZ(aweme));
        }
        ((C19257710Fo) this.o.getValue()).a.observe(this.c.getFragment().getViewLifecycleOwner(), (Observer) this.p.getValue());
    }

    public final void LJII() {
        Aweme aweme = this.i;
        if (aweme == null) {
            return;
        }
        AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.05OQ
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.LJII();
            }
        };
        if (!AccountProxyService.userService().isLogin()) {
            Context context = this.e;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aweme.getAid());
            c0vss.LIZ.putString("log_pb", C14KB.LIZIZ(null, aweme.getAid()));
            AccountProxyService.showLogin(context, "book_detail", "click_like", c0vss.LIZ, onLoginCallback);
            return;
        }
        if (aweme.getUserDigg() == 0) {
            if (aweme.isCanPlay() && !aweme.isDelete()) {
                if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                    DmtToast.makeNeutralToast(this.e, R.string.__res_0x7f116c94).show();
                    return;
                } else {
                    LJIIIIZZ(true);
                    LJI(aweme, true);
                    return;
                }
            }
            DmtToast.makeNeutralToast(this.e, R.string.__res_0x7f115056).show();
            return;
        }
        LJIIIIZZ(false);
        LJI(aweme, false);
    }

    public final void LJIIIIZZ(boolean z) {
        AwemeStatistics statistics;
        this.f7731m.setSelected(z);
        Aweme aweme = this.i;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            this.n.setText(CommonUtilsKt.LJFF(Long.valueOf(statistics.getDiggCount()), AFLambdaS324S0000000_26.get$arr$(18)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionVHPresenter(View itemView, C1AIX vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mgh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f7731m = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1h__res_0x7f0ab30d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(vhContext, 38));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 37));
    }

    public final void LJI(Aweme aweme, boolean z) {
        C19257710Fo.Yk1((C19257710Fo) this.o.getValue(), aweme, C16EP.LIZ("book_detail"));
        C19258310Fu c19258310Fu = new C19258310Fu(LearningScene.ID.LEARNING);
        c19258310Fu.LIZJ = "homepage_learn";
        c19258310Fu.LIZLLL = 31;
        LearningScene learningSceneLIZ = c19258310Fu.LIZ();
        String authorUid = aweme.getAuthorUid();
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        LearningMob.LIZLLL(learningSceneLIZ, aweme, z, "small_card", authorUid, null, c1ai0.getRouteParams().b, c1ai0.getRouteParams().c, 72);
    }
}
