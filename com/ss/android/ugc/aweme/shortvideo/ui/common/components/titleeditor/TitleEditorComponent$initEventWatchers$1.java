package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public final /* synthetic */ class TitleEditorComponent$initEventWatchers$1 extends FunctionReferenceImpl implements Function0<Bundle> {
    public TitleEditorComponent$initEventWatchers$1(Object obj) {
        super(0, obj, TitleEditorComponent.class, "createSaveStateBundle", "createSaveStateBundle()Landroid/os/Bundle;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Bundle invoke() {
        TitleEditorComponent titleEditorComponent = (TitleEditorComponent) this.receiver;
        titleEditorComponent.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_title_state", titleEditorComponent.V0().LLJJL().onSaveInstanceState());
        bundle.putParcelable("key_content_state", titleEditorComponent.V0().LLJJJIL().onSaveInstanceState());
        return bundle;
    }
}
