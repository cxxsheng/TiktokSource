package com.ss.android.ugc.aweme.feed.model;

import X.C20437814rN;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.ugc.aweme.GeneralLabelStruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class AwemeRelationLabelCache {
    public static final Map<String, GeneralLabelStruct> GENERAL_LABEL_CACHE;
    public static final Map<String, RelationDynamicLabel> RELATION_LABEL_CACHE;
    public static boolean hasClearedFromOnDes;

    static {
        if (LIZIZ()) {
            AwemeRelationLabelCacheAccountCb awemeRelationLabelCacheAccountCb = AwemeRelationLabelCacheAccountCb.INSTANCE;
            awemeRelationLabelCacheAccountCb.getClass();
            C20437814rN.LIZ().LIZ(awemeRelationLabelCacheAccountCb);
        }
        RELATION_LABEL_CACHE = new ConcurrentHashMap();
        GENERAL_LABEL_CACHE = new ConcurrentHashMap();
    }

    public static boolean LIZIZ() {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Label_cache service = ");
        sb.append(iIMServiceCreateIIMServicebyMonsterPlugin);
        IMLog.i(StringBuilderCache.release(sb));
        if (iIMServiceCreateIIMServicebyMonsterPlugin == null) {
            return false;
        }
        return iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService().LLIILII();
    }

    public static void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear from = ");
        sb.append(i);
        IMLog.i("Label_cache", StringBuilderCache.release(sb));
        RELATION_LABEL_CACHE.clear();
        GENERAL_LABEL_CACHE.clear();
        if (LIZIZ() && i == 0) {
            hasClearedFromOnDes = true;
        }
    }

    public static GeneralLabelStruct LIZJ(int i, Aweme aweme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get general cache aid = ");
        sb.append(aweme.getAid());
        sb.append(i);
        IMLog.i("Label_cache", StringBuilderCache.release(sb));
        Map<String, GeneralLabelStruct> map = GENERAL_LABEL_CACHE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(aweme.getAid());
        sb2.append(i);
        return map.get(StringBuilderCache.release(sb2));
    }

    public static RelationDynamicLabel LIZLLL(int i, Aweme aweme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get rel cache aid = ");
        sb.append(aweme.getAid());
        sb.append(i);
        IMLog.i("Label_cache", StringBuilderCache.release(sb));
        Map<String, RelationDynamicLabel> map = RELATION_LABEL_CACHE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(aweme.getAid());
        sb2.append(i);
        return map.get(StringBuilderCache.release(sb2));
    }

    public static void LJ(int i, Aweme aweme) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("put cache aid = ");
            sb.append(aweme.getAid());
            sb.append(i);
            IMLog.i("Label_cache", StringBuilderCache.release(sb));
            if (aweme.getRelationLabel() != null) {
                Map<String, RelationDynamicLabel> map = RELATION_LABEL_CACHE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(aweme.getAid());
                sb2.append(i);
                map.put(StringBuilderCache.release(sb2), aweme.getRelationLabel());
            }
            if (aweme.generalLabel != null) {
                Map<String, GeneralLabelStruct> map2 = GENERAL_LABEL_CACHE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(aweme.getAid());
                sb3.append(i);
                map2.put(StringBuilderCache.release(sb3), aweme.generalLabel);
            }
        }
    }
}
