package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C0D6P;
import X.C0Z4H;
import X.C0ZHL;
import X.C1178580gfN;
import X.C888000Yln;
import X.C894650YwW;
import X.C894680YwZ;
import X.C896350YzG;
import X.C898070Z4w;
import X.InterfaceC887610YlA;
import X.InterfaceC891850Ys0;
import X.InterfaceC898080Z4x;
import Y.ACListenerS87S0100000_51;
import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.discuss.shooting.VideoPostingHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS72S1000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class GeneralCommentBottomBarModule extends AbstractCommentBottomBarModule {
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(211));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9399m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 315));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(212));
    public final ACListenerS87S0100000_51 o = new ACListenerS87S0100000_51(this, 6);
    public final Function0<Unit> p = new ALambdaS852S0100000_21(this, 314);
    public final Function2<FeedModel, Aweme, Unit> q = new ALambdaS958S0100000_21(this, 13);

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final View.OnClickListener K0() {
        return this.o;
    }

    public final AtomicInteger T0() {
        return (AtomicInteger) this.l.getValue();
    }

    public final VideoPostingHelper U0() {
        return (VideoPostingHelper) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        ViewGroup viewGroup;
        VideoPostingHelper videoPostingHelperU0 = U0();
        videoPostingHelperU0.LIZ = null;
        videoPostingHelperU0.LIZLLL = null;
        videoPostingHelperU0.LJFF = null;
        FrameLayout frameLayout = videoPostingHelperU0.LJII;
        if (frameLayout != null && (viewGroup = videoPostingHelperU0.LJI) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
        }
        videoPostingHelperU0.LJII = null;
        videoPostingHelperU0.LJI = null;
        ((LinkedHashMap) videoPostingHelperU0.LJ).clear();
        C888000Yln.LIZJ.LIZLLL(videoPostingHelperU0);
        EventBusWrapper.unregister(videoPostingHelperU0);
        videoPostingHelperU0.LJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final int L0(InterfaceC887610YlA interfaceC887610YlA) {
        String str;
        List<FeedStructModel> listY;
        Integer indexInFlatList;
        if (M0()) {
            str = "888903";
        } else if (N0()) {
            str = "798393";
        } else {
            str = "100018";
        }
        if (interfaceC887610YlA != null) {
            listY = interfaceC887610YlA.y(new ALambdaS72S1000000_21(str, 2));
        } else {
            listY = null;
        }
        if (listY == null || !(!listY.isEmpty()) || (indexInFlatList = listY.get(0).getIndexInFlatList()) == null) {
            return 0;
        }
        return indexInFlatList.intValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final void R0(FeedModel feedModel) {
        BottomBarConfig bottomBarConfigLIZ;
        C894680YwZ c894680YwZLJI;
        super.R0(feedModel);
        VideoPostingHelper videoPostingHelperU0 = U0();
        C896350YzG c896350YzG = this.j;
        if (c896350YzG != null && (c894680YwZLJI = c896350YzG.LJI()) != null) {
            bottomBarConfigLIZ = c894680YwZLJI.LIZ();
        } else {
            bottomBarConfigLIZ = null;
        }
        videoPostingHelperU0.LIZLLL = bottomBarConfigLIZ;
        U0().LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        VideoPostingHelper videoPostingHelperU0 = U0();
        Function0<Unit> onVideoPostingCallback = this.p;
        Function2<FeedModel, Aweme, Unit> addFakeMixVideoCardCallback = this.q;
        videoPostingHelperU0.getClass();
        Intrinsics.checkNotNullParameter(onVideoPostingCallback, "onVideoPostingCallback");
        Intrinsics.checkNotNullParameter(addFakeMixVideoCardCallback, "addFakeMixVideoCardCallback");
        videoPostingHelperU0.LIZ = moduleContext;
        videoPostingHelperU0.LIZIZ = onVideoPostingCallback;
        videoPostingHelperU0.LIZJ = addFakeMixVideoCardCallback;
        C888000Yln.LIZJ.LIZ(videoPostingHelperU0);
        EventBusWrapper.register(videoPostingHelperU0);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(videoPostingHelperU0, 372));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final void Q0(int i) {
        Object obj;
        Object next;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        if (i > 0) {
            intRef.element = i - 1;
        }
        final C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null) {
            return;
        }
        Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        final InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 == null) {
            return;
        }
        ThreadUtils.LIZJ(0L, new Runnable() { // from class: X.0YXv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenHeight;
                InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
                if (interfaceC884120YfXLJJLIIIJJIZ != null) {
                    int i2 = intRef.element;
                    View view = c0zhlB0.LIZIZ.getView();
                    if (view != null) {
                        screenHeight = view.getHeight();
                    } else {
                        screenHeight = UIUtils.getScreenHeight(c0zhlB0.LIZJ);
                    }
                    interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(i2, screenHeight - ((int) ((UIUtils.getScreenHeight(c0zhlB0.LIZJ) * 2) / 3.0d)));
                }
            }
        });
    }

    public final Pair<FeedStructModel, Integer> S0(FeedStructModel feedStructModel) {
        String str;
        String asString;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
        if (M0()) {
            str = "888903";
        } else if (N0()) {
            str = "798393";
        } else {
            str = "100018";
        }
        if (children != null) {
            int size = children.size();
            for (int i = 0; i < size; i++) {
                RenderInfoItem renderInfoItem = children.get(i).getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("type")) != null) {
                    asString = asJsonPrimitive.getAsString();
                } else {
                    asString = null;
                }
                if (Intrinsics.areEqual(asString, str)) {
                    return new Pair<>(feedStructModel, Integer.valueOf(i + 1));
                }
            }
            int size2 = children.size();
            for (int i2 = 0; i2 < size2; i2++) {
                FeedStructModel feedStructModel2 = children.get(i2);
                Intrinsics.checkNotNull(feedStructModel2);
                Pair<FeedStructModel, Integer> pairS0 = S0(feedStructModel2);
                if (pairS0.getFirst() != null) {
                    return pairS0;
                }
            }
        }
        return new Pair<>(null, -1);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        U0().LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final int I0(FeedModel feedModel, Comment comment, C896350YzG c896350YzG) throws JSONException {
        C894650YwW c894650YwWLIZ;
        String strLIZIZ;
        String strLIZ;
        String strLIZJ;
        int iHashCode;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str;
        TreeEditApi treeEditApi;
        DynamicCardData dynamicCardData;
        SearchCardUiInfo uiInfo;
        DynamicCardData dynamicCardData2;
        FragmentActivity fragmentActivity;
        if (feedModel == null || comment == null || c896350YzG == null || (c894650YwWLIZ = c896350YzG.LIZ()) == null || (strLIZIZ = c894650YwWLIZ.LIZIZ()) == null || (strLIZ = c894650YwWLIZ.LIZ()) == null || (strLIZJ = c894650YwWLIZ.LIZJ()) == null) {
            return -1;
        }
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        C0ZHL c0zhlB0 = B0();
        int i = 0;
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            iHashCode = fragmentActivity.hashCode();
        } else {
            iHashCode = 0;
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZIZ = c1178580gfN.LIZIZ(iHashCode);
        String str2 = null;
        if (iSearchCommonMobParamProviderLIZIZ != null) {
            searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZIZ.LIZ();
        } else {
            searchCommonMobParamLIZ = null;
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("token_type", "aweme_topic_comment");
        pairArr[1] = TuplesKt.to("comment_id", comment.getCid());
        pairArr[2] = TuplesKt.to("search_result_id", comment.getCid());
        if (searchCommonMobParamLIZ != null) {
            str = searchCommonMobParamLIZ.LIZ;
        } else {
            str = null;
        }
        pairArr[3] = TuplesKt.to("search_id", str);
        if (searchCommonMobParamLIZ != null) {
            str2 = searchCommonMobParamLIZ.LIZIZ;
        }
        pairArr[4] = TuplesKt.to("search_keyword", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        JSONObject jSONObject = new JSONObject(strLIZIZ);
        C0D6P.LIZ("$comment_data", FormatExtensionKtKt.toJSONObject(comment), jSONObject);
        C0D6P.LIZ("$log_data", FormatExtensionKtKt.toJSONObject(mapMutableMapOf), jSONObject);
        JSONObject jSONObject2 = new JSONObject(strLIZ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C0D6P.LIZ("$raw_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObject2);
        C0D6P.LIZ("$log", FormatExtensionKtKt.toJSONObject(mapMutableMapOf), jSONObject2);
        Gson gson = C898070Z4w.LIZ;
        BusinessDataItem businessDataItem = (BusinessDataItem) GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), BusinessDataItem.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fake_data_");
        sb.append(T0().addAndGet(1));
        businessDataItem.setDataId(StringBuilderCache.release(sb));
        businessDataItem.setModel(feedModel);
        if (N0()) {
            Object data = businessDataItem.getData();
            if ((data instanceof DynamicCardData) && (dynamicCardData2 = (DynamicCardData) data) != null) {
                SearchCardUiInfo searchCardUiInfo = new SearchCardUiInfo();
                searchCardUiInfo.setActivityCardBottom(1);
                dynamicCardData2.setUiInfo(searchCardUiInfo);
            }
        }
        if (M0()) {
            Object data2 = businessDataItem.getData();
            if ((data2 instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data2) != null && (uiInfo = dynamicCardData.getUiInfo()) != null) {
                uiInfo.setActivityCardBottom(1);
            }
        }
        RenderInfoItem renderInfoItem = (RenderInfoItem) GsonProtectorUtils.fromJson(gson, strLIZJ, RenderInfoItem.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fake_render_");
        sb2.append(T0().addAndGet(1));
        renderInfoItem.LJFF(StringBuilderCache.release(sb2));
        FeedStructModel struct = feedModel.getStruct();
        if (struct == null) {
            return -1;
        }
        FeedStructModel feedStructModel = new FeedStructModel();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fake_struct_");
        sb3.append(T0().addAndGet(1));
        feedStructModel.setId(StringBuilderCache.release(sb3));
        feedStructModel.setLayoutType(struct.getLayoutType());
        feedStructModel.setDataId(businessDataItem.getDataId());
        feedStructModel.setRenderId(renderInfoItem.LIZIZ());
        feedStructModel.setBusinessDataItem(businessDataItem);
        feedStructModel.setRenderInfoItem(renderInfoItem);
        feedStructModel.setParent(struct);
        Pair<FeedStructModel, Integer> pairS0 = S0(struct);
        FeedStructModel first = pairS0.getFirst();
        int iIntValue = pairS0.getSecond().intValue();
        if (first != null) {
            i = iIntValue;
            struct = first;
        }
        InterfaceC898080Z4x flatListHelper = feedModel.getFlatListHelper();
        if ((flatListHelper instanceof TreeEditApi) && (treeEditApi = (TreeEditApi) flatListHelper) != null && treeEditApi.LIZ(struct).LJFF(feedStructModel, i)) {
            Integer indexInFlatList = feedStructModel.getIndexInFlatList();
            if (indexInFlatList != null) {
                return indexInFlatList.intValue();
            }
            return i;
        }
        return -1;
    }
}
