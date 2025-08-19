package com.bytedance.ies.bullet.pool;

import X.C1532990pt0;
import X.C1533020pt3;
import android.net.Uri;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.Event;
import com.bytedance.ies.bullet.service.base.IEventObserver;
import com.bytedance.ies.bullet.service.base.IPreRenderConfig;
import com.bytedance.ies.bullet.service.base.IUniqueSchemaConverter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PreRenderConfig implements IPreRenderConfig {
    public static final C1533020pt3 LIZIZ = new IUniqueSchemaConverter() { // from class: X.0pt3
        @Override // com.bytedance.ies.bullet.service.base.IUniqueSchemaConverter
        public final Uri convert(Uri schema) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            return schema;
        }
    };
    public static final C1532990pt0 LIZJ = new IEventObserver() { // from class: X.0pt0
        @Override // com.bytedance.ies.bullet.service.base.IEventObserver
        public final void onClearAll(JSONObject extraInfo) {
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        }

        @Override // com.bytedance.ies.bullet.service.base.IEventObserver
        public final void onItemFetch(Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        @Override // com.bytedance.ies.bullet.service.base.IEventObserver
        public final void onItemPut(Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        @Override // com.bytedance.ies.bullet.service.base.IEventObserver
        public final void onItemRemove(Event event, JSONObject extraInfo) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        }

        @Override // com.bytedance.ies.bullet.service.base.IEventObserver
        public final void onItemRemove(boolean z, String str, CacheItem cacheItem, CacheItem cacheItem2) {
        }
    };
    public final Builder LIZ;

    public static final class Builder {
        public final int LIZ = 3;
        public final int LIZIZ = 3;
        public final C1533020pt3 LIZJ = PreRenderConfig.LIZIZ;
        public final C1532990pt0 LIZLLL = PreRenderConfig.LIZJ;

        public final PreRenderConfig build() {
            return new PreRenderConfig(this);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderConfig
    public final IEventObserver getEventObserver() {
        return this.LIZ.LIZLLL;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderConfig
    public final int getPreRenderPoolSize() {
        return this.LIZ.LIZ;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderConfig
    public final int getReUsePoolSize() {
        return this.LIZ.LIZIZ;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreRenderConfig
    public final IUniqueSchemaConverter getUniqueSchemaConverter() {
        return this.LIZ.LIZJ;
    }

    public PreRenderConfig(Builder builder) {
        this.LIZ = builder;
    }
}
