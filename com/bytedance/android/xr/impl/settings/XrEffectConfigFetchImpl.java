package com.bytedance.android.xr.impl.settings;

import X.C1394540mHh;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.xferrari.effect.api.IXQBeautyApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class XrEffectConfigFetchImpl implements IXQBeautyApi {
    public static volatile XrEffectConfigFetchImpl LIZ;

    public static XrEffectConfigFetchImpl LIZJ() {
        if (LIZ == null) {
            synchronized (XrEffectConfigFetchImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrEffectConfigFetchImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xferrari.effect.api.IXQBeautyApi
    public final int LIZIZ() {
        C1394540mHh.LIZ.getClass();
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("video_call_beauty_performance", 0);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.vid135", "gvicalbeapercon", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }

    @Override // com.bytedance.android.xferrari.effect.api.IXQBeautyApi
    public final Context LIZ(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XrPageZoomLargeExp.LIZIZ(context);
    }
}
