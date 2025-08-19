package com.ss.android.ugc.aweme.bullet.impl;

import X.C1224980hsD;
import X.C600502Fs;
import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.prefetch.LocalStorageService;
import com.bytedance.ies.bullet.service.prefetch.PrefetchService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.api.INativeStorage;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class LocalCacheHelper extends LocalStorageService.Base implements PrefetchService.LocalCacheProcessor {
    public static final LocalCacheHelper INSTANCE = new LocalCacheHelper();

    @Override // com.bytedance.ies.bullet.service.prefetch.PrefetchService.LocalCacheProcessor
    public JSONObject handleKey(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return getLocalInitProps(url);
    }

    public final JSONObject getLocalInitProps(String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject bridgeStorageItem = getBridgeStorageItem(url);
        JSONObject cacheForUrl = getCacheForUrl(url, true);
        if (bridgeStorageItem == null && cacheForUrl == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (bridgeStorageItem != null) {
            jSONObject.put("localInitData", bridgeStorageItem);
        }
        ExtKt.merge(jSONObject, cacheForUrl, true);
        return jSONObject;
    }

    public final JSONObject getBridgeStorageItem(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
        Object storageItem = iNativeStorageProviderNativeStorage.getStorageItem(url);
        if (storageItem instanceof String) {
            JSONObject jSONObject = new JSONObject((String) storageItem);
            Object objOpt = jSONObject.opt("expire_time");
            if ((objOpt instanceof Number) && ((Number) objOpt).longValue() <= System.currentTimeMillis()) {
                iNativeStorageProviderNativeStorage.removeStorageItem(url);
            } else {
                return jSONObject;
            }
        } else if (storageItem instanceof Map) {
            MapsKt__MapsKt.emptyMap().getClass();
            Map map = (Map) storageItem;
            if (map != null) {
                Object obj = map.get("expire_time");
                if (obj instanceof Number) {
                    if (((Number) obj).longValue() > System.currentTimeMillis()) {
                        return C600502Fs.LIZLLL(map);
                    }
                    iNativeStorageProviderNativeStorage.removeStorageItem(url);
                    return null;
                }
                return C600502Fs.LIZLLL(map);
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.prefetch.LocalStorageService.Base
    public JSONObject getCacheForUrl(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        return super.getCacheForUrl(url, z);
    }

    @Override // com.bytedance.ies.bullet.service.prefetch.LocalStorageService.Base
    public void setCacheForUrl(String url, JSONObject data, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(data, "data");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNull(uri);
        String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "surl");
        if (strSafeGetQueryParameter != null) {
            Uri uri2 = Uri.parse(strSafeGetQueryParameter);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            url = ExtKt.removeQuery(uri2);
        } else {
            String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "url");
            if (strSafeGetQueryParameter2 != null) {
                Uri uri3 = Uri.parse(strSafeGetQueryParameter2);
                Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                url = new C1224980hsD(uri3).LIZIZ();
            }
        }
        super.setCacheForUrl(url, data, z);
    }
}
