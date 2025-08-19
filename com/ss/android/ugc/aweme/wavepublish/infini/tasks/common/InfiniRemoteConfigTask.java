package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0G5S;
import X.C0GHI;
import X.C0R93;
import X.C0T42;
import X.C1G59;
import X.C744950T3y;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniRemoteConfigTask extends AbstractC753930Tb2 {
    public CreationData a;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        String remoteVideoResourceId;
        String remoteVideoScene;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        C1G59.LJI(C0GHI.LIZIZ, "RemoteAuthTask start");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            CreationData creationData = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C744950T3y) {
                if (next != null) {
                    CreationData creationData2 = ((C744950T3y) next).LIZ;
                    Intrinsics.checkNotNullParameter(creationData2, "<set-?>");
                    this.a = creationData2;
                    if (!CreationReviewerExtKt.z0(creationData2)) {
                        C1G59.LJIILIIL(C0GHI.LIZIZ, "not support remote publish, skip remoteConfig task");
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                        return;
                    }
                    CreationData creationData3 = this.a;
                    if (creationData3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creationData");
                        creationData3 = null;
                    }
                    ShareToStoryModel shareToStoryModel = creationData3.getShareToStoryModel();
                    String str = "";
                    if (shareToStoryModel == null || (remoteVideoResourceId = shareToStoryModel.getRemoteVideoResourceId()) == null) {
                        remoteVideoResourceId = "";
                    }
                    CreationData creationData4 = this.a;
                    if (creationData4 != null) {
                        creationData = creationData4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("creationData");
                    }
                    ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
                    if (shareToStoryModel2 != null && (remoteVideoScene = shareToStoryModel2.getRemoteVideoScene()) != null) {
                        str = remoteVideoScene;
                    }
                    C0G5S.LIZ(remoteVideoResourceId, str, new ALambdaS902S0100000_18(nodeCallback, 939), new ALambdaS902S0100000_18(nodeCallback, 940), AFLambdaS365S0000000_12.get$arr$(696));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }
}
