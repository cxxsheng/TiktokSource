package com.ss.android.ugc.aweme.lvtheater;

import X.C09J1;
import android.text.TextUtils;
import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class LVTRecordBannerData implements BannerData, C09J1 {
    public int bannerItemSize;
    public EntItemStruct blockItem;
    public String logPbString;

    @Override // com.bytedance.dux.banner.BannerData
    public String getHolderKey() {
        return "_record";
    }

    @Override // X.C09J1
    public int getBannerItemSize() {
        return this.bannerItemSize;
    }

    @Override // X.C09J1
    public EntItemStruct getBlockItem() {
        return this.blockItem;
    }

    @Override // X.C09J1
    public String getLogPbString() {
        return this.logPbString;
    }

    public final Episode provideEpisode() {
        EntWebcastInfo webcastSpInfo = getBlockItem().getWebcastSpInfo();
        if (webcastSpInfo != null) {
            return webcastSpInfo.getReplayEpisode();
        }
        return null;
    }

    public final boolean isAvaliable() {
        EntWebcastInfo webcastSpInfo;
        if (getBlockItem().getWebcastSpInfo() == null || (webcastSpInfo = getBlockItem().getWebcastSpInfo()) == null || !webcastSpInfo.checkLiveReplayStatus()) {
            return false;
        }
        EntItemBaseInfo baseInfo = getBlockItem().getBaseInfo();
        String title = null;
        if (baseInfo == null || baseInfo.getCover() == null) {
            return false;
        }
        EntItemBaseInfo baseInfo2 = getBlockItem().getBaseInfo();
        if (baseInfo2 != null) {
            title = baseInfo2.getTitle();
        }
        if (TextUtils.isEmpty(title)) {
            return false;
        }
        return true;
    }

    public void setBannerItemSize(int i) {
        this.bannerItemSize = i;
    }

    public void setLogPbString(String str) {
        this.logPbString = str;
    }

    public void setBlockItem(EntItemStruct entItemStruct) {
        Intrinsics.checkNotNullParameter(entItemStruct, "<set-?>");
        this.blockItem = entItemStruct;
    }

    public LVTRecordBannerData(EntItemStruct blockItem, int i, String str) {
        Intrinsics.checkNotNullParameter(blockItem, "blockItem");
        this.blockItem = blockItem;
        this.bannerItemSize = i;
        this.logPbString = str;
    }
}
