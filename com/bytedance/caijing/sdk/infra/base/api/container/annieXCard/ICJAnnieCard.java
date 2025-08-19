package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import android.view.View;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.container.IRelease;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import java.util.List;
import java.util.Map;

/* loaded from: classes17.dex */
public interface ICJAnnieCard extends ICJContextProvider, IRelease {

    public static final class DefaultImpls {
    }

    void destroy();

    String getContainerID();

    View getView();

    void load(ICJAnnieLifeCycle iCJAnnieLifeCycle);

    void onHide();

    void onShow();

    void registerJSB(List<? extends IJSBMethod> list);

    void reload(CJAnnieLynxCardModel cJAnnieLynxCardModel, ICJAnnieLifeCycle iCJAnnieLifeCycle);

    void sendEvent(String str, Object obj);

    void updateGlobalProps(Map<String, ? extends Object> map);
}
