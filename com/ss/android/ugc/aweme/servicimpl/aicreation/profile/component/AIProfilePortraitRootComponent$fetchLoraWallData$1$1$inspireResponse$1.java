package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C419150GOw;
import X.C680150QfK;
import com.ss.android.ugc.aweme.inspire.model.InspirationDetailScene;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$fetchLoraWallData$1$1$inspireResponse$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$fetchLoraWallData$1$1$inspireResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InspireListResponse>, Object> {
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$fetchLoraWallData$1$1$inspireResponse$1(AIProfilePortraitRootComponent aIProfilePortraitRootComponent, Continuation<? super AIProfilePortraitRootComponent$fetchLoraWallData$1$1$inspireResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = aIProfilePortraitRootComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitRootComponent$fetchLoraWallData$1$1$inspireResponse$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InspireListResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
            AIProfilePortraitRootComponent aIProfilePortraitRootComponent = this.this$0;
            C680150QfK c680150QfK = aIProfilePortraitRootComponent.n;
            KProperty<?>[] kPropertyArr = AIProfilePortraitRootComponent.w;
            InspireCategory inspireCategory = ((C419150GOw) c680150QfK.getValue(aIProfilePortraitRootComponent, kPropertyArr[1])).LIZIZ;
            AIProfilePortraitRootComponent aIProfilePortraitRootComponent2 = this.this$0;
            String str = ((ShortVideoContext) aIProfilePortraitRootComponent2.f12256m.getValue(aIProfilePortraitRootComponent2, kPropertyArr[0])).F;
            Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
            InspirationDetailScene inspirationDetailScene = InspirationDetailScene.InspirationDetailSceneLoraPhotoWall;
            this.label = 1;
            obj = companion.LJFF("", inspireCategory, str, 0, false, inspirationDetailScene, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
