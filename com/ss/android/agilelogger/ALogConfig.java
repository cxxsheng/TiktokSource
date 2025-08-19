package com.ss.android.agilelogger;

import X.C1241560iIx;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;

/* loaded from: classes47.dex */
public class ALogConfig {
    public String bufferDirPath;
    public int cacheFileSizeInKB;
    public boolean compress;
    public Context context;
    public boolean enableOffloadInAllProcess;
    public boolean enableOffloadInAllThread;
    public boolean encrypt;
    public int level;
    public String logDirPath;
    public int logFileExpDays;
    public boolean mainThreadSpeedUp;
    public int maxDirSize;
    public boolean newEncrypt;
    public boolean newThreadPoolImplementation;
    public boolean offloadMainThreadWrite;
    public int perSize;
    public String pubKey;
    public float subProcessMaxDirSizeRatio;

    public boolean enableOffloadInAllProcess() {
        return this.enableOffloadInAllProcess;
    }

    public boolean enableOffloadInAllThread() {
        return this.enableOffloadInAllThread;
    }

    public String getBufferDirPath() {
        return this.bufferDirPath;
    }

    public int getCacheFileSizeInKB() {
        return this.cacheFileSizeInKB;
    }

    public Context getContext() {
        return this.context;
    }

    public int getLevel() {
        return this.level;
    }

    public String getLogDirPath() {
        return this.logDirPath;
    }

    public int getLogFileExpDays() {
        return this.logFileExpDays;
    }

    public int getMaxDirSize() {
        return this.maxDirSize;
    }

    public int getPerSize() {
        return this.perSize;
    }

    public String getPubKey() {
        return this.pubKey;
    }

    public float getSubProcessMaxDirSizeRatio() {
        return this.subProcessMaxDirSizeRatio;
    }

    public boolean isCompress() {
        return this.compress;
    }

    public boolean isEncrypt() {
        return this.encrypt;
    }

    public boolean isMainThreadSpeedUp() {
        return this.mainThreadSpeedUp;
    }

    public boolean isNewEncrypt() {
        return this.newEncrypt;
    }

    public boolean isNewThreadPoolImplementation() {
        return this.newThreadPoolImplementation;
    }

    public boolean isOffloadMainThreadWrite() {
        return this.offloadMainThreadWrite;
    }

    public ALogConfig() {
        this.subProcessMaxDirSizeRatio = 0.01f;
    }

    public static class Builder {
        public final Context LIZ;
        public String LJFF;
        public boolean LJIIJJI;
        public boolean LJIIL;
        public boolean LJIILJJIL;
        public String bufferDirPath;
        public int LIZIZ = 14;
        public int LIZJ = 20971520;
        public final float LIZLLL = 0.1f;
        public int LJ = 1048576;
        public final boolean LJI = true;
        public boolean LJII = true;
        public int LJIIIIZZ = 3;
        public final String LJIIIZ = "fecbb32b759120b672045f74edc41d159b6a426ffc863b9e0be9ad4be12824546f549959b838993a430344f15197221e87bd362298814c75f5068148b980306f";
        public final boolean LJIIJ = true;
        public int LJIILIIL = 256;

        public ALogConfig build() {
            String strLIZ;
            String absolutePath;
            ALogConfig aLogConfig = new ALogConfig();
            aLogConfig.setContext(this.LIZ);
            aLogConfig.setLogFileExpDays(this.LIZIZ);
            aLogConfig.setMaxDirSize(this.LIZJ);
            aLogConfig.setSubProcessMaxDirSizeRatio(this.LIZLLL);
            aLogConfig.setPerSize(this.LJ);
            if (TextUtils.isEmpty(this.bufferDirPath)) {
                strLIZ = C1241560iIx.LIZ(this.LIZ);
            } else {
                strLIZ = this.bufferDirPath;
            }
            aLogConfig.setBufferDirPath(strLIZ);
            if (TextUtils.isEmpty(this.LJFF)) {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "logs");
                if (!file.exists()) {
                    file.mkdir();
                }
                absolutePath = file.getAbsolutePath();
            } else {
                absolutePath = this.LJFF;
            }
            aLogConfig.setLogDirPath(absolutePath);
            aLogConfig.setCompress(this.LJI);
            aLogConfig.setEncrypt(this.LJII);
            aLogConfig.setLevel(this.LJIIIIZZ);
            aLogConfig.setPubKey(this.LJIIIZ);
            aLogConfig.setMainThreadSpeedUp(this.LJIIJ);
            aLogConfig.setOffloadMainThreadWrite(this.LJIIJJI);
            aLogConfig.setEnableOffloadInAllProcess(false);
            aLogConfig.setEnableOffloadInAllThread(false);
            aLogConfig.setNewThreadPoolImplementation(this.LJIIL);
            aLogConfig.setCacheFileSizeInKB(this.LJIILIIL);
            aLogConfig.setNewEncrypt(this.LJIILJJIL);
            return aLogConfig;
        }

        public Builder setBufferDirPath(String str) {
            this.bufferDirPath = str;
            return this;
        }

        public Builder setLogDirPath(String str) {
            this.LJFF = str;
            return this;
        }

        public Builder setMaxDirSize(int i) {
            this.LIZJ = i;
            return this;
        }

        public Builder setOffloadMainThreadWrite(boolean z) {
            this.LJIIJJI = z;
            return this;
        }

        public Builder(Context context) {
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                this.LIZ = applicationContext != null ? applicationContext : context;
                return;
            }
            throw new RuntimeException("context must not be null");
        }
    }

    public void setBufferDirPath(String str) {
        this.bufferDirPath = str;
    }

    public void setCacheFileSizeInKB(int i) {
        this.cacheFileSizeInKB = i;
    }

    public void setCompress(boolean z) {
        this.compress = z;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setEnableOffloadInAllProcess(boolean z) {
        this.enableOffloadInAllProcess = z;
    }

    public void setEnableOffloadInAllThread(boolean z) {
        this.enableOffloadInAllThread = z;
    }

    public void setEncrypt(boolean z) {
        this.encrypt = z;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public void setLogDirPath(String str) {
        this.logDirPath = str;
    }

    public void setLogFileExpDays(int i) {
        this.logFileExpDays = i;
    }

    public void setMainThreadSpeedUp(boolean z) {
        this.mainThreadSpeedUp = z;
    }

    public void setMaxDirSize(int i) {
        this.maxDirSize = i;
    }

    public void setNewEncrypt(boolean z) {
        this.newEncrypt = z;
    }

    public void setNewThreadPoolImplementation(boolean z) {
        this.newThreadPoolImplementation = z;
    }

    public void setOffloadMainThreadWrite(boolean z) {
        this.offloadMainThreadWrite = z;
    }

    public void setPerSize(int i) {
        this.perSize = i;
    }

    public void setPubKey(String str) {
        this.pubKey = str;
    }

    public void setSubProcessMaxDirSizeRatio(float f) {
        this.subProcessMaxDirSizeRatio = f;
    }
}
