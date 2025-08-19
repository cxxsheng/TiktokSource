package com.bytedance.ies.ugc.aweme.plugin.v2.abs;

/* loaded from: classes47.dex */
public interface PluginLoadFailCallback {

    /* renamed from: com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback$-CC, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onInternalFail(PluginLoadFailCallback pluginLoadFailCallback, String str, Integer num, Throwable th) {
        }
    }

    void onFail(String str, int i);

    void onInternalFail(String str, Integer num, Throwable th);
}
