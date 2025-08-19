package com.ss.android.ugc.aweme.wavepublish;

import X.AbstractC753930Tb2;
import X.C0G5S;
import X.C0GHI;
import X.C0R93;
import X.C0T41;
import X.C0T42;
import X.C1G59;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.ugc.aweme.creative.NonCompileShareInfo;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RemoteConfigTask extends AbstractC753930Tb2 {
    public VideoPublishEditModel a;

    public final VideoPublishEditModel LIZLLL() {
        VideoPublishEditModel videoPublishEditModel = this.a;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editModel");
        return null;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        C1G59.LJI(C0GHI.LIZIZ, "RemoteAuthTask start");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            String validReusedVid = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T41) {
                if (next != null) {
                    VideoPublishEditModel videoPublishEditModel = ((C0T41) next).LIZ;
                    Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
                    this.a = videoPublishEditModel;
                    if (VideoPublishEditModelExtKt.LJLIIIL(LIZLLL()) && VideoPublishEditModelExtKt.LJJZ(LIZLLL())) {
                        C1G59.LJI(C0GHI.LIZIZ, "hit [NonCompileShareStory]");
                        NonCompileShareInfo nonCompileShareInfo = LIZLLL().getPublishModel().getNonCompileShareInfo();
                        if (nonCompileShareInfo != null) {
                            validReusedVid = nonCompileShareInfo.getValidReusedVid();
                        }
                        if (Intrinsics.areEqual(validReusedVid, LIZLLL().getOriginVideoResourceId())) {
                            PublishConfigModel publishConfigModel = new PublishConfigModel();
                            publishConfigModel.LJJLIIIJLLLLLLLZ();
                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(publishConfigModel, false);
                            return;
                        } else {
                            String originVideoResourceId = LIZLLL().getOriginVideoResourceId();
                            Intrinsics.checkNotNullExpressionValue(originVideoResourceId, "getOriginVideoResourceId(...)");
                            String remoteVideoScene = LIZLLL().getRemoteVideoScene();
                            Intrinsics.checkNotNullExpressionValue(remoteVideoScene, "getRemoteVideoScene(...)");
                            C0G5S.LIZ(originVideoResourceId, remoteVideoScene, new ALambdaS491S0200000_18(this, nodeCallback, 270), new ALambdaS491S0200000_18(this, nodeCallback, 271), AFLambdaS365S0000000_12.get$arr$(696));
                            return;
                        }
                    }
                    if (!VideoPublishEditModelExtKt.LLD(LIZLLL())) {
                        C1G59.LJIILIIL(C0GHI.LIZIZ, "not support remote publish, skip remoteConfig task");
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                        return;
                    }
                    String remoteVideoResourceId = LIZLLL().getRemoteVideoResourceId();
                    Intrinsics.checkNotNullExpressionValue(remoteVideoResourceId, "getRemoteVideoResourceId(...)");
                    String remoteVideoScene2 = LIZLLL().getRemoteVideoScene();
                    Intrinsics.checkNotNullExpressionValue(remoteVideoScene2, "getRemoteVideoScene(...)");
                    C0G5S.LIZ(remoteVideoResourceId, remoteVideoScene2, new ALambdaS902S0100000_18(nodeCallback, 924), new ALambdaS902S0100000_18(nodeCallback, 925), AFLambdaS365S0000000_12.get$arr$(696));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
    }
}
