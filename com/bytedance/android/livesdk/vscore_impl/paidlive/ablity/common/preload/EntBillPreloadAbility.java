package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload;

import X.C07NN;
import X.C07OB;
import X.C07UY;
import X.C07VH;
import X.C1695830u7e;
import X.C1695840u7f;
import X.C1915807Vp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1910407Tn;
import X.InterfaceC1910507To;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.common.PaidPreloadDataType;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes28.dex */
public final class EntBillPreloadAbility implements C07UY, C07VH {
    public final IPaidScope a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i(LIZIZ(), "onStart");
    }

    public final Room LIZJ() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            return interfaceC1162204ZtLIZIZ.getValue();
        }
        return null;
    }

    public final long LIZLLL() {
        int iLIZIZ;
        C1695840u7f c1695840u7f = (C1695840u7f) this.f.getValue();
        if (c1695840u7f != null) {
            iLIZIZ = c1695840u7f.LIZIZ();
        } else {
            iLIZIZ = 300;
        }
        return iLIZIZ * 1000;
    }

    public final String LJFF() {
        Object objValueOf;
        Room roomLIZJ = LIZJ();
        if (roomLIZJ != null) {
            objValueOf = Long.valueOf(roomLIZJ.getRoomId());
        } else {
            objValueOf = "null_room";
        }
        return objValueOf.toString();
    }

    public final String LIZIZ() {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntBillPreloadAbility[");
        sb.append(this.a.getPaidSceneViewEntry().name());
        sb.append("][");
        Room roomLIZJ = LIZJ();
        if (roomLIZJ != null) {
            lValueOf = Long.valueOf(roomLIZJ.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static Map LIZ(String str) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inj_code", "0"), TuplesKt.to("inj_status_msg", str));
    }

    public EntBillPreloadAbility(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 41));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(63));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(62));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(23));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(378));
    }

    @Override // X.C07UY
    public final Map<String, Object> yb(PaidPreloadDataType apiType, PaidSceneEnum sceneEnum, String ticketEntrance) {
        String str;
        Intrinsics.checkNotNullParameter(apiType, "apiType");
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        if (LIZJ() == null) {
            return LIZ("null_room");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF());
        sb.append('_');
        sb.append(sceneEnum);
        sb.append('_');
        sb.append(apiType.getDataName());
        String strRelease = StringBuilderCache.release(sb);
        if (!((C1695840u7f) this.f.getValue()).LIZ()) {
            String strLIZIZ = LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buildEntBillInitialData not enable by setting; entrance=");
            sb2.append(ticketEntrance);
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            return LIZ("setting_not_enable");
        }
        C1695830u7e c1695830u7e = (C1695830u7e) ((LruCache) this.b.getValue()).get(strRelease);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1695830u7e == null) {
            if (((Map) this.c.getValue()).containsKey(strRelease)) {
                if (((Set) this.e.getValue()).contains(strRelease)) {
                    str = "not_find_requesting_cuz_cleaned";
                } else {
                    str = "not_find_requesting";
                }
            } else if (((Map) this.d.getValue()).containsKey(strRelease)) {
                str = "not_find_request_failed";
            } else {
                str = "not_found_other";
            }
            String strLIZIZ2 = LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("buildEntBillInitialData fail, not found for ");
            sb3.append(strRelease);
            sb3.append(", entrance=");
            sb3.append(ticketEntrance);
            sb3.append(", reason=");
            sb3.append(str);
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
            return LIZ(str);
        }
        long j = jCurrentTimeMillis - c1695830u7e.LIZJ;
        if (j > LIZLLL()) {
            String strLIZIZ3 = LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("buildEntBillInitialData put fail, entrance=");
            sb4.append(ticketEntrance);
            sb4.append(", time out for data[");
            sb4.append(c1695830u7e.LIZ);
            sb4.append(", current=");
            sb4.append(j);
            sb4.append(",limit=");
            sb4.append(LIZLLL());
            sb4.append(']');
            ALogger.i(strLIZIZ3, StringBuilderCache.release(sb4));
            return LIZ("data_expired");
        }
        String strLIZIZ4 = LIZIZ();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("buildEntBillInitialData success for ");
        sb5.append(strRelease);
        sb5.append(", cost =");
        sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb5.append(", entrance=");
        sb5.append(ticketEntrance);
        ALogger.i(strLIZIZ4, StringBuilderCache.release(sb5));
        Map<String, Object> map = c1695830u7e.LIZIZ;
        map.put("inj_status_msg", "success");
        return map;
    }

    @Override // X.C07UY
    public final void Ac(String productId, PaidSceneEnum sceneEnum, PaidPreloadDataType apiType, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Intrinsics.checkNotNullParameter(apiType, "apiType");
        if (LIZJ() == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF());
        sb.append('_');
        sb.append(sceneEnum);
        sb.append('_');
        sb.append(apiType.getDataName());
        String currentPreloadKey = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(currentPreloadKey, "currentPreloadKey");
        C1695830u7e c1695830u7e = (C1695830u7e) ((LruCache) this.b.getValue()).get(currentPreloadKey);
        if (c1695830u7e != null && System.currentTimeMillis() - c1695830u7e.LIZJ <= LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strLIZIZ = LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getBuyPanelInfo(");
            sb2.append(apiType);
            sb2.append(") for ");
            sb2.append(currentPreloadKey);
            sb2.append(" already has ValidData, skip");
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            return;
        }
        if (((Map) this.c.getValue()).containsKey(currentPreloadKey)) {
            String strLIZIZ2 = LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getBuyPanelInfo(");
            sb3.append(apiType);
            sb3.append(") for ");
            sb3.append(currentPreloadKey);
            sb3.append(" is loading, skip");
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
            return;
        }
        ((Map) this.c.getValue()).put(currentPreloadKey, "requesting");
        String strLIZIZ3 = LIZIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("start getBuyPanelInfo(");
        sb4.append(apiType);
        sb4.append(") for ");
        sb4.append(currentPreloadKey);
        ALogger.i(strLIZIZ3, StringBuilderCache.release(sb4));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EntBillPreloadAbility$doPreload$1(apiType, productId, i, this, sceneEnum, currentPreloadKey, null), 3, null);
    }

    public final void LJII(PaidSceneEnum paidSceneEnum, String str, int i, long j, Integer num, Integer num2, String str2) {
        InterfaceC1910507To interfaceC1910507ToLJII;
        InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZIZ(this.a).Pg(paidSceneEnum);
        if (interfaceC1910407TnPg != null && (interfaceC1910507ToLJII = C1915807Vp.LJII(interfaceC1910407TnPg)) != null) {
            str2.toString();
            interfaceC1910507ToLJII.pP0(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("product_id", str), TuplesKt.to("business_id", LJFF()), TuplesKt.to("load_status", String.valueOf(i)), TuplesKt.to("load_duration", String.valueOf(j)), TuplesKt.to("receive_length", String.valueOf(num)), TuplesKt.to("error_code", String.valueOf(num2)), TuplesKt.to("error_msg", str2)));
        }
    }
}
