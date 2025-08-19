package com.bytedance.router.plugin;

import android.content.Context;
import java.util.List;

/* loaded from: classes21.dex */
public interface SupportPluginCallback {
    List<Plugin> initPlugins();

    boolean loadPlugin(Context context, Plugin plugin, String str);
}
