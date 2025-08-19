package ms.bd.c;

import X.InterfaceC442240HFr;

/* loaded from: classes3.dex */
public final class y0 {
    public static final y0 b = new y0();
    public InterfaceC442240HFr a;

    public static y0 a() {
        return b;
    }

    public final void a(InterfaceC442240HFr interfaceC442240HFr) {
        this.a = interfaceC442240HFr;
    }

    public final boolean a(String str) {
        InterfaceC442240HFr interfaceC442240HFr = this.a;
        if (interfaceC442240HFr == null) {
            return true;
        }
        try {
            return interfaceC442240HFr.LIZ(str);
        } catch (Throwable unused) {
            return true;
        }
    }
}
