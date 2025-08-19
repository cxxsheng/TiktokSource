package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.C1DRD;
import X.C2260271DSc;
import X.C2274291DtI;
import X.C744300T1l;
import Y.ACListenerS250S0200000_17;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<NativeTextContentData, Unit> {
    public EditTextInputUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "clickComplete", "clickComplete(Lcom/ss/android/ugc/aweme/nativetext/NativeTextContentData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NativeTextContentData nativeTextContentData) {
        invoke2(nativeTextContentData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NativeTextContentData p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        editTextInputUIComponent.getClass();
        if (C744300T1l.LJIIZILJ(p0.getContentOfEachLine()).length() > 140 && editTextInputUIComponent.s1() && !editTextInputUIComponent.w) {
            editTextInputUIComponent.w = true;
            Context contextLJFF = C2274291DtI.LJFF(editTextInputUIComponent);
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LJIILLIIL = false;
            c2260271DSc.LIZIZ = "输入超过140字";
            c2260271DSc.LIZ = "可能会影响模板效果，要继续吗？";
            c1drd.LIZ("取消", new DialogInterface.OnClickListener() { // from class: X.0StG
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            c1drd.LIZIZ("继续", new ACListenerS250S0200000_17(editTextInputUIComponent, p0, 1));
            CreativeStyleDialogFactory.LIZ(contextLJFF, 4041, c1drd).show();
            return;
        }
        editTextInputUIComponent.p1().LI(p0);
        editTextInputUIComponent.LJJLIIIIJ(false);
    }
}
