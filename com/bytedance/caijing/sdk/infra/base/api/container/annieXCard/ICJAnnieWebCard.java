package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import android.view.View;
import com.bytedance.caijing.sdk.infra.base.api.container.IRelease;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import java.util.Map;

/* loaded from: classes5.dex */
public interface ICJAnnieWebCard extends ICJContextProvider, IRelease {

    public static final class DefaultImpls {
        public static boolean isPreRender(ICJAnnieWebCard iCJAnnieWebCard) {
            return false;
        }

        public static void setWindowProps(ICJAnnieWebCard iCJAnnieWebCard, Map<String, ? extends Object> map) {
        }
    }

    String getContainerID();

    View getWebView();

    boolean isPreRender();

    void loadUrl(ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle);

    void onHide();

    void onShow();

    void sendEvent(String str, Object obj);

    void setWindowProps(Map<String, ? extends Object> map);
}
