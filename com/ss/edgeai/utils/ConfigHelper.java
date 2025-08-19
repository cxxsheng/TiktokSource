package com.ss.edgeai.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.edgeai.remote.Response;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

/* loaded from: classes3.dex */
public class ConfigHelper {
    public final File configFile;
    public final File fileDir;
    public final Gson gson;
    public final File newConfigFile;

    public void save(Response.Config config) throws IOException {
        File file;
        if (config == null) {
            return;
        }
        if (this.configFile.exists()) {
            file = this.newConfigFile;
        } else {
            file = this.configFile;
        }
        IOUtils.write(file.getPath(), GsonProtectorUtils.toJson(this.gson, config), false);
    }

    private Response.Config read(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
        } catch (Exception e) {
            e = e;
            fileReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Response.Config config = (Response.Config) this.gson.fromJson((Reader) fileReader, Response.Config.class);
            IOUtils.close(fileReader);
            return config;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.edg.ut.ConfigHelper", "rea", "java/lang/Exception", ProfileManager.VERSION);
            IOUtils.close(fileReader);
            return null;
        } catch (Throwable th2) {
            th = th2;
            fileReader2 = fileReader;
            IOUtils.close(fileReader2);
            throw th;
        }
    }

    public Response.Config getConfig(boolean z) throws Throwable {
        if (z && this.newConfigFile.exists()) {
            Response.Config config = read(this.newConfigFile);
            if (config != null) {
                this.newConfigFile.renameTo(this.configFile);
            }
            return config;
        }
        return read(this.configFile);
    }

    public ConfigHelper(Gson gson, File file) {
        this.gson = gson;
        this.fileDir = file;
        this.newConfigFile = new File(file, "new_config.json");
        this.configFile = new File(file, "config.json");
    }
}
