package com.bytedance.ies.bullet.service.base;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public interface IErrorView {
    View getView(Function0<Unit> function0, Function0<Unit> function02);

    void hide();

    void show();

    public static final class DefaultImpls {
        public static void hide(IErrorView iErrorView) {
            getView$default(iErrorView, null, null, 3, null).setVisibility(8);
        }

        public static void show(IErrorView iErrorView) {
            getView$default(iErrorView, null, null, 3, null).setVisibility(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ View getView$default(IErrorView iErrorView, Function0 function0, Function0 function02, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    function0 = null;
                }
                if ((i & 2) != 0) {
                    function02 = null;
                }
                return iErrorView.getView(function0, function02);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getView");
        }
    }
}
