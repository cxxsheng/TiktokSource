package com.tt.miniapp.video.mdl;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.video.preload.TTVideoPreloadHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TTVideoMDL {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final boolean isEnable(BdpAppContext bdpAppContext, String str, boolean z) {
        return Companion.isEnable(bdpAppContext, str, z);
    }

    @JvmStatic
    public static final void prepare(BdpAppContext bdpAppContext) {
        Companion.prepare(bdpAppContext);
    }

    @JvmStatic
    public static final void prepare(BdpAppContext bdpAppContext, boolean z) {
        Companion.prepare(bdpAppContext, z);
    }

    @JvmStatic
    public static final void prepare(BdpAppContext bdpAppContext, boolean z, String str) {
        Companion.prepare(bdpAppContext, z, str);
    }

    public static final class Companion {
        @JvmStatic
        public final void prepare(BdpAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            prepare(appContext, false, "video_TTBaseVideoController");
        }

        @JvmStatic
        public final void prepare(BdpAppContext appContext, boolean z) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            prepare(appContext, z, "video_TTBaseVideoController");
        }

        @JvmStatic
        public final boolean isEnable(BdpAppContext bdpAppContext, String str, boolean z) {
            JSONObject jSONObject = SettingsDAO.getJSONObject(bdpAppContext.getApplicationContext(), Settings.BDP_VIDEO_ENGINE_CONFIG);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTVideoMDL isEnable, json = ");
            sb.append(jSONObject);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            if (z) {
                if (jSONObject != null && jSONObject.optInt("enable_mdl", 1) == 1 && jSONObject.optInt("preload_mdl", 1) == 1) {
                    return true;
                }
                return false;
            }
            if (!z) {
                if (jSONObject != null && jSONObject.optInt("enable_mdl", 1) == 1) {
                    return true;
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }

        @JvmStatic
        public final void prepare(BdpAppContext appContext, boolean z, String str) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            if (!isEnable(appContext, str, z)) {
                BdpLogger.i(str, "TTVideoMDL prepare, isEnable = false");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zEnsureEnvironment = TTVideoPreloadHelper.ensureEnvironment(appContext);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            long jElapsedTime = TTVideoPreloadHelper.elapsedTime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTVideoMDL prepare, result = ");
            sb.append(zEnsureEnvironment);
            sb.append(", cost = ");
            sb.append(jCurrentTimeMillis2);
            sb.append(", elapsedTime = ");
            sb.append(jElapsedTime);
            BdpLogger.i(str, StringBuilderCache.release(sb));
        }
    }
}
