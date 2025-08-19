package com.bytedance.android.shopping.api.ligo.api;

import android.view.View;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyProvider;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public interface ILigoComponentHandler<T extends ILigoContainerAbility> {
    void addEventListener(ILigoEventListener iLigoEventListener);

    <T> void addGlobalPropertyChangeListener(String str, IGlobalPropertyChangeListener<T> iGlobalPropertyChangeListener, String str2);

    T getAbility();

    <T> T getGlobalProperty(String str);

    <T> void putGlobalProperty(String str, IGlobalPropertyProvider<T> iGlobalPropertyProvider, String str2);

    <T> void putGlobalProperty(String str, T t2, String str2);

    void removeEventListener(ILigoEventListener iLigoEventListener);

    boolean requestLoadLigo(String str, View view);

    boolean requestLoadLigoBatch(Map<String, ? extends View> map);

    View requestUnloadLigo(String str);

    List<View> requestUnloadLigoBatch(List<String> list);

    void sendEvent(LigoEvent ligoEvent);
}
