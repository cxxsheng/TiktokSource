package com.ss.android.ugc.aweme.recuser.core.item.view.vertical;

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
import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserContactItemView extends RecUserThirdPartyItemView<C105L> {
    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZIZ() {
        if (getData() != null && getMobParams().LJJIFFI.add(getShownId())) {
            C19343610fH c19343610fH = C19343610fH.LIZIZ;
            c19343610fH.LJIIIIZZ().LIZJ();
            C105T mobService = c19343610fH.getMobService();
            C1146250fpE c1146250fpE = new C1146250fpE();
            String enterFrom = getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            c1146250fpE.LIZJ(enterFrom);
            c1146250fpE.LIZIZ("show");
            mobService.LIZIZ(c1146250fpE.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserThirdPartyItemView
    public final void LIZLLL() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            C19343610fH c19343610fH = C19343610fH.LIZIZ;
            InterfaceC19333710dg interfaceC19333710dgLIZ = c19343610fH.LIZ();
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_relation_rec_user_contact_cell");
            C1146250fpE c1146250fpE = new C1146250fpE();
            String enterFrom = getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "recommend_contact";
            }
            c1146250fpE.LIZJ(enterFrom);
            c1146250fpE.LJ("follow_card");
            C821120W2x c821120W2x = new C821120W2x(currentActivity, tokenCertWith, c1146250fpE.LIZ());
            c821120W2x.LIZLLL = new InterfaceC19353310gq() { // from class: X.105R
                @Override // X.InterfaceC19353310gq
                public final void onFail() {
                }

                @Override // X.InterfaceC19353310gq
                public final void onSuccess() {
                    C105L data;
                    if (!TextUtils.equals(this.LIZ.getMobParams().LIZ, "relation_common_node_page") && (data = this.LIZ.getData()) != null) {
                        IUserService iUserService = C556160Lkp.LIZ;
                        User user = new User();
                        user.setUid(data.id());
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
            String enterFrom2 = getEnterFrom();
            if (enterFrom2 == null) {
                enterFrom2 = "";
            }
            c1146250fpE2.LIZJ(enterFrom2);
            c1146250fpE2.LIZIZ("click");
            mobService.LIZIZ(c1146250fpE2.LIZ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserContactItemView(C192285104i recUserContext) {
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserThirdPartyItemView, com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.RecUserContactItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_RecUserContactItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserThirdPartyItemView
    public final void LJ(C105M data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(data);
        getRecUserViewModel().f.LIZLLL = true;
        IUserService iUserService = C556160Lkp.LIZ;
        User user = new User();
        user.setUid(data.id());
        iUserService.LJIJJLI(user);
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        c19343610fH.LJIIIIZZ().LIZIZ();
        C105T mobService = c19343610fH.getMobService();
        C1146250fpE c1146250fpE = new C1146250fpE();
        String enterFrom = getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        c1146250fpE.LIZJ(enterFrom);
        c1146250fpE.LIZIZ("close");
        mobService.LIZIZ(c1146250fpE.LIZ());
    }
}
