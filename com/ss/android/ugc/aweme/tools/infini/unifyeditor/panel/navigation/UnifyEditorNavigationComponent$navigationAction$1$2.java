package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation;

import X.C1395270mIs;
import X.C2274291DtI;
import X.C764350Trq;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorNavigationComponent$navigationAction$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public UnifyEditorNavigationComponent$navigationAction$1$2(Object obj) {
        super(0, obj, UnifyEditorNavigationComponent.class, "onConfirmClick", "onConfirmClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UnifyEditorNavigationComponent unifyEditorNavigationComponent = (UnifyEditorNavigationComponent) this.receiver;
        for (InterfaceC741680SwN interfaceC741680SwN : ((InfiniWindowsPreviewApi) unifyEditorNavigationComponent.f.getValue(unifyEditorNavigationComponent, UnifyEditorNavigationComponent.k[1])).Ae().LJJIJLIJ()) {
            if (interfaceC741680SwN.getPlayDuration() < 1000) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b4f1, C2274291DtI.LJ(unifyEditorNavigationComponent));
                return;
            } else if (interfaceC741680SwN.getPlayDuration() > 3600000) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b4f0, C2274291DtI.LJ(unifyEditorNavigationComponent));
                return;
            }
        }
        if (((C764350Trq) unifyEditorNavigationComponent.t0().yf0().getValue()).LIZ == UnifyEditorApi.Function.CROP) {
            ((UnifyEditorCropPreviewApi) unifyEditorNavigationComponent.g.getValue(unifyEditorNavigationComponent, UnifyEditorNavigationComponent.k[2])).kw0(UnifyEditorCropPreviewApi.SaveCropInfoFrom.CONFIRM_CLICK);
        }
        C1395270mIs.LIZJ(300L, new ALambdaS849S0100000_18(unifyEditorNavigationComponent, 861));
    }
}
