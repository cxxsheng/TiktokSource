package com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils;

import X.C1078780e4P;
import X.C1084410eDU;
import X.C1093580eSH;
import X.C13E4;
import X.C1671410tUG;
import X.C21629519e6;
import X.C2253531D2e;
import X.C2253641D2p;
import X.InterfaceC1093480eS7;
import X.InterfaceC1659530tB6;
import Y.ACallableS5S2100000_22;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bizlogic.longpress.LPPDislikeFriendActionServiceImpl;
import com.ss.android.ugc.aweme.bizlogic.longpress.LPPDislikeUserActionServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalItemsExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.forward.entrance.LPPDiaryShareActionServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS50S0210000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPlayModalHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static C2253531D2e LIZJ(VideoItemParams videoItemParams, String str) {
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        String strLIZIZ = C1671410tUG.LIZIZ(videoItemParams);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        boolean zLJJLIIIJ = C2253641D2p.LIZIZ.LJJLIIIJ(aweme, eventType);
        C2253531D2e c2253531D2e = new C2253531D2e();
        c2253531D2e.LIZ = aweme;
        c2253531D2e.LIZIZ = eventType;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2253531D2e.LIZJ = str;
        c2253531D2e.LIZLLL = "long_press_middle_status";
        c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
        c2253531D2e.LJFF = strLIZIZ;
        return c2253531D2e;
    }

    public static void LIZ(VideoItemParams videoItemParams, Function1 function1) {
        boolean z;
        Integer num;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (num = aweme.userRecommendStatus) != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        Observable.timer(200L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS50S0210000_24(function1, (Function1<? super Boolean, Unit>) z, (boolean) videoItemParams, (VideoItemParams) 1), 38), new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(74), 38));
    }

    public static boolean LJ(VideoItemParams videoItemParams, boolean z) {
        Aweme aweme;
        Integer num;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String strLIZ = LongPressPlayControlModalItemsExp.LIZ(z);
        if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.DISLIKE.getId())) {
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 == null) {
                return false;
            }
            String eventType = videoItemParams.getEventType();
            LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
            Intrinsics.checkNotNull(eventType);
            FeedParam feedParamLJJ = videoItemParams.LJJ();
            longPressPanelUtils.getClass();
            return LongPressPanelUtils.LJIJI(aweme2, feedParamLJJ, eventType, "long_press_middle_status", "");
        }
        if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.TO_STORY.getId())) {
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 == null || C21629519e6.LJJLIIIJLLLLLLLZ(aweme3) || C13E4.LIZJ(aweme3, videoItemParams.getEventType())) {
                return false;
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
            if ((awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSimilarAdShowing()) || FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJI(aweme3)) {
                return false;
            }
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            if (c1093580eSH.getCommonService().LIZIZ(aweme3)) {
                return false;
            }
            if (c1093580eSH.getCommonService().LJIIIIZZ()) {
                c1093580eSH.getCommonService().LJI();
                return C1084410eDU.LIZ.LIZIZ(aweme3, null);
            }
            FriendsDailyUtils.INSTANCE.getClass();
            if (FriendsDailyUtils.LIZ() || !c1093580eSH.getCommonService().LIZ(aweme3).LIZ) {
                return false;
            }
            return true;
        }
        if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.FAMILIAR_RECOMMEND.getId()) && (aweme = videoItemParams.getAweme()) != null && !C21629519e6.LJJLIIIJLLLLLLLZ(aweme) && !C13E4.LIZJ(aweme, videoItemParams.getEventType())) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.isSimilarAdShowing()) {
                return false;
            }
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            if (!c2253641D2p.LJIIL() || !c2253641D2p.LJJLIIIJJI(aweme, videoItemParams.getEventType()) || !c2253641D2p.LJJIIJZLJL()) {
                return false;
            }
            C2253531D2e c2253531D2eLIZJ = LIZJ(videoItemParams, "show");
            Aweme aweme4 = videoItemParams.getAweme();
            if (aweme4 != null && (num = aweme4.userRecommendStatus) != null && num.intValue() == 2) {
                C2253641D2p.LIZIZ.LJJIJIIJIL(c2253531D2eLIZJ);
                return true;
            }
            C2253641D2p.LIZIZ.LJIIJ(c2253531D2eLIZJ);
            return true;
        }
        return false;
    }

    public static void LIZLLL(final FragmentActivity activity, final VideoItemParams videoItemParams, boolean z) {
        ILPPBizActionService iLPPBizActionServiceLIZIZ;
        ILPPBizActionService iLPPBizActionServiceLIZIZ2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String functionName = LongPressPlayControlModalItemsExp.LIZ(z);
        Fragment fragmentP = null;
        if (Intrinsics.areEqual(functionName, LPPConfigModuleId.DISLIKE.getId())) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                String eventType = videoItemParams.getEventType();
                Lazy lazy = FeedExposureStatusManager.LIZ;
                FeedExposureStatusManager.LIZ(videoItemParams.getEventType(), aweme, FeedExposureStatusManager.ExposureStatus.NOT_INTERESTED.getValue());
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                Intrinsics.checkNotNull(eventType);
                longPressPanelUtils.getClass();
                if (LongPressPanelUtils.LJIJJLI(aweme, eventType)) {
                    ServiceManager.get();
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILPPBizActionService.class, "dislike_friend", false);
                    if (serviceFromMap != null) {
                        iLPPBizActionServiceLIZIZ2 = (ILPPBizActionService) serviceFromMap;
                    } else {
                        iLPPBizActionServiceLIZIZ2 = LPPDislikeFriendActionServiceImpl.LIZIZ();
                    }
                    iLPPBizActionServiceLIZIZ2.LIZ(new InterfaceC1093480eS7(activity, videoItemParams) { // from class: X.0e4N
                        public final Aweme LIZ;
                        public final FragmentActivity LIZIZ;
                        public final String LIZJ;
                        public final String LIZLLL;
                        public final SharePackage LJ;

                        @Override // X.InterfaceC1093480eS7
                        public final Aweme LIZ() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final FragmentActivity LIZIZ() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final String LIZJ() {
                            return this.LIZLLL;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final String LIZLLL() {
                            return this.LIZJ;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final SharePackage LJ() {
                            return this.LJ;
                        }

                        {
                            this.LIZ = videoItemParams.getAweme();
                            this.LIZIZ = activity;
                            String eventType2 = videoItemParams.getEventType();
                            Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                            this.LIZJ = eventType2;
                            this.LIZLLL = "long_press_middle_status";
                            ShareService shareService = ShareProxyService.shareService();
                            Aweme aweme2 = videoItemParams.getAweme();
                            Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                            this.LJ = shareService.parseAweme(activity, aweme2, 0, videoItemParams.getEventType(), "long_press_middle_status");
                        }
                    });
                } else if (LongPressPanelUtils.LJIJJ(aweme, eventType)) {
                    ServiceManager.get();
                    Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(ILPPBizActionService.class, "dislike_user", false);
                    if (serviceFromMap2 != null) {
                        iLPPBizActionServiceLIZIZ = (ILPPBizActionService) serviceFromMap2;
                    } else {
                        iLPPBizActionServiceLIZIZ = LPPDislikeUserActionServiceImpl.LIZIZ();
                    }
                    iLPPBizActionServiceLIZIZ.LIZ(new InterfaceC1093480eS7(activity, videoItemParams) { // from class: X.0e4O
                        public final Aweme LIZ;
                        public final FragmentActivity LIZIZ;
                        public final String LIZJ;
                        public final String LIZLLL;
                        public final SharePackage LJ;

                        @Override // X.InterfaceC1093480eS7
                        public final Aweme LIZ() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final FragmentActivity LIZIZ() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final String LIZJ() {
                            return this.LIZLLL;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final String LIZLLL() {
                            return this.LIZJ;
                        }

                        @Override // X.InterfaceC1093480eS7
                        public final SharePackage LJ() {
                            return this.LJ;
                        }

                        {
                            this.LIZ = videoItemParams.getAweme();
                            this.LIZIZ = activity;
                            String eventType2 = videoItemParams.getEventType();
                            Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                            this.LIZJ = eventType2;
                            this.LIZLLL = "long_press_middle_status";
                            ShareService shareService = ShareProxyService.shareService();
                            Aweme aweme2 = videoItemParams.getAweme();
                            Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                            this.LJ = shareService.parseAweme(activity, aweme2, 0, videoItemParams.getEventType(), "long_press_middle_status");
                        }
                    });
                } else {
                    ShareService shareService = ShareProxyService.shareService();
                    Aweme aweme2 = videoItemParams.getAweme();
                    Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                    SharePackage aweme3 = shareService.parseAweme(activity, aweme2, 0, videoItemParams.getEventType(), "long_press_middle_status");
                    InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                    if (interfaceC1659530tB6 != null) {
                        fragmentP = interfaceC1659530tB6.getFragmentP();
                    }
                    LongPressPanelUtils.LJIILJJIL(activity, aweme, eventType, "long_press_middle_status", aweme3, fragmentP);
                }
            }
        } else if (Intrinsics.areEqual(functionName, LPPConfigModuleId.TO_STORY.getId())) {
            if (AccountProxyService.userService().isLogin()) {
                ServiceManager.get();
                LPPDiaryShareActionServiceImpl.LIZIZ().LIZ(new C1078780e4P(activity, videoItemParams));
            } else {
                AccountProxyService.showLogin(activity, videoItemParams.getEventType(), "click_forward_to_story", null, new AccountProxyService.OnLoginCallback() { // from class: X.0eDN
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:12:0x005d, code lost:
                    
                        if (r1 != false) goto L8;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:7:0x002e, code lost:
                    
                        if (X.C1084410eDU.LIZ.LIZIZ(r3.getAweme(), null) != false) goto L8;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
                    
                        r3 = r2;
                        r2 = r1;
                        com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
                        com.ss.android.ugc.aweme.forward.entrance.LPPDiaryShareActionServiceImpl.LIZIZ().LIZ(new X.C1078780e4P(r3, r2));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:9:0x0043, code lost:
                    
                        return;
                     */
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onResultOK() {
                        /*
                            r10 = this;
                            com.ss.android.ugc.aweme.feed.model.VideoItemParams r3 = r1
                            X.0eSH r2 = X.C1093580eSH.LIZIZ
                            X.0eDL r1 = r2.getCommonService()
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
                            boolean r0 = r1.LIZIZ(r0)
                            if (r0 != 0) goto L60
                            X.0eDL r0 = r2.getCommonService()
                            boolean r0 = r0.LJIIIIZZ()
                            if (r0 == 0) goto L44
                            X.0eDL r0 = r2.getCommonService()
                            r0.LJI()
                            X.0eDU r2 = X.C1084410eDU.LIZ
                            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r3.getAweme()
                            r0 = 0
                            boolean r0 = r2.LIZIZ(r1, r0)
                            if (r0 == 0) goto L60
                        L30:
                            androidx.fragment.app.FragmentActivity r3 = r2
                            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = r1
                            com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
                            com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService r1 = com.ss.android.ugc.aweme.forward.entrance.LPPDiaryShareActionServiceImpl.LIZIZ()
                            X.0e4P r0 = new X.0e4P
                            r0.<init>(r3, r2)
                            r1.LIZ(r0)
                            return
                        L44:
                            X.0eDL r1 = r2.getCommonService()
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
                            X.0eDW r0 = r1.LIZ(r0)
                            boolean r1 = r0.LIZ
                            com.ss.android.ugc.aweme.utils.FriendsDailyUtils r0 = com.ss.android.ugc.aweme.utils.FriendsDailyUtils.INSTANCE
                            r0.getClass()
                            boolean r0 = com.ss.android.ugc.aweme.utils.FriendsDailyUtils.LIZ()
                            if (r0 != 0) goto L60
                            if (r1 == 0) goto L60
                            goto L30
                        L60:
                            com.bytedance.dux.toast.DuxToastV2 r1 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
                            androidx.fragment.app.FragmentActivity r2 = r2
                            com.bytedance.dux.toast.DuxToastContent$DuxToastTextContent r3 = new com.bytedance.dux.toast.DuxToastContent$DuxToastTextContent
                            java.lang.String r0 = "暂不支持转发"
                            r3.<init>(r0)
                            r4 = 0
                            r8 = 0
                            com.bytedance.dux.toast.DuxToastCenterLocation r5 = new com.bytedance.dux.toast.DuxToastCenterLocation
                            r5.<init>(r8, r8)
                            r6 = 3000(0xbb8, float:4.204E-42)
                            r7 = 1
                            r9 = r8
                            r1.LJFF(r2, r3, r4, r5, r6, r7, r8, r9)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1084340eDN.onResultOK():void");
                    }
                });
            }
        } else if (Intrinsics.areEqual(functionName, LPPConfigModuleId.FAMILIAR_RECOMMEND.getId())) {
            if (AccountProxyService.userService().isLogin()) {
                LIZ(videoItemParams, new ALambdaS908S0100000_24(videoItemParams, 385));
            } else {
                C2253641D2p.LIZIZ.LJJJJIZL(LIZJ(videoItemParams, "unlogin_click"));
                AccountProxyService.showLogin(activity, videoItemParams.getEventType(), "long_press_middle_status", null, new AccountProxyService.OnLoginCallback() { // from class: com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayModalHelper$doRecommendWithLoginCheck$2
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        Aweme aweme4 = videoItemParams.getAweme();
                        String eventType2 = videoItemParams.getEventType();
                        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                        if (c2253641D2p.LJJLJLI() && c2253641D2p.LJJLIIIJJI(aweme4, eventType2)) {
                            VideoItemParams videoItemParams2 = videoItemParams;
                            LongPressPlayModalHelper.LIZ(videoItemParams2, new ALambdaS908S0100000_24(videoItemParams2, 386));
                            return;
                        }
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context context = activity;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("暂不支持");
                        sb.append(c2253641D2p.LJJIJIIJI().LIZJ());
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, StringBuilderCache.release(sb), null, null, 0, false, null, false, 252, null);
                    }
                });
            }
        }
        String eventType2 = videoItemParams.getEventType();
        Aweme aweme4 = videoItemParams.getAweme();
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        if (eventType2 != null && aweme4 != null) {
            Task.call(new ACallableS5S2100000_22(eventType2, aweme4, functionName, 0), MobClickHelper.getExecutorService());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r9, com.ss.android.ugc.aweme.feed.model.VideoItemParams r10, com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r11, com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r12) {
        /*
            java.lang.String r0 = "context"
            r2 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r10.getAweme()
            java.lang.String r0 = r10.getEventType()
            boolean r9 = X.C1669500tRB.LIZIZ(r1, r0)
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            X.0tR7 r0 = r0.getSpeedService()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r10.getAweme()
            r3 = 0
            java.lang.String r5 = r10.getEventType()
            java.lang.String r6 = X.C1671410tUG.LIZIZ(r10)
            r7 = 1
            r4 = r3
            boolean r8 = r0.LJIJJ(r1, r2, r3, r4, r5, r6, r7)
            r7 = 0
            if (r12 == 0) goto L34
            goto L36
        L34:
            r1 = 0
            goto L48
        L36:
            X.0t8L r0 = r12.bh0()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L55
            com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView r0 = (com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView) r0     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L34
            android.view.View r1 = r0.getPinchOriginView()     // Catch: java.lang.Throwable -> L55
        L48:
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L61
            com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView r1 = (com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView) r1     // Catch: java.lang.Throwable -> L55
            boolean r0 = r1.LJIILIIL()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L61
            goto L63
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.long_press.play_control_modal.ut.LongPressPlayModalHelper"
            java.lang.String r0 = "isphsca1fix3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L61:
            r0 = 0
            goto L64
        L63:
            r0 = 1
        L64:
            r6 = r0 ^ 1
            int r0 = X.C2305108tq.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            boolean r0 = X.C2305108tq.LIZ(r0)
            if (r0 == 0) goto Lc4
            if (r11 == 0) goto Lc4
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r0 = r11.S5
            if (r0 == 0) goto Lc4
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc4
            r0 = 1
        L85:
            r5 = r0 ^ 1
            X.0u2J r1 = X.C1692520u2J.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            boolean r0 = r1.LJFF(r0)
            r4 = r0 ^ 1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            int r1 = r0.getAwemeType()
            r0 = 7000(0x1b58, float:9.809E-42)
            if (r1 == r0) goto Lc2
            r3 = 1
        La0:
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            X.0tR7 r2 = r0.getSpeedService()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r10.getAweme()
            java.lang.String r0 = r10.getEventType()
            boolean r0 = r2.LIZLLL(r1, r0)
            if (r9 == 0) goto Lc1
            if (r8 == 0) goto Lc1
            if (r6 == 0) goto Lc1
            if (r5 == 0) goto Lc1
            if (r4 == 0) goto Lc1
            if (r3 == 0) goto Lc1
            if (r0 == 0) goto Lc1
            r7 = 1
        Lc1:
            return r7
        Lc2:
            r3 = 0
            goto La0
        Lc4:
            r0 = 0
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayModalHelper.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM, com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM):boolean");
    }
}
