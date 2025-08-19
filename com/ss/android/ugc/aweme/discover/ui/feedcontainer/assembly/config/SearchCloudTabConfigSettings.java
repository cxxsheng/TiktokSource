package com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config;

import X.C0ZHR;
import X.C1IQT;
import X.C900840ZFn;
import X.InterfaceC1170300gS1;
import X.InterfaceC897940Z4j;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.mob.SearchBasicStrategyAbnormalFlowEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_cloud_tab_config")
/* loaded from: classes20.dex */
public final class SearchCloudTabConfigSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(233));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(234));
    public static final String LIZJ = "enable_tab_build_page_config";

    public static List LIZIZ() {
        if (SearchPageConfigSettings.INSTANCE.getIS_OPEN()) {
            return (List) LIZIZ.getValue();
        }
        return LIZJ();
    }

    public static List LIZJ() {
        Object objCreateFailure;
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("search_cloud_tab_config", C0ZHR[].class, null);
        try {
            objCreateFailure = GsonUtil.getGson().toJson(objArr, new TypeToken<C0ZHR[]>() { // from class: X.0gSF
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.ass2.con1.sea255", "inclo2tabcon21", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
        if (objArr == null) {
            objArr = (Object[]) LIZ.getValue();
        }
        Intrinsics.checkNotNull(objArr);
        return ArraysKt___ArraysKt.toList(objArr);
    }

    public static boolean LIZLLL(CachalotContext cachalotContext) {
        if (cachalotContext == null) {
            return false;
        }
        Object objLIZLLL = cachalotContext.LIZLLL(Fragment.class);
        if (!(objLIZLLL instanceof Fragment) || objLIZLLL == null) {
            return false;
        }
        return objLIZLLL instanceof TabSearchModuleFeedFragment;
    }

    public static InterfaceC1170300gS1 LIZ(TabFeedModel tabFeedModel) {
        C0ZHR c0zhr;
        InterfaceC897940Z4j interfaceC897940Z4j = tabFeedModel.buildFragmentConfig;
        if ((interfaceC897940Z4j instanceof C0ZHR) && (c0zhr = (C0ZHR) interfaceC897940Z4j) != null && c0zhr.LJ() == 1) {
            InterfaceC1170300gS1 interfaceC1170300gS1LIZ = C900840ZFn.LIZ(1023);
            if (interfaceC1170300gS1LIZ == null) {
                SearchBasicStrategyAbnormalFlowEvent searchBasicStrategyAbnormalFlowEvent = new SearchBasicStrategyAbnormalFlowEvent();
                searchBasicStrategyAbnormalFlowEvent.LJLJLLL();
                searchBasicStrategyAbnormalFlowEvent.LJLJLJ("tabFeedProvider is null .no TabFeedModel.FeedType.BUILD");
                searchBasicStrategyAbnormalFlowEvent.LJLJL("10005");
                searchBasicStrategyAbnormalFlowEvent.post();
            }
            return interfaceC1170300gS1LIZ;
        }
        SearchBasicStrategyAbnormalFlowEvent searchBasicStrategyAbnormalFlowEvent2 = new SearchBasicStrategyAbnormalFlowEvent();
        searchBasicStrategyAbnormalFlowEvent2.LJLJLLL();
        searchBasicStrategyAbnormalFlowEvent2.LJLJLJ("tabFeedProvider is null .tabFeedModel.buildFragmentConfig is invalid ");
        searchBasicStrategyAbnormalFlowEvent2.LJLJL("10006");
        searchBasicStrategyAbnormalFlowEvent2.post();
        return null;
    }

    public static void LJ(List tabList) {
        Object tabType;
        BuildSearchTabConfig buildSearchTabConfigLJIIIZ;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        List listLIZIZ = LIZIZ();
        int i = 0;
        for (Object obj : tabList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            TabFeedModel tabFeedModel = (TabFeedModel) obj;
            Iterator it = listLIZIZ.iterator();
            while (true) {
                tabType = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C0ZHR c0zhr = (C0ZHR) next;
                if (c0zhr != null && (buildSearchTabConfigLJIIIZ = c0zhr.LJIIIZ()) != null) {
                    tabType = buildSearchTabConfigLJIIIZ.getTabType();
                }
                if (Intrinsics.areEqual(tabType, tabFeedModel.tabType)) {
                    tabType = next;
                    break;
                }
            }
            C0ZHR c0zhr2 = (C0ZHR) tabType;
            if (c0zhr2 != null && c0zhr2.LJ() == 1) {
                tabFeedModel.buildFragmentConfig = c0zhr2;
            }
            i = i2;
        }
    }

    public static boolean LJFF(TabFeedModel tabFeedModel) {
        InterfaceC897940Z4j interfaceC897940Z4j;
        C0ZHR c0zhr;
        Boolean bool;
        C0ZHR c0zhr2;
        if (tabFeedModel == null || (interfaceC897940Z4j = tabFeedModel.buildFragmentConfig) == null || !(interfaceC897940Z4j instanceof C0ZHR) || (c0zhr = (C0ZHR) interfaceC897940Z4j) == null || c0zhr.LJ() != 1) {
            return false;
        }
        Integer feedType = tabFeedModel.feedType;
        Intrinsics.checkNotNullExpressionValue(feedType, "feedType");
        if (C900840ZFn.LIZ(feedType.intValue()) == null) {
            return true;
        }
        InterfaceC897940Z4j interfaceC897940Z4j2 = tabFeedModel.buildFragmentConfig;
        if (((interfaceC897940Z4j2 instanceof C0ZHR) && (c0zhr2 = (C0ZHR) interfaceC897940Z4j2) != null && c0zhr2.LIZ()) || Intrinsics.areEqual(tabFeedModel.tabType, "experience") || Intrinsics.areEqual(tabFeedModel.tabType, "live")) {
            return true;
        }
        C1IQT c1iqt = C1IQT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ);
        sb.append('_');
        sb.append(tabFeedModel.tabType);
        Object rawData = c1iqt.getRawData(StringBuilderCache.release(sb));
        if (rawData == null || !(rawData instanceof Boolean) || (bool = (Boolean) rawData) == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
