package com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.feature;

import X.C841703Am;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService;
import com.ss.android.ugc.aweme.search.smart.feature.SearchSmartFeatureConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchSmartFeatureServiceImpl implements ISearchSmartFeatureService {
    public static volatile SearchSmartFeatureServiceImpl LIZIZ;
    public final Map<String, IKVStore> LIZ = new LinkedHashMap();

    public static SearchSmartFeatureServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SearchSmartFeatureServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchSmartFeatureServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService
    public final Object LIZ(SearchSmartFeatureConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return LIZJ(config, true);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService
    public final Object getStringFeature(SearchSmartFeatureConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return LIZJ(config, false);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService
    public final String tryGetStringFeature(SearchSmartFeatureConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Object objLIZJ = LIZJ(config, true);
        if (objLIZJ != null) {
            return objLIZJ.toString();
        }
        return null;
    }

    public final IKVStore LIZLLL(String str) {
        IKVStore iKVStoreCreateInMemoryKVStore = (IKVStore) ((LinkedHashMap) this.LIZ).get(str);
        if (iKVStoreCreateInMemoryKVStore == null) {
            IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            if (featureCore != null) {
                iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore(str);
            } else {
                iKVStoreCreateInMemoryKVStore = null;
            }
            this.LIZ.put(str, iKVStoreCreateInMemoryKVStore);
        }
        return iKVStoreCreateInMemoryKVStore;
    }

    public final Object LIZJ(SearchSmartFeatureConfig searchSmartFeatureConfig, boolean z) {
        Object obj;
        boolean z2;
        IKVStore iKVStoreLIZLLL;
        JSONObject valueForKeys;
        Iterator<String> itKeys;
        LinkedHashMap<String, List<String>> config = searchSmartFeatureConfig.getConfig();
        if (config.isEmpty()) {
            return null;
        }
        int i = C841703Am.LIZ[searchSmartFeatureConfig.getFeatureType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, List<String>> entry : config.entrySet()) {
                            String key = entry.getKey();
                            if (key.length() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2 && (iKVStoreLIZLLL = LIZLLL(key)) != null) {
                                if (z) {
                                    valueForKeys = new JSONObject(iKVStoreLIZLLL.tryGetValuesForRequest(entry.getValue()));
                                } else {
                                    valueForKeys = iKVStoreLIZLLL.getValueForKeys(entry.getValue());
                                }
                                if (valueForKeys != null && (itKeys = valueForKeys.keys()) != null) {
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        jSONObject.put(next, valueForKeys.opt(next));
                                    }
                                }
                            }
                        }
                        Result.m1866constructorimpl(jSONObject);
                        obj = jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.fea.sea338", "gfeabiz2andkey1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(obj)) {
                        return obj;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(config);
                if (entryLIZIZ == null) {
                    return null;
                }
                String str = (String) entryLIZIZ.getKey();
                List<String> list = (List) entryLIZIZ.getValue();
                if (z) {
                    IKVStore iKVStoreLIZLLL2 = LIZLLL(str);
                    if (iKVStoreLIZLLL2 != null) {
                        return iKVStoreLIZLLL2.tryGetValuesForRequest(list);
                    }
                } else {
                    IKVStore iKVStoreLIZLLL3 = LIZLLL(str);
                    if (iKVStoreLIZLLL3 != null) {
                        return iKVStoreLIZLLL3.getValueForKeys(list);
                    }
                }
            }
        } else {
            Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(config);
            if (entryLIZIZ2 == null) {
                return null;
            }
            String str2 = (String) entryLIZIZ2.getKey();
            List<String> list2 = (List) entryLIZIZ2.getValue();
            if (z) {
                IKVStore iKVStoreLIZLLL4 = LIZLLL(str2);
                if (iKVStoreLIZLLL4 != null) {
                    return iKVStoreLIZLLL4.tryGetValuesForRequest(list2);
                }
            } else {
                IKVStore iKVStoreLIZLLL5 = LIZLLL(str2);
                if (iKVStoreLIZLLL5 != null) {
                    return iKVStoreLIZLLL5.getValueForKeys(list2);
                }
            }
        }
        return null;
    }
}
