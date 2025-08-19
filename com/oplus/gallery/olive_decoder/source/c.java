package com.oplus.gallery.olive_decoder.source;

import X.InterfaceC2338801Ga3;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes30.dex */
public final class c implements InterfaceC2338801Ga3 {
    public final String LIZ;
    public final File LIZIZ;
    public final Lazy LIZJ;

    public c(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
        this.LIZIZ = new File(filePath);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new a());
    }

    @Override // X.InterfaceC2338801Ga3
    public final InputStream b() {
        if (this.LIZIZ.exists()) {
            return new FileInputStream(this.LIZ);
        }
        return null;
    }

    @Override // X.InterfaceC2338801Ga3
    public final long a() {
        return ((Number) this.LIZJ.getValue()).longValue();
    }

    public static final class a extends Lambda implements Function0<Long> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Long invoke() {
            long length;
            if (!new File(c.this.LIZ).exists()) {
                length = 0;
            } else {
                length = new File(c.this.LIZ).length();
            }
            return Long.valueOf(length);
        }
    }
}
