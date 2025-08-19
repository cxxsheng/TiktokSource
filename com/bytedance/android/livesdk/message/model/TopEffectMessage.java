package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09PS;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo;
import com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class TopEffectMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ITopEffectMessage>, ITopEffectMessage {
    public static final C09PS Companion = new C09PS();
    public static final InterfaceC21248117ym<TopEffectMessage> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_asset_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_fade_in_duration;
    public static final InterfaceC21252217zR meta_fade_out_duration;
    public static final InterfaceC21252217zR meta_images;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_texts;

    @SerializedName("action")
    public int _action;

    @SerializedName("asset_id")
    public long _assetId;

    @SerializedName("end_time")
    public long _endTime;

    @SerializedName("fade_in_duration")
    public long _fadeInDuration;

    @SerializedName("fade_out_duration")
    public long _fadeOutDuration;

    @SerializedName("images")
    public List<? extends IEffectUtilImageInfo> _images;

    @SerializedName("priority")
    public long _priority;

    @SerializedName(Scene.SCENE_SERVICE)
    public String _scene;

    @SerializedName("texts")
    public List<? extends IEffectUtilTextInfo> _text;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public ITopEffectExtra _topEffectExtra;
    public final transient FlexModelDelegate<ITopEffectMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public int getAction() {
        return this._action;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public long getAssetId() {
        return this._assetId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public long getEndTime() {
        return this._endTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public long getFadeInDuration() {
        return this._fadeInDuration;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public long getFadeOutDuration() {
        return this._fadeOutDuration;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public List<IEffectUtilImageInfo> getImages() {
        return this._images;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public long getPriority() {
        return this._priority;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public String getScene() {
        return this._scene;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public List<IEffectUtilTextInfo> getText() {
        return this._text;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITopEffectMessage
    public ITopEffectExtra getTopEffectExtra() {
        return this._topEffectExtra;
    }

    public final int get_action() {
        return this._action;
    }

    public final long get_assetId() {
        return this._assetId;
    }

    public final long get_endTime() {
        return this._endTime;
    }

    public final long get_fadeInDuration() {
        return this._fadeInDuration;
    }

    public final long get_fadeOutDuration() {
        return this._fadeOutDuration;
    }

    public final List<IEffectUtilImageInfo> get_images() {
        return this._images;
    }

    public final long get_priority() {
        return this._priority;
    }

    public final String get_scene() {
        return this._scene;
    }

    public final List<IEffectUtilTextInfo> get_text() {
        return this._text;
    }

    public final ITopEffectExtra get_topEffectExtra() {
        return this._topEffectExtra;
    }

    public final void set_action(int i) {
        this._action = i;
    }

    public final void set_assetId(long j) {
        this._assetId = j;
    }

    public final void set_endTime(long j) {
        this._endTime = j;
    }

    public final void set_fadeInDuration(long j) {
        this._fadeInDuration = j;
    }

    public final void set_fadeOutDuration(long j) {
        this._fadeOutDuration = j;
    }

    public final void set_images(List<? extends IEffectUtilImageInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._images = value;
    }

    public final void set_priority(long j) {
        this._priority = j;
    }

    public final void set_scene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._scene = value;
    }

    public final void set_text(List<? extends IEffectUtilTextInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._text = value;
    }

    public final void set_topEffectExtra(ITopEffectExtra iTopEffectExtra) {
        this._topEffectExtra = iTopEffectExtra;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ITopEffectMessage> getDelegate() {
        return this.delegate;
    }

    public TopEffectMessage() {
        this.type = MessageType.TOP_EFFECT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ITopEffectMessage.class, this);
        this._scene = "";
        this._images = new ArrayList();
        this._text = new ArrayList();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("asset_id", 2, c0a2z, null);
        meta_asset_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("priority", 3, c0a2z, null);
        meta_priority = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("action", 4, C260330A2a.LIZJ, null);
        meta_action = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(Scene.SCENE_SERVICE, 5, C260390A2g.LIZJ, null);
        meta_scene = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("end_time", 6, c0a2z, null);
        meta_end_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("fade_in_duration", 7, c0a2z, null);
        meta_fade_in_duration = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("fade_out_duration", 8, c0a2z, null);
        meta_fade_out_duration = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("images", 10, new C1607280rop(new C21247617yh("webcast.im.EffectUtilImageInfo")), AFLambdaS301S0000000_5.get$arr$(2254));
        meta_images = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("texts", 20, new C1607280rop(new C21247617yh("webcast.im.EffectUtilTextInfo")), AFLambdaS301S0000000_5.get$arr$(2255));
        meta_texts = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk(MiPushMessage.KEY_EXTRA, 21, new C21247617yh("webcast.im.TopEffectMessage.Extra"), AFLambdaS301S0000000_5.get$arr$(2253));
        meta_extra = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2252));
        meta_common = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk9, c21247917yk11, c21247917yk10, c21247917yk5, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk7, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TopEffectMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TopEffectMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(TopEffectMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITopEffectMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITopEffectMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopEffectMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.TOP_EFFECT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ITopEffectMessage.class, this);
        this._scene = "";
        this._images = new ArrayList();
        this._text = new ArrayList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
