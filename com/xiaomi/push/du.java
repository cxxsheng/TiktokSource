package com.xiaomi.push;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes3.dex */
public class du extends Notification.Builder {
    public Context a;

    public du a(Map<String, String> map) {
        return this;
    }

    /* renamed from: a */
    public void mo1434a() {
    }

    public Context a() {
        return this.a;
    }

    @Override // android.app.Notification.Builder
    public Notification build() {
        mo1434a();
        return super.build();
    }

    public du(Context context) {
        super(context);
        this.a = context;
    }

    public du a(Bundle bundle) {
        super.addExtras(bundle);
        return this;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder addExtras(Bundle bundle) {
        a(bundle);
        return this;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setCustomContentView(RemoteViews remoteViews) {
        a(remoteViews);
        return this;
    }

    public du a(RemoteViews remoteViews) {
        if (Build.VERSION.SDK_INT >= 24) {
            super.setCustomContentView(remoteViews);
            return this;
        }
        super.setContent(remoteViews);
        return this;
    }

    public final int a(String str) {
        return a(a().getResources(), str, "id", a().getPackageName());
    }

    /* renamed from: a, reason: collision with other method in class */
    public du mo1436a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                av.a((Object) this, "setColor", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)));
                return this;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fail to set color. ");
                sb.append(e);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            }
        }
        return this;
    }

    public int a(Resources resources, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, str, str2, str3);
        }
        return 0;
    }
}
