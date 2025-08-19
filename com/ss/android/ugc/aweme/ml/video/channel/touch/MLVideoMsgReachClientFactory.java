package com.ss.android.ugc.aweme.ml.video.channel.touch;

import X.InterfaceC1021410cZs;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.homepage.touch.ClientEnableTabType;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.ml.video.channel.touch.MLVideoMsgReachApi;
import com.ss.android.ugc.aweme.ml.video.channel.touch.MLVideoMsgReachApi$reportRedPointShow$1;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes12.dex */
public final class MLVideoMsgReachClientFactory implements IMsgReachClientFactory {
    public static volatile MLVideoMsgReachClientFactory LIZIZ;

    public static MLVideoMsgReachClientFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (MLVideoMsgReachClientFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MLVideoMsgReachClientFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory
    public final InterfaceC1021410cZs LIZ() {
        return new InterfaceC1021410cZs() { // from class: X.0cDT
            @Override // X.InterfaceC1021410cZs
            public final String getTabId() {
                return "homepage_mediumvideo";
            }

            @Override // X.InterfaceC1021410cZs
            public final ClientEnableTabType LJIIZILJ() {
                return ClientEnableTabType.TOP_AND_BOTTOM_BAR;
            }

            @Override // X.InterfaceC1021410cZs
            public final void LIZ(C1021510ca2 data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1021410cZs
            public final boolean LJIIJ(AbstractC1021500ca1 trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                return false;
            }

            @Override // X.InterfaceC1021410cZs
            public final boolean LJIILJJIL(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return false;
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, String> LJI(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LJIIIIZZ(C1006820cCL context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final Object LJIIIZ(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Result.m1866constructorimpl("success");
                return "success";
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILIIL(C1021060cZJ entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                if (C1007530cDU.LIZIZ) {
                    C1007530cDU.LIZIZ = false;
                } else {
                    MLVideoChannelImpl.LJJIL().LJJIJIIJIL();
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILL(C1013470cN4 c1013470cN4, Object mrContext) {
                Intrinsics.checkNotNullParameter(mrContext, "mrContext");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIJ(C1021060cZJ entity, int i) {
                Intrinsics.checkNotNullParameter(entity, "entity");
            }

            @Override // X.InterfaceC1021410cZs
            public final String LIZIZ(AbstractC1021500ca1 trigger, C964830b6c params) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(params, "params");
                return null;
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LIZJ(C1021350cZm component, C1013470cN4 c1013470cN4) {
                Intrinsics.checkNotNullParameter(component, "component");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final Map<String, Object> LIZLLL(C1021060cZJ entity, boolean z) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJFF(C1021060cZJ entity, AbstractC1007290cD6 reason) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIILLIIL(C1021060cZJ entity, DismissReason reason) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(reason, "reason");
                C1007530cDU.LIZ = null;
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIIJJI(C1021060cZJ entity, AbstractC1005910cAs result) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(result, "result");
                C1007530cDU.LIZ = entity;
                if (entity.LIZJ != null && (!StringsKt__StringsKt.isBlank(r0))) {
                    MLVideoMsgReachApi.IMLVideoMsgReachAPI iMLVideoMsgReachAPI = MLVideoMsgReachApi.LIZ;
                    String str = entity.LIZJ;
                    if (str == null) {
                        str = "";
                    }
                    Map fieldMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("red_point_placer_item_info", str));
                    Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MLVideoMsgReachApi$reportRedPointShow$1(fieldMap, null), 3, null);
                }
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJ(C1021060cZJ oldEntity, C1021060cZJ newEntity, AbstractC1005910cAs result) {
                Intrinsics.checkNotNullParameter(oldEntity, "oldEntity");
                Intrinsics.checkNotNullParameter(newEntity, "newEntity");
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJII(C1021060cZJ entity, int i, C1021070cZK blocked) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(blocked, "blocked");
            }

            @Override // X.InterfaceC1021410cZs
            public final void LJIIL(List<String> fetchTabs, C1013470cN4 c1013470cN4, Object mrContext) {
                Intrinsics.checkNotNullParameter(fetchTabs, "fetchTabs");
                Intrinsics.checkNotNullParameter(mrContext, "mrContext");
            }
        };
    }
}
