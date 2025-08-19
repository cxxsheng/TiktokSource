package com.bytedance.ies.ugc.aweme.category.utils;

import com.GlobalProxyLancet;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class Env implements CoroutineScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Env[] $VALUES;
    public static final Env BG;
    public static final Env IO;
    public static final Env UI;
    public static final Env UI_IMMEDIATE;
    public final /* synthetic */ CoroutineScope $$delegate_0;

    public static EnumEntries<Env> getEntries() {
        return $ENTRIES;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public static Env[] values() {
        return (Env[]) $VALUES.clone();
    }

    static {
        Env env = new Env("UI", 0, "ui", Dispatchers.getMain());
        UI = env;
        Env env2 = new Env("BG", 1, "bg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
        BG = env2;
        Env env3 = new Env("IO", 2, "io", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        IO = env3;
        Env env4 = new Env("UI_IMMEDIATE", 3, "ui_immediate", Dispatchers.getMain().getImmediate());
        UI_IMMEDIATE = env4;
        Env[] envArr = {env, env2, env3, env4};
        $VALUES = envArr;
        $ENTRIES = EnumEntriesKt.enumEntries(envArr);
    }

    public static Env valueOf(String str) {
        return (Env) Enum.valueOf(Env.class, str);
    }

    public Env(String str, int i, String str2, CoroutineDispatcher coroutineDispatcher) {
        this.$$delegate_0 = CoroutineScopeKt.CoroutineScope(CoroutinesUtilsKt.LIZ(str2, coroutineDispatcher, SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }
}
