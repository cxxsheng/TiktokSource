package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.C01YQ;
import X.C01YT;
import X.C039G;
import X.C0N6B;
import X.C0N81;
import X.C0NFT;
import X.C0O4K;
import X.C583870MoQ;
import X.C585360Mqp;
import X.C592960N7j;
import X.C593050N7s;
import X.C593080N7v;
import X.InterfaceC582360Mlz;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTabArea;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTabAreaInfo;
import com.bytedance.android.shopping.api.mall.model.TabPanelConfig;
import com.bytedance.android.shopping.api.mall.model.TabUIConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.MallCategoryTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model.MallCategoryTabMaskGuide;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model.TabAvatarIconFilterModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategoryTabAnimationKeva;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler.MallTabMessageHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class MCTFDataComponent extends MallBaseComponent<C592960N7j, MCTFMiddleware> implements InterfaceC582360Mlz {
    public static final /* synthetic */ Collection b;

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, MallPageState.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFDataComponent";
    }

    @Override // X.InterfaceC582360Mlz
    public final String TD() {
        return getViewModel().a;
    }

    @Override // X.InterfaceC582360Mlz
    public final String Ai() {
        MallCategoryTabMaskGuide.GuideMaskModel guideMaskModel = new MallCategoryTabMaskGuide.GuideMaskModel(null, null);
        if (getViewModel().c) {
            guideMaskModel.setMaskAllTabs(Boolean.TRUE);
        }
        List<String> list = CollectionsKt___CollectionsKt.toList(C01YT.LIZ());
        guideMaskModel.setMaskTabs(list);
        return ECHybridGsonUtilKt.toJSONString(new MallCategoryTabMaskGuide(new MallCategoryTabMaskGuide.GuideMaskModel(null, list), guideMaskModel));
    }

    @Override // X.InterfaceC582360Mlz
    public final String Jb() {
        MallCategoryTab mallCategoryTabJe;
        C0N6B c0n6bLIZJ = LIZLLL().LIZIZ.LIZJ();
        String name = null;
        if (c0n6bLIZJ != null) {
            mallCategoryTabJe = c0n6bLIZJ.je();
        } else {
            mallCategoryTabJe = null;
        }
        List<MallCategoryTab> list = C0N81.LIZ;
        if (mallCategoryTabJe != null) {
            name = mallCategoryTabJe.getName();
        }
        return C0N81.LIZLLL(name).LIZ;
    }

    @Override // X.InterfaceC582360Mlz
    public final String Q6() {
        Map mapLIZ = CategoryTabAnimationKeva.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) mapLIZ).entrySet()) {
            Object key = entry.getKey();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("tab_id", entry.getKey());
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
            pairArr[1] = TuplesKt.to("showed_times", arrayList);
            linkedHashMap.put(key, MapsKt__MapsKt.mapOf(pairArr));
        }
        return ECHybridGsonUtilKt.toJSONString(linkedHashMap);
    }

    @Override // X.InterfaceC582360Mlz
    public final String Yy() {
        List<String> followShopFilters;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C593050N7s> entry : getViewModel().h.entrySet()) {
            String key = entry.getKey();
            C593050N7s value = entry.getValue();
            TabAvatarIconFilterModel tabAvatarIconFilterModel = new TabAvatarIconFilterModel(null, null);
            ArrayDeque<String> arrayDeque = value.LJFF.LIZ;
            if (!arrayDeque.isEmpty()) {
                tabAvatarIconFilterModel.setFilters(arrayDeque);
            }
            ArrayDeque<String> arrayDeque2 = value.LJFF.LIZIZ;
            if (!arrayDeque2.isEmpty()) {
                tabAvatarIconFilterModel.setFollowShopFilters(arrayDeque2);
            }
            List<String> filters = tabAvatarIconFilterModel.getFilters();
            if ((filters != null && !filters.isEmpty()) || ((followShopFilters = tabAvatarIconFilterModel.getFollowShopFilters()) != null && !followShopFilters.isEmpty())) {
                linkedHashMap.put(key, ECHybridGsonUtilKt.toJSONString(tabAvatarIconFilterModel));
            }
        }
        return ECHybridGsonUtilKt.toJSONString(linkedHashMap);
    }

    @Override // X.InterfaceC582360Mlz
    public final String GS() {
        Map<? extends String, ? extends List<String>> linkedHashMap;
        if (C01YQ.LIZIZ) {
            linkedHashMap = C01YQ.LIZ;
        } else {
            linkedHashMap = new LinkedHashMap<>();
            C01YQ.LIZ(linkedHashMap);
            ConcurrentHashMap<String, List<String>> concurrentHashMap = C01YQ.LIZ;
            concurrentHashMap.clear();
            concurrentHashMap.putAll(linkedHashMap);
            C01YQ.LIZIZ = true;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<? extends String, ? extends List<String>> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("tab_id", entry.getKey());
            List<String> value = entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
            pairArr[1] = TuplesKt.to("showed_times", arrayList);
            linkedHashMap2.put(key, MapsKt__MapsKt.mapOf(pairArr));
        }
        return ECHybridGsonUtilKt.toJSONString(linkedHashMap2);
    }

    @Override // X.InterfaceC582360Mlz
    public final void gx(String str) {
        if (str != null && str.length() != 0) {
            C592960N7j viewModel = getViewModel();
            viewModel.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            viewModel.a = str;
        }
    }

    @Override // X.InterfaceC582360Mlz
    public final void z3(C583870MoQ skinConfigModel) {
        Intrinsics.checkNotNullParameter(skinConfigModel, "skinConfigModel");
        getViewModel().f.setValue(skinConfigModel);
    }

    @Override // X.InterfaceC582360Mlz
    public final void Ti(MallCategoryTabAreaInfo mallCategoryTabAreaInfo, final boolean z) {
        TabUIConfig tabUIConfig;
        TabPanelConfig tabPanelConfig;
        String lynxSchema;
        MallCategoryTabArea mallCategoryTabArea;
        final List<MallCategoryTab> mallCategoryTabList = null;
        if (mallCategoryTabAreaInfo != null && (mallCategoryTabArea = mallCategoryTabAreaInfo.getMallCategoryTabArea()) != null) {
            mallCategoryTabList = mallCategoryTabArea.getMallCategoryTabList();
        }
        if (mallCategoryTabAreaInfo != null && (tabPanelConfig = mallCategoryTabAreaInfo.getTabPanelConfig()) != null && (lynxSchema = tabPanelConfig.getLynxSchema()) != null && lynxSchema.length() != 0) {
            getViewModel().g = lynxSchema;
        }
        C593080N7v c593080N7v = LIZLLL().LJII;
        if (mallCategoryTabAreaInfo != null && (tabUIConfig = mallCategoryTabAreaInfo.getTabUIConfig()) != null) {
            c593080N7v.LIZIZ = tabUIConfig;
        } else {
            c593080N7v.getClass();
        }
        if (mallCategoryTabList != null) {
            final ArrayList arrayList = new ArrayList();
            for (MallCategoryTab mallCategoryTab : mallCategoryTabList) {
                String name = mallCategoryTab.getName();
                if (name != null && name.length() != 0) {
                    arrayList.add(name);
                }
                mallCategoryTab.setCacheData(z);
            }
            List<MallCategoryTab> list = C0N81.LIZ;
            if (!arrayList.isEmpty()) {
                C0N81.LIZJ = arrayList;
                if (!z) {
                    ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.01YX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            List<String> list2 = arrayList;
                            try {
                                Keva keva = C01YR.LIZ;
                                String[] value = (String[]) list2.toArray(new String[0]);
                                Intrinsics.checkNotNullParameter(value, "value");
                                Keva keva2 = C01YR.LIZ;
                                if (keva2 != null) {
                                    keva2.storeStringArray("tab_list", value);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.mo.MallCategoryTabDataManager$updateTabNameList$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e);
                                Result.m1866constructorimpl(ResultKt.createFailure(e));
                            }
                        }
                    });
                }
            }
            C593080N7v c593080N7v2 = LIZLLL().LJII;
            c593080N7v2.getClass();
            c593080N7v2.LIZ = mallCategoryTabList;
            c593080N7v2.LIZJ.notifyChanged();
        } else {
            C593080N7v c593080N7v3 = LIZLLL().LJII;
            List<MallCategoryTab> newTabList = CollectionsKt__CollectionsKt.emptyList();
            c593080N7v3.getClass();
            Intrinsics.checkNotNullParameter(newTabList, "newTabList");
            c593080N7v3.LIZ = newTabList;
            c593080N7v3.LIZJ.notifyChanged();
        }
        LIZLLL().LJIIIZ.LIZ(new Runnable() { // from class: X.0N6Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<MallCategoryTab> list2;
                String value = this.a.LIZLLL().LJFF.getValue();
                if (!z && (list2 = mallCategoryTabList) != null && !list2.isEmpty() && value != null && value.length() != 0) {
                    ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.mallRefreshContextUpdated", value, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mall_category_tab_config", this.a.Jb())), false, true));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        String strCurrentShowTab;
        String string;
        Uri uriLJ;
        if (i == 101) {
            C585360Mqp.LIZ(InterfaceC582360Mlz.class, this);
            LIZLLL().LIZLLL();
            MallCategoryTabFragment mallCategoryTabFragment = LIZLLL().LIZ;
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            String queryParameter = null;
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            mallCategoryTabFragment.r = strCurrentShowTab;
            Bundle bundleLIZ = LIZLLL().LIZ();
            if (bundleLIZ != null) {
                String string2 = bundleLIZ.getString("uri_string");
                boolean z = true;
                if ((string2 == null || !StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "//mall/xtab", false, 2, (Object) null)) && ((string = bundleLIZ.getString("schema")) == null || !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//mall/xtab", false, 2, (Object) null))) {
                    z = false;
                }
                MallCategoryTabFragment mallCategoryTabFragment2 = LIZLLL().LIZ;
                String string3 = bundleLIZ.getString("routerParams", "");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                mallCategoryTabFragment2.eW(string3);
                LIZLLL().LIZJ(mallCategoryTabFragment2.f9090m, bundleLIZ.getString("enter_from"));
                String string4 = bundleLIZ.getString("enter_method");
                if (string4 != null) {
                    mallCategoryTabFragment2.l.put("enter_method", string4);
                }
                mallCategoryTabFragment2.l.put("is_guide_to_mall_by_schema", Boolean.valueOf(z));
                MallBubbleManager mallBubbleManager = MallBubbleManager.LIZ;
                long j = mallCategoryTabFragment2.s;
                mallBubbleManager.getClass();
                if (MallBubbleManager.LJI(j)) {
                    if (!z) {
                        Uri uriLIZIZ = MallBubbleManager.LIZIZ();
                        LIZLLL().LJIIIIZZ(uriLIZIZ);
                        MCTFMiddleware mCTFMiddlewareLIZLLL = LIZLLL();
                        String str = mallCategoryTabFragment2.f9090m;
                        if (uriLIZIZ != null) {
                            queryParameter = uriLIZIZ.getQueryParameter("enter_from");
                        }
                        mCTFMiddlewareLIZLLL.LIZJ(str, queryParameter);
                        mallCategoryTabFragment2.D = uriLIZIZ;
                    } else {
                        MallBubbleManager.LIZJ = null;
                    }
                } else if (MallTabMessageHandler.LJ || MallTabMessageHandler.LJIIIIZZ()) {
                    if (!z) {
                        if (MallTabMessageHandler.LJ) {
                            uriLJ = MallTabMessageHandler.LIZLLL();
                        } else if (MallTabMessageHandler.LJIIIIZZ()) {
                            uriLJ = MallTabMessageHandler.LJ();
                        } else {
                            uriLJ = null;
                        }
                        LIZLLL().LJIIIIZZ(uriLJ);
                        MCTFMiddleware mCTFMiddlewareLIZLLL2 = LIZLLL();
                        String str2 = mallCategoryTabFragment2.f9090m;
                        if (uriLJ != null) {
                            queryParameter = uriLJ.getQueryParameter("enter_from");
                        }
                        mCTFMiddlewareLIZLLL2.LIZJ(str2, queryParameter);
                        mallCategoryTabFragment2.E = uriLJ;
                    } else {
                        MallTabMessageHandler.LIZIZ();
                    }
                }
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFT c0nft = C0NFT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initRouterParam, params: ");
            sb.append(LIZLLL().LIZ.f9090m);
            ECMallLogUtil.LIZLLL(c0nft, StringBuilderCache.release(sb));
            LIZLLL().LJII();
        }
    }
}
