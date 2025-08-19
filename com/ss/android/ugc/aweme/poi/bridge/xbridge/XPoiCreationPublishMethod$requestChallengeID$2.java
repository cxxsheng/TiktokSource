package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C21237017wz;
import X.C520020KKv;
import X.InterfaceC519960KKp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod$requestChallengeID$2", f = "XPoiCreationPublishMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XPoiCreationPublishMethod$requestChallengeID$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C520020KKv>, Object> {
    public final /* synthetic */ InterfaceC519960KKp $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiCreationPublishMethod$requestChallengeID$2(InterfaceC519960KKp interfaceC519960KKp, Continuation<? super XPoiCreationPublishMethod$requestChallengeID$2> continuation) {
        super(2, continuation);
        this.$params = interfaceC519960KKp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XPoiCreationPublishMethod$requestChallengeID$2(this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C520020KKv> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String challengeName;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Challenge challenge = ChallengeDetailServiceImpl.LIZ().LJIILL(this.$params.getChallengeID()).getChallenge();
                if (challenge != null) {
                    challengeName = challenge.getChallengeName();
                } else {
                    challengeName = null;
                }
                return new C520020KKv(challengeName);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.XPoiCreationPublishMethod$requestChallengeID$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                return new C520020KKv(true, null, Boxing.boxInt(C21237017wz.LIZ(e)), e.getMessage());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
