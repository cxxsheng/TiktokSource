package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2449209bz;
import X.C2499509k6;
import X.C2524909oC;
import X.C2565609ul;
import X.C2565809un;
import X.C2565909uo;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KtvChorusActionMessage extends BaseLiveMessage implements IKtvChorusActionMessage, FlexModel.Delegated<IKtvChorusActionMessage> {
    public static final C2565809un Companion = new C2565809un();
    public static final InterfaceC21248117ym<KtvChorusActionMessage> META;
    public static final InterfaceC21252217zR meta_cdn_start_content;
    public static final InterfaceC21252217zR meta_cdn_stop_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_concert_song_pause_content;
    public static final InterfaceC21252217zR meta_finish_content;
    public static final InterfaceC21252217zR meta_gift_sent_content;
    public static final InterfaceC21252217zR meta_init_content;
    public static final InterfaceC21252217zR meta_stage_update_content;
    public static final InterfaceC21252217zR meta_trigger_report_content;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_volume_changed_content;

    @SerializedName("concert_song_pause_content")
    public C2449209bz _concertSongPauseContent;

    @SerializedName("finish_content")
    public C2565609ul _finishContent;

    @SerializedName("gift_sent_content")
    public C2565909uo _giftSentContent;

    @SerializedName("init_content")
    public ChorusInitContent _initContent;

    @SerializedName("type")
    public Integer _msgType;

    @SerializedName("stage_update_content")
    public ChorusStageContent _stageUpdateContent;

    @SerializedName("cdn_start_content")
    public ChorusFollowCDNStartContent _startContent;

    @SerializedName("cdn_stop_content")
    public C2499509k6 _stopContent;

    @SerializedName("trigger_report_content")
    public C2524909oC _triggerReportContent;

    @SerializedName("volume_changed_content")
    public ChorusVolumeChangedContent _volumeChangedContent;
    public final transient FlexModelDelegate<IKtvChorusActionMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public C2449209bz getConcertSongPauseContent() {
        return this._concertSongPauseContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public C2565609ul getFinishContent() {
        return this._finishContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public C2565909uo getGiftSentContent() {
        return this._giftSentContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public ChorusInitContent getInitContent() {
        return this._initContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public Integer getMsgType() {
        return this._msgType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public ChorusStageContent getStageUpdateContent() {
        return this._stageUpdateContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public ChorusFollowCDNStartContent getStartContent() {
        return this._startContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public C2499509k6 getStopContent() {
        return this._stopContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public C2524909oC getTriggerReportContent() {
        return this._triggerReportContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public ChorusVolumeChangedContent getVolumeChangedContent() {
        return this._volumeChangedContent;
    }

    public final C2449209bz get_concertSongPauseContent() {
        return this._concertSongPauseContent;
    }

    public final C2565609ul get_finishContent() {
        return this._finishContent;
    }

    public final C2565909uo get_giftSentContent() {
        return this._giftSentContent;
    }

    public final ChorusInitContent get_initContent() {
        return this._initContent;
    }

    public final Integer get_msgType() {
        return this._msgType;
    }

    public final ChorusStageContent get_stageUpdateContent() {
        return this._stageUpdateContent;
    }

    public final ChorusFollowCDNStartContent get_startContent() {
        return this._startContent;
    }

    public final C2499509k6 get_stopContent() {
        return this._stopContent;
    }

    public final C2524909oC get_triggerReportContent() {
        return this._triggerReportContent;
    }

    public final ChorusVolumeChangedContent get_volumeChangedContent() {
        return this._volumeChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public void setConcertSongPauseContent(C2449209bz c2449209bz) {
        this._concertSongPauseContent = c2449209bz;
    }

    public void setFinishContent(C2565609ul c2565609ul) {
        this._finishContent = c2565609ul;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public void setInitContent(ChorusInitContent chorusInitContent) {
        this._initContent = chorusInitContent;
    }

    public void setMsgType(Integer num) {
        this._msgType = num;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public void setStageUpdateContent(ChorusStageContent chorusStageContent) {
        this._stageUpdateContent = chorusStageContent;
    }

    public void setStartContent(ChorusFollowCDNStartContent chorusFollowCDNStartContent) {
        this._startContent = chorusFollowCDNStartContent;
    }

    public void setStopContent(C2499509k6 c2499509k6) {
        this._stopContent = c2499509k6;
    }

    public void setTriggerReportContent(C2524909oC c2524909oC) {
        this._triggerReportContent = c2524909oC;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage
    public void setVolumeChangedContent(ChorusVolumeChangedContent chorusVolumeChangedContent) {
        this._volumeChangedContent = chorusVolumeChangedContent;
    }

    public final void set_concertSongPauseContent(C2449209bz c2449209bz) {
        this._concertSongPauseContent = c2449209bz;
    }

    public final void set_finishContent(C2565609ul c2565609ul) {
        this._finishContent = c2565609ul;
    }

    public final void set_giftSentContent(C2565909uo c2565909uo) {
        this._giftSentContent = c2565909uo;
    }

    public final void set_initContent(ChorusInitContent chorusInitContent) {
        this._initContent = chorusInitContent;
    }

    public final void set_msgType(Integer num) {
        this._msgType = num;
    }

    public final void set_stageUpdateContent(ChorusStageContent chorusStageContent) {
        this._stageUpdateContent = chorusStageContent;
    }

    public final void set_startContent(ChorusFollowCDNStartContent chorusFollowCDNStartContent) {
        this._startContent = chorusFollowCDNStartContent;
    }

    public final void set_stopContent(C2499509k6 c2499509k6) {
        this._stopContent = c2499509k6;
    }

    public final void set_triggerReportContent(C2524909oC c2524909oC) {
        this._triggerReportContent = c2524909oC;
    }

    public final void set_volumeChangedContent(ChorusVolumeChangedContent chorusVolumeChangedContent) {
        this._volumeChangedContent = chorusVolumeChangedContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvChorusActionMessage> getDelegate() {
        return this.delegate;
    }

    public KtvChorusActionMessage() {
        this.type = MessageType.KTV_CHORUS_ACTION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvChorusActionMessage.class, this);
        this._msgType = 0;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("type", 2, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gift_sent_content", 101, new C21247617yh("webcast.im.ChorusGiftSentContent"), AFLambdaS301S0000000_5.get$arr$(1606));
        meta_gift_sent_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("volume_changed_content", 102, new C21247617yh("webcast.im.ChorusVolumeChangedContent"), AFLambdaS301S0000000_5.get$arr$(1610));
        meta_volume_changed_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("stage_update_content", 103, new C21247617yh("webcast.im.ChorusStageContent"), AFLambdaS301S0000000_5.get$arr$(1608));
        meta_stage_update_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("init_content", 106, new C21247617yh("webcast.im.ChorusInitContent"), AFLambdaS301S0000000_5.get$arr$(1607));
        meta_init_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cdn_start_content", 104, new C21247617yh("webcast.im.ChorusFollowCDNStartContent"), AFLambdaS301S0000000_5.get$arr$(1601));
        meta_cdn_start_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("cdn_stop_content", 105, new C21247617yh("webcast.im.ChorusFollowCDNStopContent"), AFLambdaS301S0000000_5.get$arr$(1602));
        meta_cdn_stop_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("finish_content", 107, new C21247617yh("webcast.im.ChorusFinishContent"), AFLambdaS301S0000000_5.get$arr$(1605));
        meta_finish_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("trigger_report_content", 108, new C21247617yh("webcast.im.ChorusTriggerReportContent"), AFLambdaS301S0000000_5.get$arr$(1609));
        meta_trigger_report_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("concert_song_pause_content", 109, new C21247617yh("webcast.im.ConcertSongPauseContent"), AFLambdaS301S0000000_5.get$arr$(1604));
        meta_concert_song_pause_content = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1603));
        meta_common = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk11, c21247917yk9, c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk10, c21247917yk, c21247917yk4, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvChorusActionMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvChorusActionMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(KtvChorusActionMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvChorusActionMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IKtvChorusActionMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvChorusActionMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvChorusActionMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.KTV_CHORUS_ACTION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvChorusActionMessage.class, this);
        this._msgType = 0;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
