package com.ss.android.ugc.aweme.video.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("forward_aweme_support_preload")
/* loaded from: classes21.dex */
public final class ForwardAwemeSupportPreload {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1413));

    public static Video LIZ(Aweme aweme) {
        Aweme forwardItem;
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            if (aweme == null) {
                return null;
            }
            return aweme.getVideo();
        }
        if (aweme == null) {
            return null;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            return video;
        }
        if (!aweme.isForwardAweme() || aweme.getForwardItem() == null || (forwardItem = aweme.getForwardItem()) == null) {
            return null;
        }
        return forwardItem.getVideo();
    }
}
