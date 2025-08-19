package com.ss.android.ugc.aweme.player.plugin.mediasession.notification;

import X.C2201321Ayt;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.support.v4.media.session.MediaSessionCompat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NotificationFactory {
    public final Context LIZ;
    public final C2201321Ayt LIZIZ;
    public final MediaSessionCompat.Token LIZJ;
    public final ComponentName LIZLLL;
    public final int LJ;
    public final Lazy LJFF;

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Notification LIZ(X.C2199951Awg r14) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.mediasession.notification.NotificationFactory.LIZ(X.1Awg):android.app.Notification");
    }

    public final PendingIntent LIZIZ(int i, Intent intent) {
        PendingIntent service = PendingIntent.getService(this.LIZ, i, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return service;
    }

    public NotificationFactory(Context mContext, C2201321Ayt mConfig, MediaSessionCompat.Token mToken, ComponentName mServiceComponentName) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(mToken, "mToken");
        Intrinsics.checkNotNullParameter(mServiceComponentName, "mServiceComponentName");
        this.LIZ = mContext;
        this.LIZIZ = mConfig;
        this.LIZJ = mToken;
        this.LIZLLL = mServiceComponentName;
        this.LJ = hashCode();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(518));
    }
}
