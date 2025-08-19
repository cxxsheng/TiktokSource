package com.bytedance.ies.ugc.aweme.classroom.background.audio;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BackgroundAudioConfig {
    public final Class<? extends Activity> LIZ;
    public final boolean LIZIZ;
    public final MediaNotificationConfig LIZJ;

    public BackgroundAudioConfig() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BackgroundAudioConfig) {
            return CheckNpe.checkEqual(((BackgroundAudioConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BackgroundAudioConfig:%s,%s,%s", LIZ());
    }

    /* loaded from: classes42.dex */
    public static final class MediaNotificationConfig {
        public final int LIZ;
        public final int LIZIZ;
        public final int LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final String LJFF;
        public final String LJI;

        public MediaNotificationConfig() {
            this(0);
        }

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MediaNotificationConfig) {
                return CheckNpe.checkEqual(((MediaNotificationConfig) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("BackgroundAudioConfig$MediaNotificationConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public MediaNotificationConfig(int i) {
            this.LIZ = R.id.dtu;
            this.LIZIZ = R.drawable.__res_0x7f080071;
            this.LIZJ = R.drawable.__res_0x7f081032;
            this.LIZLLL = "background_audio_service";
            this.LJ = "媒体播放服务";
            this.LJFF = "BACKGROUND_AUDIO_SERVICE";
            this.LJI = "BACKGROUND_AUDIO_SERVICE";
        }
    }

    public BackgroundAudioConfig(Class startActivityClass, boolean z, MediaNotificationConfig notificationConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 2) != 0 ? true : z;
        notificationConfig = (i & 4) != 0 ? new MediaNotificationConfig(0) : notificationConfig;
        Intrinsics.checkNotNullParameter(startActivityClass, "startActivityClass");
        Intrinsics.checkNotNullParameter(notificationConfig, "notificationConfig");
        this.LIZ = startActivityClass;
        this.LIZIZ = z;
        this.LIZJ = notificationConfig;
    }
}
