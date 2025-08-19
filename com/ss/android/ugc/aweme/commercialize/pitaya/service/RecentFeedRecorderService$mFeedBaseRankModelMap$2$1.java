package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C13FM;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class RecentFeedRecorderService$mFeedBaseRankModelMap$2$1 extends WriteThreadSafeLinkedHashMap<String, BaseRankModel<C13FM>> {
    public RecentFeedRecorderService$mFeedBaseRankModelMap$2$1(int i) {
        super(i);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(BaseRankModel<C13FM> baseRankModel) {
        return super.containsValue((Object) baseRankModel);
    }

    public /* bridge */ BaseRankModel<C13FM> get(String str) {
        return (BaseRankModel) super.get((Object) str);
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
        if (obj != null && !(obj instanceof BaseRankModel)) {
            return false;
        }
        return containsValue((BaseRankModel<C13FM>) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ BaseRankModel<C13FM> remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ BaseRankModel<C13FM> get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, ? extends BaseRankModel<C13FM>> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        if (size() > RecentFeedRecorderService.LJIILIIL) {
            return true;
        }
        return false;
    }

    public /* bridge */ BaseRankModel<C13FM> remove(String str) {
        return (BaseRankModel) super.remove((Object) str);
    }

    public /* bridge */ BaseRankModel<C13FM> getOrDefault(String str, BaseRankModel<C13FM> baseRankModel) {
        return (BaseRankModel) super.getOrDefault((Object) str, (String) baseRankModel);
    }

    public /* bridge */ boolean remove(String str, BaseRankModel<C13FM> baseRankModel) {
        return super.remove((Object) str, (Object) baseRankModel);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (BaseRankModel<C13FM>) obj2);
    }

    public final /* bridge */ BaseRankModel getOrDefault(Object obj, BaseRankModel baseRankModel) {
        if (!(obj instanceof String)) {
            return baseRankModel;
        }
        return getOrDefault((String) obj, (BaseRankModel<C13FM>) baseRankModel);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return false;
        }
        if (obj2 != null && !(obj2 instanceof BaseRankModel)) {
            return false;
        }
        return remove((String) obj, (BaseRankModel<C13FM>) obj2);
    }
}
