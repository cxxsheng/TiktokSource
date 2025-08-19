package com.ss.android.ugc.aweme.legoimpl.task;

import android.content.Context;
import com.ss.android.ugc.aweme.experiment.PresetEffectStorageConfigM;
import com.ss.android.ugc.aweme.experiment.PresetModelStorageConfigM;
import com.ss.android.ugc.aweme.experiment.PresetTemplateStorageConfigM;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import java.text.SimpleDateFormat;
import kotlin.Lazy;

/* loaded from: classes47.dex */
public class CleanPresetTask extends AVLegoTask {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static volatile boolean b = false;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public void run(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    public static void LIZ(Context context) {
        CKCacheManager cKCacheManagerLIZ = CKCacheManager.LJII.LIZ(context);
        if (cKCacheManagerLIZ == null) {
            return;
        }
        cKCacheManagerLIZ.LIZLLL("dav", true);
        CacheType cacheType = CacheType.Zip;
        Lazy lazy = PresetTemplateStorageConfigM.LIZ;
        cKCacheManagerLIZ.deleteUnusedCache(cacheType, ((Number) PresetTemplateStorageConfigM.LIZ.getValue()).intValue() * 86400000);
        CacheType cacheType2 = CacheType.Effect;
        Lazy lazy2 = PresetEffectStorageConfigM.LIZ;
        cKCacheManagerLIZ.deleteUnusedCache(cacheType2, ((Number) PresetEffectStorageConfigM.LIZ.getValue()).intValue() * 86400000);
        CacheType cacheType3 = CacheType.Algorithm;
        Lazy lazy3 = PresetModelStorageConfigM.LIZ;
        cKCacheManagerLIZ.deleteUnusedCache(cacheType3, ((Number) PresetModelStorageConfigM.LIZ.getValue()).intValue() * 86400000);
        cKCacheManagerLIZ.LIZLLL("dav", false);
    }
}
