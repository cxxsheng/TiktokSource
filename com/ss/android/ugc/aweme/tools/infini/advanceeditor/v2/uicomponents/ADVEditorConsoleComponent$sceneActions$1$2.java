package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SNM;
import X.C680150QfK;
import X.C711600Rox;
import X.C712140Rpp;
import X.C721270SAw;
import X.C722920SHf;
import X.C723060SHt;
import X.InterfaceC744940T3x;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.TransitionViewModel;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.ugc.android.editor.components.base.console.ConsoleItemType;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorConsoleComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function2<View, ConsoleItemType, Unit> {
    public ADVEditorConsoleComponent$sceneActions$1$2(Object obj) {
        super(2, obj, ADVEditorConsoleComponent.class, "onConsoleItemClick", "onConsoleItemClick(Landroid/view/View;Lcom/ss/ugc/android/editor/components/base/console/ConsoleItemType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, ConsoleItemType consoleItemType) {
        invoke2(view, consoleItemType);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0, ConsoleItemType p1) {
        long jLIZLLL;
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        String uuid;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ADVEditorConsoleComponent aDVEditorConsoleComponent = (ADVEditorConsoleComponent) this.receiver;
        NLEEditorContext nLEEditorContextF40 = aDVEditorConsoleComponent.t0().f40();
        InterfaceC744940T3x editModel = aDVEditorConsoleComponent.t0().getEditModel();
        String strBe1 = aDVEditorConsoleComponent.t0().Be1();
        String str = aDVEditorConsoleComponent.t0().to();
        if (p1 == ConsoleItemType.UNDO) {
            if (strBe1 != null && str != null) {
                NLECommit nLECommitLIZLLL = C722920SHf.LJIIIZ(nLEEditorContextF40).LJII().LIZLLL();
                if (nLECommitLIZLLL == null || (uuid = nLECommitLIZLLL.getUUID()) == null) {
                    uuid = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exec UNDO::currentCommitId = ");
                sb.append(uuid);
                C721270SAw.LIZIZ("Reshoot", StringBuilderCache.release(sb));
                if (TextUtils.equals(strBe1, uuid)) {
                    C722920SHf.LJIIIZ(nLEEditorContextF40).LJIJI(str, strBe1);
                }
            }
            ((UndoRedoApi) aDVEditorConsoleComponent.j.getValue(aDVEditorConsoleComponent, ADVEditorConsoleComponent.k[8])).Qx0();
            return;
        }
        if (p1 == ConsoleItemType.REDO) {
            ((UndoRedoApi) aDVEditorConsoleComponent.j.getValue(aDVEditorConsoleComponent, ADVEditorConsoleComponent.k[8])).mi0();
            return;
        }
        if (p1 == ConsoleItemType.PLAY) {
            C723060SHt c723060SHt = TransitionViewModel.Companion;
            C680150QfK c680150QfK = aDVEditorConsoleComponent.b;
            KProperty<?>[] kPropertyArr = ADVEditorConsoleComponent.k;
            FragmentActivity fragmentActivity = (FragmentActivity) c680150QfK.getValue(aDVEditorConsoleComponent, kPropertyArr[0]);
            c723060SHt.getClass();
            if (C723060SHt.LIZ(fragmentActivity).getHasShow()) {
                NLETrackSlot nLETrackSlotLJJIZ = aDVEditorConsoleComponent.t0().f40().getEditor().LJJIZ();
                if (nLETrackSlotLJJIZ != null && (nLESegmentTransitionLJJJLL = nLETrackSlotLJJIZ.LJJJLL()) != null) {
                    jLIZLLL = nLESegmentTransitionLJJJLL.LIZLLL();
                } else {
                    jLIZLLL = 0;
                }
                aDVEditorConsoleComponent.t0().f40().getEditor().LJI(jLIZLLL);
            } else {
                aDVEditorConsoleComponent.t0().f40().getEnvVariables().LIZIZ(Boolean.TRUE, "is_playing_in_full_screen", false);
                aDVEditorConsoleComponent.t0().f40().getPlayer().play();
                aDVEditorConsoleComponent.t0().f40().getPlayer().LJIIZILJ(null);
            }
            if (editModel != null) {
                Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContextF40);
                mapLIZ.put("click_type", "play");
                mapLIZ.put("is_full_screen", "0");
                mapLIZ.put("enter_from", C712140Rpp.LIZJ(AdvancedEditMobHelperKt.LIZIZ));
                AdvancedEditMobHelperKt.LJJJJ(editModel, mapLIZ);
            }
            p0.setContentDescription(((Context) aDVEditorConsoleComponent.b.getValue(aDVEditorConsoleComponent, kPropertyArr[0])).getString(R.string.__res_0x7f11036d));
            return;
        }
        if (p1 == ConsoleItemType.PAUSE) {
            aDVEditorConsoleComponent.pause();
            if (editModel != null) {
                Map<String, String> mapLIZ2 = C711600Rox.LIZ(nLEEditorContextF40);
                mapLIZ2.put("click_type", "stop");
                mapLIZ2.put("is_full_screen", "0");
                mapLIZ2.put("enter_from", C712140Rpp.LIZJ(AdvancedEditMobHelperKt.LIZIZ));
                AdvancedEditMobHelperKt.LJJJJ(editModel, mapLIZ2);
            }
            p0.setContentDescription(((Context) aDVEditorConsoleComponent.b.getValue(aDVEditorConsoleComponent, ADVEditorConsoleComponent.k[0])).getString(R.string.__res_0x7f11036e));
            return;
        }
        if (p1 != ConsoleItemType.FULL_SCREEN) {
            return;
        }
        if (editModel != null) {
            Map<String, String> mapLIZ3 = C711600Rox.LIZ(nLEEditorContextF40);
            mapLIZ3.put("to_status", "on");
            AdvancedEditMobHelperKt.LJJJIL(editModel, mapLIZ3);
        }
        ((C0SNM) aDVEditorConsoleComponent.i.getValue(aDVEditorConsoleComponent, ADVEditorConsoleComponent.k[7])).kd1();
    }
}
