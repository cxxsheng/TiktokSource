package com.ss.android.ugc.aweme.topic.search.bottombar;

import X.C00EU;
import X.C03W3;
import X.C1063303z2;
import X.C18DJ;
import X.C18DN;
import X.C18DP;
import X.C18DS;
import X.C1HJ2;
import X.C1HJ5;
import X.C1HJ9;
import X.C1HJC;
import X.C1HJG;
import X.C1HJJ;
import X.C1HJK;
import X.C2359781HIv;
import X.C2359791HIw;
import X.C502410JgK;
import X.InterfaceC890680Yq7;
import X.InterfaceC898080Z4x;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.challenge.ab.SearchTopicPublishInsertHeaderConfigAB;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagModuleClickEvent;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagModuleShowEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes48.dex */
public final class SearchTopicPublishWrapper implements InterfaceC890680Yq7, C1HJK {
    public static final Lazy<List<String>> LJIIIZ = LazyKt__LazyJVMKt.lazy((SearchTopicPublishWrapper$Companion$headerCardTypes$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.topic.search.bottombar.SearchTopicPublishWrapper$Companion$headerCardTypes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"douyin_challenge_header", "douyin_ugc_challenge", "dyhuodong_magic_combine"});
            Map<String, Boolean> mapLIZ = ((C03W3) SearchTopicPublishInsertHeaderConfigAB.LIZIZ.getValue()).LIZ();
            if (mapLIZ == null) {
                mapLIZ = MapsKt__MapsKt.emptyMap();
            }
            Intrinsics.checkNotNullParameter(mapLIZ, "<this>");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Boolean> entry : mapLIZ.entrySet()) {
                if (entry.getKey() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map mapLJIIIZ = CommonUtilsKt.LJIIIZ(linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : ((LinkedHashMap) mapLJIIIZ).entrySet()) {
                if (((Boolean) entry2.getValue()).booleanValue()) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            return CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) linkedHashMap2.keySet());
        }
    });
    public IPublishCommonDialogFragment LIZIZ;
    public ViewGroup LIZJ;
    public C1HJ5 LJ;
    public FrameLayout LJFF;
    public SearchMixChallengeBottomBarNew LJII;
    public final PublishCallback LIZ = C2359791HIw.LIZJ.LIZLLL();
    public final SearchTopicPublishCallback LIZLLL = new SearchTopicPublishCallback();
    public final AtomicInteger LJI = new AtomicInteger(0);
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(972));

    /* loaded from: classes40.dex */
    public static final class SearchTopicPublishCallback implements PublishCallback {
        public String currentSearchId;

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public String getTag() {
            return "HotSpotPublishCallback";
        }

        public final String getCurrentSearchId() {
            return this.currentSearchId;
        }

        public final void setCurrentSearchId(String str) {
            this.currentSearchId = str;
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onNoClickProgress(int i, PublishModel publishModel) {
            PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onProgress(int i, PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            EventBusWrapper.post(new C18DN(i, model));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdateV2(String currentStage, float f) {
            Intrinsics.checkNotNullParameter(currentStage, "currentStage");
            EventBusWrapper.post(new C18DJ(currentStage, f));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onFinish(EndResult result, PublishModel model) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(model, "model");
            EventBusWrapper.post(new C18DP(result, model));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(model, "model");
            EventBusWrapper.post(new C18DS(stage, state, model, obj));
        }
    }

    @Override // X.C1HJK
    public final SearchTopicPublishCallback LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC890680Yq7
    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.LJIIIIZZ.getValue()).iterator();
        while (it.hasNext()) {
            ((Aweme) it.next()).removeOtherParam("topic_search_fake_card_aweme_extra");
        }
    }

    public final void LJFF() {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentActivity fragmentActivityIi;
        try {
            C1HJ5 c1hj5 = this.LJ;
            if (c1hj5 != null && (fragmentActivityIi = c1hj5.ii()) != null) {
                supportFragmentManager = fragmentActivityIi.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            Object obj = this.LIZIZ;
            if (obj != null && (obj instanceof Fragment) && supportFragmentManager != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove((Fragment) obj);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            this.LIZIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.bo.sea27", "chaseases", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC890680Yq7
    public final void onDestroy() {
        ViewGroup viewGroup;
        EventBusWrapper.unregister(this);
        try {
            FrameLayout frameLayout = this.LJFF;
            if (frameLayout != null && (viewGroup = this.LIZJ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.bo.sea27", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        Iterator it = ((ArrayList) this.LJIIIIZZ.getValue()).iterator();
        while (it.hasNext()) {
            ((Aweme) it.next()).removeOtherParam("topic_search_fake_card_aweme_extra");
        }
    }

    @Override // X.InterfaceC890680Yq7
    public final void LIZ(C2359781HIv moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        if (this.LJII == null && C00EU.LIZ) {
            this.LJII = new SearchMixChallengeBottomBarNew(moduleContext, this);
        }
    }

    @Override // X.C1HJK
    public final void LIZLLL(C1HJ5 moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.LJ = moduleContext;
        EventBusWrapper.register(this);
        this.LIZLLL.setCurrentSearchId(C1HJ2.LIZJ.LIZ(moduleContext));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStageUpdate(C18DS event) {
        String strLIZ;
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String currentSearchId = this.LIZLLL.getCurrentSearchId();
            C1HJ5 c1hj5 = this.LJ;
            String strLIZ2 = null;
            if (c1hj5 != null) {
                strLIZ = C1HJ2.LIZJ.LIZ(c1hj5);
            } else {
                strLIZ = null;
            }
            if (!Intrinsics.areEqual(currentSearchId, strLIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchTopicPublishWrapper.onStageUpdate: topicPublishCallback.  diff searchId  currentSearchId=");
                sb.append(this.LIZLLL.getCurrentSearchId());
                sb.append(" moduleContext?.getSearchId()=");
                C1HJ5 c1hj52 = this.LJ;
                if (c1hj52 != null) {
                    strLIZ2 = C1HJ2.LIZJ.LIZ(c1hj52);
                }
                sb.append(strLIZ2);
                StringBuilderCache.release(sb);
                LJFF();
                return;
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.LIZIZ;
            if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onStageUpdate(event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.bo.sea27", "osta6u", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStageUpdateV2(C18DJ event) {
        String strLIZ;
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String currentSearchId = this.LIZLLL.getCurrentSearchId();
            C1HJ5 c1hj5 = this.LJ;
            if (c1hj5 != null) {
                strLIZ = C1HJ2.LIZJ.LIZ(c1hj5);
            } else {
                strLIZ = null;
            }
            if (!Intrinsics.areEqual(currentSearchId, strLIZ)) {
                this.LIZLLL.getCurrentSearchId();
                C1HJ5 c1hj52 = this.LJ;
                if (c1hj52 != null) {
                    C1HJ2.LIZJ.LIZ(c1hj52);
                    return;
                }
                return;
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.LIZIZ;
            if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onStageUpdateV2(event.LIZ, event.LIZIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.bo.sea27", "osta6uv2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProgressEvent(C18DN event) {
        String strLIZ;
        FragmentManager supportFragmentManager;
        PublishCallback publishCallback;
        IPublishCommonDialogFragment iPublishCommonDialogFragment;
        FragmentActivity fragmentActivityIi;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String currentSearchId = this.LIZLLL.getCurrentSearchId();
            C1HJ5 c1hj5 = this.LJ;
            String strLIZ2 = null;
            if (c1hj5 != null) {
                strLIZ = C1HJ2.LIZJ.LIZ(c1hj5);
            } else {
                strLIZ = null;
            }
            if (!Intrinsics.areEqual(currentSearchId, strLIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchTopicPublishWrapper.onProgressEvent: topicPublishCallback. diff searchId  currentSearchId=");
                sb.append(this.LIZLLL.getCurrentSearchId());
                sb.append(" moduleContext?.getSearchId()=");
                C1HJ5 c1hj52 = this.LJ;
                if (c1hj52 != null) {
                    strLIZ2 = C1HJ2.LIZJ.LIZ(c1hj52);
                }
                sb.append(strLIZ2);
                StringBuilderCache.release(sb);
                LJFF();
                return;
            }
            ViewGroup viewGroup = this.LIZJ;
            C1HJ5 c1hj53 = this.LJ;
            if (c1hj53 != null && (fragmentActivityIi = c1hj53.ii()) != null) {
                supportFragmentManager = fragmentActivityIi.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            if (this.LIZIZ == null && viewGroup != null && supportFragmentManager != null) {
                if (this.LJFF == null) {
                    this.LJFF = new FrameLayout(viewGroup.getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 8388659;
                    UIUtils uIUtils = UIUtils.INSTANCE;
                    Context context = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    layoutParams.setMarginStart((int) uIUtils.dip2Px(context, 17.0f));
                    FrameLayout frameLayout = this.LJFF;
                    if (frameLayout != null) {
                        frameLayout.setId(View.generateViewId());
                        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.topic.search.bottombar.SearchTopicPublishWrapper.onProgressEvent()");
                    }
                    viewGroup.addView(this.LJFF, layoutParams);
                }
                IPublishCommonDialogFragment iPublishCommonDialogFragmentCreatePublishCommonDialogFragment = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).legacyService().legacyPublishService().createPublishCommonDialogFragment();
                this.LIZIZ = iPublishCommonDialogFragmentCreatePublishCommonDialogFragment;
                if (iPublishCommonDialogFragmentCreatePublishCommonDialogFragment != null) {
                    iPublishCommonDialogFragmentCreatePublishCommonDialogFragment.addPublishModel(event.LIZIZ);
                }
                FrameLayout frameLayout2 = this.LJFF;
                if (frameLayout2 != null && (iPublishCommonDialogFragment = this.LIZIZ) != null) {
                    iPublishCommonDialogFragment.show(supportFragmentManager, "HotSpotPublishCallback", frameLayout2.getId(), new IPublishCommonDialogCallback() { // from class: X.1HIs
                        @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                        public final void onProgressViewHide() {
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                        public final void onProgressViewClick() {
                            String strLIZJ;
                            String strLIZ3;
                            String strLIZIZ;
                            SearchTagModuleClickEvent searchTagModuleClickEvent = new SearchTagModuleClickEvent();
                            C1HJ5 c1hj54 = this.LIZ.LJ;
                            String str = "";
                            if (c1hj54 == null || (strLIZJ = C1HJ2.LIZJ.LIZJ(c1hj54)) == null) {
                                strLIZJ = "";
                            }
                            searchTagModuleClickEvent.enterFrom(strLIZJ);
                            C1HJ5 c1hj55 = this.LIZ.LJ;
                            if (c1hj55 != null && (strLIZIZ = C1HJ2.LIZJ.LIZIZ(c1hj55)) != null) {
                                str = strLIZIZ;
                            }
                            searchTagModuleClickEvent.appendCustomParams("search_keyword", str);
                            SearchTagModuleClickEvent searchTagModuleClickEvent2 = searchTagModuleClickEvent;
                            C1HJ5 c1hj56 = this.LIZ.LJ;
                            if (c1hj56 != null) {
                                strLIZ3 = C1HJ2.LIZJ.LIZ(c1hj56);
                            } else {
                                strLIZ3 = null;
                            }
                            searchTagModuleClickEvent2.LJIL(strLIZ3);
                            searchTagModuleClickEvent2.LJIJJLI(false);
                            searchTagModuleClickEvent2.appendCustomParams("btm", "a1128.b9768.c017023.d0");
                            searchTagModuleClickEvent2.appendCustomParams("module_type", "publish_ing");
                            searchTagModuleClickEvent2.appendCustomParams("publish_method", "outer");
                            searchTagModuleClickEvent2.post();
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                        public final void onProgressViewShow() {
                            String strLIZJ;
                            String strLIZ3;
                            String strLIZIZ;
                            SearchTagModuleShowEvent searchTagModuleShowEvent = new SearchTagModuleShowEvent();
                            C1HJ5 c1hj54 = this.LIZ.LJ;
                            String str = "";
                            if (c1hj54 == null || (strLIZJ = C1HJ2.LIZJ.LIZJ(c1hj54)) == null) {
                                strLIZJ = "";
                            }
                            searchTagModuleShowEvent.enterFrom(strLIZJ);
                            C1HJ5 c1hj55 = this.LIZ.LJ;
                            if (c1hj55 != null && (strLIZIZ = C1HJ2.LIZJ.LIZIZ(c1hj55)) != null) {
                                str = strLIZIZ;
                            }
                            searchTagModuleShowEvent.appendCustomParams("search_keyword", str);
                            SearchTagModuleShowEvent searchTagModuleShowEvent2 = searchTagModuleShowEvent;
                            C1HJ5 c1hj56 = this.LIZ.LJ;
                            if (c1hj56 != null) {
                                strLIZ3 = C1HJ2.LIZJ.LIZ(c1hj56);
                            } else {
                                strLIZ3 = null;
                            }
                            searchTagModuleShowEvent2.LJIL(strLIZ3);
                            searchTagModuleShowEvent2.appendCustomParams("btm", "a1128.b9768.c017023.d0");
                            SearchTagModuleShowEvent searchTagModuleShowEvent3 = searchTagModuleShowEvent2;
                            searchTagModuleShowEvent3.LJIJJLI(false);
                            searchTagModuleShowEvent3.appendCustomParams("module_type", "publish_ing");
                            searchTagModuleShowEvent3.appendCustomParams("publish_method", "outer");
                            searchTagModuleShowEvent3.post();
                        }
                    });
                }
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment2 = this.LIZIZ;
            if (iPublishCommonDialogFragment2 != null && (publishCallback = iPublishCommonDialogFragment2.getPublishCallback()) != null) {
                publishCallback.onProgress(event.LIZ, event.LIZIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.bo.sea27", "opro2e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFinish(C18DP data) {
        String strLIZJ;
        String strLIZ;
        String strLIZ2;
        C1HJC c1hjcLIZ;
        C1HJG c1hjg;
        Aweme aweme;
        C1HJ5 c1hj5;
        C1HJC c1hjcLIZ2;
        C1HJJ c1hjj;
        C1HJ9 c1hj9LJJLIIIJJIZ;
        PublishCallback publishCallback;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            this.LIZ.onFinish(data.LIZ, data.LIZIZ);
            SearchTagModuleShowEvent searchTagModuleShowEvent = new SearchTagModuleShowEvent();
            C1HJ5 c1hj52 = this.LJ;
            String str = "";
            if (c1hj52 == null || (strLIZJ = C1HJ2.LIZJ.LIZJ(c1hj52)) == null) {
                strLIZJ = "";
            }
            searchTagModuleShowEvent.enterFrom(strLIZJ);
            SearchTagModuleShowEvent searchTagModuleShowEvent2 = searchTagModuleShowEvent;
            C1HJ5 c1hj53 = this.LJ;
            if (c1hj53 != null && (strLIZIZ = C1HJ2.LIZJ.LIZIZ(c1hj53)) != null) {
                str = strLIZIZ;
            }
            searchTagModuleShowEvent2.appendCustomParams("search_keyword", str);
            SearchTagModuleShowEvent searchTagModuleShowEvent3 = searchTagModuleShowEvent2;
            C1HJ5 c1hj54 = this.LJ;
            if (c1hj54 != null) {
                strLIZ = C1HJ2.LIZJ.LIZ(c1hj54);
            } else {
                strLIZ = null;
            }
            searchTagModuleShowEvent3.LJIL(strLIZ);
            searchTagModuleShowEvent3.LJIJJLI(false);
            searchTagModuleShowEvent3.appendCustomParams("btm", "a1128.b9768.c34742.d0");
            SearchTagModuleShowEvent searchTagModuleShowEvent4 = searchTagModuleShowEvent3;
            searchTagModuleShowEvent4.appendCustomParams("module_type", "publish_success");
            SearchTagModuleShowEvent searchTagModuleShowEvent5 = searchTagModuleShowEvent4;
            searchTagModuleShowEvent5.appendCustomParams("publish_method", "outer");
            searchTagModuleShowEvent5.post();
            String currentSearchId = this.LIZLLL.getCurrentSearchId();
            C1HJ5 c1hj55 = this.LJ;
            if (c1hj55 != null) {
                strLIZ2 = C1HJ2.LIZJ.LIZ(c1hj55);
            } else {
                strLIZ2 = null;
            }
            if (!Intrinsics.areEqual(currentSearchId, strLIZ2)) {
                this.LIZLLL.getCurrentSearchId();
                C1HJ5 c1hj56 = this.LJ;
                if (c1hj56 != null) {
                    C1HJ2.LIZJ.LIZ(c1hj56);
                }
                LJFF();
                return;
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.LIZIZ;
            if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onFinish(data.LIZ, data.LIZIZ);
            }
            this.LIZIZ = null;
            EndResult endResult = data.LIZ;
            C1HJ5 c1hj57 = this.LJ;
            if (c1hj57 != null && (c1hjcLIZ = c1hj57.LIZ()) != null && (c1hjg = (C1HJG) c1hjcLIZ.LIZ(C1HJG.class)) != null && (endResult instanceof C502410JgK)) {
                CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) endResult).LIZ;
                if (!(createBaseAwemeResponse instanceof CreateAwemeResponse) || (aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme) == null) {
                    return;
                }
                aweme.putOtherParams("topic_search_fake_card_aweme_extra", "publish_fake_aweme");
                ((ArrayList) this.LJIIIIZZ.getValue()).add(aweme);
                if (LJ((FeedModel) c1hjg.LIZ(), aweme) && (c1hj5 = this.LJ) != null && (c1hjcLIZ2 = c1hj5.LIZ()) != null && (c1hjj = (C1HJJ) c1hjcLIZ2.LIZ(C1HJJ.class)) != null && (c1hj9LJJLIIIJJIZ = c1hjj.LJJLIIIJJIZ()) != null) {
                    c1hj9LJJLIIIJJIZ.LIZIZ();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.bo.sea27", "ofin1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC890680Yq7
    public final void LJII(C1063303z2 root, Function1 checkAndAddView) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(checkAndAddView, "checkAndAddView");
        this.LIZJ = root;
        SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew = this.LJII;
        if (searchMixChallengeBottomBarNew != null) {
            checkAndAddView.invoke(searchMixChallengeBottomBarNew);
        }
    }

    public final boolean LJ(FeedModel feedModel, Aweme aweme) {
        FeedStructModel struct;
        TreeEditApi treeEditApi;
        Context context;
        SearchCardUiInfo searchCardUiInfo;
        Data data;
        String asString;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTopicPublishWrapper.addFakeCard: aweme extra=");
        sb.append(aweme.getExtra());
        sb.append(" aweme json extra=");
        sb.append(aweme.getJsonExtra());
        StringBuilderCache.release(sb);
        if (feedModel == null || (struct = feedModel.getStruct()) == null) {
            return false;
        }
        InterfaceC898080Z4x flatListHelper = feedModel.getFlatListHelper();
        if (!(flatListHelper instanceof TreeEditApi) || (treeEditApi = (TreeEditApi) flatListHelper) == null) {
            return false;
        }
        C2359791HIw c2359791HIw = C2359791HIw.LIZJ;
        C1HJ5 c1hj5 = this.LJ;
        if (c1hj5 != null) {
            context = c1hj5.getContext();
        } else {
            context = null;
        }
        if (c2359791HIw.LJIILL(context)) {
            searchCardUiInfo = new SearchCardUiInfo();
            searchCardUiInfo.setSuggestWordsConfig(1);
            data = new Data();
            PopularRecommendConfig popularRecommendConfig = new PopularRecommendConfig();
            popularRecommendConfig.setPopularRecommendStrategy(1);
            data.setPopularRecommendConfig(popularRecommendConfig);
        } else {
            searchCardUiInfo = null;
            data = null;
        }
        BusinessDataItem businessDataItem = new BusinessDataItem();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fake_data_");
        sb2.append(this.LJI.addAndGet(1));
        businessDataItem.setDataId(StringBuilderCache.release(sb2));
        businessDataItem.setType(140160);
        businessDataItem.setData(c2359791HIw.LJIIL(aweme, 65280, Boolean.TRUE, 1, searchCardUiInfo, data));
        businessDataItem.setModel(feedModel);
        RenderInfoItem renderInfoItem2 = new RenderInfoItem();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fake_render_");
        sb3.append(this.LJI.addAndGet(1));
        renderInfoItem2.LJFF(StringBuilderCache.release(sb3));
        renderInfoItem2.LJI("0");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("card_type_name", "general_single_video");
        jsonObject.addProperty("type", (Number) 140160);
        renderInfoItem2.LJ(jsonObject);
        FeedStructModel feedStructModel = new FeedStructModel();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("fake_struct_");
        sb4.append(this.LJI.addAndGet(1));
        feedStructModel.setId(StringBuilderCache.release(sb4));
        feedStructModel.setLayoutType(1);
        feedStructModel.setDataId(businessDataItem.getDataId());
        feedStructModel.setRenderId(renderInfoItem2.LIZIZ());
        feedStructModel.setBusinessDataItem(businessDataItem);
        feedStructModel.setRenderInfoItem(renderInfoItem2);
        CopyOnWriteArrayList<FeedStructModel> children = struct.getChildren();
        if (children == null) {
            return false;
        }
        Iterator<FeedStructModel> it = children.iterator();
        while (it.hasNext()) {
            FeedStructModel next = it.next();
            if (next != null && (renderInfoItem = next.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("card_type_name")) != null) {
                asString = asJsonPrimitive.getAsString();
            } else {
                asString = null;
            }
            if (CollectionsKt___CollectionsKt.contains(LJIIIZ.getValue(), asString)) {
                if (next == null) {
                    return false;
                }
                FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApi.LIZ(next);
                boolean zLIZIZ = flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ(feedStructModel);
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.commit();
                return zLIZIZ;
            }
        }
        return false;
    }
}
