package com.bytedance.geckox;

import X.C1560500qbN;
import X.C1560790qbq;
import X.InterfaceC1557520qWZ;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public class AppSettingsManager {
    public int availableStorage;
    public boolean checkFileBrokenNew;
    public volatile Map<String, ArrayList<String>> cleanChannels;
    public volatile Map<String, String> cleanGroupMap;
    public volatile Map<String, List<String>> forbidRequestWhiteList;
    public boolean gkfsEnable;
    public List<C1560500qbN> gkfsTestChannels;
    public boolean mixGkFSWithBytePatch;
    public Boolean registerBySPI;
    public int sensitiveStorageAvailable;
    public IGeckoAppSettings settings;

    public interface IGeckoAppSettings {
        List<C1560500qbN> LIZ();

        Map<String, Resources> LIZIZ();

        int LIZJ();

        boolean LIZLLL();

        boolean LJ();

        boolean LJFF();

        boolean LJI();

        boolean LJII();

        boolean LJIIIIZZ();

        InterfaceC1557520qWZ getConfig();

        boolean ignoreLock();
    }

    public static AppSettingsManager inst() {
        return C1560790qbq.LIZ;
    }

    public int getAvailableStorage() {
        return this.availableStorage;
    }

    public Map<String, ArrayList<String>> getCleanChannels() {
        return this.cleanChannels;
    }

    public Map<String, String> getCleanGroupMap() {
        return this.cleanGroupMap;
    }

    public int getSensitiveStorageAvailable() {
        return this.sensitiveStorageAvailable;
    }

    public boolean isCheckFileBrokenNew() {
        return this.checkFileBrokenNew;
    }

    public AppSettingsManager() {
        this.availableStorage = -1;
        this.sensitiveStorageAvailable = -1;
        this.checkFileBrokenNew = true;
        this.registerBySPI = Boolean.TRUE;
        this.gkfsEnable = false;
        this.mixGkFSWithBytePatch = false;
    }

    public IGeckoAppSettings getGeckoAppSettings() {
        if (this.settings == null) {
            this.settings = (IGeckoAppSettings) ServiceManager.get().getServiceForReal(IGeckoAppSettings.class);
        }
        return this.settings;
    }

    public List<C1560500qbN> getGkFSTestChannels() {
        IGeckoAppSettings geckoAppSettings = getGeckoAppSettings();
        if (geckoAppSettings != null) {
            this.gkfsTestChannels = geckoAppSettings.LIZ();
        }
        if (this.gkfsTestChannels == null) {
            GeckoLogger.LIZ("getGkFSTestChannels: null");
        }
        return this.gkfsTestChannels;
    }

    public boolean getGkFSEnable() {
        IGeckoAppSettings geckoAppSettings = getGeckoAppSettings();
        if (geckoAppSettings != null) {
            this.gkfsEnable = geckoAppSettings.LJI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGkFSEnable: ");
        sb.append(this.gkfsEnable);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        return this.gkfsEnable;
    }

    public boolean getMixGkFSWithBytePatch() {
        IGeckoAppSettings geckoAppSettings = getGeckoAppSettings();
        if (geckoAppSettings != null) {
            this.mixGkFSWithBytePatch = geckoAppSettings.LJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mixGkFSWithBytePatch: ");
        sb.append(this.mixGkFSWithBytePatch);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        return this.mixGkFSWithBytePatch;
    }

    public boolean getRegisterBySPI() {
        IGeckoAppSettings geckoAppSettings = getGeckoAppSettings();
        if (geckoAppSettings != null) {
            this.registerBySPI = Boolean.valueOf(geckoAppSettings.LJII());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRegisterBySPI: ");
        sb.append(this.registerBySPI);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        return this.registerBySPI.booleanValue();
    }

    public void setAvailableStorage(int i) {
        this.availableStorage = i;
    }

    public void setCheckFileBrokenNew(boolean z) {
        this.checkFileBrokenNew = z;
    }

    public void setCleanChannels(Map<String, ArrayList<String>> map) {
        this.cleanChannels = map;
    }

    public void setCleanGroupMap(Map<String, String> map) {
        this.cleanGroupMap = map;
    }

    public void setForbidRequestWhiteList(Map<String, List<String>> map) {
        this.forbidRequestWhiteList = map;
    }

    public void setSensitiveStorageAvailable(int i) {
        this.sensitiveStorageAvailable = i;
    }

    public void setSettings(IGeckoAppSettings iGeckoAppSettings) {
        this.settings = iGeckoAppSettings;
    }

    public void setGkFSTestChannels(List<C1560500qbN> list) {
        if (list == null) {
            GeckoLogger.LIZ("setGkFSTestChannels: null");
        }
        this.gkfsTestChannels = list;
    }

    public void setGkFSEnable(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setGkFSEnable: ");
        sb.append(z);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        this.gkfsEnable = z;
    }

    public void setMixGkFSWithBytePatch(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMixGkFSWithBytePatch: ");
        sb.append(z);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        this.mixGkFSWithBytePatch = z;
    }

    public void setRegisterBySPI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRegisterBySPI: ");
        sb.append(z);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        this.registerBySPI = Boolean.valueOf(z);
    }

    public boolean isInForbidRequestWhiteList(String str, List<String> list) {
        List<String> list2;
        if (this.forbidRequestWhiteList == null || (list2 = this.forbidRequestWhiteList.get(str)) == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (list2.contains(it.next())) {
                return true;
            }
        }
        return false;
    }
}
