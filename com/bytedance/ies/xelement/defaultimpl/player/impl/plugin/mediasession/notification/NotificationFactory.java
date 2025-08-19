package com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.notification;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.support.v4.media.session.MediaSessionCompat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NotificationFactory {
    public final Context LIZ;
    public final MediaSessionCompat.Token LIZIZ;
    public final int LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final PendingIntent LIZ(ComponentName componentName) {
        Context context = this.LIZ;
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("command_from_notification", 3);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 3, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(\n          …           flag\n        )");
        return broadcast;
    }

    public NotificationFactory(Context mContext, MediaSessionCompat.Token token, ComponentName notificationReceiverComponentName, int i) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(notificationReceiverComponentName, "notificationReceiverComponentName");
        this.LIZ = mContext;
        this.LIZIZ = token;
        this.LIZJ = i;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, notificationReceiverComponentName, 20));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, notificationReceiverComponentName, 19));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, notificationReceiverComponentName, 21));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, notificationReceiverComponentName, 24));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, notificationReceiverComponentName, 22));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, notificationReceiverComponentName, 23));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(43));
    }
}
