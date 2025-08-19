package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import X.C0MPM;
import X.C1740710vI2;
import X.C1754270vdu;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HotspotCommentShareContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public String comment;

    @SerializedName("comment_content_type")
    public int commentContentType;

    @SerializedName("comment_id")
    public String commentId;

    @SerializedName("comment_secuid")
    public String commentSecUId;

    @SerializedName("comment_user_name")
    public String commentUserName;

    @SerializedName("hotspot_id")
    public String hotspotId;
    public transient boolean isCommentValid = true;

    @SerializedName("schema")
    public String schema;

    @JvmStatic
    public static final HotspotCommentShareContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final String getComment() {
        return this.comment;
    }

    public final int getCommentContentType() {
        return this.commentContentType;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getCommentSecUId() {
        return this.commentSecUId;
    }

    public final String getCommentUserName() {
        return this.commentUserName;
    }

    public final String getHotspotId() {
        return this.hotspotId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean isCommentValid() {
        return this.isCommentValid;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("text");
        sharePackageLIZ.getExtras().putString("share_text", getCommentText());
        return sharePackageLIZ;
    }

    public final String getCommentText() {
        String strLIZ;
        if (this.isCommentValid) {
            int i = this.commentContentType;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getAwemeComment().LIZIZ();
            if (i == 2) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f11427e);
            } else {
                platformAbility.getAwemeComment().LJJIIJZLJL();
                if (i == 3) {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f11427d);
                } else {
                    platformAbility.getAwemeComment().LJIJJLI();
                    if (i == 4) {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f11427f);
                    } else {
                        strLIZ = "";
                    }
                }
            }
            if (TextUtils.isEmpty(this.comment) && TextUtils.isEmpty(strLIZ)) {
                return C0FEA.LIZ(R.string.__res_0x7f113d38);
            }
            if (TextUtils.isEmpty(this.comment)) {
                return strLIZ;
            }
            if (TextUtils.isEmpty(strLIZ)) {
                String str = this.comment;
                Intrinsics.checkNotNull(str);
                return str;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.comment);
            sb.append(strLIZ);
            return StringBuilderCache.release(sb);
        }
        return C0FEA.LIZ(R.string.__res_0x7f113d38);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            String str = this.comment;
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144c1));
                sb.append(' ');
                sb.append(this.comment);
                return StringBuilderCache.release(sb);
            }
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144c1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144c1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144c0);
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setCommentContentType(int i) {
        this.commentContentType = i;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setCommentSecUId(String str) {
        this.commentSecUId = str;
    }

    public final void setCommentUserName(String str) {
        this.commentUserName = str;
    }

    public final void setCommentValid(boolean z) {
        this.isCommentValid = z;
    }

    public final void setHotspotId(String str) {
        this.hotspotId = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final String getShareCommentStr(Message message) {
        if (message != null && (!C1754270vdu.LIZIZ().LJLL(message) || !CommonExtKt.LJIL(message) || !this.isCommentValid)) {
            return C0FEA.LIZ(R.string.__res_0x7f113d38);
        }
        return getCommentText();
    }

    public static final class Companion {
        @JvmStatic
        public final HotspotCommentShareContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            HotspotCommentShareContent hotspotCommentShareContent = new HotspotCommentShareContent();
            Bundle extras = sharePackage.getExtras();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getAwemeComment().LJIJI();
            hotspotCommentShareContent.setComment(extras.getString("comment_text"));
            Bundle extras2 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIJ();
            hotspotCommentShareContent.setCommentId(extras2.getString("comment_id"));
            Bundle extras3 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIIL();
            hotspotCommentShareContent.setHotspotId(extras3.getString("comment_group_id"));
            Bundle extras4 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIJJ();
            hotspotCommentShareContent.setCommentSecUId(extras4.getString("comment_sec_id"));
            Bundle extras5 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIILL();
            hotspotCommentShareContent.setCommentUserName(extras5.getString("comment_user_name"));
            Bundle extras6 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIIIZ();
            hotspotCommentShareContent.setCommentContentType(extras6.getInt("comment_content_type"));
            Bundle extras7 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LIZ();
            hotspotCommentShareContent.setSchema(extras7.getString("comment_schema"));
            hotspotCommentShareContent.type = 12000;
            return hotspotCommentShareContent;
        }
    }
}
