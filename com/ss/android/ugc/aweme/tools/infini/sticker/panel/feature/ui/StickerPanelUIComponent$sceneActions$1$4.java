package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import android.text.Editable;
import android.widget.EditText;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public StickerPanelUIComponent$sceneActions$1$4(Object obj) {
        super(0, obj, StickerPanelUIComponent.class, "onErrorViewClick", "onErrorViewClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String string;
        Editable text;
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.getClass();
        stickerPanelUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(358));
        int i = stickerPanelUIComponent.p;
        if (i == 1) {
            if (NetworkStateManager.getInstance().LIZ()) {
                stickerPanelUIComponent.O0();
                return;
            } else {
                stickerPanelUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(364));
                return;
            }
        }
        if (i != 2) {
            return;
        }
        EditText editTextLLJLIL = stickerPanelUIComponent.z0().LLJLIL();
        if (editTextLLJLIL == null || (text = editTextLLJLIL.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (!stickerPanelUIComponent.A0().d && string.length() != 0) {
            stickerPanelUIComponent.W0(string, false);
        } else {
            stickerPanelUIComponent.U0(0, false);
        }
    }
}
