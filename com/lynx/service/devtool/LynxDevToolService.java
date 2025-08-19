package com.lynx.service.devtool;

import X.C2293041EiR;
import X.InterfaceC2293061EiT;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.devtool.LynxDevtoolEnv;
import com.lynx.devtool.LynxGlobalDebugBridge;
import com.lynx.devtool.LynxInspectorOwner;
import com.lynx.devtool.logbox.LynxLogBoxWrapper;
import com.lynx.devtool.module.LynxDevToolSetModule;
import com.lynx.devtool.module.LynxTrailModule;
import com.lynx.devtool.module.LynxWebSocketModule;
import com.lynx.devtoolwrapper.LynxBaseInspectorOwnerNG;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.devtoolwrapper.LynxDevtoolCardListener;
import com.lynx.jsbridge.LynxModule;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxDevToolService;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class LynxDevToolService implements ILynxDevToolService {
    public static final C2293041EiR Companion = new C2293041EiR();
    public static final Lazy<LynxDevToolService> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(68));

    public static final ILynxDevToolService getINSTANCE() {
        Companion.getClass();
        return C2293041EiR.LIZ();
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxDevToolService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Class<? extends LynxModule> getDevToolSetModuleClass() {
        return LynxDevToolSetModule.class;
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Class<? extends LynxModule> getDevToolWebSocketModuleClass() {
        return LynxWebSocketModule.class;
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Class<? extends LynxModule> getLynxTrailModule() {
        return LynxTrailModule.class;
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeStartRecord() {
        try {
            LynxGlobalDebugBridge.getInstance().startRecord();
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalDebugBridgeStartRecord failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("globalDebugBridgeStartRecord failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public boolean isDevtoolAttached() {
        try {
            return LynxDevtoolEnv.inst().isAttached();
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDevtoolAttached failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            return false;
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isDevtoolAttached failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            return false;
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public LynxBaseInspectorOwnerNG createInspectorOwner(LynxView lynxView) {
        try {
            return new LynxInspectorOwner(lynxView);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createInspectorOwner failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            return null;
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createInspectorOwner failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            return null;
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public InterfaceC2293061EiT createLogBox(LynxDevtool devtool) {
        Intrinsics.checkNotNullParameter(devtool, "devtool");
        try {
            return new LynxLogBoxWrapper(devtool);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createLogBox failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            return null;
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createLogBox failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            return null;
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void devtoolEnvInit(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            LynxDevtoolEnv.inst().init(ctx);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("devtoolEnvInit failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("devtoolEnvInit failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void devtoolEnvSetDevToolLibraryLoader(INativeLibraryLoader iNativeLibraryLoader) {
        try {
            LynxDevtoolEnv.inst().setDevToolLibraryLoader(iNativeLibraryLoader);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("devtoolEnvSetDevToolLibraryLoader failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("devtoolEnvSetDevToolLibraryLoader failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeRegisterCardListener(LynxDevtoolCardListener lynxDevtoolCardListener) {
        try {
            LynxGlobalDebugBridge.getInstance().registerCardListener(lynxDevtoolCardListener);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalDebugBridgeRegisterCardListener failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("globalDebugBridgeRegisterCardListener failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeSetContext(Context context) {
        try {
            LynxGlobalDebugBridge.getInstance().setContext(context);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalDebugBridgeSetContext failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("globalDebugBridgeSetContext failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Set<String> getDevtoolGroupEnv(String str) {
        try {
            Set<String> devtoolEnv = LynxDevtoolEnv.inst().getDevtoolEnv(str);
            Intrinsics.checkNotNullExpressionValue(devtoolEnv, "inst().getDevtoolEnv(key)");
            return devtoolEnv;
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolGroupEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            return new LinkedHashSet();
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDevtoolGroupEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            return new LinkedHashSet();
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Boolean globalDebugBridgePrepareRemoteDebug(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        try {
            return Boolean.valueOf(LynxGlobalDebugBridge.getInstance().prepareRemoteDebug(scheme));
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalDebugBridgePrepareRemoteDebug failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            return Boolean.FALSE;
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("globalDebugBridgePrepareRemoteDebug failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            return Boolean.FALSE;
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Boolean globalDebugBridgeShouldPrepareRemoteDebug(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            return Boolean.valueOf(LynxGlobalDebugBridge.getInstance().shouldPrepareRemoteDebug(url));
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalDebugBridgeShouldPrepareRemoteDebug failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            return Boolean.FALSE;
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("globalDebugBridgeShouldPrepareRemoteDebug failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            return Boolean.FALSE;
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeSetAppInfo(Context context, Map<String, String> map) {
        try {
            LynxGlobalDebugBridge.getInstance().setAppInfo(context, map);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalDebugBridgeSetAppInfo failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("globalDebugBridgeSetAppInfo failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void setDevtoolEnv(String str, Object obj) {
        try {
            LynxDevtoolEnv.inst().setDevtoolEnv(str, obj);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDevtoolEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setDevtoolEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void setDevtoolGroupEnv(String str, Set<String> set) {
        try {
            LynxDevtoolEnv.inst().setDevtoolEnv(str, set);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDevtoolGroupEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setDevtoolGroupEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public boolean getDevtoolBooleanEnv(String str, Boolean bool) {
        try {
            Boolean devtoolEnv = LynxDevtoolEnv.inst().getDevtoolEnv(str, bool);
            Intrinsics.checkNotNullExpressionValue(devtoolEnv, "inst().getDevtoolEnv(key, defaultValue)");
            return devtoolEnv.booleanValue();
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolBooleanEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDevtoolBooleanEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Integer getDevtoolIntEnv(String str, Integer num) {
        int iIntValue = 0;
        try {
            Integer devtoolEnv = LynxDevtoolEnv.inst().getDevtoolEnv(str, num);
            Intrinsics.checkNotNullExpressionValue(devtoolEnv, "inst().getDevtoolEnv(key, defaultValue)");
            return devtoolEnv;
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolIntEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
            if (num != null) {
                iIntValue = num.intValue();
            }
            return Integer.valueOf(iIntValue);
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDevtoolIntEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
            if (num != null) {
                iIntValue = num.intValue();
            }
            return Integer.valueOf(iIntValue);
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeOnPerfMetricsEvent(String str, JSONObject data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            LynxGlobalDebugBridge.getInstance().onPerfMetricsEvent(str, data, i);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalDebugBridgeOnPerfMetricsEvent failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("globalDebugBridgeOnPerfMetricsEvent failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxDevToolService", StringBuilderCache.release(sb2));
        }
    }
}
