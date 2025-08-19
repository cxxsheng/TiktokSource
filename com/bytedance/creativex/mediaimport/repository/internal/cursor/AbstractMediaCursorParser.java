package com.bytedance.creativex.mediaimport.repository.internal.cursor;

import X.C0I31;
import X.C0I32;
import X.C0M9X;
import X.C568020M9l;
import X.InterfaceC567600M7v;
import android.content.ContentUris;
import android.database.Cursor;
import android.database.StaleDataException;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public abstract class AbstractMediaCursorParser<DATA> implements C0I32<DATA> {
    public final MediaType LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC567600M7v<DATA> LIZLLL;
    public final Uri LJ;
    public Cursor LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public C0I31 LJIJI;
    public Function2<? super Long, ? super Long, Long> LJIJJ;
    public final Lazy LJIJJLI;

    public abstract Object LJI(long j, String str);

    public final Cursor LIZLLL() {
        Cursor cursor = this.LJFF;
        if (cursor != null) {
            return cursor;
        }
        "should not access actualCursor before parseData is called".toString();
        throw new IllegalArgumentException("should not access actualCursor before parseData is called");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJ() {
        /*
            r7 = this;
            kotlin.Lazy r0 = r7.LJIILJJIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2 = -1
            if (r0 != r2) goto L57
            long r3 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 / r0
        L17:
            kotlin.Lazy r0 = r7.LJIILL
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == r2) goto L3f
            android.database.Cursor r1 = r7.LIZLLL()
            kotlin.Lazy r0 = r7.LJIILL
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            long r5 = r1.getLong(r0)
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L40
        L3f:
            r5 = r3
        L40:
            kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, java.lang.Long> r2 = r7.LJIJJ
            if (r2 == 0) goto L6c
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            return r0
        L57:
            android.database.Cursor r1 = r7.LIZLLL()
            kotlin.Lazy r0 = r7.LJIILJJIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            long r3 = r1.getLong(r0)
            goto L17
        L6c:
            long r0 = java.lang.Math.max(r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser.LJ():long");
    }

    public final String LJFF(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (C568020M9l.LIZLLL()) {
            return LIZLLL().getString(((Number) this.LJII.getValue()).intValue());
        }
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        try {
            String strSubstring = path.substring(((Number) this.LJIJJLI.getValue()).intValue(), StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, separator, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append(separator);
            return StringBuilderCache.release(sb);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.rep.in.cur.abs16", "grel5pat", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            return null;
        }
    }

    public final Uri LIZJ(long j, String pathBeforeQ) {
        Intrinsics.checkNotNullParameter(pathBeforeQ, "pathBeforeQ");
        if (!this.LIZJ) {
            return null;
        }
        if (C568020M9l.LIZLLL()) {
            Uri uri = this.LJ;
            if (uri != null) {
                return ContentUris.withAppendedId(uri, j);
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        return Uri.fromFile(new File(pathBeforeQ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.Triple, kotlin.Triple<java.util.List<DATA>, java.lang.Integer, java.lang.Boolean>] */
    @Override // X.C0I32
    public final Triple<List<DATA>, Integer, Boolean> LIZ(Cursor actualCursor, int i, int i2) {
        Triple<List<DATA>, Integer, Boolean> tripleLIZIZ = (Triple<List<DATA>, Integer, Boolean>) "pad";
        Intrinsics.checkNotNullParameter(actualCursor, "actualCursor");
        try {
            tripleLIZIZ = LIZIZ(actualCursor, i, i2);
            return tripleLIZIZ;
        } catch (StaleDataException e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.rep.in.cur.abs16", tripleLIZIZ, "android/database/StaleDataException", ProfileManager.VERSION);
            C0M9X.LIZIZ().e("AlbumKit, CursorParser.parseData error, StaleDataException");
            C0I31 c0i31 = this.LJIJI;
            if (c0i31 != null) {
                c0i31.LIZ();
            }
            return new Triple<>(CollectionsKt__CollectionsKt.emptyList(), 0, Boolean.FALSE);
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.med4.rep.in.cur.abs16", tripleLIZIZ, "java/lang/IllegalStateException", ProfileManager.VERSION);
            C0M9X.LIZIZ().e("AlbumKit, CursorParser.parseData error, IllegalStateException");
            C0I31 c0i312 = this.LJIJI;
            if (c0i312 != null) {
                c0i312.LJ();
            }
            return new Triple<>(CollectionsKt__CollectionsKt.emptyList(), 0, Boolean.FALSE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        r12 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple<java.util.List<DATA>, java.lang.Integer, java.lang.Boolean> LIZIZ(android.database.Cursor r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser.LIZIZ(android.database.Cursor, int, int):kotlin.Triple");
    }

    public AbstractMediaCursorParser(MediaType mediaType, boolean z, boolean z2, InterfaceC567600M7v<DATA> cursorParseFilter) {
        Uri contentUri;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(cursorParseFilter, "cursorParseFilter");
        this.LIZ = mediaType;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = cursorParseFilter;
        if (C568020M9l.LIZLLL()) {
            contentUri = mediaType.getContentUri();
        } else {
            contentUri = null;
        }
        this.LJ = contentUri;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 85));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 90));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 88));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 93));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 84));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 91));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 86));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 92));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 81));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 87));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 82));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 83));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 89));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(411));
    }
}
