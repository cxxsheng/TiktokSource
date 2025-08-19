package kotlin.jvm.internal;

import X.C094F;
import X.C11ET;
import X.C1220130hkO;
import X.C1671100tTl;
import X.C1D1J;
import X.C20848816bT;
import X.C2264901De9;
import X.C2264991DeI;
import X.C2265181Deb;
import X.C2302908tU;
import X.C533330Kp6;
import X.C533360Kp9;
import X.C957030au2;
import X.InterfaceC1659530tB6;
import X.InterfaceC2244641CmZ;
import X.InterfaceC2262711Dac;
import android.graphics.Bitmap;
import android.util.LruCache;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.seeselftransition.NewProfileTransitionDialogManager;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processFromGuest$2$2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processFromMaster$2$2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic$processData$2$2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.FacialGuessCell;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.service.model.ExerciseGetSourceTypeEnum;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.CastVideoPresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideCoverHolder;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastSceneIdOptEnableExperiment;
import com.ss.android.ugc.aweme.setting.search.SettingSearchManager;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class ALambdaS122S0400000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(DuxSearchBar duxSearchBar, TextView textView, SettingSearchManager settingSearchManager, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = duxSearchBar;
        this.l2 = textView;
        this.l3 = settingSearchManager;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(FacialGuessCell facialGuessCell, FacialGuessContent facialGuessContent, Conversation conversation, RefMsgHint refMsgHint, int i) {
        super(1);
        this.$t = i;
        this.l3 = facialGuessCell;
        this.l0 = facialGuessContent;
        this.l1 = conversation;
        this.l2 = refMsgHint;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        int i;
        C2264901De9 builder = (C2264901De9) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZIZ = new WeakReference<>((Fragment) aLambdaS122S0400000_48.l0);
        builder.LIZLLL = new WeakReference<>((FragmentActivity) aLambdaS122S0400000_48.l1);
        builder.LIZJ = new WeakReference<>(((C2302908tU) aLambdaS122S0400000_48.l3).getQContext().context());
        LruCache<String, String> lruCache = CastUtils.LIZ;
        if (CastUtils.LJFF((QModel) aLambdaS122S0400000_48.l2) && Intrinsics.areEqual(((C2302908tU) aLambdaS122S0400000_48.l3).LLJZ().g1, "related_video_page")) {
            i = 108;
        } else {
            i = 101;
        }
        builder.LJI = i;
        builder.LJIIL = i;
        builder.LJIIJ = true;
        builder.LIZ(((C2302908tU) aLambdaS122S0400000_48.l3).LLJZ().g1);
        builder.LJIIIZ = new WeakReference<>(new C2265181Deb());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        int i;
        C2264901De9 builder = (C2264901De9) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZIZ = new WeakReference<>((Fragment) aLambdaS122S0400000_48.l0);
        builder.LIZLLL = new WeakReference<>((FragmentActivity) aLambdaS122S0400000_48.l1);
        builder.LIZJ = new WeakReference<>(((CastVideoPresenter2) aLambdaS122S0400000_48.l3).getQContext().context());
        LruCache<String, String> lruCache = CastUtils.LIZ;
        if (CastUtils.LJFF((QModel) aLambdaS122S0400000_48.l2) && Intrinsics.areEqual(((LandscapeActivityVM) ((CastVideoPresenter2) aLambdaS122S0400000_48.l3).c.getValue()).g1, "related_video_page")) {
            i = 108;
        } else {
            i = 101;
        }
        builder.LJI = i;
        builder.LJIIL = i;
        builder.LJIIJ = true;
        builder.LIZ(((LandscapeActivityVM) ((CastVideoPresenter2) aLambdaS122S0400000_48.l3).c.getValue()).g1);
        builder.LJIIIZ = new WeakReference<>(new C2265181Deb());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C11ET) aLambdaS122S0400000_48.l2) != null) {
            SmartRouter.buildRoute(it.getContext(), ((C11ET) aLambdaS122S0400000_48.l2).LJIIJJI()).open();
            ((PostAwemeAdapter) aLambdaS122S0400000_48.l1).H2 = false;
            InterfaceC2262711Dac interfaceC2262711Dac = (InterfaceC2262711Dac) aLambdaS122S0400000_48.l0;
            if (interfaceC2262711Dac != null) {
                interfaceC2262711Dac.eV(3, (C11ET) aLambdaS122S0400000_48.l2);
            }
            final InterfaceC2262711Dac interfaceC2262711Dac2 = (InterfaceC2262711Dac) aLambdaS122S0400000_48.l0;
            final PublishGuideCoverHolder publishGuideCoverHolder = (PublishGuideCoverHolder) aLambdaS122S0400000_48.l3;
            TimonTransmit.android_view_View_postDelayed(it, new Runnable() { // from class: X.1DY9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC2262711Dac interfaceC2262711Dac3 = interfaceC2262711Dac2;
                    if (interfaceC2262711Dac3 != null) {
                        interfaceC2262711Dac3.onItemDeleted(publishGuideCoverHolder.d);
                    }
                }
            }, 300L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        Bitmap bitmapLJ;
        Pair pair = (Pair) obj;
        Bitmap bitmap = (Bitmap) pair.getFirst();
        if (bitmap == null) {
            NewProfileTransitionDialogManager newProfileTransitionDialogManager = (NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3;
            ALogger.e("TransitionDialogManager", "get show to hide bitmap error");
            newProfileTransitionDialogManager.destroy();
        } else {
            if (new SettingKey<Boolean>() { // from class: X.0Ojp
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                bitmapLJ = (Bitmap) pair.getSecond();
            } else {
                bitmapLJ = ((NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3).LJ("/profile/transition/ttlive_profile_transition_hide_to_show.png");
            }
            if (bitmapLJ == null) {
                NewProfileTransitionDialogManager newProfileTransitionDialogManager2 = (NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3;
                ALogger.e("TransitionDialogManager", "get hide to show bitmap error");
                newProfileTransitionDialogManager2.destroy();
            } else {
                ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l1).setTransitionDialogInfo(new C957030au2(1, bitmap));
                ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l2).setTransitionDialogInfo(new C957030au2(2, bitmapLJ));
                ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l2).setSeeSelfTransitionManager((NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3, ProfileMode.USER_CURRENT);
                FragmentManager fragmentManager = (FragmentManager) aLambdaS122S0400000_48.l0;
                if (fragmentManager != null) {
                    ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l2).show(fragmentManager, "SeeSelfTransitionDialogManager_Current");
                }
                ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l1).setSeeSelfTransitionManager((NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3, ProfileMode.USER_BEFORE);
                FragmentManager fragmentManager2 = (FragmentManager) aLambdaS122S0400000_48.l0;
                if (fragmentManager2 != null) {
                    ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l1).show(fragmentManager2, "SeeSelfTransitionDialogManager_Before");
                }
                ((NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3).b = 3;
                ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l1).getLifecycleOwner().getLifecycle().addObserver((NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3);
                ((InterfaceC2244641CmZ) aLambdaS122S0400000_48.l2).getLifecycleOwner().getLifecycle().addObserver((NewProfileTransitionDialogManager) aLambdaS122S0400000_48.l3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS122S0400000_48 r6, java.lang.Object r7) {
        /*
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r1 = r7.booleanValue()
            java.lang.Object r0 = r6.l1
            java.util.List r0 = (java.util.List) r0
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            r4 = 0
            if (r0 == 0) goto L47
            if (r1 == 0) goto L51
            X.1D1I r5 = new X.1D1I
            java.lang.Object r3 = r6.l1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r2 = r6.l2
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r6.l0
            X.1D1J r1 = (X.C1D1J) r1
            X.0Uqq r0 = r1.A
            r5.<init>(r3, r2, r0, r1)
            androidx.recyclerview.widget.DiffUtil$DiffResult r1 = androidx.recyclerview.widget.DiffUtil.calculateDiff(r5)
            java.lang.Object r0 = r6.l0
            X.1D1J r0 = (X.C1D1J) r0
            r1.dispatchUpdatesTo(r0)
        L31:
            java.lang.Object r2 = r6.l3
            com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent r2 = (com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent) r2
            androidx.recyclerview.widget.RecyclerView r1 = r2.e
            if (r1 == 0) goto L46
            X.1D1m r0 = new X.1D1m
            r0.<init>()
            boolean r0 = t.TimonTransmit.android_view_View_post(r1, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L46:
            return r4
        L47:
            if (r1 == 0) goto L51
            java.lang.Object r0 = r6.l0
            X.1D1J r0 = (X.C1D1J) r0
            r0.notifyDataSetChanged()
            goto L31
        L51:
            java.lang.Object r0 = r6.l3
            com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent r0 = (com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.e
            if (r0 == 0) goto L80
            androidx.recyclerview.widget.RecyclerView$ItemAnimator r3 = r0.getItemAnimator()
        L5d:
            java.lang.Object r0 = r6.l3
            com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent r0 = (com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.e
            if (r0 == 0) goto L68
            r0.setItemAnimator(r4)
        L68:
            java.lang.Object r0 = r6.l0
            X.1D1J r0 = (X.C1D1J) r0
            r0.notifyDataSetChanged()
            java.lang.Object r2 = r6.l3
            com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent r2 = (com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent) r2
            androidx.recyclerview.widget.RecyclerView r1 = r2.e
            if (r1 == 0) goto L31
            X.1D1i r0 = new X.1D1i
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            goto L31
        L80:
            r3 = r4
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS122S0400000_48.invoke$1(kotlin.jvm.internal.ALambdaS122S0400000_48, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        int searchState = ((SettingSearchState) obj).getSearchState();
        if (searchState != 0) {
            if (searchState != 1) {
                if (searchState == 3) {
                    C1220130hkO.LIZJ((FragmentActivity) aLambdaS122S0400000_48.l0, (TextView) aLambdaS122S0400000_48.l2);
                }
            } else {
                DuxSearchBar duxSearchBar = (DuxSearchBar) aLambdaS122S0400000_48.l1;
                if (duxSearchBar != null) {
                    duxSearchBar.D1();
                }
                TextView textView = (TextView) aLambdaS122S0400000_48.l2;
                if (textView != null) {
                    textView.setFocusable(true);
                }
                TextView textView2 = (TextView) aLambdaS122S0400000_48.l2;
                if (textView2 != null) {
                    textView2.setFocusableInTouchMode(true);
                }
                TextView textView3 = (TextView) aLambdaS122S0400000_48.l2;
                if (textView3 != null) {
                    textView3.setCursorVisible(true);
                }
                TextView textView4 = (TextView) aLambdaS122S0400000_48.l2;
                if (textView4 != null) {
                    textView4.requestFocus();
                }
                SettingSearchManager settingSearchManager = (SettingSearchManager) aLambdaS122S0400000_48.l3;
                TextView textView5 = (TextView) aLambdaS122S0400000_48.l2;
                settingSearchManager.getClass();
                SettingSearchManager.LJFF(textView5);
            }
        } else {
            DuxSearchBar duxSearchBar2 = (DuxSearchBar) aLambdaS122S0400000_48.l1;
            if (duxSearchBar2 != null) {
                duxSearchBar2.hideTextAction();
            }
            TextView textView6 = (TextView) aLambdaS122S0400000_48.l2;
            if (textView6 != null) {
                textView6.setCursorVisible(false);
            }
            TextView textView7 = (TextView) aLambdaS122S0400000_48.l2;
            if (textView7 != null) {
                textView7.clearFocus();
            }
            SettingSearchManager settingSearchManager2 = (SettingSearchManager) aLambdaS122S0400000_48.l3;
            TextView textView8 = (TextView) aLambdaS122S0400000_48.l2;
            settingSearchManager2.getClass();
            SettingSearchManager.LJFF(textView8);
            C1220130hkO.LIZJ((FragmentActivity) aLambdaS122S0400000_48.l0, (TextView) aLambdaS122S0400000_48.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        int iIntValue;
        C094F c094f;
        C20848816bT c20848816bTLJIIIIZZ;
        Integer num;
        C2264901De9 builder = (C2264901De9) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZIZ = new WeakReference<>(((C1671100tTl) aLambdaS122S0400000_48.l3).d);
        builder.LIZLLL = new WeakReference<>(((C1671100tTl) aLambdaS122S0400000_48.l3).getQContext().activity());
        builder.LIZJ = new WeakReference<>(((C1671100tTl) aLambdaS122S0400000_48.l3).getQContext().context());
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS122S0400000_48.l0;
        final VideoItemParams videoItemParams = (VideoItemParams) aLambdaS122S0400000_48.l1;
        builder.LJIIIZ = new WeakReference<>(new C2264991DeI() { // from class: X.1Dec
            @Override // X.C2264991DeI
            public final void LIZIZ() {
            }

            @Override // X.C2264991DeI
            public final long LIZ() {
                return interfaceC1659530tB6.feedPlayerContext().LJIILIIL().getCurrentPosition(videoItemParams.getAweme().getAid());
            }
        });
        builder.LJIIJ = false;
        String eventType = ((VideoItemParams) aLambdaS122S0400000_48.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        builder.LIZ(eventType);
        builder.LJI = 109;
        if (CastSceneIdOptEnableExperiment.LIZ() && (c094f = ((C1671100tTl) aLambdaS122S0400000_48.l3).e) != null && (c20848816bTLJIIIIZZ = c094f.LJIIIIZZ()) != null && (num = (Integer) c20848816bTLJIIIIZZ.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = builder.LJI;
        }
        builder.LJIIL = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        FacialGuessCardData game;
        String secExerciseUid;
        Long lValueOf;
        Integer numValueOf;
        String secExerciseId;
        RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse = (RecognizeSenseExerciseGetResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processFromGuest getExerciseInfoIfContains, it: ");
        sb.append(recognizeSenseExerciseGetResponse);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (recognizeSenseExerciseGetResponse != null) {
            ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).processGuestResponse(recognizeSenseExerciseGetResponse, ((FacialState) aLambdaS122S0400000_48.l1).isDarkMode(), (FacialState) aLambdaS122S0400000_48.l1);
        } else {
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData != null && (game = facialGuessCardData.getGame()) != null && game.getEnableRequest()) {
                IMFacialRequestViewModel iMFacialRequestViewModel = (IMFacialRequestViewModel) aLambdaS122S0400000_48.l2;
                FacialGuessContent content = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getContent();
                String str = "";
                if (content == null || (secExerciseUid = content.getSecExerciseUid()) == null) {
                    secExerciseUid = "";
                }
                FacialGuessContent content2 = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getContent();
                if (content2 != null && (secExerciseId = content2.getSecExerciseId()) != null) {
                    str = secExerciseId;
                }
                String conversationId = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getSessionInfo().getConversationId();
                Conversation conversation = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getConversation();
                if (conversation != null) {
                    lValueOf = Long.valueOf(conversation.getConversationShortId());
                } else {
                    lValueOf = null;
                }
                Conversation conversation2 = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getConversation();
                if (conversation2 != null) {
                    numValueOf = Integer.valueOf(conversation2.getConversationType());
                } else {
                    numValueOf = null;
                }
                Long lValueOf2 = Long.valueOf(((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getCurrentMessage().getMsgId());
                iMFacialRequestViewModel.getClass();
                iMFacialRequestViewModel.dl1(IMFacialRequestViewModel.Zk1(numValueOf, lValueOf, secExerciseUid, str, lValueOf2, conversationId), ExerciseGetSourceTypeEnum.ExerciseGetSourceOnShow.getValue(), new ALambdaS520S0200000_48((FacialGameCellLogic) aLambdaS122S0400000_48.l3, (FacialState) aLambdaS122S0400000_48.l1, 44), (FacialGameCellLogic$processFromGuest$2$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processFromGuest$2$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable it = th;
                        Intrinsics.checkNotNullParameter(it, "it");
                        IMLog2.LIZLLL(IMModuleTag.CHAT_MANGGUO_CARD, "processFromGuest queryTopicInfo error", it);
                        return Unit.INSTANCE;
                    }
                });
            }
            IMLog2.LIZ(iMModuleTag, "processFromGuest setState", null);
            ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).setState(new ALambdaS932S0100000_48((FacialState) aLambdaS122S0400000_48.l0, 161));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        FacialGuessCardData game;
        String secExerciseUid;
        Long lValueOf;
        String secExerciseId;
        RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse = (RecognizeSenseExerciseGetResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processFromMaster getExerciseInfoIfContains, it: ");
        sb.append(recognizeSenseExerciseGetResponse);
        Integer numValueOf = null;
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (recognizeSenseExerciseGetResponse != null) {
            ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).processMasterResponse(recognizeSenseExerciseGetResponse, (FacialState) aLambdaS122S0400000_48.l1);
        } else {
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData != null && (game = facialGuessCardData.getGame()) != null && game.getEnableRequest()) {
                IMFacialRequestViewModel iMFacialRequestViewModel = (IMFacialRequestViewModel) aLambdaS122S0400000_48.l2;
                FacialGuessContent content = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getContent();
                String str = "";
                if (content == null || (secExerciseUid = content.getSecExerciseUid()) == null) {
                    secExerciseUid = "";
                }
                FacialGuessContent content2 = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getContent();
                if (content2 != null && (secExerciseId = content2.getSecExerciseId()) != null) {
                    str = secExerciseId;
                }
                String conversationId = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getSessionInfo().getConversationId();
                Conversation conversation = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getConversation();
                if (conversation != null) {
                    lValueOf = Long.valueOf(conversation.getConversationShortId());
                } else {
                    lValueOf = null;
                }
                Conversation conversation2 = ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getConversation();
                if (conversation2 != null) {
                    numValueOf = Integer.valueOf(conversation2.getConversationType());
                }
                Long lValueOf2 = Long.valueOf(((FacialGameCellLogic) aLambdaS122S0400000_48.l3).getCurrentMessage().getMsgId());
                iMFacialRequestViewModel.getClass();
                iMFacialRequestViewModel.dl1(IMFacialRequestViewModel.Zk1(numValueOf, lValueOf, secExerciseUid, str, lValueOf2, conversationId), ExerciseGetSourceTypeEnum.ExerciseGetSourceOnShow.getValue(), new ALambdaS520S0200000_48((FacialGameCellLogic) aLambdaS122S0400000_48.l3, (FacialState) aLambdaS122S0400000_48.l1, 45), (FacialGameCellLogic$processFromMaster$2$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processFromMaster$2$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable error = th;
                        Intrinsics.checkNotNullParameter(error, "error");
                        IMLog2.LIZLLL(IMModuleTag.CHAT_MANGGUO_CARD, "processFromMaster queryTopicInfo error", error);
                        return Unit.INSTANCE;
                    }
                });
            }
            ((FacialGameCellLogic) aLambdaS122S0400000_48.l3).setState(new ALambdaS932S0100000_48((FacialState) aLambdaS122S0400000_48.l0, 163));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        long conversationShortId;
        int conversationType;
        String conversationId;
        RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse = (RecognizeSenseExerciseGetResponse) obj;
        if (recognizeSenseExerciseGetResponse != null) {
            FacialGuessCell facialGuessCell = (FacialGuessCell) aLambdaS122S0400000_48.l3;
            facialGuessCell.o = recognizeSenseExerciseGetResponse;
            facialGuessCell.i = recognizeSenseExerciseGetResponse.LJJLIIIJLJLI();
            ((FacialGuessCell) aLambdaS122S0400000_48.l3).j = recognizeSenseExerciseGetResponse.LJJLIIJ();
        } else {
            IMFacialRequestViewModel iMFacialRequestViewModel = (IMFacialRequestViewModel) ((FacialGuessCell) aLambdaS122S0400000_48.l3).q.getValue();
            if (iMFacialRequestViewModel != null) {
                String secExerciseUid = ((FacialGuessContent) aLambdaS122S0400000_48.l0).getSecExerciseUid();
                String str = "";
                if (secExerciseUid == null) {
                    secExerciseUid = "";
                }
                String secExerciseId = ((FacialGuessContent) aLambdaS122S0400000_48.l0).getSecExerciseId();
                if (secExerciseId == null) {
                    secExerciseId = "";
                }
                Conversation conversation = (Conversation) aLambdaS122S0400000_48.l1;
                if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
                    str = conversationId;
                }
                Conversation conversation2 = (Conversation) aLambdaS122S0400000_48.l1;
                if (conversation2 != null) {
                    conversationShortId = conversation2.getConversationShortId();
                } else {
                    conversationShortId = 0;
                }
                Long lValueOf = Long.valueOf(conversationShortId);
                Conversation conversation3 = (Conversation) aLambdaS122S0400000_48.l1;
                if (conversation3 != null) {
                    conversationType = conversation3.getConversationType();
                } else {
                    conversationType = 0;
                }
                iMFacialRequestViewModel.dl1(new C533330Kp6(secExerciseUid, secExerciseId, str, lValueOf, null, Integer.valueOf(conversationType), Long.valueOf(((RefMsgHint) aLambdaS122S0400000_48.l2).getRefMsgId()), null, 3984), ExerciseGetSourceTypeEnum.ExerciseGetSourceOnShow.getValue(), new ALambdaS932S0100000_48((FacialGuessCell) aLambdaS122S0400000_48.l3, 168), AFLambdaS377S0000000_19.get$arr$(367));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS122S0400000_48 aLambdaS122S0400000_48, Object obj) {
        boolean z;
        String secExerciseUid;
        String secExerciseId;
        String secAnswerUid;
        Long lValueOf;
        Integer numValueOf;
        String secExerciseAnswerId;
        FacialGuessCardData result;
        RecognizeSenseAnswerGetResponse recognizeSenseAnswerGetResponse = (RecognizeSenseAnswerGetResponse) obj;
        if (recognizeSenseAnswerGetResponse != null) {
            ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).proccessResponse(recognizeSenseAnswerGetResponse, (FacialState) aLambdaS122S0400000_48.l1);
        } else {
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData != null && (result = facialGuessCardData.getResult()) != null && result.getEnableRequest()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                FacialGuessContent content = ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getContent();
                String str = "";
                if (content == null || (secExerciseUid = content.getSecExerciseUid()) == null) {
                    secExerciseUid = "";
                }
                FacialGuessContent content2 = ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getContent();
                if (content2 == null || (secExerciseId = content2.getSecExerciseId()) == null) {
                    secExerciseId = "";
                }
                FacialGuessContent content3 = ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getContent();
                if (content3 == null || (secAnswerUid = content3.getSecAnswerUid()) == null) {
                    secAnswerUid = "";
                }
                FacialGuessContent content4 = ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getContent();
                if (content4 != null && (secExerciseAnswerId = content4.getSecExerciseAnswerId()) != null) {
                    str = secExerciseAnswerId;
                }
                String conversationId = ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getSessionInfo().getConversationId();
                Conversation conversation = ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getConversation();
                if (conversation != null) {
                    lValueOf = Long.valueOf(conversation.getConversationShortId());
                } else {
                    lValueOf = null;
                }
                Conversation conversation2 = ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getConversation();
                if (conversation2 != null) {
                    numValueOf = Integer.valueOf(conversation2.getConversationType());
                } else {
                    numValueOf = null;
                }
                ((IMFacialRequestViewModel) aLambdaS122S0400000_48.l2).cl1(new C533360Kp9(secExerciseId, secExerciseUid, secAnswerUid, str, 1, conversationId, lValueOf, numValueOf, Long.valueOf(((FacialResultCellLogic) aLambdaS122S0400000_48.l3).getCurrentMessage().getMsgId()), Boolean.TRUE), new ALambdaS520S0200000_48((FacialResultCellLogic) aLambdaS122S0400000_48.l3, (FacialState) aLambdaS122S0400000_48.l1, 47), (FacialResultCellLogic$processData$2$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic$processData$2$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable it = th;
                        Intrinsics.checkNotNullParameter(it, "it");
                        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("queryAnswerInfo error, response: ");
                        sb.append(it);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                });
            }
            IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "processData setState", null);
            ((FacialResultCellLogic) aLambdaS122S0400000_48.l3).setState(new ALambdaS932S0100000_48((FacialState) aLambdaS122S0400000_48.l0, 167));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(FacialGameCellLogic facialGameCellLogic, FacialState facialState, IMFacialRequestViewModel iMFacialRequestViewModel, FacialState facialState2, int i) {
        super(1);
        this.$t = i;
        this.l3 = facialGameCellLogic;
        this.l1 = facialState;
        this.l2 = iMFacialRequestViewModel;
        this.l0 = facialState2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(Fragment fragment, FragmentActivity fragmentActivity, C2302908tU c2302908tU, QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = fragmentActivity;
        this.l3 = c2302908tU;
        this.l2 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(C1671100tTl c1671100tTl, VideoItemParams videoItemParams, C2264901De9 c2264901De9, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1671100tTl;
        this.l1 = videoItemParams;
        this.l2 = c2264901De9;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(FacialResultCellLogic facialResultCellLogic, FacialState facialState, IMFacialRequestViewModel iMFacialRequestViewModel, FacialState facialState2, int i) {
        super(1);
        this.$t = i;
        this.l3 = facialResultCellLogic;
        this.l1 = facialState;
        this.l2 = iMFacialRequestViewModel;
        this.l0 = facialState2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(C11ET c11et, PostAwemeAdapter postAwemeAdapter, InterfaceC2262711Dac interfaceC2262711Dac, PublishGuideCoverHolder publishGuideCoverHolder, int i) {
        super(1);
        this.$t = i;
        this.l2 = c11et;
        this.l1 = postAwemeAdapter;
        this.l0 = interfaceC2262711Dac;
        this.l3 = publishGuideCoverHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(NewProfileTransitionDialogManager newProfileTransitionDialogManager, InterfaceC2244641CmZ interfaceC2244641CmZ, InterfaceC2244641CmZ interfaceC2244641CmZ2, FragmentManager fragmentManager, int i) {
        super(1);
        this.$t = i;
        this.l3 = newProfileTransitionDialogManager;
        this.l1 = interfaceC2244641CmZ;
        this.l2 = interfaceC2244641CmZ2;
        this.l0 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0400000_48(Fragment fragment, FragmentActivity fragmentActivity, CastVideoPresenter2 castVideoPresenter2, QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = fragmentActivity;
        this.l3 = castVideoPresenter2;
        this.l2 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS122S0400000_48(List list, List<? extends Object> list2, List<? extends Object> list3, C1D1J c1d1j, SocialTabCommonComponent socialTabCommonComponent) {
        super(1);
        this.$t = socialTabCommonComponent;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = list3;
        this.l3 = c1d1j;
    }
}
