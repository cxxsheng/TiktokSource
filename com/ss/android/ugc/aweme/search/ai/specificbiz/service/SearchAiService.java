package com.ss.android.ugc.aweme.search.ai.specificbiz.service;

import X.C0WV3;
import X.C1016103rQ;
import X.C1067260dlp;
import X.C1068390dne;
import X.C1189250gwa;
import X.C1190750gz0;
import X.C1196940h8z;
import X.C1197070h9C;
import X.C1200500hEj;
import X.C1200540hEn;
import X.C229500nq;
import X.C535030Krq;
import X.C841900Wtd;
import X.InterfaceC2327208xP;
import Y.ACallableS7S2000000_31;
import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.ai.commonbiz.performance.prefetch.SearchAiFeedPrefetchCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.autoplay.AiAutoPlayHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonShowEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.AiSearchStruct;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class SearchAiService implements ISearchAiService {
    public static volatile SearchAiService LIZ;

    public static SearchAiService LJI() {
        if (LIZ == null) {
            synchronized (SearchAiService.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final void LIZ() {
        if (C229500nq.LIZ && !TiktokSkinHelper.systemNightMode()) {
            Nita nita = Nita.INSTANCE;
            if (!nita.hasNitaView("SearchAiLayoutPreloader")) {
                nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0hIv
                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return 0;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "SearchAiLayoutPreloader";
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        boolean z = C942103fU.LIZ;
                        if (C942103fU.LIZ) {
                            return new int[]{R.layout.__res_0x7f0d2ecf, R.layout.__res_0x7f0d2eff, R.layout.__res_0x7f0d0226, R.layout.__res_0x7f0d01f9, R.layout.__res_0x7f0d2f0a, R.layout.__res_0x7f0d2f1e, R.layout.__res_0x7f0d021d, R.layout.__res_0x7f0d021f, R.layout.__res_0x7f0d021a};
                        }
                        return new int[]{R.layout.__res_0x7f0d2edf};
                    }
                });
            }
            nita.preCreateView("SearchAiLayoutPreloader", 1, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final boolean LJLLLLLL(Aweme aweme) {
        return C1190750gz0.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final boolean LJLLLL(Aweme aweme) {
        if (C1067260dlp.LIZ()) {
            return C1190750gz0.LJI(aweme);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final void LJLL(FragmentActivity fragmentActivity) {
        C1068390dne c1068390dneLIZ;
        if (fragmentActivity != null && (c1068390dneLIZ = C1016103rQ.LIZ(fragmentActivity)) != null) {
            c1068390dneLIZ.j.setValue(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final void LIZIZ(List<String> schemaList) {
        Intrinsics.checkNotNullParameter(schemaList, "schemaList");
        for (String str : schemaList) {
            if (C1200540hEn.LIZ(str) == 1) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String cdn = ExtKt.getCDN(uri, "default_bid");
                if (cdn != null && cdn.length() != 0) {
                    Task.callInBackground(new ACallableS7S2000000_31(str, cdn, 2));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final AiAutoPlayHolder LJ(Function0 moduleContextProvider, Function0 autoPlayManagerProvider) {
        Intrinsics.checkNotNullParameter(moduleContextProvider, "moduleContextProvider");
        Intrinsics.checkNotNullParameter(autoPlayManagerProvider, "autoPlayManagerProvider");
        return new AiAutoPlayHolder(moduleContextProvider, autoPlayManagerProvider);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final int LJFF(C1189250gwa aiRequestParams, boolean z) {
        Intrinsics.checkNotNullParameter(aiRequestParams, "aiRequestParams");
        return C1196940h8z.LIZ(aiRequestParams, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final void LIZJ(String enterFrom, String groupId, String position) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(position, "position");
        AiChatButtonShowEvent aiChatButtonShowEvent = new AiChatButtonShowEvent();
        aiChatButtonShowEvent.LJJIJIIJI(enterFrom);
        aiChatButtonShowEvent.LJJIJIL(groupId);
        aiChatButtonShowEvent.LJLJL(position);
        aiChatButtonShowEvent.post();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.search.ai.commonbiz.performance.preload.SearchAiPreloadHelper$prefetch$streamProvider$1] */
    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final void LJLLL(final String path, String key, final Map<String, ? extends Object> requestParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        try {
            SearchAiFeedPrefetchCore searchAiFeedPrefetchCore = new SearchAiFeedPrefetchCore(new InterfaceC2327208xP<String>() { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.performance.preload.SearchAiPreloadHelper$prefetch$streamProvider$1
                @Override // X.InterfaceC2327208xP
                public final void LIZ(Function1<? super String, Unit> onStreamOpen) {
                    Intrinsics.checkNotNullParameter(onStreamOpen, "onStreamOpen");
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1(onStreamOpen, path, requestParams, null), 3, null);
                }
            }, new C535030Krq());
            searchAiFeedPrefetchCore.startStreaming();
            C1197070h9C.LIZJ(path, key, searchAiFeedPrefetchCore);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.pe.pre1.sea327", "pre3", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LIZLLL(e);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final void LIZLLL(String enterFrom, String groupId, String position, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(position, "position");
        AiChatButtonClickEvent aiChatButtonClickEvent = new AiChatButtonClickEvent();
        aiChatButtonClickEvent.LJJIJIIJI(enterFrom);
        aiChatButtonClickEvent.LJJIJIL(groupId);
        aiChatButtonClickEvent.LJLJL(position);
        if (str != null) {
            aiChatButtonClickEvent.LJJI("sug_query", str);
        }
        aiChatButtonClickEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiService
    public final void LJLLI(Aweme aweme, Context context, String str, View view, Boolean bool) {
        String aid;
        boolean z;
        AiSearchStruct aiSearchStruct;
        String aid2;
        if (context != null) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            String aid3 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (iAwemeServiceLJIJI.getAwemeById(aid) != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                C1200500hEj.LJ("SearchAiOriginalPageUtils", "无法在本地缓存中获取到Aweme，降级为跳转老版原文页", null);
            }
            if (z) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    if (view != null) {
                        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        SlidesStaggerScaleAnimStore.LIZLLL(aid2, view, false, true, new C0WV3(view));
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//search/ai_original_page");
                        if (aweme != null) {
                            aid3 = aweme.getAid();
                        }
                        smartRouteBuildRoute.withParam("aweme_id", aid3);
                        smartRouteBuildRoute.withParam("enter_from", str);
                        smartRouteBuildRoute.withParam("is_from_dual", bool.booleanValue() ? 1 : 0);
                        smartRouteBuildRoute.withBundleAnimation(ActivityOptionsCompat.LIZJ(view, 0, 0, view.getWidth(), view.getHeight()).toBundle());
                        smartRouteBuildRoute.open();
                        return;
                    }
                    return;
                }
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//search/ai_original_page");
                if (aweme != null) {
                    aid3 = aweme.getAid();
                }
                smartRouteBuildRoute2.withParam("aweme_id", aid3);
                smartRouteBuildRoute2.withParam("enter_from", str);
                smartRouteBuildRoute2.withParam("is_from_dual", false);
                smartRouteBuildRoute2.withAnimation(R.anim.__res_0x7f010467, R.anim.__res_0x7f010464);
                smartRouteBuildRoute2.open();
                return;
            }
            C1200500hEj.LJ("SearchAiOriginalPageUtils", "缺少数据，打开线上的老页面了,理论上不应该走到这里", null);
            if (aweme != null && (aiSearchStruct = aweme.aiSearchStruct) != null) {
                aid3 = aiSearchStruct.aiSearchShareReplaySchema;
            }
            SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(context, aid3);
            smartRouteBuildRoute3.withParam("enter_from", str);
            smartRouteBuildRoute3.withParam("transition_type", 2);
            smartRouteBuildRoute3.open();
        }
    }
}
