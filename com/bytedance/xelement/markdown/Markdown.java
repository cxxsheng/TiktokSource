package com.bytedance.xelement.markdown;

import X.C2292771Ei0;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.xelement.markdown.MarkdownDocument;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.bytedance.xelement.markdown.MarkdownUI;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.service.LynxLazyInitializer;
import com.ttreader.tttext.lite.TTText;
import com.ttreader.tttext.lite.TTTextDefinition;

/* loaded from: classes46.dex */
public class Markdown {
    public static volatile C2292771Ei0 sInitializer;

    public static void ensureInitialized() {
        getInitializer().ensureInitialized();
    }

    public static void init() {
        getInitializer().initialize();
    }

    public static Behavior markdownBehavior() {
        return new Behavior() { // from class: X.1Ei8
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new MarkdownShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new MarkdownUI(lynxContext);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Ei0] */
    public static C2292771Ei0 getInitializer() {
        if (sInitializer == null) {
            synchronized (C2292771Ei0.class) {
                if (sInitializer == null) {
                    sInitializer = new LynxLazyInitializer() { // from class: X.1Ei0
                        @Override // com.lynx.tasm.service.LynxLazyInitializer
                        public final boolean doInitialize() {
                            try {
                                try {
                                    TraceEvent.beginSection("x-markdown.init");
                                    if (LynxEnv.inst().getLibraryLoader() != null) {
                                        LynxEnv.inst().getLibraryLoader().loadLibrary("lynx_markdown");
                                    } else {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lynx_markdown");
                                    }
                                    TTText.Initial();
                                    MarkdownDocument.initial();
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(TTTextDefinition.class.getName());
                                    LLog.i("Markdown", "MarkdownParser warm:" + new MarkdownDocument(null, null).hashCode());
                                    TraceEvent.endSection("x-markdown.init");
                                    return true;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.xe.mar4.Markdown$Initializer", "doInitialize", "java/lang/Exception", ProfileManager.VERSION);
                                    LLog.e("Markdown", "load library fail: " + e.toString());
                                    TraceEvent.endSection("x-markdown.init");
                                    return false;
                                }
                            } catch (Throwable th) {
                                TraceEvent.endSection("x-markdown.init");
                                throw th;
                            }
                        }
                    };
                }
            }
        }
        return sInitializer;
    }
}
