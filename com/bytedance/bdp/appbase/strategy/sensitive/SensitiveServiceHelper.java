package com.bytedance.bdp.appbase.strategy.sensitive;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class SensitiveServiceHelper {
    public static final SensitiveServiceHelper INSTANCE = new SensitiveServiceHelper();
    public static final Set<String> LIZ;
    public static SensitiveSettings LIZIZ;
    public static final Set<String> LIZJ;

    public static void LIZ() {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable((SensitiveServiceHelper$clearDataOnPageExit$1) new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.strategy.sensitive.SensitiveServiceHelper$clearDataOnPageExit$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                SensitiveServiceHelper.LIZJ.clear();
                SensitiveServiceHelper.LIZ.clear();
                return Unit.INSTANCE;
            }
        });
        builder.onCPU();
        builder.delayedMillis(2000L);
        builder.start();
    }

    static {
        Set<String> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(ConcurrentHashMap())");
        LIZ = setNewSetFromMap;
        LIZIZ = new SensitiveSettings(false, false, false, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (String) null, false, false, (HashMap) null, 16383);
        Set<String> setNewSetFromMap2 = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap2, "newSetFromMap(ConcurrentHashMap())");
        LIZJ = setNewSetFromMap2;
    }

    public final JSONArray getHyperLinks() {
        Set<String> set = LIZ;
        if (set.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        LIZ.clear();
        return jSONArray;
    }

    public static void LIZIZ(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.runnable(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.strategy.sensitive.SensitiveServiceHelper$storeHyperLinks$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                SensitiveServiceHelper.LIZJ.add(text);
                if (SensitiveServiceHelper.LIZIZ.LJIIJJI) {
                    try {
                        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("https?://(www\\.)?[-a-zA-Z0-9@:%._\\+~#=]{1,256}\\.[a-zA-Z0-9()]{1,6}\\b([-a-zA-Z0-9()@:%_\\.~#?&\\/\\/=]*)").matcher(text);
                        while (matcher.find()) {
                            Set<String> set = SensitiveServiceHelper.LIZ;
                            String strGroup = matcher.group();
                            Intrinsics.checkNotNullExpressionValue(strGroup, "matcher.group()");
                            set.add(strGroup);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.str.sen6.SensitiveServiceHelper$storeHyperLinks$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("SensitiveServiceHelper", e);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        builder.start();
    }

    public final void setSettings(SensitiveSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        LIZIZ = new SensitiveSettings(settings.LIZ, settings.LIZIZ, settings.LIZJ, settings.LIZLLL, settings.LJ, settings.LJFF, settings.LJI, settings.LJII, settings.LJIIIIZZ, settings.LJIIIZ, settings.LJIIJ, settings.LJIIJJI, settings.LJIIL, settings.LJIILIIL);
    }
}
