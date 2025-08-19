package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene;

import X.InterfaceC420390GTq;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.AIProfilePortraitCache;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene$initListView$3$1", f = "AIProfilePortraitHomepageScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitHomepageScene$initListView$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AIProfilePortraitHomepageScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitHomepageScene$initListView$3$1(AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene, Continuation<? super AIProfilePortraitHomepageScene$initListView$3$1> continuation) {
        super(2, continuation);
        this.this$0 = aIProfilePortraitHomepageScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitHomepageScene$initListView$3$1(this.this$0, continuation);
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
            InterfaceC420390GTq interfaceC420390GTq = this.this$0.d;
            List list = (List) AIProfilePortraitCache.LIZLLL.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                NewFaceStickerBean effect = ((MaterialDetail) it.next()).getEffect();
                if (effect != null && (str = effect.effectId) != null) {
                    arrayList.add(str);
                }
            }
            interfaceC420390GTq.LLIIIJ(arrayList, AFLambdaS305S0000000_9.get$arr$(300), AFLambdaS305S0000000_9.get$arr$(301));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
