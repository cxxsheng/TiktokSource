package com.ss.android.ugc.aweme.editor.nle.utils;

import X.C1G59;
import X.C20845416av;
import X.C719870S5m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.FileSystem;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class NLEImageFileSystem extends FileSystem {
    public static final Lazy<NLEImageFileSystem> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS348S0000000_50.get$arr$(314));

    @Override // com.bytedance.ies.nleimage.jni.FileSystem
    public final boolean good(String str) throws IOException {
        C719870S5m.LIZJ.LIZJ();
        boolean z = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        try {
            FileInputStream fileInputStreamLJIILJJIL = FileAdapterUtils.LJIILJJIL(0, str);
            if (fileInputStreamLJIILJJIL != null) {
                z = true;
                fileInputStreamLJIILJJIL.close();
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ed.nl.ut.nle12", "goo1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C20845416av.LIZIZ, e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    @Override // com.bytedance.ies.nleimage.jni.FileSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String read(java.lang.String r10) throws java.lang.Throwable {
        /*
            r9 = this;
            X.0S5m r3 = X.C719870S5m.LIZJ
            r3.LIZJ()
            java.lang.String r8 = ""
            if (r10 == 0) goto Lae
            int r0 = r10.length()
            r2 = 0
            if (r0 != 0) goto L15
            r0 = 1
        L11:
            if (r0 != 0) goto Lae
            r1 = 0
            goto L17
        L15:
            r0 = 0
            goto L11
        L17:
            java.io.FileInputStream r7 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIILJJIL(r2, r10)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L73
            java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r3.LIZJ()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            if (r7 == 0) goto L57
            java.io.BufferedInputStream r6 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L99
            r5.<init>()     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L99
            int r1 = r6.read()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
        L31:
            r0 = -1
            if (r1 == r0) goto L3c
            r5.write(r1)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            int r1 = r6.read()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            goto L31
        L3c:
            X.0S5m r0 = X.C719870S5m.LIZJ     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r5.toString()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r0.LIZJ()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            java.lang.String r0 = "UTF-8"
            java.lang.String r0 = r5.toString(r0)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r8 = r0
            r1 = r6
            goto L58
        L50:
            r0 = move-exception
            goto L9b
        L52:
            r4 = move-exception
            goto L77
        L54:
            r4 = move-exception
            r5 = r1
            goto L77
        L57:
            r5 = r1
        L58:
            if (r7 == 0) goto L5d
            r7.close()
        L5d:
            if (r1 == 0) goto L62
            r1.close()
        L62:
            if (r5 == 0) goto L67
            r5.close()
        L67:
            return r8
        L68:
            r0 = move-exception
            r5 = r1
            goto L9c
        L6b:
            r4 = move-exception
            r5 = r1
            r6 = r5
            goto L77
        L6f:
            r0 = move-exception
            r6 = r1
            r5 = r1
            goto L9e
        L73:
            r4 = move-exception
            r6 = r1
            r5 = r1
            r7 = r6
        L77:
            java.lang.String r3 = "c.s.a.u.aw.ed.nl.ut.nle12"
            java.lang.String r2 = "rea"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L97
            X.16av r0 = X.C20845416av.LIZIZ     // Catch: java.lang.Throwable -> L97
            X.C1G59.LJIIIZ(r0, r4)     // Catch: java.lang.Throwable -> L97
            if (r7 == 0) goto L8c
            r7.close()
        L8c:
            if (r6 == 0) goto L91
            r6.close()
        L91:
            if (r5 == 0) goto L96
            r5.close()
        L96:
            return r8
        L97:
            r0 = move-exception
            goto L9d
        L99:
            r0 = move-exception
            r5 = r1
        L9b:
            r1 = r6
        L9c:
            r6 = r1
        L9d:
            r1 = r7
        L9e:
            if (r1 == 0) goto La3
            r1.close()
        La3:
            if (r6 == 0) goto La8
            r6.close()
        La8:
            if (r5 == 0) goto Lad
            r5.close()
        Lad:
            throw r0
        Lae:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editor.nle.utils.NLEImageFileSystem.read(java.lang.String):java.lang.String");
    }
}
