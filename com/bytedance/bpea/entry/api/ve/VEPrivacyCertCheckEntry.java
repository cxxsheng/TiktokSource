package com.bytedance.bpea.entry.api.ve;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS866S0100000_35;

/* loaded from: classes30.dex */
public final class VEPrivacyCertCheckEntry {

    public interface ApiInvoker<T> {
        T invoke();
    }

    public static final class AudioRecord {
        public static final Companion Companion = new Companion();

        @JvmStatic
        public static final <T> T release(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.release(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void release(Cert cert) {
            Companion.release(cert);
        }

        @JvmStatic
        public static final <T> T start(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.start(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void start(Cert cert) {
            Companion.start(cert);
        }

        @JvmStatic
        public static final <T> T stop(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.stop(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void stop(Cert cert) {
            Companion.stop(cert);
        }

        public static final class Companion {
            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void release(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio"}, "audio_release"));
            }

            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void start(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio"}, "audio_start"));
            }

            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void stop(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio"}, "audio_stop"));
            }

            @JvmStatic
            public final <T> T release(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio"}, "audio_release"), new ALambdaS866S0100000_35(apiInvoker, 128));
            }

            @JvmStatic
            public final <T> T start(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio"}, "audio_start"), new ALambdaS866S0100000_35(apiInvoker, 129));
            }

            @JvmStatic
            public final <T> T stop(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio"}, "audio_stop"), new ALambdaS866S0100000_35(apiInvoker, 130));
            }
        }
    }

    public static final class Camera {
        public static final Companion Companion = new Companion();

        @JvmStatic
        public static final <T> T close(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.close(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void close(Cert cert) {
            Companion.close(cert);
        }

        @JvmStatic
        public static final <T> T open(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.open(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void open(Cert cert) {
            Companion.open(cert);
        }

        public static final class Companion {
            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void close(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{UGCMonitor.TYPE_VIDEO}, "camera_close"));
            }

            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void open(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{UGCMonitor.TYPE_VIDEO}, "camera_open"));
            }

            @JvmStatic
            public final <T> T close(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{UGCMonitor.TYPE_VIDEO}, "camera_close"), new ALambdaS866S0100000_35(apiInvoker, 131));
            }

            @JvmStatic
            public final <T> T open(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{UGCMonitor.TYPE_VIDEO}, "camera_open"), new ALambdaS866S0100000_35(apiInvoker, 132));
            }
        }
    }

    public static final class MediaRecorder {
        public static final Companion Companion = new Companion();

        @JvmStatic
        public static final <T> T release(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.release(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void release(Cert cert) {
            Companion.release(cert);
        }

        @JvmStatic
        public static final <T> T start(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.start(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void start(Cert cert) {
            Companion.start(cert);
        }

        @JvmStatic
        public static final <T> T stop(Cert cert, ApiInvoker<T> apiInvoker) {
            return (T) Companion.stop(cert, apiInvoker);
        }

        @Deprecated(message = "use api with ApiInvoker instead")
        @JvmStatic
        public static final void stop(Cert cert) {
            Companion.stop(cert);
        }

        public static final class Companion {
            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void release(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio", UGCMonitor.TYPE_VIDEO}, "mediaRecord_release"));
            }

            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void start(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio", UGCMonitor.TYPE_VIDEO}, "mediaRecord_start"));
            }

            @Deprecated(message = "use api with ApiInvoker instead")
            @JvmStatic
            public final void stop(Cert cert) {
                BaseAuthEntry.Companion.check(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio", UGCMonitor.TYPE_VIDEO}, "mediaRecord_stop"));
            }

            @JvmStatic
            public final <T> T release(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio", UGCMonitor.TYPE_VIDEO}, "mediaRecord_release"), new ALambdaS866S0100000_35(apiInvoker, 133));
            }

            @JvmStatic
            public final <T> T start(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio", UGCMonitor.TYPE_VIDEO}, "mediaRecord_start"), new ALambdaS866S0100000_35(apiInvoker, 134));
            }

            @JvmStatic
            public final <T> T stop(Cert cert, ApiInvoker<T> apiInvoker) {
                return (T) BaseAuthEntry.Companion.checkAndCall(VEPrivacyCertCheckEntryKt.buildVEContext(cert, new String[]{"audio", UGCMonitor.TYPE_VIDEO}, "mediaRecord_stop"), new ALambdaS866S0100000_35(apiInvoker, 135));
            }
        }
    }
}
