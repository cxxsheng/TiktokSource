package com.ss.android.ugc.aweme.recuser.core.item.view.horizontal;

import X.C0XNL;
import X.C105L;
import X.C105M;
import X.C105T;
import X.C1146250fpE;
import X.C192285104i;
import X.C19343610fH;
import X.C556160Lkp;
import X.C821120W2x;
import X.InterfaceC19333710dg;
import X.InterfaceC19353310gq;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserHorizontalContactItemView extends RecUserHorizontalThirdPartyItemView<C105L> {
    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZIZ() {
        C105L mData = getMData();
        if (mData != null && getMShownIds().add(mData.id())) {
            C19343610fH c19343610fH = C19343610fH.LIZIZ;
            c19343610fH.LJIIIIZZ().LIZJ();
            C105T mobService = c19343610fH.getMobService();
            C1146250fpE c1146250fpE = new C1146250fpE();
            c1146250fpE.LIZJ(getMEnterFrom());
            c1146250fpE.LIZIZ("show");
            mobService.LIZIZ(c1146250fpE.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalThirdPartyItemView
    public final void LIZLLL() {
        super.LIZLLL();
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        InterfaceC19333710dg interfaceC19333710dgLIZ = c19343610fH.LIZ();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_relation_horizontal_rec_user_contact_cell");
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ(getMEnterFrom());
        c1146250fpE.LJ("default");
        C821120W2x c821120W2x = new C821120W2x(context, tokenCertWith, c1146250fpE.LIZ());
        c821120W2x.LIZLLL = new InterfaceC19353310gq() { // from class: X.105S
            @Override // X.InterfaceC19353310gq
            public final void onFail() {
            }

            @Override // X.InterfaceC19353310gq
            public final void onSuccess() {
                C105L mData = this.LIZ.getMData();
                if (mData != null) {
                    IUserService iUserService = C556160Lkp.LIZ;
                    User user = new User();
                    user.setUid(mData.id());
                    iUserService.LJIJJLI(user);
                }
            }
        };
        c821120W2x.LJ = true;
        c821120W2x.LJFF = true;
        c821120W2x.LJI = true;
        interfaceC19333710dgLIZ.LJIIJ(c821120W2x.LIZ());
        C105T mobService = c19343610fH.getMobService();
        C1146250fpE c1146250fpE2 = new C1146250fpE();
        c1146250fpE2.LIZJ(getMEnterFrom());
        c1146250fpE2.LIZIZ("click");
        mobService.LIZIZ(c1146250fpE2.LIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserHorizontalContactItemView(C192285104i recUserContext) {
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalThirdPartyItemView
    public final void LJ(C105M data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(data);
        IUserService iUserService = C556160Lkp.LIZ;
        User user = new User();
        user.setUid(data.id());
        iUserService.LJIJJLI(user);
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        c19343610fH.LJIIIIZZ().LIZIZ();
        C105T mobService = c19343610fH.getMobService();
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ(getMEnterFrom());
        c1146250fpE.LIZIZ("close");
        mobService.LIZIZ(c1146250fpE.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalThirdPartyItemView
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final void LIZ(C105L data) {
        SmartAvatarImageView avatarImageView;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZ(data);
        AvatarImageWithVerify mAvatarIv = getMAvatarIv();
        if (mAvatarIv != null && (avatarImageView = mAvatarIv.getAvatarImageView()) != null && (hierarchy = avatarImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(getRecUserContext().b.LJ.LJIILIIL.LIZLLL, ScalingUtils.ScaleType.CENTER);
        }
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalThirdPartyItemView, com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.RecUserHorizontalContactItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_horizontal_RecUserHorizontalContactItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
