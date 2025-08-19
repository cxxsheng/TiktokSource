package com.bytedance.bdp.app.miniapp.pkg.plugin;

import X.AbstractC471790IVi;
import X.C471900IVt;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySdkDao;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.List;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PluginFileDao {
    public final Context LIZ;
    public C471900IVt LIZIZ;
    public final AbsentValue<AppConfig> LIZJ;
    public List<String> LIZLLL;
    public final PluginMetaInfo metaInfo;

    public final File LJ() {
        PluginMetaInfo pluginMetaInfo = this.metaInfo;
        IndustrySdkDao industrySdkDao = pluginMetaInfo.LIZJ;
        if (industrySdkDao != null) {
            return industrySdkDao.LIZ();
        }
        return PluginFileManager.LJFF(this.LIZ, pluginMetaInfo.LIZIZ(), this.metaInfo.LIZJ(), RequestType.normal);
    }

    public final AppConfig getAppConfig() {
        AbsentValue<AppConfig>.Value<AppConfig> value = this.LIZJ.getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    public final String LIZLLL() {
        AbstractC471790IVi abstractC471790IVi = (AbstractC471790IVi) this.metaInfo.LJIIIZ.getValue();
        if (abstractC471790IVi != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC471790IVi.LIZIZ);
            sb.append('/');
            return StringBuilderCache.release(sb);
        }
        String pluginId = this.metaInfo.LIZIZ();
        PluginFileManager pluginFileManager = PluginFileManager.LIZ;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bdp_dynamic_plugins/");
        sb2.append(pluginId);
        sb2.append('/');
        return StringBuilderCache.release(sb2);
    }

    public final Chain<AppConfig> loadAppConfig() {
        AbsentValue<AppConfig>.Value<AppConfig> value = this.LIZJ.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Throwable error = this.LIZJ.getError();
        if (error != null) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(error, 118));
        }
        return Chain.Companion.create().joinIfAbsent(this.LIZJ, new ALambdaS948S0100000_11(this, 120));
    }

    public final File LIZ() {
        AbstractC471790IVi abstractC471790IVi = (AbstractC471790IVi) this.metaInfo.LJIIIZ.getValue();
        if (abstractC471790IVi != null) {
            File fileLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC471790IVi.LIZ);
            sb.append('_');
            sb.append(System.nanoTime());
            return new File(fileLJ, StringBuilderCache.release(sb));
        }
        File fileLJ2 = LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        String strSubstring = this.metaInfo.LIZ().substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append('_');
        sb2.append(System.nanoTime());
        sb2.append('_');
        sb2.append(this.metaInfo.LIZIZ.getMainType());
        sb2.append(".tmp_plug");
        return new File(fileLJ2, StringBuilderCache.release(sb2));
    }

    public final File LIZIZ() throws Exception {
        AbstractC471790IVi abstractC471790IVi = (AbstractC471790IVi) this.metaInfo.LJIIIZ.getValue();
        if (abstractC471790IVi == null) {
            Context context = this.LIZ;
            String pluginId = this.metaInfo.LIZIZ();
            long jLIZJ = this.metaInfo.LIZJ();
            RequestType requestType = RequestType.normal;
            PluginFileManager pluginFileManager = PluginFileManager.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pluginId, "pluginId");
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            return new File(PluginFileManager.LJFF(context, pluginId, jLIZJ, requestType), "_.meta");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("industry plugin can not get meta file:");
        sb.append(abstractC471790IVi.LIZIZ);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public final File LIZJ() {
        AbstractC471790IVi abstractC471790IVi = (AbstractC471790IVi) this.metaInfo.LJIIIZ.getValue();
        if (abstractC471790IVi != null) {
            return new File(LJ(), abstractC471790IVi.LIZ);
        }
        File fileLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = this.metaInfo.LIZ().substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append(".plug");
        return new File(fileLJ, StringBuilderCache.release(sb));
    }

    public final PkgReader getPkgReaderAndCached() {
        C471900IVt c471900IVt = this.LIZIZ;
        if (c471900IVt != null) {
            return c471900IVt;
        }
        synchronized (this) {
            C471900IVt c471900IVt2 = this.LIZIZ;
            if (c471900IVt2 != null) {
                return c471900IVt2;
            }
            C471900IVt c471900IVt3 = new C471900IVt(this);
            this.LIZIZ = c471900IVt3;
            c471900IVt3.LJIILIIL();
            if (Intrinsics.areEqual(c471900IVt3.getSourceType(), PkgSourceType.Local.INSTANCE) && ((AbstractC471790IVi) this.metaInfo.LJIIIZ.getValue()) == null) {
                PluginSources.LIZLLL(this.LIZ, this.metaInfo.LIZIZ(), null, TriggerType.async, null);
            }
            return c471900IVt3;
        }
    }

    public final void LJFF(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        PluginMetaInfo pluginMetaInfo = this.metaInfo;
        IndustrySdkDao industrySdkDao = pluginMetaInfo.LIZJ;
        if (industrySdkDao != null) {
            industrySdkDao.LIZLLL(runnable);
            return;
        }
        Context context = this.LIZ;
        String pluginId = pluginMetaInfo.LIZIZ();
        PluginFileManager pluginFileManager = PluginFileManager.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        File pluginBaseDir = PluginFileManager.getPluginBaseDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pluginId);
        sb.append(".lock");
        File file = new File(pluginBaseDir, StringBuilderCache.release(sb));
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (!file.createNewFile()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("plugin meta file{");
                sb2.append(file.getName());
                sb2.append("} create failed");
                String strRelease = StringBuilderCache.release(sb2);
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace(strRelease, null);
                }
                throw new IOException(strRelease);
            }
        }
        synchronized (PluginFileManager.LIZLLL(pluginId)) {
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

    public PluginFileDao(PluginMetaInfo metaInfo, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.LIZ = context;
        this.metaInfo = metaInfo;
        this.LIZJ = new AbsentValue<>();
    }
}
