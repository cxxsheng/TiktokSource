package com.ss.android.ugc.aweme.tools.infini.applytemplate.handler;

import X.AbstractC770990U6c;
import X.AbstractC771170U6u;
import X.C0U6I;
import X.C429880Gmd;
import X.C758030The;
import X.C771070U6k;
import X.C771150U6s;
import X.C771410U7s;
import X.InterfaceC771450U7w;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CKTemplateHashTagHandler implements InterfaceC771450U7w {
    public final Lazy LIZ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U7B
        };
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.LIZJ instanceof AbstractC770990U6c;
    }

    public CKTemplateHashTagHandler(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(creationData, 417));
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        CKGenericTemplateModel genericTemplateModel = config.LIZJ.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            ((C758030The) this.LIZ.getValue()).LIZ(genericTemplateModel);
        }
        C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, null);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        ((C758030The) this.LIZ.getValue()).LIZJ();
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, null);
    }
}
