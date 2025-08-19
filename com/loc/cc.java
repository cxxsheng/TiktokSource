package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* loaded from: classes41.dex */
public class cc {
    public static boolean a = false;
    public static int b = 20;
    public static int c = 20;
    public static WeakReference<bx> d;
    public static int e;

    public static class a extends cu {
        public static int a = 1;
        public static int b = 2;
        public static int c = 3;
        public CallbackRunnable _d_p;
        public Context d;
        public cb f;
        public int g;
        public List<cb> h;

        public a(Context context, int i) {
            this.d = context;
            this.g = i;
        }

        public a(Context context, int i, cb cbVar) {
            this(context, i);
            this.f = cbVar;
        }

        public a(Context context, int i, List<cb> list) {
            this(context, i);
            this.h = list;
        }

        @Override // com.loc.cu
        public final void a() {
            String str;
            String str2;
            cb cbVar;
            int i = this.g;
            if (i == 1) {
                try {
                    if (this.d == null || this.f == null) {
                        return;
                    }
                    synchronized (cc.class) {
                        if (this.d == null || (cbVar = this.f) == null) {
                            return;
                        }
                        cc.a(this.d, cbVar.a());
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    str = "stm";
                    str2 = "as";
                }
            } else {
                if (i != 2) {
                    if (i == 3) {
                        try {
                            if (this.d == null) {
                                return;
                            }
                            bx bxVarA = cd.a(cc.d);
                            cd.a(this.d, bxVarA, au.h, 1000, 307200, "2");
                            if (bxVarA.g == null) {
                                bxVarA.g = new ce(new ci(this.d, new cf(new cj(new cl()))));
                            }
                            bxVarA.h = 3600000;
                            if (TextUtils.isEmpty(bxVarA.i)) {
                                bxVarA.i = "cKey";
                            }
                            if (bxVarA.f == null) {
                                Context context = this.d;
                                bxVarA.f = new cp(context, bxVarA.h, bxVarA.i, new cm(bxVarA.a, new cn(context, cc.a, cc.c * 1024, cc.b * 1024, "staticUpdate", cc.e * 1024)));
                            }
                            by.a(bxVarA);
                            return;
                        } catch (Throwable th2) {
                            aw.b(th2, "stm", "usd");
                            return;
                        }
                    }
                    return;
                }
                try {
                    synchronized (cc.class) {
                        if (this.h == null || this.d == null) {
                            return;
                        }
                        byte[] byteArray = new byte[0];
                        ByteArrayOutputStream byteArrayOutputStream = null;
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                for (cb cbVar2 : this.h) {
                                    if (cbVar2 != null) {
                                        byteArrayOutputStream2.write(cbVar2.a());
                                    }
                                }
                                byteArray = byteArrayOutputStream2.toByteArray();
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    cc.a(this.d, byteArray);
                                    return;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    aw.b(th, "stm", "aStB");
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Throwable th5) {
                                            th = th5;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            cc.a(this.d, byteArray);
                                            return;
                                        }
                                    }
                                    cc.a(this.d, byteArray);
                                    return;
                                } finally {
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        cc.a(this.d, byteArray);
                        return;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str = "stm";
                    str2 = "apb";
                }
            }
            aw.b(th, str, str2);
        }
    }

    public static void a(Context context) {
        ct.a().b(new a(context, a.c));
    }

    public static /* synthetic */ void a(Context context, byte[] bArr) {
        bx bxVarA = cd.a(d);
        cd.a(context, bxVarA, au.h, 1000, 307200, "2");
        if (bxVarA.e == null) {
            bxVarA.e = new bf();
        }
        Random random = new Random();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Integer.toString(random.nextInt(100)));
        sb.append(Long.toString(System.nanoTime()));
        try {
            by.a(StringBuilderCache.release(sb), bArr, bxVarA);
        } catch (Throwable th) {
            aw.b(th, "stm", "wts");
        }
    }

    public static synchronized void a(cb cbVar, Context context) {
        ct.a().b(new a(context, a.a, cbVar));
    }

    public static synchronized void a(List<cb> list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    ct.a().b(new a(context, a.b, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void a(boolean z, int i) {
        a = z;
        e = Math.max(0, i);
    }

    public static synchronized void b(List<cb> list, Context context) {
        try {
            List<cb> listB = br.b();
            if (listB != null && listB.size() > 0) {
                list.addAll(listB);
            }
        } catch (Throwable unused) {
        }
        a(list, context);
    }
}
