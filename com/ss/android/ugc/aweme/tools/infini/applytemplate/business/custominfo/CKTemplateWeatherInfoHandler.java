package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534330Kqi;
import X.C534660KrF;
import android.util.LruCache;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* loaded from: classes5.dex */
public final class CKTemplateWeatherInfoHandler extends BasePhotoStringValueInfoHandler {
    public final CKTemplateBaseCustomInfoProvider LIZ;
    public final String LIZIZ;
    public final LruCache<String, Deferred<C534660KrF>> LIZJ;
    public final Lazy LIZLLL;

    public interface WeatherNetworkApi {
        public static final Companion LIZ = Companion.LIZ;

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final Lazy<WeatherNetworkApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(494));
        }

        @POST("/media/api/material/weather/get")
        Object getWeatherInfo(@Body WeatherRequest weatherRequest, Continuation<? super WeatherResponse> continuation);

        public static final class WeatherRequest implements Serializable {

            @SerializedName("coordtype")
            public final String coordtype;

            @SerializedName("data_type")
            public final String dataType;

            @SerializedName("district_id")
            public final String districtId;

            @SerializedName("location")
            public final String location;

            public final WeatherRequest copy(String str, String str2, String str3, String str4) {
                return new WeatherRequest(str, str2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof WeatherRequest)) {
                    return false;
                }
                WeatherRequest weatherRequest = (WeatherRequest) obj;
                return Intrinsics.areEqual(this.districtId, weatherRequest.districtId) && Intrinsics.areEqual(this.location, weatherRequest.location) && Intrinsics.areEqual(this.dataType, weatherRequest.dataType) && Intrinsics.areEqual(this.coordtype, weatherRequest.coordtype);
            }

            public int hashCode() {
                String str = this.districtId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.location;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.dataType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.coordtype;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WeatherRequest(districtId=");
                sb.append(this.districtId);
                sb.append(", location=");
                sb.append(this.location);
                sb.append(", dataType=");
                sb.append(this.dataType);
                sb.append(", coordtype=");
                sb.append(this.coordtype);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getCoordtype() {
                return this.coordtype;
            }

            public final String getDataType() {
                return this.dataType;
            }

            public final String getDistrictId() {
                return this.districtId;
            }

            public final String getLocation() {
                return this.location;
            }

            public WeatherRequest() {
                this(null, null, null, null);
            }

            public WeatherRequest(String str, String str2, String str3, String str4) {
                this.districtId = str;
                this.location = str2;
                this.dataType = str3;
                this.coordtype = str4;
            }
        }

        public static final class WeatherResponse extends BaseResponse {

            @SerializedName("data")
            public final String a;
            public final Lazy b;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof WeatherResponse) && Intrinsics.areEqual(this.a, ((WeatherResponse) obj).a);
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
                sb.append("WeatherResponse(dataString=");
                sb.append(this.a);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String LJJLIIIJLJLI() {
                return this.a;
            }

            public WeatherResponse() {
                this(null);
            }

            public WeatherResponse(String str) {
                this.a = str;
                this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 350));
            }
        }
    }

    @Override // X.InterfaceC534590Kr8
    public final String getType() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BaseStringValueInfoHandler
    public final List<C534330Kqi> LIZJ() {
        return (List) this.LIZLLL.getValue();
    }

    public CKTemplateWeatherInfoHandler(CKTemplateBaseCustomInfoProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = "weather";
        this.LIZJ = new LruCache<>(5);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 351));
    }

    public final Deferred<C534660KrF> LJI(NPCustomSlotInfo nPCustomSlotInfo) {
        boolean z;
        CoroutineScope coroutineScopeMainScope;
        String materialID = nPCustomSlotInfo.getMaterialID();
        if (materialID.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            materialID = nPCustomSlotInfo.getMaterialPath();
        }
        Deferred<C534660KrF> deferred = this.LIZJ.get(materialID);
        if (deferred != null) {
            return deferred;
        }
        LifecycleOwner lifecycleOwner = this.LIZ.LIZ;
        if (lifecycleOwner == null || (coroutineScopeMainScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        }
        Deferred<C534660KrF> deferredAsync = BuildersKt.async(coroutineScopeMainScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.LAZY, new CKTemplateWeatherInfoHandler$getWeatherInfo$1(this, nPCustomSlotInfo, null));
        this.LIZJ.put(materialID, deferredAsync);
        return deferredAsync;
    }
}
