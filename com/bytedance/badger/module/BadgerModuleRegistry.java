package com.bytedance.badger.module;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class BadgerModuleRegistry {
    public static final BadgerModuleRegistry INSTANCE = new BadgerModuleRegistry();
    public static final ConcurrentHashMap LIZ = new ConcurrentHashMap();

    private final native int nativeGetProviderCount();

    private final native boolean nativeRegisterProvider(String str, BadgerModuleBase badgerModuleBase);

    private final native boolean nativeUnregisterProvider(String str);

    public static final void registerProvider(BadgerModuleBase badgerModuleBase) {
        if (badgerModuleBase != null) {
            String name = badgerModuleBase.getName();
            LIZ.put(name, badgerModuleBase);
            INSTANCE.nativeRegisterProvider(name, badgerModuleBase);
        }
    }

    public static final void unregisterProvider(String str) {
        if (str != null) {
            LIZ.remove(str);
        }
    }
}
