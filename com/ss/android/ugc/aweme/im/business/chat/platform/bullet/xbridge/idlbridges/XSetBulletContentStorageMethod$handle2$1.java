package com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges;

import X.C0MPJ;
import X.C21411918k6;
import X.InterfaceC21296818Fv;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.ss.android.ugc.aweme.im.bullet.bean.ShareMergeContext;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.XSetBulletContentStorageMethod$handle2$1", f = "XSetBulletContentStorageMethod.kt", i = {0, 0, 1, 1}, l = {130, 133, 164}, m = "invokeSuspend", n = {"shareMergeContext", "shareMergeMsgDbModel", "shareMergeContext", "shareMergeMsgDbModel"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class XSetBulletContentStorageMethod$handle2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bulletContent;
    public final /* synthetic */ Map<String, Object> $extra;
    public final /* synthetic */ InterfaceC21296818Fv $params;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C21411918k6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XSetBulletContentStorageMethod$handle2$1(Map<String, ? extends Object> map, C21411918k6 c21411918k6, InterfaceC21296818Fv interfaceC21296818Fv, String str, Continuation<? super XSetBulletContentStorageMethod$handle2$1> continuation) {
        super(2, continuation);
        this.$extra = map;
        this.this$0 = c21411918k6;
        this.$params = interfaceC21296818Fv;
        this.$bulletContent = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XSetBulletContentStorageMethod$handle2$1(this.$extra, this.this$0, this.$params, this.$bulletContent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.XSetBulletContentStorageMethod$handle2$1$1", f = "XSetBulletContentStorageMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.XSetBulletContentStorageMethod$handle2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ShareMergeContext $shareMergeContext;
        public final /* synthetic */ Ref.ObjectRef<ShareMergeMsgDbModel> $shareMergeMsgDbModel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<ShareMergeMsgDbModel> objectRef, ShareMergeContext shareMergeContext, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$shareMergeMsgDbModel = objectRef;
            this.$shareMergeContext = shareMergeContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$shareMergeMsgDbModel, this.$shareMergeContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ShareMergeMsgDbModel shareMergeMsgDbModel = this.$shareMergeMsgDbModel.element;
                if (shareMergeMsgDbModel != null) {
                    if (this.$shareMergeContext.getOriginShareMergeMsgId() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C0MPJ.LIZIZ(z).LIZ(shareMergeMsgDbModel);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0160 A[PHI: r8
      0x0160: PHI (r8v3 boolean) = (r8v2 boolean), (r8v4 boolean) binds: [B:70:0x018d, B:61:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0194  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.XSetBulletContentStorageMethod$handle2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
