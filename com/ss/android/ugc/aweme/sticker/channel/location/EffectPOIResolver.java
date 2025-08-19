package com.ss.android.ugc.aweme.sticker.channel.location;

import X.AbstractC533090Koi;
import X.C0UB9;
import X.C2317371Fga;
import X.InterfaceC690560Qw7;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.channel.location.EffectPOIResolver;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.ALambdaS192S0101000_50;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EffectPOIResolver extends AbstractC533090Koi {
    public final ShortVideoContext b;
    public final FragmentActivity c;
    public final IPoiService d;

    public static String LIZLLL(String str, PoiStruct poiStruct) throws JSONException {
        String address;
        String district;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interface", str);
        String str2 = "";
        if (poiStruct == null) {
            jSONObject.put("status", 1);
            jSONObject.put("body", "");
        } else {
            jSONObject.put("status", 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("poker_name", poiStruct.poiName);
            String poiLatitude = poiStruct.getPoiLatitude();
            if (poiLatitude == null) {
                poiLatitude = "";
            }
            jSONObject2.put("lati_data", poiLatitude);
            String poiLongitude = poiStruct.getPoiLongitude();
            if (poiLongitude == null) {
                poiLongitude = "";
            }
            jSONObject2.put("long_data", poiLongitude);
            Address address2 = poiStruct.getAddress();
            if (address2 == null || (address = address2.getAddress()) == null) {
                address = "";
            }
            jSONObject2.put("address", address);
            Address address3 = poiStruct.getAddress();
            if (address3 == null || (district = address3.getDistrict()) == null) {
                district = "";
            }
            jSONObject2.put("district", district);
            String city = poiStruct.getCity();
            if (city == null) {
                city = "";
            }
            jSONObject2.put("city", city);
            String province = poiStruct.getProvince();
            if (province == null) {
                province = "";
            }
            jSONObject2.put("province", province);
            jSONObject2.put("country", poiStruct.getCountry());
            String str3 = poiStruct.distance;
            if (str3 != null) {
                str2 = str3;
            }
            jSONObject2.put("distance", str2);
            jSONObject.put("body", jSONObject2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectPOIResolver(InterfaceC690560Qw7 cameraApiComponent, ShortVideoContext shortVideoContext, AppCompatActivity activity) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = shortVideoContext;
        this.c = activity;
        IPoiService POI_SERVICE = C2317371Fga.LJIIJ;
        Intrinsics.checkNotNullExpressionValue(POI_SERVICE, "POI_SERVICE");
        this.d = POI_SERVICE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1GAF] */
    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, final int i, JSONObject requestJsonObject, Effect effect) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (Intrinsics.areEqual(interfaceName, "POKERNearby")) {
            JSONObject jSONObjectOptJSONObject = requestJsonObject.optJSONObject("body");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            String str = "";
            String strOptString = jSONObjectOptJSONObject.optString("lati_data", "");
            String strOptString2 = jSONObjectOptJSONObject.optString("long_data", "");
            IPoiService iPoiService = this.d;
            String str2 = this.b.F;
            if (str2 != null) {
                str = str2;
            }
            iPoiService.LIZLLL(strOptString2, strOptString, str, new C0UB9() { // from class: X.1GAF
                @Override // X.C0UB9
                public final void onSuccess(List<PoiStruct> list) {
                    boolean z;
                    PoiStruct poiStruct;
                    if (list != null && !list.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        EffectPOIResolver effectPOIResolver = this.LIZ;
                        int i2 = i;
                        effectPOIResolver.getClass();
                        effectPOIResolver.LIZJ(i2, EffectPOIResolver.LIZLLL("POKERNearby", null));
                        return;
                    }
                    EffectPOIResolver effectPOIResolver2 = this.LIZ;
                    int i3 = i;
                    effectPOIResolver2.getClass();
                    if (list.size() >= 2) {
                        poiStruct = list.get(1);
                    } else {
                        poiStruct = list.get(0);
                    }
                    effectPOIResolver2.LIZJ(i3, EffectPOIResolver.LIZLLL("POKERNearby", poiStruct));
                }
            });
            return;
        }
        if (!Intrinsics.areEqual(interfaceName, "POKERChange")) {
            return;
        }
        CreativeMonitorExperiment.LJII("prop_sticker_choose_poi", new ALambdaS489S0200000_16(this, effect, 278));
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS192S0101000_50(this, i, 1));
    }
}
