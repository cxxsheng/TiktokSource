package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import X.C0MPM;
import X.C1748690vUu;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ShareCollectsContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("collects_count")
    public int collectsCount;

    @SerializedName("collects_name")
    public String collectsName = "";

    @SerializedName("collects_id")
    public Long collectsId = -1L;

    @SerializedName("author_uid")
    public String userId = "";

    @SerializedName("author_sec_uid")
    public String secUserId = "";

    @JvmStatic
    public static final ShareCollectsContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final int getCollectsCount() {
        return this.collectsCount;
    }

    public final Long getCollectsId() {
        return this.collectsId;
    }

    public final String getCollectsName() {
        return this.collectsName;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getUserId() {
        return this.userId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        long jLongValue;
        SharePackage sharePackageLIZ = C0MPM.LIZ("collection_folder");
        Bundle extras = sharePackageLIZ.getExtras();
        Long l = this.collectsId;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        extras.putLong("collects_folder_id", jLongValue);
        extras.putString(MiPushMessage.KEY_TITLE, this.collectsName);
        extras.putInt("collects_count", this.collectsCount);
        extras.putString("author_id", this.userId);
        extras.putString("sec_user_id", this.secUserId);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        int i;
        if (IMShareMsgHintV2OptExp.LIZ()) {
            i = R.string.__res_0x7f111322;
        } else {
            i = R.string.__res_0x7f111321;
        }
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            if (C1748690vUu.LIZ(this.collectsName)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0FEA.LIZ(i));
                sb.append(' ');
                sb.append(this.collectsName);
                return StringBuilderCache.release(sb);
            }
            return C0FEA.LIZ(i);
        }
        return C0FEA.LIZ(i);
    }

    public final void setCollectsCount(int i) {
        this.collectsCount = i;
    }

    public final void setCollectsId(Long l) {
        this.collectsId = l;
    }

    public final void setCollectsName(String str) {
        this.collectsName = str;
    }

    public final void setSecUserId(String str) {
        this.secUserId = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public static final class Companion {
        @JvmStatic
        public final ShareCollectsContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ShareCollectsContent shareCollectsContent = new ShareCollectsContent();
            Bundle extras = sharePackage.getExtras();
            shareCollectsContent.setCollectsId(Long.valueOf(extras.getLong("collects_folder_id")));
            shareCollectsContent.setCollectsName(extras.getString(MiPushMessage.KEY_TITLE));
            shareCollectsContent.setCollectsCount(extras.getInt("collects_count"));
            shareCollectsContent.setUserId(extras.getString("author_id"));
            shareCollectsContent.setSecUserId(extras.getString("sec_user_id"));
            return shareCollectsContent;
        }
    }
}
