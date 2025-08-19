package com.bytedance.bdp.appbase.settings.dao;

import X.C492310JCg;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.SettingsModel;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpSettingsDao {
    public static final C492310JCg Companion = new Object() { // from class: X.0JCg
    };
    public volatile SettingsModel cache;
    public final Context context;
    public final String mBdpAppId;
    public final Lazy mFile$delegate;
    public final Lazy mFileLock$delegate;

    public final SettingsModel getCache() {
        return this.cache;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getMBdpAppId() {
        return this.mBdpAppId;
    }

    public final boolean clear() {
        return writeFileString("");
    }

    public final File getMFile() {
        return (File) this.mFile$delegate.getValue();
    }

    public final LockObject getMFileLock() {
        return (LockObject) this.mFileLock$delegate.getValue();
    }

    public final String getSettingFilePath() {
        String absolutePath = getMFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "mFile.absolutePath");
        return absolutePath;
    }

    public SettingsModel emptyModel() {
        return new SettingsModel(0L, "", new JSONObject(), new JSONObject(), 0L);
    }

    public SettingsModel loadSettingsModel() {
        String fileString = readFileString();
        if (fileString != null && fileString.length() != 0) {
            SettingsModel settingsModel = SettingsModel.Companion.toSettingsModel(fileString);
            if (settingsModel == null) {
                return emptyModel();
            }
            return settingsModel;
        }
        BdpLogger.i("BdpSettingsDao", "read empty");
        return emptyModel();
    }

    private final String readFileString() {
        try {
            if (!getMFileLock().tryLock(200L, false)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read lock failed: ");
                sb.append(this.mBdpAppId);
                BdpLogger.e("BdpSettingsDao", StringBuilderCache.release(sb));
                return null;
            }
            return IOUtils.fromInputStream(new FileInputStream(getMFile()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.bdp18", "reafistr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpSettingsDao", "read", e);
            return null;
        } finally {
            getMFileLock().unlock();
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0071: MOVE (r2 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:393329), block:B:18:0x0071 */
    private final SettingsModel readSettingsModelFromFile() throws Throwable {
        FileInputStream fileInputStream;
        Closeable closeable;
        if (getMFileLock().tryLock(200L, true)) {
            Closeable closeable2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(getMFile());
                    try {
                        JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(IOUtils.fromInputStream(fileInputStream));
                        SettingsModel.Companion.getClass();
                        SettingsModel settingsModelLIZ = SettingsModel.Companion.LIZ(jSONObjectSafeToJsonObj);
                        IOUtils.close(fileInputStream);
                        getMFileLock().unlock();
                        return settingsModelLIZ;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.bdp18", "readSettingsModelFromFile", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("#readSettingsModelFromFile catch err: ");
                        sb.append(this.mBdpAppId);
                        BdpLogger.e("BdpSettingsDao", StringBuilderCache.release(sb), e);
                        IOUtils.close(fileInputStream);
                        getMFileLock().unlock();
                        return emptyModel();
                    }
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    IOUtils.close(closeable2);
                    getMFileLock().unlock();
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                IOUtils.close(closeable2);
                getMFileLock().unlock();
                throw th;
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read lock failed: ");
            sb2.append(this.mBdpAppId);
            BdpLogger.e("BdpSettingsDao", StringBuilderCache.release(sb2));
        }
        return emptyModel();
    }

    public final void setCache(SettingsModel settingsModel) {
        this.cache = settingsModel;
    }

    private final SettingsModel loadSettingsModelOpt(boolean z) throws Throwable {
        if (!z) {
            SettingsModel settingsModelFromFile = readSettingsModelFromFile();
            this.cache = settingsModelFromFile;
            return settingsModelFromFile;
        }
        SettingsModel settingsModel = this.cache;
        if (settingsModel != null) {
            return settingsModel;
        }
        synchronized (this) {
            SettingsModel settingsModel2 = this.cache;
            if (settingsModel2 != null) {
                return settingsModel2;
            }
            SettingsModel settingsModelFromFile2 = readSettingsModelFromFile();
            this.cache = settingsModelFromFile2;
            return settingsModelFromFile2;
        }
    }

    public boolean saveSettingsModel(SettingsModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(model.toJson());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "model.toJson().toString()");
        return writeFileString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    private final boolean writeFileString(String str) {
        try {
            if (!getMFileLock().tryLock(200L, false)) {
                BdpLogger.e("BdpSettingsDao", "loadSettingsModel lock failed", this.mBdpAppId);
                return false;
            }
            return IOUtils.writeStringToFile(getMFile().getAbsolutePath(), str, "utf-8");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.bdp18", "wrfistr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpSettingsDao", "write", e);
            return false;
        } finally {
            getMFileLock().unlock();
        }
    }

    public BdpSettingsDao(Context context, String mBdpAppId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mBdpAppId, "mBdpAppId");
        this.context = context;
        this.mBdpAppId = mBdpAppId;
        this.mFile$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 260));
        this.mFileLock$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 261));
    }

    public final File createSettingFile(Context context, String str) throws IOException {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdp/settings/");
        sb.append(str);
        sb.append(".settings");
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
        if (file.exists()) {
            return file;
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            file.createNewFile();
            return file;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.bdp18", "csetfi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpSettingsDao", "newFile", e);
            return file;
        }
    }
}
