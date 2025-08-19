package com.ss.android.ugc.aweme.tools.infini.applytemplate.business;

import X.AbstractC771430U7u;
import X.C0U6Y;
import X.C1879050ytA;
import X.C1879250ytU;
import X.C1879260ytV;
import X.InterfaceC1876150yoU;
import X.InterfaceC1879230ytS;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CKDefaultApplyGenericTemplateAction extends AbstractC771430U7u {
    public final C1879050ytA LIZ;
    public final InterfaceC1879230ytS LIZIZ;
    public final CreationData LIZJ;
    public final C0U6Y LIZLLL;
    public final Lazy LJ;

    @Override // X.AbstractC771430U7u
    public final ArrayList<TrackChangeInfo> LIZJ() {
        TaskStatus taskStatus;
        long j;
        InterfaceC1876150yoU interfaceC1876150yoU = (InterfaceC1876150yoU) this.LJ.getValue();
        C1879050ytA c1879050ytA = this.LIZ;
        String template_id = null;
        ArrayList<TrackChangeInfo> arrayListLJIIJ = interfaceC1876150yoU.LJIIJ(c1879050ytA.LIZ, null, c1879050ytA.LIZIZ);
        if (arrayListLJIIJ == null) {
            return null;
        }
        Status status = Status.REMOVE_SUCCESS;
        GenericTemplate genericTemplate = this.LIZ.LIZ;
        if (genericTemplate.getTask() != null) {
            TaskStatus task = genericTemplate.getTask();
            Intrinsics.checkNotNull(task);
            j = 0;
            taskStatus = TaskStatus.LIZ(task, 0L, false, status, false, false, null, 0L, false, null, 32759);
        } else {
            j = 0;
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            }
            taskStatus = new TaskStatus(0L, template_id, false, status, false, C1879260ytV.LIZ(this.LIZLLL), null, 0L, true, null, false, false, false, false, 0);
        }
        ThreadExtensionKt.LIZLLL(j, new ALambdaS311S0300000_37(new C1879250ytU(taskStatus), this.LIZ.LIZ, this, 34));
        return arrayListLJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0107  */
    @Override // X.AbstractC771430U7u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKDefaultApplyGenericTemplateAction.LIZ():void");
    }

    public CKDefaultApplyGenericTemplateAction(C1879050ytA params, InterfaceC1879230ytS callback, CreationData creationData, C0U6Y scene) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = params;
        this.LIZIZ = callback;
        this.LIZJ = creationData;
        this.LIZLLL = scene;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(680));
    }
}
