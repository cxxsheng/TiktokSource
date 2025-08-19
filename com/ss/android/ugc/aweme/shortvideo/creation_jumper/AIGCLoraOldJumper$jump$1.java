package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL0;
import X.C0GLB;
import X.C0GLF;
import X.C418540GMn;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC679930Qey;
import X.InterfaceC683340QkT;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1", f = "AIGCLoraOldJumper.kt", i = {0, 0, 0}, l = {136, 150, 183, 225, 243}, m = "invokeSuspend", n = {"loadingDialog", "job", "startTime"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
public final class AIGCLoraOldJumper$jump$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $uid;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AIGCLoraOldJumper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraOldJumper$jump$1(AIGCLoraOldJumper aIGCLoraOldJumper, String str, Continuation<? super AIGCLoraOldJumper$jump$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCLoraOldJumper;
        this.$uid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCLoraOldJumper$jump$1 aIGCLoraOldJumper$jump$1 = new AIGCLoraOldJumper$jump$1(this.this$0, this.$uid, continuation);
        aIGCLoraOldJumper$jump$1.L$0 = obj;
        return aIGCLoraOldJumper$jump$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$1", f = "AIGCLoraOldJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ AIGCLoraOldJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraOldJumper aIGCLoraOldJumper, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = aIGCLoraOldJumper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC683340QkT> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                return CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.this$0.LIZJ);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$3", f = "AIGCLoraOldJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ AIGCLoraOldJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraOldJumper aIGCLoraOldJumper, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = aIGCLoraOldJumper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$loadingDialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                Context context = this.this$0.LIZJ;
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = this.this$0.LIZJ.getString(R.string.__res_0x7f111fc1);
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$4", f = "AIGCLoraOldJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ AIGCLoraOldJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraOldJumper aIGCLoraOldJumper, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = aIGCLoraOldJumper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$loadingDialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strLJIIJ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                C0GL0 c0gl0 = this.this$0.LIZ;
                Effect effect = c0gl0.LIZJ.getEffect();
                if (effect == null || (strLJIIJ = C418540GMn.LJIIJ(effect)) == null) {
                    strLJIIJ = "lora_ai_ugc";
                }
                new C0GLB(C0GL0.LIZJ(c0gl0, this.this$0.LIZLLL, null, null, strLJIIJ, null, null, null, null, null, null, null, false, null, -133, 31), new C0GLF("create_role", 2)).LIZ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$2", f = "AIGCLoraOldJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public final /* synthetic */ Ref.ObjectRef<String> $modelId;
        public final /* synthetic */ Ref.ObjectRef<AiPortraitModelStruct> $portraitModel;
        public int label;
        public final /* synthetic */ AIGCLoraOldJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraOldJumper aIGCLoraOldJumper, Ref.ObjectRef<AiPortraitModelStruct> objectRef2, Ref.ObjectRef<String> objectRef3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = aIGCLoraOldJumper;
            this.$portraitModel = objectRef2;
            this.$modelId = objectRef3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$loadingDialog, this.this$0, this.$portraitModel, this.$modelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0332  */
        /* JADX WARN: Removed duplicated region for block: B:105:0x033e  */
        /* JADX WARN: Removed duplicated region for block: B:108:0x0361  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0371  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0376 A[PHI: r18
          0x0376: PHI (r18v4 com.ss.ugc.aweme.creative.CreativeRecommendMobModel) = 
          (r18v3 com.ss.ugc.aweme.creative.CreativeRecommendMobModel)
          (r18v8 com.ss.ugc.aweme.creative.CreativeRecommendMobModel)
         binds: [B:112:0x0373, B:95:0x0318] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:117:0x037b  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x037d  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x02dc  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x02e3  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x031a  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0322 A[PHI: r18 r19
          0x0322: PHI (r18v6 com.ss.ugc.aweme.creative.CreativeRecommendMobModel) = 
          (r18v4 com.ss.ugc.aweme.creative.CreativeRecommendMobModel)
          (r18v7 com.ss.ugc.aweme.creative.CreativeRecommendMobModel)
         binds: [B:115:0x0378, B:98:0x0320] A[DONT_GENERATE, DONT_INLINE]
          0x0322: PHI (r19v5 java.lang.String) = (r19v3 java.lang.String), (r19v6 java.lang.String) binds: [B:115:0x0378, B:98:0x0320] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r58) {
            /*
                Method dump skipped, instructions count: 913
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct] */
    /* JADX WARN: Type inference failed for: r14v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper$jump$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
