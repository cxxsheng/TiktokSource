package com.ss.android.ugc.aweme.contact.api;

import X.C194855115e;
import X.C236300ow;
import X.C821200W3f;
import X.C821270W3m;
import X.C821280W3n;
import X.InterfaceC821230W3i;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.contactsKit.service.param.UploadContactsResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.contact.api.UploadContactsApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UploadContactsApi {
    public static final UploadContactsService LIZ = (UploadContactsService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(UploadContactsService.class);

    public interface UploadContactsService {
        @FormUrlEncoded
        @POST("/aweme/v1/upload/contacts/")
        Call<UploadContactsResponse> uploadContactsBySDK(@Header("x-tt-request-tag") String str, @FieldMap Map<String, Object> map);
    }

    public static UploadContactsResponse LIZ(final C821200W3f params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C821270W3m c821270W3m = new C821270W3m();
        c821270W3m.LIZIZ = params.LIZIZ;
        c821270W3m.LIZJ = params.LIZJ;
        c821270W3m.LIZLLL = C236300ow.LIZ;
        c821270W3m.LIZ = new InterfaceC821230W3i() { // from class: X.0W3h
            @Override // X.InterfaceC821230W3i
            public final UploadContactsResponse LIZ(Map<String, ? extends Object> map) {
                SsResponse<UploadContactsResponse> ssResponseExecute;
                Intrinsics.checkNotNullParameter(map, "map");
                UploadContactsApi.UploadContactsService uploadContactsService = UploadContactsApi.LIZ;
                final C821200W3f c821200W3f = params;
                c821200W3f.getClass();
                Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.contact.api.params.UploadContactParams$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return c821200W3f.LIZ ? 1 : 0;
                    }
                }).second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                String str = (String) second;
                Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mutableMap.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Call<UploadContactsResponse> callUploadContactsBySDK = uploadContactsService.uploadContactsBySDK(str, linkedHashMap);
                if (callUploadContactsBySDK != null && (ssResponseExecute = callUploadContactsBySDK.execute()) != null) {
                    return ssResponseExecute.body();
                }
                return null;
            }
        };
        C821280W3n c821280W3n = new C821280W3n(c821270W3m);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsKit.uploadContactList: ");
        sb.append(c821280W3n);
        C194855115e.LIZ(StringBuilderCache.release(sb));
        if (CommonUtilsKt.LIZIZ()) {
            if (CommonUtilsKt.LIZ()) {
                if (CommonUtilsKt.LIZJ()) {
                    return com.bytedance.contactsKit.internal.api.UploadContactsApi.LIZ(c821280W3n);
                }
                throw new RuntimeException("uploadContactListSyncWithResult: is not login or uid is invalid");
            }
            throw new RuntimeException("uploadContactListSyncWithResult: config is invalid!!");
        }
        throw new RuntimeException("uploadContactListSyncWithResult: current in main thread!");
    }
}
