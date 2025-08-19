package com.bytedance.ies.argus.plugin;

import X.AbstractC1524220per;
import X.C1522490pc4;
import X.C1523800peB;
import X.C1524400pf9;
import X.C1524420pfB;
import X.C362301Mc;
import X.C959560ay7;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.base.ArgusEnv;
import com.bytedance.ies.argus.plugin.SecLinkPluginHandler;
import com.bytedance.ies.argus.plugin.SecurePluginType;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes26.dex */
public final class PluginManager {
    public static final Lazy<PluginManager> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(144));
    public C362301Mc LIZ;
    public Map<String, C959560ay7> LIZIZ = MapsKt__MapsKt.emptyMap();
    public final ConcurrentHashMap<Class<? extends AbstractC1524220per>, ISecurePlugin<?>> LIZJ = new ConcurrentHashMap<>();

    public final void LIZ() {
        Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
        ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this, 68);
        argusConfigManagerLIZ.getClass();
        C1524420pfB c1524420pfB = argusConfigManagerLIZ.LJFF;
        c1524420pfB.getClass();
        c1524420pfB.LIZIZ.add(aLambdaS915S0100000_31);
        ArgusConfigManager argusConfigManagerLIZ2 = C1522490pc4.LIZ();
        ALambdaS915S0100000_31 aLambdaS915S0100000_312 = new ALambdaS915S0100000_31(this, 69);
        argusConfigManagerLIZ2.getClass();
        C1524400pf9 c1524400pf9 = argusConfigManagerLIZ2.LIZLLL;
        c1524400pf9.getClass();
        c1524400pf9.LIZIZ.add(aLambdaS915S0100000_312);
    }

    public final void LIZIZ() {
        List<String> listLIZ;
        List<ISecurePlugin> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new ISecurePlugin<SecLinkPluginHandler>() { // from class: X.0pfL
            @Override // com.bytedance.ies.argus.plugin.ISecurePlugin
            public final Class<SecLinkPluginHandler> LIZIZ() {
                return SecLinkPluginHandler.class;
            }

            @Override // com.bytedance.ies.argus.plugin.ISecurePlugin
            public final SecurePluginType LIZLLL() {
                return SecurePluginType.SEC_LINK;
            }

            @Override // com.bytedance.ies.argus.plugin.ISecurePlugin
            public final boolean LIZJ() {
                String str;
                Application application;
                String str2;
                try {
                    if (SecLinkFacade.LIZIZ == null) {
                        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
                        C967470bAs c967470bAsLIZ = C1523800peB.LIZ().LIZ();
                        if (c967470bAsLIZ != null) {
                            str = c967470bAsLIZ.LIZ;
                        } else {
                            str = null;
                        }
                        C1524750pfi c1524750pfi = C1523800peB.LIZ().LIZ;
                        if (c1524750pfi != null) {
                            application = c1524750pfi.LIZLLL;
                        } else {
                            application = null;
                        }
                        C967470bAs c967470bAsLIZ2 = C1523800peB.LIZ().LIZ();
                        if (c967470bAsLIZ2 != null) {
                            str2 = c967470bAsLIZ2.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        if (str != null && application != null && str2 != null) {
                            String str3 = String.format("https://%s", Arrays.copyOf(new Object[]{"seclink.bytedance.com"}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            C1557190qW2 c1557190qW2 = new C1557190qW2();
                            c1557190qW2.LIZ = str;
                            c1557190qW2.LIZIZ = "cn";
                            c1557190qW2.LJ = str3;
                            SecLinkFacade.LIZJ(application, new C1557180qW1(c1557190qW2));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ar.plu.sec28", "set3", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init secLink error: ");
                    sb.append(e);
                    C1524950pg2.LIZIZ("SecLinkPlugin", StringBuilderCache.release(sb), null, 12);
                }
                if (SecLinkFacade.LIZIZ != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.ies.argus.plugin.ISecurePlugin
            public final SecLinkPluginHandler LIZ(String str) {
                return new SecLinkPluginHandler(SecurePluginType.SEC_LINK, str);
            }
        });
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        CoroutineScope coroutineScope = C1523800peB.LIZ().LIZJ;
        for (ISecurePlugin iSecurePlugin : listListOf) {
            Object value = iSecurePlugin.LIZ.getValue();
            C362301Mc c362301Mc = this.LIZ;
            if (c362301Mc == null || (listLIZ = c362301Mc.LIZ()) == null || !listLIZ.contains(value)) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PluginManager$setupPlugin$1(iSecurePlugin, this, null), 3, null);
            }
        }
    }
}
