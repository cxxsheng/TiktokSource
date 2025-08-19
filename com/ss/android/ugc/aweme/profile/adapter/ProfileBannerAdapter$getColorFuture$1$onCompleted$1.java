package com.ss.android.ugc.aweme.profile.adapter;

import X.C373370Edg;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1", f = "ProfileBannerAdapter.kt", i = {0, 0, 0}, l = {129}, m = "invokeSuspend", n = {"cacheColor", "now", "isMySelf"}, s = {"L$0", "J$0", "Z$0"})
/* loaded from: classes54.dex */
public final class ProfileBannerAdapter$getColorFuture$1$onCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ Ref.ObjectRef<C373370Edg<Integer>> $colorFuture;
    public final /* synthetic */ UrlModel $urlModel;
    public final /* synthetic */ User $user;
    public long J$0;
    public Object L$0;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ ProfileBannerAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileBannerAdapter$getColorFuture$1$onCompleted$1(UrlModel urlModel, User user, Ref.ObjectRef<C373370Edg<Integer>> objectRef, ProfileBannerAdapter profileBannerAdapter, Bitmap bitmap, Continuation<? super ProfileBannerAdapter$getColorFuture$1$onCompleted$1> continuation) {
        super(2, continuation);
        this.$urlModel = urlModel;
        this.$user = user;
        this.$colorFuture = objectRef;
        this.this$0 = profileBannerAdapter;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileBannerAdapter$getColorFuture$1$onCompleted$1(this.$urlModel, this.$user, this.$colorFuture, this.this$0, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1$1", f = "ProfileBannerAdapter.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        public final /* synthetic */ Bitmap $bitmap;
        public final /* synthetic */ boolean $isMySelf;
        public final /* synthetic */ String $uri;
        public int label;
        public final /* synthetic */ ProfileBannerAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProfileBannerAdapter profileBannerAdapter, Bitmap bitmap, String str, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = profileBannerAdapter;
            this.$bitmap = bitmap;
            this.$uri = str;
            this.$isMySelf = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$bitmap, this.$uri, this.$isMySelf, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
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
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
                C03441 c03441 = new C03441(this.this$0, this.$bitmap, this.$uri, this.$isMySelf, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, c03441, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1$1$1", f = "ProfileBannerAdapter.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ boolean $isMySelf;
            public final /* synthetic */ String $uri;
            public int label;
            public final /* synthetic */ ProfileBannerAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03441(ProfileBannerAdapter profileBannerAdapter, Bitmap bitmap, String str, boolean z, Continuation<? super C03441> continuation) {
                super(2, continuation);
                this.this$0 = profileBannerAdapter;
                this.$bitmap = bitmap;
                this.$uri = str;
                this.$isMySelf = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03441(this.this$0, this.$bitmap, this.$uri, this.$isMySelf, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00e8 A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    Method dump skipped, instructions count: 241
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1.AnonymousClass1.C03441.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r2 = r16
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r5 = 1
            if (r0 == 0) goto L61
            if (r0 != r5) goto Lb1
            boolean r11 = r15.Z$0
            long r0 = r15.J$0
            java.lang.Object r7 = r15.L$0
            kotlin.ResultKt.throwOnFailure(r2)
        L16:
            r4 = r2
        L17:
            kotlin.jvm.internal.Ref$ObjectRef<X.0Edg<java.lang.Integer>> r2 = r15.$colorFuture
            T r2 = r2.element
            X.0Edg r2 = (X.C373370Edg) r2
            r2.LIZJ = r4
            kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r2 = r2.LIZ
            if (r2 == 0) goto L26
            r2.invoke(r4)
        L26:
            java.lang.String r8 = "cal_color_consume"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r6 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            java.lang.String r0 = "duration"
            r6.appendParam(r0, r2)
            if (r7 != 0) goto L5f
            r1 = 0
        L39:
            java.lang.String r0 = "from_cache"
            r6.appendParam(r0, r1)
            if (r4 != 0) goto L41
            r5 = 0
        L41:
            java.lang.String r0 = "result"
            r6.appendParam(r0, r5)
            java.lang.String r0 = "is_self"
            r6.appendParam(r0, r11)
            java.util.Map r9 = r6.builder()
            java.lang.String r10 = "com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter"
            java.lang.String r11 = "com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1"
            java.lang.String r12 = "invokeSuspend"
            java.lang.String r13 = "(Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5f:
            r1 = 1
            goto L39
        L61:
            kotlin.ResultKt.throwOnFailure(r2)
            long r0 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r15.$urlModel
            java.lang.String r10 = r2.getUri()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r2 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r3 = r2.getCurUserId()
            com.ss.android.ugc.aweme.profile.model.User r2 = r15.$user
            java.lang.String r2 = r2.getUid()
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            java.lang.Integer r4 = X.C1008230cEc.LIZ(r10, r11)
            if (r4 != 0) goto Lae
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskSettings.LIZIZ
            java.lang.Object r2 = r2.getValue()
            X.0FU2 r2 = (X.C0FU2) r2
            long r2 = r2.LIZJ()
            com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1$1 r7 = new com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1$1
            com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter r8 = r15.this$0
            android.graphics.Bitmap r9 = r15.$bitmap
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)
            r15.L$0 = r4
            r15.J$0 = r0
            r15.Z$0 = r11
            r15.label = r5
            java.lang.Object r2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r2, r7, r15)
            if (r2 != r6) goto Lab
            return r6
        Lab:
            r7 = r4
            goto L16
        Lae:
            r7 = r4
            goto L17
        Lb1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1$onCompleted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
