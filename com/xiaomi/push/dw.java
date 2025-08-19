package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class dw extends du {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public Bitmap f440a;

    /* renamed from: a, reason: collision with other field name */
    public RemoteViews f441a;

    /* renamed from: a, reason: collision with other field name */
    public CharSequence f442a;

    /* renamed from: a, reason: collision with other field name */
    public String f443a;

    /* renamed from: a, reason: collision with other field name */
    public ArrayList<Notification.Action> f444a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f445a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f446a;
    public int b;

    /* renamed from: b, reason: collision with other field name */
    public CharSequence f447b;

    /* renamed from: b, reason: collision with other field name */
    public boolean f448b;

    /* renamed from: a, reason: collision with other method in class */
    public abstract String mo1441a();

    public void a(int i, Notification.Action action) {
    }

    /* renamed from: a */
    public abstract boolean mo1435a();

    public abstract String b();

    @Override // com.xiaomi.push.du
    /* renamed from: a */
    public void mo1434a() {
        super.mo1434a();
        Bundle bundle = new Bundle();
        if (m1439d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f448b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        bundle.putBoolean("mipush.customNotification", true);
        bundle.putInt("mipush.customLargeIconId", a("large_icon"));
        if (this.f444a.size() > 0) {
            Notification.Action[] actionArr = new Notification.Action[this.f444a.size()];
            this.f444a.toArray(actionArr);
            bundle.putParcelableArray("mipush.customActions", actionArr);
        }
        if (m1438c() || !com.xiaomi.push.service.ag.m1768a(a().getContentResolver())) {
            d();
        } else {
            bundle.putCharSequence("mipush.customTitle", this.f442a);
            bundle.putCharSequence("mipush.customContent", this.f447b);
        }
        a(bundle);
    }

    public Bitmap a(Bitmap bitmap, float f) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* renamed from: b, reason: collision with other method in class */
    public final boolean m1444b() {
        return this.f446a;
    }

    private void d() {
        super.setContentTitle(this.f442a);
        super.setContentText(this.f447b);
    }

    private boolean e() {
        if (m1439d() && f()) {
            return true;
        }
        return false;
    }

    private String c() {
        boolean zE = e();
        this.f448b = zE;
        if (zE) {
            return b();
        }
        return mo1441a();
    }

    /* renamed from: d, reason: collision with other method in class */
    private boolean m1439d() {
        if (!TextUtils.isEmpty(b()) && !TextUtils.isEmpty(this.f443a)) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final RemoteViews m1440a() {
        return this.f441a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m1443b() {
        super.setContentTitle(this.f442a);
        super.setContentText(this.f447b);
        Bitmap bitmap = this.f440a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    private boolean m1438c() {
        Map<String, String> map = this.f445a;
        if (map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"))) {
            return true;
        }
        return false;
    }

    private Bitmap a() {
        return com.xiaomi.push.service.x.a(g.m1526a(a(), this.f443a));
    }

    /* renamed from: c, reason: collision with other method in class */
    private void m1437c() {
        int iA = a(a().getResources(), c(), "layout", a().getPackageName());
        if (iA != 0) {
            this.f441a = new RemoteViews(a().getPackageName(), iA);
            this.f446a = mo1435a();
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a("create RemoteViews failed, no such layout resource was found");
        }
    }

    private boolean f() {
        List<StatusBarNotification> listM1766b = com.xiaomi.push.service.af.a(a(), this.f443a).m1766b();
        if (listM1766b != null && !listM1766b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : listM1766b) {
                if (statusBarNotification.getId() == this.a) {
                    if (statusBarNotification.getNotification() == null) {
                        return false;
                    }
                    return !r0.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }

    @Override // com.xiaomi.push.du
    public du a(Map<String, String> map) {
        this.f445a = map;
        return this;
    }

    public dw b(CharSequence charSequence) {
        this.f447b = charSequence;
        return this;
    }

    public dw a(Bitmap bitmap) {
        this.f440a = bitmap;
        return this;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setContentText(CharSequence charSequence) {
        b(charSequence);
        return this;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setContentTitle(CharSequence charSequence) {
        a(charSequence);
        return this;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setLargeIcon(Bitmap bitmap) {
        a(bitmap);
        return this;
    }

    public dw a(CharSequence charSequence) {
        this.f442a = charSequence;
        return this;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder addAction(Notification.Action action) {
        a(action);
        return this;
    }

    public int a(float f) {
        return (int) ((f * a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void a(int i) {
        Bitmap bitmapA = a();
        if (bitmapA != null) {
            m1440a().setImageViewBitmap(i, bitmapA);
            return;
        }
        int iB = g.b(a(), this.f443a);
        if (iB == 0) {
            return;
        }
        m1440a().setImageViewResource(i, iB);
    }

    public dw a(Notification.Action action) {
        if (action != null) {
            this.f444a.add(action);
        }
        int i = this.b;
        this.b = i + 1;
        a(i, action);
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final boolean m1442a(int i) {
        if ((Color.red(i) * 0.299d) + (Color.green(i) * 0.587d) + (Color.blue(i) * 0.114d) < 192.0d) {
            return true;
        }
        return false;
    }

    public dw(Context context, String str) {
        this(context, 0, str);
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        a(i, charSequence, pendingIntent);
        return this;
    }

    public dw(Context context, int i, String str) {
        super(context);
        this.f444a = new ArrayList<>();
        this.b = 0;
        this.f443a = str;
        this.a = i;
        m1437c();
    }

    public dw a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        a(new Notification.Action(i, charSequence, pendingIntent));
        return this;
    }
}
