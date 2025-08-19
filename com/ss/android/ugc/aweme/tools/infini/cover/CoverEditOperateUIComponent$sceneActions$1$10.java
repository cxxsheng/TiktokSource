package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C1DRD;
import X.C2274291DtI;
import X.C756760Tfb;
import X.C762030To6;
import X.C817760Vvn;
import X.InterfaceC428000Gjb;
import Y.ACListenerS251S0200000_18;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverEditOperateUIComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<AspectRatio, Unit> {
    public CoverEditOperateUIComponent$sceneActions$1$10(Object obj) {
        super(1, obj, CoverEditOperateUIComponent.class, "changeRatio", "changeRatio(Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/preview/ratio/AspectRatio;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AspectRatio aspectRatio) {
        invoke2(aspectRatio);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AspectRatio p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) this.receiver;
        if (coverEditOperateUIComponent.D0().LIZIZ(coverEditOperateUIComponent.I0().r5().getData(), DataDiff$Stage.COVER_EDIT, C756760Tfb.LIZIZ)) {
            Context contextLJFF = C2274291DtI.LJFF(coverEditOperateUIComponent);
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = C817760Vvn.LJFF(R.string.__res_0x7f1162d8);
            c1drd.LIZ.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f1162d7);
            c1drd.LIZIZ(C817760Vvn.LJFF(R.string.__res_0x7f1162d6), new ACListenerS251S0200000_18(p0, coverEditOperateUIComponent, 4));
            c1drd.LIZ(C817760Vvn.LJFF(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0To7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(contextLJFF, 1903, c1drd);
            coverEditOperateUIComponent.E = interfaceC428000GjbLIZ;
            if (interfaceC428000GjbLIZ != null) {
                interfaceC428000GjbLIZ.show();
                return;
            }
            return;
        }
        coverEditOperateUIComponent.D.setValue(new C762030To6(p0, true));
    }
}
