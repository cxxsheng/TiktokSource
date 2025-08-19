package com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation;

import X.C1395270mIs;
import X.C2274291DtI;
import X.C764350Trq;
import X.InterfaceC741680SwN;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EditBasicUEI;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS78S0100100_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorTopNavigationComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public UnifyEditorTopNavigationComponent$sceneActions$1$2(Object obj) {
        super(0, obj, UnifyEditorTopNavigationComponent.class, "onConfirmClick", "onConfirmClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UnifyEditorTopNavigationComponent unifyEditorTopNavigationComponent = (UnifyEditorTopNavigationComponent) this.receiver;
        for (InterfaceC741680SwN interfaceC741680SwN : ((InfiniWindowsPreviewApi) unifyEditorTopNavigationComponent.e.getValue(unifyEditorTopNavigationComponent, UnifyEditorTopNavigationComponent.i[1])).Ae().LJJIJLIJ()) {
            if (interfaceC741680SwN.getPlayDuration() < 1000) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b4f1, C2274291DtI.LJ(unifyEditorTopNavigationComponent));
                return;
            } else if (interfaceC741680SwN.getPlayDuration() > 3600000) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b4f0, C2274291DtI.LJ(unifyEditorTopNavigationComponent));
                return;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((C764350Trq) unifyEditorTopNavigationComponent.t0().yf0().getValue()).LIZ == UnifyEditorApi.Function.CROP) {
            ((UnifyEditorCropPreviewApi) unifyEditorTopNavigationComponent.f.getValue(unifyEditorTopNavigationComponent, UnifyEditorTopNavigationComponent.i[2])).kw0(UnifyEditorCropPreviewApi.SaveCropInfoFrom.CONFIRM_CLICK);
        }
        if (EditBasicUEI.LIZ()) {
            return;
        }
        C1395270mIs.LIZJ(300L, new ALambdaS78S0100100_18(unifyEditorTopNavigationComponent, jElapsedRealtime, 1));
    }
}
