package com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly;

import X.C0ZH3;
import X.C0ZHR;
import X.C810102zI;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.ViewLayoutModuleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class TabModuleFragmentGenerator {
    public static final Map<String, Class<?>> LIZ;
    public static final Lazy LIZIZ;

    public static Gson LIZJ() {
        return (Gson) LIZIZ.getValue();
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status_view", StatusViewConfig.class);
        linkedHashMap.put("network", NetworkConfig.class);
        linkedHashMap.put("PerformanceEvent", C0ZH3.class);
        linkedHashMap.put("feed_view", FeedViewConfig.class);
        linkedHashMap.put("RequestParamsModule", RequestParamsConfig.class);
        linkedHashMap.put("ambient", SearchAmbientConfig.class);
        linkedHashMap.put("ViewLayoutModule", ViewLayoutModuleConfig.class);
        linkedHashMap.put("network_prefetch", C810102zI.class);
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(289));
    }

    public static String LIZ(C0ZHR c0zhr, SearchEnterParam searchEnterParam) {
        boolean zContainsKey;
        String btmId;
        Map<String, String> btmIdDict;
        Map<String, String> btmIdDict2;
        String enterSearchFrom;
        BuildContainerConfig buildContainerConfigLIZJ = c0zhr.LIZJ();
        String enterSearchFrom2 = null;
        if (buildContainerConfigLIZJ != null && (btmIdDict2 = buildContainerConfigLIZJ.getBtmIdDict()) != null) {
            if (searchEnterParam != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            zContainsKey = btmIdDict2.containsKey(enterSearchFrom);
        } else {
            zContainsKey = false;
        }
        if (zContainsKey) {
            BuildContainerConfig buildContainerConfigLIZJ2 = c0zhr.LIZJ();
            if (buildContainerConfigLIZJ2 != null && (btmIdDict = buildContainerConfigLIZJ2.getBtmIdDict()) != null) {
                if (searchEnterParam != null) {
                    enterSearchFrom2 = searchEnterParam.getEnterSearchFrom();
                }
                String str = btmIdDict.get(enterSearchFrom2);
                if (str != null) {
                    return str;
                }
            }
            return "";
        }
        BuildContainerConfig buildContainerConfigLIZJ3 = c0zhr.LIZJ();
        if (buildContainerConfigLIZJ3 == null || (btmId = buildContainerConfigLIZJ3.getBtmId()) == null) {
            return "";
        }
        return btmId;
    }

    public static String LIZIZ(C0ZHR c0zhr, SearchEnterParam searchEnterParam) {
        boolean zContainsKey;
        Map<String, String> enterFromDict;
        Map<String, String> enterFromDict2;
        String enterSearchFrom;
        BuildContainerConfig buildContainerConfigLIZJ = c0zhr.LIZJ();
        String enterSearchFrom2 = null;
        if (buildContainerConfigLIZJ != null && (enterFromDict2 = buildContainerConfigLIZJ.getEnterFromDict()) != null) {
            if (searchEnterParam != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            zContainsKey = enterFromDict2.containsKey(enterSearchFrom);
        } else {
            zContainsKey = false;
        }
        if (zContainsKey) {
            BuildContainerConfig buildContainerConfigLIZJ2 = c0zhr.LIZJ();
            if (buildContainerConfigLIZJ2 != null && (enterFromDict = buildContainerConfigLIZJ2.getEnterFromDict()) != null) {
                if (searchEnterParam != null) {
                    enterSearchFrom2 = searchEnterParam.getEnterSearchFrom();
                }
                String str = enterFromDict.get(enterSearchFrom2);
                if (str != null) {
                    return str;
                }
            }
            return "";
        }
        if (!TextUtils.isEmpty(c0zhr.LJIIJ)) {
            String str2 = c0zhr.LJIIJ;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return "search_result";
    }

    public static String LIZLLL(C0ZHR c0zhr, SearchEnterParam searchEnterParam) {
        boolean zContainsKey;
        String searchChannel;
        Map<String, String> searchChannelDict;
        Map<String, String> searchChannelDict2;
        String enterSearchFrom;
        BuildContainerConfig buildContainerConfigLIZJ = c0zhr.LIZJ();
        String enterSearchFrom2 = null;
        if (buildContainerConfigLIZJ != null && (searchChannelDict2 = buildContainerConfigLIZJ.getSearchChannelDict()) != null) {
            if (searchEnterParam != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            zContainsKey = searchChannelDict2.containsKey(enterSearchFrom);
        } else {
            zContainsKey = false;
        }
        if (zContainsKey) {
            BuildContainerConfig buildContainerConfigLIZJ2 = c0zhr.LIZJ();
            if (buildContainerConfigLIZJ2 != null && (searchChannelDict = buildContainerConfigLIZJ2.getSearchChannelDict()) != null) {
                if (searchEnterParam != null) {
                    enterSearchFrom2 = searchEnterParam.getEnterSearchFrom();
                }
                String str = searchChannelDict.get(enterSearchFrom2);
                if (str != null) {
                    return str;
                }
            }
            return "";
        }
        BuildContainerConfig buildContainerConfigLIZJ3 = c0zhr.LIZJ();
        if (buildContainerConfigLIZJ3 == null || (searchChannel = buildContainerConfigLIZJ3.getSearchChannel()) == null) {
            return "";
        }
        return searchChannel;
    }
}
