package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1088680eKN;
import X.C1088690eKO;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1092630eQk;
import X.C1093160eRb;
import X.C1093440eS3;
import X.C1093450eS4;
import X.C1670810tTI;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
import com.ss.android.ugc.aweme.feed.experiment.JXPadAutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPAutoPlayModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int i = 0;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(328));
    public final LPPFeedbackAndControlSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPAutoPlayModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    public final boolean LJJJJL() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    public LPPAutoPlayModule() {
        LPPFeedbackAndControlSpace lPPFeedbackAndControlSpace;
        if (LJJJJL() && !((Boolean) JXPadAutoPlayExperiment.LIZIZ.getValue()).booleanValue()) {
            lPPFeedbackAndControlSpace = LPPFeedbackAndControlSpace.PRIORITY_AUTO_PLAY_PAD;
        } else {
            lPPFeedbackAndControlSpace = LPPFeedbackAndControlSpace.PRIORITY_AUTO_PLAY_PHONE;
        }
        this.h = lPPFeedbackAndControlSpace;
    }

    public final void LJJJIL() {
        boolean z;
        AutoPlayViewModel autoPlayViewModelLIZ = C1093450eS4.LIZ(LJIJ().LIZIZ());
        if (autoPlayViewModelLIZ != null && !autoPlayViewModelLIZ.Zk1()) {
            z = true;
        } else {
            z = false;
            if (autoPlayViewModelLIZ != null) {
            }
            C1093160eRb.LIZIZ(getAweme(), "long_press", z);
        }
        AutoPlayViewModel.cl1(autoPlayViewModelLIZ);
        C1093160eRb.LIZIZ(getAweme(), "long_press", z);
    }

    public final void LJJJJI() {
        Lazy lazy = FollowUpPlaybackSequenceSwitchExperiment.LIZ;
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZJ(LJIL().b, LJIL().f9894t)) {
            LJJIL();
            return;
        }
        if (Intrinsics.areEqual(LJIL().b, "homepage_mediumvideo") && C1092630eQk.LIZ) {
            LJJIL();
        } else if (LJJJJL()) {
            LJJIZ();
        } else {
            LJJJIL();
        }
    }

    public final void LJJIL() {
        String groupId;
        String groupId2;
        String authorUid = null;
        if (LJJJJIZL()) {
            RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ = C1093440eS3.LIZ(LJIJ().LIZIZ());
            if (revisitAutoPlayViewModelLIZ != null) {
                String enterFrom = getEnterFrom();
                String str = LJIL().f9894t;
                Aweme aweme = getAweme();
                if (aweme != null) {
                    groupId2 = aweme.getGroupId();
                } else {
                    groupId2 = null;
                }
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                }
                revisitAutoPlayViewModelLIZ.al1(enterFrom, str, groupId2, authorUid, false);
                return;
            }
            return;
        }
        RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ2 = C1093440eS3.LIZ(LJIJ().LIZIZ());
        if (revisitAutoPlayViewModelLIZ2 == null) {
            return;
        }
        String enterFrom2 = getEnterFrom();
        String str2 = LJIL().f9894t;
        Aweme aweme3 = getAweme();
        if (aweme3 != null) {
            groupId = aweme3.getGroupId();
        } else {
            groupId = null;
        }
        Aweme aweme4 = getAweme();
        if (aweme4 != null) {
            authorUid = aweme4.getAuthorUid();
        }
        revisitAutoPlayViewModelLIZ2.al1(enterFrom2, str2, groupId, authorUid, true);
    }

    public final void LJJIZ() {
        String aid;
        String authorUid;
        String requestId;
        LogPbBean logPbBean;
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(fragmentActivityLIZIZ);
        if (autoNextViewModelLIZ != null) {
            String enterFrom = getEnterFrom();
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            Aweme aweme3 = getAweme();
            if (aweme3 == null || (logPbBean = aweme3.logPb) == null || (requestId = logPbBean.getImprId()) == null) {
                Aweme aweme4 = getAweme();
                if (aweme4 != null) {
                    requestId = aweme4.getRequestId();
                } else {
                    requestId = null;
                }
            }
            autoNextViewModelLIZ.bl1("long_press", enterFrom, aid, authorUid, requestId);
        }
    }

    public final boolean LJJJJIZL() {
        QLiveData<Boolean> qLiveDataYk1;
        QLiveData<Boolean> qLiveDataYk12;
        Lazy lazy = FollowUpPlaybackSequenceSwitchExperiment.LIZ;
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZJ(LJIL().b, LJIL().f9894t)) {
            RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ = C1093440eS3.LIZ(LJIJ().LIZIZ());
            if (revisitAutoPlayViewModelLIZ == null || (qLiveDataYk12 = revisitAutoPlayViewModelLIZ.Yk1()) == null) {
                return false;
            }
            return Intrinsics.areEqual(qLiveDataYk12.getValue(), Boolean.TRUE);
        }
        if (Intrinsics.areEqual(LJIL().b, "homepage_mediumvideo") && C1092630eQk.LIZ) {
            RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ2 = C1093440eS3.LIZ(LJIJ().LIZIZ());
            if (revisitAutoPlayViewModelLIZ2 == null || (qLiveDataYk1 = revisitAutoPlayViewModelLIZ2.Yk1()) == null) {
                return false;
            }
            return Intrinsics.areEqual(qLiveDataYk1.getValue(), Boolean.TRUE);
        }
        if (LJJJJL()) {
            C1670810tTI c1670810tTI = AutoNextViewModel.e;
            FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
            c1670810tTI.getClass();
            AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(fragmentActivityLIZIZ);
            if (autoNextViewModelLIZ == null || !autoNextViewModelLIZ.Zk1()) {
                return false;
            }
        } else {
            AutoPlayViewModel autoPlayViewModelLIZ = C1093450eS4.LIZ(LJIJ().LIZIZ());
            if (autoPlayViewModelLIZ == null || !autoPlayViewModelLIZ.Zk1()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIJZLJL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1088690eKO c1088690eKOLIZ = C1088680eKN.LIZ(context, LJIL());
        c1088690eKOLIZ.D1(R.drawable.__res_0x7f082e48, false);
        c1088690eKOLIZ.I1("自动连播");
        if (LJJJJIZL()) {
            c1088690eKOLIZ.H1(R.drawable.__res_0x7f082e48);
        } else {
            c1088690eKOLIZ.D1(R.drawable.__res_0x7f082e48, false);
        }
        LJJIJL(c1088690eKOLIZ, new ALambdaS908S0100000_24(this, 408));
        return c1088690eKOLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f082e48);
        c1090720eNfLIZ.L1("自动连播");
        if (LJJJJIZL()) {
            c1090720eNfLIZ.H1(R.drawable.__res_0x7f082e48);
        } else {
            c1090720eNfLIZ.E1(R.drawable.__res_0x7f082e48);
        }
        LJJIJL(c1090720eNfLIZ, new ALambdaS908S0100000_24(this, 409));
        return c1090720eNfLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIII(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r5) {
        /*
            r4 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r0 = r4.LJIJ()
            androidx.fragment.app.FragmentActivity r2 = r0.LIZIZ()
            boolean r0 = r4.LJJJJL()
            r3 = 0
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r1 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r1.LJII()
            if (r0 != 0) goto L2b
            boolean r0 = r1.LJIILJJIL()
            if (r0 != 0) goto L2b
            r4.getEnterFrom()
            boolean r0 = X.C1093170eRc.LIZJ()
            if (r0 == 0) goto L33
        L2b:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 != 0) goto L35
            boolean r0 = r2 instanceof X.AnonymousClass1463
            if (r0 != 0) goto L35
        L33:
            r3 = 8
        L35:
            return r3
        L36:
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r4.LJIL()
            java.lang.String r1 = r0.b
            java.lang.String r0 = "homepage_mediumvideo"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L49
            boolean r0 = X.C1092630eQk.LIZ
            if (r0 == 0) goto L49
            return r3
        L49:
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r2 = r4.LJIL()
            java.lang.String r0 = "lppParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp.LIZ()
            if (r0 == 0) goto L91
            java.lang.String r1 = r2.b
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L76
            java.lang.String r1 = r2.b
            java.lang.String r0 = "search_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L76
            java.lang.String r1 = r2.b
            java.lang.String r0 = "search_experience"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L91
        L76:
            java.lang.String r1 = r2.i
            java.lang.String r0 = "search_result_video_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8a
            java.lang.String r1 = r2.i
            java.lang.String r0 = "search_result_all_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L91
        L8a:
            com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum r1 = r2.c
            com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum r0 = com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum.SEARCH_INNER
            if (r1 != r0) goto L91
            return r3
        L91:
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment.LIZ()
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r4.LJIL()
            java.lang.String r1 = r0.b
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r4.LJIL()
            java.lang.String r0 = r0.f9894t
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment.LIZJ(r1, r0)
            if (r0 == 0) goto Laa
            return r3
        Laa:
            X.0M0g r1 = X.AbstractC21647719h2.w
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r0 = r4.LJIJ()
            androidx.fragment.app.FragmentActivity r0 = r0.LIZIZ()
            r1.getClass()
            X.19h2 r0 = X.C565630M0g.LIZ(r0)
            java.lang.String r1 = r0.Tl1()
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LIZJ()
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            boolean r0 = X.C13E4.LIZJ(r0, r1)
            if (r0 != 0) goto L33
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAutoPlayModule.LJJIII(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJIJ(android.content.Context r4, android.view.ViewGroup r5) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.q
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r3.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView r2 = X.C841600Wt9.LIZ(r4, r0)
            boolean r0 = r3.LJJJJL()
            r1 = 0
            if (r0 == 0) goto L44
            r3.getEnterFrom()
            r3.LJIL()
            boolean r0 = X.C1093170eRc.LIZJ()
            if (r0 != 0) goto L44
            r0 = 2131242547(0x7f082e33, float:1.8101489E38)
            r2.T1(r0, r1)
        L28:
            java.lang.String r0 = "自动连播"
            r2.e2(r0)
            boolean r1 = r3.LJJJJIZL()
            X.0eRa r0 = new X.0eRa
            r0.<init>()
            r2.a2(r1, r0)
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 410(0x19a, float:5.75E-43)
            r1.<init>(r3, r0)
            r3.LJJIJL(r2, r1)
            return r2
        L44:
            r0 = 2131242568(0x7f082e48, float:1.8101531E38)
            r2.T1(r0, r1)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAutoPlayModule.LJJIJ(android.content.Context, android.view.ViewGroup):android.view.View");
    }
}
