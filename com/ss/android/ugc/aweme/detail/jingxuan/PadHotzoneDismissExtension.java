package com.ss.android.ugc.aweme.detail.jingxuan;

import X.C03AH;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadHotzoneDismissExtension implements IExtendTrackExtension {
    public static volatile PadHotzoneDismissExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"CHANGE_SPEED_MODE", "click_progress_bar", "click_trans_layer", "exit_trans_layer_all_methods"});
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(178));

    public static PadHotzoneDismissExtension LIZJ() {
        if (LIZJ == null) {
            synchronized (PadHotzoneDismissExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new PadHotzoneDismissExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        IPadCommonService iPadCommonService;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!this.LIZ.contains(eventName) || (iPadCommonService = (IPadCommonService) this.LIZIZ.getValue()) == null || !iPadCommonService.isPad()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        IPadCommonService iPadCommonService = (IPadCommonService) this.LIZIZ.getValue();
        if (iPadCommonService == null || (string = Integer.valueOf(iPadCommonService.LJJII()).toString()) == null) {
            string = "0";
        }
        C1068800doJ.LIZ(params, "hotzone_dismiss", string, InterfaceC1992507kW.LIZ);
    }
}
