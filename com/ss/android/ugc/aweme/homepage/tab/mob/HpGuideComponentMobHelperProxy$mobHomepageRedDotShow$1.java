package com.ss.android.ugc.aweme.homepage.tab.mob;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageRedDotShow$1", f = "HpGuideComponentMobHelperProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class HpGuideComponentMobHelperProxy$mobHomepageRedDotShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $bizExtraMobParams;
    public final /* synthetic */ String $bizId;
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ String $dotNumber;
    public final /* synthetic */ String $dotText;
    public final /* synthetic */ String $dotType;
    public final /* synthetic */ int $downgradeType;
    public final /* synthetic */ Map<String, Object> $extraMobParams;
    public final /* synthetic */ boolean $isTabVisible;
    public final /* synthetic */ long $showTime;
    public final /* synthetic */ String $tabId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HpGuideComponentMobHelperProxy$mobHomepageRedDotShow$1(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, long j, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Continuation<? super HpGuideComponentMobHelperProxy$mobHomepageRedDotShow$1> continuation) {
        super(2, continuation);
        this.$tabId = str;
        this.$bizId = str2;
        this.$dotType = str3;
        this.$dotText = str4;
        this.$dotNumber = str5;
        this.$componentId = str6;
        this.$downgradeType = i;
        this.$isTabVisible = z;
        this.$showTime = j;
        this.$extraMobParams = map;
        this.$bizExtraMobParams = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HpGuideComponentMobHelperProxy$mobHomepageRedDotShow$1(this.$tabId, this.$bizId, this.$dotType, this.$dotText, this.$dotNumber, this.$componentId, this.$downgradeType, this.$isTabVisible, this.$showTime, this.$extraMobParams, this.$bizExtraMobParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: all -> 0x004a, PHI: r1
      0x0036: PHI (r1v33 java.lang.String) = (r1v32 java.lang.String), (r1v34 java.lang.String) binds: [B:13:0x0031, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x004a, blocks: (B:12:0x002d, B:16:0x0036, B:18:0x003c, B:19:0x003f, B:21:0x0044), top: B:84:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa A[Catch: all -> 0x00c0, PHI: r1
      0x00aa: PHI (r1v28 java.lang.String) = (r1v27 java.lang.String), (r1v29 java.lang.String) binds: [B:40:0x00a5, B:42:0x00a8] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00c0, blocks: (B:39:0x00a1, B:43:0x00aa, B:45:0x00b0, B:46:0x00b3, B:50:0x00ba), top: B:82:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01df  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageRedDotShow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
