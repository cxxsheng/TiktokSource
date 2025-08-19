package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes3.dex */
public class dv extends dw {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public PendingIntent f437a;
    public int b;

    /* renamed from: b, reason: collision with other field name */
    public Bitmap f438b;
    public int c;

    /* renamed from: c, reason: collision with other field name */
    public CharSequence f439c;

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public String mo1441a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.dw
    public String b() {
        return "notification_colorful_copy";
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public boolean mo1435a() {
        if (!j.m1702a()) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int iA = a(resources, "icon", "id", packageName);
        int iA2 = a(resources, MiPushMessage.KEY_TITLE, "id", packageName);
        int iA3 = a(resources, MiPushMessage.KEY_CONTENT, "id", packageName);
        if (iA == 0 || iA2 == 0 || iA3 == 0) {
            return false;
        }
        return true;
    }

    @Override // com.xiaomi.push.dw, com.xiaomi.push.du
    /* renamed from: a */
    public void mo1434a() {
        boolean z;
        int i;
        if (m1444b()) {
            super.mo1434a();
            Resources resources = a().getResources();
            String packageName = a().getPackageName();
            int iA = a(resources, "icon", "id", packageName);
            if (((dw) this).f440a == null) {
                a(iA);
            } else {
                m1440a().setImageViewBitmap(iA, ((dw) this).f440a);
            }
            int iA2 = a(resources, MiPushMessage.KEY_TITLE, "id", packageName);
            int iA3 = a(resources, MiPushMessage.KEY_CONTENT, "id", packageName);
            m1440a().setTextViewText(iA2, ((dw) this).f442a);
            m1440a().setTextViewText(iA3, ((dw) this).f447b);
            if (!TextUtils.isEmpty(this.f439c)) {
                int iA4 = a(resources, "buttonContainer", "id", packageName);
                int iA5 = a(resources, "button", "id", packageName);
                int iA6 = a(resources, "buttonBg", "id", packageName);
                m1440a().setViewVisibility(iA4, 0);
                m1440a().setTextViewText(iA5, this.f439c);
                m1440a().setOnClickPendingIntent(iA4, this.f437a);
                if (this.b != 16777216) {
                    int iA7 = a(70.0f);
                    int iA8 = a(29.0f);
                    m1440a().setImageViewBitmap(iA6, com.xiaomi.push.service.x.a(a(this.b, iA7, iA8, iA8 / 2.0f)));
                    RemoteViews remoteViewsM1440a = m1440a();
                    if (m1442a(this.b)) {
                        i = -1;
                    } else {
                        i = ViewCompat.MEASURED_STATE_MASK;
                    }
                    remoteViewsM1440a.setTextColor(iA5, i);
                }
            }
            int iA9 = a(resources, "bg", "id", packageName);
            int iA10 = a(resources, "container", "id", packageName);
            if (this.a != 16777216) {
                if (j.a(a()) >= 10) {
                    m1440a().setImageViewBitmap(iA9, com.xiaomi.push.service.x.a(a(this.a, 984, 192, 30.0f)));
                } else {
                    m1440a().setImageViewBitmap(iA9, com.xiaomi.push.service.x.a(a(this.a, 984, 192, 0.0f)));
                }
                a(m1440a(), iA10, iA2, iA3, m1442a(this.a));
            } else if (this.f438b != null) {
                if (j.a(a()) >= 10) {
                    m1440a().setImageViewBitmap(iA9, a(this.f438b, 30.0f));
                } else {
                    m1440a().setImageViewBitmap(iA9, this.f438b);
                }
                Map<String, String> map = ((dw) this).f445a;
                if (map != null && this.c == 16777216) {
                    c(map.get("notification_image_text_color"));
                }
                int i2 = this.c;
                if (i2 != 16777216 && m1442a(i2)) {
                    z = false;
                } else {
                    z = true;
                }
                a(m1440a(), iA10, iA2, iA3, z);
            } else if (Build.VERSION.SDK_INT >= 24) {
                m1440a().setViewVisibility(iA, 8);
                m1440a().setViewVisibility(iA9, 8);
                try {
                    av.a((Object) this, "setStyle", q.a(a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                    com.xiaomi.channel.commonutils.logger.b.m1119a("load class DecoratedCustomViewStyle failed");
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            a(bundle);
            a(m1440a());
            return;
        }
        m1443b();
    }

    @Override // com.xiaomi.push.du
    /* renamed from: a */
    public dv mo1436a(String str) {
        if (m1444b() && !TextUtils.isEmpty(str)) {
            try {
                this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return this;
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    public dv b(String str) {
        if (m1444b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return this;
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    public dv c(String str) {
        if (m1444b() && !TextUtils.isEmpty(str)) {
            try {
                this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return this;
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("parse colorful notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dw
    public dv a(Bitmap bitmap) {
        if (m1444b() && bitmap != null) {
            if (bitmap.getWidth() == 984 && bitmap.getHeight() >= 177 && bitmap.getHeight() <= 207) {
                this.f438b = bitmap;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m1119a("colorful notification bg image resolution error, must [984*177, 984*207]");
                return this;
            }
        }
        return this;
    }

    public dv a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (m1444b()) {
            super.a(0, charSequence, pendingIntent);
            this.f439c = charSequence;
            this.f437a = pendingIntent;
        }
        return this;
    }

    public dv(Context context, int i, String str) {
        super(context, i, str);
        this.a = ViewCompat.MEASURED_STATE_TOO_SMALL;
        this.b = ViewCompat.MEASURED_STATE_TOO_SMALL;
        this.c = ViewCompat.MEASURED_STATE_TOO_SMALL;
    }

    private Drawable a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    private void a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        int iA = a(6.0f);
        remoteViews.setViewPadding(i, iA, 0, iA, 0);
        if (z) {
            remoteViews.setTextColor(i2, -1);
            remoteViews.setTextColor(i3, -1);
        } else {
            remoteViews.setTextColor(i2, ViewCompat.MEASURED_STATE_MASK);
            remoteViews.setTextColor(i3, ViewCompat.MEASURED_STATE_MASK);
        }
    }
}
