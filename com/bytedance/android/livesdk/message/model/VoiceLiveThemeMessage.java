package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class VoiceLiveThemeMessage extends BaseLiveMessage implements FlexModel.Delegated<IVoiceLiveThemeMessage>, IVoiceLiveThemeMessage {

    @SerializedName("bg_type")
    public int bgType;
    public transient FlexModelDelegate<IVoiceLiveThemeMessage> modelDefaultDelegate = new FlexModelDelegate<>(IVoiceLiveThemeMessage.class, this);

    @SerializedName("ReviewPass")
    public int reviewPassed;

    @SerializedName("show_text")
    public String toastText;

    @SerializedName("bg_list")
    public VoiceLiveTheme voiceLiveTheme;

    @Override // com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage
    public final /* synthetic */ boolean isReviewPassed() {
        return IVoiceLiveThemeMessage.CC.$default$isReviewPassed(this);
    }

    @Override // com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage
    public int getBgType() {
        return this.bgType;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IVoiceLiveThemeMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage
    public int getReviewPassed() {
        return this.reviewPassed;
    }

    @Override // com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage
    public String getToastText() {
        return this.toastText;
    }

    @Override // com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage
    public IVoiceLiveTheme getVoiceLiveTheme() {
        return this.voiceLiveTheme;
    }

    public VoiceLiveThemeMessage() {
        this.type = MessageType.VOICE_LIVE_THEME_MESSAGE;
    }

    @Override // com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage
    public void setBgType(int i) {
        this.bgType = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVoiceLiveThemeMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVoiceLiveThemeMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
