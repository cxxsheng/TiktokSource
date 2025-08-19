package com.ss.android.ugc.aweme.services.composer.flow.service;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public interface IFlowControlUIEditorView {

    public static final class DefaultImpls {
        public static void setNextOnClickListener(IFlowControlUIEditorView iFlowControlUIEditorView, Function0<? extends Object> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }
    }

    View getNextView();

    void setNextBtnText(String str);

    void setNextOnClickListener(Function0<? extends Object> function0);
}
