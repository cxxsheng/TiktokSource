package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C0Z4H;
import X.C0ZCK;
import X.C0ZCL;
import X.C0ZHL;
import X.C1184720gpH;
import X.C163900dG;
import X.C2259708mW;
import X.C2295561EmV;
import X.C891550YrW;
import X.C894570YwO;
import X.C897740Z3p;
import X.C898510Z6o;
import X.InterfaceC884120YfX;
import X.InterfaceC894620YwT;
import X.InterfaceC894640YwV;
import Y.AObjectS159S0100000_21;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.async.Mode;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class DiscussFeedViewModule extends GeneralCachalotFeedViewModule {
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;

    public DiscussFeedViewModule() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final CachalotAsyncConfig<FeedStructModel> Xg() {
        Fragment fragment;
        if (!C163900dG.LIZ) {
            return super.Xg();
        }
        C891550YrW c891550YrW = new C891550YrW();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        return new CachalotAsyncConfig<>(new C2295561EmV(AFLambdaS482S0000000_21.get$arr$(1), c891550YrW, new C894570YwO(fragment, "discuss"), false, false, 34), true, Mode.NO_PRELOAD, true, 0.0f, 0.0f, false, false, false, false, 2017);
    }

    public DiscussFeedViewModule(FeedViewConfig feedViewConfig) {
        super(feedViewConfig);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 310));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 309));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 308));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object objCreateFailure;
        Object next;
        View statusView;
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H c0z4h = (C0Z4H) this.D.getValue();
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 148));
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            objCreateFailure = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC894620YwT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC894620YwT)) {
            next = null;
        }
        InterfaceC894620YwT interfaceC894620YwT = (InterfaceC894620YwT) next;
        if (interfaceC894620YwT != null) {
            statusView = interfaceC894620YwT.getStatusView();
        } else {
            statusView = null;
        }
        if ((statusView instanceof C2259708mW) && (dmtStatusView = (DmtStatusView) statusView) != null) {
            try {
                View statusView2 = dmtStatusView.getStatusView(0);
                if (statusView2 != null) {
                    statusView2.setBackgroundColor(0);
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.dis5.mod.DiscussFeedViewModule", "onAllModulesAttached", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public final void b1(C898510Z6o c898510Z6o) {
        List<FeedStructModel> flatList;
        String asString;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        Object obj = null;
        if (c898510Z6o != null && (flatList = c898510Z6o.getFlatList()) != null) {
            Iterator<T> it = flatList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                RenderInfoItem renderInfoItem = ((FeedStructModel) next).getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                if (Intrinsics.areEqual(asString, "douyin_discuss_zero_comment")) {
                    obj = next;
                    break;
                }
            }
        }
        if (obj != null && c898510Z6o != null && !c898510Z6o.hasMore()) {
            b(true);
        } else {
            b(false);
            LJJIL();
        }
    }

    public final void c1(C898510Z6o data) {
        CopyOnWriteArrayList<FeedStructModel> children;
        Intrinsics.checkNotNullParameter(data, "data");
        C898510Z6o c898510Z6oK0 = K0();
        if (c898510Z6oK0 == null) {
            return;
        }
        InterfaceC894640YwV interfaceC894640YwV = (InterfaceC894640YwV) this.E.getValue();
        if (interfaceC894640YwV != null) {
            interfaceC894640YwV.LLL(data);
        }
        c898510Z6oK0.setBusinessConfigJson(data.getBusinessConfigJson());
        c898510Z6oK0.setGlobalConfigJson(data.getGlobalConfigJson());
        c898510Z6oK0.setExtra(data.getExtra());
        c898510Z6oK0.setLog(data.getLog());
        c898510Z6oK0.setLogPb(data.getLogPb());
        c898510Z6oK0.LJIIL();
        List<FeedStructModel> flatList = data.getFlatList();
        FeedStructModel struct = c898510Z6oK0.getStruct();
        if (struct != null && (children = struct.getChildren()) != null) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oK0).LIZLLL(new ALambdaS905S0100000_21(intRef, 46));
            int i = intRef.element;
            if (i < 0) {
                Lazy lazy = SearchTool.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid index: ");
                sb.append(intRef.element);
                SearchTool.LJIILL(StringBuilderCache.release(sb));
            } else {
                List<FeedStructModel> listSubList = children.subList(i + 1, children.size());
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                for (FeedStructModel feedStructModel : listSubList) {
                    FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oK0);
                    Intrinsics.checkNotNull(feedStructModel);
                    FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModel);
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZJ = false;
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                }
                FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oK0).LIZ(struct);
                for (FeedStructModel feedStructModel2 : flatList) {
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2.LIZIZ = false;
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2.LJ(feedStructModel2);
                }
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2.commit();
                InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = LJJLIIIJJIZ();
                if (interfaceC884120YfXLJJLIIIJJIZ != null) {
                    ((C897740Z3p) interfaceC884120YfXLJJLIIIJJIZ).scrollToPositionWithOffset(0, 0);
                }
            }
        }
        b1(c898510Z6oK0);
        AbstractCommentBottomBarModule abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) this.F.getValue();
        if (abstractCommentBottomBarModule != null) {
            abstractCommentBottomBarModule.R0(data);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final /* bridge */ /* synthetic */ void LLLF(Object obj, C1184720gpH c1184720gpH) {
        T0((C898510Z6o) obj, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void T0(C898510Z6o data, C1184720gpH<C898510Z6o> c1184720gpH) {
        Map<String, ? extends Object> map;
        List<FeedStructModel> flatList;
        Object data2;
        SearchCardUiInfo uiInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        C0ZCL c0zcl = C0ZCK.N3;
        Map<String, ? extends Object> map2 = data.f;
        c0zcl.getClass();
        if (C0ZCL.LIZIZ(map2) && (map = data.f) != null && Intrinsics.areEqual(map.get("_is_independent_recall"), Boolean.TRUE)) {
            c1(data);
            C898510Z6o c898510Z6oK0 = K0();
            final ArrayList arrayList = null;
            if (c898510Z6oK0 != null && (flatList = c898510Z6oK0.getFlatList()) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(flatList, 10));
                Iterator<T> it = flatList.iterator();
                while (it.hasNext()) {
                    BusinessDataItem businessDataItem = ((FeedStructModel) it.next()).getBusinessDataItem();
                    if (businessDataItem != null) {
                        data2 = businessDataItem.getData();
                    } else {
                        data2 = null;
                    }
                    if (data2 instanceof DynamicCardData) {
                        uiInfo = ((DynamicCardData) data2).getUiInfo();
                    } else if (data2 instanceof SearchMixFeed) {
                        uiInfo = ((SearchMixFeed) data2).uiInfo;
                    } else {
                        uiInfo = null;
                    }
                    arrayList2.add(uiInfo);
                }
                arrayList = arrayList2;
            }
            TimonTransmit.android_view_View_post(getFeedView(), new Runnable() { // from class: X.0Z43
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0ZHL c0zhlB0 = this.a.B0();
                    if (c0zhlB0 != null) {
                        List<SearchCardUiInfo> list = arrayList;
                        FragmentActivity fragmentActivity = c0zhlB0.LIZJ;
                        String strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0);
                        if (strLJIIJ == null) {
                            strLJIIJ = "discuss";
                        }
                        C0Z44.LIZ(fragmentActivity, strLJIIJ).hl1(list);
                    }
                }
            });
            return;
        }
        super.T0(data, c1184720gpH);
    }
}
