package com.bytedance.ies.abmock.debugtool.mock;

import X.InterfaceC610202Jl;
import android.content.Context;

/* loaded from: classes.dex */
public class ConfigMock implements InterfaceC610202Jl {
    public static final ConfigMock INSTANCE = new ConfigMock();

    public void delete(String str) {
    }

    public void deleteAll() {
    }

    @Override // X.InterfaceC610202Jl
    public boolean enable() {
        return false;
    }

    @Override // X.InterfaceC610202Jl
    public Object get(String str) {
        return null;
    }

    public <T> T get(String str, T t2) {
        return null;
    }

    public boolean hasMock(String str) {
        return false;
    }

    @Override // X.InterfaceC610202Jl
    public void init(Context context) {
    }

    public void put(String str, Object obj) {
    }
}
