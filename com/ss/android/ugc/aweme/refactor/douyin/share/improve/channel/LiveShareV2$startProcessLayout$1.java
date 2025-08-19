package com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel;

import X.C524500Kar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.LiveShareV2$startProcessLayout$1", f = "LiveShareV2.kt", i = {}, l = {129, 131, 143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LiveShareV2$startProcessLayout$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<DynamicLayout, String, Unit> $callback;
    public final /* synthetic */ LiveSharePackage $liveSharePackage;
    public final /* synthetic */ String $postscript;
    public int label;
    public final /* synthetic */ C524500Kar this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveShareV2$startProcessLayout$1(C524500Kar c524500Kar, LiveSharePackage liveSharePackage, String str, Function2<? super DynamicLayout, ? super String, Unit> function2, Continuation<? super LiveShareV2$startProcessLayout$1> continuation) {
        super(2, continuation);
        this.this$0 = c524500Kar;
        this.$liveSharePackage = liveSharePackage;
        this.$postscript = str;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveShareV2$startProcessLayout$1(this.this$0, this.$liveSharePackage, this.$postscript, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.LiveShareV2$startProcessLayout$1$1", f = "LiveShareV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.LiveShareV2$startProcessLayout$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DmtToast>, Object> {
        public int label;
        public final /* synthetic */ C524500Kar this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C524500Kar c524500Kar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c524500Kar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DmtToast> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return DmtToast.makeNeutralToast(this.this$0.LIZ, "出现异常！");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.LiveShareV2$startProcessLayout$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
