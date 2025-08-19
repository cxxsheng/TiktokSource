package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creationkit.jni.INPPreprocessCustomInfoDelegate;
import com.bytedance.creationkit.jni.NPCustomRequestInfo;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.template.TemplateMob;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 extends INPPreprocessCustomInfoDelegate {
    public Long LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(502));
    public final /* synthetic */ LifecycleOwner LIZLLL;

    @Override // com.bytedance.creationkit.jni.INPPreprocessCustomInfoDelegate
    public final void start(NPCustomRequestInfo requestInfo) {
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        this.LIZ = Long.valueOf(System.currentTimeMillis());
        super.start(requestInfo);
    }

    public OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1(LifecycleOwner lifecycleOwner, CreationData creationData) {
        this.LIZLLL = lifecycleOwner;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS537S0200000_12(lifecycleOwner, creationData, 86));
    }

    @Override // com.bytedance.creationkit.jni.INPPreprocessCustomInfoDelegate
    public final void finish(NPCustomRequestInfo requestInfo, NPError nPError) {
        boolean z;
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Long l = this.LIZ;
        if (l != null) {
            long jLongValue = l.longValue();
            String templateID = requestInfo.getTemplateID();
            Intrinsics.checkNotNullExpressionValue(templateID, "getTemplateID(...)");
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (nPError == null) {
                z = true;
            } else {
                z = false;
            }
            CreativeMonitorExperiment.LJII("template_request_custom_info_duration", new OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$mobTemplateRequestCustomInfo$1(jCurrentTimeMillis, "all", z, templateID));
        }
        if (nPError == null) {
            TemplateMob.LJ(0, null);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(nPError.getCode());
            sb.append(" + ");
            sb.append(nPError.getMsg());
            TemplateMob.LJ(1, StringBuilderCache.release(sb));
        }
        super.finish(requestInfo, nPError);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    @Override // com.bytedance.creationkit.jni.INPPreprocessCustomInfoDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestCustomInfoResults(com.bytedance.creationkit.jni.NPCustomRequestInfo r18, java.util.ArrayList<com.bytedance.creationkit.jni.NPCustomSlotInfo> r19, com.bytedance.creationkit.jni.INPPreprocessCustomInfoCallback r20) {
        /*
            r17 = this;
            java.lang.String r0 = "requestInfo"
            r8 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "customInfos"
            r6 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "requestCallback"
            r7 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r3 = "info_sticker"
            boolean r0 = com.ss.android.ugc.aweme.template.TemplateMob.LJ
            r5 = 0
            if (r0 != 0) goto L82
            java.util.Map<java.lang.String, java.util.List<X.0Gf2>> r1 = com.ss.android.ugc.aweme.template.TemplateMob.LIZ     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = com.ss.android.ugc.aweme.template.TemplateMob.LIZIZ     // Catch: java.lang.Throwable -> L6f
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L6f
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L6d
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L6f
        L2e:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L6b
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Throwable -> L6f
            r0 = r4
            X.0Gf2 r0 = (X.C425170Gf2) r0     // Catch: java.lang.Throwable -> L6f
            java.lang.String r1 = r0.LIZ     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "generate_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L2e
        L45:
            X.0Gf2 r4 = (X.C425170Gf2) r4     // Catch: java.lang.Throwable -> L6f
            if (r4 == 0) goto L6d
            X.0L4K r2 = new X.0L4K     // Catch: java.lang.Throwable -> L6f
            r0 = 2047(0x7ff, float:2.868E-42)
            r2.<init>(r5, r5, r0)     // Catch: java.lang.Throwable -> L6f
            r2.LIZ = r3     // Catch: java.lang.Throwable -> L6f
            r0 = -1
            r2.LJ = r0     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = com.ss.android.ugc.aweme.template.TemplateMob.LIZIZ     // Catch: java.lang.Throwable -> L6f
            r2.LIZ(r0)     // Catch: java.lang.Throwable -> L6f
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L6f
            r2.LIZJ = r0     // Catch: java.lang.Throwable -> L6f
            java.util.Map<java.lang.String, X.0L4K> r0 = r4.LJI     // Catch: java.lang.Throwable -> L6f
            r0.put(r3, r2)     // Catch: java.lang.Throwable -> L6f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
        L67:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6f
            goto L82
        L6b:
            r4 = r5
            goto L45
        L6d:
            r0 = r5
            goto L67
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.tem.TemplateMob"
            java.lang.String r0 = "startInfoStickerRequest"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L82:
            r9 = r17
            androidx.lifecycle.LifecycleOwner r0 = r9.LIZLLL
            if (r0 == 0) goto Lb5
            androidx.lifecycle.LifecycleCoroutineScope r11 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            if (r11 == 0) goto Lb5
        L8e:
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            r0 = 1
            kotlinx.coroutines.CompletableJob r0 = kotlinx.coroutines.SupervisorKt.SupervisorJob$default(r5, r0, r5)
            kotlin.coroutines.CoroutineContext r2 = r1.plus(r0)
            kotlinx.coroutines.CoroutineExceptionHandler$Key r1 = kotlinx.coroutines.CoroutineExceptionHandler.Key
            X.0Kr7 r0 = new X.0Kr7
            r0.<init>(r1, r7, r8)
            kotlin.coroutines.CoroutineContext r12 = r2.plus(r0)
            r10 = 0
            com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2 r5 = new com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2
            r5.<init>(r6, r7, r8, r9, r10)
            r15 = 2
            r13 = r10
            r14 = r5
            r16 = r10
            kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
            return
        Lb5:
            kotlinx.coroutines.CoroutineScope r11 = kotlinx.coroutines.CoroutineScopeKt.MainScope()
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1.requestCustomInfoResults(com.bytedance.creationkit.jni.NPCustomRequestInfo, java.util.ArrayList, com.bytedance.creationkit.jni.INPPreprocessCustomInfoCallback):void");
    }
}
