package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.C1024900cfV;
import X.InterfaceC1024090ceC;
import bytedance.io.BdFile;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedSerializer;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FilenameFilter;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes17.dex */
public final class FamiliarFeedSerializer implements InterfaceC1024090ceC<FamiliarFeedList> {
    public static final Lazy<FamiliarFeedSerializer> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(550));
    public static final Lazy<FamiliarFeedSerializer> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(554));
    public static final Lazy<FamiliarFeedSerializer> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(553));
    public static final Lazy<FamiliarFeedSerializer> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(551));
    public static final Lazy<FamiliarFeedSerializer> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(552));
    public final C1024900cfV LIZ;
    public final Gson LIZIZ;
    public final ExecutorService LIZJ;
    public BdFile LIZLLL;

    public final FamiliarFeedList LIZ() {
        BdFile bdFileLIZJ = LIZJ();
        if (bdFileLIZJ.exists()) {
            try {
                return (FamiliarFeedList) this.LIZIZ.fromJson(FileHelper.LJIIZILJ(bdFileLIZJ.getPath()), FamiliarFeedList.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre1.re.fam4", "jsoobj", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final BdFile LIZIZ() {
        BdFile bdFile;
        if (this.LIZLLL == null) {
            this.LIZLLL = new BdFile(this.LIZ.LIZ);
        }
        BdFile bdFile2 = this.LIZLLL;
        if ((bdFile2 == null || !bdFile2.exists()) && (bdFile = this.LIZLLL) != null) {
            bdFile.mkdir();
        }
        BdFile bdFile3 = this.LIZLLL;
        Intrinsics.checkNotNull(bdFile3, "null cannot be cast to non-null type bytedance.io.BdFile");
        return bdFile3;
    }

    public final BdFile LIZJ() {
        BdFile bdFileLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.LIZIZ);
        sb.append(AccountProxyService.userService().getCurUserId());
        return new BdFile(bdFileLIZIZ, StringBuilderCache.release(sb));
    }

    public final void LIZLLL(final FamiliarFeedList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<FamiliarFeed> items = data.getItems();
        if (items != null && !items.isEmpty()) {
            this.LIZJ.submit(new Runnable() { // from class: X.0cfT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String json;
                    String path = this.a.LIZJ().getPath();
                    FamiliarFeedSerializer familiarFeedSerializer = this.a;
                    FamiliarFeedList familiarFeedList = data;
                    familiarFeedSerializer.getClass();
                    try {
                        json = familiarFeedSerializer.LIZIZ.toJson(familiarFeedList);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre1.re.fam4", "obj2j", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (json == null) {
                        json = "";
                    }
                    FileHelper.LJJ(path, json);
                }
            });
        }
    }

    public FamiliarFeedSerializer(C1024900cfV config) {
        BdFile bdFile;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = GsonProvider.CC.get().getGson();
        this.LIZJ = ThreadPoolHelper.getIOExecutor();
        if (ABManager.getInstance().getBooleanValue(true, "bd_file_init_opt_enable", 31744, false)) {
            bdFile = null;
        } else {
            bdFile = new BdFile(config.LIZ);
        }
        this.LIZLLL = bdFile;
    }

    @Override // X.InterfaceC1024090ceC
    public final void LL(final String str) {
        BdFile[] bdFileArrListFiles;
        if (str != null && str.length() != 0 && (bdFileArrListFiles = LIZIZ().listFiles(new FilenameFilter() { // from class: X.0cfU
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                Intrinsics.checkNotNull(str2);
                if (!StringsKt__StringsJVMKt.startsWith$default(str2, this.LIZ.LIZ.LIZIZ, false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str2, str, false, 2, null)) {
                    return false;
                }
                return true;
            }
        })) != null) {
            for (BdFile bdFile : bdFileArrListFiles) {
                if (bdFile.isDirectory()) {
                    Intrinsics.checkNotNull(bdFile);
                    FilesKt__UtilsKt.deleteRecursively(bdFile);
                } else {
                    bdFile.delete();
                }
            }
        }
    }
}
