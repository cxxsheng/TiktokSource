package com.ss.android.ugc.aweme.framework.services.dyext.api;

import X.C1281390jLC;
import android.os.Handler;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "use Hive.loadPlugin", imports = {}))
/* loaded from: classes47.dex */
public interface ILoadPlugin {
    LoadPluginFuture loadPlugin(String str, Handler handler, C1281390jLC c1281390jLC, Boolean bool);

    boolean loadPluginIfInstalled(String str, C1281390jLC c1281390jLC);

    public static final class DefaultImpls {
        public static /* synthetic */ LoadPluginFuture loadPlugin$default(ILoadPlugin iLoadPlugin, String str, Handler handler, C1281390jLC c1281390jLC, Boolean bool, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    handler = null;
                }
                if ((i & 4) != 0) {
                    c1281390jLC = null;
                }
                if ((i & 8) != 0) {
                    bool = Boolean.FALSE;
                }
                return iLoadPlugin.loadPlugin(str, handler, c1281390jLC, bool);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadPlugin");
        }
    }
}
