package com.lynx.canvas.audio;

import X.InterfaceC1765750vwQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonAudioModule;
import com.lynx.canvas.KryptonLLog;
import java.lang.ref.WeakReference;

/* loaded from: classes30.dex */
public class KryptonAurumAudioModule extends KryptonAudioModule {
    public static boolean mLoadAudioEffectSuccess;
    public static boolean mLoadAurumSuccess;
    public WeakReference<InterfaceC1765750vwQ> mWeakStatusListener;

    public static native boolean nativeLoadAudioEffectModuleFromPlugin(String str);

    public static native boolean nativeStartAudioEngine(long j);

    @Override // com.lynx.canvas.KryptonAudioModule
    public String engineType() {
        return "aurum";
    }

    private InterfaceC1765750vwQ getStatusListener() {
        WeakReference<InterfaceC1765750vwQ> weakReference = this.mWeakStatusListener;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.lynx.canvas.KryptonAudioModule
    public boolean loadAudioModule() {
        if (mLoadAurumSuccess) {
            KryptonLLog.i("KryptonAurum", "Aurum audio module has already been loaded");
            return true;
        }
        mLoadAurumSuccess = Krypton.inst().loadLibrary("kryptonaurum", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Load aurum audio module result ");
        sb.append(mLoadAurumSuccess);
        KryptonLLog.i("KryptonAurum", StringBuilderCache.release(sb));
        return mLoadAurumSuccess;
    }

    @Override // com.lynx.canvas.KryptonAudioModule
    public void setStatusListener(InterfaceC1765750vwQ interfaceC1765750vwQ) {
        if (interfaceC1765750vwQ == null) {
            this.mWeakStatusListener = null;
        } else {
            this.mWeakStatusListener = new WeakReference<>(interfaceC1765750vwQ);
        }
    }

    @Override // com.lynx.canvas.KryptonAudioModule
    public boolean startAudioEngine(KryptonApp kryptonApp) {
        if (kryptonApp == null) {
            KryptonLLog.e("KryptonAurum", "kryptonApp null");
            return false;
        }
        if (!loadAudioModule()) {
            KryptonLLog.e("KryptonAurum", "Aurum audio module has not been loaded");
            return false;
        }
        if (!nativeStartAudioEngine(kryptonApp.getJsEnv())) {
            KryptonLLog.e("KryptonAurum", "Start audio engine failed");
            return false;
        }
        KryptonLLog.i("KryptonAurum", "Start audio engine success");
        return true;
    }

    @Override // com.lynx.canvas.KryptonAudioModule
    public boolean loadAudioEffectModule(String str) {
        if (mLoadAudioEffectSuccess) {
            KryptonLLog.i("KryptonAurum", "Audio-effect module has already been loaded");
            return true;
        }
        if (str != null && str.length() != 0) {
            if (!nativeLoadAudioEffectModuleFromPlugin(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Load audio-effect module from plugin path ");
                sb.append(str);
                sb.append("failed");
                KryptonLLog.i("KryptonAurum", StringBuilderCache.release(sb));
                return false;
            }
        } else if (!Krypton.inst().loadLibrary("kryptonaudioeffect", true)) {
            KryptonLLog.w("KryptonAurum", "Load audio-effect module failed. You can try to call load() after related plugin being loaded.");
            return false;
        }
        mLoadAudioEffectSuccess = true;
        KryptonLLog.i("KryptonAurum", "Load audio-effect from plugin success");
        return true;
    }

    public static void onAudioStatusChange(KryptonApp kryptonApp, int i) {
        InterfaceC1765750vwQ statusListener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioStatusChange ");
        sb.append(i);
        KryptonLLog.i("KryptonAurum", StringBuilderCache.release(sb));
        KryptonAudioModule kryptonAudioModule = (KryptonAudioModule) kryptonApp.getModule(KryptonAudioModule.class);
        if (kryptonAudioModule == null || !(kryptonAudioModule instanceof KryptonAurumAudioModule) || (statusListener = ((KryptonAurumAudioModule) kryptonAudioModule).getStatusListener()) == null) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Unknown audio status ");
                        sb2.append(i);
                        KryptonLLog.w("KryptonAurum", StringBuilderCache.release(sb2));
                        return;
                    }
                    statusListener.LIZ();
                    return;
                }
                statusListener.LIZ();
                return;
            }
            statusListener.LIZ();
            return;
        }
        statusListener.LIZ();
    }
}
