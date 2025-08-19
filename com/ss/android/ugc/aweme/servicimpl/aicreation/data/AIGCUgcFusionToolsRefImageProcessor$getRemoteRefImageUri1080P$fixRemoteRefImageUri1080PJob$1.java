package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import X.C418370GLw;
import X.C421900GZl;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Deferred<? extends Triple<? extends String, ? extends String, ? extends String>>>, Object> {
    public final /* synthetic */ String $cover;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1(String str, AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1> continuation) {
        super(2, continuation);
        this.$cover = str;
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1 aIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1 = new AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1(this.$cover, this.this$0, continuation);
        aIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1.L$0 = obj;
        return aIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Deferred<? extends Triple<? extends String, ? extends String, ? extends String>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Deferred<Triple<String, String, String>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Deferred<Triple<String, String, String>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.$cover, this.this$0, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1$1", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {1}, l = {387, 395}, m = "invokeSuspend", n = {"coverLocalPath"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends String, ? extends String, ? extends String>>, Object> {
        public final /* synthetic */ String $cover;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cover = str;
            this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cover, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends String, ? extends String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Triple<String, String, String>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<String, String, String>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        obj2 = this.L$1;
                        Object obj4 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj3 = obj4;
                        return new Triple(obj2, CollectionsKt___CollectionsKt.firstOrNull((List) obj), obj3);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
                String str2 = this.$cover;
                this.label = 1;
                obj = aICreationLoraPreDownloader.LJII(str2, true, true, "/effect", true, new AICreationLoraPreDownloader$loadImage$2(aICreationLoraPreDownloader), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str3 = ((C418370GLw) obj).LIZ;
            C421900GZl c421900GZl = C421900GZl.LIZ;
            String str4 = "";
            if (str3 == null) {
                str = "";
            } else {
                str = str3;
            }
            c421900GZl.getClass();
            String strLJIIIIZZ = C421900GZl.LJIIIIZZ(1080, str, false);
            obj2 = this.$cover;
            AIGCUgcFusionToolsImageUploader aIGCUgcFusionToolsImageUploader = this.this$0.LIZJ;
            if (strLJIIIIZZ != null) {
                str4 = strLJIIIIZZ;
            }
            this.L$0 = str3;
            this.L$1 = obj2;
            this.label = 2;
            obj = aIGCUgcFusionToolsImageUploader.LIZ(str4, this);
            obj3 = str3;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return new Triple(obj2, CollectionsKt___CollectionsKt.firstOrNull((List) obj), obj3);
        }
    }
}
