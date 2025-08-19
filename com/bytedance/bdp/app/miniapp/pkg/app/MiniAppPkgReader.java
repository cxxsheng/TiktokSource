package com.bytedance.bdp.app.miniapp.pkg.app;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.TeaEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;

/* loaded from: classes4.dex */
public class MiniAppPkgReader extends PkgReader {
    public final Lazy LJJIIZ;
    public final MiniAppFileDao fileDao;
    public final MiniAppPkgInfo pkgInfo;

    public /* synthetic */ MiniAppPkgReader() {
        throw null;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final String pkgRoot() {
        return this.pkgInfo.root;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final RequestType LJII() {
        return this.fileDao.metaInfo.getReqType();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final File getPkgFile() {
        return this.fileDao.getPkgFile(this.pkgInfo);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final String pkgMd5() {
        if (((Boolean) this.LJJIIZ.getValue()).booleanValue()) {
            return (String) this.pkgInfo.LJII.getValue();
        }
        return this.pkgInfo.getMd5();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final List<String> LJIIIIZZ() {
        List<String> list = (List) this.pkgInfo.LJIIJJI.getValue();
        List<String> list2 = (List) this.pkgInfo.LJFF.getValue();
        if ((!list2.isEmpty()) && ((Boolean) this.LJJIIZ.getValue()).booleanValue()) {
            return list2;
        }
        return list;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final void LJIIJJI() {
        final MiniAppFileDao fileDao = this.fileDao;
        final MiniAppPkgInfo pkgInfo = this.pkgInfo;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_download_start", null, fileDao.schema, fileDao.metaInfo);
        builder.kv("request_type", fileDao.metaInfo.triggerType.getMainType());
        builder.kv("pkg_name", pkgInfo.root);
        builder.kv("subpkg_trigger", fileDao.metaInfo.triggerType);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IWI
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                String srcMd5;
                MiniAppFileManager miniAppFileManager = MiniAppFileManager.INSTANCE;
                MiniAppFileDao miniAppFileDao = fileDao;
                Context context = miniAppFileDao.LIZ;
                String srcAppId = miniAppFileDao.metaInfo.appId;
                boolean z = false;
                if (pkgInfo.getMd5().length() > 7) {
                    srcMd5 = pkgInfo.getMd5().substring(0, 7);
                    Intrinsics.checkNotNullExpressionValue(srcMd5, "substring(...)");
                } else {
                    srcMd5 = pkgInfo.getMd5();
                }
                miniAppFileManager.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(srcAppId, "srcAppId");
                Intrinsics.checkNotNullParameter(srcMd5, "srcMd5");
                Iterator<String> it = MiniAppFileManager.LIZ(context).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String id = it.next();
                    if (!Intrinsics.areEqual(id, srcAppId)) {
                        Intrinsics.checkNotNullExpressionValue(id, "id");
                        File appVerDir = MiniAppFileManager.getAppVerDir(context, id, MiniAppFileManager.LIZLLL(context, id), RequestType.normal);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(srcMd5);
                        sb.append(".pkg");
                        if (new File(appVerDir, StringBuilderCache.release(sb)).exists()) {
                            z = true;
                            break;
                        }
                    }
                }
                kv("exist_same_pkg_md5", Boolean.valueOf(z));
            }
        });
        builder.flush();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final File LIZLLL() {
        MiniAppFileDao miniAppFileDao = this.fileDao;
        MiniAppPkgInfo pkgInfo = this.pkgInfo;
        miniAppFileDao.getClass();
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        if (pkgInfo.isSharedPlugin()) {
            File fileLJIIJ = MiniAppFileManager.LJIIJ(miniAppFileDao.LIZ, pkgInfo.getMd5());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pkgInfo.getMd5());
            sb.append('_');
            sb.append(System.nanoTime());
            sb.append("_.tmp_pkg");
            return new File(fileLJIIJ, StringBuilderCache.release(sb));
        }
        File fileLIZIZ = miniAppFileDao.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        String strSubstring = pkgInfo.getMd5().substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append('_');
        sb2.append(System.nanoTime());
        sb2.append('_');
        sb2.append(miniAppFileDao.metaInfo.triggerType.getMainType());
        sb2.append(".tmp_pkg");
        return new File(fileLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final PkgReader.PkgReuseResult LJIIZILJ() throws NumberFormatException {
        final File file;
        String[] list;
        MiniAppMetaInfo miniAppMetaInfo = this.fileDao.metaInfo;
        long j = miniAppMetaInfo.versionCode;
        File appDir = MiniAppFileManager.getAppDir(this.LIZ, miniAppMetaInfo.appId);
        String[] list2 = appDir.list();
        if (list2 == null) {
            return PkgReader.PkgReuseResult.REUSE_NOT_FOUND;
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = this.pkgInfo.getMd5().substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append(".pkg");
        String strRelease = StringBuilderCache.release(sb);
        for (String str : list2) {
            MatchResult matchResultMatchEntire = MiniAppFileManager.getAPP_VERSION_DIR_REGEX().matchEntire(str);
            if (matchResultMatchEntire != null) {
                try {
                    long j2 = Long.parseLong(matchResultMatchEntire.getGroupValues().get(1));
                    RequestType requestTypeValueOf = RequestType.valueOf(matchResultMatchEntire.getGroupValues().get(2));
                    if (j2 != j && requestTypeValueOf == RequestType.normal && (list = (file = new File(appDir, str)).list()) != null) {
                        for (final String str2 : list) {
                            if (str2.equals(strRelease)) {
                                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                MiniAppFileDao miniAppFileDao = this.fileDao;
                                Runnable runnable = new Runnable() { // from class: X.0IWO
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws IOException {
                                        MiniAppPkgReader miniAppPkgReader = this.a;
                                        File pkgFile = miniAppPkgReader.fileDao.getPkgFile(miniAppPkgReader.pkgInfo);
                                        if (!pkgFile.exists()) {
                                            booleanRef.element = IOUtils.copyFileByFileChannel(new File(file, str2), pkgFile);
                                        }
                                    }
                                };
                                miniAppFileDao.getClass();
                                MiniAppFileManager.lockRun(miniAppFileDao.LIZ, miniAppFileDao.metaInfo.appId, runnable);
                                if (booleanRef.element) {
                                    return PkgReader.PkgReuseResult.REUSE_SUCCESS;
                                }
                                return PkgReader.PkgReuseResult.REUSE_COPY_FAIL;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.min161", "trreufolve", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("reusePkg ");
                    sb2.append(strRelease);
                    sb2.append(" error");
                    BdpLogger.i("PkgReader", StringBuilderCache.release(sb2), e);
                }
            }
        }
        return PkgReader.PkgReuseResult.REUSE_NOT_FOUND;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final String LJFF(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.pkgInfo.isSharedPlugin()) {
            return "";
        }
        return super.LJFF(url);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final void LJIIIZ(Runnable runnable) throws IOException {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.pkgInfo.isSharedPlugin()) {
            Context context = this.LIZ;
            String md5 = this.pkgInfo.getMd5();
            MiniAppFileManager miniAppFileManager = MiniAppFileManager.INSTANCE;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(md5, "md5");
            MiniAppFileManager.LJIILJJIL(context, md5, runnable, false, true);
            return;
        }
        MiniAppFileDao miniAppFileDao = this.fileDao;
        miniAppFileDao.getClass();
        MiniAppFileManager.lockRun(miniAppFileDao.LIZ, miniAppFileDao.metaInfo.appId, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.Exception r16) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgReader.LJIIJ(java.lang.Exception):void");
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final void LJIIL(long j, boolean z) {
        TeaEvent.LIZLLL(this.fileDao, this.pkgInfo, null, z, j, -1L, 0, null, true, "", "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppPkgReader(MiniAppFileDao fileDao, MiniAppPkgInfo pkgInfo, boolean z) {
        super(fileDao.LIZ, z);
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        this.fileDao = fileDao;
        this.pkgInfo = pkgInfo;
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 105));
    }
}
