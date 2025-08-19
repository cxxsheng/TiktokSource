package com.ss.android.ugc.aweme.tools.draft.security.events;

import X.C2268221DjV;
import X.C761100Tmb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizConfig;
import com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class FileInfoKt {
    public static final String LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strMd5Hex = DigestUtils.md5Hex(path);
        if (strMd5Hex == null) {
            return "";
        }
        return strMd5Hex;
    }

    public static final boolean LIZLLL(String str) {
        Object objCreateFailure;
        boolean z;
        Object obj = null;
        if (FileAdapterUtils.LJIJJLI(str)) {
            return FileAdapterUtils.LJIJJ(str, null);
        }
        try {
            FileLock fileLockTryLock = new RandomAccessFile(str, "rw").getChannel().tryLock();
            if (fileLockTryLock != null) {
                fileLockTryLock.release();
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.eve1.fil56", "isFileReadable", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (CreationXBizConfig.LIZ().LJ() && Result.m1872isFailureimpl(objCreateFailure)) {
            return FileUtils.LIZJ(str);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static final boolean LJ(String str) {
        String packageName;
        Object objCreateFailure;
        boolean z = false;
        if (!CreationXBizConfig.LIZ().LJ() || str == null || str.length() == 0) {
            return false;
        }
        if ((CreationXBizConfig.LIZ().LJFF() || !FileUtils.LIZJ(str)) && (packageName = C2268221DjV.LIZIZ().getPackageName()) != null && packageName.length() != 0) {
            return !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) packageName, false, 2, (Object) null);
        }
        try {
            FileLock fileLockTryLock = new RandomAccessFile(str, "rw").getChannel().tryLock();
            if (fileLockTryLock != null) {
                fileLockTryLock.release();
                z = true;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.eve1.fil56", "isOuterFilePath", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1872isFailureimpl(objCreateFailure);
    }

    public static final Object LIZJ(C761100Tmb c761100Tmb, ContinuationImpl continuationImpl) {
        String strLIZLLL = c761100Tmb.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            Object objLIZ = UtilsKt.LIZ(CreationXBizConfig.LIZ().LJII(), CreationXBizConfig.LIZ().LJI(), new ALambdaS194S1100000_18(strLIZLLL, c761100Tmb, 8), continuationImpl);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJFF(X.C761100Tmb r10, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, java.lang.String>> r11) {
        /*
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt$outerFileUniqueTag$1
            if (r0 == 0) goto L6c
            r9 = r11
            com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt$outerFileUniqueTag$1 r9 = (com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt$outerFileUniqueTag$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6c
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r1 = r9.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r7 = 1
            if (r0 == 0) goto L37
            if (r0 != r7) goto L72
            java.lang.Object r6 = r9.L$0
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            T r1 = r6.element
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L2e
            java.lang.String r1 = "null"
        L2e:
            java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r1)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L37:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r5 = r10.LIZLLL()
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            if (r5 == 0) goto L26
            int r0 = r5.length()
            if (r0 == 0) goto L26
            X.0LWZ r0 = com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizConfig.LIZ()
            int r4 = r0.LJII()
            X.0LWZ r0 = com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizConfig.LIZ()
            long r2 = r0.LJI()
            kotlin.jvm.internal.ALambdaS147S1200000_18 r1 = new kotlin.jvm.internal.ALambdaS147S1200000_18
            r0 = 2
            r1.<init>(r5, r6, r10, r0)
            r9.L$0 = r6
            r9.label = r7
            java.lang.Object r0 = com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt.LIZ(r4, r2, r1, r9)
            if (r0 != r8) goto L26
            return r8
        L6c:
            com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt$outerFileUniqueTag$1 r9 = new com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt$outerFileUniqueTag$1
            r9.<init>(r11)
            goto L12
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LJFF(X.0Tmb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:12:0x0043
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Path cross not found for [B:36:0x00bf, B:29:0x009a], limit reached: 63 */
    /* JADX WARN: Path cross not found for [B:47:0x011a, B:27:0x0094], limit reached: 63 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00bc -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(java.lang.String r14, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, java.lang.String>> r15) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
