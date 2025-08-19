package com.ss.android.ugc.aweme.tools.infini.applytemplate.handler;

import X.AbstractC771170U6u;
import X.C0SHF;
import X.C0U6I;
import X.C429880Gmd;
import X.C771070U6k;
import X.C771410U7s;
import X.InterfaceC771450U7w;
import android.content.Context;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.ss.android.ugc.aweme.property.TemplateFollowSupportCropHighLightTime;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CKTemplateFeatureHandler implements InterfaceC771450U7w {
    public final CreationData LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final C0SHF LIZJ;
    public final Context LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U7H
        };
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return TemplateFollowSupportCropHighLightTime.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:21:0x0060, B:23:0x006c, B:25:0x0072, B:59:0x0105, B:61:0x0119, B:70:0x0131, B:73:0x016e, B:27:0x0078, B:29:0x007e, B:31:0x008a, B:32:0x008e, B:67:0x0126, B:39:0x00b3, B:41:0x00bf, B:42:0x00c3, B:44:0x00c9, B:46:0x00e0, B:47:0x00e4, B:49:0x00ea, B:51:0x00ee, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0102, B:68:0x012b, B:33:0x0094, B:35:0x00a2, B:36:0x00a6, B:38:0x00af), top: B:81:0x0060 }] */
    @Override // X.InterfaceC771450U7w, X.C0U79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C771410U7s r12) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.handler.CKTemplateFeatureHandler.LIZ(X.0U7s):void");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009c A[PHI: r12
      0x009c: PHI (r12v3 java.util.ArrayList<com.bytedance.creationkit.jni.NPDynamicSlotInfo>) = 
      (r12v1 java.util.ArrayList<com.bytedance.creationkit.jni.NPDynamicSlotInfo>)
      (r12v5 java.util.ArrayList<com.bytedance.creationkit.jni.NPDynamicSlotInfo>)
     binds: [B:53:0x0124, B:33:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJII(com.bytedance.creationkit.domainservice.model.MaterialFeatureBean r13, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.handler.CKTemplateFeatureHandler.LJII(com.bytedance.creationkit.domainservice.model.MaterialFeatureBean, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel, boolean):java.util.List");
    }

    public CKTemplateFeatureHandler(CreationData creationData, InfiniWindowsPreviewApi windowsPreviewApi, C0SHF c0shf, Context context) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(windowsPreviewApi, "windowsPreviewApi");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = creationData;
        this.LIZIZ = windowsPreviewApi;
        this.LIZJ = c0shf;
        this.LIZLLL = context;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(523));
    }
}
