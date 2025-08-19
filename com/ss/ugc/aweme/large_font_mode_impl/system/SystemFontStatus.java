package com.ss.ugc.aweme.large_font_mode_impl.system;

import X.C19918712pq;
import X.C20643815jV;
import X.C709802j7;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.cache.ColdBootAbReader;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontHotSwitchExp;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontStatus;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class SystemFontStatus {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static float LJFF;
    public static float LJI;

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static float LIZJ() {
        return ((Number) LIZ.getValue()).floatValue();
    }

    public static float LIZIZ() {
        if (SystemFontScaleHelper.LJI()) {
            return LJI;
        }
        return ((Number) LJ.getValue()).floatValue();
    }

    static {
        ILargeFontModeService iLargeFontModeService = C20643815jV.LIZ;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (C709802j7.LIZJ(applicationContext) && applicationContext != null) {
            applicationContext.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.15jX
                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                }

                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration newConfig) throws JSONException {
                    boolean z;
                    Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                    ILargeFontModeService iLargeFontModeService2 = C20643815jV.LIZ;
                    if (iLargeFontModeService2.getFontMode() == FontMode.FollowSystem) {
                        z = true;
                    } else {
                        z = false;
                        if (!LargeFontHotSwitchExp.LIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fontHotSwitch, fontMode is not system, font scale = ");
                            sb.append(iLargeFontModeService2.getFontMode().getFontScale());
                            C20643715jU.LIZ(StringBuilderCache.release(sb));
                            return;
                        }
                    }
                    float f = newConfig.fontScale;
                    Configuration configuration = SystemFontScaleHelper.LIZLLL;
                    if (configuration == null) {
                        float fLIZJ = SystemFontStatus.LIZJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fontHotSwitch, currentValue:");
                        sb2.append(f);
                        sb2.append(", coldBootCacheValue:");
                        sb2.append(fLIZJ);
                        C20643715jU.LIZ(StringBuilderCache.release(sb2));
                        if (f > 0.0f && fLIZJ > 0.0f && f != fLIZJ) {
                            SystemFontScaleHelper.LJII(z);
                            if (z) {
                                C20643815jV.LIZIZ(1);
                            }
                        }
                    } else {
                        float f2 = configuration.fontScale;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("fontHotSwitch, currentValue:");
                        sb3.append(f);
                        sb3.append(", hotSwitchCacheValue:");
                        sb3.append(f2);
                        C20643715jU.LIZ(StringBuilderCache.release(sb3));
                        if (f > 0.0f && f2 > 0.0f && f != f2) {
                            SystemFontScaleHelper.LJII(z);
                            if (z) {
                                C20643815jV.LIZIZ(2);
                            }
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("fontHotSwitch, fontMode is system, font scale = ");
                    sb4.append(iLargeFontModeService2.getFontMode().getFontScale());
                    C20643715jU.LIZ(StringBuilderCache.release(sb4));
                }
            });
        }
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(359));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(360));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(356));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(357));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(358));
        LJFF = 1.0f;
        LJI = 1.0f;
    }

    public static float LIZLLL(float f) {
        if ((f < 1.0f && ((Boolean) ColdBootAbReader.LJ.getValue()).booleanValue()) || C19918712pq.LIZJ.contains(Float.valueOf(f))) {
            return 1.0f;
        }
        float f2 = 1.15f;
        if (!C19918712pq.LIZLLL.contains(Float.valueOf(f)) && (f <= 1.15f || !LIZ())) {
            f2 = 1.3f;
            if (!C19918712pq.LJ.contains(Float.valueOf(f))) {
                if (f <= 1.3f) {
                    return f;
                }
                return 1.3f;
            }
        }
        return f2;
    }
}
