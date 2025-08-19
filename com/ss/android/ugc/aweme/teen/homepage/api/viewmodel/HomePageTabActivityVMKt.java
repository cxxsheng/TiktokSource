package com.ss.android.ugc.aweme.teen.homepage.api.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HomePageTabActivityVMKt {
    public static final int getHomePageTopTabPos(HomePageTabActivityVM homePageTabActivityVM) {
        MutableLiveData<Integer> homePageTopTabPosChangedEvent;
        Integer value;
        if (homePageTabActivityVM != null && (homePageTopTabPosChangedEvent = homePageTabActivityVM.getHomePageTopTabPosChangedEvent()) != null && (value = homePageTopTabPosChangedEvent.getValue()) != null) {
            return value.intValue();
        }
        return 1;
    }

    public static final boolean getRecommendC2IsSelected(HomePageTabActivityVM homePageTabActivityVM) {
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent;
        Pair<Boolean, String> value;
        if (homePageTabActivityVM == null || (recommendC2SelectedEvent = homePageTabActivityVM.getRecommendC2SelectedEvent()) == null || (value = recommendC2SelectedEvent.getValue()) == null || !value.getFirst().booleanValue()) {
            return false;
        }
        return true;
    }

    public static final boolean getRecommendTabIsSelected(HomePageTabActivityVM homePageTabActivityVM) {
        boolean zAreEqual;
        MutableLiveData<Boolean> recommendTabSelectedEvent;
        if (homePageTabActivityVM != null && (recommendTabSelectedEvent = homePageTabActivityVM.getRecommendTabSelectedEvent()) != null) {
            zAreEqual = Intrinsics.areEqual(recommendTabSelectedEvent.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        return !zAreEqual;
    }

    public static final List<String> getTabNameList(HomePageTabActivityVM homePageTabActivityVM) {
        if (homePageTabActivityVM == null) {
            HomePageTabActivityVM.Companion.getClass();
            List listLIZ = HomePageTabActivityVM.Companion.LIZ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator it = listLIZ.iterator();
            while (it.hasNext()) {
                String tabText = ((TabConfig) it.next()).getTabText();
                if (tabText == null) {
                    tabText = "";
                }
                arrayList.add(tabText);
            }
            return arrayList;
        }
        return homePageTabActivityVM.b;
    }

    public static final int recommendTabIndex(HomePageTabActivityVM homePageTabActivityVM) {
        List<TabConfig> value;
        if (homePageTabActivityVM == null || (value = homePageTabActivityVM.getTabConfigs().getValue()) == null) {
            return 1;
        }
        Iterator<TabConfig> it = value.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ, "TEEN_TAB_HOME_RECOMMEND")) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            return 1;
        }
        return numValueOf.intValue();
    }

    public static final boolean isRecommendTab(HomePageTabActivityVM homePageTabActivityVM, int i) {
        String str;
        TabConfig tabConfig;
        if (homePageTabActivityVM == null) {
            return false;
        }
        List<TabConfig> value = homePageTabActivityVM.getTabConfigs().getValue();
        if (value != null && (tabConfig = value.get(i)) != null) {
            str = tabConfig.LIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "TEEN_TAB_HOME_RECOMMEND");
    }
}
