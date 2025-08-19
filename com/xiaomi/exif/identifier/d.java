package com.xiaomi.exif.identifier;

import com.xiaomi.exif.identifier.b;
import com.xiaomi.exif.identifier.d;
import com.xiaomi.exif.l;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;

/* loaded from: classes41.dex */
public final class d {
    public final HashMap a;

    public d() {
        HashMap map = new HashMap();
        this.a = map;
        map.put(e.class, new e());
        map.put(c.class, new c());
        map.put(a.class, new a());
    }

    public final boolean a() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.a.forEach(new BiConsumer() { // from class: X.19wI
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                d.a(atomicBoolean, (Class) obj, (b) obj2);
            }
        });
        return atomicBoolean.get();
    }

    public final void a(final com.xiaomi.exif.d dVar) {
        this.a.forEach(new BiConsumer() { // from class: X.19wH
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) throws IOException {
                d.a(dVar, (Class) obj, (b) obj2);
            }
        });
    }

    public final void a(final byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        this.a.forEach(new BiConsumer() { // from class: X.19wG
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.LIZ.a(bArr, (Class) obj, (b) obj2);
            }
        });
    }

    public static /* synthetic */ void a(AtomicBoolean atomicBoolean, Class cls, b bVar) {
        if (bVar != null && bVar.e()) {
            atomicBoolean.set(true);
        }
    }

    public static void a(com.xiaomi.exif.d dVar, Class cls, b bVar) throws IOException {
        if (bVar.e()) {
            try {
                byte[] bArrB = bVar.b();
                byte[] bArrA = bVar.a();
                short length = (short) (bArrB.length + 2 + bArrA.length);
                dVar.a(bVar.c());
                dVar.a(length);
                dVar.a.write(bArrB);
                dVar.a.write(bArrA);
            } catch (IOException unused) {
            }
        }
    }

    public final /* synthetic */ void a(byte[] bArr, Class cls, b bVar) {
        if (l.a(bArr, bVar.b())) {
            bVar.a(Arrays.copyOfRange(bArr, bVar.b().length, bArr.length));
            this.a.put(cls, bVar);
        }
    }
}
