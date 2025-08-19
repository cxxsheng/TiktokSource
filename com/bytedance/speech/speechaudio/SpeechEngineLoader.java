package com.bytedance.speech.speechaudio;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechaudio.SpeechAudioLoader;
import com.bytedance.speech.speechaudio.bridge.SpeechBridge;
import com.mammon.audiosdk.bridge.SAMICoreBridge;

/* loaded from: classes46.dex */
public class SpeechEngineLoader {

    public interface PluginAdapter extends CommonPluginAdapter {
        @Override // com.bytedance.speech.speechaudio.CommonPluginAdapter
        boolean loadFromHost(String str);

        @Override // com.bytedance.speech.speechaudio.CommonPluginAdapter
        boolean loadFromPlugin(String str);
    }

    public static class SpeechEngineLoaderHolder {
        public static SpeechEngineLoader INSTANCE = new SpeechEngineLoader();
    }

    public enum State {
        UNKNOWN,
        PLUGIN_NOT_EXIST,
        PLUGIN_LOADED
    }

    public static SpeechEngineLoader getInstance() {
        return SpeechEngineLoaderHolder.INSTANCE;
    }

    public SpeechEngineLoader() {
        SpeechAudioLoader.getInstance().getState();
    }

    public synchronized SpeechBridge createBridge() {
        return SpeechAudioLoader.getInstance().createBridge();
    }

    public synchronized SAMICoreBridge createSAMICoreBridge() {
        return SpeechAudioLoader.getInstance().createSAMICoreBridge();
    }

    public synchronized State getState() {
        return ConvertState(SpeechAudioLoader.getInstance().getState());
    }

    public synchronized State load() {
        return ConvertState(SpeechAudioLoader.getInstance().load());
    }

    /* renamed from: com.bytedance.speech.speechaudio.SpeechEngineLoader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$speech$speechaudio$SpeechAudioLoader$State;

        static {
            int[] iArr = new int[SpeechAudioLoader.State.values().length];
            $SwitchMap$com$bytedance$speech$speechaudio$SpeechAudioLoader$State = iArr;
            try {
                iArr[SpeechAudioLoader.State.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.spe1.speechaudio.SpeechEngineLoader$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$speech$speechaudio$SpeechAudioLoader$State[SpeechAudioLoader.State.PLUGIN_LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.spe1.speechaudio.SpeechEngineLoader$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$speech$speechaudio$SpeechAudioLoader$State[SpeechAudioLoader.State.PLUGIN_NOT_EXIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.spe1.speechaudio.SpeechEngineLoader$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public synchronized void setAdapter(PluginAdapter pluginAdapter) {
        SpeechAudioLoader.getInstance().setAdapter(pluginAdapter);
    }

    private State ConvertState(SpeechAudioLoader.State state) {
        int i = AnonymousClass1.$SwitchMap$com$bytedance$speech$speechaudio$SpeechAudioLoader$State[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return State.UNKNOWN;
                }
                return State.PLUGIN_NOT_EXIST;
            }
            return State.PLUGIN_LOADED;
        }
        return State.UNKNOWN;
    }
}
