package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.data.ShareItemStyle;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@ProtoMessage("webcast.im.ItemShareMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ItemShareMessage extends BaseLiveMessage implements FlexModel.Delegated<IItemShareMessage>, IItemShareMessage {
    public final transient FlexModelDelegate<IItemShareMessage> delegate = new FlexModelDelegate<>(IItemShareMessage.class, this);

    @SerializedName("item_style")
    public ShareItemStyle itemStyle;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("share_text")
    public Text shareText;

    @SerializedName("tracking_params")
    public Map<String, String> trackingParams;

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ Map getBuriedPoint() {
        return IChatMessage.CC.$default$getBuriedPoint(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public PublicAreaCommon getCommonArea() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinCommenterId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ long getPinMessageShowArea() {
        return IChatMessage.CC.$default$getPinMessageShowArea(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ IBaseUser getPinUser() {
        return getChatUserInfo();
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public IText getRichText() {
        return null;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IItemShareMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public ShareItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public PublicAreaCommon getPublicAreaCommon() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public IText getShareText() {
        return this.shareText;
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public Map<String, String> getTrackingParams() {
        return this.trackingParams;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinBaseMessageId() {
        return getMessageId();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return getChatUserInfo();
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public boolean canPin() {
        PublicAreaCommon publicAreaCommon = this.publicAreaCommon;
        if (publicAreaCommon != null && publicAreaCommon.canPin()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public String getChatContent() {
        ShareItemStyle shareItemStyle = this.itemStyle;
        if (shareItemStyle != null) {
            return shareItemStyle.name;
        }
        return "";
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public ItemShareMessage() {
        this.type = MessageType.ITEM_SHARE_MESSAGE;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public User getChatUserInfo() {
        List<ITextPiece> pieces;
        Object next;
        ITextPieceUser userValue;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Text text = this.shareText;
        IBaseUser user = null;
        if (text != null && (pieces = text.getPieces()) != null) {
            Iterator<T> it = pieces.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ITextPiece) next).getType() == PieceType.USER.getPieceType()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ITextPiece iTextPiece = (ITextPiece) next;
            if (iTextPiece != null && (userValue = iTextPiece.getUserValue()) != null) {
                user = userValue.getUser();
            }
        }
        return (User) user;
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public void setItemStyle(ShareItemStyle shareItemStyle) {
        this.itemStyle = shareItemStyle;
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public void setTrackingParams(Map<String, String> map) {
        this.trackingParams = map;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IItemShareMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IItemShareMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public void setPublicAreaCommon(IPublicAreaCommon iPublicAreaCommon) {
        this.publicAreaCommon = (PublicAreaCommon) ModelUtilsKt.LIZ(PublicAreaCommon.class, iPublicAreaCommon);
    }

    @Override // com.bytedance.android.live.base.model.message.IItemShareMessage
    public void setShareText(IText iText) {
        this.shareText = (Text) ModelUtilsKt.LIZ(Text.class, iText);
    }
}
