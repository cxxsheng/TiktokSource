package com.oplus.gallery.olive_decoder_android.source;

import X.InterfaceC2338801Ga3;
import android.content.Context;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes30.dex */
public final class a implements InterfaceC2338801Ga3 {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final Lazy LIZJ;

    public a(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = context;
        this.LIZIZ = uri;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new C0185a());
    }

    @Override // X.InterfaceC2338801Ga3
    public final InputStream b() {
        return this.LIZ.getContentResolver().openInputStream(this.LIZIZ);
    }

    @Override // X.InterfaceC2338801Ga3
    public final long a() {
        return ((Number) this.LIZJ.getValue()).longValue();
    }

    /* renamed from: com.oplus.gallery.olive_decoder_android.source.a$a, reason: collision with other inner class name */
    public static final class C0185a extends Lambda implements Function0<Long> {
        public C0185a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Long invoke() throws FileNotFoundException {
            long jAvailable;
            InputStream inputStreamOpenInputStream = a.this.LIZ.getContentResolver().openInputStream(a.this.LIZIZ);
            if (inputStreamOpenInputStream == null) {
                jAvailable = 0;
            } else {
                jAvailable = inputStreamOpenInputStream.available();
            }
            return Long.valueOf(jAvailable);
        }
    }
}
