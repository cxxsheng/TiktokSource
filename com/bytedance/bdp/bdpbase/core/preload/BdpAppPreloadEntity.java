package com.bytedance.bdp.bdpbase.core.preload;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class BdpAppPreloadEntity {
    public int mDownloadPriority;
    public int mOriginDownloadPriority;
    public final SchemaInfo mSchemaInfo;

    public static boolean compareDownloadPriority(int i, int i2) {
        return i > i2;
    }

    public void downgradePriority() {
        this.mDownloadPriority = 0;
    }

    public int getDownloadPriority() {
        return this.mDownloadPriority;
    }

    public int getOriginDownloadPriority() {
        return this.mOriginDownloadPriority;
    }

    public SchemaInfo getSchemaInfo() {
        return this.mSchemaInfo;
    }

    public String getAppId() {
        return this.mSchemaInfo.getAppId();
    }

    public int getAppType() {
        return this.mSchemaInfo.getTechType();
    }

    public boolean downgraded() {
        int i = this.mDownloadPriority;
        if (i == 0 && i != this.mOriginDownloadPriority) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mSchema: ");
        sb.append(this.mSchemaInfo);
        sb.append(" mDownloadPriority: ");
        sb.append(this.mDownloadPriority);
        sb.append(" mOriginDownloadPriority: ");
        sb.append(this.mOriginDownloadPriority);
        return StringBuilderCache.release(sb);
    }

    public BdpAppPreloadEntity(BdpAppPreloadEntity bdpAppPreloadEntity) {
        int i = bdpAppPreloadEntity.mOriginDownloadPriority;
        this.mOriginDownloadPriority = i;
        this.mDownloadPriority = i;
        this.mSchemaInfo = bdpAppPreloadEntity.mSchemaInfo;
    }

    public BdpAppPreloadEntity(SchemaInfo schemaInfo, int i) {
        this.mSchemaInfo = schemaInfo;
        this.mOriginDownloadPriority = i;
        this.mDownloadPriority = i;
    }

    public BdpAppPreloadEntity(String str, int i) {
        this.mSchemaInfo = SchemaInfo.parse(str);
        this.mOriginDownloadPriority = i;
        this.mDownloadPriority = i;
    }
}
