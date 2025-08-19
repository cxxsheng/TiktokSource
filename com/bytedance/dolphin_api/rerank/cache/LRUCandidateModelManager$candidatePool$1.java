package com.bytedance.dolphin_api.rerank.cache;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [ORIGIN_MODEL] */
/* loaded from: classes12.dex */
public final class LRUCandidateModelManager$candidatePool$1<ORIGIN_MODEL> extends ThreadSafeLinkedHashMap<String, BaseRankModel<ORIGIN_MODEL>> {
    public LRUCandidateModelManager$candidatePool$1(int i) {
        super(i, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(BaseRankModel baseRankModel) {
        return super.containsValue((Object) baseRankModel);
    }

    public /* bridge */ BaseRankModel get(String str) {
        return (BaseRankModel) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof BaseRankModel) {
            return containsValue((BaseRankModel) obj);
        }
        return false;
    }

    @Override // com.bytedance.dolphin_api.rerank.cache.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ BaseRankModel<ORIGIN_MODEL> get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @Override // com.bytedance.dolphin_api.rerank.cache.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ BaseRankModel<ORIGIN_MODEL> remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, BaseRankModel<ORIGIN_MODEL>> entry) {
        if (size() > 30) {
            return true;
        }
        return false;
    }

    public /* bridge */ BaseRankModel remove(String str) {
        return (BaseRankModel) super.remove((Object) str);
    }

    public /* bridge */ BaseRankModel getOrDefault(String str, BaseRankModel baseRankModel) {
        return (BaseRankModel) super.getOrDefault((Object) str, (String) baseRankModel);
    }

    public /* bridge */ boolean remove(String str, BaseRankModel baseRankModel) {
        return super.remove((Object) str, (Object) baseRankModel);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (obj instanceof String) {
            return getOrDefault((String) obj, (BaseRankModel) obj2);
        }
        return obj2;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof BaseRankModel)) {
            return remove((String) obj, (BaseRankModel) obj2);
        }
        return false;
    }
}
