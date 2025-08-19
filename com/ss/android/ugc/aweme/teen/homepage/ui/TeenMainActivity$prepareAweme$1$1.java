package com.ss.android.ugc.aweme.teen.homepage.ui;

import X.C1690690tzM;
import X.C20055213Sh;
import X.C20073313Zg;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity$prepareAweme$1$1", f = "TeenMainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class TeenMainActivity$prepareAweme$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenMainActivity$prepareAweme$1$1(Aweme aweme, Continuation<? super TeenMainActivity$prepareAweme$1$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenMainActivity$prepareAweme$1$1(this.$aweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Video video = this.$aweme.getVideo();
            if (video != null) {
                Aweme aweme = this.$aweme;
                if (aweme.teenItemSourceType == 2 && video.hasValidDash()) {
                    PlayTokenAuth drmTokenAuth = video.getDrmTokenAuth();
                    if (drmTokenAuth != null) {
                        drmTokenAuth.setVid(null);
                    }
                    str = "teen_xigua_video_model";
                } else {
                    str = "teen";
                }
                video.setRationAndSourceId(aweme.getAid());
                IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                C20073313Zg c20073313Zg = new C20073313Zg();
                c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(video);
                c20073313Zg.LIZ.setNeedCookie(video.isNeedSetCookie());
                boolean zLIZ = PrerenderWithoutSurfaceOptExperiment.LIZ();
                PlayRequest playRequest = c20073313Zg.LIZ;
                playRequest.LJJIJIIJIL = zLIZ;
                playRequest.LJJIJL = true;
                c20073313Zg.LJFF(str);
                c20073313Zg.LJ("homepage_recommend");
                ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).LJLLILLLL(c20073313Zg.LIZ());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
