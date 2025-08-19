package com.ss.android.ugc.aweme.tools.infini.nativetext;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes46.dex */
public final /* synthetic */ class EditTextInputScene$initViewPager$1 extends FunctionReferenceImpl implements Function1<Integer, View> {
    public EditTextInputScene$initViewPager$1(Object obj) {
        super(1, obj, EditTextInputScene.class, "getPagerViewByIndex", "getPagerViewByIndex(I)Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ View invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final View invoke(int i) {
        EditTextInputScene editTextInputScene = (EditTextInputScene) this.receiver;
        return editTextInputScene.LLLFF(editTextInputScene.getUiStates().getState().LJI.get(i));
    }
}
