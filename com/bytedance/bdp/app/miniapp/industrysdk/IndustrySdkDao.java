package com.bytedance.bdp.app.miniapp.industrysdk;

import X.AbstractC471870IVq;
import X.C471880IVr;
import X.C471890IVs;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class IndustrySdkDao {
    public final Context LIZ;
    public final AbstractC471870IVq LIZIZ;
    public final long LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final String version;

    public final JSONObject LIZJ() {
        return (JSONObject) this.LIZLLL.getValue();
    }

    public final File LIZ() {
        AbstractC471870IVq abstractC471870IVq = this.LIZIZ;
        if (Intrinsics.areEqual(abstractC471870IVq, C471890IVs.LIZ)) {
            return new File(MiniAppIndustrySdkManager.LJIIJ(this.LIZ), this.version);
        }
        if (Intrinsics.areEqual(abstractC471870IVq, C471880IVr.LIZ)) {
            return new File(MiniAppIndustrySdkManager.LJIIIIZZ(this.LIZ), this.version);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final File LIZIZ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new File(LIZ(), fileName);
    }

    public final String LJ(String aliasPath) {
        Intrinsics.checkNotNullParameter(aliasPath, "aliasPath");
        String str = (String) ((Map) this.LJ.getValue()).get(aliasPath);
        if (str != null) {
            return str;
        }
        return aliasPath;
    }

    public final void LIZLLL(Runnable runnable) throws IOException {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        MiniAppIndustrySdkManager miniAppIndustrySdkManager = MiniAppIndustrySdkManager.LIZ;
        Context context = this.LIZ;
        miniAppIndustrySdkManager.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(MiniAppIndustrySdkManager.LJIJJ(context), "industrysdk.lock");
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (!file.createNewFile()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("industrySdk lock file{");
                sb.append(file.getName());
                sb.append("} create failed");
                String strRelease = StringBuilderCache.release(sb);
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace(strRelease, null);
                }
                throw new IOException(strRelease);
            }
        }
        synchronized (MiniAppIndustrySdkManager.LJIIIZ) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileLock fileLockLock = randomAccessFile.getChannel().lock();
            try {
                runnable.run();
            } finally {
                fileLockLock.release();
                IOUtils.close(randomAccessFile);
            }
        }
    }

    public IndustrySdkDao(Context context, String version, AbstractC471870IVq type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = context;
        this.version = version;
        this.LIZIZ = type;
        this.LIZJ = AppConfigParser.LIZIZ(version);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 65));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 16));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 18));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 17));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 64));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 66));
    }
}
