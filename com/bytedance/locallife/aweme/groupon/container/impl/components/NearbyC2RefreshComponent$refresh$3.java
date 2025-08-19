package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.C973460bKX;
import X.C973590bKk;
import X.C975700bO9;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$3", f = "NearbyC2RefreshComponent.kt", i = {0}, l = {369, 390, 395, 399}, m = "invokeSuspend", n = {"event"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshComponent$refresh$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C973460bKX>, Object> {
    public final /* synthetic */ HomepageRefreshParams $homepageRefreshParams;
    public final /* synthetic */ C973590bKk<C975700bO9> $params;
    public final /* synthetic */ Ref.IntRef $prerenderType;
    public Object L$0;
    public int label;
    public final /* synthetic */ NearbyC2RefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshComponent$refresh$3(C973590bKk<C975700bO9> c973590bKk, HomepageRefreshParams homepageRefreshParams, NearbyC2RefreshComponent nearbyC2RefreshComponent, Ref.IntRef intRef, Continuation<? super NearbyC2RefreshComponent$refresh$3> continuation) {
        super(2, continuation);
        this.$params = c973590bKk;
        this.$homepageRefreshParams = homepageRefreshParams;
        this.this$0 = nearbyC2RefreshComponent;
        this.$prerenderType = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshComponent$refresh$3(this.$params, this.$homepageRefreshParams, this.this$0, this.$prerenderType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C973460bKX> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refresh$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
