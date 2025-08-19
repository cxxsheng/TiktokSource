package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0AAO;
import X.C0AAP;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.KTVComponentMediaInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkmicMediaInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkmicMediaInfoForEnterRoom;
import com.bytedance.android.live.liveinteract.plantform.model.LinkmicStreamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.PersonalKaraokeMediaInfo;
import com.bytedance.android.live.liveinteract.plantform.model.UpdateMediaInfoNotify;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicMediaParam extends FlexModelBase<ILinkmicMediaParam> implements ILinkmicMediaParam, InterfaceC2508409lX, C07WH {
    public static final C0AAP Companion = new Object() { // from class: X.0AAP
    };
    public static final InterfaceC21248117ym<LinkmicMediaParam> META;
    public static final int TYPE_LINKMIC_MEDIA_CHANGE;
    public static final int TYPE_LINKMIC_MEDIA_ENTER_ROOM;
    public static final int TYPE_LINKMIC_MEDIA_KTV_COMPONENT;
    public static final int TYPE_LINKMIC_MEDIA_UNKNOWN = 0;
    public static final int TYPE_LINKMIC_MEDIA_UPDATE_PARAM_NOTIFY;
    public static final int TYPE_LINKMIC_STREAM_INFO;
    public static final InterfaceC21252217zR meta_ktv_component_media_info;
    public static final InterfaceC21252217zR meta_linkmic_media_info;
    public static final InterfaceC21252217zR meta_linkmic_media_type;
    public static final InterfaceC21252217zR meta_linkmic_stream_info;
    public static final InterfaceC21252217zR meta_media_info_for_enter_room;
    public static final InterfaceC21252217zR meta_personal_karaoke_info;
    public static final InterfaceC21252217zR meta_update_media_info_notify;

    @SerializedName("ktv_component_media_info")
    public KTVComponentMediaInfo ktvComponentMediaInfo;
    public NullableCachedModelProperty<KTVComponentMediaInfo> ktvComponentMediaInfoDelegate;

    @SerializedName("media_info_for_enter_room")
    public LinkmicMediaInfoForEnterRoom linkMediaInfoForEnterRoom;
    public NullableCachedModelProperty<LinkmicMediaInfoForEnterRoom> linkMediaInfoForEnterRoomDelegate;

    @SerializedName("linkmic_media_info")
    public LinkmicMediaInfo linkmicMediaInfo;
    public NullableCachedModelProperty<LinkmicMediaInfo> linkmicMediaInfoDelegate;

    @SerializedName("linkmic_media_type")
    public int linkmicMediaType;

    @SerializedName("linkmic_stream_info")
    public LinkmicStreamInfo linkmicStreamInfo;
    public NullableCachedModelProperty<LinkmicStreamInfo> linkmicStreamInfoDelegate;

    @SerializedName("personal_karaoke_info")
    public PersonalKaraokeMediaInfo personalKaraokeMediaInfo;
    public NullableCachedModelProperty<PersonalKaraokeMediaInfo> personalKaraokeMediaInfoDelegate;

    @SerializedName("update_media_info_notify")
    public UpdateMediaInfoNotify updateMediaInfoNotify;
    public NullableCachedModelProperty<UpdateMediaInfoNotify> updateMediaInfoNotifyDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam
    public KTVComponentMediaInfo getKtvComponentMediaInfo() {
        return this.ktvComponentMediaInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam
    public LinkmicMediaInfoForEnterRoom getLinkMediaInfoForEnterRoom() {
        return this.linkMediaInfoForEnterRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam
    public LinkmicMediaInfo getLinkmicMediaInfo() {
        return this.linkmicMediaInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam
    public LinkmicStreamInfo getLinkmicStreamInfo() {
        return this.linkmicStreamInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam
    public PersonalKaraokeMediaInfo getPersonalKaraokeMediaInfo() {
        return this.personalKaraokeMediaInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam
    public UpdateMediaInfoNotify getUpdateMediaInfoNotify() {
        return this.updateMediaInfoNotifyDelegate.getValue();
    }

    public void setKtvComponentMediaInfo(KTVComponentMediaInfo kTVComponentMediaInfo) {
        this.ktvComponentMediaInfoDelegate.setValue(kTVComponentMediaInfo);
    }

    public void setLinkMediaInfoForEnterRoom(LinkmicMediaInfoForEnterRoom linkmicMediaInfoForEnterRoom) {
        this.linkMediaInfoForEnterRoomDelegate.setValue(linkmicMediaInfoForEnterRoom);
    }

    public void setLinkmicMediaInfo(LinkmicMediaInfo linkmicMediaInfo) {
        this.linkmicMediaInfoDelegate.setValue(linkmicMediaInfo);
    }

    public void setLinkmicMediaType(int i) {
        getDataNode().set(meta_linkmic_media_type, Integer.valueOf(i));
    }

    public void setLinkmicStreamInfo(LinkmicStreamInfo linkmicStreamInfo) {
        this.linkmicStreamInfoDelegate.setValue(linkmicStreamInfo);
    }

    public void setPersonalKaraokeMediaInfo(PersonalKaraokeMediaInfo personalKaraokeMediaInfo) {
        this.personalKaraokeMediaInfoDelegate.setValue(personalKaraokeMediaInfo);
    }

    public void setUpdateMediaInfoNotify(UpdateMediaInfoNotify updateMediaInfoNotify) {
        this.updateMediaInfoNotifyDelegate.setValue(updateMediaInfoNotify);
    }

    public static final Type meta_ktv_component_media_info$_anonymous_$0() {
        KTVComponentMediaInfo.Companion.getClass();
        return C0AAO.LIZJ;
    }

    public static final Type meta_linkmic_media_info$_anonymous_() {
        LinkmicMediaInfo.Companion.getClass();
        return LinkmicMediaInfo.META;
    }

    public static final Type meta_linkmic_stream_info$_anonymous_$3() {
        LinkmicStreamInfo.Companion.getClass();
        return LinkmicStreamInfo.META;
    }

    public static final Type meta_media_info_for_enter_room$_anonymous_$4() {
        LinkmicMediaInfoForEnterRoom.Companion.getClass();
        return LinkmicMediaInfoForEnterRoom.META;
    }

    public static final Type meta_personal_karaoke_info$_anonymous_$1() {
        PersonalKaraokeMediaInfo.Companion.getClass();
        return PersonalKaraokeMediaInfo.META;
    }

    public static final Type meta_update_media_info_notify$_anonymous_$2() {
        UpdateMediaInfoNotify.Companion.getClass();
        return UpdateMediaInfoNotify.META;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam
    public int getLinkmicMediaType() {
        return ((Integer) getDataNode().get(meta_linkmic_media_type, Integer.valueOf(TYPE_LINKMIC_MEDIA_UNKNOWN))).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AAP] */
    static {
        C21247917yk c21247917yk = new C21247917yk("linkmic_media_type", 1, C260330A2a.LIZJ, null);
        meta_linkmic_media_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_media_info", 2, new C21247617yh("webcast.data.LinkmicMediaInfo"), new AObjectS15S0000000_5(382));
        meta_linkmic_media_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ktv_component_media_info", 3, new C21247617yh("webcast.data.KTVComponentMediaInfo"), new AObjectS15S0000000_5(383));
        meta_ktv_component_media_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("personal_karaoke_info", 5, new C21247617yh("webcast.data.PersonalKaraokeMediaInfo"), new AObjectS15S0000000_5(385));
        meta_personal_karaoke_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("update_media_info_notify", 4, new C21247617yh("webcast.data.UpdateMediaInfoNotify"), new AObjectS15S0000000_5(387));
        meta_update_media_info_notify = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linkmic_stream_info", 6, new C21247617yh("webcast.data.LinkmicStreamInfo"), new AObjectS15S0000000_5(388));
        meta_linkmic_stream_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("media_info_for_enter_room", 7, new C21247617yh("webcast.data.LinkmicMediaInfoForEnterRoom"), new AObjectS15S0000000_5(390));
        meta_media_info_for_enter_room = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicMediaParam.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicMediaParam");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkmicMediaParam.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        TYPE_LINKMIC_MEDIA_CHANGE = 1;
        TYPE_LINKMIC_MEDIA_KTV_COMPONENT = 2;
        TYPE_LINKMIC_MEDIA_UPDATE_PARAM_NOTIFY = 3;
        TYPE_LINKMIC_STREAM_INFO = 5;
        TYPE_LINKMIC_MEDIA_ENTER_ROOM = 6;
    }

    public LinkmicMediaParam() {
        super(ILinkmicMediaParam.class);
        this.linkmicMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_media_info, null);
        this.ktvComponentMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_ktv_component_media_info, null);
        this.personalKaraokeMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_personal_karaoke_info, null);
        this.updateMediaInfoNotifyDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_update_media_info_notify, null);
        this.linkmicStreamInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_stream_info, null);
        this.linkMediaInfoForEnterRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_media_info_for_enter_room, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicMediaParam(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.linkmicMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_media_info, null);
        this.ktvComponentMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_ktv_component_media_info, null);
        this.personalKaraokeMediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_personal_karaoke_info, null);
        this.updateMediaInfoNotifyDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_update_media_info_notify, null);
        this.linkmicStreamInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_linkmic_stream_info, null);
        this.linkMediaInfoForEnterRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_media_info_for_enter_room, null);
        getDataNode().initWith(reader, META);
    }
}
