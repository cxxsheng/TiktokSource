package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C21443618pD;
import X.InterfaceC1728110uxi;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadAuthKeyConfigV2;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS5S0111000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes31.dex */
public final class UploadAuthKeyPreloadServiceLogical extends RipsServiceLogic {
    public final boolean LJIIZILJ() {
        Context context = (Context) getInjectionAware().LIZ(Context.class, null);
        if (context != null) {
            AhaUtil.Companion.getClass();
            if (NetworkUtils.isNetworkAvailable(context)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadAuthKeyPreloadServiceLogical(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1", f = "UploadAuthKeyPreloadServiceLogical.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6, MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_8, MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UploadAuthKeyPreloadServiceLogical.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$2", f = "UploadAuthKeyPreloadServiceLogical.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$2, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            public final /* synthetic */ Ref.IntRef $tryCount;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Ref.IntRef intRef, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$tryCount = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$tryCount, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$tryCount.element < 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boxing.boxBoolean(z);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ad A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                java.lang.String r6 = "UploadAuthKeyPreloadServiceLogical"
                r7 = 0
                r4 = 4
                r0 = 1
                r5 = 3
                r2 = 2
                if (r1 == 0) goto L1d
                if (r1 == r0) goto L2b
                if (r1 == r2) goto L3c
                if (r1 == r5) goto L4f
                if (r1 != r4) goto Lbc
                kotlin.ResultKt.throwOnFailure(r9)
            L1a:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L1d:
                kotlin.ResultKt.throwOnFailure(r9)
                r8.label = r0
                r0 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
                if (r0 != r3) goto L2e
                return r3
            L2b:
                kotlin.ResultKt.throwOnFailure(r9)
            L2e:
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical r0 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.this
                r8.label = r2
                r0.getClass()
                java.lang.Object r9 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.LJIILLIIL(r2, r7, r8)
                if (r9 != r3) goto L3f
                return r3
            L3c:
                kotlin.ResultKt.throwOnFailure(r9)
            L3f:
                if (r9 == 0) goto L5a
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical r0 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.this
                r8.label = r5
                r0.getClass()
                java.lang.Object r9 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.LJIILLIIL(r5, r7, r8)
                if (r9 != r3) goto L52
                return r3
            L4f:
                kotlin.ResultKt.throwOnFailure(r9)
            L52:
                if (r9 == 0) goto L5a
                java.lang.String r0 = "upload auth key already set"
                com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r6, r0)
                goto L1a
            L5a:
                kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
                r5.<init>()
                java.lang.String r0 = "upload auth key not set start to fetch"
                com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r6, r0)
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical r7 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.this
                com.ss.android.ugc.aweme.rips.InjectionAware r1 = r7.getInjectionAware()
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                r6 = 0
                java.lang.Object r1 = r1.LIZ(r0, r6)
                android.content.Context r1 = (android.content.Context) r1
                if (r1 == 0) goto Lba
                java.lang.String r0 = "connectivity"
                java.lang.Object r2 = r1.getSystemService(r0)
            L7b:
                boolean r0 = r2 instanceof android.net.ConnectivityManager
                if (r0 == 0) goto Lb8
                android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
            L81:
                int r1 = android.os.Build.VERSION.SDK_INT
                r0 = 26
                if (r1 < r0) goto Lae
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1 r0 = new com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1
                r0.<init>(r7, r2, r6)
                kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r0)
            L90:
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$invokeSuspend$$inlined$filter$1 r1 = new com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$invokeSuspend$$inlined$filter$1
                r1.<init>()
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$2 r0 = new com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$2
                r0.<init>(r5, r6)
                kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.takeWhile(r1, r0)
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3 r1 = new com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical r0 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.this
                r1.<init>(r5, r0)
                r8.label = r4
                java.lang.Object r0 = r2.collect(r1, r8)
                if (r0 != r3) goto L1a
                return r3
            Lae:
                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2 r0 = new com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2
                r0.<init>(r7, r6)
                kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r0)
                goto L90
            Lb8:
                r2 = r6
                goto L81
            Lba:
                r2 = r6
                goto L7b
            Lbc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3, reason: invalid class name */
        public static final class AnonymousClass3<T> implements FlowCollector {
            public final /* synthetic */ Ref.IntRef a;
            public final /* synthetic */ UploadAuthKeyPreloadServiceLogical b;

