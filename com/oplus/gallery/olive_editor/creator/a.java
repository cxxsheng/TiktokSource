package com.oplus.gallery.olive_editor.creator;

import X.C2363091HVo;
import android.content.Context;
import com.oplus.gallery.olive_editor.OLiveCreator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes48.dex */
public final class a implements OLiveCreator {
    public final Context LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public a(Context context, String path) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = context;
        this.LIZIZ = path;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new C0186a());
    }

    public final C2363091HVo LIZ() {
        return (C2363091HVo) this.LIZJ.getValue();
    }

    /* renamed from: com.oplus.gallery.olive_editor.creator.a$a, reason: collision with other inner class name */
    public static final class C0186a extends Lambda implements Function0<C2363091HVo> {
        public C0186a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public C2363091HVo invoke() {
            a aVar = a.this;
            return new C2363091HVo(aVar.LIZ, aVar.LIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05c1  */
    @Override // com.oplus.gallery.olive_editor.OLiveCreator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int setVideoData(java.io.InputStream r19, java.lang.String r20, long r21, java.lang.String r23, boolean r24) throws com.adobe.xmp.XMPException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.olive_editor.creator.a.setVideoData(java.io.InputStream, java.lang.String, long, java.lang.String, boolean):int");
    }
}
