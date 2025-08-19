package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AFF;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomFullVideoBTN")
/* loaded from: classes51.dex */
public final class RoomFullVideoBtn implements InterfaceC2508409lX {
    public static final C0AFF Companion = new C0AFF();
    public static final InterfaceC21248117ym<RoomFullVideoBtn> META;
    public static final InterfaceC21252217zR meta_disable_icon;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_show;
    public static final InterfaceC21252217zR meta_show_type;

    @SerializedName("disable_icon")
    public IImageModel _disableIcon;

    @SerializedName("icon")
    public IImageModel _icon;

    @SerializedName("show")
    public int _show;

    @SerializedName("show_type")
    public int _showType;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomFullVideoBtn(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final IImageModel getDisableIcon() {
        return this._disableIcon;
    }

    public final IImageModel getIcon() {
        return this._icon;
    }

    public final int getShow() {
        return this._show;
    }

    public final int getShowType() {
        return this._showType;
    }

    public final IImageModel get_disableIcon() {
        return this._disableIcon;
    }

    public final IImageModel get_icon() {
        return this._icon;
    }

    public final int get_show() {
        return this._show;
    }

    public final int get_showType() {
        return this._showType;
    }

    public final void setDisableIcon(IImageModel iImageModel) {
        this._disableIcon = iImageModel;
    }

    public final void setIcon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public final void setShow(int i) {
        this._show = i;
    }

    public final void setShowType(int i) {
        this._showType = i;
    }

    public final void set_disableIcon(IImageModel iImageModel) {
        this._disableIcon = iImageModel;
    }

    public final void set_icon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public final void set_show(int i) {
        this._show = i;
    }

    public final void set_showType(int i) {
        this._showType = i;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes34.dex */
    public static final class FullVideoBtnShow {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FullVideoBtnShow[] $VALUES;
        public static final FullVideoBtnShow is_Close;
        public static final FullVideoBtnShow is_Default;
        public static final FullVideoBtnShow is_Open;
        public final int type;

        public static EnumEntries<FullVideoBtnShow> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static FullVideoBtnShow[] values() {
            return (FullVideoBtnShow[]) $VALUES.clone();
        }

        static {
            FullVideoBtnShow fullVideoBtnShow = new FullVideoBtnShow("is_Default", 0, 0);
            is_Default = fullVideoBtnShow;
            FullVideoBtnShow fullVideoBtnShow2 = new FullVideoBtnShow("is_Open", 1, 1);
            is_Open = fullVideoBtnShow2;
            FullVideoBtnShow fullVideoBtnShow3 = new FullVideoBtnShow("is_Close", 2, 2);
            is_Close = fullVideoBtnShow3;
            FullVideoBtnShow[] fullVideoBtnShowArr = {fullVideoBtnShow, fullVideoBtnShow2, fullVideoBtnShow3};
            $VALUES = fullVideoBtnShowArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fullVideoBtnShowArr);
        }

        public static FullVideoBtnShow valueOf(String str) {
            return (FullVideoBtnShow) Enum.valueOf(FullVideoBtnShow.class, str);
        }

        public FullVideoBtnShow(String str, int i, int i2) {
            this.type = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes34.dex */
    public static final class FullVideoBtnShowType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FullVideoBtnShowType[] $VALUES;
        public static final FullVideoBtnShowType is_AUTO_DISMISS;
        public static final FullVideoBtnShowType is_All_VISIBLE;
        public static final FullVideoBtnShowType is_Default;
        public final int type;

        public static EnumEntries<FullVideoBtnShowType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static FullVideoBtnShowType[] values() {
            return (FullVideoBtnShowType[]) $VALUES.clone();
        }

        static {
            FullVideoBtnShowType fullVideoBtnShowType = new FullVideoBtnShowType("is_Default", 0, 0);
            is_Default = fullVideoBtnShowType;
            FullVideoBtnShowType fullVideoBtnShowType2 = new FullVideoBtnShowType("is_All_VISIBLE", 1, 1);
            is_All_VISIBLE = fullVideoBtnShowType2;
            FullVideoBtnShowType fullVideoBtnShowType3 = new FullVideoBtnShowType("is_AUTO_DISMISS", 2, 2);
            is_AUTO_DISMISS = fullVideoBtnShowType3;
            FullVideoBtnShowType[] fullVideoBtnShowTypeArr = {fullVideoBtnShowType, fullVideoBtnShowType2, fullVideoBtnShowType3};
            $VALUES = fullVideoBtnShowTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fullVideoBtnShowTypeArr);
        }

        public static FullVideoBtnShowType valueOf(String str) {
            return (FullVideoBtnShowType) Enum.valueOf(FullVideoBtnShowType.class, str);
        }

        public FullVideoBtnShowType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public RoomFullVideoBtn() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2677));
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("disable_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2676));
        meta_disable_icon = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("show", 1, c0a2z, null);
        meta_show = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("show_type", 4, c0a2z, null);
        meta_show_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomFullVideoBtn.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFullVideoBTN");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(RoomFullVideoBtn.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
