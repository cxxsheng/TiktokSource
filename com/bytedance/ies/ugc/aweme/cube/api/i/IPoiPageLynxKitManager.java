package com.bytedance.ies.ugc.aweme.cube.api.i;

import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "to be deleted, do not use this interface")
/* loaded from: classes26.dex */
public interface IPoiPageLynxKitManager {
    void addAllLynxKitDelegate(Map<String, IPoiLynxKitDelegate> map);

    void addLynxKitDelegate(String str, IPoiLynxKitDelegate iPoiLynxKitDelegate);

    Map<String, IPoiLynxKitDelegate> getAllLynxKitDelegate();

    Map<String, List<IPoiLynxKitDelegate>> getEventMap();

    IPoiLynxKitDelegate getLynxKitDelegate(String str);

    HashMap<String, IPoiLynxKitDelegate> getLynxKitDelegateMap();

    Map<String, Object> getStorageMap();

    Object readData(String str);

    void registerDestroyListener(IPoiLynxKitLifecycleListener iPoiLynxKitLifecycleListener);

    void registerEvent(String str, IPoiLynxKitDelegate iPoiLynxKitDelegate);

    void release();

    void removeLynxKitDelegate(String str);

    void sendEvent(String str, JSONObject jSONObject);

    void setEventMap(Map<String, List<IPoiLynxKitDelegate>> map);

    void setLynxKitDelegateMap(HashMap<String, IPoiLynxKitDelegate> map);

    void setStorageMap(Map<String, Object> map);

    void storeAllData(Map<String, Object> map);

    void storeData(String str, Object obj);

    void unregisterEvent(String str, IPoiLynxKitDelegate iPoiLynxKitDelegate);

    public static final class DefaultImpls {
        public static Map<String, IPoiLynxKitDelegate> getAllLynxKitDelegate(IPoiPageLynxKitManager iPoiPageLynxKitManager) {
            return iPoiPageLynxKitManager.getLynxKitDelegateMap();
        }

        public static void addAllLynxKitDelegate(IPoiPageLynxKitManager iPoiPageLynxKitManager, Map<String, IPoiLynxKitDelegate> delegates) {
            Intrinsics.checkNotNullParameter(delegates, "delegates");
            HashMap<String, IPoiLynxKitDelegate> lynxKitDelegateMap = iPoiPageLynxKitManager.getLynxKitDelegateMap();
            if (lynxKitDelegateMap != null) {
                lynxKitDelegateMap.putAll(delegates);
            }
        }

        public static void removeLynxKitDelegate(IPoiPageLynxKitManager iPoiPageLynxKitManager, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            HashMap<String, IPoiLynxKitDelegate> lynxKitDelegateMap = iPoiPageLynxKitManager.getLynxKitDelegateMap();
            if (lynxKitDelegateMap != null) {
                lynxKitDelegateMap.remove(id);
            }
        }

        public static void storeAllData(IPoiPageLynxKitManager iPoiPageLynxKitManager, Map<String, Object> dataMap) {
            Intrinsics.checkNotNullParameter(dataMap, "dataMap");
            Map<String, Object> storageMap = iPoiPageLynxKitManager.getStorageMap();
            if (storageMap != null) {
                storageMap.putAll(dataMap);
            }
        }

        public static IPoiLynxKitDelegate getLynxKitDelegate(IPoiPageLynxKitManager iPoiPageLynxKitManager, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            HashMap<String, IPoiLynxKitDelegate> lynxKitDelegateMap = iPoiPageLynxKitManager.getLynxKitDelegateMap();
            if (lynxKitDelegateMap != null) {
                return lynxKitDelegateMap.get(id);
            }
            return null;
        }

        public static Object readData(IPoiPageLynxKitManager iPoiPageLynxKitManager, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Map<String, Object> storageMap = iPoiPageLynxKitManager.getStorageMap();
            if (storageMap != null) {
                return storageMap.get(key);
            }
            return null;
        }

