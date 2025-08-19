package com.bytedance.xbridge.cn.gen;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.flag.Country;
import com.ss.android.ugc.aweme.flag.CountryBase64Url;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class xbridge3_Creator_sport_getCountryImageInfos {
    public static IDLXBridgeMethod create() {
        return new q1() { // from class: X.0Kdl
            public final C526330Kdo d = C526330Kdo.LIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                int i;
                CountryBase64Url countryBase64Url;
                String md5;
                String strEncodeToString;
                InterfaceC518890KGm params = (InterfaceC518890KGm) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    List<String> keys = params.getKeys();
                    if (keys != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(keys, 10));
                        Iterator<T> it = keys.iterator();
                        while (true) {
                            String str = "";
                            if (!it.hasNext()) {
                                break;
                            }
                            String key = (String) it.next();
                            this.d.getClass();
                            Intrinsics.checkNotNullParameter(key, "key");
                            Country countryLIZ = C526330Kdo.LIZ(key);
                            if (countryLIZ != null) {
                                C526330Kdo c526330Kdo = C526330Kdo.LIZ;
                                InterfaceC526320Kdn interfaceC526320Kdn = C526330Kdo.LJFF;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(key);
                                sb.append('_');
                                Country countryLIZ2 = C526330Kdo.LIZ(key);
                                if (countryLIZ2 != null) {
                                    md5 = countryLIZ2.getMd5();
                                } else {
                                    md5 = null;
                                }
                                sb.append(md5);
                                sb.append(".png");
                                byte[] bArrLIZIZ = interfaceC526320Kdn.LIZIZ(StringBuilderCache.release(sb));
                                if (bArrLIZIZ == null) {
                                    strEncodeToString = "";
                                } else {
                                    strEncodeToString = Base64.encodeToString(bArrLIZIZ, 2);
                                    if (strEncodeToString != null) {
                                    }
                                    countryBase64Url = new CountryBase64Url(key, str, countryLIZ.getChinese_name(), countryLIZ.getEng_name(), countryLIZ.getMd5(), countryLIZ.getImage_url());
                                }
                                str = strEncodeToString;
                                countryBase64Url = new CountryBase64Url(key, str, countryLIZ.getChinese_name(), countryLIZ.getEng_name(), countryLIZ.getMd5(), countryLIZ.getImage_url());
                            } else {
                                countryBase64Url = new CountryBase64Url(key, "", "", "", "", "");
                            }
                            arrayList.add(countryBase64Url);
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            CountryBase64Url countryBase64Url2 = (CountryBase64Url) it2.next();
                            InterfaceC526310Kdm interfaceC526310Kdm = (InterfaceC526310Kdm) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC526310Kdm.class);
                            interfaceC526310Kdm.setKey(countryBase64Url2.getKey());
                            interfaceC526310Kdm.setImageBase64(countryBase64Url2.getImage_base64());
                            interfaceC526310Kdm.setChineseName(countryBase64Url2.getChinese_name());
                            interfaceC526310Kdm.setEngName(countryBase64Url2.getEng_name());
                            interfaceC526310Kdm.setImageMd5(countryBase64Url2.getImage_md5());
                            interfaceC526310Kdm.setImageUrl(countryBase64Url2.getImage_url());
                            arrayList2.add(interfaceC526310Kdm);
                        }
                        this.d.getClass();
                        boolean z = C526330Kdo.LIZIZ().LIZIZ;
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder();
                        Iterator it3 = arrayList.iterator();
                        int i2 = 0;
                        int i3 = 0;
                        int i4 = 0;
                        while (it3.hasNext()) {
                            CountryBase64Url countryBase64Url3 = (CountryBase64Url) it3.next();
                            if (Intrinsics.areEqual(countryBase64Url3.getChinese_name(), "")) {
                                i3++;
                                sb2.append(countryBase64Url3.getKey());
                                sb2.append(Constants.COLON_SEPARATOR);
                            } else if (!Intrinsics.areEqual(countryBase64Url3.getImage_base64(), "")) {
                                i2++;
                            } else {
                                i4++;
                                sb3.append(countryBase64Url3.getKey());
                                sb3.append(Constants.COLON_SEPARATOR);
                            }
                        }
                        if (z) {
                            i = i2;
                            i2 = 0;
                        } else {
                            i = 0;
                        }
                        this.d.getClass();
                        C01Z5 c01z5 = C526330Kdo.LIZJ;
                        this.d.getClass();
                        String version = C526330Kdo.LIZIZ().LIZ;
                        String urlKeys = StringsKt__StringsKt.removeSuffix(sb3, Constants.COLON_SEPARATOR).toString();
                        String invalidKeys = StringsKt__StringsKt.removeSuffix(sb2, Constants.COLON_SEPARATOR).toString();
                        c01z5.getClass();
                        Intrinsics.checkNotNullParameter(version, "version");
                        Intrinsics.checkNotNullParameter(urlKeys, "urlKeys");
                        Intrinsics.checkNotNullParameter(invalidKeys, "invalidKeys");
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("version", version), TuplesKt.to("is_internal_package", String.valueOf(z ? 1 : 0)));
                        if (i2 > 0) {
                            mapMutableMapOf.put("offlinex_count", String.valueOf(i2));
                        }
                        if (i > 0) {
                            mapMutableMapOf.put("internal_count", String.valueOf(i));
                        }
                        if (i4 > 0) {
                            mapMutableMapOf.put("url_count", String.valueOf(i4));
                            mapMutableMapOf.put("str_url_keys", urlKeys);
                        }
                        if (i3 > 0) {
                            mapMutableMapOf.put("invalid_key_count", String.valueOf(i3));
                            mapMutableMapOf.put("str_invalid_keys", invalidKeys);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("sport_country_flag_get_info_by_keys", C01Z5.LIZ(mapMutableMapOf), "com.ss.android.ugc.aweme.flag.util.NationFlagAppLogger", "com.ss.android.ugc.aweme.flag.util.NationFlagAppLogger", "logGetFlagByKeys", "(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;)V", "0");
                        InterfaceC518900KGn interfaceC518900KGn = (InterfaceC518900KGn) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC518900KGn.class);
                        interfaceC518900KGn.setImageInfos(CollectionsKt___CollectionsKt.toList(arrayList2));
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC518900KGn, null, 2, null);
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.flag.js.SportGetCountryImageInfosMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "null input keyList", null, 4, null);
            }
        };
    }
}
