package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public interface IKeyBoard {

    public static final class DefaultImpls {
        public static void hideKeyBoardX(IKeyBoard iKeyBoard) {
        }

        public static void setConfirmText(IKeyBoard iKeyBoard, String str) {
        }

        public static void setTopRightBtnConfig(IKeyBoard iKeyBoard, TopRightBtnConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
        }

        public static void showKeyBoardX(IKeyBoard iKeyBoard) {
        }
    }

    void hideKeyBoardX();

    void setConfirmText(String str);

    void setKeyboardWaterMark(String str);

    void setListener(IKeyBoardListener iKeyBoardListener);

    void setTheme(Theme theme);

    void setTopRightBtnConfig(TopRightBtnConfig topRightBtnConfig);

    void showKeyBoardX();
}
