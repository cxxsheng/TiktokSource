package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard;

import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base.IViewController;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.IKeyBoard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public interface IKeyBoardController extends IViewController, IKeyBoard {
    KeyBoardType getKeyBoardType();

    void setKeyBoardType(KeyBoardType keyBoardType);

    public static final class DefaultImpls {
        public static void hideKeyBoardX(IKeyBoardController iKeyBoardController) {
            IKeyBoard.DefaultImpls.hideKeyBoardX(iKeyBoardController);
        }

        public static void showKeyBoardX(IKeyBoardController iKeyBoardController) {
            IKeyBoard.DefaultImpls.showKeyBoardX(iKeyBoardController);
        }

        public static void setConfirmText(IKeyBoardController iKeyBoardController, String str) {
            IKeyBoard.DefaultImpls.setConfirmText(iKeyBoardController, str);
        }

        public static void setTopRightBtnConfig(IKeyBoardController iKeyBoardController, TopRightBtnConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            IKeyBoard.DefaultImpls.setTopRightBtnConfig(iKeyBoardController, config);
        }
    }
}
