package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2578009wl;
import X.C260390A2g;
import X.C264490AIa;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KtvDressSyncData extends FlexModelBase<IKtvDressSyncData> implements IKtvDressSyncData, InterfaceC2508409lX, C07WH {
    public static final C264490AIa Companion = new C264490AIa();
    public static final InterfaceC21248117ym<KtvDressSyncData> META;
    public static final InterfaceC21252217zR meta_dress_info;
    public static final InterfaceC21252217zR meta_singer_id;
    public static final InterfaceC21252217zR meta_singer_open_id;
    public static final InterfaceC21252217zR meta_song_id;

    @SerializedName("singer_id")
    public long _singerId;

    @SerializedName("singer_open_id")
    public String _singerOpenId;

    @SerializedName("dress_info")
    public MidiSkinDressInfo dressInfo;
    public NullableCachedModelProperty<MidiSkinDressInfo> dressInfoDelegate;

    @SerializedName("song_id")
    public Long songId;

    @Override // com.bytedance.android.livesdkapi.depend.message.IKtvDressSyncData
    public MidiSkinDressInfo getDressInfo() {
        return this.dressInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IKtvDressSyncData
    public Long getSongId() {
        return (Long) getDataNode().get(meta_song_id, 0L);
    }

    public final long get_singerId() {
        return ((Long) getDataNode().get(meta_singer_id, 0L)).longValue();
    }

    public final String get_singerOpenId() {
        return (String) getDataNode().get(meta_singer_open_id, "");
    }

    public void setDressInfo(MidiSkinDressInfo midiSkinDressInfo) {
        this.dressInfoDelegate.setValue(midiSkinDressInfo);
    }

    public void setSongId(Long l) {
        getDataNode().set(meta_song_id, l);
    }

    public final void set_singerId(long j) {
        getDataNode().set(meta_singer_id, Long.valueOf(j));
    }

    public final void set_singerOpenId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_singer_open_id, str);
    }

    public static final Type meta_dress_info$_anonymous_() {
        MidiSkinDressInfo.Companion.getClass();
        return MidiSkinDressInfo.META;
    }

    public KtvDressSyncData() {
        super(IKtvDressSyncData.class);
        this.dressInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_dress_info, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IKtvDressSyncData
    public String getSingerIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(get_singerId()), get_singerOpenId());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("dress_info", 1, new C21247617yh("webcast.data.MidiSkinDressInfo"), new AObjectS15S0000000_5(326));
        meta_dress_info = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("song_id", 2, c0a2z, null);
        meta_song_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("singer_id", 3, c0a2z, null);
        meta_singer_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("singer_open_id", 5000, C260390A2g.LIZJ, null);
        meta_singer_open_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvDressSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvDressSyncData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(KtvDressSyncData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public void setSingerIdString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C2578009wl.LIZIZ(value, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData$singerIdString$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Long.valueOf(((KtvDressSyncData) this.receiver).get_singerId());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((KtvDressSyncData) this.receiver).set_singerId(((Number) obj).longValue());
            }
        }, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData$singerIdString$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((KtvDressSyncData) this.receiver).get_singerOpenId();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((KtvDressSyncData) this.receiver).set_singerOpenId((String) obj);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvDressSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dressInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_dress_info, null);
        getDataNode().initWith(reader, META);
    }
}
