package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C0AXQ;
import X.C0XNL;
import X.C1039903vG;
import X.C1084570eDk;
import X.C20232513zM;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.enterprise.store.Scene;
import com.ss.android.ugc.aweme.feed.api.FeedEnterpriseRecommendOnceApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class FeedBottomEnterpriseRecommendOncePresenter extends FeedBottomBasePresenter {
    public C0AXQ s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10019t = LazyKt__LazyJVMKt.lazy((FeedBottomEnterpriseRecommendOncePresenter$feedEnterpriseRecommendOnceService$2) new Function0<FeedEnterpriseRecommendOnceApi>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendOncePresenter$feedEnterpriseRecommendOnceService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ FeedEnterpriseRecommendOnceApi invoke() {
            return (FeedEnterpriseRecommendOnceApi) C1039903vG.LIZ(FeedEnterpriseRecommendOnceApi.class);
        }
    });

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    static {
        new Object() { // from class: X.0e5O
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
        LJJLIIIJLJLI("video_play_label_click");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        LJJLIIIJLJLI("video_play_label_show");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        if (qContext != null && (feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObjectS157S0100000_19(this, 57));
        }
    }

    public final void LJJLIIIJLJLI(String str) {
        Integer num;
        String groupIdForMob;
        Integer numValueOf;
        String eventType;
        FeedParam feedParamLJJ;
        LinkData linkAdData;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", "video_play_page");
        C0AXQ c0axq = this.s;
        User author = null;
        if (c0axq != null) {
            num = c0axq.LJFF;
        } else {
            num = null;
        }
        eventMapBuilderNewBuilder.appendParam("toast_type", num);
        eventMapBuilderNewBuilder.appendParam("label_source", "video_play");
        eventMapBuilderNewBuilder.appendParam("source_page", "video_publish");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            groupIdForMob = awemeLJJIJLIJ.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (linkAdData = awemeLJJIJLIJ2.getLinkAdData()) != null) {
            numValueOf = Integer.valueOf(linkAdData.saiyanLinkType);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("saiyan_link_type", numValueOf);
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null && (feedParamLJJ = videoItemParamsLJJIZ.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(LJJIJLIJ()));
        IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            author = awemeLJJIJLIJ3.getAuthor();
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) iEnterpriseServiceLJJJJLL.LJJIJ(author));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendOncePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendOncePresenter", "mobImpl", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) throws Throwable {
        String strLIZJ;
        String strLIZJ2;
        ?? LIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        Scene scene = Scene.MARKETING_TOOLS_PUBLISH;
        C0AXQ c0axq = (C0AXQ) C20232513zM.LIZ(scene, C0AXQ.class);
        if (c0axq == null) {
            return;
        }
        this.s = c0axq;
        T tReplace$default = 0;
        String aid = null;
        C20232513zM.LIZIZ(Scene.MARKETING_TOOLS_TOAST_ALL, null);
        C20232513zM.LIZIZ(scene, null);
        C0AXQ c0axq2 = this.s;
        if (c0axq2 != null) {
            strLIZJ = c0axq2.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(strLIZJ)) {
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kj3);
            asyncQueryLJIIJ.LJJIJLIJ(0);
            asyncQueryLJIIJ.LJJIIZI(11.0f);
            C0AXQ c0axq3 = this.s;
            if (c0axq3 != null) {
                strLIZIZ = c0axq3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            asyncQueryLJIIJ.LJJIII(strLIZIZ);
            asyncQueryLJIIJ.LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f060097));
            asyncQueryLJIIJ.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f06009d));
            asyncQueryLJIIJ.LJIJJ(new Rect((int) UIUtils.dip2Px(getQContext().context(), 4.0f), (int) UIUtils.dip2Px(getQContext().context(), 1.0f), (int) UIUtils.dip2Px(getQContext().context(), 4.0f), (int) UIUtils.dip2Px(getQContext().context(), 1.0f)));
        } else {
            getQuery().LJIIJ(R.id.kj3).LJJIJLIJ(8);
        }
        AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.kk0);
        C0AXQ c0axq4 = this.s;
        if (c0axq4 == null || (strLIZJ2 = c0axq4.LIZJ()) == null) {
            strLIZJ2 = "";
        }
        asyncQueryLJIIJ2.LJJIII(strLIZJ2);
        getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
        getQuery().LJIIJ(R.id.kj8).LJJIJLIJ(8);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0AXQ c0axq5 = this.s;
        if (c0axq5 != null) {
            LIZ = c0axq5.LIZ();
        } else {
            LIZ = 0;
        }
        objectRef.element = LIZ;
        if (LIZ != 0) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            }
            tReplace$default = StringsKt__StringsJVMKt.replace$default((String) LIZ, "ITEMIDPLACEHOLDER", String.valueOf(aid), false, 4, (Object) null);
        }
        objectRef.element = tReplace$default;
        ((FeedEnterpriseRecommendOnceApi) this.f10019t.getValue()).postToastStatus(0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Action() { // from class: X.0e5P
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS101S0100000_14((Function1) AFLambdaS356S0000000_4.get$arr$(310), 126));
        getQuery().LJFF(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, FeedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(FeedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4 feedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4, View view2) throws Throwable {
                Context context;
                QContext qContext = feedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4.a.getQContext();
                String simpleName = null;
                if (qContext != null) {
                    context = qContext.context();
                } else {
                    context = null;
                }
                SmartRouter.buildRoute(context, objectRef.element).open();
                ((FeedEnterpriseRecommendOnceApi) feedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4.a.f10019t.getValue()).postToastStatus(1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Action() { // from class: X.0OAs
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                }, new AConsumerS101S0100000_14((Function1) AFLambdaS356S0000000_4.get$arr$(311), 126));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(feedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomEnterpriseRecommendOncePresenter$onAsyncBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
