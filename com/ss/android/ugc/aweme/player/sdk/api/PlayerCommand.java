package com.ss.android.ugc.aweme.player.sdk.api;

import X.InterfaceC788800UqB;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes36.dex */
public abstract class PlayerCommand<T> implements InterfaceC788800UqB {
    public final boolean a;
    public final TransmitHandler b;

    public Object LIZ() {
        return null;
    }

    public static abstract class Getter<T> extends PlayerCommand<T> {
        public final T c;
        public final String d;

        public Getter() {
            throw null;
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand
        public final Object LIZ() {
            return this.c;
        }

        @Override // X.InterfaceC788800UqB
        public final String LJJJJZI() {
            return this.d;
        }

        public static final class AudioVolume extends Getter<Float> {
            public static final AudioVolume INSTANCE = new AudioVolume();

            public AudioVolume() {
                super(Float.valueOf(1.0f), "audio_volume");
            }
        }

        public static final class PlayTimeSync extends Getter<Integer> {
            public static final PlayTimeSync INSTANCE = new PlayTimeSync();

            public PlayTimeSync() {
                super(-1, "play_time_sync");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Getter(Object obj, String str) {
            super(false);
            this.c = obj;
            this.d = str;
        }
    }

    public PlayerCommand(boolean z) {
        this.a = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayerCommand_<init>_mainHandler");
        this.b = transmitHandler;
    }
}
