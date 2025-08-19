package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.author;

import X.AbstractC1071590dso;
import X.AbstractC2309008uT;
import X.C0LNI;
import X.C1069460dpN;
import X.C1305804x3;
import X.C19442610vF;
import X.C2308808uR;
import X.C2308908uS;
import X.InterfaceC1068150dnG;
import X.InterfaceC1296730jjw;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailFollowBtnExperiment;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.SlidesFollowUserButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class AuthorPresenter extends AbstractC1071590dso {
    public View i;
    public SmartAvatarImageView j;
    public DuxTextView k;
    public SlidesFollowUserButton l;

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f7745m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1069460dpN.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 53), null);
    public final OwnerViewModelLazy n = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 52), null);
    public final Lazy o = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 51));
    public boolean p;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        boolean z;
        Aweme awemeLJJJI = LJJJI();
        User author = awemeLJJJI.getAuthor();
        if (author == null) {
            ViewExtensionsKt.makeGone(LJJIFFI());
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(LJJIFFI());
        View view = this.i;
        SlidesFollowUserButton slidesFollowUserButton = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vProfile");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 229));
        SmartAvatarImageView smartAvatarImageView = this.j;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS16S0200000_2(smartAvatarImageView, this, 230));
        SmartAvatarImageView smartAvatarImageView2 = this.j;
        if (smartAvatarImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView2 = null;
        }
        FrescoHelper.LIZJ(smartAvatarImageView2, author.getAvatarThumb());
        DuxTextView duxTextView = this.k;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
            duxTextView = null;
        }
        duxTextView.setText(UserNameUtils.LIZIZ(author, ""));
        if (!awemeLJJJI.isAd() && CommonAdDataBaseUtils.LJJJLIIL(awemeLJJJI)) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        if (z) {
            SlidesFollowUserButton slidesFollowUserButton2 = this.l;
            if (slidesFollowUserButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFollow");
            } else {
                slidesFollowUserButton = slidesFollowUserButton2;
            }
            ViewExtensionsKt.makeGone(slidesFollowUserButton);
        } else {
            SlidesFollowUserButton slidesFollowUserButton3 = this.l;
            if (slidesFollowUserButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFollow");
            } else {
                slidesFollowUserButton = slidesFollowUserButton3;
            }
            ViewExtensionsKt.LJIIIIZZ(slidesFollowUserButton);
            ((C19442610vF) this.o.getValue()).LJ(author);
        }
        ((LargeScreenPageVM) this.n.getValue()).e.LIZLLL(getOwner(), new C1305804x3(new ALambdaS908S0100000_24(this, 31)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.i = LJJII(R.id._39u_res_0x7f0ac401);
        this.j = (SmartAvatarImageView) LJJII(R.id.iv_avatar);
        this.k = (DuxTextView) LJJII(R.id.w0m);
        this.l = (SlidesFollowUserButton) LJJII(R.id.ch8);
        SlidesFollowUserButton slidesFollowUserButton = null;
        if (((Boolean) PhotoDetailFollowBtnExperiment.LIZ.getValue()).booleanValue()) {
            SlidesFollowUserButton slidesFollowUserButton2 = this.l;
            if (slidesFollowUserButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFollow");
                slidesFollowUserButton2 = null;
            }
            slidesFollowUserButton2.setTheme(2);
        } else {
            SlidesFollowUserButton slidesFollowUserButton3 = this.l;
            if (slidesFollowUserButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFollow");
                slidesFollowUserButton3 = null;
            }
            slidesFollowUserButton3.setTheme(1);
        }
        Context context = getContext();
        SmartAvatarImageView smartAvatarImageView = this.j;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView = null;
        }
        int iLIZLLL = LargeFontStyleHelper.Attr.LIZLLL(context);
        Intrinsics.checkNotNullParameter(smartAvatarImageView, "<this>");
        ViewUtilsKt.LJIIJJI(iLIZLLL, iLIZLLL, smartAvatarImageView);
        DuxTextView duxTextView = this.k;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
            duxTextView = null;
        }
        ViewUtilsKt.LJIIIZ(duxTextView, Integer.valueOf(LargeFontStyleHelper.Attr.LJ(context)));
        SlidesFollowUserButton slidesFollowUserButton4 = this.l;
        if (slidesFollowUserButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnFollow");
            slidesFollowUserButton4 = null;
        }
        ViewUtilsKt.LJIIIZ(slidesFollowUserButton4.getTextView(), Integer.valueOf(LargeFontStyleHelper.Attr.LIZIZ(context)));
        SlidesFollowUserButton slidesFollowUserButton5 = this.l;
        if (slidesFollowUserButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnFollow");
            slidesFollowUserButton5 = null;
        }
        int iLIZJ = LargeFontStyleHelper.Attr.LIZJ(context);
        Intrinsics.checkNotNullParameter(slidesFollowUserButton5, "<this>");
        ViewUtilsKt.LJIIJJI(iLIZJ, -1, slidesFollowUserButton5);
        SlidesFollowUserButton slidesFollowUserButton6 = this.l;
        if (slidesFollowUserButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnFollow");
        } else {
            slidesFollowUserButton = slidesFollowUserButton6;
        }
        ViewUtilsKt.LJIIJ(LargeFontStyleHelper.Attr.LIZ(context), slidesFollowUserButton);
    }

    public final void LJJJJ(String method) {
        C0LNI c0lni;
        InterfaceC1296730jjw helper;
        if (this.p) {
            DuxToast.showText(getContext(), R.string.__res_0x7f110287);
            return;
        }
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        Aweme awemeLJJJI = LJJJI();
        User author = awemeLJJJI.getAuthor();
        if (author == null) {
            return;
        }
        ChainLifecycleOwner chainLifecycleOwnerLJJIJIIJIL = LJJIJIIJIL();
        if ((chainLifecycleOwnerLJJIJIIJIL instanceof C0LNI) && (c0lni = (C0LNI) chainLifecycleOwnerLJJIJIIJIL) != null && (helper = c0lni.getHelper()) != null) {
            helper.f(awemeLJJJI, method);
        } else {
            C2308908uS c2308908uSLIZ = C2308808uR.LIZ(getContext(), author.getUid());
            String secUid = author.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            c2308908uSLIZ.LIZLLL(secUid);
            c2308908uSLIZ.LIZIZ(slidesDetailParamsLJJIJL.getEventType(), "enter_from");
            c2308908uSLIZ.LIZIZ(awemeLJJJI.getRequestId(), "enter_from_request_id");
            c2308908uSLIZ.LIZIZ(awemeLJJJI.getAid(), "id");
            c2308908uSLIZ.LIZIZ(awemeLJJJI.getAid(), "source_aid");
            c2308908uSLIZ.LIZIZ(Integer.valueOf(awemeLJJJI.getAwemeType()), "extra_aweme_type");
            AbstractC2309008uT.LIZ(c2308908uSLIZ, null, 3);
        }
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJLL(slidesDetailParamsLJJIJL.getPageType(), awemeLJJJI);
        enterPersonalDetailEvent.LJJJJIZL(method);
        enterPersonalDetailEvent.LJJLI = awemeLJJJI.getAuthorUid();
        enterPersonalDetailEvent.LJIJJ(LJJIL(), new String[0]);
        enterPersonalDetailEvent.post();
        C1069460dpN c1069460dpN = (C1069460dpN) this.f7745m.getValue();
        c1069460dpN.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        c1069460dpN.a.setValue(method);
    }
}
