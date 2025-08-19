package com.ss.android.ugc.aweme.ecommerce.im.choosemedia;

import X.C2268221DjV;
import X.C431150Gog;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity$handleMediaChosen$2", f = "ECommerceIMMediaChooseActivity.kt", i = {}, l = {212, 220}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ECommerceIMMediaChooseActivity$handleMediaChosen$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $imageDir;
    public final /* synthetic */ List<C431150Gog> $imageList;
    public final /* synthetic */ List<C431150Gog> $videoList;
    public int label;
    public final /* synthetic */ ECommerceIMMediaChooseActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceIMMediaChooseActivity$handleMediaChosen$2(List<C431150Gog> list, String str, ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity, List<C431150Gog> list2, Continuation<? super ECommerceIMMediaChooseActivity$handleMediaChosen$2> continuation) {
        super(2, continuation);
        this.$videoList = list;
        this.$imageDir = str;
        this.this$0 = eCommerceIMMediaChooseActivity;
        this.$imageList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECommerceIMMediaChooseActivity$handleMediaChosen$2(this.$videoList, this.$imageDir, this.this$0, this.$imageList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity$handleMediaChosen$2$1", f = "ECommerceIMMediaChooseActivity.kt", i = {0, 0}, l = {215}, m = "invokeSuspend", n = {"it", "coverFile"}, s = {"L$2", "L$3"})
    /* renamed from: com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity$handleMediaChosen$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $imageDir;
        public final /* synthetic */ List<C431150Gog> $videoList;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<C431150Gog> list, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$videoList = list;
            this.$imageDir = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$videoList, this.$imageDir, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0062 -> B:6:0x0020). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                java.lang.String r6 = "getAbsolutePath(...)"
                r5 = 1
                if (r0 == 0) goto L65
                if (r0 != r5) goto L74
                java.lang.Object r8 = r9.L$3
                java.io.File r8 = (java.io.File) r8
                java.lang.Object r2 = r9.L$2
                X.0Gog r2 = (X.C431150Gog) r2
                java.lang.Object r4 = r9.L$1
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r3 = r9.L$0
                java.lang.String r3 = (java.lang.String) r3
                kotlin.ResultKt.throwOnFailure(r10)
            L20:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r0 = r10.booleanValue()
                if (r0 == 0) goto L32
                java.lang.String r0 = r8.getAbsolutePath()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
                r2.LIZJ(r0)
            L32:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L71
                java.lang.Object r2 = r4.next()
                X.0Gog r2 = (X.C431150Gog) r2
                java.io.File r8 = new java.io.File
                java.lang.String r0 = ".jpg"
                java.lang.String r0 = X.C431270Gos.LIZ(r0)
                r8.<init>(r3, r0)
                java.lang.String r1 = r2.LIZIZ()
                java.lang.String r0 = r8.getAbsolutePath()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
                r9.L$0 = r3
                r9.L$1 = r4
                r9.L$2 = r2
                r9.L$3 = r8
                r9.label = r5
                java.lang.Object r10 = X.C428810Gku.LIZ(r1, r0, r9)
                if (r10 != r7) goto L20
                return r7
            L65:
                kotlin.ResultKt.throwOnFailure(r10)
                java.util.List<X.0Gog> r0 = r9.$videoList
                java.lang.String r3 = r9.$imageDir
                java.util.Iterator r4 = r0.iterator()
                goto L32
            L71:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L74:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity$handleMediaChosen$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity$handleMediaChosen$2$2", f = "ECommerceIMMediaChooseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity$handleMediaChosen$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<C431150Gog> $imageList;
        public final /* synthetic */ List<C431150Gog> $videoList;
        public int label;
        public final /* synthetic */ ECommerceIMMediaChooseActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity, List<C431150Gog> list, List<C431150Gog> list2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = eCommerceIMMediaChooseActivity;
            this.$imageList = list;
            this.$videoList = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$imageList, this.$videoList, continuation);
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
                ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity = this.this$0;
                Intent intent = new Intent();
                List<C431150Gog> list = this.$imageList;
                List<C431150Gog> list2 = this.$videoList;
                ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity2 = this.this$0;
                intent.putExtra("key.media.choose.result", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) list2)));
                intent.putExtra("is_original", eCommerceIMMediaChooseActivity2.a);
                eCommerceIMMediaChooseActivity.setResult(-1, intent);
                this.this$0.finish();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$videoList, this.$imageDir, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$imageList, this.$videoList, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
