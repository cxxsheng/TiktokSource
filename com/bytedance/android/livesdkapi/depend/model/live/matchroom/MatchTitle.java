package com.bytedance.android.livesdkapi.depend.model.live.matchroom;

import X.C07WH;
import X.C0A86;
import X.C0A87;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MatchTitle extends FlexModelBase<IMatchTitle> implements IMatchTitle, InterfaceC2508409lX, C07WH {
    public static final C0A87 Companion = new C0A87();
    public static final InterfaceC21248117ym<MatchTitle> META;
    public static final InterfaceC21252217zR meta_room_title;
    public static final InterfaceC21252217zR meta_title_icon;

    @SerializedName("room_title")
    public String roomTitle;

    @SerializedName("title_icon")
    public TitleIcon titleIcon;
    public NullableCachedModelProperty<TitleIcon> titleIconDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchTitle
    public String getRoomTitle() {
        return (String) getDataNode().get(meta_room_title, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchTitle
    public TitleIcon getTitleIcon() {
        return this.titleIconDelegate.getValue();
    }

    public void setRoomTitle(String str) {
        getDataNode().set(meta_room_title, str);
    }

    public void setTitleIcon(TitleIcon titleIcon) {
        this.titleIconDelegate.setValue(titleIcon);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class TitleIcon extends FlexModelBase<ITitleIcon> implements ITitleIcon, InterfaceC2508409lX, C07WH {
        public static final C0A86 Companion = new C0A86();
        public static final InterfaceC21248117ym<TitleIcon> META;
        public static final InterfaceC21252217zR meta_size_type;
        public static final InterfaceC21252217zR meta_url;

        @SerializedName("size_type")
        public int sizeType;

        @SerializedName("url")
        public String url;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TitleIcon(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.ITitleIcon
        public int getSizeType() {
            return ((Integer) getDataNode().get(meta_size_type, 0)).intValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.ITitleIcon
        public String getUrl() {
            return (String) getDataNode().get(meta_url, null);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.ITitleIcon
        public void setSizeType(int i) {
            getDataNode().set(meta_size_type, Integer.valueOf(i));
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.ITitleIcon
        public void setUrl(String str) {
            getDataNode().set(meta_url, str);
        }

        public TitleIcon() {
            super(ITitleIcon.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("url", 1, C260390A2g.LIZJ, null);
            meta_url = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("size_type", 2, C260330A2a.LIZJ, null);
            meta_size_type = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TitleIcon.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchTitle.TitleIcon");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(TitleIcon.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    public MatchTitle() {
        super(IMatchTitle.class);
        this.titleIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_title", 1, C260390A2g.LIZJ, null);
        meta_room_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("title_icon", 2, new C21247617yh("webcast.data.MatchTitle.TitleIcon"), AFLambdaS301S0000000_5.get$arr$(3090));
        meta_title_icon = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchTitle.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchTitle");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MatchTitle.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchTitle(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.titleIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_icon, null);
        getDataNode().initWith(reader, META);
    }
}
