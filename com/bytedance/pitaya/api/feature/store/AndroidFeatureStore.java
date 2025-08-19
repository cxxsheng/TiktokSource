package com.bytedance.pitaya.api.feature.store;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYNormalCallback;
import com.bytedance.pitaya.api.PitayaProxy;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AndroidFeatureStore implements IFeatureStore {
    public IFeatureStore innerFeatureStore;
    public final String TAG = "AndroidFeatureStore";
    public final ConcurrentHashMap<String, PTYFeatureProducer> producers = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, PTYModelInstance> dumpFeature = new ConcurrentHashMap<>();

    public final IFeatureStore getInnerFeatureStore() {
        return this.innerFeatureStore;
    }

    public final ConcurrentHashMap<String, PTYFeatureProducer> getProducers$pitayacore_release() {
        return this.producers;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public List<String> getRegisteredProducer() {
        Enumeration<String> enumerationKeys = this.producers.keys();
        Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
        ArrayList list = Collections.list(enumerationKeys);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        return list;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean unregisterFeatureGroup(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null) {
            return iFeatureStore.unregisterFeatureGroup(groupName);
        }
        return false;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean unregisterFeatureProducer(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null) {
            return iFeatureStore.unregisterFeatureProducer(groupName);
        }
        return false;
    }

    public final void setInnerFeatureStore(IFeatureStore iFeatureStore) {
        if (iFeatureStore != null && this.innerFeatureStore == null) {
            synchronized (this) {
                if (this.innerFeatureStore == null) {
                    this.innerFeatureStore = iFeatureStore;
                    IFeatureStore featureStore = PTYFeatureStoreInstance.INSTANCE.getFeatureStore();
                    Intrinsics.checkNotNull(featureStore, "null cannot be cast to non-null type com.bytedance.pitaya.api.feature.store.AndroidFeatureStore");
                    Iterator<Map.Entry<String, PTYFeatureProducer>> it = ((AndroidFeatureStore) featureStore).producers.entrySet().iterator();
                    while (it.hasNext()) {
                        iFeatureStore.registerFeatureProducer(it.next().getValue(), new PTYNormalCallback() { // from class: com.bytedance.pitaya.api.feature.store.AndroidFeatureStore$innerFeatureStore$1$1
                            @Override // com.bytedance.pitaya.api.PTYNormalCallback
                            public void onResult(boolean z, PTYError pTYError) {
                            }
                        });
                    }
                    PTYFeatureStoreInstance.INSTANCE.notifyAllListener$pitayacore_release(iFeatureStore);
                }
            }
        }
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean endSession(String featureName, String groupName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null) {
            return iFeatureStore.endSession(featureName, groupName);
        }
        return false;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public PTYModelInstance getModelInstance(String instanceId, boolean z) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        if (z) {
            return this.dumpFeature.remove(instanceId);
        }
        return this.dumpFeature.get(instanceId);
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean startSession(String featureName, String groupName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null) {
            return iFeatureStore.startSession(featureName, groupName);
        }
        return false;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public void registerFeatureGroup(PTYFeatureGroup featureGroup, PTYNormalCallback callback) {
        Intrinsics.checkNotNullParameter(featureGroup, "featureGroup");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore == null) {
            int code = PTYErrorCode.PITAYA_IMPL_NOT_READY.getCode();
            callback.onResult(false, new PTYError("FeatureStore", code, code, "Pitaya SDK not init", null));
        } else {
            iFeatureStore.registerFeatureGroup(featureGroup, callback);
        }
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public void registerFeatureProducer(PTYFeatureProducer featureProducer, PTYNormalCallback callback) {
        List<String> registeredProducer;
        Intrinsics.checkNotNullParameter(featureProducer, "featureProducer");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String groupName = featureProducer.getGroupName();
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null && (registeredProducer = iFeatureStore.getRegisteredProducer()) != null && registeredProducer.contains(groupName)) {
            int code = PTYErrorCode.INVALID_DATA.getCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(groupName);
            sb.append(" Producer has already been registered");
            callback.onResult(false, new PTYError("FeatureStore", code, code, StringBuilderCache.release(sb), null));
            return;
        }
        synchronized (PTYFeatureStoreInstance.INSTANCE) {
            this.producers.put(groupName, featureProducer);
            IFeatureStore iFeatureStore2 = this.innerFeatureStore;
            if (iFeatureStore2 != null) {
                iFeatureStore2.registerFeatureProducer(featureProducer, callback);
            } else {
                callback.onResult(true, null);
            }
        }
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public PTYModelInstance getGroupFeature(List<PTYFeatureGroupQuery> query, boolean z) throws JSONException {
        IFeatureStore iFeatureStore;
        PTYModelInstance groupFeature;
        JSONObject features;
        Intrinsics.checkNotNullParameter(query, "query");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        PTYModelInstance pTYModelInstance = new PTYModelInstance(string, "{}");
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        List<String> registeredProducer = getRegisteredProducer();
        for (PTYFeatureGroupQuery pTYFeatureGroupQuery : query) {
            if (!registeredProducer.contains(pTYFeatureGroupQuery.getGroupName())) {
                arrayList.add(pTYFeatureGroupQuery);
            } else {
                PTYFeatureProducer pTYFeatureProducer = this.producers.get(pTYFeatureGroupQuery.getGroupName());
                if (pTYFeatureProducer != null) {
                    for (PTYFeatureQuery pTYFeatureQuery : pTYFeatureGroupQuery.getQueries()) {
                        if (pTYFeatureQuery.getQueryType() == 200) {
                            JSONObject jSONObject2 = null;
                            if (pTYFeatureQuery.getExtParams() != null) {
                                try {
                                    jSONObject2 = new JSONObject(pTYFeatureQuery.getExtParams());
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.pit.api.fea.sto.and4", "ggrfea", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            switch (pTYFeatureQuery.getReturnType()) {
                                case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                                    jSONObject.put(pTYFeatureQuery.getReturnFeatureName(), Float.valueOf(pTYFeatureProducer.getNumericFeature(pTYFeatureQuery.getFeatureName(), jSONObject2)));
                                    break;
                                case 201:
                                    jSONObject.put(pTYFeatureQuery.getReturnFeatureName(), pTYFeatureProducer.getStringFeature(pTYFeatureQuery.getFeatureName(), jSONObject2));
                                    break;
                                case 202:
                                    jSONObject.put(pTYFeatureQuery.getReturnFeatureName(), pTYFeatureProducer.getDictFeature(pTYFeatureQuery.getFeatureName(), jSONObject2));
                                    break;
                                case 203:
                                    jSONObject.put(pTYFeatureQuery.getReturnFeatureName(), pTYFeatureProducer.getSeqFeature(pTYFeatureQuery.getFeatureName(), jSONObject2));
                                    break;
                            }
                        }
                    }
                }
            }
        }
        if ((!arrayList.isEmpty()) && (iFeatureStore = this.innerFeatureStore) != null && (groupFeature = iFeatureStore.getGroupFeature(arrayList, false)) != null && (features = groupFeature.getFeatures()) != null) {
            Iterator<String> itKeys = features.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, features.get(next));
            }
        }
        pTYModelInstance.updateFeatures$pitayacore_release(jSONObject);
        if (z) {
            this.dumpFeature.put(pTYModelInstance.getInstanceID(), pTYModelInstance);
        }
        return pTYModelInstance;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean addFeature(String name, float f, String group) {
        IFeatureStore iFeatureStore;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(group, "group");
        if ((this.innerFeatureStore == null && PitayaProxy.isFeatureStoreProxyEnabled()) || (iFeatureStore = this.innerFeatureStore) == null) {
            return false;
        }
        return iFeatureStore.addFeature(name, f, group);
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public String registerCppCallback(String groupName, String featureName, PTYFeatureChangeCallback callback) {
        String strRegisterCppCallback;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore == null || (strRegisterCppCallback = iFeatureStore.registerCppCallback(groupName, featureName, callback)) == null) {
            return "";
        }
        return strRegisterCppCallback;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public String registerPyCallback(String groupName, String featureName, String business) {
        String strRegisterPyCallback;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(business, "business");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore == null || (strRegisterPyCallback = iFeatureStore.registerPyCallback(groupName, featureName, business)) == null) {
            return "";
        }
        return strRegisterPyCallback;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public void unregisterCppCallback(String groupName, String featureName, String id) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(id, "id");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null) {
            iFeatureStore.unregisterCppCallback(groupName, featureName, id);
        }
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public void unregisterPyCallback(String groupName, String featureName, String id) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(id, "id");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null) {
            iFeatureStore.unregisterPyCallback(groupName, featureName, id);
        }
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean addFeature(String name, JSONObject value, String group) {
        IFeatureStore iFeatureStore;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(group, "group");
        if ((this.innerFeatureStore == null && PitayaProxy.isFeatureStoreProxyEnabled()) || (iFeatureStore = this.innerFeatureStore) == null) {
            return false;
        }
        return iFeatureStore.addFeature(name, value, group);
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean addFeature(String name, String value, String group) {
        IFeatureStore iFeatureStore;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(group, "group");
        if ((this.innerFeatureStore == null && PitayaProxy.isFeatureStoreProxyEnabled()) || (iFeatureStore = this.innerFeatureStore) == null) {
            return false;
        }
        return iFeatureStore.addFeature(name, value, group);
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public boolean upload(PTYModelInstance modelInstance, float f, String business, int i, String tag) {
        Intrinsics.checkNotNullParameter(modelInstance, "modelInstance");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(tag, "tag");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore != null) {
            return iFeatureStore.upload(modelInstance, f, business, i, tag);
        }
        return false;
    }

    @Override // com.bytedance.pitaya.api.feature.store.IFeatureStore
    public void getFeature(String featureName, String groupName, int i, int i2, int i3, PTYFeatureCallback callback) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IFeatureStore iFeatureStore = this.innerFeatureStore;
        if (iFeatureStore == null) {
            int code = PTYErrorCode.PITAYA_IMPL_NOT_READY.getCode();
            callback.onResult(false, new PTYError("FeatureStore", code, code, "Pitaya SDK not init", null), "");
        } else {
            iFeatureStore.getFeature(featureName, groupName, i, i2, i3, callback);
        }
    }
}
