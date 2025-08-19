package com.bytedance.locallife.aweme.groupon.bizmodule.common.uicomponent;

import X.C781240Udz;
import X.C781260Ue1;
import X.C781280Ue3;
import X.C781300Ue5;
import X.C972480bIx;
import X.C972830bJW;
import X.C979050bTY;
import X.C979170bTk;
import X.C979260bTt;
import X.C979280bTv;
import X.C979300bTx;
import X.C989900bl3;
import X.InterfaceC781290Ue4;
import X.InterfaceC978700bSz;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent.UIComponentShowResult;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent.UIComponentState;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.uicomponent.UIComponentAvoidRuleConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyDialogColdLaunchFrequency;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponUIComponentStateManager extends C781260Ue1 {
    public static final C972830bJW<GrouponUIComponentStateManager> LJII = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(42));
    public final NearbyPageType LJ;
    public final C979300bTx LJFF;
    public final C979260bTt LJI;

    @Override // X.C781260Ue1
    public final InterfaceC781290Ue4 LJFF() {
        return this.LJFF;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bTx] */
    public GrouponUIComponentStateManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LJ = pageType;
        this.LJFF = new InterfaceC781290Ue4() { // from class: X.0bTx
            public final int LIZ = ((Number) NearbyDialogColdLaunchFrequency.LIZ.getValue()).intValue();
            public final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"half_dialog", "dialog", "bubble", "bottom_bar", "inner_push"});
            public final Map<String, Set<String>> LIZJ;

            @Override // X.InterfaceC781290Ue4
            public final int LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC781290Ue4
            public final Set<String> LIZIZ() {
                Set<String> setLIZIZ;
                C01Q3 c01q3 = (C01Q3) UIComponentAvoidRuleConfig.LIZ.getValue();
                if (c01q3 == null || (setLIZIZ = c01q3.LIZIZ()) == null) {
                    return this.LIZIZ;
                }
                return setLIZIZ;
            }

            {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("dialog", SetsKt__SetsKt.setOf((Object[]) new String[]{"half_dialog", "dialog"}));
                linkedHashMap.put("bubble", SetsKt__SetsKt.setOf((Object[]) new String[]{"half_dialog", "dialog", "bubble"}));
                linkedHashMap.put("bottom_bar", SetsKt__SetsKt.setOf((Object[]) new String[]{"half_dialog", "dialog"}));
                linkedHashMap.put("inner_push", SetsKt__SetsKt.setOf((Object[]) new String[]{"half_dialog", "dialog", "bubble", "inner_push"}));
                this.LIZJ = linkedHashMap;
            }

            @Override // X.InterfaceC781290Ue4
            public final Set<String> LIZJ(String type) {
                Map<String, Set<String>> mapLIZ;
                Intrinsics.checkNotNullParameter(type, "type");
                C01Q3 c01q3 = (C01Q3) UIComponentAvoidRuleConfig.LIZ.getValue();
                if (c01q3 == null || (mapLIZ = c01q3.LIZ()) == null) {
                    mapLIZ = this.LIZJ;
                }
                Set<String> set = mapLIZ.get(type);
                if (set == null) {
                    return SetsKt__SetsKt.emptySet();
                }
                return set;
            }
        };
        this.LJI = new C979260bTt(this);
    }

    @Override // X.C781260Ue1
    public final boolean LJI(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "half_dialog")) {
            if (!super.LJI(type) && C989900bl3.LJIIIZ(this.LJ) == null) {
                return false;
            }
            return true;
        }
        return super.LJI(type);
    }

    @Override // X.C781260Ue1, X.InterfaceC781700Uej
    public final void LIZ(String type, String id) {
        C781280Ue3 c781280Ue3;
        C781280Ue3 c781280Ue32;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        Map map = (Map) ((LinkedHashMap) this.LIZ).get(type);
        UIComponentState uIComponentState = null;
        if (map != null && (c781280Ue3 = (C781280Ue3) map.get(id)) != null && c781280Ue3.LIZJ != null) {
            Map map2 = (Map) ((LinkedHashMap) this.LIZ).get(type);
            if (map2 != null && (c781280Ue32 = (C781280Ue3) map2.get(id)) != null) {
                uIComponentState = c781280Ue32.LIZJ;
            }
            if (uIComponentState != UIComponentState.HIDE) {
                super.LIZ(type, id);
                C979050bTY c979050bTYLIZ = C979170bTk.LIZ(this.LJ.getEnterFrom());
                if (c979050bTYLIZ != null) {
                    c979050bTYLIZ.cl1(new InterfaceC978700bSz<C979280bTv>() { // from class: X.0bT1
                        @Override // X.InterfaceC978700bSz
                        public final TriggerType triggerType() {
                            return TriggerType.onUiComponentHide;
                        }
                    }, new C979280bTv(id));
                }
            }
        }
    }

    @Override // X.C781260Ue1, X.InterfaceC781700Uej
    public final void LIZJ(Boolean bool, String type, String id) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        super.LIZJ(bool, type, id);
        C979050bTY c979050bTYLIZ = C979170bTk.LIZ(this.LJ.getEnterFrom());
        if (c979050bTYLIZ != null) {
            c979050bTYLIZ.cl1(new InterfaceC978700bSz<C979280bTv>() { // from class: X.0bTl
                @Override // X.InterfaceC978700bSz
                public final TriggerType triggerType() {
                    return TriggerType.onUiComponentShow;
                }
            }, new C979280bTv(id));
        }
    }

    @Override // X.C781260Ue1, X.InterfaceC781700Uej
    public final C781300Ue5 LIZLLL(String type, String str, Set<String> set, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(type, "type");
        NearbyPageType nearbyPageType = this.LJ;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null && newNearbyUndertakeManagerLIZ.needAvoidDialog()) {
            C781240Udz.LIZ(type, str, bool2, UIComponentShowResult.FAILED_BY_COLD_LIMIT, null, null);
            return new C781300Ue5(false, null, null, null, null, Boolean.TRUE, 30);
        }
        return super.LIZLLL(type, str, set, bool, bool2);
    }
}
