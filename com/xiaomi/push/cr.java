package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class cr {

    /* renamed from: com.xiaomi.push.cr$1, reason: invalid class name */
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
                a[ge.MultiConnectionBroadcast.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ge.MultiConnectionResult.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ge.Notification.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ge.Command.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static int a(ge geVar) {
        return dr.a(geVar.a());
    }

    public static int a(Context context, int i) {
        int i2;
        int iA = fy.a(context);
        if (-1 == iA) {
            return -1;
        }
        if (iA == 0) {
            i2 = 13;
        } else {
            i2 = 11;
        }
        return (i * i2) / 10;
    }

    public static int a(hp hpVar, ge geVar) {
        int iA;
        switch (AnonymousClass1.a[geVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return dr.a(geVar.a());
            case 11:
                iA = dr.a(geVar.a());
                if (hpVar != null) {
                    try {
                        if (hpVar instanceof gv) {
                            String str = ((gv) hpVar).f715d;
                            if (!TextUtils.isEmpty(str) && dr.a(dr.m1430a(str)) != -1) {
                                return dr.a(dr.m1430a(str));
                            }
                        } else if (hpVar instanceof hd) {
                            String str2 = ((hd) hpVar).f774d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (dr.a(dr.m1430a(str2)) != -1) {
                                    iA = dr.a(dr.m1430a(str2));
                                }
                                if (go.UploadTinyData.equals(dr.m1430a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Notification type error");
                        return iA;
                    }
                }
                return iA;
            case 12:
                iA = dr.a(geVar.a());
                if (hpVar != null) {
                    try {
                        if (hpVar instanceof gz) {
                            String strB = ((gz) hpVar).b();
                            if (!TextUtils.isEmpty(strB) && ec.a(strB) != -1) {
                                return ec.a(strB);
                            }
                        } else if (hpVar instanceof gy) {
                            String strA = ((gy) hpVar).a();
                            if (!TextUtils.isEmpty(strA) && ec.a(strA) != -1) {
                                return ec.a(strA);
                            }
                        }
                    } catch (Exception unused2) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Command type error");
                    }
                }
                return iA;
            default:
                return -1;
        }
    }

    public static void a(String str, Context context, byte[] bArr) {
        if (context != null && bArr != null && bArr.length > 0) {
            ha haVar = new ha();
            try {
                ho.a(haVar, bArr);
                a(str, context, haVar, bArr.length);
            } catch (ht unused) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("fail to convert bytes to container");
            }
        }
    }

    public static void a(String str, Context context, int i, int i2) {
        if (i > 0 && i2 > 0) {
            int iA = a(context, i2);
            if (i != dr.a(go.UploadTinyData)) {
                ds.a(context.getApplicationContext()).a(str, i, 1L, iA);
            }
        }
    }

    public static void a(String str, Context context, ha haVar, int i) {
        ge geVarA;
        if (context != null && haVar != null && (geVarA = haVar.a()) != null) {
            int iA = a(geVarA);
            if (i <= 0) {
                byte[] bArrA = ho.a(haVar);
                if (bArrA != null) {
                    i = bArrA.length;
                } else {
                    i = 0;
                }
            }
            a(str, context, iA, i);
        }
    }

    public static void a(String str, Context context, hp hpVar, ge geVar, int i) {
        a(str, context, a(hpVar, geVar), i);
    }
}
