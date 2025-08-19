package com.ss.android.ugc.aweme.feed.model.filter;

import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedRecommendBigCardProcessor#insertCustomData", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarDataCustomInsertHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler", f = "FamiliarDataCustomInsertHandler.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_6}, m = "handle", n = {"chain"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FamiliarDataCustomInsertHandler.this.handle(null, this);
        }
    }

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0050 -> B:21:0x005e). Please report as a decompilation issue!!! */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList>, com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel<X.InterfaceC1020390cYE>> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler.AnonymousClass1
            if (r0 == 0) goto L78
            r5 = r8
            com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler$handle$1 r5 = (com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L78
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r0 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 1
            r2 = 2
            if (r1 == 0) goto L28
            if (r1 == r3) goto L53
            if (r1 != r2) goto L7e
            kotlin.ResultKt.throwOnFailure(r0)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r0)
            com.ss.android.ugc.aweme.feed.model.FamiliarRefactor r1 = com.ss.android.ugc.aweme.feed.model.FamiliarRefactor.INSTANCE
            java.lang.String r0 = "custom insert"
            com.ss.android.ugc.aweme.feed.model.FamiliarRefactor.LIZ(r1, r6, r0)
            java.util.List r0 = com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt.LIZ()
            java.util.Iterator r1 = r0.iterator()
        L3a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r0 = r1.next()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.L$0 = r7
            r5.L$1 = r1
            r5.label = r3
            java.lang.Object r0 = r0.invoke(r7, r5)
            if (r0 != r4) goto L5e
            return r4
        L53:
            java.lang.Object r1 = r5.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r7 = r5.L$0
            X.0cY9 r7 = (X.InterfaceC1020340cY9) r7
            kotlin.ResultKt.throwOnFailure(r0)
        L5e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3a
            java.lang.Object r1 = r7.request()
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.label = r2
            java.lang.Object r0 = r7.LIZ(r1, r5)
            if (r0 != r4) goto L25
            return r4
        L78:
            com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler$handle$1 r5 = new com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler$handle$1
            r5.<init>(r8)
            goto L12
        L7e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L86:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
