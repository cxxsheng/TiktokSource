package com.bytedance.locallife.host.nearby;

import X.C0GCL;
import X.C16MH;
import X.C20520615Bh;
import X.C2401111IsM;
import X.C745460T5x;
import X.InterfaceC1917900ztp;
import X.InterfaceC20802916Lw;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LifeNearbyService implements C16MH {
    public static final LifeNearbyService LIZ = new LifeNearbyService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(185));

    @Override // X.C16MH
    public final Map<String, String> LIZLLL() {
        return C2401111IsM.LIZIZ.LIZLLL();
    }

    public static InterfaceC20802916Lw LJJJLIIL() {
        return (InterfaceC20802916Lw) LIZIZ.getValue();
    }

    @Override // X.C16MH
    public final void K6() {
        InterfaceC20802916Lw interfaceC20802916LwLJJJLIIL = LJJJLIIL();
        if (interfaceC20802916LwLJJJLIIL != null) {
            interfaceC20802916LwLJJJLIIL.K6();
        }
    }

    @Override // X.C16MH
    public final Pair<Boolean, Integer> LIZ() {
        InterfaceC20802916Lw interfaceC20802916LwLJJJLIIL = LJJJLIIL();
        if (interfaceC20802916LwLJJJLIIL != null) {
            return interfaceC20802916LwLJJJLIIL.LIZ();
        }
        return null;
    }

    @Override // X.C16MH
    public final void LIZIZ() {
        InterfaceC20802916Lw interfaceC20802916LwLJJJLIIL = LJJJLIIL();
        if (interfaceC20802916LwLJJJLIIL != null) {
            interfaceC20802916LwLJJJLIIL.LIZIZ();
        }
    }

    @Override // X.InterfaceC1019070cW6
    public final List<String> LJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.NEARBY_SERVICE.getValues());
    }

    @Override // X.C16MH
    public final void V6() {
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
        if (interfaceC1917900ztpLLJLL != null) {
            interfaceC1917900ztpLLJLL.j51(NearbyHalfType.POI_HALF);
        }
    }

    @Override // X.C16MH
    public final void W6() {
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
        if (interfaceC1917900ztpLLJLL != null) {
            interfaceC1917900ztpLLJLL.Ff0(NearbyHalfType.POI_HALF);
        }
    }

    @Override // X.C16MH
    public final Boolean J6() {
        InterfaceC20802916Lw interfaceC20802916LwLJJJLIIL = LJJJLIIL();
        if (interfaceC20802916LwLJJJLIIL != null) {
            return Boolean.valueOf(interfaceC20802916LwLJJJLIIL.J6());
        }
        return null;
    }

    @Override // X.C16MH
    public final String U6() {
        String stringValue = SettingsManager.getInstance().getStringValue("poi_collect_return_visit_dialog_schema", "aweme://lynxview_popup/?bundle=collect_guide_modal_view_new%2Ftemplate.js&channel=aweme_poi_lynx_poi_detail_extra&popup_enter_type=bottom&close_by_gesture=1&mask_color=00000080&close_by_mask=1&radius=20&radius_use_dp=1&use_bdx=1&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Faweme_poi_lynx_poi_detail_extra%2Fcollect_guide_modal_view_new%2Ftemplate.js");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // X.C16MH
    public final void I6() {
        INearbyService iNearbyService;
        boolean z;
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iNearbyService = (INearbyService) serviceManager.getService(INearbyService.class)) != null) {
            RSState rSState = RSState.SUBPAGE_FMP_END;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ability_");
            if (interfaceC1917900ztpLLJLL != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            iNearbyService.LJIJJ(rSState, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
        }
        if (interfaceC1917900ztpLLJLL != null) {
            interfaceC1917900ztpLLJLL.I6();
        }
    }

    @Override // X.C16MH
    public final void L6(int i) {
        InterfaceC20802916Lw interfaceC20802916LwLJJJLIIL = LJJJLIIL();
        if (interfaceC20802916LwLJJJLIIL != null) {
            interfaceC20802916LwLJJJLIIL.L6(i);
        }
    }

    @Override // X.C16MH
    public final boolean O6(boolean z) {
        return C20520615Bh.LIZ(Boolean.valueOf(z));
    }

    @Override // X.C16MH
    public final boolean P6(HashMap<String, String> mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        return C0GCL.LIZ(C745460T5x.LIZ("life_homepage_fresh_type", mobParams));
    }

    @Override // X.C16MH
    public final boolean Q6(JSONObject mobParam) {
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        return C0GCL.LIZ(C745460T5x.LIZIZ("life_homepage_fresh_type", mobParam));
    }

    @Override // X.C16MH
    public final String R6(String str) {
        return C2401111IsM.LIZIZ.getNearbyDataProvider().LIZ(null, str);
    }

    @Override // X.C16MH
    public final String S6(JSONObject mobParam) {
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        return C745460T5x.LIZIZ("life_fresh_action_type", mobParam);
    }

    @Override // X.C16MH
    public final String T6(HashMap<String, String> mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        String strLIZ = C745460T5x.LIZ("life_fresh_action_type", mobParams);
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.C16MH
    public final Map<String, String> getDataForSearch(String str) {
        return C2401111IsM.LIZIZ.getNearbyDataProvider().getDataForSearch(str);
    }

    @Override // X.C16MH
    public final void N6(long j, boolean z) {
        C2401111IsM.LIZIZ.LJJJLIIL(j, true, z);
    }

    @Override // X.C16MH
    public final Boolean M6(int i, int i2) {
        InterfaceC20802916Lw interfaceC20802916LwLJJJLIIL = LJJJLIIL();
        if (interfaceC20802916LwLJJJLIIL != null) {
            return Boolean.valueOf(interfaceC20802916LwLJJJLIIL.M6(i, i2));
        }
        return null;
    }
}
