package com.ss.android.ugc.aweme.profile.page.delegate;

import X.C018R;
import X.C0XZC;
import X.C10TZ;
import X.C1682830tmg;
import X.C19348110g0;
import X.C19350210gL;
import X.C19358210hd;
import X.C19361010i5;
import X.C787810Uoa;
import X.InterfaceC19289810Rx;
import X.InterfaceC19347310fs;
import X.InterfaceC19350310gM;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.lynx.IFeedLynxAdLightFeedbackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfilePageDelegateUser extends ProfilePageFragmentV2.ProfilePageDelegate {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(562));
    public Aweme LIZLLL;

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Aweme LJ() {
        return this.LIZLLL;
    }

    public final UserPandaFragment LJIIZILJ() {
        return (UserPandaFragment) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = aweme;
        LJIIZILJ().Uj(aweme);
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJJI(boolean z) {
        if (!z) {
            LJIIZILJ().s = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIILIIL(boolean z) {
        if (z) {
            IFeedLynxAdLightFeedbackService iFeedLynxAdLightFeedbackServiceLIZIZ = FeedLynxAdLightFeedbackServiceImpl.LIZIZ();
            if (iFeedLynxAdLightFeedbackServiceLIZIZ != null) {
                iFeedLynxAdLightFeedbackServiceLIZIZ.LIZ();
            }
            C787810Uoa.LIZJ(hashCode(), ConvertPageType.PERSONAL_PAGE);
            C787810Uoa.LIZIZ(hashCode());
            return;
        }
        C787810Uoa.LIZ(hashCode());
        C787810Uoa.LJ(hashCode(), ConvertPageType.PERSONAL_PAGE);
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIL(boolean z) {
        Bundle arguments;
        ProfileTabManager profileTabManagerLJIILJJIL;
        InterfaceC19289810Rx interfaceC19289810Rx;
        if (this.LIZLLL != null && z) {
            InterfaceC19350310gM interfaceC19350310gM = this.LIZ;
            if (interfaceC19350310gM == null) {
                arguments = null;
            } else {
                arguments = ((C19350210gL) interfaceC19350310gM).LIZ.getArguments();
            }
            LJIJ(arguments);
            if (C018R.LIZ) {
                C19361010i5 c19361010i5 = new C19361010i5(false, "other_homepage");
                C19348110g0.LIZIZ = c19361010i5;
                c19361010i5.LIZ.LIZIZ();
                c19361010i5.LIZ.LIZ(null, "event_user_swipe_begin");
            }
            LJIIZILJ().WV(this.LIZLLL);
            LJIIZILJ().s = true;
            UserPandaFragment userPandaFragmentLJIIZILJ = LJIIZILJ();
            Aweme aweme = this.LIZLLL;
            Intrinsics.checkNotNull(aweme);
            userPandaFragmentLJIIZILJ.MV(aweme.getAuthor());
            C10TZ c10tz = LJIIZILJ().f;
            if (c10tz != null && (profileTabManagerLJIILJJIL = c10tz.LJIILJJIL()) != null && (interfaceC19289810Rx = (InterfaceC19289810Rx) profileTabManagerLJIILJJIL.LJ(InterfaceC19289810Rx.class)) != null) {
                interfaceC19289810Rx.Pb0();
            }
            Aweme aweme2 = this.LIZLLL;
            Intrinsics.checkNotNull(aweme2);
            C1682830tmg.LIZ(aweme2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(boolean r20) {
        /*
            r19 = this;
            r2 = 0
            r8 = 2
            r1 = 1
            r3 = r20
            r4 = r19
            if (r3 == 0) goto La4
            X.10gM r0 = r4.LIZ
            if (r0 != 0) goto Lda
            r6 = r2
        Le:
            java.lang.String r5 = ""
            if (r6 != 0) goto Ld2
            r11 = r5
        L13:
            com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment r0 = r4.LJIIZILJ()
            r0.TV(r1)
            com.bytedance.android.btm.api.BtmSDK r6 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment r7 = r4.LJIIZILJ()
            com.bytedance.android.btm.api.model.PageShowParams r0 = new com.bytedance.android.btm.api.model.PageShowParams
            r0.<init>()
            r0.setReuse(r1)
            r6.onPageShow(r7, r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r10 = r4.LIZLLL
            androidx.fragment.app.FragmentActivity r9 = r4.LIZJ()
            com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment r16 = r4.LJIIZILJ()
            java.lang.String r12 = r4.LJFF()
            if (r9 == 0) goto La4
            if (r10 == 0) goto La4
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            r7 = 0
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            boolean r0 = com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils.useLynxContainer(r0)
            if (r0 != 0) goto L87
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            int r0 = r0.getProfileWithWebview()
            if (r0 == r1) goto L68
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            int r0 = r0.getProfileWithWebview()
            if (r0 != r8) goto L87
        L68:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            int r0 = r0.getProfileWithWebview()
            if (r0 != r1) goto L73
            r7 = 1
        L73:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            java.lang.String r0 = r0.getMicroAppUrl()
            java.lang.String r5 = com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils.appendToAdParams(r0, r10, r5)
            X.1Dcl r0 = X.C2264041Dcl.LIZIZ
            boolean r0 = r0.LJIIJ(r9, r5, r7)
            if (r0 != 0) goto La4
        L87:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.settings.ProfileOpenSecondPageSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbf
            com.bytedance.android.btm.api.model.PageFinder r5 = com.bytedance.android.btm.api.model.PageFinder.via(r16)
            java.lang.String r0 = "c366460.d75972"
            java.lang.String r13 = r6.createJumpSourceBtmToken(r0, r5, r2)
            X.1Dcl r8 = X.C2264041Dcl.LIZIZ
            r8.LIZIZ(r9, r10, r11, r12, r13)
        La4:
            com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment r4 = r4.LJIIZILJ()
            r4.setUserVisibleHint(r3)
            r4.TV(r3)
            if (r3 == 0) goto Le4
            com.bytedance.android.btm.api.BtmSDK r3 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            r2 = 0
            com.bytedance.android.btm.api.model.PageShowParams r0 = new com.bytedance.android.btm.api.model.PageShowParams
            r0.<init>()
            r0.setReuse(r1)
            r3.onPageShow(r4, r2, r0)
            return
        Lbf:
            androidx.lifecycle.Lifecycle r0 = r16.getLifecycle()
            X.10gI r13 = new X.10gI
            r14 = r9
            r15 = r10
            r17 = r11
            r18 = r12
            r13.<init>()
            r0.addObserver(r13)
            goto La4
        Ld2:
            java.lang.String r0 = "BUNDLE_KEY_EVENT_TYPE"
            java.lang.String r11 = r6.getString(r0, r5)
            goto L13
        Lda:
            X.10gL r0 = (X.C19350210gL) r0
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2 r0 = r0.LIZ
            android.os.Bundle r6 = r0.getArguments()
            goto Le
        Le4:
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            r0.onPageHide(r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.page.delegate.ProfilePageDelegateUser.LJIIJ(boolean):void");
    }

    public final void LJIJ(Bundle bundle) {
        String string;
        LJIIZILJ().CV();
        Bundle arguments = LJIIZILJ().getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("profile_from", "feed_detail");
        arguments.putString("previous_page", "homepage_hot");
        if (bundle == null) {
            string = "";
        } else {
            arguments.putInt("from_recommend_card", bundle.getInt("from_recommend_card", 0));
            arguments.putString("mate_card_type", bundle.getString("mate_card_type", ""));
            arguments.putBoolean("from_rec_large_card", bundle.getBoolean("from_rec_large_card"));
            arguments.putString("account_type", bundle.getString("account_type", ""));
            string = bundle.getString("BUNDLE_KEY_EVENT_TYPE", "");
        }
        arguments.getString("related_gid", "");
        try {
            LJIIZILJ().setArguments(arguments);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro204", "ubun", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateBundle e: ");
            sb.append(e);
            ALog.e("ProfilePageDelegateUser", StringBuilderCache.release(sb));
        }
        LJIIZILJ().XV(LJFF());
        LJIIZILJ().setEventType(string);
        LJIIZILJ().getClass();
        UserPandaFragment userPandaFragmentLJIIZILJ = LJIIZILJ();
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            aweme.getAid();
        }
        userPandaFragmentLJIIZILJ.getClass();
        UserPandaFragment userPandaFragmentLJIIZILJ2 = LJIIZILJ();
        int iLIZ = C19358210hd.LIZ(LJIIZILJ().N);
        userPandaFragmentLJIIZILJ2.f11914O.LJIIIIZZ = Integer.valueOf(iLIZ);
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Fragment LJII(Bundle bundle, Aweme aweme) {
        LJIIZILJ().u = new InterfaceC19347310fs() { // from class: X.10gJ
            @Override // X.InterfaceC19347310fs
            public final void onPause() {
                C787810Uoa.LIZ(this.LIZ.hashCode());
            }

            @Override // X.InterfaceC19347310fs
            public final void onResume() {
                C787810Uoa.LIZIZ(this.LIZ.hashCode());
            }
        };
        UserPandaFragment userPandaFragmentLJIIZILJ = LJIIZILJ();
        C0XZC c0xzc = new C0XZC() { // from class: X.10gK
            @Override // X.C0XZC
            public final void onBack() {
                this.LIZ.LJIILJJIL();
            }
        };
        userPandaFragmentLJIIZILJ.getClass();
        userPandaFragmentLJIIZILJ.j = c0xzc;
        LJIJ(bundle);
        return LJIIZILJ();
    }
}
