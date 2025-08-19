package com.bytedance.speech.speechengine;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.bridge.SpeechBridge;
import com.bytedance.speech.speechengine.bridge.SpeechEngineBridge;

/* loaded from: classes46.dex */
public class SpeechEngineLoader {
    public PluginAdapter adapter;
    public State state;
    public static final String[] COMMON_LIB_ARRAY = {"audio_fingerprint_sdk"};
    public static final String[] SDK_LIB_ARRAY = {"speechengine"};
    public static final String[] PLUGIN_LIB_ARRAY = {"speechepg"};

    public interface PluginAdapter {
        boolean loadFromHost(String str);

        boolean loadFromPlugin(String str);
    }

    public enum State {
        UNKNOWN,
        PLUGIN_NOT_EXIST,
        PLUGIN_LOADED
    }

    public static class c {
        public static final SpeechEngineLoader LIZ = new SpeechEngineLoader();
    }

    public static SpeechEngineLoader getInstance() {
        return c.LIZ;
    }

    public synchronized State getState() {
        return this.state;
    }

    public SpeechEngineLoader() {
        this.state = State.UNKNOWN;
        this.adapter = new b(this);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return new SpeechEngineBridge();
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

    public static class b implements PluginAdapter {
        public final SpeechEngineLoader LIZ;

        public b(SpeechEngineLoader speechEngineLoader) {
            this.LIZ = speechEngineLoader;
        }

        @Override // com.bytedance.speech.speechengine.SpeechEngineLoader.PluginAdapter
        public final boolean loadFromHost(String str) {
            if (this.LIZ.state != State.UNKNOWN) {
                return true;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return true;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }

        @Override // com.bytedance.speech.speechengine.SpeechEngineLoader.PluginAdapter
        public final boolean loadFromPlugin(String str) {
            State state = this.LIZ.state;
            if (state != State.UNKNOWN) {
                if (state != State.PLUGIN_LOADED) {
                    return false;
                }
                return true;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return true;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
    }

    public synchronized void setAdapter(PluginAdapter pluginAdapter) {
        if (pluginAdapter != null) {
            this.adapter = pluginAdapter;
        } else {
            throw new NullPointerException("SpeechEngineLoader plugin adapter can't be null");
        }
    }
}
