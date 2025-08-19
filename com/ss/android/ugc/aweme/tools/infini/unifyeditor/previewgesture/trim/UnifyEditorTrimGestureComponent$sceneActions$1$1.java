package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.trim;

import X.C680150QfK;
import X.C724850SOq;
import X.InterfaceC732090Sgu;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorTrimGestureComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public UnifyEditorTrimGestureComponent$sceneActions$1$1(Object obj) {
        super(0, obj, UnifyEditorTrimGestureComponent.class, "onSingleClick", "onSingleClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UnifyEditorTrimGestureComponent unifyEditorTrimGestureComponent = (UnifyEditorTrimGestureComponent) this.receiver;
        C680150QfK c680150QfK = unifyEditorTrimGestureComponent.c;
        KProperty<?>[] kPropertyArr = UnifyEditorTrimGestureComponent.g;
        InterfaceC732090Sgu interfaceC732090SguLLII = ((InfiniWindowsPreviewApi) c680150QfK.getValue(unifyEditorTrimGestureComponent, kPropertyArr[1])).r5().getEditor().LJIIJ().LLII(C724850SOq.LIZ(((InfiniWindowsPreviewApi) unifyEditorTrimGestureComponent.c.getValue(unifyEditorTrimGestureComponent, kPropertyArr[1])).fc1()));
        if (((InfiniWindowsPreviewApi) unifyEditorTrimGestureComponent.c.getValue(unifyEditorTrimGestureComponent, kPropertyArr[1])).isPlaying()) {
            UnifyEditorMobHelper.LJIIJ((CreationData) unifyEditorTrimGestureComponent.d.getValue(unifyEditorTrimGestureComponent, kPropertyArr[2]), interfaceC732090SguLLII.getResourceInfo().getSecond().intValue(), interfaceC732090SguLLII.getPlayDuration(), false, "general", "view");
            unifyEditorTrimGestureComponent.s0().SN0(null, UnifyEditorApi.PausePreviewReason.PAUSE_CLICK);
            return;
        }
        UnifyEditorMobHelper.LJIIJ((CreationData) unifyEditorTrimGestureComponent.d.getValue(unifyEditorTrimGestureComponent, kPropertyArr[2]), interfaceC732090SguLLII.getResourceInfo().getSecond().intValue(), interfaceC732090SguLLII.getPlayDuration(), true, "general", "view");
        unifyEditorTrimGestureComponent.s0().HH0(null, "");
    }
}
