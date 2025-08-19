package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C559630LqQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* loaded from: classes6.dex */
public final class GroupAnnouncementContent extends BaseContent {

    @SerializedName("upgraded_notice_content")
    public String upgradedContent;

    @SerializedName("notice_title")
    public String title = "";

    @SerializedName("notice_content")
    public String announcement = "";

    public final String getAnnouncement() {
        return this.announcement;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpgradedContent() {
        return this.upgradedContent;
    }

    public final CommonLinkCardContent getLinkContent() {
        if (!TextUtils.isEmpty(this.upgradedContent)) {
            try {
                return (CommonLinkCardContent) GsonUtil.LJ(CommonLinkCardContent.class, this.upgradedContent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.mo.gro80", "glincon2", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str;
        String str2;
        if (getLinkContent() != null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_ANNOUNCE_HINT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push_detail:");
            CommonLinkCardContent linkContent = getLinkContent();
            if (linkContent != null) {
                str = linkContent.pushDetail;
            } else {
                str = null;
            }
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            CommonLinkCardContent linkContent2 = getLinkContent();
            if (linkContent2 == null || (str2 = linkContent2.pushDetail) == null) {
                return "";
            }
            return str2;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_ANNOUNCE_HINT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("announcement:");
        sb2.append(this.announcement);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        String str3 = this.announcement;
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    public final void setAnnouncement(String str) {
        this.announcement = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUpgradedContent(String str) {
        this.upgradedContent = str;
    }
}
