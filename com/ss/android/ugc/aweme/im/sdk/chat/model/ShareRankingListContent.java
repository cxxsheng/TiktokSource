package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* loaded from: classes6.dex */
public class ShareRankingListContent extends BaseContent {
    public static String awemeMsgHint = "";

    @SerializedName("update_time")
    public String lastUpdateTime;

    public String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        return awemeMsgHint;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("ranking");
        sharePackageLIZ.getExtras().putInt("aweme_type", getType());
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (contextLIZJ != null) {
            int type = getType();
            if (type != 2301) {
                switch (type) {
                    case 1801:
                        if (IMShareMsgHintV2OptExp.LIZ()) {
                            awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f11497b);
                            break;
                        } else {
                            awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f11497a);
                            break;
                        }
                    case 1802:
                        if (IMShareMsgHintV2OptExp.LIZ()) {
                            awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f11497f);
                            break;
                        } else {
                            awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f11497e);
                            break;
                        }
                    case 1803:
                        if (IMShareMsgHintV2OptExp.LIZ()) {
                            awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f114972);
                            break;
                        } else {
                            awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f114971);
                            break;
                        }
                }
                return;
            }
            if (IMShareMsgHintV2OptExp.LIZ()) {
                awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f114970);
            } else {
                awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f11496f);
            }
        }
    }

    public void setLastUpdateTime(String str) {
        this.lastUpdateTime = str;
    }

    public static ShareRankingListContent fromSharePackage(SharePackage sharePackage) {
        ShareRankingListContent shareRankingListContent = new ShareRankingListContent();
        shareRankingListContent.lastUpdateTime = sharePackage.getExtras().getString("update_time");
        shareRankingListContent.type = sharePackage.getExtras().getInt("aweme_type");
        return shareRankingListContent;
    }
}
