package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.AbstractC753930Tb2;
import X.C0G5S;
import X.C0LAA;
import X.C0R93;
import X.C0T42;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RemoteConfigTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        VideoUrlModel playAddr;
        String originUri;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShareDataOutput) {
                if (next != null) {
                    ShareDataOutput shareDataOutput = (ShareDataOutput) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof ShareDataInput) {
                            if (next2 != null) {
                                Aweme aweme = ((ShareDataInput) next2).getAweme();
                                Video video = aweme.getVideo();
                                if (video != null && (playAddr = video.getPlayAddr()) != null && (originUri = playAddr.getOriginUri()) != null) {
                                    C0LAA.LIZIZ(aweme.getAid(), null, "RemoteConfigTask", "[start]", false);
                                    C0G5S.LIZ(originUri, "3", new ALambdaS44S1300000_12(aweme, shareDataOutput, originUri, nodeCallback, 21), new ALambdaS485S0200000_12(aweme, nodeCallback, 276), AFLambdaS365S0000000_12.get$arr$(696));
                                    return;
                                } else {
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                                    C0LAA.LIZIZ(aweme.getAid(), null, "RemoteConfigTask", "[originUri is error]", true);
                                    return;
                                }
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput");
    }
}
