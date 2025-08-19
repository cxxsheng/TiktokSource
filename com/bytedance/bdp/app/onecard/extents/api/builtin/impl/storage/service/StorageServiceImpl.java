package com.bytedance.bdp.app.onecard.extents.api.builtin.impl.storage.service;

import X.C1C36;
import X.C1C3B;
import X.C1C3Y;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class StorageServiceImpl {
    public final C1C3B LIZ;
    public final SharedPreferences LIZIZ;

    public enum SetStorageResult {
        SUCCESS,
        FAIL,
        ITEM_LIMIT,
        TOTAL_LIMIT
    }

    public final long LIZJ() {
        long j;
        synchronized (this) {
            C1C3B c1c3b = this.LIZ;
            if (c1c3b.LIZ < 0) {
                SharedPreferences sp = this.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(sp, "sp");
                final Map<String, ?> all = sp.getAll();
                Intrinsics.checkExpressionValueIsNotNull(all, "sp.all");
                final Long[] lArr = {0L};
                LIZIZ(all.keySet(), new C1C3Y() { // from class: X.02UU
                    @Override // X.C1C3Y
                    public final void onKeyAccepted(String str) {
                        Object obj = all.get(str);
                        if (obj instanceof String) {
                            Long[] lArr2 = lArr;
                            long jLongValue = lArr2[0].longValue();
                            Intrinsics.checkExpressionValueIsNotNull(((String) obj).getBytes(Charsets.UTF_8), "(this as java.lang.String).getBytes(charset)");
                            lArr2[0] = Long.valueOf(jLongValue + r1.length);
                        }
                    }
                });
                c1c3b.LIZ = lArr[0].longValue();
            }
            j = this.LIZ.LIZ;
        }
        return j;
    }

    public final String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        this.LIZ.getClass();
        sb.append("");
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public StorageServiceImpl(C1C36 c1c36) {
        this.LIZ = (C1C3B) c1c36.LIZIZ(C1C3B.class);
        this.LIZIZ = ((BdpKVStorageService) BdpManager.getInst().getService(BdpKVStorageService.class)).getKVStorage(c1c36.LIZ().getApplicationContext(), "bdlynx_storage");
    }

    public static void LIZIZ(Set set, C1C3Y c1c3y) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                BdpLogger.e("StorageServiceImpl", "Key is null");
            } else if (!StringsKt__StringsJVMKt.endsWith$default(str, "__type__", false, 2, null)) {
                c1c3y.onKeyAccepted(str);
            }
        }
    }
}
