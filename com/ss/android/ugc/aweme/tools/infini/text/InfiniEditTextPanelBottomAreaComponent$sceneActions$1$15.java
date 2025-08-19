package com.ss.android.ugc.aweme.tools.infini.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$15 extends FunctionReferenceImpl implements Function3<String, Boolean, Boolean, Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$15(Object obj) {
        super(3, obj, InfiniEditTextPanelBottomAreaComponent.class, "mobTextPanelComplete", "mobTextPanelComplete(Ljava/lang/String;ZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool, Boolean bool2) {
        invoke(str, bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.String r16, boolean r17, boolean r18) {
        /*
            r15 = this;
            java.lang.String r0 = "p0"
            r8 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r5 = r15.receiver
            com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r5 = (com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent) r5
            X.0SPH r0 = r5.B0()
            r2 = 0
            if (r0 == 0) goto La2
            X.0Qyv r0 = r0.Y6()
            if (r0 == 0) goto La2
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La2
            java.lang.String r7 = "clip_edit_page"
        L26:
            boolean r0 = r5.w1()
            if (r0 == 0) goto L46
            X.0SjL r0 = r5.G
            if (r0 == 0) goto La0
            X.0ShE r0 = r0.L
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto La0
            java.util.List r0 = r0.getTextList()
        L3c:
            java.lang.String r0 = X.C741020SvJ.LIZ(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L56
        L46:
            X.0SuY r0 = r5.N0()
            java.lang.String r0 = r0.Na()
            if (r0 == 0) goto L57
            int r0 = r0.length()
            if (r0 <= 0) goto L57
        L56:
            r2 = 1
        L57:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6 = r5.getCreationData()
            boolean r9 = r5.w1()
            X.0SuY r0 = r5.N0()
            boolean r10 = r0.yi1()
            if (r2 == 0) goto L9d
            java.lang.String r13 = "1"
        L6b:
            X.0SjL r0 = r5.G
            boolean r14 = com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt.LJ(r0)
            r12 = r18
            r11 = r17
            com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt.LJIILL(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r4 = r0.getEditReportModel()
            kotlin.Triple r3 = new kotlin.Triple
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r11)
            X.0SuY r0 = r5.N0()
            boolean r0 = r0.yi1()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3.<init>(r2, r1, r0)
            r4.setTextStickerInput(r3)
            return
        L9d:
            java.lang.String r13 = "0"
            goto L6b
        La0:
            r0 = 0
            goto L3c
        La2:
            java.lang.String r7 = "video_edit_page"
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent$sceneActions$1$15.invoke(java.lang.String, boolean, boolean):void");
    }
}
