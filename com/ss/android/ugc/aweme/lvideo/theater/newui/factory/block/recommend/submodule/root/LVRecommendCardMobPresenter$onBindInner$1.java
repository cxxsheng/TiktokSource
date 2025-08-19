package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.root;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.root.LVRecommendCardMobPresenter$onBindInner$1", f = "LVRecommendCardMobPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVRecommendCardMobPresenter$onBindInner$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ LVRecommendCardMobPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVRecommendCardMobPresenter$onBindInner$1(LVRecommendCardMobPresenter lVRecommendCardMobPresenter, Continuation<? super LVRecommendCardMobPresenter$onBindInner$1> continuation) {
        super(2, continuation);
        this.this$0 = lVRecommendCardMobPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVRecommendCardMobPresenter$onBindInner$1 lVRecommendCardMobPresenter$onBindInner$1 = new LVRecommendCardMobPresenter$onBindInner$1(this.this$0, continuation);
        lVRecommendCardMobPresenter$onBindInner$1.Z$0 = ((Boolean) obj).booleanValue();
        return lVRecommendCardMobPresenter$onBindInner$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c8 A[PHI: r18 r19
      0x01c8: PHI (r18v3 java.lang.String) = (r18v2 java.lang.String), (r18v11 java.lang.String), (r18v11 java.lang.String) binds: [B:129:0x01c4, B:58:0x00d5, B:60:0x00d9] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r19v2 java.lang.Integer) = (r19v1 java.lang.Integer), (r19v10 java.lang.Integer), (r19v10 java.lang.Integer) binds: [B:129:0x01c4, B:58:0x00d5, B:60:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ce A[PHI: r18 r19 r20
      0x01ce: PHI (r18v4 java.lang.String) = (r18v3 java.lang.String), (r18v10 java.lang.String), (r18v10 java.lang.String) binds: [B:132:0x01ca, B:63:0x00e3, B:65:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x01ce: PHI (r19v3 java.lang.Integer) = (r19v2 java.lang.Integer), (r19v9 java.lang.Integer), (r19v9 java.lang.Integer) binds: [B:132:0x01ca, B:63:0x00e3, B:65:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x01ce: PHI (r20v2 java.lang.Long) = (r20v1 java.lang.Long), (r20v8 java.lang.Long), (r20v8 java.lang.Long) binds: [B:132:0x01ca, B:63:0x00e3, B:65:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d3 A[PHI: r11 r18 r19 r20
      0x01d3: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String), (r11v5 java.lang.String) binds: [B:135:0x01cf, B:68:0x00ed, B:70:0x00f1] A[DONT_GENERATE, DONT_INLINE]
      0x01d3: PHI (r18v5 java.lang.String) = (r18v4 java.lang.String), (r18v9 java.lang.String), (r18v9 java.lang.String) binds: [B:135:0x01cf, B:68:0x00ed, B:70:0x00f1] A[DONT_GENERATE, DONT_INLINE]
      0x01d3: PHI (r19v4 java.lang.Integer) = (r19v3 java.lang.Integer), (r19v8 java.lang.Integer), (r19v8 java.lang.Integer) binds: [B:135:0x01cf, B:68:0x00ed, B:70:0x00f1] A[DONT_GENERATE, DONT_INLINE]
      0x01d3: PHI (r20v3 java.lang.Long) = (r20v2 java.lang.Long), (r20v7 java.lang.Long), (r20v7 java.lang.Long) binds: [B:135:0x01cf, B:68:0x00ed, B:70:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01d8 A[PHI: r10 r11 r18 r19 r20
      0x01d8: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String), (r10v4 java.lang.String) binds: [B:138:0x01d4, B:73:0x00f7, B:75:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String), (r11v4 java.lang.String) binds: [B:138:0x01d4, B:73:0x00f7, B:75:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r18v6 java.lang.String) = (r18v5 java.lang.String), (r18v8 java.lang.String), (r18v8 java.lang.String) binds: [B:138:0x01d4, B:73:0x00f7, B:75:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r19v5 java.lang.Integer) = (r19v4 java.lang.Integer), (r19v7 java.lang.Integer), (r19v7 java.lang.Integer) binds: [B:138:0x01d4, B:73:0x00f7, B:75:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r20v4 java.lang.Long) = (r20v3 java.lang.Long), (r20v6 java.lang.Long), (r20v6 java.lang.Long) binds: [B:138:0x01d4, B:73:0x00f7, B:75:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb A[PHI: r11 r18 r19 r20
      0x00eb: PHI (r11v5 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String) binds: [B:135:0x01cf, B:66:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r18v9 java.lang.String) = (r18v4 java.lang.String), (r18v10 java.lang.String) binds: [B:135:0x01cf, B:66:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r19v8 java.lang.Integer) = (r19v3 java.lang.Integer), (r19v9 java.lang.Integer) binds: [B:135:0x01cf, B:66:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r20v7 java.lang.Long) = (r20v2 java.lang.Long), (r20v8 java.lang.Long) binds: [B:135:0x01cf, B:66:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.root.LVRecommendCardMobPresenter$onBindInner$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
