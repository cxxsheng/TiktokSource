package com.oplus.gallery.olive_decoder.reader;

import X.C1A32;
import X.C2363071HVm;
import X.C2363081HVn;
import X.C2363121HVr;
import X.C2363131HVs;
import X.InterfaceC2338801Ga3;
import com.adobe.xmp.XMPException;
import java.io.InputStream;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes48.dex */
public final class a {
    public final InterfaceC2338801Ga3 LIZ;
    public Pair<? extends C1A32, C2363121HVr> LIZIZ;
    public final Lazy LIZJ;

    public a(InterfaceC2338801Ga3 readerSource) {
        Intrinsics.checkNotNullParameter(readerSource, "readerSource");
        this.LIZ = readerSource;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new C0184a());
    }

    /* renamed from: com.oplus.gallery.olive_decoder.reader.a$a, reason: collision with other inner class name */
    public static final class C0184a extends Lambda implements Function0<List<C2363081HVn>> {
        public C0184a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public List<C2363081HVn> invoke() {
            InputStream inputStreamB = a.this.LIZ.b();
            if (inputStreamB == null) {
                return null;
            }
            try {
                List<C2363081HVn> listLIZ = C2363071HVm.LIZ(inputStreamB, false);
                CloseableKt.closeFinally(inputStreamB, null);
                return listLIZ;
            } finally {
            }
        }
    }

    public final boolean LIZ() throws XMPException, NumberFormatException {
        C2363081HVn c2363081HVn;
        C2363121HVr second;
        InputStream inputStreamB = this.LIZ.b();
        if (inputStreamB != null) {
            try {
                List listLIZ = C2363071HVm.LIZ(inputStreamB, true);
                if (listLIZ != null) {
                    c2363081HVn = (C2363081HVn) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0);
                } else {
                    c2363081HVn = null;
                }
                CloseableKt.closeFinally(inputStreamB, null);
                if (c2363081HVn != null) {
                    Pair<? extends C1A32, C2363121HVr> pairLIZIZ = C2363131HVs.LIZIZ(c2363081HVn);
                    this.LIZIZ = pairLIZIZ;
                    if (pairLIZIZ == null || (second = pairLIZIZ.getSecond()) == null || second.LIZIZ != 1) {
                        return false;
                    }
                    return true;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamB, th);
                    throw th2;
                }
            }
        }
        return false;
    }
}
