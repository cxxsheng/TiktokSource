package com.ss.android.ugc.aweme.search.op.api;

import X.InterfaceC636602Tp;
import X.InterfaceC637002Tt;
import java.lang.reflect.Type;

/* loaded from: classes49.dex */
public interface ISearchSettings {
    <T> InterfaceC637002Tt<T> buildItem(String str, T t2, Type type, boolean z);

    boolean getBoolean(String str, boolean z);

    double getDouble(String str, double d);

    float getFloat(String str, float f);

    int getInt(String str, int i);

    long getLong(String str, long j);

    Object getRawData(String str);

    String getString(String str, String str2);

    <T> T getValue(String str, Type type, T t2);

    void register(InterfaceC636602Tp interfaceC636602Tp, boolean z);

    void unregister(InterfaceC636602Tp interfaceC636602Tp);
}
