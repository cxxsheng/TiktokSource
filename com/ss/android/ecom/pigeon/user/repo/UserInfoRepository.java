package com.ss.android.ecom.pigeon.user.repo;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.jakewharton.disklrucache.DiskLruCache;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.cache.MemDiskCache;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.user.dto.ShopInfo;
import com.ss.android.ecom.pigeon.user.http.UserApiCenter;
import com.ss.android.ecom.pigeon.user.repo.UserInfoRepository;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class UserInfoRepository implements Closeable {
    public final File a;
    public final CoroutineScope b;
    public final long c;
    public final UserApiCenter d;
    public final Lazy e;
    public final boolean useCache;

    public final void LIZ() {
        if (this.useCache) {
            getShopInfoCache().invalidate();
        }
    }

    public final MemDiskCache<ShopInfo> getShopInfoCache() {
        return (MemDiskCache) this.e.getValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.useCache) {
            MemDiskCache<ShopInfo> shopInfoCache = getShopInfoCache();
            synchronized (shopInfoCache) {
                shopInfoCache.LIZIZ().clear();
                DiskLruCache diskLruCache = shopInfoCache.LJFF;
                if (diskLruCache != null) {
                    diskLruCache.close();
                }
                shopInfoCache.LJFF = null;
            }
        }
    }

    public final void LJ(List<Pair<String, ShopInfo>> list) {
        if (!this.useCache) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.b, PigeonDispatchers.INSTANCE.getIo(), null, new UserInfoRepository$writeShopInfoCacheBatch$1(list, this, null), 2, null);
    }

    public static String LIZJ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append('_');
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public static ShopInfo LIZIZ(String str, String str2, JSONObject jSONObject) {
        ShopInfo shopInfo = new ShopInfo();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        shopInfo.LIZ = str;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        shopInfo.LIZIZ = str2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        String strOptString = jSONObjectOptJSONObject.optString("logo");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"logo\")");
        shopInfo.LIZJ = strOptString;
        String strOptString2 = jSONObjectOptJSONObject.optString("shopName");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"shopName\")");
        shopInfo.LIZLLL = strOptString2;
        shopInfo.LJ = jSONObjectOptJSONObject.optJSONObject("extension");
        shopInfo.LJFF = System.currentTimeMillis();
        return shopInfo;
    }

    public final void LIZLLL(String str, Map<String, ? extends List<String>> map, boolean z, IOperationCallback<? super Map<String, ShopInfo>> iOperationCallback) {
        if (!this.useCache || !z) {
            iOperationCallback.onSuccess(new LinkedHashMap());
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.b, PigeonDispatchers.INSTANCE.getIo(), null, new UserInfoRepository$tryGetShopInfoCacheData$1(map, this, str, iOperationCallback, null), 2, null);
        }
    }

    public UserInfoRepository(File cacheFolder, CoroutineScope scope, boolean z, long j, UserApiCenter userApiCenter) {
        Intrinsics.checkNotNullParameter(cacheFolder, "cacheFolder");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(userApiCenter, "userApiCenter");
        this.a = cacheFolder;
        this.b = scope;
        this.useCache = z;
        this.c = j;
        this.d = userApiCenter;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 117));
    }

    public final void queryShopInfoSimple(final String pigeonBizTypeArg, final String pigeonShopIdArg, final List<String> conGroupIdListArg, final JSONObject jSONObject, boolean z, final IOperationCallback<? super List<ShopInfo>> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizTypeArg, "pigeonBizTypeArg");
        Intrinsics.checkNotNullParameter(pigeonShopIdArg, "pigeonShopIdArg");
        Intrinsics.checkNotNullParameter(conGroupIdListArg, "conGroupIdListArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZLLL(pigeonBizTypeArg, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(pigeonShopIdArg, conGroupIdListArg)), z, new IOperationCallback<Map<String, ShopInfo>>() { // from class: X.0eb6
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(Map<String, ShopInfo> map) throws JSONException {
                final Map<String, ShopInfo> data = map;
                Intrinsics.checkNotNullParameter(data, "data");
                List<String> list = conGroupIdListArg;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (true ^ data.containsKey(obj)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    callback.onSuccess(CollectionsKt___CollectionsKt.toList(data.values()));
                    return;
                }
                Pair[] pairArr = new Pair[1];
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                pairArr[0] = TuplesKt.to("con_group_id_list", StringsKt___StringsKt.dropLast(sb, 1).toString());
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "it.toString()");
                    mapMutableMapOf.put("biz_ext", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                UserApiCenter userApiCenter = this.d;
                String str = pigeonBizTypeArg;
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(pigeonShopIdArg);
                final IOperationCallback<List<ShopInfo>> iOperationCallback = callback;
                final UserInfoRepository userInfoRepository = this;
                final String str2 = pigeonShopIdArg;
                final String str3 = pigeonBizTypeArg;
                userApiCenter.LJIIJJI(str, listListOf, mapMutableMapOf, new IOperationCallback<JSONArray>() { // from class: X.0eb5
                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onFail(PigeonError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        iOperationCallback.onFail(error);
                    }

                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onSuccess(JSONArray jSONArray) {
                        JSONArray data2 = jSONArray;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        ArrayList arrayList2 = new ArrayList();
                        int length = data2.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject = data2.optJSONObject(i);
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            if (itKeys != null) {
                                UserInfoRepository userInfoRepository2 = userInfoRepository;
                                String str4 = str2;
                                Map<String, ShopInfo> map2 = data;
                                String str5 = str3;
                                while (itKeys.hasNext()) {
                                    String key = itKeys.next();
                                    Intrinsics.checkNotNullExpressionValue(key, "key");
                                    userInfoRepository2.getClass();
                                    ShopInfo shopInfoLIZIZ = UserInfoRepository.LIZIZ(key, str4, jSONObjectOptJSONObject);
                                    map2.put(key, shopInfoLIZIZ);
                                    arrayList2.add(new Pair(UserInfoRepository.LIZJ(str5, str4, key), shopInfoLIZIZ));
                                }
                            }
                        }
                        userInfoRepository.LJ(arrayList2);
                        iOperationCallback.onSuccess(CollectionsKt___CollectionsKt.toList(data.values()));
                    }
                });
            }
        });
    }
}
