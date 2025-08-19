package com.bytedance.ies.tools.prefetch;

import java.util.Collection;

/* loaded from: classes.dex */
public interface ILocalStorage {
    String getString(String str);

    Collection<String> getStringSet(String str);

    void putString(String str, String str2);

    void putStringSet(String str, Collection<String> collection);

    void remove(String str);

    void removeAll();
}
