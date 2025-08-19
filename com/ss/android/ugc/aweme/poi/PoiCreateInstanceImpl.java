package com.ss.android.ugc.aweme.poi;

import X.AbstractC20739915z0;
import X.C0LXK;
import X.C1003640c7D;
import X.C1012840cM3;
import X.C1013550cNC;
import X.C1229404kj;
import X.C1489890olU;
import X.C1489900olV;
import X.C1495110otu;
import X.C163E;
import X.C16B2;
import X.C16B5;
import X.C16CJ;
import X.C16CK;
import X.C16CL;
import X.C16CO;
import X.C16CS;
import X.C16XD;
import X.C16XJ;
import X.C16XT;
import X.C16YA;
import X.C1ASF;
import X.C20137913k6;
import X.C20739515yw;
import X.C20739615yx;
import X.C20741115zC;
import X.C20778916Cq;
import X.C20781616Dr;
import X.C2162508Sm;
import X.C2223008gb;
import X.C2223108gc;
import X.InterfaceC21598119Xs;
import X.InterfaceC545250LJw;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.location.ByteLocationTtnetHttpClientImpl;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.anchor.goods.publish.EditGoodsAnchorExtension;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.GroupExtensionStateModel;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeFeedExtraParams;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedPoiRankReqStruct;
import com.ss.android.ugc.aweme.poi.collect.view.PoiRankFeedBottomCollectView;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.detail.bottom.NormalPoiDetailFeedPanel;
import com.ss.android.ugc.aweme.poi.detail.bottom.PoiTradeGoodsDouFeedPanel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.TagRateAggInfo;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveySourceType;
import com.ss.android.ugc.aweme.poi.profile.ExploreStoresEntryService;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiSpuRateListActivity;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.poi.ugc.CommentTabUgcRateListFragment;
import com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateApi;
import com.ss.android.ugc.aweme.poi.ugc.UgcRateListInterceptor;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiRoomBookBottomWidget;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailRouterInterceptor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.poi.PoiTaskModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiCreateInstanceImpl implements IPoiCreateInstanceService {
    public static volatile PoiCreateInstanceImpl LIZ;

    public static PoiCreateInstanceImpl LJJJJJ() {
        if (LIZ == null) {
            synchronized (PoiCreateInstanceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiCreateInstanceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LIZIZ(AnchorType anchorType, FeedAnchorLayout rootView) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LJJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final Class<? extends Activity> LJJIFFI() {
        return PoiSpuRateListActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LJJIIJZLJL() {
        ExploreStoresEntryService exploreStoresEntryService = ExploreStoresEntryService.a;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LJJJIL() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.16CO] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C16CO LJ() {
        return new C16CS() { // from class: X.16CO
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C1003640c7D LJFF() {
        return new C1003640c7D();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0olV] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C1489900olV LJII() {
        return new InterfaceC545250LJw() { // from class: X.0olV
            @Override // X.InterfaceC545250LJw
            public final void LIZ(BaseShortVideoContext videoContext, LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) {
                PoiTaskModel poiPublishTask;
                String string;
                String poiContentExtra;
                Intrinsics.checkNotNullParameter(videoContext, "videoContext");
                Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                CommerceModel commerceModel = videoContext.getCommerceModel();
                if (commerceModel != null && (poiPublishTask = commerceModel.getPoiPublishTask()) != null) {
                    POIModel pOIModel = videoContext.getPOIModel();
                    String taskId = poiPublishTask.getTaskId();
                    String str = "";
                    if (taskId == null) {
                        taskId = "";
                    }
                    fieldMap.put("life_task_id", taskId);
                    fieldMap.put("life_task_type", String.valueOf(poiPublishTask.getTaskType()));
                    String taskOrderId = poiPublishTask.getTaskOrderId();
                    if (taskOrderId == null) {
                        taskOrderId = "";
                    }
                    fieldMap.put("life_task_order_id", taskOrderId);
                    String taskExtra = poiPublishTask.getTaskExtra();
                    if (taskExtra == null) {
                        taskExtra = "";
                    }
                    fieldMap.put("life_task_extra", taskExtra);
                    String taskId2 = poiPublishTask.getTaskId();
                    if (taskId2 == null) {
                        taskId2 = "";
                    }
                    C1489610ol2.LIZIZ("life_task_id", taskId2);
                    Integer taskType = poiPublishTask.getTaskType();
                    if (taskType == null || (string = taskType.toString()) == null) {
                        string = "";
                    }
                    C1489610ol2.LIZIZ("life_task_type", string);
                    String taskOrderId2 = poiPublishTask.getTaskOrderId();
                    if (taskOrderId2 == null) {
                        taskOrderId2 = "";
                    }
                    C1489610ol2.LIZIZ("life_task_order_id", taskOrderId2);
                    if (pOIModel != null && (poiContentExtra = pOIModel.getPoiContentExtra()) != null) {
                        try {
                            String strOptString = new JSONObject(poiContentExtra).optString("security_audit");
                            if (strOptString != null) {
                                str = strOptString;
                            }
                            C1489610ol2.LIZIZ("security_audit", str);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.PoiTaskPublishServiceExtension", "handleSchemaReportOutParams", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final GroupExtensionStateModel LJIILJJIL() {
        return new GroupExtensionStateModel();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C1013550cNC LJIJ() {
        return new C1013550cNC();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.16Dr] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C20781616Dr LJIJJLI() {
        return new IInterceptor() { // from class: X.16Dr
            public final List<IInterceptor> a = CollectionsKt__CollectionsKt.listOf((Object[]) new IInterceptor[]{new IInterceptor() { // from class: X.0kj6
                @Override // com.bytedance.router.interceptor.IInterceptor
                public final String getName() {
                    return "PoiBackToPageInterceptor";
                }

                @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
                public final /* synthetic */ int getPriority() {
                    return IInterceptor.CC.$default$getPriority(this);
                }

                /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0008 A[PHI: r3
                  0x0008: PHI (r3v5 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String) binds: [B:15:0x001c, B:6:0x0005] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.bytedance.router.interceptor.IInterceptor
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r6) {
                    /*
                        r5 = this;
                        r4 = 0
                        if (r6 == 0) goto L4
                        goto Lc
                    L4:
                        r3 = r4
                        if (r6 == 0) goto L8
                        goto L18
                    L8:
                        r2 = r4
                        if (r6 == 0) goto L36
                        goto L24
                    Lc:
                        android.net.Uri r1 = r6.getUri()     // Catch: java.lang.Exception -> L4c
                        if (r1 == 0) goto L4
                        java.lang.String r0 = "life_launch_mode"
                        java.lang.String r3 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L4c
                    L18:
                        android.net.Uri r1 = r6.getUri()     // Catch: java.lang.Exception -> L4c
                        if (r1 == 0) goto L8
                        java.lang.String r0 = "life_bdx_tag"
                        java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L4c
                    L24:
                        android.net.Uri r1 = r6.getUri()     // Catch: java.lang.Exception -> L4c
                        if (r1 == 0) goto L36
                        java.lang.String r0 = "fun_go_back"
                        java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L4c
                        if (r0 == 0) goto L36
                        java.lang.Integer r4 = kotlin.text.StringsKt.toIntOrNull(r0)     // Catch: java.lang.Exception -> L4c
                    L36:
                        boolean r0 = X.C041T.LIZ(r3)     // Catch: java.lang.Exception -> L4c
                        if (r0 == 0) goto L5b
                        boolean r0 = X.C041T.LIZ(r2)     // Catch: java.lang.Exception -> L4c
                        if (r0 == 0) goto L5b
                        if (r4 == 0) goto L5b
                        int r1 = r4.intValue()     // Catch: java.lang.Exception -> L4c
                        r0 = 1
                        if (r0 != r1) goto L5b
                        return r0
                    L4c:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.p.int2.poi101"
                        java.lang.String r0 = "matintrul1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
                    L5b:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1334650kj6.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
                }

                /* JADX WARN: Removed duplicated region for block: B:5:0x0005  */
                @Override // com.bytedance.router.interceptor.IInterceptor
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onInterceptRoute(android.content.Context r7, com.bytedance.router.RouteIntent r8) {
                    /*
                        r6 = this;
                        r5 = 0
                        r4 = 0
                        if (r8 == 0) goto L5
                        goto L9
                    L5:
                        r3 = r4
                        if (r8 == 0) goto L21
                        goto L15
                    L9:
                        android.net.Uri r1 = r8.getUri()     // Catch: java.lang.Exception -> L5e
                        if (r1 == 0) goto L5
                        java.lang.String r0 = "life_launch_mode"
                        java.lang.String r3 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L5e
                    L15:
                        android.net.Uri r1 = r8.getUri()     // Catch: java.lang.Exception -> L5e
                        if (r1 == 0) goto L21
                        java.lang.String r0 = "life_bdx_tag"
                        java.lang.String r4 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L5e
                    L21:
                        kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.poi.utils.backtopage.PoiPageControl.a     // Catch: java.lang.Exception -> L5e
                        boolean r0 = X.C041T.LIZ(r4)     // Catch: java.lang.Exception -> L5e
                        r2 = 1
                        if (r0 == 0) goto L5d
                        kotlin.Lazy<com.ss.android.ugc.aweme.poi.utils.backtopage.PageStackLifecycle> r0 = com.ss.android.ugc.aweme.poi.utils.backtopage.PoiPageControl.b     // Catch: java.lang.Exception -> L5e
                        java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L5e
                        com.ss.android.ugc.aweme.poi.utils.backtopage.PageStackLifecycle r1 = (com.ss.android.ugc.aweme.poi.utils.backtopage.PageStackLifecycle) r1     // Catch: java.lang.Exception -> L5e
                        java.util.LinkedList r0 = r1.LIZ()     // Catch: java.lang.Exception -> L5e
                        boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L5e
                        if (r0 != 0) goto L54
                        if (r4 == 0) goto L54
                        int r0 = r4.length()     // Catch: java.lang.Exception -> L5e
                        if (r0 == 0) goto L54
                        java.lang.String r0 = "clear_top"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)     // Catch: java.lang.Exception -> L5e
                        if (r0 == 0) goto L50
                        r1.LIZIZ(r4)     // Catch: java.lang.Exception -> L5e
                        return r2
                    L50:
                        r1.LIZIZ(r4)     // Catch: java.lang.Exception -> L5e
                        return r2
                    L54:
                        android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()     // Catch: java.lang.Exception -> L5e
                        if (r0 == 0) goto L5d
                        r0.finish()     // Catch: java.lang.Exception -> L5e
                    L5d:
                        return r2
                    L5e:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.p.int2.poi101"
                        java.lang.String r2 = "ointrou"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1334650kj6.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
                }
            }, new C979730bUe(), new C16BG(), new C1494405mN(), new C207672168d(), new C1334300kiX(), new GoodsDetailRouterInterceptor(), new C1916870zsA(), new UgcRateListInterceptor(), new C1030250co8()});
            public IInterceptor b;

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "PoiRouteInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Object objCreateFailure;
                List<IInterceptor> listLJIILJJIL;
                Object next;
                String url;
                try {
                    if (C3155014c.LIZ()) {
                        C20782016Dv c20782016Dv = C20781916Du.LIZ;
                        if (routeIntent == null || (url = routeIntent.getUrl()) == null) {
                            url = "";
                        }
                        if (url.length() != 0) {
                            LinkedList<String> linkedList = C20781916Du.LJIIIIZZ;
                            if (linkedList.isEmpty() || !Intrinsics.areEqual(url, linkedList.get(linkedList.size() - 1))) {
                                linkedList.add(url);
                                if (linkedList.size() > 5) {
                                    linkedList.removeFirst();
                                }
                            }
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.int2.poi209", "sauriindemod1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C20781916Du.LIZ(thM1869exceptionOrNullimpl);
                }
                if (C1489230okQ.LIZ()) {
                    listLJIILJJIL = LocalLifeService.LIZIZ().LJIILJJIL();
                } else {
                    listLJIILJJIL = this.a;
                }
                Iterator<T> it = listLJIILJJIL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((IInterceptor) next).matchInterceptRules(routeIntent)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IInterceptor iInterceptor = (IInterceptor) next;
                this.b = iInterceptor;
                if (iInterceptor != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                if (context == null) {
                    return false;
                }
                IInterceptor iInterceptor = this.b;
                if (iInterceptor != null) {
                    return iInterceptor.onInterceptRoute(context, routeIntent);
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final PoiConnectMonitorInterceptor LJIL() {
        return new PoiConnectMonitorInterceptor();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0olU] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C1489890olU LJJIIZ() {
        return new InterfaceC545250LJw() { // from class: X.0olU
            /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[PHI: r7
              0x0095: PHI (r7v7 java.lang.String) = (r7v3 java.lang.String), (r7v9 java.lang.String) binds: [B:38:0x00f7, B:23:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC545250LJw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r24, java.util.LinkedHashMap<java.lang.String, java.lang.String> r25, java.util.List<com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo> r26) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 868
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1489890olU.LIZ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.util.LinkedHashMap, java.util.List):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final EditGoodsAnchorExtension LJJIJ() {
        AnchorRepository anchorRepository = C16B2.LIZ;
        return new EditGoodsAnchorExtension();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final ByteLocationTtnetHttpClientImpl LJJJ() {
        return new ByteLocationTtnetHttpClientImpl();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C16XD LJIILLIIL() {
        return new C16XD(new C16XJ(C16B2.LIZ));
    }

    public static IPoiCreateInstanceService LJJJJIZL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiCreateInstanceService.class, false);
        if (serviceFromMap != null) {
            return (IPoiCreateInstanceService) serviceFromMap;
        }
        return LJJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final PoiPublishExtension LJJIII() {
        AnchorRepository anchorRepository = C16B2.LIZ;
        return new PoiPublishExtension(new C16XT(anchorRepository), new C16XD(new C16XJ(anchorRepository)));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final PoiTaskPublishExtension LJJIIZI() {
        AnchorRepository anchorRepository = C16B2.LIZ;
        return new PoiTaskPublishExtension(new C16YA(anchorRepository), new C16XD(new C16XJ(anchorRepository)));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final ViewModel LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return ViewModelProviders.of(fragment).get(PoiFeedCollectViewModel.class);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.16CK] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C16CK LJIIJ(Object manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        final ActionsManager actionsManager = (ActionsManager) manager;
        return new OptionAction(actionsManager) { // from class: X.16CK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(actionsManager);
                Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.post(new C20138013k7(this.b));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final void LJIILIIL(Aweme aweme) {
        EventBusWrapper.post(new C20137913k6(aweme));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C1229404kj LJJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1229404kj(context);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C2162508Sm LJJIJIIJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2162508Sm(context);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C1ASF LJJIJIIJIL(C1012840cM3 childPagerAdapter) {
        Intrinsics.checkNotNullParameter(childPagerAdapter, "childPagerAdapter");
        return new C1ASF(childPagerAdapter);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.16CJ] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C16CJ LJJIJLIJ(Object manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        final ActionsManager actionsManager = (ActionsManager) manager;
        return new OptionAction(actionsManager) { // from class: X.16CJ
            public static final /* synthetic */ int h = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(actionsManager);
                Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.post(new C20137913k6(this.b));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final PoiRankFeedBottomCollectView LJJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PoiRankFeedBottomCollectView(context, null, 6, 0);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final int LJIIL(AnchorType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        AnchorRepository anchorRepository = C16B2.LIZ;
        int i = C1495110otu.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return C16B2.LJI;
            }
            return C16B2.LJII;
        }
        return C16B2.LJ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final int LJJIJIL(AnchorType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        AnchorRepository anchorRepository = C16B2.LIZ;
        int i = C1495110otu.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return C16B2.LJFF;
            }
            return C16B2.LJII;
        }
        return C16B2.LJ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C163E LJJIZ(View view, LocationResult locationResult) {
        return new C163E(view, locationResult);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C20741115zC LJIIIZ(FragmentActivity fragmentActivity, FeedParam param) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(param, "param");
        return new C20741115zC(fragmentActivity, param);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final NormalPoiDetailFeedPanel LJIJI(FeedParam param, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(param, "param");
        return new NormalPoiDetailFeedPanel();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final PoiTradeGoodsDouFeedPanel LJJ(FeedParam param, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(param, "param");
        return new PoiTradeGoodsDouFeedPanel(param);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final AbstractC20739915z0 LJJI(int i, C20739615yx params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C20739515yw.LIZ(i, params);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C0LXK LJJIJL(Context context, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return new C0LXK(context, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C2223008gb LJJIL(Context context, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return new C2223008gb(context, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final PoiFlippedRestaurantBottomWidget LJIIJJI(Context context, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget = new PoiFlippedRestaurantBottomWidget(context, null, 6);
        poiFlippedRestaurantBottomWidget.setFeedParam(feedParam);
        return poiFlippedRestaurantBottomWidget;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final PoiRoomBookBottomWidget LJIJJ(Context context, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        PoiRoomBookBottomWidget poiRoomBookBottomWidget = new PoiRoomBookBottomWidget(context, null, 6);
        poiRoomBookBottomWidget.setFeedParam(feedParam);
        return poiRoomBookBottomWidget;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final Fragment LJI(Aweme aweme, boolean z) {
        if (z) {
            AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment = new AbsCommentHunterPageItemFragment() { // from class: X.16Cp

                /* renamed from: J, reason: collision with root package name */
                public static final /* synthetic */ int f4256J = 0;
                public PoiTradeGoodsLifeComment A;
                public String B;
                public TagRateAggInfo C;
                public UgcSceneType D;
                public String E;
                public String F;
                public String G;
                public boolean H;
                public boolean I;
                public String w;
                public PoiBundle x;
                public final String y;
                public PoiStruct z;

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/poi/ugc/LifeServiceRateCommentTemplateFragment";
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "LifeServiceRateCommentTemplateFragment";
                }

                @Override // X.AbstractC1060640db9
                public final int uV() {
                    return 8;
                }

                @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onDestroy() {
                    super.onDestroy();
                    EventBusWrapper.unregister(this);
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final String getTabName() {
                    String tagRateTypeText;
                    TagRateAggInfo tagRateAggInfo = this.C;
                    if (tagRateAggInfo == null || (tagRateTypeText = tagRateAggInfo.getTagRateTypeText()) == null) {
                        return "";
                    }
                    return tagRateTypeText;
                }

                {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.y = string;
                    this.B = "";
                    this.E = "";
                    this.F = "";
                    this.G = "";
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final long BV() {
                    Long totalCount;
                    TagRateAggInfo tagRateAggInfo = this.C;
                    if (tagRateAggInfo != null && (totalCount = tagRateAggInfo.getTotalCount()) != null) {
                        return totalCount.longValue();
                    }
                    return 0L;
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final Observable<String> CV() {
                    C1908570zem c1908570zem = LifeServiceRateApi.LIZ;
                    String str = this.y;
                    c1908570zem.getClass();
                    LifeServiceRateApi lifeServiceRateApiLIZ = C1908570zem.LIZ(str, false);
                    boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
                    String str2 = this.w;
                    if (str2 == null) {
                        str2 = "";
                    }
                    return lifeServiceRateApiLIZ.getRateListStr(zIsLocationEnabled ? 1 : 0, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                }

                public final EventMapBuilder HV() {
                    String string;
                    String str;
                    Map mapEmptyMap;
                    Long totalCount;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    TagRateAggInfo tagRateAggInfo = this.C;
                    if (tagRateAggInfo == null || (totalCount = tagRateAggInfo.getTotalCount()) == null || (string = totalCount.toString()) == null) {
                        string = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("comment_cnt", string);
                    if (IV()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_landing", str);
                    PoiBundle poiBundle = this.x;
                    if (poiBundle == null || (mapEmptyMap = poiBundle.ugcMobParams) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    C0BEH.LIZIZ(mapEmptyMap, eventMapBuilderNewBuilder);
                    return eventMapBuilderNewBuilder;
                }

                public final boolean IV() {
                    long commentCount;
                    TagRateAggInfo tagRateAggInfo;
                    Integer showTagRateTab;
                    AwemeStatistics statistics;
                    Aweme aweme2 = this.c;
                    if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                        commentCount = statistics.getCommentCount();
                    } else {
                        commentCount = 0;
                    }
                    if (commentCount > 0 || (tagRateAggInfo = this.C) == null || (showTagRateTab = tagRateAggInfo.getShowTagRateTab()) == null || showTagRateTab.intValue() != 1) {
                        return false;
                    }
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final String zV() {
                    boolean z2;
                    String str = this.w;
                    if (str != null && str.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        return null;
                    }
                    Uri uri = Uri.parse(this.w);
                    if (uri.isOpaque()) {
                        return null;
                    }
                    return uri.getQueryParameter("params_for_container");
                }

                public final void parseData() {
                    String rateRouterUrl;
                    Integer numValueOf;
                    String str;
                    String str2;
                    String str3;
                    String rateRouterUrl2;
                    TagRateAggInfo tagRateAggInfo = this.C;
                    boolean z2 = false;
                    if (tagRateAggInfo != null && (rateRouterUrl2 = tagRateAggInfo.getRateRouterUrl()) != null && rateRouterUrl2.length() > 0) {
                        z2 = true;
                    }
                    HashMap<String, String> map = null;
                    if (z2) {
                        TagRateAggInfo tagRateAggInfo2 = this.C;
                        if (tagRateAggInfo2 != null) {
                            rateRouterUrl = tagRateAggInfo2.getRateRouterUrl();
                        } else {
                            rateRouterUrl = null;
                        }
                    } else {
                        rateRouterUrl = "aweme://poi/ugc/rate/list";
                    }
                    Uri uri = Uri.parse(rateRouterUrl);
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    Intrinsics.checkNotNull(uri);
                    Intrinsics.checkNotNull(builderBuildUpon);
                    UgcSceneType ugcSceneType = this.D;
                    if (ugcSceneType != null) {
                        numValueOf = Integer.valueOf(ugcSceneType.getValue());
                    } else {
                        numValueOf = null;
                    }
                    JV(builderBuildUpon, uri, "scene_type", String.valueOf(numValueOf));
                    String str4 = this.E;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    JV(builderBuildUpon, uri, "poi_id", str4);
                    String str6 = this.F;
                    if (str6 == null) {
                        str6 = "";
                    }
                    JV(builderBuildUpon, uri, "spu_id", str6);
                    String str7 = this.G;
                    if (str7 == null) {
                        str7 = "";
                    }
                    JV(builderBuildUpon, uri, "module_type", str7);
                    String str8 = "0";
                    if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    JV(builderBuildUpon, uri, "location_permission", str);
                    if (!C1488660ojV.LIZIZ()) {
                        str8 = ProfileManager.VERSION;
                    }
                    JV(builderBuildUpon, uri, "show_rate_digg_hint", str8);
                    PoiBundle poiBundle = this.x;
                    if (poiBundle != null) {
                        map = poiBundle.ugcMobParams;
                    }
                    JV(builderBuildUpon, uri, "ugc_mob_params", FormatExtensionKtKt.toJSONString(map));
                    PoiBundle poiBundle2 = this.x;
                    if (poiBundle2 == null || (str2 = poiBundle2.from) == null) {
                        str2 = "";
                    }
                    JV(builderBuildUpon, uri, "enter_from", str2);
                    PoiBundle poiBundle3 = this.x;
                    if (poiBundle3 != null && (str3 = poiBundle3.enterMethod) != null) {
                        str5 = str3;
                    }
                    JV(builderBuildUpon, uri, "enter_method", str5);
                    builderBuildUpon.appendQueryParameter("life_video_tab_mode", ProfileManager.VERSION);
                    this.w = builderBuildUpon.build().toString();
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final Map<String, Object> xV() {
                    String string;
                    String str;
                    String tagRateTypeText;
                    String str2;
                    Long totalCount;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("start_time", String.valueOf(this.q));
                    pairArr[1] = TuplesKt.to("is_preload", ProfileManager.VERSION);
                    String str3 = this.w;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    pairArr[2] = TuplesKt.to("router_url", str3);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        TagRateAggInfo tagRateAggInfo = this.C;
                        if (tagRateAggInfo == null || (totalCount = tagRateAggInfo.getTotalCount()) == null || (string = totalCount.toString()) == null) {
                            string = "";
                        }
                        jSONObject.put("comment_cnt", string);
                        PoiBundle poiBundle = this.x;
                        if (poiBundle == null || (str = poiBundle.enterId) == null) {
                            str = "";
                        }
                        jSONObject.put("comment_tab_enter_id", str);
                        TagRateAggInfo tagRateAggInfo2 = this.C;
                        if (tagRateAggInfo2 == null || (tagRateTypeText = tagRateAggInfo2.getTagRateTypeText()) == null) {
                            tagRateTypeText = "";
                        }
                        jSONObject.put("tab_name", tagRateTypeText);
                        String str5 = this.B;
                        if (str5 == null) {
                            str5 = "";
                        }
                        jSONObject.put("from_group_id", str5);
                        if (IV()) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        jSONObject.put("is_landing", str2);
                        String str6 = this.E;
                        if (str6 == null) {
                            str6 = "";
                        }
                        jSONObject.put("poi_id", str6);
                        String str7 = this.F;
                        if (str7 != null) {
                            str4 = str7;
                        }
                        Result.m1866constructorimpl(jSONObject.put("product_id", str4));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.LifeServiceRateCommentTemplateFragment", "appendClientDataParams", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    pairArr[3] = TuplesKt.to("tracker_params", jSONObject);
                    return MapsKt__MapsKt.mutableMapOf(pairArr);
                }

                @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onCreate(Bundle bundle) {
                    super.onCreate(bundle);
                    EventBusWrapper.register(this);
                }

                @Subscribe
                public final void onPoiFeedSyncDataEvent(C0LR8 event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    FV(event.LIZ, "notification", "data");
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                public final void onTabSelected(String str) {
                    super.onTabSelected(str);
                    if (!this.I) {
                        if (IV()) {
                            str = "landing";
                        }
                        C1001060c33 c1001060c33LIZIZ = new C1001050c32(null).LIZIZ();
                        EventMapBuilder eventMapBuilderHV = HV();
                        eventMapBuilderHV.appendParam("enter_method", str);
                        Map<String, String> mapBuilder = eventMapBuilderHV.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        c1001060c33LIZIZ.LIZ("show_poi_video_comment_tab", mapBuilder);
                        this.I = true;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:102:0x019d  */
                /* JADX WARN: Removed duplicated region for block: B:104:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
                /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x00d5  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x010f  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x011f  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0129  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x0133  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x013d  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x014d  */
                /* JADX WARN: Removed duplicated region for block: B:86:0x0157  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x0161  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x016b  */
                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCommentRootChange(com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r7) {
                    /*
                        Method dump skipped, instructions count: 417
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20778816Cp.onCommentRootChange(com.ss.android.ugc.aweme.comment.root.CommentRoot):void");
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                public final void onCommentPageShow(Activity activity, Integer num) {
                    super.onCommentPageShow(activity, num);
                    if (!this.H) {
                        C1001060c33 c1001060c33LIZIZ = new C1001050c32(null).LIZIZ();
                        Map<String, String> mapBuilder = HV().builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        c1001060c33LIZIZ.LIZ("show_poi_video_comment_tab_entrance", mapBuilder);
                        this.H = true;
                    }
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, androidx.fragment.app.Fragment
                public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
                    parseData();
                    return viewOnCreateView;
                }

                public final void JV(Uri.Builder builder, Uri uri, String str, String str2) {
                    if (uri.getQueryParameter(str) == null) {
                        builder.appendQueryParameter(str, str2);
                    }
                }
            };
            absCommentHunterPageItemFragment.c = aweme;
            return absCommentHunterPageItemFragment;
        }
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && aBManager.getIntValue(true, "poi_video_comment_page_to_lynx", 31744, 0) == 1) {
            C20778916Cq c20778916Cq = new C20778916Cq();
            c20778916Cq.e = aweme;
            return c20778916Cq;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        CommentTabUgcRateListFragment commentTabUgcRateListFragment = new CommentTabUgcRateListFragment();
        commentTabUgcRateListFragment.u1 = aweme;
        Bundle bundle = new Bundle();
        bundle.putLong("activity_create_timestamp", jElapsedRealtime);
        commentTabUgcRateListFragment.setArguments(bundle);
        return commentTabUgcRateListFragment;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C2223108gc LJJJJ(Context context, PoiStruct poiStruct, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return new C2223108gc(context, poiStruct, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final String LJJII(String str, PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct, PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct2) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        return GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiAwemeFeedExtraParams(SimpleLocationHelper.Companion.isLocationEnabled(), 0, str, poiFeedPoiRankReqStruct2, poiFeedPoiRankReqStruct, null, "", null, "", 0, TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue(), 0));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService
    public final C16CL LJIIIIZZ(InterfaceC21598119Xs interfaceC21598119Xs, AnchorType anchorType, ViewGroup parent, String eventType, Activity activity, VideoItemParams videoItemParams, JSONObject jSONObject) {
        C16B5 c16b5;
        InterfaceC21598119Xs interfaceC21598119Xs2 = interfaceC21598119Xs;
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (activity == null) {
            return null;
        }
        if (!(interfaceC21598119Xs2 instanceof InterfaceC21598119Xs)) {
            interfaceC21598119Xs2 = null;
        }
        AnchorRepository anchorRepository = C16B2.LIZ;
        int i = C1495110otu.LIZ[anchorType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c16b5 = C16B2.LIZIZ;
                } else {
                    throw new IllegalStateException("not support anchor type by poi");
                }
            } else {
                c16b5 = C16B2.LIZJ;
            }
        } else {
            c16b5 = C16B2.LIZLLL;
        }
        C16CL c16clLIZ = c16b5.LIZ(interfaceC21598119Xs2, anchorType, parent, eventType, activity, jSONObject);
        if ((videoItemParams instanceof VideoItemParams) && c16clLIZ != null) {
            c16clLIZ.LIZIZ(videoItemParams);
        }
        return c16clLIZ;
    }
}
