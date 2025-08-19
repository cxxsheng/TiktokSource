package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.UnknownHostException;

/* loaded from: classes3.dex */
public final class el {

    public static class a {
        public eh a;

        /* renamed from: a, reason: collision with other field name */
        public String f482a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1454a(Exception exc) {
        if (exc != null) {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    public static a a(Exception exc) {
        m1454a(exc);
        boolean z = exc instanceof fh;
        Exception excA = exc;
        if (z) {
            fh fhVar = (fh) exc;
            excA = exc;
            if (fhVar.a() != null) {
                excA = fhVar.a();
            }
        }
        a aVar = new a();
        String message = excA.getMessage();
        if (excA.getCause() != null) {
            message = excA.getCause().getMessage();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(excA.getClass().getSimpleName());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        int iA = fb.a(excA);
        if (iA != 0) {
            aVar.a = eh.a(eh.GSLB_REQUEST_SUCCESS.a() + iA);
        }
        if (aVar.a == null) {
            aVar.a = eh.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.a == eh.GSLB_TCP_ERR_OTHER) {
            aVar.f482a = strRelease;
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    public static a b(Exception exc) {
        Throwable cause;
        m1454a(exc);
        boolean z = exc instanceof fh;
        Exception excA = exc;
        if (z) {
            fh fhVar = (fh) exc;
            excA = exc;
            if (fhVar.a() != null) {
                excA = fhVar.a();
            }
        }
        a aVar = new a();
        String message = excA.getMessage();
        if (excA.getCause() != null) {
            message = excA.getCause().getMessage();
        }
        int iA = fb.a(excA);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(excA.getClass().getSimpleName());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        if (iA != 0) {
            eh ehVarA = eh.a(eh.CONN_SUCCESS.a() + iA);
            aVar.a = ehVarA;
            if (ehVarA == eh.CONN_BOSH_ERR && (cause = excA.getCause()) != null && (cause instanceof UnknownHostException)) {
                aVar.a = eh.CONN_BOSH_UNKNOWNHOST;
            }
        } else {
            aVar.a = eh.CONN_XMPP_ERR;
        }
        eh ehVar = aVar.a;
        if (ehVar == eh.CONN_TCP_ERR_OTHER || ehVar == eh.CONN_XMPP_ERR || ehVar == eh.CONN_BOSH_ERR) {
            aVar.f482a = strRelease;
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    public static a c(Exception exc) {
        m1454a(exc);
        boolean z = exc instanceof fh;
        Exception excA = exc;
        if (z) {
            fh fhVar = (fh) exc;
            excA = exc;
            if (fhVar.a() != null) {
                excA = fhVar.a();
            }
        }
        a aVar = new a();
        String message = excA.getMessage();
        if (excA.getCause() != null) {
            message = excA.getCause().getMessage();
        }
        int iA = fb.a(excA);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(excA.getClass().getSimpleName());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        if (iA != 105) {
            if (iA != 199) {
                if (iA != 499) {
                    if (iA != 109) {
                        if (iA != 110) {
                            aVar.a = eh.BIND_XMPP_ERR;
                        } else {
                            aVar.a = eh.BIND_TCP_BROKEN_PIPE;
                        }
                    } else {
                        aVar.a = eh.BIND_TCP_CONNRESET;
                    }
                } else {
                    aVar.a = eh.BIND_BOSH_ERR;
                    if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                        aVar.a = eh.BIND_BOSH_ITEM_NOT_FOUND;
                    }
                }
            } else {
                aVar.a = eh.BIND_TCP_ERR;
            }
        } else {
            aVar.a = eh.BIND_TCP_READ_TIMEOUT;
        }
        eh ehVar = aVar.a;
        if (ehVar == eh.BIND_TCP_ERR || ehVar == eh.BIND_XMPP_ERR || ehVar == eh.BIND_BOSH_ERR) {
            aVar.f482a = strRelease;
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    public static a d(Exception exc) {
        m1454a(exc);
        boolean z = exc instanceof fh;
        Exception excA = exc;
        if (z) {
            fh fhVar = (fh) exc;
            excA = exc;
            if (fhVar.a() != null) {
                excA = fhVar.a();
            }
        }
        a aVar = new a();
        String message = excA.getMessage();
        int iA = fb.a(excA);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(excA.getClass().getSimpleName());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        if (iA != 105) {
            if (iA != 199) {
                if (iA != 499) {
                    if (iA != 109) {
                        if (iA != 110) {
                            aVar.a = eh.CHANNEL_XMPPEXCEPTION;
                        } else {
                            aVar.a = eh.CHANNEL_TCP_BROKEN_PIPE;
                        }
                    } else {
                        aVar.a = eh.CHANNEL_TCP_CONNRESET;
                    }
                } else {
                    aVar.a = eh.CHANNEL_BOSH_EXCEPTION;
                    if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                        aVar.a = eh.CHANNEL_BOSH_ITEMNOTFIND;
                    }
                }
            } else {
                aVar.a = eh.CHANNEL_TCP_ERR;
            }
        } else {
            aVar.a = eh.CHANNEL_TCP_READTIMEOUT;
        }
        eh ehVar = aVar.a;
        if (ehVar == eh.CHANNEL_TCP_ERR || ehVar == eh.CHANNEL_XMPPEXCEPTION || ehVar == eh.CHANNEL_BOSH_EXCEPTION) {
            aVar.f482a = strRelease;
        }
        return aVar;
    }
}
