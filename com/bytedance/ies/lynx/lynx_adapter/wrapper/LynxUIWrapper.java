package com.bytedance.ies.lynx.lynx_adapter.wrapper;

import X.InterfaceC1516830pSw;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes26.dex */
public interface LynxUIWrapper<T extends View> {
    T createView(Context context);

    T createView(Context context, Object obj);

    T getMInnerView();

    InterfaceC1516830pSw getMPropSetter();

    HashMap<String, Method> getMUIMethods();

    int getSign();

    void initialize();

    void onAttach();

    void onDetach();

    void onLayoutUpdated();

    void setMInnerView(T t2);

    void setMPropSetter(InterfaceC1516830pSw interfaceC1516830pSw);

    void setMUIMethods(HashMap<String, Method> map);

    void setSign(int i);

    void updateExtraData(Object obj);

    void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect);

    void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect);
}
