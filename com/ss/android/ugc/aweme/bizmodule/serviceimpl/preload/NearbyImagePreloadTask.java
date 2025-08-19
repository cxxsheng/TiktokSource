package com.ss.android.ugc.aweme.bizmodule.serviceimpl.preload;

import X.C012Z;
import X.C2227308hI;
import android.content.Context;
import com.bytedance.lighten.core.Lighten;
import com.ss.android.ugc.aweme.basic.experiment.NearbyImagePreloadUrlSetting;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes17.dex */
public final class NearbyImagePreloadTask extends BaseNearbyClassPreloadTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.IDLE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.bizmodule.serviceimpl.preload.BaseNearbyClassPreloadTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        String[] strArr;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C012Z.LIZ == -1 && (strArr = (String[]) NearbyImagePreloadUrlSetting.LIZIZ.getValue()) != null) {
                for (String str : strArr) {
                    Lighten.load(C2227308hI.LIZ(C2227308hI.LIZJ(str, CollectionsKt__CollectionsJVMKt.listOf(str)))).loadBitmap();
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
