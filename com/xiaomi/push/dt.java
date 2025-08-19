package com.xiaomi.push;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes3.dex */
public class dt extends dw {
    public int a;
    public Bitmap b;
    public Bitmap c;

    @Override // com.xiaomi.push.dw
    public dw a(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public String mo1441a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.dw
    public String b() {
        return null;
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo1435a() {
        if (!j.m1702a()) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int iA = a(a().getResources(), "bg", "id", a().getPackageName());
        int iA2 = a(resources, "icon", "id", packageName);
        int iA3 = a(resources, MiPushMessage.KEY_TITLE, "id", packageName);
        if (iA == 0 || iA2 == 0 || iA3 == 0 || j.a(a()) < 9) {
            return false;
        }
        return true;
    }

    @Override // com.xiaomi.push.dw, com.xiaomi.push.du
    /* renamed from: a, reason: collision with other method in class */
    public void mo1434a() {
        int i;
        if (m1444b() && this.b != null) {
            super.mo1434a();
            Resources resources = a().getResources();
            String packageName = a().getPackageName();
            int iA = a(resources, "bg", "id", packageName);
            if (j.a(a()) >= 10) {
                m1440a().setImageViewBitmap(iA, a(this.b, 30.0f));
            } else {
                m1440a().setImageViewBitmap(iA, this.b);
            }
            int iA2 = a(resources, "icon", "id", packageName);
            if (this.c != null) {
                m1440a().setImageViewBitmap(iA2, this.c);
            } else {
                a(iA2);
            }
            int iA3 = a(resources, MiPushMessage.KEY_TITLE, "id", packageName);
            m1440a().setTextViewText(iA3, ((dw) this).f442a);
            Map<String, String> map = ((dw) this).f445a;
            if (map != null && this.a == 16777216) {
                mo1436a(map.get("notification_image_text_color"));
            }
            RemoteViews remoteViewsM1440a = m1440a();
            int i2 = this.a;
            if (i2 != 16777216 && m1442a(i2)) {
                i = ViewCompat.MEASURED_STATE_MASK;
            } else {
                i = -1;
            }
            remoteViewsM1440a.setTextColor(iA3, i);
            a(m1440a());
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            a(bundle);
            return;
        }
        m1443b();
    }

    @Override // com.xiaomi.push.dw, android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setLargeIcon(Bitmap bitmap) {
        a(bitmap);
        return this;
    }

    public dt b(Bitmap bitmap) {
        if (m1444b() && bitmap != null) {
            this.c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.du
    /* renamed from: a */
    public dt mo1436a(String str) {
        if (m1444b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return this;
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dw
    public dt a(Bitmap bitmap) {
        if (m1444b() && bitmap != null) {
            if (bitmap.getWidth() == 984 && 184 <= bitmap.getHeight() && bitmap.getHeight() <= 1678) {
                this.b = bitmap;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m1119a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
                return this;
            }
        }
        return this;
    }

    public dt(Context context, String str) {
        super(context, str);
        this.a = ViewCompat.MEASURED_STATE_TOO_SMALL;
    }
}
