package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TextPieceUser extends FlexModelBase<ITextPieceUser> implements ITextPieceUser {

    @SerializedName("left_additional_content")
    public String leftAdditionalContent;

    @SerializedName("right_additional_content")
    public String rightAdditionalContent;

    @SerializedName("self_show_real_name")
    public boolean selfShowRealName;

    @SerializedName("user")
    public IBaseUser user;

    @SerializedName("with_colon")
    public boolean withColon;

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public String getLeftAdditionalContent() {
        return this.leftAdditionalContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public String getPostfixString() {
        return this.rightAdditionalContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public String getPrefixString() {
        return this.leftAdditionalContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public String getRightAdditionalContent() {
        return this.rightAdditionalContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public boolean getSelfShowRealName() {
        return this.selfShowRealName;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public IBaseUser getUser() {
        return this.user;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public boolean getWithColon() {
        return this.withColon;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public boolean isWithColon() {
        return this.withColon;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public boolean selfShowRealName() {
        return this.selfShowRealName;
    }

    public TextPieceUser() {
        super(ITextPieceUser.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPieceUser{user=");
        sb.append(this.user);
        sb.append(", withColon=");
        sb.append(this.withColon);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public void setWithColon(boolean z) {
        this.withColon = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceUser
    public void setUser(IBaseUser iBaseUser) {
        this.user = (IBaseUser) ModelUtilsKt.LIZ(IBaseUser.class, iBaseUser);
    }
}
