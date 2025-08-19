package com.bytedance.bpea.entry.api.audiorecord;

import android.media.AudioRecord;
import android.media.MediaSyncEvent;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;

/* loaded from: classes30.dex */
public final class AudioRecordEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void release(AudioRecord audioRecord, Cert cert) {
        Companion.release(audioRecord, cert);
    }

    @JvmStatic
    public static final void startRecording(AudioRecord audioRecord, MediaSyncEvent mediaSyncEvent, Cert cert) {
        Companion.startRecording(audioRecord, mediaSyncEvent, cert);
    }

    @JvmStatic
    public static final void startRecording(AudioRecord audioRecord, Cert cert) {
        Companion.startRecording(audioRecord, cert);
    }

    @JvmStatic
    public static final void stop(AudioRecord audioRecord, Cert cert) {
        Companion.stop(audioRecord, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final void release(AudioRecord audioRecord, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildAudioContext(cert, "audio_release", 100403), new ALambdaS846S0100000_15(audioRecord, 496));
        }

        @JvmStatic
        public final void startRecording(AudioRecord audioRecord, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildAudioContext(cert, "audio_start", 100400), new ALambdaS846S0100000_15(audioRecord, 497));
        }

        @JvmStatic
        public final void stop(AudioRecord audioRecord, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildAudioContext(cert, "audio_stop", 100401), new ALambdaS846S0100000_15(audioRecord, 498));
        }

        private final CertContext buildAudioContext(Cert cert, String str, int i) {
            return new CertContext(cert, str, i, new String[]{"audio"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
        }

        @JvmStatic
        public final void startRecording(AudioRecord audioRecord, MediaSyncEvent mediaSyncEvent, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildAudioContext(cert, "audio_start", 100400), new ALambdaS540S0200000_15(audioRecord, mediaSyncEvent, 66));
        }
    }
}
