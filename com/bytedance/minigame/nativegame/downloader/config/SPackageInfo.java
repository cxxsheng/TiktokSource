package com.bytedance.minigame.nativegame.downloader.config;

import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SPackageInfo {
    public List<SBundleInfo> bundles;
    public String min_sdk_version;
    public final long timeStamp = System.nanoTime();

    public final int getSubPkgTotalCount() {
        List<SBundleInfo> list = this.bundles;
        int i = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((SBundleInfo) it.next()).isAbiValid()) {
                    i++;
                }
            }
        }
        return i;
    }

    public final long getSubPkgTotalSize() {
        List<SBundleInfo> list = this.bundles;
        long size = 0;
        if (list != null) {
            for (SBundleInfo sBundleInfo : list) {
                if (sBundleInfo.isAbiValid()) {
                    size += sBundleInfo.getSize();
                }
            }
        }
        return size;
    }

    public final void bindGameVersion(GameEngineVersion gameEngineVersion, GameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        List<SBundleInfo> list = this.bundles;
        if (list != null) {
            for (SBundleInfo sBundleInfo : list) {
                sBundleInfo.bindGameEngineVersion(gameEngineVersion, gameInfo);
                boolean zIsCommonBundle = sBundleInfo.isCommonBundle();
                List<SFileInfo> unzip_files = sBundleInfo.getUnzip_files();
                if (unzip_files != null) {
                    for (SItemInfo sItemInfo : unzip_files) {
                        sItemInfo.setCommonFile(zIsCommonBundle);
                        sItemInfo.bindGameEngineVersion(gameEngineVersion, gameInfo);
                    }
                }
            }
        }
    }
}
