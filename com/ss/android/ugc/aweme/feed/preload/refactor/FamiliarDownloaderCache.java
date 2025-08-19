package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.AbstractC1024290ceW;
import X.C011P;
import X.C1024160ceJ;
import X.C1024180ceL;
import X.C1024270ceU;
import X.C13S7;
import X.C13U1;
import X.C775160UMd;
import X.InterfaceC1024320ceZ;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class FamiliarDownloaderCache extends AbstractC1024290ceW implements InterfaceC1024320ceZ {
    public static final C1024160ceJ LJFF;
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public static final Lazy<FamiliarDownloaderCache> LJII;
    public final C1024180ceL LIZLLL = new C1024180ceL(10, "familiar_last_cached_video_file_name_from_video_cache", true);
    public final C1024180ceL LJ = new C1024180ceL(10, "familiar_last_cached_video_key_name_in_video_cache", true);

    @Override // X.InterfaceC1024300ceX
    public final FamiliarFeedStashType getDownloadType() {
        return FamiliarFeedStashType.CACHE;
    }

    @Override // X.AbstractC1024290ceW
    public final long LJIIIIZZ() {
        int i = C011P.LIZIZ;
        return C011P.LIZ;
    }

    public final String LJIIL() {
        return this.LIZLLL.LIZ(this, LJI[0]);
    }

    public final String LJIILIIL() {
        return this.LJ.LIZ(this, LJI[1]);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ceJ] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarDownloaderCache.class, "videoCacheFileName", "getVideoCacheFileName()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FamiliarDownloaderCache.class, "videoCacheKeyName", "getVideoCacheKeyName()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LJI = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LJFF = new Object() { // from class: X.0ceJ
        };
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(547));
    }

    public static String LJIILJJIL(Aweme aweme) {
        String strLJIJJLI;
        if (aweme == null) {
            return null;
        }
        SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
        if (simVideoUrlModelLIZJ == null) {
            strLJIJJLI = "";
        } else {
            strLJIJJLI = C13U1.LIZ().LJIJJLI(simVideoUrlModelLIZJ);
        }
        Intrinsics.checkNotNullExpressionValue(strLJIJJLI, "getCacheDir(...)");
        return StringsKt__StringsKt.removeSuffix(strLJIJJLI, (CharSequence) ".mdl");
    }

    @Override // X.InterfaceC1024300ceX
    public final String LIZJ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new BdFile("y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5c+baWVP2GFL6LH940HpM7zcbGmHdDg2LtpV6a/S").getPath());
        sb.append(File.separator);
        sb.append(LJI(CacheVideoMethod.DOWNLOAD_VIDEO_URL, AccountProxyService.userService().getCurUserId()));
        sb.append(awemeId);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1024300ceX
    public final String LJI(CacheVideoMethod method, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        int i = C775160UMd.LIZ[method.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str2 = "cache_video_through_download_";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str2 = "cache_video_from_video_cache_";
        }
        sb.append(str2);
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1024290ceW
    public final void LJIIJJI(CacheVideoMethod method, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        int i = C775160UMd.LIZ[method.ordinal()];
        if (i != 1) {
            if (i == 2) {
                super.LJIIJJI(method, str);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (str != null && str.length() != 0) {
            if (Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
                C1024180ceL c1024180ceL = this.LIZLLL;
                KProperty<?>[] kPropertyArr = LJI;
                c1024180ceL.LIZIZ(this, kPropertyArr[0], "");
                this.LJ.LIZIZ(this, kPropertyArr[1], "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetDownloadPath: current user, uid=");
                sb.append(str);
                LJIIJ(StringBuilderCache.release(sb));
                return;
            }
            Keva kevaLJII = AbstractC1024290ceW.LJII(str);
            kevaLJII.erase("familiar_last_cached_video_key_name_in_video_cache");
            kevaLJII.erase("familiar_last_cached_video_file_name_from_video_cache");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resetDownloadPath: other user, uid=");
            sb2.append(str);
            LJIIJ(StringBuilderCache.release(sb2));
            return;
        }
        LJIIJ("resetDownloadPath failed, uid is null");
    }

    @Override // X.InterfaceC1024320ceZ
    public final boolean LJ(long j, Aweme aweme) throws Throwable {
        String strLJIILJJIL;
        if (aweme == null || (strLJIILJJIL = LJIILJJIL(aweme)) == null || strLJIILJJIL.length() == 0) {
            return false;
        }
        BdFile bdFile = new BdFile("y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5c+baWVP2GFL6LH940HpM7zcbGmHdDg2LtpV6a/S");
        if (!bdFile.exists()) {
            bdFile.mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        CacheVideoMethod cacheVideoMethod = CacheVideoMethod.FROM_VIDEO_CACHE;
        sb.append(LJI(cacheVideoMethod, AccountProxyService.userService().getCurUserId()));
        sb.append(aweme.getAid());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLJIILJJIL);
        sb2.append(".mdl");
        File file = new File(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(".mdl");
        if (new BdFile(bdFile, StringBuilderCache.release(sb3)).exists()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(".mdlnodeconf");
            if (new BdFile(bdFile, StringBuilderCache.release(sb4)).exists()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("has fetched video cache: ");
                sb5.append(strRelease);
                LJIIJ(StringBuilderCache.release(sb5));
                return true;
            }
        }
        if (!file.exists()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" !!! ops ! mdlFile ");
            sb6.append(file);
            sb6.append(" not exists !");
            LJIIJ(StringBuilderCache.release(sb6));
        }
        LIZIZ(cacheVideoMethod, AccountProxyService.userService().getCurUserId());
        long j2 = C011P.LIZ;
        if (j2 > 0 && j >= j2) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("copyVideoFileFromVideoCacheInternal failed, videoSize=");
            sb7.append(j);
            sb7.append(", maxSize=");
            sb7.append(j2);
            LJIIJ(StringBuilderCache.release(sb7));
            AbstractC1024290ceW.LJIIIZ(C1024270ceU.LIZ(FamiliarFeedStashType.CACHE), Long.valueOf(j), "filter_max_size");
            return true;
        }
        try {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(strRelease);
            sb8.append(".mdl");
            BdFileSystem.LIZJ(file, new BdFile(bdFile, StringBuilderCache.release(sb8)));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(strLJIILJJIL);
            sb9.append(".mdlnodeconf");
            File file2 = new File(StringBuilderCache.release(sb9));
            try {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(strRelease);
                sb10.append(".mdlnodeconf");
                BdFileSystem.LIZJ(file2, new BdFile(bdFile, StringBuilderCache.release(sb10)));
                C1024180ceL c1024180ceL = this.LIZLLL;
                KProperty<?>[] kPropertyArr = LJI;
                c1024180ceL.LIZIZ(this, kPropertyArr[0], strRelease);
                this.LJ.LIZIZ(this, kPropertyArr[1], strLJIILJJIL);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre1.re.fam1", "copvififvicaint1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("rename ");
                sb11.append(strLJIILJJIL);
                sb11.append(".mdlnodeconf to ");
                sb11.append(strRelease);
                sb11.append(".mdlnodeconf error: ");
                sb11.append(e.getMessage());
                LJIIJ(StringBuilderCache.release(sb11));
                LIZIZ(CacheVideoMethod.FROM_VIDEO_CACHE, AccountProxyService.userService().getCurUserId());
                return false;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pre1.re.fam1", "copvififvicaint1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("rename ");
            sb12.append(strLJIILJJIL);
            sb12.append(".mdl to ");
            sb12.append(strRelease);
            sb12.append(".mdl error: ");
            sb12.append(e2.getMessage());
            LJIIJ(StringBuilderCache.release(sb12));
            LIZIZ(CacheVideoMethod.FROM_VIDEO_CACHE, AccountProxyService.userService().getCurUserId());
            return false;
        }
    }
}
