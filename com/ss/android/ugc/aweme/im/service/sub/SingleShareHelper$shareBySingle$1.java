package com.ss.android.ugc.aweme.im.service.sub;

import X.C1745020vOz;
import X.C399210FeG;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.share.model.SingleShareMsgConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.service.sub.SingleShareHelper$shareBySingle$1", f = "SingleShareHelper.kt", i = {1, 2}, l = {95, 112, 115}, m = "invokeSuspend", n = {"index$iv", "index$iv"}, s = {"I$0", "I$0"})
/* loaded from: classes6.dex */
public final class SingleShareHelper$shareBySingle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ SingleShareMsgConfig $msgConfig;
    public final /* synthetic */ Function2<C399210FeG, Integer, Unit> $share;
    public final /* synthetic */ SharePackage $sharePackage;
    public final /* synthetic */ IMContact $targetImContact;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleShareHelper$shareBySingle$1(SingleShareMsgConfig singleShareMsgConfig, IMContact iMContact, Context context, SharePackage sharePackage, Function2<? super C399210FeG, ? super Integer, Unit> function2, Continuation<? super SingleShareHelper$shareBySingle$1> continuation) {
        super(2, continuation);
        this.$msgConfig = singleShareMsgConfig;
        this.$targetImContact = iMContact;
        this.$context = context;
        this.$sharePackage = sharePackage;
        this.$share = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SingleShareHelper$shareBySingle$1 singleShareHelper$shareBySingle$1 = new SingleShareHelper$shareBySingle$1(this.$msgConfig, this.$targetImContact, this.$context, this.$sharePackage, this.$share, continuation);
        singleShareHelper$shareBySingle$1.L$0 = obj;
        return singleShareHelper$shareBySingle$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.service.sub.SingleShareHelper$shareBySingle$1$1", f = "SingleShareHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.service.sub.SingleShareHelper$shareBySingle$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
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
                C1745020vOz.LJII(this.$context, R.string.__res_0x7f1144a3, 0, 12);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.service.sub.SingleShareHelper$shareBySingle$1$2", f = "SingleShareHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.service.sub.SingleShareHelper$shareBySingle$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ SingleShareMsgConfig $msgConfig;
        public final /* synthetic */ List<C399210FeG> $targetMoleShareLuggageList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<C399210FeG> list, SingleShareMsgConfig singleShareMsgConfig, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$targetMoleShareLuggageList = list;
            this.$msgConfig = singleShareMsgConfig;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$targetMoleShareLuggageList, this.$msgConfig, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$targetMoleShareLuggageList.size() < this.$msgConfig.getList().size()) {
                    i = R.string.__res_0x7f1144a5;
                } else {
                    i = R.string.__res_0x7f114964;
                }
                C1745020vOz.LJII(this.$context, i, 0, 12);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006c -> B:8:0x0021). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.service.sub.SingleShareHelper$shareBySingle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
