package com.ss.android.ecom.pigeon.user.http;

import X.C1099440ebj;
import X.C1099450ebk;
import X.C1099670ec6;
import X.C1099700ec9;
import X.InterfaceC1099390ebe;
import X.InterfaceC1100100ecn;
import com.GlobalProxyLancet;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.user.dto.UserInfo;
import com.ss.android.ecom.pigeon.user.http.response.K3SResponse;
import com.ss.android.ecom.pigeon.user.repo.PlayTokenResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class UserApiCenter extends C1099670ec6 {
    public final InterfaceC1099390ebe LIZLLL;

    public final Object LJII(String str, Continuation<? super C1099700ec9<C1099440ebj>> continuation) {
        return BuildersKt.withContext(PigeonDispatchers.INSTANCE.getIo(), new UserApiCenter$getPigeonIdByCs$2(this, str, null), continuation);
    }

    public final Object LJIIIZ(String str, Continuation<? super C1099700ec9<Long>> continuation) {
        return BuildersKt.withContext(PigeonDispatchers.INSTANCE.getIo(), new UserApiCenter$getUserId$2(this, str, null), continuation);
    }

    public final Object LJIIJ(String str, Continuation<? super C1099700ec9<UserInfo>> continuation) {
        return BuildersKt.withContext(PigeonDispatchers.INSTANCE.getIo(), new UserApiCenter$getUserInfo$2(this, str, null), continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserApiCenter(String host, C1099450ebk path, InterfaceC1100100ecn netDepend) {
        super(netDepend, host);
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(netDepend, "netDepend");
        this.LIZLLL = path;
    }

    public final void LJIIIIZZ(String pigeonBizType, String videoId, final IOperationCallback<? super PlayTokenResponse> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ(this.LIZLLL.LJIIJ(), MapsKt__MapsKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType), TuplesKt.to("video_id", videoId)), new IOperationCallback<BizResponse>() { // from class: X.0ebf
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ() == null) {
                    IOperationCallback<PlayTokenResponse> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                IOperationCallback<PlayTokenResponse> iOperationCallback2 = callback;
                C1099410ebg c1099410ebg = PlayTokenResponse.Companion;
                JSONObject jSONObjectLIZ = data.LIZ();
                c1099410ebg.getClass();
                PlayTokenResponse playTokenResponse = new PlayTokenResponse();
                if (jSONObjectLIZ != null) {
                    playTokenResponse.setToken(jSONObjectLIZ.optString("token"));
                }
                iOperationCallback2.onSuccess(playTokenResponse);
            }
        });
    }

    public final void LJI(String pigeonBizType, String uri, String fileType, final IOperationCallback<? super K3SResponse> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ(this.LIZLLL.LJIIJJI(), MapsKt__MapsKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType), TuplesKt.to("uri", uri), TuplesKt.to("file_type", fileType)), new IOperationCallback<BizResponse>() { // from class: X.0ebh
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ() == null) {
                    IOperationCallback<K3SResponse> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                IOperationCallback<K3SResponse> iOperationCallback2 = callback;
                C1099430ebi c1099430ebi = K3SResponse.Companion;
                JSONObject jSONObjectLIZ = data.LIZ();
                c1099430ebi.getClass();
                K3SResponse k3SResponse = new K3SResponse();
                if (jSONObjectLIZ != null) {
                    String strOptString = jSONObjectLIZ.optString("k3s_url");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"k3s_url\")");
                    k3SResponse.setK3sUrl(strOptString);
                    String strOptString2 = jSONObjectLIZ.optString("thumbnail_url");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "it.optString(\"thumbnail_url\")");
                    k3SResponse.setK3sThumbnailUrl(strOptString2);
                }
                iOperationCallback2.onSuccess(k3SResponse);
            }
        });
    }

    public final void LJIIJJI(String pigeonBizType, List<String> pigeonShopIdList, Map<String, String> extend, final IOperationCallback<? super JSONArray> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonShopIdList, "pigeonShopIdList");
        Intrinsics.checkNotNullParameter(extend, "extend");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZ = this.LIZLLL.LIZ();
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pigeonShopIdList.iterator();
        while (it.hasNext()) {
            arrayList.add(new Pair("pigeonShopId", it.next()));
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : extend.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        arrayList.add(new Pair("extend", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        LJ(strLIZ, arrayList, mapMutableMapOf, new IOperationCallback<BizResponse>() { // from class: X.0ebZ
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONArray jSONArrayLIZIZ = data.LIZIZ();
                if (jSONArrayLIZIZ != null) {
                    callback.onSuccess(jSONArrayLIZIZ);
                    return;
                }
                IOperationCallback<JSONArray> iOperationCallback = callback;
                PigeonError.Companion.getClass();
                iOperationCallback.onFail(PigeonError.Companion.LIZ(data, "empty data"));
            }
        });
    }
}
