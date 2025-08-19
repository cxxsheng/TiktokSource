package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.AbstractC1879070ytC;
import X.AbstractC1879160ytL;
import X.C1879060ytB;
import X.C2268221DjV;
import X.C731830SgU;
import X.InterfaceC1879140ytJ;
import androidx.lifecycle.LifecycleOwner;
import bytekn.foundation.logger.Log;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback;
import com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback;
import com.bytedance.creationkit.jni.NPMaterial;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateCustomInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS156S0400000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Job;

/* loaded from: classes32.dex */
public final class ApplyGenericTemplateActionWithProcess extends AbstractC1879070ytC {
    public final C1879060ytB LIZ;
    public final InterfaceC1879140ytJ LIZIZ;
    public Job LIZJ;
    public boolean LIZLLL;
    public NPPreprocessParams LJ;
    public final Lazy LJFF;
    public long LJI;

    @Override // X.AbstractC1879070ytC
    public final C1879060ytB LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC1879070ytC
    public final NPPreprocessParams LIZJ() {
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0177  */
    /* JADX WARN: Type inference failed for: r3v36, types: [T, java.util.ArrayList] */
    @Override // X.AbstractC1879070ytC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess.LIZLLL():void");
    }

    public final void LJI(GenericTemplate genericTemplate, AbstractC1879160ytL abstractC1879160ytL) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(abstractC1879160ytL, genericTemplate, this, 38));
    }

    public ApplyGenericTemplateActionWithProcess(C1879060ytB params, InterfaceC1879140ytJ interfaceC1879140ytJ) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = interfaceC1879140ytJ;
        this.LIZLLL = true;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(683));
    }

    @Override // X.AbstractC1879070ytC
    public final ArrayList<TrackChangeInfo> LJ(GenericTemplate genericTemplate, GenericTemplate genericTemplate2) {
        Status status;
        Job job = this.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        TaskStatus task = this.LIZ.LIZIZ.getTask();
        if (task != null && (status = task.getStatus()) != null && status.compareTo(Status.PREPROCESS_START) < 0) {
            C731830SgU c731830SgU = C731830SgU.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ApplyGenericTemplate status=");
            sb.append(status);
            sb.append(", return");
            c731830SgU.LJIIJ(StringBuilderCache.release(sb));
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(this, Status.REMOVE_SUCCESS, 111));
            return null;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(this, Status.REMOVE_START, 111));
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        if (genericTemplate == null) {
            genericTemplate = this.LIZ.LIZIZ;
        }
        ArrayList<TrackChangeInfo> arrayListLJJIZ = appGenericTemplateService.LJJIZ(genericTemplate, genericTemplate2, this.LIZ.LIZJ);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(this, Status.REMOVE_SUCCESS, 111));
        return arrayListLJJIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJFF(final ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, final GenericTemplate genericTemplate, String str, NPApplyTarget nPApplyTarget, Ref.ObjectRef objectRef) {
        final String template_id;
        String template_id2;
        LifecycleOwner lifecycleOwnerInvoke;
        applyGenericTemplateActionWithProcess.getClass();
        applyGenericTemplateActionWithProcess.LJI = System.currentTimeMillis();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(genericTemplate, applyGenericTemplateActionWithProcess, 113));
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        TaskStatus taskStatusLIZ = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        NPPreprocessParams nPPreprocessParams = new NPPreprocessParams(true, true, str, new NPGenericTemplatePreprocessMaterialCallback() { // from class: X.0ytP
            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
            public final void onProgress(float f) {
                super.onProgress(f);
                C731830SgU c731830SgU = C731830SgU.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ApplyGenericTemplate-- apply template:preprocess : ");
                sb.append(template_id);
                sb.append(" progress: ");
                sb.append(f);
                c731830SgU.LJIIJ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
            public final void onSuccess(boolean z, ArrayList<NPMaterial> arrayList) {
                Status status;
                super.onSuccess(z, arrayList);
                C731830SgU c731830SgU = C731830SgU.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ApplyGenericTemplate-- apply template:preprocess success: ");
                sb.append(template_id);
                c731830SgU.LJIIJ(StringBuilderCache.release(sb));
                ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess2 = applyGenericTemplateActionWithProcess;
                GenericTemplate genericTemplate2 = genericTemplate;
                C1879060ytB c1879060ytB = applyGenericTemplateActionWithProcess2.LIZ;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = c1879060ytB.LJ;
                if (editEffectPanelPerfMonitor != null) {
                    editEffectPanelPerfMonitor.LJJIIJZLJL(c1879060ytB.LIZIZ, System.currentTimeMillis() - applyGenericTemplateActionWithProcess2.LJI);
                }
                TaskStatus task = genericTemplate2.getTask();
                if (task != null) {
                    status = task.getStatus();
                } else {
                    status = null;
                }
                if (status == Status.PREPROCESS_TIMEOUT) {
                    C1879060ytB c1879060ytB2 = applyGenericTemplateActionWithProcess2.LIZ;
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2 = c1879060ytB2.LJ;
                    if (editEffectPanelPerfMonitor2 != null) {
                        editEffectPanelPerfMonitor2.LJJIIZ(c1879060ytB2.LIZIZ, false);
                        return;
                    }
                    return;
                }
                C1879060ytB c1879060ytB3 = applyGenericTemplateActionWithProcess2.LIZ;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitor3 = c1879060ytB3.LJ;
                if (editEffectPanelPerfMonitor3 != null) {
                    editEffectPanelPerfMonitor3.LJJIIZ(c1879060ytB3.LIZIZ, true);
                }
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(genericTemplate2, applyGenericTemplateActionWithProcess2, 109));
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
            public final void onFailure(ArrayList<NPMaterial> arrayList, NPError nPError) {
                Integer numValueOf;
                String msg;
                super.onFailure(arrayList, nPError);
                C731830SgU c731830SgU = C731830SgU.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ApplyGenericTemplate-- apply template:preprocess fail: ");
                sb.append(template_id);
                sb.append(' ');
                Status status = null;
                if (nPError != null) {
                    numValueOf = Integer.valueOf(nPError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                if (nPError != null) {
                    msg = nPError.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                c731830SgU.LJIIJ(StringBuilderCache.release(sb));
                if (nPError != null && (nPError.getCode() == -999 || nPError.getCode() == -1000)) {
                    return;
                }
                ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess2 = applyGenericTemplateActionWithProcess;
                GenericTemplate genericTemplate2 = genericTemplate;
                applyGenericTemplateActionWithProcess2.getClass();
                Log.INSTANCE.d("applyGenericTemplate", "preprocessFail");
                C1879060ytB c1879060ytB = applyGenericTemplateActionWithProcess2.LIZ;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = c1879060ytB.LJ;
                if (editEffectPanelPerfMonitor != null) {
                    editEffectPanelPerfMonitor.LJJIIZ(c1879060ytB.LIZIZ, false);
                }
                C1879060ytB c1879060ytB2 = applyGenericTemplateActionWithProcess2.LIZ;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2 = c1879060ytB2.LJ;
                if (editEffectPanelPerfMonitor2 != null) {
                    editEffectPanelPerfMonitor2.LJJIIJZLJL(c1879060ytB2.LIZIZ, System.currentTimeMillis() - applyGenericTemplateActionWithProcess2.LJI);
                }
                TaskStatus task = genericTemplate2.getTask();
                if (task != null) {
                    status = task.getStatus();
                }
                if (status == Status.PREPROCESS_TIMEOUT) {
                    return;
                }
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(genericTemplate2, applyGenericTemplateActionWithProcess2, 108));
            }
        });
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyGenericTemplate-- apply template: preprocess start : ");
        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            template_id2 = genericTemplateModel2.getTemplate_id();
        } else {
            template_id2 = null;
        }
        sb.append(template_id2);
        c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        applyGenericTemplateActionWithProcess.LJ = nPPreprocessParams;
        if (EnableGenericTemplateCustomInfo.LIZ()) {
            Function0<LifecycleOwner> function0 = applyGenericTemplateActionWithProcess.LIZ.LJI;
            if (function0 != null) {
                lifecycleOwnerInvoke = function0.invoke();
            } else {
                lifecycleOwnerInvoke = null;
            }
            CreationData creationData = applyGenericTemplateActionWithProcess.LIZ.LIZ;
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            nPPreprocessParams.setCustomInfoPreprocessDelegate(new OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1(lifecycleOwnerInvoke, creationData));
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        long jLJIILIIL = AppGenericTemplateService.LIZ.LJIILIIL(genericTemplate, nPApplyTarget, new NPGenericTemplateApplyCallback() { // from class: X.0ytG
            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onDiffCompletion(ArrayList<TrackChangeInfo> arrayList) {
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.LIZ(arrayList);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onFailure(NPError nPError) {
                Status status;
                TaskStatus task = this.LIZ.LIZ.LIZIZ.getTask();
                if (task != null) {
                    status = task.getStatus();
                } else {
                    status = null;
                }
                if (status == Status.PREPROCESS_TIMEOUT) {
                    return;
                }
                ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess2 = this.LIZ;
                GenericTemplate genericTemplate2 = applyGenericTemplateActionWithProcess2.LIZ.LIZIZ;
                Job job = applyGenericTemplateActionWithProcess2.LIZJ;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(genericTemplate2, applyGenericTemplateActionWithProcess2, nPError, 37));
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.LIZLLL(nPError);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onProgress(float f) {
                Status status;
                TaskStatus task = this.LIZ.LIZ.LIZIZ.getTask();
                if (task != null) {
                    status = task.getStatus();
                } else {
                    status = null;
                }
                if (status == Status.PREPROCESS_TIMEOUT) {
                    return;
                }
                if (f == 0.0f) {
                    ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess2 = this.LIZ;
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(applyGenericTemplateActionWithProcess2.LIZ.LIZIZ, applyGenericTemplateActionWithProcess2, 112));
                }
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.onProgress(f);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onSuccess(NPApplyTarget nPApplyTarget2, ArrayList<TrackChangeInfo> arrayList) {
                Status status;
                TaskStatus task = this.LIZ.LIZ.LIZIZ.getTask();
                if (task != null) {
                    status = task.getStatus();
                } else {
                    status = null;
                }
                if (status == Status.PREPROCESS_TIMEOUT) {
                    return;
                }
                ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess2 = this.LIZ;
                GenericTemplate genericTemplate2 = applyGenericTemplateActionWithProcess2.LIZ.LIZIZ;
                Job job = applyGenericTemplateActionWithProcess2.LIZJ;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS156S0400000_37(genericTemplate2, (GenericTemplate) applyGenericTemplateActionWithProcess2, (ApplyGenericTemplateActionWithProcess) nPApplyTarget2, (NPApplyTarget) arrayList, (ArrayList<TrackChangeInfo>) 10));
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.LJ(nPApplyTarget2, arrayList);
                }
            }
        }, nPPreprocessParams, (ArrayList) objectRef.element);
        TaskStatus task = genericTemplate.getTask();
        if (task != null) {
            taskStatusLIZ = TaskStatus.LIZ(task, jLJIILIIL, false, null, false, false, null, 0L, false, null, 32766);
        }
        genericTemplate.setTask(taskStatusLIZ);
    }
}
