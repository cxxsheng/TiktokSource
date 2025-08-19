package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C722920SHf;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorNavigationBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorNavigationBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ADVEditorNavigationBarComponent.class, "onClickSave", "onClickSave()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ADVEditorNavigationBarComponent aDVEditorNavigationBarComponent = (ADVEditorNavigationBarComponent) this.receiver;
        if (!aDVEditorNavigationBarComponent.t0()) {
            NLEEditorContext nLEEditorContextF40 = aDVEditorNavigationBarComponent.z0().f40();
            if (!((Boolean) C722920SHf.LJIIL(nLEEditorContextF40, "is_showing_album_page", Boolean.FALSE)).booleanValue()) {
                if (C722920SHf.LJIIJJI(nLEEditorContextF40) < 1 * 1000) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f111fee, aDVEditorNavigationBarComponent.x0());
                } else {
                    aDVEditorNavigationBarComponent.u0().YS0(false);
                }
            }
        }
    }
}
