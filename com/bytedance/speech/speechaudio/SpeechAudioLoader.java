package com.bytedance.speech.speechaudio;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechaudio.bridge.SpeechBridge;
import com.bytedance.speech.speechaudio.bridge.SpeechEngineBridge;
import com.mammon.audiosdk.bridge.SAMICoreBridge;
import com.mammon.audiosdk.bridge.SAMICoreHostBridge;

/* loaded from: classes46.dex */
public class SpeechAudioLoader {
    public static final String[] COMMON_LIB_ARRAY = new String[0];
    public static final String[] SDK_LIB_ARRAY = {"audioeffect"};
    public static final String[] PLUGIN_LIB_ARRAY = {"audioeffectpg"};
    public State state = State.UNKNOWN;
    public CommonPluginAdapter adapter = new DefaultAdapter(this);

    public interface PluginAdapter extends CommonPluginAdapter {
        @Override // com.bytedance.speech.speechaudio.CommonPluginAdapter
        boolean loadFromHost(String str);

        @Override // com.bytedance.speech.speechaudio.CommonPluginAdapter
        boolean loadFromPlugin(String str);
    }

    public static class SpeechAudioLoaderHolder {
        public static SpeechAudioLoader INSTANCE = new SpeechAudioLoader();
    }

    public enum State {
        UNKNOWN,
        PLUGIN_NOT_EXIST,
        PLUGIN_LOADED
    }

    public static SpeechAudioLoader getInstance() {
        return SpeechAudioLoaderHolder.INSTANCE;
    }

    public synchronized State getState() {
        return this.state;
    }

    public synchronized SpeechBridge createBridge() {
        load();
        if (this.state == State.PLUGIN_LOADED) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(getClass().getClassLoader(), "com.bytedance.speech.speechengine.bridge.SpeechPluginBridge");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass != null) {
                    return (SpeechBridge) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.newInstance();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.spe1.speechaudio.SpeechAudioLoader", "createBridge", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return new SpeechEngineBridge();
    }

    public synchronized SAMICoreBridge createSAMICoreBridge() {
        load();
        if (this.state == State.PLUGIN_LOADED) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(getClass().getClassLoader(), "com.mammon.audiosdk.bridge.SAMICorePluginBridge");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass != null) {
                    return (SAMICoreBridge) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.newInstance();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.spe1.speechaudio.SpeechAudioLoader", "createSAMICoreBridge", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return new SAMICoreHostBridge();
    }

    public synchronized State load() {
        if (this.state == State.UNKNOWN) {
            for (String str : COMMON_LIB_ARRAY) {
                if (!this.adapter.loadFromHost(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SpeechEngine load host library: ");
                    sb.append(str);
                    sb.append(" failed!");
                    throw new UnsatisfiedLinkError(StringBuilderCache.release(sb));
                }
            }
        }
        if (this.state != State.PLUGIN_LOADED) {
            String[] strArr = PLUGIN_LIB_ARRAY;
            if (strArr.length != 0) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (!this.adapter.loadFromPlugin(strArr[i])) {
                            break;
                        }
                        i++;
                    } else {
                        this.state = State.PLUGIN_LOADED;
                        break;
                    }
                }
            }
        }
        if (this.state == State.UNKNOWN) {
            for (String str2 : SDK_LIB_ARRAY) {
                if (!this.adapter.loadFromHost(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SpeechEngine load host library: ");
                    sb2.append(str2);
                    sb2.append(" failed!");
                    throw new UnsatisfiedLinkError(StringBuilderCache.release(sb2));
                }
            }
            this.state = State.PLUGIN_NOT_EXIST;
        }
        return this.state;
    }

    public static class DefaultAdapter implements PluginAdapter {
        public SpeechAudioLoader loader;

        @Override // com.bytedance.speech.speechaudio.SpeechAudioLoader.PluginAdapter, com.bytedance.speech.speechaudio.CommonPluginAdapter
        public boolean loadFromPlugin(String str) {
            return false;
        }

        public DefaultAdapter(SpeechAudioLoader speechAudioLoader) {
            this.loader = speechAudioLoader;
        }

        @Override // com.bytedance.speech.speechaudio.SpeechAudioLoader.PluginAdapter, com.bytedance.speech.speechaudio.CommonPluginAdapter
        public boolean loadFromHost(String str) {
            if (this.loader.state != State.UNKNOWN) {
                return true;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.spe1.speechaudio.SpeechAudioLoader$DefaultAdapter", "loadFromHost", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
    }

    public synchronized void setAdapter(CommonPluginAdapter commonPluginAdapter) {
        if (commonPluginAdapter != null) {
            this.adapter = commonPluginAdapter;
        } else {
            throw new NullPointerException("SpeechEngineLoader plugin adapter can't be null");
        }
    }
}