        public static void registerDestroyListener(final IPoiPageLynxKitManager iPoiPageLynxKitManager, final IPoiLynxKitLifecycleListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            HashMap<String, IPoiLynxKitDelegate> lynxKitDelegateMap = iPoiPageLynxKitManager.getLynxKitDelegateMap();
            if (lynxKitDelegateMap != null) {
                for (final Map.Entry<String, IPoiLynxKitDelegate> entry : lynxKitDelegateMap.entrySet()) {
                    entry.getValue().addLynxViewClient(new IPoiLynxViewClient.Base() { // from class: com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager$registerDestroyListener$1$1
                        @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient.Base, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
                        public void onDestroy() {
                            HashMap<String, IPoiLynxKitDelegate> lynxKitDelegateMap2 = iPoiPageLynxKitManager.getLynxKitDelegateMap();
                            if (lynxKitDelegateMap2 != null) {
                                lynxKitDelegateMap2.remove(entry.getKey());
                            }
                            Map<String, List<IPoiLynxKitDelegate>> eventMap = iPoiPageLynxKitManager.getEventMap();
                            if (eventMap != null) {
                                Map.Entry<String, IPoiLynxKitDelegate> entry2 = entry;
                                Iterator<Map.Entry<String, List<IPoiLynxKitDelegate>>> it = eventMap.entrySet().iterator();
                                while (it.hasNext()) {
                                    it.next().getValue().remove(entry2.getValue());
                                }
                            }
                            listener.onDestroy(entry.getValue());
                        }
                    });
                }
            }
        }

        public static void addLynxKitDelegate(IPoiPageLynxKitManager iPoiPageLynxKitManager, String id, IPoiLynxKitDelegate delegate) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            HashMap<String, IPoiLynxKitDelegate> lynxKitDelegateMap = iPoiPageLynxKitManager.getLynxKitDelegateMap();
            if (lynxKitDelegateMap != null) {
                lynxKitDelegateMap.put(id, delegate);
            }
        }

        public static void storeData(IPoiPageLynxKitManager iPoiPageLynxKitManager, String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Map<String, Object> storageMap = iPoiPageLynxKitManager.getStorageMap();
            if (storageMap != null) {
                storageMap.put(key, value);
            }
        }

        public static void unregisterEvent(IPoiPageLynxKitManager iPoiPageLynxKitManager, String eventName, IPoiLynxKitDelegate lynxDelegate) {
            List<IPoiLynxKitDelegate> list;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(lynxDelegate, "lynxDelegate");
            Map<String, List<IPoiLynxKitDelegate>> eventMap = iPoiPageLynxKitManager.getEventMap();
            if (eventMap != null && (list = eventMap.get(eventName)) != null) {
                list.remove(lynxDelegate);
            }
        }

        public static void registerEvent(IPoiPageLynxKitManager iPoiPageLynxKitManager, String eventName, IPoiLynxKitDelegate lynxDelegate) {
            List<IPoiLynxKitDelegate> list;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(lynxDelegate, "lynxDelegate");
            Map<String, List<IPoiLynxKitDelegate>> eventMap = iPoiPageLynxKitManager.getEventMap();
            if (eventMap != null && (list = eventMap.get(eventName)) != null) {
                list.add(lynxDelegate);
                return;
            }
            List<IPoiLynxKitDelegate> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(lynxDelegate);
            Map<String, List<IPoiLynxKitDelegate>> eventMap2 = iPoiPageLynxKitManager.getEventMap();
            if (eventMap2 == null) {
                return;
            }
            eventMap2.put(eventName, listMutableListOf);
        }

        public static void sendEvent(IPoiPageLynxKitManager iPoiPageLynxKitManager, String eventName, JSONObject jSONObject) {
            List<IPoiLynxKitDelegate> list;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Map<String, List<IPoiLynxKitDelegate>> eventMap = iPoiPageLynxKitManager.getEventMap();
            if (eventMap != null && (list = eventMap.get(eventName)) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((IPoiLynxKitDelegate) it.next()).sendEvent(eventName, jSONObject);
                }
            }
        }
    }
}
