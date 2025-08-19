package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09O3;
import X.C0A2Z;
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
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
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
public final class AtmosphereEffectMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IAtmosphereEffectMessage>, IAtmosphereEffectMessage {
    public static final C09O3 Companion = new C09O3();
    public static final InterfaceC21248117ym<AtmosphereEffectMessage> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_actvity_information;
    public static final InterfaceC21252217zR meta_asset_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_scene;

    @SerializedName("action")
    public int _action;

    @SerializedName("actvity_information")
    public String _activityInformation;

    @SerializedName("asset_id")
    public long _assetId;

    @SerializedName("end_time")
    public long _endTime;

    @SerializedName("priority")
    public long _priority;

    @SerializedName(Scene.SCENE_SERVICE)
    public String _scene;
    public final transient FlexModelDelegate<IAtmosphereEffectMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage
    public int getAction() {
        return this._action;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage
    public String getActivityInformation() {
        return this._activityInformation;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage
    public long getAssetId() {
        return this._assetId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage
    public long getEndTime() {
        return this._endTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage
    public long getPriority() {
        return this._priority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage
    public String getScene() {
        return this._scene;
    }

    public final int get_action() {
        return this._action;
    }

    public final String get_activityInformation() {
        return this._activityInformation;
    }

    public final long get_assetId() {
        return this._assetId;
    }

    public final long get_endTime() {
        return this._endTime;
    }

    public final long get_priority() {
        return this._priority;
    }

    public final String get_scene() {
        return this._scene;
    }

    public final void set_action(int i) {
        this._action = i;
    }

    public final void set_activityInformation(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._activityInformation = value;
    }

    public final void set_assetId(long j) {
        this._assetId = j;
    }

    public final void set_endTime(long j) {
        this._endTime = j;
    }

    public final void set_priority(long j) {
        this._priority = j;
    }

    public final void set_scene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._scene = value;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAtmosphereEffectMessage> getDelegate() {
        return this.delegate;
    }

    public AtmosphereEffectMessage() {
        this.type = MessageType.ATMOSPHERE_EFFECT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAtmosphereEffectMessage.class, this);
        this._scene = "";
        this._activityInformation = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("asset_id", 2, c0a2z, null);
        meta_asset_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("priority", 4, c0a2z, null);
        meta_priority = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("action", 5, C260330A2a.LIZJ, null);
        meta_action = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(Scene.SCENE_SERVICE, 6, c260390A2g, null);
        meta_scene = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("end_time", 7, c0a2z, null);
        meta_end_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("actvity_information", 8, c260390A2g, null);
        meta_actvity_information = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1313));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AtmosphereEffectMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AtmosphereEffectMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(AtmosphereEffectMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAtmosphereEffectMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAtmosphereEffectMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AtmosphereEffectMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ATMOSPHERE_EFFECT_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAtmosphereEffectMessage.class, this);
        this._scene = "";
        this._activityInformation = "";
        getDelegate().getDataNode().initWith(reader, META);
    }
}
