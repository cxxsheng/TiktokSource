package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.C1EHE;
import com.bytedance.als.ui.UIScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class EditTextInputScene$initViewPager$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public EditTextInputScene$initViewPager$2(Object obj) {
        super(0, obj, EditTextInputScene.class, "getPageCount", "getPageCount()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(((C1EHE) ((UIScene) this.receiver).getUiStates().getState()).LJI.size());
    }
}
