package com.bytedance.ies.ugc.aweme.classroom.manager;

import com.bytedance.classroom.hostapi.ClassroomSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DeskShortcutManager {
    public static final DeskShortcutManager LIZ = new DeskShortcutManager();
    public static final String LIZIZ;
    public static boolean LIZJ;

    static {
        String deskSchema;
        ClassroomSettings.KnowledgeSchema knowledgeSchema = ClassroomSettings.INSTANCE.getKnowledgeSchema();
        if (knowledgeSchema == null || (deskSchema = knowledgeSchema.getDeskSchema()) == null) {
            deskSchema = "aweme://hunter_popup/?surl=https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/ies/ep/resource/knowledge_main_lynx/add_desktop_shortcut_popup/template.js&channel=knowledge_main_lynx&bundle=add_desktop_shortcut_popup/template.js";
        }
        String strConcat = deskSchema.concat("&source=study_end&is_hunter=1&popup_enter_type=bottom&radius=50&close_by_gesture=0&drag_back=0&page_name=course_play_detail_page");
        Intrinsics.checkNotNullExpressionValue(strConcat, "toString(...)");
        LIZIZ = strConcat;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager$checkShortcutDialogFrequency$1
            if (r0 == 0) goto L20
            r4 = r6
            com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager$checkShortcutDialogFrequency$1 r4 = (com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager$checkShortcutDialogFrequency$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L26
            goto L49
        L20:
            com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager$checkShortcutDialogFrequency$1 r4 = new com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager$checkShortcutDialogFrequency$1
            r4.<init>(r5, r6)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZ     // Catch: java.lang.Throwable -> L6d
            com.bytedance.ies.ugc.aweme.classroom.bean.CheckConditionScene r0 = com.bytedance.ies.ugc.aweme.classroom.bean.CheckConditionScene.LEAVE_AWEME_CLASS     // Catch: java.lang.Throwable -> L6d
            r4.label = r1     // Catch: java.lang.Throwable -> L6d
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi$RealApi r1 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZIZ()     // Catch: java.lang.Throwable -> L6d
            int r0 = r0.getScene()     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r3 = r1.checkFastEntranceWindowCondition(r0, r4)     // Catch: java.lang.Throwable -> L6d
            if (r3 != r2) goto L4c
            return r2
        L49:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L6d
        L4c:
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse r3 = (com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse) r3     // Catch: java.lang.Throwable -> L6d
            kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r3.getData()     // Catch: java.lang.Throwable -> L6d
            X.01M4 r0 = (X.C01M4) r0     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L6b
            java.lang.Boolean r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L6b
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L6d
        L63:
            com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager.LIZJ = r0     // Catch: java.lang.Throwable -> L6d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6d
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6d
            goto L80
        L6b:
            r0 = 0
            goto L63
        L6d:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cla.man.des5"
            java.lang.String r2 = "chsho8difre"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L80:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
