package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0XAI;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.MessageDanmakuCompat$handleMessageDanmakus$3", f = "MessageDanmakuCompat.kt", i = {1, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_4, 48, 54, IMOptSubThreadExperiment.ALL_OPEN, 69}, m = "invokeSuspend", n = {"isRelayDanmaku", "tr", "resp"}, s = {"I$0", "L$0", "L$1"})
/* loaded from: classes14.dex */
public final class MessageDanmakuCompat$handleMessageDanmakus$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends DanmakuStruct>>, Object> {
    public final /* synthetic */ DanmakuConfig $danmakuConfig;
    public final /* synthetic */ DanmakuParam $messageDanmaku;
    public final /* synthetic */ C0XAI $model;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDanmakuCompat$handleMessageDanmakus$3(DanmakuConfig danmakuConfig, C0XAI c0xai, DanmakuParam danmakuParam, Continuation<? super MessageDanmakuCompat$handleMessageDanmakus$3> continuation) {
        super(2, continuation);
        this.$danmakuConfig = danmakuConfig;
        this.$model = c0xai;
        this.$messageDanmaku = danmakuParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MessageDanmakuCompat$handleMessageDanmakus$3(this.$danmakuConfig, this.$model, this.$messageDanmaku, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends DanmakuStruct>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<DanmakuStruct>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<DanmakuStruct>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.MessageDanmakuCompat$handleMessageDanmakus$3$1", f = "MessageDanmakuCompat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.MessageDanmakuCompat$handleMessageDanmakus$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DanmakuConfig $danmakuConfig;
        public final /* synthetic */ C0XAI $model;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0XAI c0xai, DanmakuConfig danmakuConfig, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$model = c0xai;
            this.$danmakuConfig = danmakuConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$model, this.$danmakuConfig, continuation);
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
                IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                iDanmakuServiceLIZ.X(this.$model.getAweme(), this.$danmakuConfig.LIZ, this.$model.getEventType(), "liked_notification", null, true, true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(1:(1:(1:(1:(1:(3:9|10|11)(2:78|79))(3:81|82|83))(3:89|90|91))(11:12|92|39|40|45|(3:47|(1:67)(1:51)|(5:55|(3:57|(2:58|(2:60|(1:97)(1:98))(2:96|66))|(4:63|(1:65)|82|83))|68|(2:69|(2:71|(2:100|73)(1:101))(1:99))|(4:75|(1:77)|10|11)(1:102)))|(1:85)|86|(1:88)|90|91))(1:22))(4:13|(1:15)(1:21)|16|(2:18|(1:20)))|23|(1:25)(1:30)|26|(1:28)|29|94|31|(1:35)|36|(2:38|80)|40|45|(0)|(0)|86|(0)|90|91|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d2, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0195 A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.MessageDanmakuCompat$handleMessageDanmakus$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
