package com.ss.android.ugc.aweme.tools.infini.core;

import X.C0SKI;
import X.C417930GKe;
import X.C760450TlY;
import X.C760460TlZ;
import X.C762520Tot;
import X.C767430Two;
import X.InterfaceC756950Tfu;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateEditor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.CutsameResourceHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.core.project.EditKitProjectOptimized;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniProject;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class InfiniProjectLegacyKt {
    public static final C760450TlY LIZIZ() {
        return new C760450TlY((InfiniProjectLegacyKt$getInfiniPackConfig$1) new Function5<InfiniPack, PackComposer, Pair<? extends Integer, ? extends Integer>, CreationData, InfiniPackData, NLEModel>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt$getInfiniPackConfig$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:56:0x013b  */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v13 */
            /* JADX WARN: Type inference failed for: r1v14 */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v17 */
            /* JADX WARN: Type inference failed for: r1v18 */
            /* JADX WARN: Type inference failed for: r1v19 */
            /* JADX WARN: Type inference failed for: r1v8, types: [X.0Rzp, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ com.bytedance.ies.nle.editor_jni.NLEModel invoke(com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack r9, com.ss.android.ugc.aweme.services.composer.editor.PackComposer r10, kotlin.Pair<? extends java.lang.Integer, ? extends java.lang.Integer> r11, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r12, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r13) {
                /*
                    Method dump skipped, instructions count: 339
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt$getInfiniPackConfig$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }, (InfiniProjectLegacyKt$getInfiniPackConfig$2) new Function3<InfiniPack, CreationData, InfiniPackData, NLEModel>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt$getInfiniPackConfig$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ NLEModel invoke(InfiniPack infiniPack, CreationData creationData, InfiniPackData infiniPackData) {
                NLEModel nLEModelLJIIIZ;
                NLEModel nLEModelLJIIIZ2;
                InfiniPack pack = infiniPack;
                CreationData creationData2 = creationData;
                InfiniPackData data = infiniPackData;
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(data, "data");
                NLEEditor nLEEditor = new NLEEditor();
                C417930GKe.LIZ(creationData2, data);
                NLEError nLEErrorLJIILIIL = nLEEditor.LJIILIIL(data.getNleString());
                ToolsLogger toolsLogger = ToolsLogger.LIZ;
                C767430Two c767430Two = C767430Two.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Pack(");
                sb.append(pack.hashCode());
                sb.append(").restore | NLEEditor restore retCode ");
                sb.append(nLEErrorLJIILIIL);
                toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
                NLEError nLEError = NLEError.SUCCESS;
                if (nLEErrorLJIILIIL == nLEError) {
                    NLEModel nLEModelLJIIIZ3 = nLEEditor.LJIIIZ();
                    NLEMediaPublicJniJNI.NLERenderResourceUtil_setNLEResourceNecessary(NLEModel.LJJJJL(nLEModelLJIIIZ3), nLEModelLJIIIZ3, 2L, -1000L);
                    NLEModel nLEModelLJIIIZ4 = nLEEditor.LJIIIZ();
                    if (nLEModelLJIIIZ4 != null && nLEModelLJIIIZ4.LJJJLL() != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Pack(");
                        sb2.append(pack.hashCode());
                        sb2.append(").restore | restore by NLEEditor SUCCESS");
                        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb2));
                        nLEModelLJIIIZ2 = nLEEditor.LJIIIZ();
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Pack(");
                        sb3.append(pack.hashCode());
                        sb3.append(").restore | NLEEditor restore mainTrack null ");
                        sb3.append(nLEEditor.LJIIIZ());
                        toolsLogger.LIZIZ(c767430Two, StringBuilderCache.release(sb3));
                        toolsLogger.LIZJ(c767430Two, "Pack(" + pack.hashCode() + ").restore | nleJson: " + data.getNleString());
                        C762520Tot.LIZIZ(creationData2, nLEEditor);
                        toolsLogger.LIZIZ(c767430Two, "Pack(" + pack.hashCode() + ").restore | NLEEditor/NleTemplateEditor tryRestoreByTemplate result " + nLEEditor.LJIIIZ());
                        nLEModelLJIIIZ2 = nLEEditor.LJIIIZ();
                    }
                } else {
                    CutsameResourceHelper.LIZ();
                    NLETemplateEditor nLETemplateEditor = new NLETemplateEditor();
                    NLEError nLEErrorLJIILIIL2 = nLETemplateEditor.LJIILIIL(data.getNleString());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Pack(");
                    sb4.append(pack.hashCode());
                    sb4.append(").restore | NLETemplateEditor restore retCode ");
                    sb4.append(nLEErrorLJIILIIL2);
                    toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb4));
                    if (nLEErrorLJIILIIL2 == nLEError && (nLEModelLJIIIZ = nLETemplateEditor.LJIIIZ()) != null && nLEModelLJIIIZ.LJJJLL() != null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Pack(");
                        sb5.append(pack.hashCode());
                        sb5.append(").restore | restore by NLETemplateEditor SUCCESS");
                        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb5));
                        nLEModelLJIIIZ2 = nLETemplateEditor.LJIIIZ();
                    } else {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Pack(");
                        sb6.append(pack.hashCode());
                        sb6.append(").restore | NleTemplateEditor restore mainTrack null  ");
                        sb6.append(nLETemplateEditor.LJIIIZ());
                        toolsLogger.LIZIZ(c767430Two, StringBuilderCache.release(sb6));
                        toolsLogger.LIZJ(c767430Two, "Pack(" + pack.hashCode() + ").restore | nleJson: " + data.getNleString());
                        C762520Tot.LIZIZ(creationData2, nLEEditor);
                        toolsLogger.LIZIZ(c767430Two, "Pack(" + pack.hashCode() + ").restore | NLEEditor/NleTemplateEditor tryRestoreByTemplate result " + nLEEditor.LJIIIZ());
                        nLEModelLJIIIZ2 = nLEEditor.LJIIIZ();
                    }
                }
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "let(...)");
                return nLEModelLJIIIZ2;
            }
        });
    }

    public static final InterfaceC756950Tfu LIZ(CreationData creationData, C0SKI c0ski) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (EditKitProjectOptimized.LIZ()) {
            return new InfiniProjectDelegateNew(new InfiniProject(new C760460TlZ(new ALambdaS491S0200000_18(new Ref.ObjectRef(), (Ref.ObjectRef<Boolean>) creationData, (CreationData) 164), LIZIZ(), c0ski), creationData));
        }
        return new InfiniProjectDelegateOld(creationData);
    }
}
