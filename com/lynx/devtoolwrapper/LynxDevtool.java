package com.lynx.devtoolwrapper;

import X.InterfaceC2293061EiT;
import android.util.DisplayMetrics;
import android.view.InputEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.LynxModule;
import com.lynx.jsbridge.LynxModuleFactory;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxDevToolDelegateImpl;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.PageReloadHelper;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.service.ILynxDevToolService;
import com.lynx.tasm.service.LynxServiceCenter;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class LynxDevtool {
    public static ILynxDevToolService LIZLLL;
    public InterfaceC2293061EiT LIZ;
    public PageReloadHelper LIZIZ;
    public WeakReference<LynxTemplateRender> LIZJ;
    public LynxBaseInspectorOwnerNG mOwner;

    public final LynxBaseInspectorOwnerNG LJFF() {
        return this.mOwner;
    }

    public final void LJIIIIZZ() {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.pauseCasting();
        }
    }

    public final void LJIIIZ() {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.continueCasting();
        }
    }

    public final void LJIIL() {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.onPageUpdate();
        }
    }

    public LynxDevtool() {
        LJI(null, null, true);
    }

    public String getDebugInfoUrl() {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            return lynxBaseInspectorOwnerNG.getDebugInfoUrl();
        }
        return "";
    }

    public final void LJ() {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.destroy();
            this.mOwner = null;
            LLog.i("LynxDevtool", "mOwner = null");
        }
    }

    public Boolean enableAirStrictMode() {
        LynxTemplateRender lynxTemplateRender = this.LIZJ.get();
        if (lynxTemplateRender != null) {
            return Boolean.valueOf(lynxTemplateRender.enableAirStrictMode());
        }
        return Boolean.FALSE;
    }

    public Map<String, Object> getAllJsSource() {
        LynxTemplateRender lynxTemplateRender = this.LIZJ.get();
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.getAllJsSource();
    }

    public LynxContext getLynxContext() {
        LynxTemplateRender lynxTemplateRender = this.LIZJ.get();
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.getLynxContext();
    }

    public String getTemplateUrl() {
        LynxTemplateRender lynxTemplateRender = this.LIZJ.get();
        if (lynxTemplateRender == null) {
            return "";
        }
        return lynxTemplateRender.getTemplateUrl();
    }

    public final void LIZLLL(String str) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.attachToDebugBridge(str);
        }
    }

    public final void LJIIJ(TemplateData templateData) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.onGlobalPropsUpdated(templateData);
        }
    }

    public final void LJIILJJIL(long j) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.onTemplateAssemblerCreated(j);
        }
    }

    public void onReceiveMessageEvent(ReadableMap readableMap) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.onReceiveMessageEvent(readableMap);
        }
    }

    public void onRootViewInputEvent(InputEvent inputEvent) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.onRootViewInputEvent(inputEvent);
        }
    }

    public final void LIZ(LynxView lynxView) {
        new WeakReference(lynxView);
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.attach(lynxView);
        }
    }

    public final void LIZJ(LynxUIOwner lynxUIOwner) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.attachLynxUIOwnerToAgent(lynxUIOwner);
            this.mOwner.setReloadHelper(this.LIZIZ);
        }
    }

    public final long LJII(String str) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            return lynxBaseInspectorOwnerNG.onBackgroundRuntimeCreated(str);
        }
        return 0L;
    }

    public final void LJIILL(LynxError lynxError) {
        InterfaceC2293061EiT interfaceC2293061EiT = this.LIZ;
        if (interfaceC2293061EiT != null) {
            interfaceC2293061EiT.LIZJ();
        }
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.showErrorMessageOnConsole(lynxError);
        }
    }

    public final void LJIILIIL(LynxModuleFactory lynxModuleFactory) {
        if (!LynxEnv.inst().isLynxDebugEnabled()) {
            return;
        }
        ILynxDevToolService iLynxDevToolService = LIZLLL;
        if (iLynxDevToolService == null) {
            LLog.e("LynxDevtool", "sDevToolService is null");
            return;
        }
        Class<? extends LynxModule> devToolSetModuleClass = iLynxDevToolService.getDevToolSetModuleClass();
        if (devToolSetModuleClass != null) {
            lynxModuleFactory.LIZLLL(devToolSetModuleClass.getSimpleName(), devToolSetModuleClass, null);
            LLog.i("LynxDevtool", "register LynxDevToolSetModule!");
        }
        Class<? extends LynxModule> devToolWebSocketModuleClass = LIZLLL.getDevToolWebSocketModuleClass();
        if (devToolWebSocketModuleClass != null) {
            lynxModuleFactory.LIZLLL(devToolWebSocketModuleClass.getSimpleName(), devToolWebSocketModuleClass, null);
            LLog.i("LynxDevtool", "register LynxWebSocketModule!");
        }
        Class<? extends LynxModule> lynxTrailModule = LIZLLL.getLynxTrailModule();
        if (lynxTrailModule != null) {
            lynxModuleFactory.LIZLLL(lynxTrailModule.getSimpleName(), lynxTrailModule, null);
            LLog.i("LynxDevtool", "register LynxTrailModule!");
        }
        if (this.mOwner != null) {
            LLog.i("LynxDevtool", "owner onRegisterModule");
            this.mOwner.LIZ();
        }
    }

    public void onPerfMetricsEvent(String str, JSONObject jSONObject) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.onPerfMetricsEvent(str, jSONObject);
        }
    }

    public final void LIZIZ(LynxView lynxView, LynxTemplateRender lynxTemplateRender) {
        new WeakReference(lynxView);
        this.LIZJ = new WeakReference<>(lynxTemplateRender);
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.attach(lynxView);
        }
        if (this.LIZIZ != null) {
            this.LIZIZ.attach(lynxTemplateRender);
        }
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG2 = this.mOwner;
        if (lynxBaseInspectorOwnerNG2 != null) {
            lynxBaseInspectorOwnerNG2.setDevToolDelegate(new LynxDevToolDelegateImpl(lynxTemplateRender));
        }
        DisplayMetrics screenMetrics = lynxTemplateRender.getLynxContext().getScreenMetrics();
        LJIILLIIL(screenMetrics.widthPixels, screenMetrics.heightPixels, screenMetrics.density);
    }

    public final void LJIILLIIL(int i, int i2, float f) {
        LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
        if (lynxBaseInspectorOwnerNG != null) {
            lynxBaseInspectorOwnerNG.updateScreenMetrics(i, i2, f);
        }
    }

    public final void LJIIJJI(byte[] bArr, TemplateData templateData, String str) {
        PageReloadHelper pageReloadHelper = this.LIZIZ;
        if (pageReloadHelper != null) {
            pageReloadHelper.loadFromLocalFile(bArr, templateData, str);
        }
        InterfaceC2293061EiT interfaceC2293061EiT = this.LIZ;
        if (interfaceC2293061EiT != null) {
            interfaceC2293061EiT.LIZIZ();
        }
    }

    public LynxDevtool(LynxView lynxView, LynxTemplateRender lynxTemplateRender, boolean z) {
        lynxTemplateRender.getLynxContext().getContext();
        LJI(lynxView, lynxTemplateRender, z);
    }

    public final void LJI(LynxView lynxView, LynxTemplateRender lynxTemplateRender, boolean z) {
        ILynxDevToolService iLynxDevToolService;
        ILynxDevToolService iLynxDevToolService2;
        TraceEvent.beginSection("LynxDevtool initialized");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Initialize LynxDevtool, lynxDebugEnabled:");
            sb.append(LynxEnv.inst().isLynxDebugEnabled());
            LLog.i("LynxDevtool", StringBuilderCache.release(sb));
            new WeakReference(lynxView);
            this.LIZJ = new WeakReference<>(lynxTemplateRender);
            if (LynxEnv.inst().isLynxDebugEnabled()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("devtoolEnabled:");
                sb2.append(LynxEnv.inst().isDevtoolEnabled());
                sb2.append(", logBoxEnabled:");
                sb2.append(LynxEnv.inst().isLogBoxEnabled());
                sb2.append(", enable_devtool_for_debuggable_view:");
                sb2.append(LynxEnv.inst().isDevtoolEnabledForDebuggableView());
                sb2.append(", debuggable:");
                sb2.append(z);
                LLog.i("LynxDevtool", StringBuilderCache.release(sb2));
                LIZLLL = (ILynxDevToolService) LynxServiceCenter.inst().getService(ILynxDevToolService.class);
                if ((LynxEnv.inst().isDevtoolEnabled() || (LynxEnv.inst().isDevtoolEnabledForDebuggableView() && z)) && (iLynxDevToolService = LIZLLL) != null) {
                    LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNGCreateInspectorOwner = iLynxDevToolService.createInspectorOwner(lynxView);
                    this.mOwner = lynxBaseInspectorOwnerNGCreateInspectorOwner;
                    if (lynxBaseInspectorOwnerNGCreateInspectorOwner != null) {
                        LLog.i("LynxDevtool", "owner init");
                    }
                }
                if (LynxEnv.inst().isLogBoxEnabled() && (iLynxDevToolService2 = LIZLLL) != null) {
                    this.LIZ = iLynxDevToolService2.createLogBox(this);
                    LLog.i("LynxDevtool", "LogBox init");
                }
                if (lynxTemplateRender != null) {
                    DisplayMetrics screenMetrics = lynxTemplateRender.getLynxContext().getScreenMetrics();
                    LJIILLIIL(screenMetrics.widthPixels, screenMetrics.heightPixels, screenMetrics.density);
                }
            }
            if (this.mOwner != null || this.LIZ != null) {
                this.LIZIZ = new PageReloadHelper(lynxTemplateRender);
            }
            LynxBaseInspectorOwnerNG lynxBaseInspectorOwnerNG = this.mOwner;
            if (lynxBaseInspectorOwnerNG != null) {
                lynxBaseInspectorOwnerNG.setDevToolDelegate(new LynxDevToolDelegateImpl(lynxTemplateRender));
            }
        } catch (Exception e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("failed to init LynxDevtool: ");
            sb3.append(e.toString());
            LLog.e("LynxDevtool", StringBuilderCache.release(sb3));
            this.mOwner = null;
            this.LIZ = null;
            this.LIZIZ = null;
        }
        TraceEvent.endSection("LynxDevtool initialized");
    }
}
