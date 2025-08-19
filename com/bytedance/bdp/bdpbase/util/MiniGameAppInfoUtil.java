package com.bytedance.bdp.bdpbase.util;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public class MiniGameAppInfoUtil {
    public static MiniGameAppInfoUtil LIZJ;
    public String LIZ;
    public SchemaInfo LIZIZ;

    public static MiniGameAppInfoUtil getInstance() {
        if (LIZJ == null) {
            synchronized (MiniGameAppInfoUtil.class) {
                if (LIZJ == null) {
                    LIZJ = new MiniGameAppInfoUtil();
                }
            }
        }
        return LIZJ;
    }

    public String getAppId() {
        String str = this.LIZ;
        if (str == null) {
            if (this.LIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appId is:");
                sb.append(this.LIZIZ.getAppId());
                AppBrandLogger.i("MiniGameAppInfoUtil", StringBuilderCache.release(sb));
                return this.LIZIZ.getAppId();
            }
            return "";
        }
        return str;
    }

    public void setSchemaInfo(SchemaInfo schemaInfo) {
        this.LIZIZ = schemaInfo;
    }

    public void setAppId(String str) {
        if (str == null) {
            AppBrandLogger.e("MiniGameAppInfoUtil", "appId is null");
        } else {
            this.LIZ = str;
        }
    }
}
