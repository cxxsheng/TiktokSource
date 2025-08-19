package com.ss.android.ugc.aweme.baseline;

import X.InterfaceC669002cX;
import X.InterfaceC669102cY;
import android.content.Context;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BaselineSwitch implements InterfaceC669002cX {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BaselineSwitch$switches$2) new Function0<List<InterfaceC669102cY>>() { // from class: com.ss.android.ugc.aweme.baseline.BaselineSwitch$switches$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<InterfaceC669102cY> invoke() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new InterfaceC669102cY() { // from class: X.02eZ
                @Override // X.InterfaceC669102cY
                public final InterfaceC669002cX create() {
                    if (!RomUtils.isMiuiRom()) {
                        return null;
                    }
                    return new AbstractC682102ee() { // from class: X.02eg
                        @Override // X.AbstractC682102ee
                        public final InterfaceC682202ef LIZJ(Context context) {
                            final PackageInstaller packageInstaller;
                            Intrinsics.checkNotNullParameter(context, "context");
                            PackageManager packageManager = context.getPackageManager();
                            if (packageManager != null && (packageInstaller = packageManager.getPackageInstaller()) != null) {
                                try {
                                    final Method declaredMethod = packageInstaller.getClass().getDeclaredMethod("setBaselineDisabled", Boolean.TYPE);
                                    Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                                    declaredMethod.setAccessible(true);
                                    return new InterfaceC682202ef() { // from class: X.02eh
                                        @Override // X.InterfaceC682202ef
                                        public final boolean LIZ(boolean z) {
                                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, packageInstaller, new Object[]{Boolean.valueOf(!z)});
                                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
                                            return ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
                                        }
                                    };
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas46.mib", "cref1met", "java/lang/Throwable", ProfileManager.VERSION);
                                    Log.getStackTraceString(th);
                                    return null;
                                }
                            }
                            return null;
                        }
                    };
                }
            });
            arrayList.add(new InterfaceC669102cY() { // from class: X.02ea
                @Override // X.InterfaceC669102cY
                public final InterfaceC669002cX create() {
                    if (!RomUtils.isVivoRom()) {
                        return null;
                    }
                    return new AbstractC682102ee() { // from class: X.02ec
                        @Override // X.AbstractC682102ee
                        public final InterfaceC682202ef LIZJ(final Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.vivo.framework.artkeeper.VivoArtKeeperManager");
                                final Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("requestBaselineProfileEnable", String.class, Boolean.TYPE);
                                Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
                                method.setAccessible(true);
                                final Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                                return new InterfaceC682202ef() { // from class: X.02ed
                                    @Override // X.InterfaceC682202ef
                                    public final boolean LIZ(boolean z) {
                                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, objNewInstance, new Object[]{context.getPackageName(), Boolean.valueOf(z)});
                                        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
                                        return ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
                                    }
                                };
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas46.viv5", "cref1met", "java/lang/Throwable", ProfileManager.VERSION);
                                return null;
                            }
                        }
                    };
                }
            });
            return arrayList;
        }
    });
    public InterfaceC669002cX LIZIZ;
    public boolean LIZJ;

    public final InterfaceC669002cX LIZJ() {
        if (this.LIZJ) {
            return this.LIZIZ;
        }
        this.LIZJ = true;
        Iterator it = ((List) this.LIZ.getValue()).iterator();
        while (it.hasNext()) {
            InterfaceC669002cX interfaceC669002cXCreate = ((InterfaceC669102cY) it.next()).create();
            if (interfaceC669002cXCreate != null) {
                this.LIZIZ = interfaceC669002cXCreate;
                bytekn.foundation.logger.Log log = bytekn.foundation.logger.Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setBaselineEnable ");
                sb.append(interfaceC669002cXCreate);
                log.d("BaselineSwitch", StringBuilderCache.release(sb));
                return this.LIZIZ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC669002cX
    public final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC669002cX interfaceC669002cXLIZJ = LIZJ();
        if (interfaceC669002cXLIZJ != null) {
            return interfaceC669002cXLIZJ.LIZ(context);
        }
        return false;
    }

    @Override // X.InterfaceC669002cX
    public final boolean LIZIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC669002cX interfaceC669002cXLIZJ = LIZJ();
        if (interfaceC669002cXLIZJ != null) {
            return interfaceC669002cXLIZJ.LIZIZ(context, z);
        }
        return false;
    }
}
