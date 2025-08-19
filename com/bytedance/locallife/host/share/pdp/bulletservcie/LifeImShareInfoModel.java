package com.bytedance.locallife.host.share.pdp.bulletservcie;

import X.C1489280okV;
import Y.AConsumerS118S0100000_31;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LifeImShareInfoModel {

    public interface LifeImShareApi {
        public static final C1489280okV LIZ = C1489280okV.LIZ;

        @GET("/aweme/v1/poi_api/share_card/")
        Observable<LifeShareInfoStruct> getAlbumDetail(@Query("type") int i, @Query("poi_id") String str, @Query("product_id") String str2, @Query("item_id") String str3, @Query("track_params") String str4, @Query("location_permission") String str5, @Query("image_index") Integer num);
    }

    public static final class LifeShareInfoStruct extends BaseResponse {

        @SerializedName("share_msg")
        public final String a;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LifeShareInfoStruct) && Intrinsics.areEqual(this.a, ((LifeShareInfoStruct) obj).a);
        }

        public final int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LifeShareInfoStruct(shareMsg=");
            sb.append(this.a);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String LJJLIIIJLJLI() {
            return this.a;
        }

        public LifeShareInfoStruct() {
            this(null);
        }

        public LifeShareInfoStruct(String str) {
            this.a = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    public static void LIZ(CardType type, String sessionId, String str, HashMap map, Function3 function3) {
        String str2;
        String str3;
        String str4;
        String id = str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(id, "id");
        if (type == CardType.Poi) {
            str2 = id;
        } else {
            str2 = null;
        }
        if (type == CardType.Aweme) {
            str3 = id;
        } else {
            str3 = null;
        }
        if (type != CardType.Goods) {
            id = null;
        }
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (map != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(jSONObject.put((String) entry.getKey(), entry.getValue()));
                }
                ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.sha.pd.bul5.lif66", "rebuli", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        LifeImShareApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(LifeImShareApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((LifeImShareApi) objCreate).getAlbumDetail(type.getValue(), str2, id, str3, (String) objectRef.element, str4, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS113S1200000_31(function3, (Function3<? super Integer, ? super String, ? super String, Unit>) type, (CardType) sessionId, (String) 7), 16), new AConsumerS118S0100000_31((Function1) new ALambdaS113S1200000_31(function3, (Function3<? super Integer, ? super String, ? super String, Unit>) type, (CardType) sessionId, (String) 8), 16));
    }
}
