package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.ax;
import com.xiaomi.push.ge;
import com.xiaomi.push.gt;
import com.xiaomi.push.gu;
import com.xiaomi.push.gv;
import com.xiaomi.push.gz;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import com.xiaomi.push.hf;
import com.xiaomi.push.hg;
import com.xiaomi.push.hh;
import com.xiaomi.push.hj;
import com.xiaomi.push.hl;
import com.xiaomi.push.hn;
import com.xiaomi.push.ho;
import com.xiaomi.push.hp;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class r {

    /* renamed from: com.xiaomi.mipush.sdk.r$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ge.values().length];
            a = iArr;
            try {
                iArr[ge.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ge.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ge.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ge.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ge.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ge.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ge.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ge.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ge.Notification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ge.Command.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static hp a(ge geVar, boolean z) {
        switch (AnonymousClass1.a[geVar.ordinal()]) {
            case 1:
                return new hf();
            case 2:
                return new hl();
            case 3:
                return new hj();
            case 4:
                return new hn();
            case 5:
                return new hh();
            case 6:
                return new gu();
            case 7:
                return new gz();
            case 8:
                return new hg();
            case 9:
                if (z) {
                    return new hd();
                }
                gv gvVar = new gv();
                gvVar.a(true);
                return gvVar;
            case 10:
                return new gz();
            default:
                return null;
        }
    }

    public static hp a(Context context, ha haVar) {
        byte[] bArrM1610a;
        if (haVar.m1612b()) {
            byte[] bArrA = f.a(context, haVar, d.ASSEMBLE_PUSH_FCM);
            if (bArrA == null) {
                bArrA = ax.m1235a(b.m1147a(context).d());
            }
            try {
                bArrM1610a = com.xiaomi.push.h.a(bArrA, haVar.m1610a());
            } catch (Exception e) {
                throw new l("the aes decrypt failed.", e);
            }
        } else {
            bArrM1610a = haVar.m1610a();
        }
        hp hpVarA = a(haVar.a(), haVar.f758b);
        if (hpVarA != null) {
            ho.a(hpVarA, bArrM1610a);
        }
        return hpVarA;
    }

    public static <T extends hp<T, ?>> ha a(Context context, T t2, ge geVar) {
        return a(context, t2, geVar, !geVar.equals(ge.Registration), context.getPackageName(), b.m1147a(context).m1148a());
    }

    public static <T extends hp<T, ?>> ha a(Context context, T t2, ge geVar, boolean z, String str, String str2) {
        return a(context, t2, geVar, z, str, str2, true);
    }

    public static <T extends hp<T, ?>> ha b(Context context, T t2, ge geVar, boolean z, String str, String str2) {
        return a(context, t2, geVar, z, str, str2, false);
    }

    public static <T extends hp<T, ?>> ha a(Context context, T t2, ge geVar, boolean z, String str, String str2, boolean z2) {
        byte[] bArrA = ho.a(t2);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("invoke convertThriftObjectToBytes method, return null.");
            return null;
        }
        ha haVar = new ha();
        if (z) {
            String strD = b.m1147a(context).d();
            if (TextUtils.isEmpty(strD)) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("regSecret is empty, return null");
                return null;
            }
            try {
                bArrA = com.xiaomi.push.h.b(ax.m1235a(strD), bArrA);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.d("encryption error. ");
            }
        }
        gt gtVar = new gt();
        gtVar.f678a = 5L;
        gtVar.f679a = "fakeid";
        haVar.a(gtVar);
        haVar.a(ByteBuffer.wrap(bArrA));
        haVar.a(geVar);
        haVar.b(z2);
        haVar.b(str);
        haVar.a(z);
        haVar.a(str2);
        return haVar;
    }
}
