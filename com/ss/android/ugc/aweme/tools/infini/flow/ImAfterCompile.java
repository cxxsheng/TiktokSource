package com.ss.android.ugc.aweme.tools.infini.flow;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class ImAfterCompile {
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0GlF] */
    public final void LIZIZ(CreationData creationData, final Function1<? super String, Unit> compileCallBack) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(compileCallBack, "compileCallBack");
        IMLog.i("mango/share, ImAfterCompile doComPile");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImAfterCompile$doComPile$1(this, creationData, new IFlowResultCallback() { // from class: X.0GlF
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "";
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(java.lang.String r5, com.ss.android.ugc.aweme.services.composer.FlowPage r6, java.lang.String r7, boolean r8, int r9, com.ss.android.ugc.aweme.services.composer.IFlowResult r10, java.lang.String r11) {
                /*
                    r4 = this;
                    java.lang.String r0 = "flowPage"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "actionTag"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "mediaSource"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    boolean r0 = r10 instanceof com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult
                    r3 = 0
                    if (r0 == 0) goto L97
                    com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult r10 = (com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult) r10
                    if (r10 == 0) goto L97
                    android.content.Context r0 = X.C765500Tth.LIZIZ()
                    kotlin.Pair r2 = com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResultKt.getCompileMediaPath(r10, r0)
                L20:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "ch.kb doCompile picPath "
                    r1.append(r0)
                    if (r2 == 0) goto L95
                    java.lang.Object r0 = r2.getFirst()
                    java.lang.String r0 = (java.lang.String) r0
                L31:
                    r1.append(r0)
                    java.lang.String r0 = " videoPath "
                    r1.append(r0)
                    if (r2 == 0) goto L93
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.String r0 = (java.lang.String) r0
                L41:
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 4
                    com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZIZ(r0, r3, r1)
                    if (r2 == 0) goto L90
                    java.lang.Object r0 = r2.getFirst()
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 == 0) goto L7b
                    int r0 = r0.length()
                    if (r0 <= 0) goto L7b
                    java.lang.Object r2 = r2.getFirst()
                    java.lang.String r2 = (java.lang.String) r2
                L62:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "mango/share, ImAfterCompile final callback... "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r1
                    r0.invoke(r2)
                    return
                L7b:
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 == 0) goto L90
                    int r0 = r0.length()
                    if (r0 <= 0) goto L90
                    java.lang.Object r2 = r2.getSecond()
                    java.lang.String r2 = (java.lang.String) r2
                    goto L62
                L90:
                    java.lang.String r2 = ""
                    goto L62
                L93:
                    r0 = r3
                    goto L41
                L95:
                    r0 = r3
                    goto L31
                L97:
                    r2 = r3
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C429020GlF.onResult(java.lang.String, com.ss.android.ugc.aweme.services.composer.FlowPage, java.lang.String, boolean, int, com.ss.android.ugc.aweme.services.composer.IFlowResult, java.lang.String):void");
            }
        }, FlowPage.EDITOR, "", null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0177  */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r24, X.C429020GlF r25, com.ss.android.ugc.aweme.services.composer.FlowPage r26, java.lang.String r27, kotlin.coroutines.Continuation r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.flow.ImAfterCompile.LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0GlF, com.ss.android.ugc.aweme.services.composer.FlowPage, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
