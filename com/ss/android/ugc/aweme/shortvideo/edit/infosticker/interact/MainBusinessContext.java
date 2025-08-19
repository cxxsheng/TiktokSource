package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class MainBusinessContext implements Serializable {
    public InteractStickerTracksContext mInteractStickerContext;
    public ShareContext mShareContext;

    public InteractStickerTracksContext getInteractStickerContext() {
        return this.mInteractStickerContext;
    }

    public ShareContext getShareContext() {
        return this.mShareContext;
    }

    public String toBusinessData() {
        return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), this);
    }

    public void setInteractStickerContext(InteractStickerTracksContext interactStickerTracksContext) {
        this.mInteractStickerContext = interactStickerTracksContext;
    }

    public void setShareContext(ShareContext shareContext) {
        this.mShareContext = shareContext;
    }

    public static String getShareContext(MainBusinessContext mainBusinessContext) {
        if (mainBusinessContext != null && mainBusinessContext.getShareContext() != null) {
            return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), mainBusinessContext.getShareContext());
        }
        return null;
    }

    public static String getShareContext(String str) {
        MainBusinessContext mainBusinessContext;
        if (StringUtils.isEmpty(str) || (mainBusinessContext = (MainBusinessContext) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), str, MainBusinessContext.class)) == null || mainBusinessContext.getShareContext() == null) {
            return null;
        }
        return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), mainBusinessContext.getShareContext());
    }

    public static String updateSDKShareContextWhenSaveOrPost(boolean z, String str) {
        MainBusinessContext mainBusinessContext;
        if (!StringUtils.isEmpty(str) && (mainBusinessContext = (MainBusinessContext) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), str, MainBusinessContext.class)) != null && mainBusinessContext.getShareContext() != null) {
            if (z) {
                mainBusinessContext.getShareContext().mNeedShowDialog = false;
            }
            return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), mainBusinessContext);
        }
        return str;
    }
}
