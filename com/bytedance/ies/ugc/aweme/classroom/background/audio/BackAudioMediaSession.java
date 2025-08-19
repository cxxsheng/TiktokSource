package com.bytedance.ies.ugc.aweme.classroom.background.audio;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class BackAudioMediaSession {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Context LIZLLL;

    public final MediaSessionCompat LIZ() {
        return (MediaSessionCompat) this.LIZ.getValue();
    }

    public BackAudioMediaSession(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = context;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 35));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(21));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(5));
    }

    public final void LIZIZ(String str, String str2, Long l, Bitmap bitmap) {
        if (str != null) {
            ((MediaMetadataCompat.Builder) this.LIZIZ.getValue()).putString("android.media.metadata.MEDIA_ID", str);
        }
        if (str2 != null) {
            ((MediaMetadataCompat.Builder) this.LIZIZ.getValue()).putString("android.media.metadata.TITLE", str2);
        }
        if (l != null) {
            ((MediaMetadataCompat.Builder) this.LIZIZ.getValue()).putLong("android.media.metadata.DURATION", l.longValue());
        }
        if (bitmap != null && !bitmap.isRecycled() && StringsKt__StringsJVMKt.equals(Build.MANUFACTURER, "xiaomi", true)) {
            ((MediaMetadataCompat.Builder) this.LIZIZ.getValue()).putBitmap("android.media.metadata.ART", bitmap);
        }
        LIZ().setMetadata(((MediaMetadataCompat.Builder) this.LIZIZ.getValue()).build());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.Integer r19, java.lang.Long r20, java.lang.Float r21, java.lang.Boolean r22, java.lang.Boolean r23, java.lang.Boolean r24, java.lang.Boolean r25) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.background.audio.BackAudioMediaSession.LIZJ(java.lang.Integer, java.lang.Long, java.lang.Float, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean):void");
    }
}
