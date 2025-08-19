package com.ss.android.ugc.aweme.minigame_impl.merge;

import X.C1809990x5m;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.minigame_api.merge.model.event.VideoPublishResponseExtra;
import com.ss.android.ugc.aweme.services.video.IMiniGameMergePublishService;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniGamePublishServiceImpl implements IMiniGameMergePublishService {
    public static volatile MiniGamePublishServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(131));

    public static MiniGamePublishServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (MiniGamePublishServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiniGamePublishServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback
    public final PublishCallback createPublishCallback() {
        return (PublishCallback) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback
    public final void onCancel(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ("", msg, false, false, false);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback
    public final void onError(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LIZIZ("", errorMsg, false, false, false);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback
    public final void onSuccess(String groupId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LIZIZ(groupId, "", true, z, z2);
    }

    public static void LIZIZ(String groupId, String errorMsg, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventBusCallback eventBusCallback = (EventBusCallback) ((HashMap) C1809990x5m.LIZ.LIZ).get("video_publish_response");
        if (eventBusCallback != null) {
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            VideoPublishResponseExtra videoPublishResponseExtra = new VideoPublishResponseExtra();
            videoPublishResponseExtra.setGroupId(groupId);
            videoPublishResponseExtra.setPrivateShare(z2);
            videoPublishResponseExtra.setErrorMsg(errorMsg);
            videoPublishResponseExtra.setSuccess(z);
            videoPublishResponseExtra.setFastShoot(z3);
            builder.extra(videoPublishResponseExtra);
            eventBusCallback.onEvent(builder.build());
        }
    }
}
