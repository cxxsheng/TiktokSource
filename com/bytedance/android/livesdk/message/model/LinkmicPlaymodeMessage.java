package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2408209Oz;
import X.C2461009dt;
import X.C2531109pC;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicPlaymodeMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicPlaymodeMessage extends BaseLiveMessage implements ILinkmicPlaymodeMessage, FlexModel.Delegated<ILinkmicPlaymodeMessage> {
    public static final C2408209Oz Companion = new C2408209Oz();
    public static final InterfaceC21248117ym<LinkmicPlaymodeMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_interact_acting_message;
    public static final InterfaceC21252217zR meta_linkmic_chest_game_status_list;
    public static final InterfaceC21252217zR meta_linkmic_starwish_info;
    public static final InterfaceC21252217zR meta_linkmic_subtitle_status;

    @SerializedName("interact_acting_message")
    public C2531109pC _interactActingMessage;

    @SerializedName("linkmic_chest_game_status_list")
    public List<C2461009dt> _linkmicChestGameStatusList;

    @SerializedName("linkmic_starwish_info")
    public LinkmicStarWishWrdsMessage _linkmicStarWishInfo;

    @SerializedName("linkmic_subtitle_status")
    public LinkmicSubtitleSettingStatus _linkmicSubtitleSettingStatus;
    public final transient FlexModelDelegate<ILinkmicPlaymodeMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage
    public C2531109pC getInteractActingMessage() {
        return this._interactActingMessage;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage
    public List<C2461009dt> getLinkmicChestGameStatusList() {
        return this._linkmicChestGameStatusList;
    }

    public final LinkmicStarWishWrdsMessage getLinkmicStarWishInfo() {
        return this._linkmicStarWishInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage
    public LinkmicSubtitleSettingStatus getLinkmicSubtitleSettingStatus() {
        return this._linkmicSubtitleSettingStatus;
    }

    public final C2531109pC get_interactActingMessage() {
        return this._interactActingMessage;
    }

    public final List<C2461009dt> get_linkmicChestGameStatusList() {
        return this._linkmicChestGameStatusList;
    }

    public final LinkmicStarWishWrdsMessage get_linkmicStarWishInfo() {
        return this._linkmicStarWishInfo;
    }

    public final LinkmicSubtitleSettingStatus get_linkmicSubtitleSettingStatus() {
        return this._linkmicSubtitleSettingStatus;
    }

    public void setInteractActingMessage(C2531109pC c2531109pC) {
        this._interactActingMessage = c2531109pC;
    }

    public void setLinkmicChestGameStatusList(List<C2461009dt> list) {
        this._linkmicChestGameStatusList = list;
    }

    public final void setLinkmicStarWishInfo(LinkmicStarWishWrdsMessage linkmicStarWishWrdsMessage) {
        this._linkmicStarWishInfo = linkmicStarWishWrdsMessage;
    }

    public void setLinkmicSubtitleSettingStatus(LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus) {
        this._linkmicSubtitleSettingStatus = linkmicSubtitleSettingStatus;
    }

    public final void set_interactActingMessage(C2531109pC c2531109pC) {
        this._interactActingMessage = c2531109pC;
    }

    public final void set_linkmicChestGameStatusList(List<C2461009dt> list) {
        this._linkmicChestGameStatusList = list;
    }

    public final void set_linkmicStarWishInfo(LinkmicStarWishWrdsMessage linkmicStarWishWrdsMessage) {
        this._linkmicStarWishInfo = linkmicStarWishWrdsMessage;
    }

    public final void set_linkmicSubtitleSettingStatus(LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus) {
        this._linkmicSubtitleSettingStatus = linkmicSubtitleSettingStatus;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicPlaymodeMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage
    public long getMessageIdFlex() {
        return getMessageId();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage
    public String getWrdsSubKeyFlex() {
        return getWRDSSubKey();
    }

    public LinkmicPlaymodeMessage() {
        this.type = MessageType.LINK_MIC_PLAYMODE;
        this.delegate = new FlexModelDelegate<>(ILinkmicPlaymodeMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("linkmic_subtitle_status", 2, new C21247617yh("webcast.data.LinkmicSubtitleStatus"), AFLambdaS301S0000000_5.get$arr$(1913));
        meta_linkmic_subtitle_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("interact_acting_message", 5, new C21247617yh("webcast.im.InteractActingMessage"), AFLambdaS301S0000000_5.get$arr$(1910));
        meta_interact_acting_message = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linkmic_starwish_info", 3, new C21247617yh("webcast.im.LinkmicStarWishWrdsMessage"), AFLambdaS301S0000000_5.get$arr$(1912));
        meta_linkmic_starwish_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linkmic_chest_game_status_list", 4, new C1607280rop(new C21247617yh("webcast.im.LinkmicChestGameStatus")), AFLambdaS301S0000000_5.get$arr$(1911));
        meta_linkmic_chest_game_status_list = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(EnterInfiniBlockUtil.ENTER_INFINI_CHECK));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicPlaymodeMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicPlaymodeMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkmicPlaymodeMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicPlaymodeMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicPlaymodeMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicPlaymodeMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_PLAYMODE;
        this.delegate = new FlexModelDelegate<>(ILinkmicPlaymodeMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
        if (this._linkmicChestGameStatusList == null) {
            this._linkmicChestGameStatusList = new ArrayList();
        }
    }
}
