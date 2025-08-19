package com.ss.android.ugc.aweme.tools.infini.applytemplate.component;

import X.AbstractC771170U6u;
import X.C0U79;
import X.C545170LJo;
import X.C771070U6k;
import X.C771410U7s;
import X.InterfaceC771450U7w;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CKTemplateApplyImpl$applyTemplateLifeCycle$2$1 implements C0U79 {
    public final /* synthetic */ CKTemplateApplyImpl LIZ;

    public CKTemplateApplyImpl$applyTemplateLifeCycle$2$1(CKTemplateApplyImpl cKTemplateApplyImpl) {
        this.LIZ = cKTemplateApplyImpl;
    }

    @Override // X.C0U79
    public final void LIZ(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS543S0200000_18(this.LIZ, config, 42));
    }

    @Override // X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS543S0200000_18(this.LIZ, config, 43));
    }

    @Override // X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS292S0300000_18(this.LIZ, (CKTemplateApplyImpl) config, (C771410U7s) arrayList, (ArrayList<TrackChangeInfo>) 43));
    }

    @Override // X.C0U79
    public final void LIZLLL(C771410U7s config, TaskStatus taskStatus) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS292S0300000_18(this.LIZ, config, taskStatus, 45));
    }

    @Override // X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS292S0300000_18(this.LIZ, config, nPError, 42));
    }

    @Override // X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS292S0300000_18(this.LIZ, (CKTemplateApplyImpl) config, (C771070U6k) arrayList, (ArrayList<TrackChangeInfo>) 44));
    }

    public static final void LJII(final C771410U7s c771410U7s, final List list, final int i, final ArrayList arrayList) {
        if (i < list.size() && i >= 0) {
            InterfaceC771450U7w interfaceC771450U7w = (InterfaceC771450U7w) list.get(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applySuccess execute ");
            AbstractC771170U6u scene = interfaceC771450U7w.getScene();
            Intrinsics.checkNotNullParameter(scene, "<this>");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[tag=");
            sb2.append(scene.LIZ);
            sb2.append(", async=");
            sb2.append(scene.LIZLLL);
            sb2.append(", applyPriority=");
            sb2.append(scene.LIZIZ);
            sb2.append(", removePriority=");
            sb2.append(scene.LIZJ);
            sb2.append(']');
            sb.append(StringBuilderCache.release(sb2));
            C545170LJo.LIZ(StringBuilderCache.release(sb));
            if (interfaceC771450U7w.getScene().LIZLLL) {
                c771410U7s.LIZLLL.LIZLLL = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.applytemplate.component.CKTemplateApplyImpl$applyTemplateLifeCycle$2$1$applySuccess$execute$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        c771410U7s.LIZLLL.getClass();
                        CKTemplateApplyImpl$applyTemplateLifeCycle$2$1.LJII(c771410U7s, list, i + 1, arrayList);
                        return Unit.INSTANCE;
                    }
                };
                interfaceC771450U7w.LIZJ(c771410U7s, arrayList);
            } else {
                interfaceC771450U7w.LIZJ(c771410U7s, arrayList);
                LJII(c771410U7s, list, i + 1, arrayList);
            }
        }
    }
}
