package com.ss.android.ugc.aweme.tools.draftui.drafttrans.util;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FileSystemException;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes41.dex */
public final class FileExtKt {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".jpg", ".jpeg", ".png", ".gif", ".wav", "pcx", "tga", "exif", "fpx", "svg", LiveAudienceAvatarConfig.V2});

    public static final void LIZLLL(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static final boolean LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        File file = new File(str);
        if (file.isFile() && file.exists()) {
            return true;
        }
        return false;
    }

    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(str, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(separator);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static final void LJ(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (file.exists()) {
            return;
        }
        if (file.getParentFile().exists()) {
            file.createNewFile();
        } else if (file.getParentFile().mkdirs()) {
            file.createNewFile();
        }
    }

    public static void LIZJ(File file, File target) throws FileSystemException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!Intrinsics.areEqual(file.getAbsolutePath(), target.getAbsolutePath())) {
            FilesKt.copyTo(file, target, true, 8192);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJFF(java.util.zip.ZipFile r9, java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.io.IOException {
        /*
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$unZipTo$2
            if (r0 == 0) goto Lcc
            r3 = r11
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$unZipTo$2 r3 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$unZipTo$2) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lcc
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r2 = 1
            if (r0 == 0) goto La6
            if (r0 != r2) goto Ld6
            java.lang.Object r7 = r3.L$2
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r10 = r3.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r3.L$0
            java.util.zip.ZipFile r9 = (java.util.zip.ZipFile) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L2e:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r8 = r7.next()
            java.util.zip.ZipEntry r8 = (java.util.zip.ZipEntry) r8
            boolean r0 = r8.isDirectory()
            if (r0 == 0) goto L64
            java.io.File r5 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r10)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = r8.getName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.<init>(r0)
            boolean r0 = r5.mkdirs()
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            goto L2e
        L64:
            java.io.InputStream r6 = r9.getInputStream(r8)
            java.io.File r5 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r10)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = r8.getName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.<init>(r0)
            boolean r0 = r5.exists()
            if (r0 != 0) goto L8d
            LJ(r5)
        L8d:
            java.io.FileOutputStream r1 = new java.io.FileOutputStream
            r1.<init>(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r3.L$0 = r9
            r3.L$1 = r10
            r3.L$2 = r7
            r3.label = r2
            r0 = 12
            java.lang.Object r0 = LJI(r6, r1, r3, r0)
            if (r0 != r4) goto L2e
            return r4
        La6:
            kotlin.ResultKt.throwOnFailure(r1)
            java.io.File r1 = new java.io.File
            r1.<init>(r10)
            boolean r0 = r1.isFile()
            if (r0 != 0) goto Lde
            boolean r0 = r1.exists()
            if (r0 != 0) goto Lbd
            r1.mkdirs()
        Lbd:
            java.util.Enumeration r1 = r9.entries()
            java.lang.String r0 = "entries(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r7 = kotlin.collections.CollectionsKt.iterator(r1)
            goto L2e
        Lcc:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$unZipTo$2 r3 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$unZipTo$2
            r3.<init>(r11)
            goto L12
        Ld3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lde:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "path cannot be a file ..."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt.LJFF(java.util.zip.ZipFile, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJIIIIZZ(java.util.zip.ZipOutputStream r8, java.util.List<? extends java.io.File> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.io.IOException {
        /*
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$zipFrom$1
            if (r0 == 0) goto L2a
            r6 = r10
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$zipFrom$1 r6 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$zipFrom$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L3c
            if (r0 == r4) goto L30
            if (r0 == r5) goto L30
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2a:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$zipFrom$1 r6 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$zipFrom$1
            r6.<init>(r10)
            goto L12
        L30:
            java.lang.Object r0 = r6.L$1
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r8 = r6.L$0
            java.util.zip.ZipOutputStream r8 = (java.util.zip.ZipOutputStream) r8
            kotlin.ResultKt.throwOnFailure(r1)
            goto L43
        L3c:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.Iterator r0 = r9.iterator()
        L43:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L83
            java.lang.Object r3 = r0.next()
            java.io.File r3 = (java.io.File) r3
            boolean r1 = r3.isFile()
            if (r1 == 0) goto L68
            java.io.File[] r2 = new java.io.File[r4]
            r1 = 0
            r2[r1] = r3
            r6.L$0 = r8
            r6.L$1 = r0
            r6.label = r4
            r1 = 0
            java.lang.Object r1 = LJII(r8, r2, r1, r6)
            if (r1 != r7) goto L43
            return r7
        L68:
            boolean r1 = r3.isDirectory()
            if (r1 == 0) goto L43
            java.io.File[] r2 = r3.listFiles()
            java.lang.String r1 = r3.getName()
            r6.L$0 = r8
            r6.L$1 = r0
            r6.label = r5
            java.lang.Object r1 = LJII(r8, r2, r1, r6)
            if (r1 != r7) goto L43
            return r7
        L83:
            r8.close()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt.LJIIIIZZ(java.util.zip.ZipOutputStream, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LJI(InputStream inputStream, OutputStream outputStream, ContinuationImpl continuationImpl, int i) {
        boolean z;
        boolean z2;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new FileExtKt$writeTo$2(8192, inputStream, outputStream, z, z2, null), continuationImpl);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objWithContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a6 -> B:12:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJII(java.util.zip.ZipOutputStream r12, java.io.File[] r13, java.lang.String r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt.LJII(java.util.zip.ZipOutputStream, java.io.File[], java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
