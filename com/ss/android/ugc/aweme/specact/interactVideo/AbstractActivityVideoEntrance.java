package com.ss.android.ugc.aweme.specact.interactVideo;

import X.C1140990fgk;
import X.C1141000fgl;
import X.C1690690tzM;
import X.C19Q0;
import X.C1BZ0;
import X.C1FOJ;
import X.C1FOT;
import X.C1FOU;
import X.C1FQA;
import X.C2309971FNg;
import X.InterfaceC1140980fgj;
import X.InterfaceC829820Wa9;
import Y.ACallableS436S0100000_50;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.specact.legacy.ISpecActService;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public abstract class AbstractActivityVideoEntrance implements C1BZ0, InterfaceC1140980fgj {
    public final C1FOU a;
    public FrameLayout b;
    public ImageView c;
    public FrameLayout d;
    public View e;
    public Aweme f;
    public FrameLayout g;
    public Context h;
    public FragmentActivity i;
    public Integer j;
    public View k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public View f12739m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public final CompositeDisposable q;

    public final String LJII() {
        String aid;
        Aweme aweme = this.f;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.C1BZ0
    public void LIZLLL() {
        CampaignLogger.INSTANCE.i("activity_video", "AbstractActivityVideoEntrance resetViewVisibility()");
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            ViewExtensionsKt.makeGone(frameLayout);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            ViewExtensionsKt.makeGone(imageView);
        }
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null) {
            ViewExtensionsKt.makeGone(frameLayout2);
        }
    }

    public final HashMap<String, String> LJFF() {
        HashMap<String, String> map = new HashMap<>();
        map.put("if_optimize", String.valueOf(this.a.LJIIIZ));
        map.put("activity_id", String.valueOf(this.a.LIZLLL));
        return map;
    }

    @Override // X.InterfaceC1140980fgj
    public final void LJ() {
        String activityId;
        AwemeActivity awemeActivity;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("activity_video", "AbstractActivityVideoEntrance onActivitySettingChange(): start");
        if (this.a.LJII == null) {
            campaignLogger.d("activity_video", "AbstractActivityVideoEntrance onActivitySettingChange(): mSubData is null");
            C1FOU c1fou = this.a;
            ISpecActService iSpecActServiceLJIILJJIL = SpecActServiceImpl.LJIILJJIL();
            Aweme aweme = this.a.LIZIZ;
            if (aweme == null || (awemeActivity = aweme.getAwemeActivity()) == null || (activityId = awemeActivity.getActivityId()) == null) {
                activityId = "";
            }
            c1fou.LJII = iSpecActServiceLJIILJJIL.LJIIIIZZ(activityId);
        }
        Task.call(new ACallableS436S0100000_50(this, 6), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJIIJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", LJII());
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LJFF());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_big_decoration_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "mobBigViewShow", "()V", "0");
    }

    public final void LJIILIIL() {
        CampaignLogger.INSTANCE.i("activity_video", "AbstractActivityVideoEntrance onClickSmall");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", LJII());
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LJFF());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_small_decoration_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "mobSmallViewClick", "()V", "0");
        LJIILL(false);
    }

    @Override // X.C1BZ0
    public void unBind() {
        CampaignLogger.INSTANCE.i("activity_video", "AbstractActivityVideoEntrance unBind()");
        C1FOU c1fou = this.a;
        c1fou.LIZ = false;
        c1fou.LIZIZ = null;
        c1fou.LIZJ = false;
        c1fou.LIZLLL = "";
        c1fou.LJ = "";
        c1fou.LJFF = "";
        c1fou.LJI = 0.0f;
        c1fou.LJII = null;
        c1fou.LJIIIIZZ = false;
        c1fou.LJIIIZ = 0;
        this.q.clear();
        View view = this.f12739m;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
    }

    public void LJIIL() {
        CampaignLogger.INSTANCE.i("activity_video", "AbstractActivityVideoEntrance onClickBig");
        this.p = false;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            ViewExtensionsKt.makeGone(frameLayout);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", "enter");
        eventMapBuilderNewBuilder.appendParam("group_id", LJII());
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LJFF());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_big_decoration_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "mobBigViewClick", "()V", "0");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbstractActivityVideoEntrance_changeSmall");
        transmitHandler.post(new Runnable() { // from class: X.1FOV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CampaignLogger.INSTANCE.i("activity_video", "AbstractActivityVideoEntrance onClick(): show small view");
                this.a.LIZJ("change_small");
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            }
        });
        LJIILL(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance.LJIIIZ():void");
    }

    public void LJIILLIIL() {
        Integer numValueOf;
        Integer numValueOf2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("activity_video", "AbstractActivityVideoEntrance showBigView(): start");
        if (this.a.LJII == null) {
            return;
        }
        if (((Number) DisableActivityVideoShowedRecordSettings.LIZ.getValue()).intValue() == 0) {
            C19Q0 c19q0 = C1FOT.f;
            String awemeId = this.a.LJFF;
            c19q0.getClass();
            Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            Keva keva = C1FOT.g;
            String[] stringArray = keva.getStringArray("keva_key_showed_big_red_packet_aweme_id", new String[0]);
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(stringArray);
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
            arrayList.add(awemeId);
            keva.storeStringArray("keva_key_showed_big_red_packet_aweme_id", (String[]) arrayList.toArray(new String[0]));
        }
        this.a.LJIIIIZZ = true;
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbstractActivityVideoEntrance showBigView(): PlayerManager.inst().isPlaying=");
            sb.append(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying());
            sb.append(", tryPausePlay");
            campaignLogger.i("activity_video", StringBuilderCache.release(sb));
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout);
        }
        FrameLayout frameLayout2 = this.b;
        if (frameLayout2 != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout2);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            ViewExtensionsKt.LJIIIIZZ(imageView);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AbstractActivityVideoEntrance showBigView(): bigViewGroup.visibility=");
        FrameLayout frameLayout3 = this.d;
        Integer numValueOf3 = null;
        if (frameLayout3 != null) {
            numValueOf = Integer.valueOf(frameLayout3.getVisibility());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(", bigRootLayout.visibility=");
        FrameLayout frameLayout4 = this.b;
        if (frameLayout4 != null) {
            numValueOf2 = Integer.valueOf(frameLayout4.getVisibility());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append(",mBigCloseIv.visibility=");
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            numValueOf3 = Integer.valueOf(imageView2.getVisibility());
        }
        sb2.append(numValueOf3);
        sb2.append(',');
        campaignLogger.i("activity_video", StringBuilderCache.release(sb2));
        if (this.p) {
            this.q.add(Observable.timer(((Number) AutoCloseBigViewTimeSettings.LIZ.getValue()).longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.single()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 225), 45)));
        }
    }

    public AbstractActivityVideoEntrance(C1FOU mSubData) {
        Intrinsics.checkNotNullParameter(mSubData, "mSubData");
        this.a = mSubData;
        this.p = ((Boolean) AutoCloseBigView.LIZ.getValue()).booleanValue();
        this.q = new CompositeDisposable();
    }

    public static void LJIIIIZZ(boolean z) {
        C1FQA lastFissionFeedPendantManager;
        if ((AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity) && (lastFissionFeedPendantManager = RecommendFeedComponentServiceImpl.LIZIZ().LIZ().getLastFissionFeedPendantManager()) != null) {
            lastFissionFeedPendantManager.LJIILLIIL(z);
        }
    }

    public final void LJIIJJI(String showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", LJII());
        eventMapBuilderNewBuilder.appendParam("show_type", showType);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LJFF());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_small_decoration_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "mobSmallViewShow", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIILL(final boolean z) {
        int i;
        String strLIZ = this.a.LIZ();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbstractActivityVideoEntrance: onClick:SmartRouter open:  url = ");
        sb.append(strLIZ);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        C1FOU c1fou = this.a;
        String activityId = c1fou.LIZLLL;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        int i2 = c1fou.LJIIIZ;
        String str = c1fou.LJFF;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        C2309971FNg.LJ("activity_video_click", 0, activityId, i, i2, str, null);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.h, strLIZ);
        smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.1FNh
            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                int i3;
                super.onSuccess();
                C1FOU c1fou2 = this.LIZ.a;
                String str2 = c1fou2.LIZLLL;
                if (z) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                C2309971FNg.LIZ(0, str2, i3, c1fou2.LJIIIZ, c1fou2.LJFF);
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onFail(String str2, String str3) {
                int i3;
                super.onFail(str2, str3);
                C1FOU c1fou2 = this.LIZ.a;
                String str4 = c1fou2.LIZLLL;
                if (z) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                C2309971FNg.LIZ(1, str4, i3, c1fou2.LJIIIZ, c1fou2.LJFF);
            }
        });
        smartRouteBuildRoute.open();
    }

    public void LJIILJJIL(boolean z) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentShowTab3;
        this.p = false;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("activity_video", "AbstractActivityVideoEntrance onClose()");
        C1FOU c1fou = this.a;
        String activityId = c1fou.LIZLLL;
        int i = c1fou.LJIIIZ;
        String str = c1fou.LJFF;
        ALambdaS17S0010000_6 aLambdaS17S0010000_6 = new ALambdaS17S0010000_6(z, 10);
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        C2309971FNg.LJ("activity_video_close", 0, activityId, 1, i, str, aLambdaS17S0010000_6);
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("click_type", "auto_close");
            eventMapBuilderNewBuilder.appendParam("group_id", LJII());
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LJFF());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_big_decoration_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "mobAutoCloseBig", "()V", "0");
        } else {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("click_type", "close");
            eventMapBuilderNewBuilder2.appendParam("group_id", LJII());
            eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) LJFF());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_big_decoration_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "mobCloseBig", "()V", "0");
        }
        FrameLayout frameLayout = this.b;
        String strCurrentShowTab4 = null;
        if (frameLayout != null) {
            frameLayout.setBackground(null);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            ViewExtensionsKt.LJII(imageView);
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container")) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab2 = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab2 = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_home")) {
                InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                if (homeSideBarAbility != null && homeSideBarAbility.LJIILIIL()) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AbstractActivityVideoEntrance onClose(): TopTab = ");
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null) {
                    strCurrentShowTab3 = topTabAbility2.currentShowTab();
                } else {
                    strCurrentShowTab3 = null;
                }
                sb.append(strCurrentShowTab3);
                sb.append(", BottomTab = ");
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    strCurrentShowTab4 = bottomTabAbility2.currentShowTab();
                }
                sb.append(strCurrentShowTab4);
                campaignLogger.w("activity_video", StringBuilderCache.release(sb));
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            }
        }
    }

    public final void LJI(int i, int i2) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbstractActivityVideoEntrance bindStubId(): bigStub = ");
        sb.append(i);
        sb.append(", smallStub = ");
        sb.append(i2);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        this.j = Integer.valueOf(i);
        this.l = Integer.valueOf(i2);
    }

    @Override // X.C1BZ0
    public void LIZ(Aweme aweme, float f) {
        String activityId;
        Aweme aweme2;
        AwemeActivity awemeActivity;
        Long showDelayTime;
        Video video;
        if (!C1141000fgl.LIZ(aweme)) {
            return;
        }
        this.f = aweme;
        if (aweme != null) {
            C1FOU c1fou = this.a;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            Context context = this.h;
            AwemeActivity awemeActivity2 = aweme.getAwemeActivity();
            Integer numValueOf = null;
            if (awemeActivity2 != null) {
                activityId = awemeActivity2.getActivityId();
            } else {
                activityId = null;
            }
            c1fou.getClass();
            ICampaignPendantAndDialogService iCampaignPendantAndDialogServiceLIZIZ = CampaignPendantAndDialogManager.LIZIZ();
            if (iCampaignPendantAndDialogServiceLIZIZ != null && iCampaignPendantAndDialogServiceLIZIZ.LIZ() && c1fou.LJII != null && c1fou.LIZ && c1fou.LIZIZ != null && Intrinsics.areEqual(aid, c1fou.LJFF) && f <= c1fou.LJI) {
                c1fou.LJI = Float.MAX_VALUE;
                if (!c1fou.LIZJ(aid, activityId) && ((!(context instanceof IMainActivity) || !HomepageDetailService.LIZ().LJJIJIIJI((FragmentActivity) context)) && (aweme2 = c1fou.LIZIZ) != null && (awemeActivity = aweme2.getAwemeActivity()) != null && (showDelayTime = awemeActivity.getShowDelayTime()) != null)) {
                    long jLongValue = showDelayTime.longValue();
                    Aweme aweme3 = c1fou.LIZIZ;
                    if (aweme3 != null && (video = aweme3.getVideo()) != null) {
                        float duration = (video.getDuration() * f) / 100.0f;
                        if (c1fou.LIZIZ() && (!StringsKt__StringsKt.isBlank(c1fou.LIZ())) && duration >= jLongValue) {
                            C1FOJ c1foj = c1fou.LJII;
                            if (c1foj != null && c1foj.LJ()) {
                                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("AbstractActivityVideoEntrance onPlayProgressChange(): show big viewaweme=");
                                sb.append(LJII());
                                sb.append(", progress=");
                                sb.append(f);
                                sb.append(", inAnimation=");
                                sb.append(this.o);
                                sb.append(",bigRootLayout?.visibility=");
                                FrameLayout frameLayout = this.b;
                                if (frameLayout != null) {
                                    numValueOf = Integer.valueOf(frameLayout.getVisibility());
                                }
                                sb.append(numValueOf);
                                campaignLogger.i("activity_video", StringBuilderCache.release(sb));
                                LJIILLIIL();
                            } else {
                                c1fou.LJI = f;
                            }
                        }
                    }
                }
            }
        }
        FrameLayout frameLayout2 = this.b;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0 && !this.o) {
            CampaignLogger.INSTANCE.i("activity_video", "AbstractActivityVideoEntrance onPlayProgressChange(): tryPausePlay");
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
    }

    @Override // X.C1BZ0
    public void LIZIZ(View view, Aweme aweme, boolean z, FragmentActivity fragmentActivity) {
        String activityId;
        String activityId2;
        String activityId3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbstractActivityVideoEntrance onBind(): feedRootView=");
        sb.append(view);
        sb.append(", aweme=");
        sb.append(aweme);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        this.p = ((Boolean) AutoCloseBigView.LIZ.getValue()).booleanValue();
        this.e = view;
        this.h = view.getContext();
        this.i = fragmentActivity;
        C1FOU c1fou = this.a;
        int iLJIIIIZZ = 0;
        c1fou.LIZ = false;
        c1fou.LJIIIIZZ = false;
        if (aweme != null && aweme.getAwemeActivity() != null) {
            AwemeActivity awemeActivity = aweme.getAwemeActivity();
            if (awemeActivity != null) {
                activityId = awemeActivity.getActivityId();
            } else {
                activityId = null;
            }
            if (!TextUtils.isEmpty(activityId)) {
                c1fou.LIZ = true;
                c1fou.LIZIZ = aweme;
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                c1fou.LJFF = aid;
                c1fou.LIZJ = z;
                AwemeActivity awemeActivity2 = aweme.getAwemeActivity();
                if (awemeActivity2 == null || (activityId2 = awemeActivity2.getActivityId()) == null) {
                    activityId2 = "";
                }
                c1fou.LIZLLL = activityId2;
                c1fou.LJI = Float.MAX_VALUE;
                ISpecActService iSpecActServiceLJIILJJIL = SpecActServiceImpl.LJIILJJIL();
                AwemeActivity awemeActivity3 = aweme.getAwemeActivity();
                if (awemeActivity3 != null && (activityId3 = awemeActivity3.getActivityId()) != null) {
                    str = activityId3;
                }
                c1fou.LJII = iSpecActServiceLJIILJJIL.LJIIIIZZ(str);
                C1140990fgk c1140990fgkLIZ = InteractVideoService.LIZLLL().LIZ(c1fou.LIZLLL);
                if (c1140990fgkLIZ != null) {
                    iLJIIIIZZ = c1140990fgkLIZ.LJIIIIZZ();
                }
                c1fou.LJIIIZ = iLJIIIIZZ;
                LJIIIZ();
                LIZLLL();
                C1FOJ c1foj = this.a.LJII;
                if (c1foj != null) {
                    Context context = this.h;
                    Intrinsics.checkNotNull(context);
                    c1foj.LJIIIIZZ(context, null);
                }
                if (!this.n) {
                    campaignLogger.i("activity_video", "AbstractActivityVideoEntrance onBind(): 注册ActivitySettingChangeListener");
                    SpecActServiceImpl.LJIILJJIL().LJII(this);
                    this.n = true;
                    return;
                }
                return;
            }
        }
        campaignLogger.i("activity_video", "AbstractActivityVideoEntrance onBind(): mSubData不合法");
    }
}