            public AnonymousClass3(Ref.IntRef intRef, UploadAuthKeyPreloadServiceLogical uploadAuthKeyPreloadServiceLogical) {
                this.a = intRef;
                this.b = uploadAuthKeyPreloadServiceLogical;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return LIZ(((Boolean) obj).booleanValue(), continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1
                    if (r0 == 0) goto L8a
                    r5 = r8
                    com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1 r5 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1) r5
                    int r2 = r5.label
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    r0 = r2 & r1
                    if (r0 == 0) goto L8a
                    int r2 = r2 - r1
                    r5.label = r2
                L12:
                    java.lang.Object r1 = r5.result
                    java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r5.label
                    r4 = 1
                    r3 = 3
                    if (r0 == 0) goto L5c
                    if (r0 != r4) goto L90
                    java.lang.Object r5 = r5.L$0
                    com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3 r5 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.AnonymousClass1.AnonymousClass3) r5
                    kotlin.ResultKt.throwOnFailure(r1)
                L27:
                    if (r1 != 0) goto L2a
                    r4 = 0
                L2a:
                    kotlin.jvm.internal.Ref$IntRef r0 = r5.a
                    int r2 = r0.element
                    X.0LpS r1 = X.C1866710yZG.LIZLLL()
                    X.0y7D r1 = (X.C1849320y7D) r1
                    java.lang.String r0 = "count"
                    r1.LJIL(r2, r0)
                    java.lang.String r0 = "is_success"
                    r1.LJIL(r4, r0)
                    java.util.Map r1 = r1.builder()
                    java.lang.String r0 = "upload_auth_key_preload"
                    X.C1866710yZG.LJFF(r0, r1)
                    if (r4 == 0) goto L50
                    kotlin.jvm.internal.Ref$IntRef r0 = r5.a
                    r0.element = r3
                L4d:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L50:
                    kotlin.jvm.internal.Ref$IntRef r2 = r5.a
                    int r1 = r2.element
                    int r0 = r1 + 1
                    r2.element = r0
                    kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                    goto L4d
                L5c:
                    kotlin.ResultKt.throwOnFailure(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "network available try to fetch auth key, count: "
                    r1.append(r0)
                    kotlin.jvm.internal.Ref$IntRef r0 = r6.a
                    int r0 = r0.element
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "UploadAuthKeyPreloadServiceLogical"
                    com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
                    com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical r0 = r6.b
                    r5.L$0 = r6
                    r5.label = r4
                    r0.getClass()
                    java.lang.Object r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.LJIILLIIL(r3, r4, r5)
                    if (r1 != r2) goto L88
                    return r2
                L88:
                    r5 = r6
                    goto L27
                L8a:
                    com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1 r5 = new com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1
                    r5.<init>(r6, r8)
                    goto L12
                L90:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical.AnonymousClass1.AnonymousClass3.LIZ(boolean, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }
    }

    public static Object LJIILLIIL(int i, boolean z, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C21443618pD.LIZ(i, 0, z).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS5S0111000_12(i, (int) z, (boolean) cancellableContinuationImpl, (CancellableContinuation<? super UploadAuthKeyConfigV2>) 0), 15), new AConsumerS123S0100000_36((Function1) new ALambdaS5S0111000_12(i, (int) z, (boolean) cancellableContinuationImpl, (CancellableContinuation<? super UploadAuthKeyConfigV2>) 1), 15));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
