package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import X.C580520Mj1;
import com.bytedance.im.core.exp.ImCopyShareMergeABManager;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeContent extends BaseContent {

    @SerializedName("inline_content")
    public List<MergeMsgInfo> inlineContent;

    @SerializedName("new_mr_share_version")
    public int newMrShareVersion;

    @SerializedName("origin_conv_id")
    public long originConvId;

    @SerializedName("skey")
    public String sKey;

    @SerializedName("upload_key_list")
    public List<UploadKey> uploadKeyList;

    @SerializedName("msg_ids")
    public List<ShareMergeItem> msgids = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("list_content")
    public List<ShareMergeCoverItem> coverItem = CollectionsKt__CollectionsKt.emptyList();

    public final List<ShareMergeCoverItem> getCoverItem() {
        return this.coverItem;
    }

    public final List<MergeMsgInfo> getInlineContent() {
        return this.inlineContent;
    }

    public final List<ShareMergeItem> getMsgids() {
        return this.msgids;
    }

    public final int getNewMrShareVersion() {
        return this.newMrShareVersion;
    }

    public final long getOriginConvId() {
        return this.originConvId;
    }

    public final String getSKey() {
        return this.sKey;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<UploadKey> getUploadKeyList() {
        return this.uploadKeyList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        return C0MPM.LIZ("share_merge");
    }

    public final boolean isCopy() {
        int i = this.newMrShareVersion;
        ImCopyShareMergeABManager.ShareMergeRefactorConfig shareMergeRefactorConfig = C580520Mj1.LIZ;
        if (i >= C580520Mj1.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean isCopyReady() {
        int i = this.newMrShareVersion;
        ImCopyShareMergeABManager.ShareMergeRefactorConfig shareMergeRefactorConfig = C580520Mj1.LIZ;
        if (i >= C580520Mj1.LIZJ) {
            if (this.inlineContent != null || this.uploadKeyList != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZ()) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a40);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a3f);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final void setInlineContent(List<MergeMsgInfo> list) {
        this.inlineContent = list;
    }

    public final void setNewMrShareVersion(int i) {
        this.newMrShareVersion = i;
    }

    public final void setOriginConvId(long j) {
        this.originConvId = j;
    }

    public final void setSKey(String str) {
        this.sKey = str;
    }

    public final void setUploadKeyList(List<UploadKey> list) {
        this.uploadKeyList = list;
    }

    public final void setCoverItem(List<ShareMergeCoverItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.coverItem = list;
    }

    public final void setMsgids(List<ShareMergeItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.msgids = list;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i != 0) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a40);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a3f);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void injectForwardExt(SharePackage sharePackage, Message currentMsg) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        if (isCopyReady() && (str = currentMsg.getExt().get("a:mr_share_send_id")) != null) {
            FragmentBundleDataDelegateKt.put(sharePackage.getExtras(), "a:mr_share_send_id", str);
        }
    }
}
