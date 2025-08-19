package com.ss.android.ugc.aweme.mix.preload;

import X.C0M1M;
import X.C0M2I;
import X.C0M2J;
import X.C1233480i5v;
import X.InterfaceC1882210yyG;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes6.dex */
public final class CompilationPreloadRequest implements InterfaceC1882210yyG<Object, Unit> {
    public final Lazy api$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(395));
    public int refreshCount;
    public int requestEpisodeBeforeCurrent;

    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        return true;
    }

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    public final MixDetailApi getApi() {
        return (MixDetailApi) this.api$delegate.getValue();
    }

    public CompilationPreloadRequest() {
        C0M2J c0m2j = C0M2I.LIZ;
        this.refreshCount = c0m2j.LIZJ();
        this.requestEpisodeBeforeCurrent = c0m2j.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    public final long getRefreshCursor(MixVideoParam mixVideoParam, MixStruct mixStruct) {
        long jLongValue;
        MixStatisStruct mixStatisStruct;
        long j;
        Long lValueOf = Long.valueOf(mixVideoParam.getEnterEpisodeNum());
        if (lValueOf.longValue() != 0) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = mixVideoParam.enterEpisode;
        }
        long j2 = jLongValue - 1;
        if (mixStruct != null && (mixStatisStruct = mixStruct.statis) != null) {
            long j3 = mixStatisStruct.updatedToEpisode;
            long j4 = j3 - j2;
            int i = this.refreshCount;
            int i2 = this.requestEpisodeBeforeCurrent;
            if (j4 < i - i2) {
                j = j3 - i;
            } else {
                j = j2 - i2;
            }
            return Math.max(j, 0L);
        }
        return Math.max(j2 - this.requestEpisodeBeforeCurrent, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* renamed from: preload, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void preload2(android.os.Bundle r11, kotlin.jvm.functions.Function1<? super java.lang.Class<java.lang.Object>, ? extends java.lang.Object> r12) {
        /*
            r10 = this;
            java.lang.String r0 = "create"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r2 = 0
            if (r11 == 0) goto L8d
            java.lang.String r0 = "EZ_SINGLETON_PAGE_KEY"
            java.lang.String r1 = r11.getString(r0)
            if (r1 == 0) goto L2c
            com.ss.android.ugc.aweme.detail.arch.EzSingletonManager r0 = com.ss.android.ugc.aweme.detail.arch.EzSingletonManager.INSTANCE
            java.util.concurrent.ConcurrentHashMap r0 = r0.getSingletonMapForKey()
            java.lang.Object r1 = r0.get(r1)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L8b
            java.lang.String r0 = "mix_video_list_params"
            java.lang.Object r3 = r1.get(r0)
        L24:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.mix.model.MixVideoParam
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r3 = (com.ss.android.ugc.aweme.mix.model.MixVideoParam) r3
            if (r3 != 0) goto L56
        L2c:
            java.lang.String r0 = "ezparam-page-kay"
            java.lang.String r1 = r11.getString(r0)
            if (r1 == 0) goto L8d
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r0 = X.C564150Lxi.a
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r0 = X.C564150Lxi.a
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L89
            java.lang.String r0 = com.ss.android.ugc.aweme.detail.param.DetailFeedParam.NAME
            java.lang.Object r1 = r1.get(r0)
        L48:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam r1 = (com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam) r1
            if (r1 == 0) goto L8d
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r3 = r1.getMixParam()
            if (r3 == 0) goto L8e
        L56:
            java.lang.String r1 = r3.getPreviousPage()
        L5a:
            java.lang.String r0 = "offline_active_download"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L86
            if (r3 == 0) goto L87
            java.lang.String r1 = r3.getPreviousPage()
        L68:
            java.lang.String r0 = "offline_mode"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L86
            if (r3 == 0) goto L86
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineScope r4 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            r5 = 0
            com.ss.android.ugc.aweme.mix.preload.CompilationPreloadRequest$preload$1$1 r7 = new com.ss.android.ugc.aweme.mix.preload.CompilationPreloadRequest$preload$1$1
            r7.<init>(r10, r3, r2)
            r8 = 3
            r6 = r5
            r9 = r5
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
        L86:
            return
        L87:
            r1 = r2
            goto L68
        L89:
            r1 = r2
            goto L48
        L8b:
            r3 = r2
            goto L24
        L8d:
            r3 = r2
        L8e:
            r1 = r2
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.preload.CompilationPreloadRequest.preload2(android.os.Bundle, kotlin.jvm.functions.Function1):void");
    }
}
