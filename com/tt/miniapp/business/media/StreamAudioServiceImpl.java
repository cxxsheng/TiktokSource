package com.tt.miniapp.business.media;

import X.C1795170whs;
import X.InterfaceC1795150whq;
import X.InterfaceC1795250wi0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpAudioResult;
import com.tt.miniapp.audio.audiocontext.AudioManager;
import com.tt.miniapp.audio.audiocontext.StreamAudio;
import com.tt.miniapp.audio.module.StreamAudioStateModule;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class StreamAudioServiceImpl extends StreamAudioService {
    public final StreamAudio audioManager;
    public static final Companion Companion = new Companion();
    public static final AtomicInteger AUDIO_ID = new AtomicInteger(0);

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        releaseAllPlayers();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public void onEnterBackground() {
        this.audioManager.onEnterBackground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public void onEnterForeground() {
        this.audioManager.onEnterForeground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public void releaseAllPlayers() {
        this.audioManager.releaseAllPlayers();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamAudioServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.audioManager = new StreamAudio(context);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public void createAudioInstance(InterfaceC1795150whq<Integer> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int andIncrement = AUDIO_ID.getAndIncrement();
        this.audioManager.getReport().reportCreate(Integer.valueOf(andIncrement));
        callback.onSucceed(Integer.valueOf(andIncrement));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public BdpAudioResult getAudioState(int i) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AudioManager.AudioState audioState = this.audioManager.getAudioState(i, new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.StreamAudioServiceImpl$getAudioState$audioState$1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i2, String str, Throwable th) {
                int i3;
                objectRef.element = str;
                Ref.IntRef intRef2 = intRef;
                if (i2 == 1001) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                intRef2.element = i3;
            }
        });
        if (audioState != null) {
            return new BdpAudioResult(true, 0, null, new C1795170whs(audioState.obeyMuteSwitch, audioState.autoplay, audioState.volume, audioState.playbackRate, audioState.numOfChannels, audioState.sampleBit, audioState.sampleRate));
        }
        return new BdpAudioResult(false, intRef.element, (String) objectRef.element, null);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public void destroyAudioInstance(int i, final InterfaceC1795250wi0 resultLessCallback) {
        Intrinsics.checkNotNullParameter(resultLessCallback, "resultLessCallback");
        this.audioManager.getReport().reportDestroy(Integer.valueOf(i));
        this.audioManager.releaseAudio(i, new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.StreamAudioServiceImpl.destroyAudioInstance.1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
                resultLessCallback.onSucceed();
            }

            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i2, String str, Throwable th) {
                if (i2 == 1001) {
                    InterfaceC1795250wi0 interfaceC1795250wi0 = resultLessCallback;
                    if (str == null) {
                        str = "";
                    }
                    interfaceC1795250wi0.onFailed(2, str);
                    return;
                }
                resultLessCallback.onFailed(1, "Failed to destroy audio instance");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public void setAudioState(SandboxJsonObject json, final InterfaceC1795250wi0 callback) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.audioManager.setAudioState(new StreamAudioStateModule(json), new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.StreamAudioServiceImpl.setAudioState.1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
                callback.onSucceed();
            }

            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i, String str, Throwable th) {
                if (i != 1001) {
                    if (i != 1005) {
                        InterfaceC1795250wi0 interfaceC1795250wi0 = callback;
                        if (str == null) {
                            str = "";
                        }
                        interfaceC1795250wi0.onFailed(1, str);
                        return;
                    }
                    InterfaceC1795250wi0 interfaceC1795250wi02 = callback;
                    if (str == null) {
                        str = "";
                    }
                    interfaceC1795250wi02.onFailed(4, str);
                    return;
                }
                InterfaceC1795250wi0 interfaceC1795250wi03 = callback;
                if (str == null) {
                    str = "";
                }
                interfaceC1795250wi03.onFailed(2, str);
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            onEnterForeground();
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            onEnterBackground();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService
    public void operateAudio(int i, String command, final InterfaceC1795250wi0 callback, Object... args) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(args, "args");
        AudioManager.TaskListener taskListener = new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.StreamAudioServiceImpl$operateAudio$taskListener$1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
                callback.onSucceed();
            }

            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i2, String str, Throwable th) {
                if (i2 != 1001) {
                    if (i2 != 1002) {
                        switch (i2) {
                            case 1006:
                                InterfaceC1795250wi0 interfaceC1795250wi0 = callback;
                                if (str == null) {
                                    str = "";
                                }
                                interfaceC1795250wi0.onFailed(5, str);
                                break;
                            case 1007:
                                InterfaceC1795250wi0 interfaceC1795250wi02 = callback;
                                if (str == null) {
                                    str = "";
                                }
                                interfaceC1795250wi02.onFailed(6, str);
                                break;
                            case 1008:
                                InterfaceC1795250wi0 interfaceC1795250wi03 = callback;
                                if (str == null) {
                                    str = "";
                                }
                                interfaceC1795250wi03.onFailed(7, str);
                                break;
                            default:
                                InterfaceC1795250wi0 interfaceC1795250wi04 = callback;
                                if (str == null) {
                                    str = "";
                                }
                                interfaceC1795250wi04.onFailed(1, str);
                                break;
                        }
                        return;
                    }
                    InterfaceC1795250wi0 interfaceC1795250wi05 = callback;
                    if (str == null) {
                        str = "";
                    }
                    interfaceC1795250wi05.onFailed(3, str);
                    return;
                }
                InterfaceC1795250wi0 interfaceC1795250wi06 = callback;
                if (str == null) {
                    str = "";
                }
                interfaceC1795250wi06.onFailed(2, str);
            }
        };
        int iHashCode = command.hashCode();
        if (iHashCode != 3443508) {
            if (iHashCode != 49803519) {
                if (iHashCode == 106440182 && command.equals("pause")) {
                    this.audioManager.pause(i, taskListener);
                    return;
                }
            } else if (command.equals("addAudioData")) {
                StreamAudio streamAudio = this.audioManager;
                Object obj = args[0];
                if (obj instanceof byte[]) {
                    bArr = (byte[]) obj;
                } else {
                    bArr = null;
                }
                streamAudio.addAudioData(i, bArr, taskListener);
                return;
            }
        } else if (command.equals("play")) {
            this.audioManager.play(i, taskListener);
            return;
        }
        callback.onFailed(1, "unknown command");
    }
}
