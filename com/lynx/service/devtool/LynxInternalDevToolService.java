package com.lynx.service.devtool;

import X.C1561590qd8;
import X.C2293041EiR;
import X.InterfaceC2293061EiT;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.devtool.LynxInternalDevToolEnv;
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
public final class LynxInternalDevToolService implements ILynxDevToolService {
    public static final C1561590qd8 Companion = new Object() { // from class: X.0qd8
    };
    public static final Lazy<LynxInternalDevToolService> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(69));

    @Override // com.lynx.tasm.service.ILynxDevToolService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxDevToolService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Class<? extends LynxModule> getDevToolSetModuleClass() {
        LynxDevToolService.Companion.getClass();
        return C2293041EiR.LIZ().getDevToolSetModuleClass();
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Class<? extends LynxModule> getDevToolWebSocketModuleClass() {
        LynxDevToolService.Companion.getClass();
        return C2293041EiR.LIZ().getDevToolWebSocketModuleClass();
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Class<? extends LynxModule> getLynxTrailModule() {
        LynxDevToolService.Companion.getClass();
        return C2293041EiR.LIZ().getLynxTrailModule();
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeStartRecord() {
        LynxDevToolService.Companion.getClass();
        C2293041EiR.LIZ().globalDebugBridgeStartRecord();
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public boolean isDevtoolAttached() {
        LynxDevToolService.Companion.getClass();
        return C2293041EiR.LIZ().isDevtoolAttached();
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public LynxBaseInspectorOwnerNG createInspectorOwner(LynxView lynxView) {
        LynxDevToolService.Companion.getClass();
        return C2293041EiR.LIZ().createInspectorOwner(lynxView);
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeRegisterCardListener(LynxDevtoolCardListener lynxDevtoolCardListener) {
        LynxDevToolService.Companion.getClass();
        C2293041EiR.LIZ().globalDebugBridgeRegisterCardListener(lynxDevtoolCardListener);
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeSetContext(Context context) {
        LynxDevToolService.Companion.getClass();
        C2293041EiR.LIZ().globalDebugBridgeSetContext(context);
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public InterfaceC2293061EiT createLogBox(LynxDevtool devtool) {
        Intrinsics.checkNotNullParameter(devtool, "devtool");
        LynxDevToolService.Companion.getClass();
        return C2293041EiR.LIZ().createLogBox(devtool);
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Boolean globalDebugBridgePrepareRemoteDebug(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        LynxDevToolService.Companion.getClass();
        Boolean boolGlobalDebugBridgePrepareRemoteDebug = C2293041EiR.LIZ().globalDebugBridgePrepareRemoteDebug(scheme);
        Intrinsics.checkNotNullExpressionValue(boolGlobalDebugBridgePrepareRemoteDebug, "LynxDevToolService.INSTA…repareRemoteDebug(scheme)");
        return boolGlobalDebugBridgePrepareRemoteDebug;
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Boolean globalDebugBridgeShouldPrepareRemoteDebug(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LynxDevToolService.Companion.getClass();
        Boolean boolGlobalDebugBridgeShouldPrepareRemoteDebug = C2293041EiR.LIZ().globalDebugBridgeShouldPrepareRemoteDebug(url);
        Intrinsics.checkNotNullExpressionValue(boolGlobalDebugBridgeShouldPrepareRemoteDebug, "LynxDevToolService.INSTA…ldPrepareRemoteDebug(url)");
        return boolGlobalDebugBridgeShouldPrepareRemoteDebug;
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void devtoolEnvInit(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            LynxInternalDevToolEnv.INSTANCE.init(ctx);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("devtoolEnvInit failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("devtoolEnvInit failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void devtoolEnvSetDevToolLibraryLoader(INativeLibraryLoader iNativeLibraryLoader) {
        try {
            LynxInternalDevToolEnv.INSTANCE.setDevToolLibraryLoader(iNativeLibraryLoader);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("devtoolEnvSetDevToolLibraryLoader failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("devtoolEnvSetDevToolLibraryLoader failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public Set<String> getDevtoolGroupEnv(String str) {
        try {
            return LynxInternalDevToolEnv.INSTANCE.getDevtoolEnv(str);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolGroupEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb));
            return new LinkedHashSet();
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDevtoolGroupEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb2));
            return new LinkedHashSet();
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeSetAppInfo(Context context, Map<String, String> map) {
        LynxDevToolService.Companion.getClass();
        C2293041EiR.LIZ().globalDebugBridgeSetAppInfo(context, map);
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void setDevtoolEnv(String str, Object obj) {
        try {
            LynxInternalDevToolEnv.INSTANCE.setDevtoolEnv(str, obj);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDevtoolEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setDevtoolEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void setDevtoolGroupEnv(String str, Set<String> set) {
        try {
            LynxInternalDevToolEnv.INSTANCE.setDevtoolEnv(str, set);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDevtoolGroupEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setDevtoolGroupEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public boolean getDevtoolBooleanEnv(String str, Boolean bool) {
        try {
            return LynxInternalDevToolEnv.INSTANCE.getDevtoolEnv(str, bool);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolBooleanEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb));
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDevtoolBooleanEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb2));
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
            return Integer.valueOf(LynxInternalDevToolEnv.INSTANCE.getDevtoolEnv(str, num));
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolIntEnv failed, ");
            sb.append(e.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb));
            if (num != null) {
                iIntValue = num.intValue();
            }
            return Integer.valueOf(iIntValue);
        } catch (NoClassDefFoundError e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDevtoolIntEnv failed, ");
            sb2.append(e2.getMessage());
            LLog.e("LynxInternalDevtoolService", StringBuilderCache.release(sb2));
            if (num != null) {
                iIntValue = num.intValue();
            }
            return Integer.valueOf(iIntValue);
        }
    }

    @Override // com.lynx.tasm.service.ILynxDevToolService
    public void globalDebugBridgeOnPerfMetricsEvent(String str, JSONObject data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        LynxDevToolService.Companion.getClass();
        C2293041EiR.LIZ().globalDebugBridgeOnPerfMetricsEvent(str, data, i);
    }
}
