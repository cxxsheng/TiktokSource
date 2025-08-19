package kotlin.jvm.internal;

import X.C325670Ciw;
import X.C325680Cix;
import X.C326450CkC;
import X.C326560CkN;
import X.C327960Cmd;
import X.C329650CpM;
import X.C329680CpP;
import X.C329710CpS;
import X.C329870Cpi;
import X.InterfaceC329750CpW;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.model.third.TrackParam;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWord;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.anchorv3.utils.OpenThirdPlatformUtil;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.api.PlaybackVideoDataResponse;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ALambdaS40S1300000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S1300000_7 aLambdaS40S1300000_7, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            String str = aLambdaS40S1300000_7.s0;
            Activity activity = (Activity) aLambdaS40S1300000_7.l1;
            IECHostRouterManager.DefaultImpls.openWebUrl$default(eCRouterService, str, activity, PluginResourcesKt.string(activity, R.string.__res_0x7f118287), false, false, 8, null);
        } else {
            OpenThirdPlatformUtil openThirdPlatformUtil = OpenThirdPlatformUtil.LIZ;
            TrackParam trackParam = ((ThirdParam) aLambdaS40S1300000_7.l2).getTrackParam();
            openThirdPlatformUtil.getClass();
            OpenThirdPlatformUtil.LIZ(trackParam);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S1300000_7 aLambdaS40S1300000_7, Object obj) {
        C326560CkN c326560CkN;
        String firstUrl;
        final PlayInfo playInfoLIZ = C326450CkC.LIZ(((PlaybackVideoDataResponse) obj).getVideoInfo());
        if (playInfoLIZ != null) {
            final C325670Ciw c325670Ciw = (C325670Ciw) aLambdaS40S1300000_7.l3;
            final AnchorV4VM anchorV4VM = (AnchorV4VM) aLambdaS40S1300000_7.l1;
            final PlayBackEntryVO vo = (PlayBackEntryVO) aLambdaS40S1300000_7.l2;
            final String str = aLambdaS40S1300000_7.s0;
            c325670Ciw.getClass();
            C329650CpM c329650CpM = anchorV4VM.x2;
            int i = C325680Cix.LIZ;
            Intrinsics.checkNotNullParameter(vo, "vo");
            int i2 = C325680Cix.LIZ;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    c326560CkN = new C326560CkN(null, false, 0L, 63);
                                } else {
                                    c326560CkN = new C326560CkN(new Pair(70, 126), true, vo.getTransformAnimStartTime(), 44);
                                }
                            } else {
                                c326560CkN = new C326560CkN(new Pair(70, 96), true, false, true, vo.getTransformAnimStartTime(), false);
                            }
                        } else {
                            c326560CkN = new C326560CkN(null, false, vo.getTransformAnimStartTime(), 47);
                        }
                    } else {
                        c326560CkN = new C326560CkN(new Pair(70, 126), true, 0L, 60);
                    }
                } else {
                    c326560CkN = new C326560CkN(new Pair(70, 96), true, false, true, 0L, false);
                }
            } else {
                c326560CkN = new C326560CkN(null, false, 0L, 63);
            }
            ECUrlModel videoCoverImage = vo.getVideoCoverImage();
            if (videoCoverImage != null) {
                firstUrl = videoCoverImage.getFirstUrl();
            } else {
                firstUrl = null;
            }
            final C329710CpS c329710CpSLIZ = C329650CpM.LIZ(c329650CpM, playInfoLIZ, null, null, Boolean.TRUE, true, new InterfaceC329750CpW() { // from class: X.0CkD
                @Override // X.InterfaceC329750CpW
                public final void onShow() {
                    C322980Ceb c322980Ceb = c325670Ciw.g;
                    if (c322980Ceb != null) {
                        c322980Ceb.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_form", "video_window"), TuplesKt.to("video_id", playInfoLIZ.getVideoId())));
                    }
                }

                @Override // X.InterfaceC329750CpW
                public final void LIZ() {
                    C329710CpS c329710CpS;
                    Activity activity;
                    C325670Ciw c325670Ciw2 = c325670Ciw;
                    C329680CpP c329680CpP = c325670Ciw2.h;
                    if (c329680CpP != null && (c329710CpS = c329680CpP.LIZIZ) != null) {
                        Context context = c329710CpS.LIZIZ;
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            ECRouterService.INSTANCE.openAllSchema(C0D0O.LIZJ(str, c325670Ciw2.d, "a1.b8094.c5958.d6302", new Pair[0]), activity);
                        }
                    }
                    C322980Ceb c322980Ceb = c325670Ciw.g;
                    if (c322980Ceb != null) {
                        c322980Ceb.LIZIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_form", "video_window"), TuplesKt.to("click_type", "blank"), TuplesKt.to("video_id", playInfoLIZ.getVideoId())));
                    }
                }

                @Override // X.InterfaceC329750CpW
                public final void LIZIZ(C329710CpS other) {
                    Intrinsics.checkNotNullParameter(other, "other");
                }

                @Override // X.InterfaceC329750CpW
                public final void LIZJ(C329880Cpj floatVideo) {
                    Intrinsics.checkNotNullParameter(floatVideo, "floatVideo");
                }

                @Override // X.InterfaceC329750CpW
                public final void onClose(boolean z) {
                    C322980Ceb c322980Ceb;
                    C325670Ciw c325670Ciw2 = c325670Ciw;
                    c325670Ciw2.h = null;
                    if (z && (c322980Ceb = c325670Ciw2.g) != null) {
                        c322980Ceb.LIZIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_form", "video_window"), TuplesKt.to("click_type", "close"), TuplesKt.to("video_id", playInfoLIZ.getVideoId())));
                    }
                }
            }, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("video_type", "replay_video")), firstUrl, c326560CkN, 256);
            if (c329710CpSLIZ != null) {
                c329710CpSLIZ.LJIIIIZZ = new Runnable() { // from class: com.bytedance.android.shopping.anchorv4.components.PlaybackFloatEntryComponent$doAnimationByExp$1
                    public CallbackRunnable _d_p;
                    public boolean a = true;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long j;
                        final C329870Cpi c329870CpiLIZJ;
                        C326560CkN c326560CkN2;
                        if (this.a) {
                            this.a = false;
                            C329710CpS c329710CpS = c329710CpSLIZ;
                            if (c329710CpS != null && (c326560CkN2 = c329710CpS.LJII) != null) {
                                j = c326560CkN2.LJ;
                            } else {
                                j = 0;
                            }
                            Long lValueOf = Long.valueOf(j);
                            if (lValueOf.longValue() > 0) {
                                final C325670Ciw c325670Ciw2 = c325670Ciw;
                                final PlayBackEntryVO playBackEntryVO = vo;
                                final AnchorV4VM anchorV4VM2 = anchorV4VM;
                                final C329710CpS c329710CpS2 = c329710CpSLIZ;
                                long jLongValue = lValueOf.longValue();
                                C329680CpP c329680CpP = c325670Ciw2.h;
                                if (c329680CpP != null && (c329870CpiLIZJ = c329680CpP.LIZJ()) != null) {
                                    TimonTransmit.android_view_View_postDelayed(c329870CpiLIZJ, new Runnable() { // from class: com.bytedance.android.shopping.anchorv4.components.PlaybackFloatEntryComponent$doAnimationByExp$1$run$2$1$1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C329870Cpi c329870Cpi = c329870CpiLIZJ;
                                            final C325670Ciw c325670Ciw3 = c325670Ciw2;
                                            PlayBackEntryVO playBackEntryVO2 = playBackEntryVO;
                                            AnchorV4VM anchorV4VM3 = anchorV4VM2;
                                            final C329710CpS c329710CpS3 = c329710CpS2;
                                            try {
                                                if (!c329870Cpi.getTouched()) {
                                                    AnchorV4PlaybackArea anchorV4PlaybackArea = c325670Ciw3.d;
                                                    if (anchorV4PlaybackArea != null) {
                                                        anchorV4PlaybackArea.setAlpha(0.0f);
                                                    }
                                                    AnchorV4PlaybackArea anchorV4PlaybackArea2 = c325670Ciw3.d;
                                                    if (anchorV4PlaybackArea2 != null) {
                                                        anchorV4PlaybackArea2.LIZ(playBackEntryVO2, c325670Ciw3.g, c325670Ciw3.f, anchorV4VM3);
                                                    }
                                                    AnchorV4PlaybackArea anchorV4PlaybackArea3 = c325670Ciw3.d;
                                                    if (anchorV4PlaybackArea3 != null) {
                                                        TimonTransmit.android_view_View_post(anchorV4PlaybackArea3, new Runnable() { // from class: X.0CkE
                                                            public CallbackRunnable _d_p;

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                C329850Cpg c329850Cpg;
                                                                ViewGroup.MarginLayoutParams marginLayoutParams;
                                                                AnchorV4PlaybackArea anchorV4PlaybackArea4 = c325670Ciw3.d;
                                                                if (anchorV4PlaybackArea4 != null) {
                                                                    anchorV4PlaybackArea4.setAlpha(0.0f);
                                                                }
                                                                C329710CpS c329710CpS4 = c329710CpS3;
                                                                if (c329710CpS4 != null && (c329850Cpg = c329710CpS4.LJ) != null) {
                                                                    int i3 = c329850Cpg.LIZ;
                                                                    AnchorV4PlaybackArea anchorV4PlaybackArea5 = c325670Ciw3.d;
                                                                    if (anchorV4PlaybackArea5 != null) {
                                                                        ViewGroup.LayoutParams layoutParams = anchorV4PlaybackArea5.getLayoutParams();
                                                                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                                                            int i4 = C329870Cpi.f;
                                                                            marginLayoutParams.topMargin = i3 + C329870Cpi.k;
                                                                            marginLayoutParams.rightMargin = C329870Cpi.j;
                                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anchorV4PlaybackArea5, marginLayoutParams);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        });
                                                    }
                                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                                    valueAnimatorOfFloat.setDuration(600L);
                                                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(c325670Ciw3, 7));
                                                    AnimatorUtilsKt.doOnEnd(valueAnimatorOfFloat, new ALambdaS888S0100000_4(c325670Ciw3, 69));
                                                    valueAnimatorOfFloat.start();
                                                }
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.PlaybackFloatEntryComponent$doAnimationByExp$1$run$2$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    }, jLongValue);
                                }
                            }
                        }
                    }
                };
            }
            c325670Ciw.h = anchorV4VM.x2.LIZIZ(c329710CpSLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S1300000_7 aLambdaS40S1300000_7, Object obj) {
        String shopId;
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS40S1300000_7.s0;
        String id = ((SearchSuggestWord) aLambdaS40S1300000_7.l2).getId();
        String logId = ((SearchSuggestWordResponse) aLambdaS40S1300000_7.l1).getLogId();
        CommonMeta commonMetaBl1 = ((AnchorV4VM) aLambdaS40S1300000_7.l3).bl1();
        if (commonMetaBl1 != null) {
            shopId = commonMetaBl1.getShopId();
        } else {
            shopId = null;
        }
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, new C327960Cmd(str, id, logId, shopId), setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1300000_7(C325670Ciw c325670Ciw, AnchorV4VM anchorV4VM, PlayBackEntryVO playBackEntryVO, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = c325670Ciw;
        this.l1 = anchorV4VM;
        this.l2 = playBackEntryVO;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1300000_7(String str, SearchSuggestWord searchSuggestWord, SearchSuggestWordResponse searchSuggestWordResponse, AnchorV4VM anchorV4VM, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = searchSuggestWord;
        this.l1 = searchSuggestWordResponse;
        this.l3 = anchorV4VM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1300000_7(String str, Activity activity, ThirdParam thirdParam, AnchorV4VM anchorV4VM, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = activity;
        this.l2 = thirdParam;
        this.l3 = anchorV4VM;
    }
}
