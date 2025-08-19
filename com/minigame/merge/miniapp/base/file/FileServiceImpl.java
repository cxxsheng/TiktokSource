package com.minigame.merge.miniapp.base.file;

import X.C0JTV;
import X.C1782790wNu;
import X.C19819012Zl;
import X.C21733119uo;
import X.C2177041A1z;
import X.C2224721BvX;
import X.C2224811Bvg;
import X.C2224821Bvh;
import X.C2224831Bvi;
import X.C2224841Bvj;
import X.C2224851Bvk;
import X.C2224981Bvx;
import X.C2224991Bvy;
import X.C2225001Bvz;
import X.C2225011Bw0;
import X.C2225021Bw1;
import X.C2225151BwE;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.AccessFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.FTruncateEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.FdEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.MkDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.OpenEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadCompressedFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadZipEntryEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.RenameFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.SaveFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.StatFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.TruncateEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.UnzipEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteFileEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.prefetch.PreTTRequestManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapphost.AppBrandLogger;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class FileServiceImpl extends FileService {
    public static final C2225151BwE Companion = new Object() { // from class: X.1BwE
    };
    public final AtomicBoolean a;
    public final AtomicLong b;
    public final Map<String, FileService.FileDescriptorEntity> c;
    public final Map<String, Long> d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8291m;

    public final JSONObject getGameUserDirLimitConfig() {
        return (JSONObject) this.l.getValue();
    }

    public final List<String> getGameWhiteList() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gameWhiteList>(...)");
        return (List) value;
    }

    public final int getGlobalGameUserDirLimit() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final boolean getNewSizeSwitch() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    public final long getSimilarUserDirLimitSize() {
        return ((Number) this.f.getValue()).longValue();
    }

    public final long getUserDirLimitSize() {
        return ((Number) this.e.getValue()).longValue();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public long getAvailableUserDirSpace() {
        return getUserDirLimitSize() - IOUtils.getFileSize(((PathService) getAppContext().getService(PathService.class)).getCurrentContextUserDir());
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        cleanTempDirAsync();
        ((LinkedHashMap) this.c).forEach(new BiConsumer() { // from class: X.1Bw7
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) throws IOException {
                FileService.FileDescriptorEntity fileDescriptor = (FileService.FileDescriptorEntity) obj2;
                Intrinsics.checkNotNullParameter(obj, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(fileDescriptor, "fileDescriptor");
                fileDescriptor.getPfd().close();
            }
        });
        ((LinkedHashMap) this.c).clear();
    }

    public final long LIZ() {
        if (!this.a.get() && this.b.get() != -1) {
            return this.b.get();
        }
        long fileSize = IOUtils.getFileSize(((PathService) getAppContext().getService(PathService.class)).getCurrentContextUserDir());
        this.b.set(fileSize);
        this.a.set(false);
        return fileSize;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void cleanTempDirAsync() {
        String[] list;
        File parentFile;
        File currentContextTempDir = ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir();
        if (!currentContextTempDir.exists() || (list = currentContextTempDir.list()) == null || list.length == 0 || (parentFile = currentContextTempDir.getParentFile()) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentContextTempDir.getName());
        sb.append("_clean_");
        sb.append(SystemClock.elapsedRealtime());
        File file = new File(parentFile, StringBuilderCache.release(sb));
        boolean zRenameTo = currentContextTempDir.renameTo(file);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("toFile:");
        sb2.append(file.getAbsoluteFile());
        sb2.append("result:");
        sb2.append(zRenameTo);
        BdpLogger.i("FileService", StringBuilderCache.release(sb2));
        if (zRenameTo) {
            BdpPool.postIOQuickly(new ALambdaS858S0100000_27(file, 130));
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult close(FdEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224841Bvj.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public StatFileEntity.Result fstat(FdEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224851Bvk.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult ftruncate(FTruncateEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224831Bvi.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public FileService.FileDescriptorEntity getFd(String fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        return (FileService.FileDescriptorEntity) ((LinkedHashMap) this.c).get(fd);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public OpenEntity.Result open(OpenEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2225011Bw0.LIZIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadEntity.Result read(ReadEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224811Bvg.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadCompressedFileEntity.Result readCompressedFile(ReadCompressedFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2225001Bvz.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult truncate(TruncateEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2225021Bw1.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public WriteEntity.Result write(WriteEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224821Bvh.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ProtocolToAbsPathEntity.Result convertProtocolPathToAbsPath(ProtocolToAbsPathEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new ProtocolToAbsPathEntity.Result(ResultType.SUCCESS, request.protocolPath);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public long getReadPosition(String fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Long l = (Long) ((LinkedHashMap) this.d).get(fd);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public boolean isFdReadable(FileDescriptor fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        int iFcntlInt = Os.fcntlInt(fd, OsConstants.F_GETFL, 0) & OsConstants.O_ACCMODE;
        if (iFcntlInt != OsConstants.O_RDONLY && iFcntlInt != OsConstants.O_RDWR) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public boolean isFdWritable(FileDescriptor fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        int iFcntlInt = Os.fcntlInt(fd, OsConstants.F_GETFL, 0) & OsConstants.O_ACCMODE;
        if (iFcntlInt != OsConstants.O_WRONLY && iFcntlInt != OsConstants.O_RDWR) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void releaseFd(String fd) throws IOException {
        ParcelFileDescriptor pfd;
        Intrinsics.checkNotNullParameter(fd, "fd");
        FileService.FileDescriptorEntity fileDescriptorEntityRemove = this.c.remove(fd);
        if (fileDescriptorEntityRemove != null && (pfd = fileDescriptorEntityRemove.getPfd()) != null) {
            pfd.close();
        }
        this.d.remove(fd);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult accessFile(AccessFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.filePath;
        if (TextUtils.isEmpty(str)) {
            return new BaseResult(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile.exists() && !((PkgSources) appContext.getService(PkgSources.class)).syncCheckDirectoryOfPkg(str)) {
            return new BaseResult(ResultType.NO_SUCH_FILE);
        }
        return new BaseResult(ResultType.SUCCESS);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new AtomicBoolean(false);
        this.b = new AtomicLong(-1L);
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS572S0200000_47(appContext, this, 28));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, NitaOptAB.OPEN_ALL));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 126));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 361));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 359));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 358));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 360));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 357));
        this.f8291m = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(319));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public boolean allocUserDirSpace(long j) {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && metaInfo.mixType == 2 && !((Boolean) this.k.getValue()).booleanValue()) {
            return true;
        }
        if (((Boolean) this.f8291m.getValue()).booleanValue()) {
            synchronized (this) {
                if (j >= ((Number) this.g.getValue()).longValue()) {
                    this.a.set(true);
                }
                if (this.b.get() + j >= getSimilarUserDirLimitSize()) {
                    this.a.set(true);
                }
                long jLIZ = j + LIZ();
                if (jLIZ > getUserDirLimitSize()) {
                    return false;
                }
                this.b.set(jLIZ);
                return true;
            }
        }
        if (getAppContext().getAppInfo() != null && j + IOUtils.getDirSizeNonRecursive(((PathService) getAppContext().getService(PathService.class)).getCurrentContextUserDir()) <= getUserDirLimitSize()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult deleteDir(DeleteDirEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        try {
            String str = request.dirPath;
            PathService pathService = (PathService) appContext.getService(PathService.class);
            if (!MglPathUtil.LIZIZ(str)) {
                return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
            }
            File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
            if (finalCanonicalFile == null) {
                return new BaseResult(ResultType.FAIL);
            }
            if (pathService.isWritable(finalCanonicalFile) && !C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandDeleteDirHandler")) {
                if (finalCanonicalFile.isFile()) {
                    return new BaseResult(ResultType.NOT_DIRECTORY);
                }
                if (!finalCanonicalFile.exists()) {
                    return new BaseResult(ResultType.NO_SUCH_FILE);
                }
                if (!request.recursive) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(finalCanonicalFile)) {
                        return new BaseResult(ResultType.DIR_NOT_EMPTY);
                    }
                } else {
                    IOUtils.delete(finalCanonicalFile);
                }
                return new BaseResult(ResultType.SUCCESS);
            }
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com226", "h", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("CommandDeleteDirHandler", e);
            return new BaseResult(ResultType.FAIL);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult deleteFile(DeleteFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.filePath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (pathService.isWritable(finalCanonicalFile) && !C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandDeleteFileHandler")) {
            if (!finalCanonicalFile.exists()) {
                return new BaseResult(ResultType.NO_SUCH_FILE);
            }
            if (!finalCanonicalFile.isFile()) {
                return new BaseResult(ResultType.NOT_FILE);
            }
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(finalCanonicalFile)) {
                    return new BaseResult(ResultType.SUCCESS);
                }
                return new BaseResult(ResultType.FAIL);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com247", "h", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("CommandDeleteFileHandler", e);
                BaseResult baseResult = new BaseResult(ResultType.FAIL);
                baseResult.setThrowable(e);
                return baseResult;
            }
        }
        return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult makeDir(MkDirEntity.Request request) {
        File parentFile;
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.dirPath;
        if (TextUtils.isEmpty(str)) {
            return new BaseResult(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isWritable(finalCanonicalFile)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (finalCanonicalFile.exists()) {
            return new BaseResult(ResultType.ALREADY_EXIST);
        }
        if (!request.recursive && ((parentFile = finalCanonicalFile.getParentFile()) == null || !parentFile.exists())) {
            return new BaseResult(ResultType.NO_SUCH_FILE);
        }
        try {
            if (!finalCanonicalFile.mkdirs()) {
                return new BaseResult(ResultType.FAIL);
            }
            return new BaseResult(ResultType.SUCCESS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com285", "h", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("CommandMakeDirHandler", e);
            BaseResult baseResult = new BaseResult(ResultType.FAIL);
            baseResult.setThrowable(e);
            return baseResult;
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadDirEntity.Result readDir(ReadDirEntity.Request request) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.dirPath;
        if (TextUtils.isEmpty(str)) {
            return new ReadDirEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new ReadDirEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new ReadDirEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new ReadDirEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (finalCanonicalFile.isFile()) {
            return new ReadDirEntity.Result(ResultType.NOT_DIRECTORY);
        }
        if (finalCanonicalFile.exists()) {
            String[] list = finalCanonicalFile.list();
            ResultType resultType = ResultType.SUCCESS;
            if (list == null || (listEmptyList = ArraysKt___ArraysKt.toList(list)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return new ReadDirEntity.Result(resultType, listEmptyList);
        }
        if (((PkgSources) appContext.getService(PkgSources.class)).syncCheckDirectoryOfPkg(str)) {
            Set<String> setSyncGetPkgFileList = ((PkgSources) appContext.getService(PkgSources.class)).syncGetPkgFileList(str);
            if (setSyncGetPkgFileList.isEmpty()) {
                return new ReadDirEntity.Result(ResultType.NO_SUCH_FILE);
            }
            return new ReadDirEntity.Result(ResultType.SUCCESS, CollectionsKt___CollectionsKt.toList(setSyncGetPkgFileList));
        }
        return new ReadDirEntity.Result(ResultType.NO_SUCH_FILE);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadZipEntryEntity.Result readZipEntry(ReadZipEntryEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.filePath;
        String str2 = request.encoding;
        boolean z = request.readAllEntries;
        JSONArray jSONArray = request.entries;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (!MglPathUtil.LIZIZ(str)) {
            return new ReadZipEntryEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new ReadZipEntryEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new ReadZipEntryEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        ((PkgSources) appContext.getService(PkgSources.class)).syncExtractFile(str);
        if (!finalCanonicalFile.exists()) {
            return new ReadZipEntryEntity.Result(ResultType.NO_SUCH_FILE);
        }
        if (!finalCanonicalFile.isFile()) {
            return new ReadZipEntryEntity.Result(ResultType.NOT_FILE);
        }
        try {
            String absolutePath = finalCanonicalFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "zipFile.absolutePath");
            return C2224991Bvy.LIZLLL(absolutePath, str2, jSONArray, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com41", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandReadZipEntryHandler", e);
            ReadZipEntryEntity.Result result = new ReadZipEntryEntity.Result(ResultType.FAIL);
            result.setThrowable(e);
            return result;
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult renameFile(RenameFileEntity.Request request) {
        File parentFile;
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.oldPath;
        String str2 = request.newPath;
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        if (!MglPathUtil.LIZIZ(str2)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (pathService.isWritable(finalCanonicalFile) && !C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandRenameFileHandler")) {
            File finalCanonicalFile2 = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str2));
            if (finalCanonicalFile2 == null) {
                return new BaseResult(ResultType.FAIL);
            }
            if (pathService.isWritable(finalCanonicalFile2) && !C1782790wNu.LIZ(finalCanonicalFile2, pathService, "CommandRenameFileHandler")) {
                if (finalCanonicalFile.exists() && (parentFile = finalCanonicalFile2.getParentFile()) != null && parentFile.exists()) {
                    if (finalCanonicalFile.isFile() && finalCanonicalFile2.isDirectory()) {
                        return new BaseResult(ResultType.NOT_FILE);
                    }
                    if (finalCanonicalFile.isDirectory() && !finalCanonicalFile2.isDirectory()) {
                        return new BaseResult(ResultType.NOT_DIRECTORY);
                    }
                    if (!finalCanonicalFile.renameTo(finalCanonicalFile2)) {
                        return new BaseResult(ResultType.FAIL);
                    }
                    return new BaseResult(ResultType.SUCCESS);
                }
                return new BaseResult(ResultType.NO_SUCH_FILE);
            }
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        return new BaseResult(ResultType.READ_PERMISSION_DENIED);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public StatFileEntity.Result statFile(StatFileEntity.Request request) {
        String[] list;
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.path;
        if (TextUtils.isEmpty(str)) {
            return new StatFileEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new StatFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new StatFileEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isDirCodeRootPath(str) && pathService.isReadable(finalCanonicalFile)) {
            if (!finalCanonicalFile.exists()) {
                return new StatFileEntity.Result(ResultType.NO_SUCH_FILE);
            }
            try {
                if (request.recursive && finalCanonicalFile.isDirectory() && (list = finalCanonicalFile.list()) != null && list.length != 0) {
                    JSONArray jSONArray = new JSONArray();
                    URI rootPath = finalCanonicalFile.toURI();
                    Intrinsics.checkNotNullExpressionValue(rootPath, "rootPath");
                    C21733119uo.LIZ(jSONArray, finalCanonicalFile, rootPath);
                    return new StatFileEntity.Result(ResultType.SUCCESS, jSONArray, false);
                }
                C2177041A1z c2177041A1zLIZ = C2177041A1z.LIZ(finalCanonicalFile.getAbsolutePath());
                if (c2177041A1zLIZ == null) {
                    return new StatFileEntity.Result(ResultType.FAIL);
                }
                ResultType resultType = ResultType.SUCCESS;
                JSONObject jSONObjectLIZIZ = c2177041A1zLIZ.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(jSONObjectLIZIZ, "stat.toJson()");
                return new StatFileEntity.Result(resultType, jSONObjectLIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com298", "h", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("CommandStatHandler", e);
                StatFileEntity.Result result = new StatFileEntity.Result(ResultType.FAIL);
                result.setThrowable(e);
                return result;
            }
        }
        return new StatFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult writeFile(WriteFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.filePath;
        if (TextUtils.isEmpty(str)) {
            return new BaseResult(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isWritable(finalCanonicalFile)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandWriteFileHandler")) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File parentFile = finalCanonicalFile.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            if (finalCanonicalFile.isDirectory()) {
                return new BaseResult(ResultType.NOT_FILE);
            }
            Object obj = request.data;
            if (obj == null) {
                return new BaseResult(ResultType.PARAM_ERROR);
            }
            try {
                if (obj instanceof byte[]) {
                    return C2224981Bvx.LIZ(appContext, finalCanonicalFile, (byte[]) obj, request.append);
                }
                if (obj instanceof String) {
                    byte[] bArrLIZJ = C19819012Zl.LIZJ((String) obj, request.encoding);
                    if (bArrLIZJ == null) {
                        return new BaseResult(ResultType.PARAM_ERROR);
                    }
                    return C2224981Bvx.LIZ(appContext, finalCanonicalFile, bArrLIZJ, request.append);
                }
                return new BaseResult(ResultType.SUCCESS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com302", "h", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("CommandWriteFileHandler", e);
                BaseResult baseResult = new BaseResult(ResultType.FAIL);
                baseResult.setThrowable(e);
                return baseResult;
            }
        }
        return new BaseResult(ResultType.NO_SUCH_FILE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0165, code lost:
    
        if (com.bytedance.bdp.bdpbase.util.IOUtils.copyFile(r12, r9, false) == 0) goto L77;
     */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult copyFile(com.bytedance.minigame.merge.appbase.service.protocol.file.entity.CopyFileEntity.Request r14) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.base.file.FileServiceImpl.copyFile(com.bytedance.minigame.merge.appbase.service.protocol.file.entity.CopyFileEntity$Request):com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadFileEntity.Result readFile(ReadFileEntity.Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.filePath;
        String str2 = request.encoding;
        if (TextUtils.isEmpty(str)) {
            return new ReadFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new ReadFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (PathUtil.isLocalTTFileSchemePath(str)) {
            File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
            if (finalCanonicalFile == null) {
                return new ReadFileEntity.Result(ResultType.FAIL);
            }
            if (!pathService.isReadable(finalCanonicalFile)) {
                return new ReadFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
            }
            if (!finalCanonicalFile.exists()) {
                return new ReadFileEntity.Result(ResultType.NO_SUCH_FILE);
            }
            if (!finalCanonicalFile.isFile()) {
                return new ReadFileEntity.Result(ResultType.NOT_FILE);
            }
            if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual("null", str2)) {
                String strLJII = C19819012Zl.LJII(finalCanonicalFile.getAbsolutePath(), str2);
                if (strLJII == null) {
                    return new ReadFileEntity.Result(ResultType.FAIL);
                }
                return new ReadFileEntity.Result(ResultType.SUCCESS, strLJII);
            }
            byte[] bArrLJI = C19819012Zl.LJI(finalCanonicalFile.getAbsolutePath());
            if (bArrLJI == null) {
                return new ReadFileEntity.Result(ResultType.FAIL);
            }
            return new ReadFileEntity.Result(ResultType.SUCCESS, bArrLJI);
        }
        PkgSources pkgSources = (PkgSources) appContext.getService(PkgSources.class);
        byte[] bArrSyncLoadPkgFileDao = pkgSources.syncLoadPkgFileDao(str);
        if (bArrSyncLoadPkgFileDao == null) {
            if (pkgSources.syncCheckDirectoryOfPkg(str)) {
                return new ReadFileEntity.Result(ResultType.NOT_FILE);
            }
            return new ReadFileEntity.Result(ResultType.NO_SUCH_FILE);
        }
        if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual("null", str2)) {
            String strLIZIZ = C19819012Zl.LIZIZ(bArrSyncLoadPkgFileDao, str2);
            if (strLIZIZ == null) {
                return new ReadFileEntity.Result(ResultType.FAIL);
            }
            return new ReadFileEntity.Result(ResultType.SUCCESS, strLIZIZ);
        }
        return new ReadFileEntity.Result(ResultType.SUCCESS, bArrSyncLoadPkgFileDao);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public SaveFileEntity.Result saveFile(SaveFileEntity.Request request) throws IOException {
        String realPath;
        File destFile;
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.tempFilePath;
        if (TextUtils.isEmpty(str)) {
            return new SaveFileEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new SaveFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        PreTTRequestManager preTTRequestManager = PreTTRequestManager.LIZ;
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        preTTRequestManager.getClass();
        if (PreTTRequestManager.LIZIZ(appId) && StringsKt__StringsJVMKt.startsWith$default(str, "/data/user", false, 2, null)) {
            realPath = str;
        } else {
            realPath = pathService.toRealPath(str);
        }
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(realPath);
        if (finalCanonicalFile == null) {
            return new SaveFileEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new SaveFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (finalCanonicalFile.isDirectory()) {
            return new SaveFileEntity.Result(ResultType.NOT_FILE);
        }
        if (!finalCanonicalFile.exists()) {
            return new SaveFileEntity.Result(ResultType.NO_SUCH_FILE);
        }
        if (TextUtils.isEmpty(request.filePath)) {
            File currentContextUserDir = pathService.getCurrentContextUserDir();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(IOUtils.getFileExtension(realPath));
            destFile = new File(currentContextUserDir, StringBuilderCache.release(sb)).getCanonicalFile();
        } else {
            if (!MglPathUtil.LIZIZ(request.filePath)) {
                return new SaveFileEntity.Result(ResultType.WRITE_PERMISSION_DENIED);
            }
            destFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(request.filePath));
            if (destFile == null) {
                return new SaveFileEntity.Result(ResultType.FAIL);
            }
        }
        Intrinsics.checkNotNullExpressionValue(destFile, "destFile");
        if (!pathService.isWritable(destFile)) {
            return new SaveFileEntity.Result(ResultType.WRITE_PERMISSION_DENIED);
        }
        File parentFile = destFile.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            SaveFileEntity.Result result = new SaveFileEntity.Result(ResultType.PARENT_FILE_NOT_EXIST);
            try {
                String canonicalPath = destFile.getParentFile().getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath, "destFile.parentFile.canonicalPath");
                result.setErrorPath(pathService.toSchemePath(canonicalPath));
                return result;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com125", "h", "java/lang/Exception", ProfileManager.VERSION);
                String parent = destFile.getParent();
                Intrinsics.checkNotNullExpressionValue(parent, "destFile.parent");
                result.setErrorPath(pathService.toSchemePath(parent));
                return result;
            }
        }
        if (!((FileService) appContext.getService(FileService.class)).allocUserDirSpace(finalCanonicalFile.length())) {
            return new SaveFileEntity.Result(ResultType.OVER_SIZE);
        }
        if (TextUtils.equals(request.filePath, str)) {
            AppBrandLogger.d("SaveFileOperateHandler", "TextUtils.equals(tempPath, targetFilePath)");
            ResultType resultType = ResultType.SUCCESS;
            String canonicalPath2 = destFile.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath2, "destFile.canonicalPath");
            return new SaveFileEntity.Result(resultType, pathService.toSchemePath(canonicalPath2));
        }
        try {
            if (IOUtils.copyFile(finalCanonicalFile, destFile, true) != 0) {
                return new SaveFileEntity.Result(ResultType.FAIL);
            }
            ResultType resultType2 = ResultType.SUCCESS;
            String canonicalPath3 = destFile.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath3, "destFile.canonicalPath");
            return new SaveFileEntity.Result(resultType2, pathService.toSchemePath(canonicalPath3));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.ba.fil.ha.com125", "h", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SaveFileOperateHandler", e2);
            SaveFileEntity.Result result2 = new SaveFileEntity.Result(ResultType.FAIL);
            result2.setThrowable(e2);
            return result2;
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult unzipFile(UnzipEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = request.zipFilePath;
        String str2 = request.targetPath;
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        if (!MglPathUtil.LIZIZ(str2)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        File finalCanonicalFile2 = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str2));
        if (finalCanonicalFile2 == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isWritable(finalCanonicalFile2)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile2.exists()) {
            finalCanonicalFile2.mkdirs();
        }
        ((PkgSources) appContext.getService(PkgSources.class)).syncExtractFile(str);
        if (finalCanonicalFile.exists() && finalCanonicalFile2.exists()) {
            if (!finalCanonicalFile.isFile()) {
                return new BaseResult(ResultType.NOT_FILE);
            }
            FileService fileService = (FileService) appContext.getService(FileService.class);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(finalCanonicalFile.getAbsolutePath()).entries();
                long size = 0;
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Intrinsics.checkNotNull(zipEntryNextElement);
                    size += zipEntryNextElement.getSize();
                }
                if (!fileService.allocUserDirSpace(size)) {
                    return new BaseResult(ResultType.OVER_SIZE);
                }
                try {
                    IOUtils.unZipFolder(finalCanonicalFile.getAbsolutePath(), finalCanonicalFile2.getAbsolutePath());
                    return new BaseResult(ResultType.SUCCESS);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com176", "h", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("CommandUnZipHandler", e);
                    BaseResult baseResult = new BaseResult(ResultType.FAIL);
                    baseResult.setThrowable(e);
                    return baseResult;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.ba.fil.ha.com176", "h", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("CommandUnZipHandler", e2);
                BaseResult baseResult2 = new BaseResult(ResultType.FAIL);
                baseResult2.setThrowable(e2);
                return baseResult2;
            }
        }
        return new BaseResult(ResultType.NO_SUCH_FILE);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public GetFileInfoEntity.Result getFileInfo(GetFileInfoEntity.Request request) throws NoSuchAlgorithmException, IOException {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str2 = request.filePath;
        if (Intrinsics.areEqual(request.digestAlgorithm, "sha1")) {
            str = "SHA1";
        } else {
            str = "MD5";
        }
        if (TextUtils.isEmpty(str2)) {
            return new GetFileInfoEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str2)) {
            return new GetFileInfoEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        String hexString = "";
        if (!PathUtil.isLocalTTFileSchemePath(str2) && !PathUtil.isSdcardFilePath(str2)) {
            PkgSources pkgSources = (PkgSources) appContext.getService(PkgSources.class);
            byte[] bArrSyncLoadPkgFileDao = pkgSources.syncLoadPkgFileDao(str2);
            if (bArrSyncLoadPkgFileDao == null) {
                if (pkgSources.syncCheckDirectoryOfPkg(str2)) {
                    return new GetFileInfoEntity.Result(ResultType.NOT_FILE);
                }
                return new GetFileInfoEntity.Result(ResultType.NO_SUCH_FILE);
            }
            if (C2224721BvX.LIZ[request.fileType.ordinal()] == 1) {
                ResultType resultType = ResultType.SUCCESS;
                long length = bArrSyncLoadPkgFileDao.length;
                if (bArrSyncLoadPkgFileDao.length != 0) {
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(str);
                        if (messageDigest != null) {
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrSyncLoadPkgFileDao);
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = byteArrayInputStream.read(bArr, 0, 8192);
                                if (i <= 0) {
                                    break;
                                }
                                messageDigest.update(bArr, 0, i);
                            }
                            byteArrayInputStream.close();
                            byte[] bArrDigest = messageDigest.digest();
                            hexString = CharacterUtils.toHexString(Arrays.copyOf(bArrDigest, bArrDigest.length));
                        } else {
                            hexString = null;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com130", "gfidig2", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("GetFileInfoHandler", "digester fail for file byteArray");
                    }
                }
                return new GetFileInfoEntity.Result(resultType, CollectionsKt__CollectionsJVMKt.listOf(new GetFileInfoEntity.FileInfo("", 0L, length, hexString)));
            }
            AppBrandLogger.e("GetFileInfoHandler", "unsupported file type");
            C0JTV.LIZJ("GetFileInfoHandler", "unsupported file type");
            return new GetFileInfoEntity.Result(ResultType.FAIL);
        }
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str2));
        if (finalCanonicalFile == null) {
            return new GetFileInfoEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new GetFileInfoEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile.exists()) {
            return new GetFileInfoEntity.Result(ResultType.NO_SUCH_FILE);
        }
        int i2 = C2224721BvX.LIZ[request.fileType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                AppBrandLogger.e("GetFileInfoHandler", "unsupported file type");
                C0JTV.LIZJ("GetFileInfoHandler", "unsupported file type");
                return new GetFileInfoEntity.Result(ResultType.FAIL);
            }
            if (!finalCanonicalFile.isDirectory()) {
                return new GetFileInfoEntity.Result(ResultType.NOT_DIRECTORY);
            }
            ResultType resultType2 = ResultType.SUCCESS;
            PathService pathService2 = (PathService) appContext.getService(PathService.class);
            File[] fileArrListFiles = finalCanonicalFile.listFiles();
            ArrayList arrayList = new ArrayList();
            if (fileArrListFiles != null) {
                for (File item : fileArrListFiles) {
                    Intrinsics.checkNotNullExpressionValue(item, "item");
                    String canonicalPath = item.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
                    arrayList.add(new GetFileInfoEntity.FileInfo(pathService2.toSchemePath(canonicalPath), item.lastModified() / 1000, IOUtils.getFileSize(item), null));
                }
            }
            return new GetFileInfoEntity.Result(resultType2, arrayList);
        }
        if (!finalCanonicalFile.isFile()) {
            return new GetFileInfoEntity.Result(ResultType.NOT_FILE);
        }
        ResultType resultType3 = ResultType.SUCCESS;
        PathService pathService3 = (PathService) appContext.getService(PathService.class);
        String canonicalPath2 = finalCanonicalFile.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath2, "file.canonicalPath");
        String schemePath = pathService3.toSchemePath(canonicalPath2);
        long jLastModified = finalCanonicalFile.lastModified() / 1000;
        long length2 = finalCanonicalFile.length();
        if (finalCanonicalFile.length() >= 1) {
            try {
                MessageDigest messageDigest2 = MessageDigest.getInstance(str);
                if (messageDigest2 != null) {
                    FileInputStream fileInputStream = new FileInputStream(finalCanonicalFile);
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        int i3 = fileInputStream.read(bArr2, 0, 8192);
                        if (i3 <= 0) {
                            break;
                        }
                        messageDigest2.update(bArr2, 0, i3);
                    }
                    fileInputStream.close();
                    byte[] bArrDigest2 = messageDigest2.digest();
                    hexString = CharacterUtils.toHexString(Arrays.copyOf(bArrDigest2, bArrDigest2.length));
                } else {
                    hexString = null;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.ba.fil.ha.com130", "gfidig2", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("GetFileInfoHandler", "digester fail for file");
            }
        }
        return new GetFileInfoEntity.Result(resultType3, CollectionsKt__CollectionsJVMKt.listOf(new GetFileInfoEntity.FileInfo(schemePath, jLastModified, length2, hexString)));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void putReadPosition(String fd, long j) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        this.d.put(fd, Long.valueOf(j));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void setFd(String fd, FileService.FileDescriptorEntity fileDescriptorEntity) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(fileDescriptorEntity, "fileDescriptorEntity");
        this.c.put(fd, fileDescriptorEntity);
    }
}
