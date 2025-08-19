package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C08E3;
import X.C20201113uI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.LoadCacheComponent$checkCacheVisible$1$2$1$1$1", f = "LoadCacheComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoadCacheComponent$checkCacheVisible$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C08E3>, Object> {
    public final /* synthetic */ ArrayList<C20201113uI> $requestItemList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadCacheComponent$checkCacheVisible$1$2$1$1$1(ArrayList<C20201113uI> arrayList, Continuation<? super LoadCacheComponent$checkCacheVisible$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$requestItemList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadCacheComponent$checkCacheVisible$1$2$1$1$1(this.$requestItemList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C08E3> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
                ArrayList<C20201113uI> arrayList = this.$requestItemList;
                safetyControlManager.getClass();
                return SafetyControlManager.LJ("homepage_mediumvideo", arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.com3.LoadCacheComponent$checkCacheVisible$1$2$1$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                return new C08E3(-1, null, null, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
