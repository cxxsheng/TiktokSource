package com.bytedance.bpea.entry.api.mediarecorder;

import android.media.MediaRecorder;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS846S0100000_15;

/* loaded from: classes30.dex */
public final class MediaRecorderEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void release(MediaRecorder mediaRecorder, Cert cert) {
        Companion.release(mediaRecorder, cert);
    }

    @JvmStatic
    public static final void start(MediaRecorder mediaRecorder, Cert cert) {
        Companion.start(mediaRecorder, cert);
    }

    @JvmStatic
    public static final void stop(MediaRecorder mediaRecorder, Cert cert) {
        Companion.stop(mediaRecorder, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final void release(MediaRecorder mediaRecorder, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildMediaContext(cert, "mediaRecord_release", 100501), new ALambdaS846S0100000_15(mediaRecorder, LivePhotoEditExperiments.DEFAULT));
        }

        @JvmStatic
        public final void start(MediaRecorder mediaRecorder, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildMediaContext(cert, "mediaRecord_start", 100502), new ALambdaS846S0100000_15(mediaRecorder, 501));
        }

        @JvmStatic
        public final void stop(MediaRecorder mediaRecorder, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildMediaContext(cert, "mediaRecord_stop", 100503), new ALambdaS846S0100000_15(mediaRecorder, 502));
        }

        private final CertContext buildMediaContext(Cert cert, String str, int i) {
            return new CertContext(cert, str, i, new String[]{"audio", UGCMonitor.TYPE_VIDEO}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
        }
    }
}
