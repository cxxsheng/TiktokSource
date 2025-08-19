package com.ss.android.ugc.aweme.feed.desc.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public final class SearchEntityTextExtraRepo {
    public static final SearchEntityTextExtraRepo$sceneMap$1 LIZ = new SearchEntityTextExtraRepo$sceneMap$1();

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Object] */
    @JvmStatic
    public static final void LIZ(final Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        SearchEntityTextExtraRepo$sceneMap$1 searchEntityTextExtraRepo$sceneMap$1 = LIZ;
        ?? r0 = searchEntityTextExtraRepo$sceneMap$1.get((Object) str);
        objectRef.element = r0;
        if (r0 == 0) {
            searchEntityTextExtraRepo$sceneMap$1.put(str, new LinkedHashMap<String, List<? extends TextExtraStruct>>() { // from class: com.ss.android.ugc.aweme.feed.desc.utils.SearchEntityTextExtraRepo$cacheMap$1
                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ Set<Map.Entry<String, List<TextExtraStruct>>> entrySet() {
                    return getEntries();
                }

                public /* bridge */ Set<Map.Entry<String, List<TextExtraStruct>>> getEntries() {
                    return super.entrySet();
                }

                public /* bridge */ Set<String> getKeys() {
                    return super.keySet();
                }

                public /* bridge */ int getSize() {
                    return super.size();
                }

                public /* bridge */ Collection<List<TextExtraStruct>> getValues() {
                    return super.values();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ Set<String> keySet() {
                    return getKeys();
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ int size() {
                    return getSize();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ Collection<List<TextExtraStruct>> values() {
                    return getValues();
                }

                public /* bridge */ boolean containsKey(String str2) {
                    return super.containsKey((Object) str2);
                }

                public /* bridge */ boolean containsValue(List<? extends TextExtraStruct> list) {
                    return super.containsValue((Object) list);
                }

                public /* bridge */ List<TextExtraStruct> get(String str2) {
                    return (List) super.get((Object) str2);
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ boolean containsKey(Object obj) {
                    if (!(obj instanceof String)) {
                        return false;
                    }
                    return containsKey((String) obj);
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ boolean containsValue(Object obj) {
                    if (!(obj instanceof List)) {
                        return false;
                    }
                    return containsValue((List<? extends TextExtraStruct>) obj);
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ List<TextExtraStruct> get(Object obj) {
                    if (!(obj instanceof String)) {
                        return null;
                    }
                    return get((String) obj);
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ List<TextExtraStruct> remove(Object obj) {
                    if (!(obj instanceof String)) {
                        return null;
                    }
                    return remove((String) obj);
                }

                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry<String, List<? extends TextExtraStruct>> entry) {
                    if (size() > 16) {
                        return true;
                    }
                    return false;
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ /* synthetic */ Object get(Object obj) {
                    if (!(obj instanceof String)) {
                        return null;
                    }
                    return get((String) obj);
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                    if (!(obj instanceof String)) {
                        return null;
                    }
                    return remove((String) obj);
                }

                public /* bridge */ List<TextExtraStruct> remove(String str2) {
                    return (List) super.remove((Object) str2);
                }

                public /* bridge */ List<TextExtraStruct> getOrDefault(String str2, List<? extends TextExtraStruct> list) {
                    return (List) super.getOrDefault((Object) str2, (String) list);
                }

                public /* bridge */ boolean remove(String str2, List<? extends TextExtraStruct> list) {
                    return super.remove((Object) str2, (Object) list);
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
                public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                    if (!(obj instanceof String)) {
                        return obj2;
                    }
                    return getOrDefault((String) obj, (List<? extends TextExtraStruct>) obj2);
                }

                public final /* bridge */ List getOrDefault(Object obj, List list) {
                    if (!(obj instanceof String)) {
                        return list;
                    }
                    return getOrDefault((String) obj, (List<? extends TextExtraStruct>) list);
                }

                @Override // java.util.HashMap, java.util.Map
                public final /* bridge */ boolean remove(Object obj, Object obj2) {
                    if (!(obj instanceof String) || !(obj2 instanceof List)) {
                        return false;
                    }
                    return remove((String) obj, (List<? extends TextExtraStruct>) obj2);
                }
            });
            objectRef.element = searchEntityTextExtraRepo$sceneMap$1.get((Object) str);
        }
        Map map = (Map) objectRef.element;
        if (map != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            List<TextExtraStruct> list = (List) map.get(aid);
            if (list != null) {
                try {
                    List<TextExtraStruct> textExtra = aweme.getTextExtra();
                    if (textExtra != null && (!(textExtra instanceof Collection) || !textExtra.isEmpty())) {
                        Iterator<T> it = textExtra.iterator();
                        while (it.hasNext()) {
                            if (((TextExtraStruct) it.next()).getType() == 5) {
                                return;
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.des2.ut.sea245", "tra2seaent4teext6ifnee1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (aweme.getTextExtra() != null) {
                    List<TextExtraStruct> textExtra2 = aweme.getTextExtra();
                    if (textExtra2 != null) {
                        textExtra2.addAll(list);
                        return;
                    }
                    return;
                }
                aweme.setTextExtra(list);
                return;
            }
        }
        final List<TextExtraStruct> textExtra3 = aweme.getTextExtra();
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.01cS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                Map<String, List<TextExtraStruct>> map2;
                List<TextExtraStruct> list2 = textExtra3;
                Ref.ObjectRef<Map<String, List<TextExtraStruct>>> objectRef2 = objectRef;
                Aweme aweme2 = aweme;
                if (list2 != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list2) {
                            TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                            if (textExtraStruct != null && textExtraStruct.getType() == 5) {
                                arrayList.add(obj);
                            }
                        }
                        if ((!arrayList.isEmpty()) && (map2 = objectRef2.element) != null) {
                            String aid2 = aweme2.getAid();
                            if (aid2 == null) {
                                aid2 = "";
                            }
                            map2.put(aid2, arrayList);
                        }
                        unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.des2.ut.SearchEntityTextExtraRepo$transformSearchEntityTextExtrasIfNeeded$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        return;
                    }
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            }
        });
    }
}
