package com.ss.android.ugc.aweme.tools.external;

import O.O;
import X.AbstractC542310L8o;
import X.C0L8Y;
import X.C0LAK;
import X.C12O2;
import X.C1337720ko3;
import X.C1339500kqv;
import X.C1339700krF;
import X.C1343360kx9;
import X.C1345010kzo;
import X.C1345970l1M;
import X.C1346300l1t;
import X.C1348380l5F;
import X.C1776250wDM;
import X.C1BMZ;
import X.C20671915o2;
import X.C20724215wT;
import X.C21237017wz;
import X.C21629419e5;
import X.C21642219g9;
import X.C21642419gB;
import X.C504350JjS;
import X.C542300L8n;
import X.C542390L8w;
import X.C545590LLe;
import X.C763260Tq5;
import X.C782202un;
import X.C8268034t;
import X.C8269034u;
import X.C8270034v;
import X.InterfaceC1348390l5G;
import X.InterfaceC20724115wS;
import X.InterfaceC21598119Xs;
import Y.ACallableS222S0000000_28;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS754S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyRouterService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tools.external.DefaultToolsExternalFlavorServiceImpl;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterAnchorHelperKt;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper;
import com.ss.android.ugc.aweme.tools.external.changeban.FeedBottomChangBanMusicModule;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.aweme.tools.external.forward.FowardUtilKt;
import com.ss.android.ugc.aweme.tools.external.forward.experiment.FeedShareTemplateLayout;
import com.ss.android.ugc.aweme.tools.external.forward.jsb.MAFeedJsbComponent;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt;
import com.ss.android.ugc.aweme.tools.external.forward.quick.QuickShareHelper;
import com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton;
import com.ss.android.ugc.aweme.tools.external.hometab.homeshot.HomeShotDynmaicIconConfig;
import com.ss.android.ugc.aweme.tools.external.ma.MAToolsGroup;
import com.ss.android.ugc.aweme.tools.external.mf.MFPageChangeComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFAIGCStickerComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFAfterPublishComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFPlusLongPressComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFPublishStickerViewComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFShotDynamicIconComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFStartRecordComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceHelperComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceHelperComponentV2;
import com.ss.android.ugc.aweme.tools.external.mr.MRRecordFragmentComponent;
import com.ss.android.ugc.aweme.tools.external.mr.MRSuperEntranceComponent;
import com.ss.android.ugc.aweme.tools.external.mr.MRSuperEntranceComponentV2;
import com.ss.android.ugc.aweme.tools.external.parse.ComposerDownloadHelper;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteActivity;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeApiRx;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList;
import com.ss.android.ugc.aweme.tools.external.router.interceptor.ComposerInterceptor;
import com.ss.android.ugc.aweme.tools.external.router.interceptor.GeneralPostSchemaInterceptor;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.ALambdaS37S0100100_8;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ToolsExternalBusinessServiceImpl implements IToolsExternalBusinessService {
    public static volatile ToolsExternalBusinessServiceImpl LIZ;

    public static ToolsExternalBusinessServiceImpl LJJJLIIL() {
        if (LIZ == null) {
            synchronized (ToolsExternalBusinessServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ToolsExternalBusinessServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJIIJZLJL() {
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJJJLI() {
        QuickShareHelper quickShareHelper = QuickShareHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final MAToolsGroup LIZIZ() {
        return new MAToolsGroup();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034u] */
    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C8269034u LIZLLL() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034u
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFToolsGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MPFSuperEntranceHelperComponent());
                LIZ(new MPFSuperEntranceHelperComponentV2());
                LIZ(new MPFSuperEntranceComponent());
                LIZ(new MPFShotDynamicIconComponent());
                DefaultToolsExternalFlavorServiceImpl.LJ().LIZJ();
                LIZ(new MPFPublishStickerViewComponent());
                LIZ(new MPFAfterPublishComponent());
                LIZ(new MPFStartRecordComponent());
                LIZ(new MPFAIGCStickerComponent());
                LIZ(new MPFPlusLongPressComponent());
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034v] */
    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C8270034v LJFF() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034v
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MRToolsGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MRSuperEntranceComponent());
                LIZ(new MRSuperEntranceComponentV2());
                LIZ(new MRRecordFragmentComponent());
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034t] */
    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C8268034t LJII() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034t
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MFToolsGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MFPageChangeComponent());
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0L8w] */
    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C542390L8w LJIIIZ() {
        return new AbstractC542310L8o() { // from class: X.0L8w
        };
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C1345970l1M LJJII() {
        return new C1345970l1M();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final MAFeedJsbComponent LJJIII() {
        return new MAFeedJsbComponent();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final DuetWithMovieComposerHelper LJJIJL() {
        return new DuetWithMovieComposerHelper();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final float LJJIL() {
        return FowardUtilKt.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C1346300l1t LJJJJIZL() {
        return new C1346300l1t();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final String LJIL() {
        return (String) FeedShareTemplateLayout.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final QUIModule LJJJJ() {
        return (QUIModule) NunkiKt.LJ(new FeedBottomChangBanMusicModule(), "FeedBottomChangBanMusicModule");
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final boolean LJJJJZ() {
        return ABManager.getInstance().getBooleanValue(true, "forward_post_creation_in_new_arch", 31744, true);
    }

    public static IToolsExternalBusinessService LJJJJZI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolsExternalBusinessService.class, false);
        if (serviceFromMap != null) {
            return (IToolsExternalBusinessService) serviceFromMap;
        }
        return LJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LIZ() {
        SmartRouter.addInterceptor(new C1346300l1t());
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0l1w
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "DraftBoxInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                }
                sb.append(path);
                return Intrinsics.areEqual(StringBuilderCache.release(sb), "video/draft");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                IExternalService orNull;
                ILegacyService iLegacyServiceLegacyService;
                ILegacyRouterService iLegacyRouterServiceLegacyRouterService;
                IAVRouterIntentParser iAVRouterIntentParserProvideRouterIntentParser;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DraftBoxInterceptor  [onInterceptRoute] routeIntent?.uri = ");
                Uri uri = null;
                if (routeIntent != null) {
                    uri = routeIntent.getUri();
                }
                sb.append(uri);
                ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
                if (routeIntent != null && routeIntent.getUri() != null && context != null && (orNull = IExternalService.Companion.getOrNull()) != null && (iLegacyServiceLegacyService = orNull.legacyService()) != null && (iLegacyRouterServiceLegacyRouterService = iLegacyServiceLegacyService.legacyRouterService()) != null && (iAVRouterIntentParserProvideRouterIntentParser = iLegacyRouterServiceLegacyRouterService.provideRouterIntentParser()) != null) {
                    Uri uri2 = routeIntent.getUri();
                    Intrinsics.checkNotNullExpressionValue(uri2, "getUri(...)");
                    iAVRouterIntentParserProvideRouterIntentParser.parserToDraftBox(context, uri2);
                    return true;
                }
                return true;
            }
        });
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0GJZ
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "AICreationQueueInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            public static List LIZ(String str) {
                ArrayList arrayList = new ArrayList();
                if (str != null) {
                    try {
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "images");
                        if (jSONArray != null) {
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                String strOptString = jSONArray.optString(i);
                                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                                    Intrinsics.checkNotNull(strOptString);
                                    arrayList.add(strOptString);
                                }
                            }
                            return arrayList;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.ro.int2.aic8", "gimurli", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return arrayList;
            }

            public static List LIZIZ(String str) {
                ArrayList arrayList = new ArrayList();
                if (str != null) {
                    try {
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "images");
                        if (jSONArray != null) {
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                String strOptString = jSONArray.optString(i);
                                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                                    Intrinsics.checkNotNull(strOptString);
                                    arrayList.add(strOptString);
                                }
                            }
                            return arrayList;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.ro.int2.aic8", "graima", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return arrayList;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                }
                sb.append(path);
                return Intrinsics.areEqual(StringBuilderCache.release(sb), "aigc/async-task");
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x044c  */
            /* JADX WARN: Removed duplicated region for block: B:212:0x0476  */
            /* JADX WARN: Removed duplicated region for block: B:242:0x055a A[PHI: r13
              0x055a: PHI (r13v6 com.ss.android.ugc.aweme.services.external.IABTestService) = 
              (r13v2 com.ss.android.ugc.aweme.services.external.IABTestService)
              (r13v7 com.ss.android.ugc.aweme.services.external.IABTestService)
             binds: [B:351:0x0798, B:241:0x0558] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:353:0x079c A[PHI: r13
              0x079c: PHI (r13v3 com.ss.android.ugc.aweme.services.external.IABTestService) = 
              (r13v2 com.ss.android.ugc.aweme.services.external.IABTestService)
              (r13v6 com.ss.android.ugc.aweme.services.external.IABTestService)
             binds: [B:351:0x0798, B:242:0x055a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:365:0x07e5  */
            /* JADX WARN: Removed duplicated region for block: B:366:0x07e8  */
            /* JADX WARN: Removed duplicated region for block: B:379:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r75, com.bytedance.router.RouteIntent r76) {
                /*
                    Method dump skipped, instructions count: 2037
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0GJZ.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }

            public static void LIZJ(C0GJZ c0gjz, AICreationTaskInfo aICreationTaskInfo, Integer num, String str, int i) {
                int i2;
                Integer numValueOf = null;
                if ((i & 2) != 0) {
                    aICreationTaskInfo = null;
                }
                if ((i & 4) != 0) {
                    num = null;
                }
                if ((i & 8) != 0) {
                    str = null;
                }
                if ((i & 16) != 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                c0gjz.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("status_code", 1);
                if (aICreationTaskInfo != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - aICreationTaskInfo.getCreateTime();
                    eventMapBuilderNewBuilder.appendParam("complete", aICreationTaskInfo.getTaskStatus());
                    eventMapBuilderNewBuilder.appendParam("total_duration", jCurrentTimeMillis);
                    eventMapBuilderNewBuilder.appendParam("sticker_id", aICreationTaskInfo.getEffectId());
                    eventMapBuilderNewBuilder.appendParam("task_id", aICreationTaskInfo.getTaskId());
                    numValueOf = Integer.valueOf(aICreationTaskInfo.getAigcType());
                }
                eventMapBuilderNewBuilder.appendParam("ai_type", IAICreationQueueServiceKt.getAITypeScene(numValueOf));
                eventMapBuilderNewBuilder.appendParam("draft", i2);
                if (num != null) {
                    eventMapBuilderNewBuilder.appendParam("error_code", num.intValue());
                }
                if (str != null) {
                    eventMapBuilderNewBuilder.appendParam("error_msg", str);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_aigc_sticker_notice_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.router.interceptor.AICreationQueueInterceptor", "com.ss.android.ugc.aweme.tools.external.router.interceptor.AICreationQueueInterceptor", "monitorNoticeClickStatus", "(ZLcom/ss/android/ugc/aweme/aicreation/AICreationTaskInfo;Ljava/lang/Integer;Ljava/lang/String;Z)V", "0");
            }
        });
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0GJa
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "AICreationLoraPortraitInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                }
                sb.append(path);
                return Intrinsics.areEqual(StringBuilderCache.release(sb), "aigc/portrait/detail");
            }

            /* JADX WARN: Code restructure failed: missing block: B:47:0x00b8, code lost:
            
                if (r0 != false) goto L28;
             */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r13, com.bytedance.router.RouteIntent r14) {
                /*
                    r12 = this;
                    r10 = 1
                    r6 = 0
                    r9 = 0
                    java.lang.String r2 = "rol notice click context error or uri null"
                    r7 = r13
                    if (r7 == 0) goto L83
                    if (r14 == 0) goto L83
                    android.net.Uri r0 = r14.getUri()
                    if (r0 == 0) goto L83
                    android.net.Uri r1 = r14.getUri()
                    java.lang.String r0 = "id"
                    java.lang.String r8 = r1.getQueryParameter(r0)
                    java.lang.String r0 = "aigc_type"
                    java.lang.String r0 = r1.getQueryParameter(r0)
                    if (r0 == 0) goto L7a
                    int r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.aigcType(r0)
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                L2a:
                    java.lang.String r0 = "model_id"
                    java.lang.String r4 = r1.getQueryParameter(r0)
                    java.lang.String r0 = "is_deleted"
                    java.lang.String r1 = r1.getQueryParameter(r0)
                    if (r8 == 0) goto L6d
                    int r0 = r8.length()
                    if (r0 == 0) goto L6d
                    if (r4 == 0) goto L6d
                    int r0 = r4.length()
                    if (r0 == 0) goto L6d
                    java.lang.String r0 = "true"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L8e
                    boolean r0 = com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig.LIZ()
                    if (r0 == 0) goto Ldd
                    com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                    com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
                    if (r0 == 0) goto L6c
                    com.ss.android.ugc.aweme.aicreation.IAICreationQueueService r0 = r0.aiCreationQueueService()
                    if (r0 == 0) goto L6c
                    X.0GIE r6 = r0.getRetryController()
                    if (r6 == 0) goto L6c
                    r11 = r9
                    r6.LIZLLL(r7, r8, r9, r10, r11)
                L6c:
                    return r10
                L6d:
                    r0 = -100011(0xfffffffffffe7955, float:NaN)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "role notice click params error"
                    LIZ(r0, r3, r1)
                    goto Lba
                L7a:
                    r3 = r9
                    goto L2a
                L7c:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                    LIZ(r2, r3, r0)
                L83:
                    r0 = -100010(0xfffffffffffe7956, float:NaN)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    LIZ(r2, r9, r0)
                    goto Lba
                L8e:
                    com.ss.android.ugc.aweme.services.IExternalService$Companion r5 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                    com.ss.android.ugc.aweme.services.IExternalService r0 = r5.getOrNull()
                    if (r0 == 0) goto Ld3
                    com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
                    if (r0 == 0) goto Ld3
                    boolean r0 = r0.isSupportMultiLoraPortraitManager()
                    if (r0 != r10) goto Ld3
                    r0 = 1
                La3:
                    r1 = -100028(0xfffffffffffe7944, float:NaN)
                    if (r0 == 0) goto Lc2
                    com.ss.android.ugc.aweme.services.IExternalService r0 = r5.getOrNull()
                    if (r0 == 0) goto Ld5
                    com.ss.android.ugc.aweme.aicreation.IAICreationQueueService r0 = r0.aiCreationQueueService()
                    if (r0 == 0) goto Ld5
                    boolean r0 = r0.tryEnterPortraitManagePageForMultiPortrait(r7, r8, r4)
                Lb8:
                    if (r0 != 0) goto L6c
                Lba:
                    java.lang.String r1 = "AICreationLoraPortraitInterceptor"
                    java.lang.String r0 = "ai lora portrait notice, error"
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0)
                    return r6
                Lc2:
                    com.ss.android.ugc.aweme.services.IExternalService r0 = r5.getOrNull()
                    if (r0 == 0) goto L7c
                    com.ss.android.ugc.aweme.aicreation.IAICreationQueueService r0 = r0.aiCreationQueueService()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.tryEnterPortraitManagePage(r7, r8, r4)
                    goto Lb8
                Ld3:
                    r0 = 0
                    goto La3
                Ld5:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                    LIZ(r2, r3, r0)
                    goto L83
                Ldd:
                    java.lang.String r0 = "该 AI 形象已删除，请查看最新形象"
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r7, r0)
                    r0.show()
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C417630GJa.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }

            public static void LIZ(String str, Integer num, Integer num2) {
                int iIntValue;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("status_code", 1);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 3;
                }
                eventMapBuilderNewBuilder.appendParam("ai_type", iIntValue);
                eventMapBuilderNewBuilder.appendParam("draft", 0);
                eventMapBuilderNewBuilder.appendParam("is_role", 1);
                if (num2 != null) {
                    eventMapBuilderNewBuilder.appendParam("error_code", num2.intValue());
                }
                if (str != null) {
                    eventMapBuilderNewBuilder.appendParam("error_msg", str);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_aigc_sticker_notice_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.router.interceptor.AICreationLoraPortraitInterceptor", "com.ss.android.ugc.aweme.tools.external.router.interceptor.AICreationLoraPortraitInterceptor", "monitorRoleNoticeClickStatus", "(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
            }
        });
        SmartRouter.addInterceptor(new ComposerInterceptor());
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0kfQ
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                String host2 = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                if (!Intrinsics.areEqual(host, "movie")) {
                    if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                        host2 = uri.getHost();
                    }
                    if (!Intrinsics.areEqual(host2, "mv")) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                Bundle bundleLIZ;
                if (context == null || routeIntent == null || (uri = routeIntent.getUri()) == null) {
                    return false;
                }
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                Function0<Unit> function0 = null;
                if (!(validTopActivity instanceof FragmentActivity)) {
                    validTopActivity = null;
                }
                String stringExtra = routeIntent.getExtra().getStringExtra("is_feed_video_anchor");
                if (stringExtra == null) {
                    stringExtra = "0";
                }
                if (validTopActivity == null || PadCommonServiceImpl.LIZJ().isPad() || FoldCommonServiceImpl.LJFF().isFoldDevice() || !Intrinsics.areEqual(stringExtra, ProfileManager.VERSION) || C1238770iES.LIZ(context)) {
                    return false;
                }
                Intent extra = routeIntent.getExtra();
                Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                if (C817120Vul.LIZ(C544300LGf.LIZJ(extra)) || !Intrinsics.areEqual(uri.getPath(), "/detail")) {
                    return false;
                }
                Intent extra2 = routeIntent.getExtra();
                if (Intrinsics.areEqual(extra2.getStringExtra("enter_from_scan"), ProfileManager.VERSION)) {
                    return false;
                }
                Intrinsics.checkNotNull(extra2);
                if (C817120Vul.LIZ(C544300LGf.LIZJ(extra2)) || (bundleLIZ = C1332170kf6.LIZ(extra2)) == null) {
                    return false;
                }
                final String stringExtra2 = extra2.getStringExtra("group_id");
                final String str = "";
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                String stringExtra3 = extra2.getStringExtra("feed_anchor_delegate_id");
                if (stringExtra3 != null) {
                    str = stringExtra3;
                }
                ToolsDetailRouteService toolsDetailRouteServiceLJI = ToolsDetailRouteServiceImpl.LJI();
                if (Intrinsics.areEqual(stringExtra, ProfileManager.VERSION)) {
                    function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.router.interceptor.MovieDetailSchemaInterceptor$dismiss$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            EntryName entryName = EntryName.Anchor;
                            String str2 = str;
                            DetailPageState detailPageState = DetailPageState.CLOSE_EVENT;
                            String str3 = stringExtra2;
                            if (str3 == null) {
                                str3 = "";
                            }
                            C21642219g9.LIZIZ.LIZ(new C21642419gB(entryName, str2, "1003", detailPageState, str3));
                            return Unit.INSTANCE;
                        }
                    };
                }
                toolsDetailRouteServiceLJI.LIZJ(bundleLIZ, function0);
                return true;
            }
        });
        SmartRouter.addInterceptor(new GeneralPostSchemaInterceptor());
        C1337720ko3.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final boolean LJIILIIL(View view) {
        return view instanceof PublishButton;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final boolean LJIJI(InterfaceC21598119Xs interfaceC21598119Xs) {
        return interfaceC21598119Xs instanceof ImageFilterFeedAnchor;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final String LJJIIZI(int i) {
        return C0L8Y.LJ(i);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final Aweme LJIIJ(ShareVideoToStoryModel shareVideoToStoryModel) {
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "shareVideoToStoryModel");
        return C0L8Y.LIZLLL(shareVideoToStoryModel);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJIJJ(C1BMZ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1339700krF.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final PublishButton LJJIFFI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PublishButton(context);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final String LJJJJLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return FowardUtilKt.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final String LIZJ(String str) {
        QuickShareHelper quickShareHelper = QuickShareHelper.LIZ;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return (String) ((Map) QuickShareHelper.LIZLLL.getValue()).get(str);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJI(Context context) {
        Keva keva = C12O2.LIZ;
        if (context != null) {
            C12O2.LIZLLL();
            if (C12O2.LIZJ != null) {
                C12O2.LJ(context);
                File file = new File(C12O2.LIZIZ);
                Keva keva2 = C12O2.LIZ;
                int i = keva2.getInt("icon_version", -1);
                HomeShotDynmaicIconConfig homeShotDynmaicIconConfig = C12O2.LIZJ;
                Intrinsics.checkNotNull(homeShotDynmaicIconConfig);
                int version = homeShotDynmaicIconConfig.getVersion();
                if (version < i) {
                    FileUtils.INSTANCE.deleteDir(file);
                    return;
                }
                if (version > i) {
                    FileUtils.INSTANCE.deleteDir(file);
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                Task.callInBackground(new ACallableS222S0000000_28(context, 1));
                keva2.storeInt("icon_version", version);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJ(String str) {
        synchronized (QuickShareHelper.LIZ) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            ToolsLogUtil.i(c1776250wDM, "QuickShareHelper", O.C("【deleteOrCancelPrePublish】 preCreationId is ", str));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (CollectionsKt___CollectionsKt.contains((List) QuickShareHelper.LIZIZ.getValue(), str)) {
                IExternalService.Companion companion = IExternalService.Companion;
                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().cancelAndRemovePublish(str, true);
                IAVDraftService iAVDraftServiceDraftService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).draftService();
                Intrinsics.checkNotNull(str);
                AwemeDraft awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(1, str);
                if (awemeDraftQueryDraft != null) {
                    IExternalService.Companion.getOrDefault$default(companion, null, 1, null).draftService().deleteDraft(1, awemeDraftQueryDraft, "deleteOrCancelPrePublish");
                    ToolsLogUtil.i(c1776250wDM, "QuickShareHelper", "【deleteOrCancelPrePublish】 delete draft");
                }
                ToolsLogUtil.i(c1776250wDM, "QuickShareHelper", "【deleteOrCancelPrePublish】 is publishing");
            } else {
                Lazy lazy = QuickShareHelper.LIZLLL;
                if (((Map) lazy.getValue()).containsKey(str)) {
                    String str2 = (String) ((Map) lazy.getValue()).get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            Intrinsics.checkNotNull(str2);
                            FeedActionApi.LIZIZ(str2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.q.qui16", "delorcan1pre1pub", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str2);
                        if (awemeById != null) {
                            C21629419e5 c21629419e5 = new C21629419e5(2, awemeById);
                            c21629419e5.LIZJ = "quick_share";
                            EventBusWrapper.post(c21629419e5);
                        }
                    }
                    ToolsLogUtil.i(C1776250wDM.LIZIZ, "QuickShareHelper", "【deleteOrCancelPrePublish】 has publish");
                } else {
                    List list = (List) QuickShareHelper.LIZJ.getValue();
                    Intrinsics.checkNotNull(str);
                    list.add(str);
                    ToolsLogUtil.i(c1776250wDM, "QuickShareHelper", "【deleteOrCancelPrePublish】 add to cancel list");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final ArrayList<String> LJJIIZ(Aweme aweme) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (aweme != null && aweme.getUploadMiscInfoStruct() != null && !TextUtils.isEmpty(aweme.getUploadMiscInfoStruct().activityFeedJson)) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONObject(aweme.getUploadMiscInfoStruct().activityFeedJson).optString("first_custom_sticker"));
                String strOptString = jSONObject.optString("is_answer_to_question");
                String strOptString2 = jSONObject.optString("custom_id");
                if (ProfileManager.VERSION.equals(strOptString) && !strOptString2.isEmpty()) {
                    arrayList.add(strOptString2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.h.reu", "gcusreupro4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (arrayList.isEmpty() && aweme != null && aweme.getAnchorInfo() != null && !TextUtils.isEmpty(aweme.getAnchorInfo().getExtra())) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(aweme.getAnchorInfo().getExtra()).optJSONObject("first_custom_sticker");
                String strOptString3 = jSONObjectOptJSONObject.optString("is_answer_to_question");
                String strOptString4 = jSONObjectOptJSONObject.optString("custom_id");
                if (ProfileManager.VERSION.equals(strOptString3) && !strOptString4.isEmpty()) {
                    arrayList.add(strOptString4);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext.h.reu", "gcusreupro4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (arrayList.isEmpty() && aweme != null) {
            String stickerIDs = aweme.getStickerIDs();
            if (stickerIDs != null && !stickerIDs.isEmpty()) {
                ArrayList<String> arrayList2 = new ArrayList<>();
                for (String str : stickerIDs.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if (!arrayList2.contains(str)) {
                        arrayList2.add(str);
                    }
                }
                return arrayList2;
            }
            return new ArrayList<>();
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final String LJJJJJ(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext != null && InterfaceC1348390l5G.class.isInterface() && InterfaceC1348390l5G.class.equals(InterfaceC1348390l5G.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C782202un.LIZ;
            obj = concurrentHashMap.get(InterfaceC1348390l5G.class);
            if (obj == null || !(obj instanceof C1348380l5F)) {
                obj = new InterfaceC1348390l5G(applicationContext) { // from class: X.0l5F
                    public final Keva LIZ;

                    @Override // X.InterfaceC1348390l5G
                    public final void LIZ() {
                        this.LIZ.storeString("eid", "");
                    }

                    @Override // X.InterfaceC1348390l5G
                    public final int LIZIZ() {
                        return this.LIZ.getInt("version_code", 0);
                    }

                    @Override // X.InterfaceC1348390l5G
                    public final void LIZJ() {
                        this.LIZ.storeInt("version_code", 0);
                    }

                    @Override // X.InterfaceC1348390l5G
                    public final String LIZLLL() {
                        return this.LIZ.getString("eid", "");
                    }

                    @Override // X.InterfaceC1348390l5G
                    public final void LJ() {
                        this.LIZ.storeLong("time", 0L);
                    }

                    @Override // X.InterfaceC1348390l5G
                    public final long getTime() {
                        return this.LIZ.getLong("time", 0L);
                    }

                    {
                        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, "ReuseStickerUpdateSP", 0);
                    }
                };
                concurrentHashMap.put(InterfaceC1348390l5G.class, obj);
            }
        } else {
            obj = null;
        }
        InterfaceC1348390l5G interfaceC1348390l5G = (InterfaceC1348390l5G) obj;
        String strLIZLLL = interfaceC1348390l5G.LIZLLL();
        Long lValueOf = Long.valueOf(interfaceC1348390l5G.getTime());
        int iLIZIZ = interfaceC1348390l5G.LIZIZ();
        if (!TextUtils.isEmpty(strLIZLLL) && lValueOf.longValue() != 0 && iLIZIZ != 0 && System.currentTimeMillis() - lValueOf.longValue() < 86400000 && AppContextManager.INSTANCE.getBussinessVersionCode() > iLIZIZ) {
            interfaceC1348390l5G.LIZ();
            interfaceC1348390l5G.LJ();
            interfaceC1348390l5G.LIZJ();
        } else {
            strLIZLLL = "";
        }
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getUpdateTopEffectAndClear(...)");
        return strLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final boolean LJJIJ(Bitmap bitmap, String str) {
        return FowardUtilKt.LJII(bitmap, str);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final Disposable LJIILLIIL(Activity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ImageFilterAnchorHelperKt.LIZ(activity, aweme);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C1339500kqv LJJIJIL(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LJJJI(activity, null, new FeedParam(), bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final ShareImageToStoryModel LJJJJJL(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return PhotosShareSingleImageComposerKt.LIZJ(0, aweme, "", "", z);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJI(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) RecentDeleteActivity.class);
        intent.putExtras(bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJJJI(int i, AObjectS754S0100000_48 callback) {
        Observable<RecentDeleteAwemeList> observableQueryDeleteRecycleView;
        Observable<RecentDeleteAwemeList> observableSubscribeOn;
        Observable<RecentDeleteAwemeList> observableObserveOn;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        RecentDeleteAwemeApiRx.LIZ.getClass();
        RecentDeleteAwemeApiRx recentDeleteAwemeApiRxLIZ = C504350JjS.LIZ();
        if (recentDeleteAwemeApiRxLIZ != null && (observableQueryDeleteRecycleView = recentDeleteAwemeApiRxLIZ.queryDeleteRecycleView("0", i)) != null && (observableSubscribeOn = observableQueryDeleteRecycleView.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS37S0100100_8(callback, (Function2<? super List<? extends Aweme>, ? super Integer, Unit>) jCurrentTimeMillis, 8), 128), new AConsumerS115S0100000_28((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl$getRecentDeleteList$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Lazy lazy = RecentDeleteMobUtils.LIZ;
                    long j = jCurrentTimeMillis;
                    Integer numValueOf = null;
                    if ((th2 instanceof Exception) && th2 != null) {
                        numValueOf = Integer.valueOf(C21237017wz.LIZ(th2));
                    }
                    RecentDeleteMobUtils.LJI(0, j, numValueOf, th2.getMessage());
                    return Unit.INSTANCE;
                }
            }, 128));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C1345010kzo LJIIL(Context context, int i, RecordConfig recordConfig) {
        return new C1345010kzo(context, i, recordConfig);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C1343360kx9 LJIILL(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1343360kx9(context, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final ImageFilterFeedAnchor LJJJ(ViewGroup parent, Activity activity, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new ImageFilterFeedAnchor(parent, activity);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJIIIIZZ(Context context, C763260Tq5 config, Function2<? super Context, ? super C763260Tq5, ? extends InterfaceC20724115wS> function2) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (function2 == null) {
            function2 = AFLambdaS437S0000000_24.get$arr$(15);
        }
        C20724215wT.LIZ(context, config, function2);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJIILJJIL(Activity activity, String videourl, IMainComposerService.IMainComposerDownloadCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videourl, "videourl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new ComposerDownloadHelper().LIZIZ(activity, videourl, callback);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJIJLIJ(Context context, ShareImageToStoryModel shareImageToStoryModel, VideoShareToDailyListener callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "shareImageToStoryModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PhotosShareSingleImageComposerKt.LJIIL(context, shareImageToStoryModel, 0, "", callback, false);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final ShareVideoToStoryModel LJIJ(Aweme aweme, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C0L8Y.LIZIZ(aweme, str, z, str2);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJIJIIJI(Aweme aweme, Activity activity, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        new ChangeBanMusicHelper().LJ(aweme, activity, bool, str);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final C1339500kqv LJJJI(Activity activity, Aweme aweme, FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return new C1339500kqv(activity, aweme, feedParam, bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJIIZILJ(Context context, Aweme aweme, C0LAK callback, ShareVideoToStoryModel realShareVideoModel, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(realShareVideoModel, "realShareVideoModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0L8Y.LJI(context, aweme, realShareVideoModel, callback, enterFrom, false, 256);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJIIJ(FragmentActivity context, ShareVideoToStoryModel shareVideoToStoryModel, AtomicBoolean canceled, C20671915o2 callback, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "shareVideoToStoryModel");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0L8Y.LJIIIZ(context, shareVideoToStoryModel, C0L8Y.LIZLLL(shareVideoToStoryModel), canceled, callback, enterFrom, "click", false, null);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJIJIIJIL(Context context, ShareImageToStoryModel shareImageToStoryModel, VideoShareToDailyListener listener, boolean z, C542300L8n c542300L8n, Function1 dataCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "shareImageToStoryModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        PhotosShareSingleImageComposerKt.LIZ(context, "open_platform_share", shareImageToStoryModel, 0, listener, z, c542300L8n, dataCallback);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJIIJJI(Context context, Aweme awemeIn, AtomicBoolean canceled, VideoShareToDailyListener callback, String enterFrom, String shareActionType, boolean z, C542300L8n c542300L8n) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeIn, "awemeIn");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        C0L8Y.LJIIIIZZ(context, awemeIn, canceled, callback, enterFrom, shareActionType, z);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJIJJLI(Context context, ShareImageToStoryModel shareImageToStoryModel, AtomicBoolean canceled, VideoShareToDailyListener callback, String enterFrom, String shareActionType, boolean z, C542300L8n c542300L8n) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "shareImageToStoryModel");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        PhotosShareSingleImageComposerKt.LJIIIIZZ(context, shareImageToStoryModel, canceled, callback, enterFrom, shareActionType, z, c542300L8n);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJ(Context context, String shareImageToStoryJsonStr, AtomicBoolean canceled, C545590LLe callback, String enterFrom, String shareActionType, boolean z, C542300L8n c542300L8n) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryJsonStr, "shareImageToStoryJsonStr");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        PhotosShareSingleImageComposerKt.LJIIIZ(context, shareImageToStoryJsonStr, canceled, callback, enterFrom, shareActionType, z, c542300L8n);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final void LJJJJL(Context context, C542300L8n c542300L8n, Aweme aweme, VideoShareToDailyListener listener, ShareVideoToStoryModel shareVideoToStoryModel, String str, Function1 dataCallback, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "shareVideoToStoryModel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        C0L8Y.LIZ(context, c542300L8n, aweme, listener, shareVideoToStoryModel, str, dataCallback, z);
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService
    public final boolean LJJJIL(Context context, Aweme awemeIn, int i, AtomicBoolean canceled, VideoShareToDailyListener callback, String enterFrom, String shareActionType, boolean z, C542300L8n c542300L8n) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeIn, "awemeIn");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        return PhotosShareSingleImageComposerKt.LJIIJ(context, awemeIn, i, canceled, callback, enterFrom, shareActionType, z);
    }
}
