package com.tt.miniapp.trade;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MicroAppChooseCommentModel {

    @SerializedName("comment_user")
    public MicroAppChooseCommentUserModel commentUser;

    @SerializedName("text")
    public String text;

    public final MicroAppChooseCommentModel copy(MicroAppChooseCommentUserModel microAppChooseCommentUserModel, String str) {
        return new MicroAppChooseCommentModel(microAppChooseCommentUserModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MicroAppChooseCommentModel)) {
            return false;
        }
        MicroAppChooseCommentModel microAppChooseCommentModel = (MicroAppChooseCommentModel) obj;
        return Intrinsics.areEqual(this.commentUser, microAppChooseCommentModel.commentUser) && Intrinsics.areEqual(this.text, microAppChooseCommentModel.text);
    }

    public int hashCode() {
        MicroAppChooseCommentUserModel microAppChooseCommentUserModel = this.commentUser;
        int iHashCode = (microAppChooseCommentUserModel == null ? 0 : microAppChooseCommentUserModel.hashCode()) * 31;
        String str = this.text;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroAppChooseCommentModel(commentUser=");
        sb.append(this.commentUser);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MicroAppChooseCommentUserModel getCommentUser() {
        return this.commentUser;
    }

    public final String getText() {
        return this.text;
    }

    public MicroAppChooseCommentModel() {
        this(null, null);
    }

    public final void setCommentUser(MicroAppChooseCommentUserModel microAppChooseCommentUserModel) {
        this.commentUser = microAppChooseCommentUserModel;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public MicroAppChooseCommentModel(MicroAppChooseCommentUserModel microAppChooseCommentUserModel, String str) {
        this.commentUser = microAppChooseCommentUserModel;
        this.text = str;
    }
}
