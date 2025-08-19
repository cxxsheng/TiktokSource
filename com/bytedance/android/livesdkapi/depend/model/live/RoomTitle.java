package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0A85;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSTitleIcon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomTitle")
/* loaded from: classes51.dex */
public final class RoomTitle implements InterfaceC2508409lX {
    public static final C0A85 Companion = new C0A85();
    public static final InterfaceC21248117ym<RoomTitle> META;
    public static final InterfaceC21252217zR meta_introduction;
    public static final InterfaceC21252217zR meta_landscape_show;
    public static final InterfaceC21252217zR meta_left_icon;
    public static final InterfaceC21252217zR meta_left_period;
    public static final InterfaceC21252217zR meta_left_tag;
    public static final InterfaceC21252217zR meta_left_toast;
    public static final InterfaceC21252217zR meta_portrait_show;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_ui_type;

    @SerializedName("introduction")
    public String _introduction;

    @SerializedName("landscape_show")
    public boolean _landscapeShow;

    @SerializedName("left_icon")
    public VSTitleIcon _leftIcon;

    @SerializedName("left_period")
    public String _leftPeriod;

    @SerializedName("left_tag")
    public long _leftTag;

    @SerializedName("left_toast")
    public String _leftToast;

    @SerializedName("portrait_show")
    public boolean _portraitShow;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String _title;

    @SerializedName("ui_type")
    public int _uiType;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomTitle(ProtoReader reader) {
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

    public final String getIntroduction() {
        return this._introduction;
    }

    public final boolean getLandscapeShow() {
        return this._landscapeShow;
    }

    public final VSTitleIcon getLeftIcon() {
        return this._leftIcon;
    }

    public final String getLeftPeriod() {
        return this._leftPeriod;
    }

    public final long getLeftTag() {
        return this._leftTag;
    }

    public final String getLeftToast() {
        return this._leftToast;
    }

    public final boolean getPortraitShow() {
        return this._portraitShow;
    }

    public final String getTitle() {
        return this._title;
    }

    public final int getUiType() {
        return this._uiType;
    }

    public final String get_introduction() {
        return this._introduction;
    }

    public final boolean get_landscapeShow() {
        return this._landscapeShow;
    }

    public final VSTitleIcon get_leftIcon() {
        return this._leftIcon;
    }

    public final String get_leftPeriod() {
        return this._leftPeriod;
    }

    public final long get_leftTag() {
        return this._leftTag;
    }

    public final String get_leftToast() {
        return this._leftToast;
    }

    public final boolean get_portraitShow() {
        return this._portraitShow;
    }

    public final String get_title() {
        return this._title;
    }

    public final int get_uiType() {
        return this._uiType;
    }

    public final void setIntroduction(String str) {
        this._introduction = str;
    }

    public final void setLandscapeShow(boolean z) {
        this._landscapeShow = z;
    }

    public final void setLeftIcon(VSTitleIcon vSTitleIcon) {
        this._leftIcon = vSTitleIcon;
    }

    public final void setLeftPeriod(String str) {
        this._leftPeriod = str;
    }

    public final void setLeftTag(long j) {
        this._leftTag = j;
    }

    public final void setLeftToast(String str) {
        this._leftToast = str;
    }

    public final void setPortraitShow(boolean z) {
        this._portraitShow = z;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void setUiType(int i) {
        this._uiType = i;
    }

    public final void set_introduction(String str) {
        this._introduction = str;
    }

    public final void set_landscapeShow(boolean z) {
        this._landscapeShow = z;
    }

    public final void set_leftIcon(VSTitleIcon vSTitleIcon) {
        this._leftIcon = vSTitleIcon;
    }

    public final void set_leftPeriod(String str) {
        this._leftPeriod = str;
    }

    public final void set_leftTag(long j) {
        this._leftTag = j;
    }

    public final void set_leftToast(String str) {
        this._leftToast = str;
    }

    public final void set_portraitShow(boolean z) {
        this._portraitShow = z;
    }

    public final void set_title(String str) {
        this._title = str;
    }

    public final void set_uiType(int i) {
        this._uiType = i;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes34.dex */
    public static final class RoomTitleTag {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomTitleTag[] $VALUES;
        public static final RoomTitleTag RoomTitleTagDefault;
        public static final RoomTitleTag RoomTitleTagVSLive;
        public static final RoomTitleTag RoomTitleTagVSPremiere;
        public final long type;

        public static EnumEntries<RoomTitleTag> getEntries() {
            return $ENTRIES;
        }

        public final long getType() {
            return this.type;
        }

        public static RoomTitleTag[] values() {
            return (RoomTitleTag[]) $VALUES.clone();
        }

        static {
            RoomTitleTag roomTitleTag = new RoomTitleTag("RoomTitleTagDefault", 0, 0L);
            RoomTitleTagDefault = roomTitleTag;
            RoomTitleTag roomTitleTag2 = new RoomTitleTag("RoomTitleTagVSPremiere", 1, 1L);
            RoomTitleTagVSPremiere = roomTitleTag2;
            RoomTitleTag roomTitleTag3 = new RoomTitleTag("RoomTitleTagVSLive", 2, 2L);
            RoomTitleTagVSLive = roomTitleTag3;
            RoomTitleTag[] roomTitleTagArr = {roomTitleTag, roomTitleTag2, roomTitleTag3};
            $VALUES = roomTitleTagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roomTitleTagArr);
        }

        public static RoomTitleTag valueOf(String str) {
            return (RoomTitleTag) Enum.valueOf(RoomTitleTag.class, str);
        }

        public RoomTitleTag(String str, int i, long j) {
            this.type = j;
        }
    }

    public RoomTitle() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final boolean isGameUIStyle() {
        if (getUiType() == 1) {
            return true;
        }
        return false;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("introduction", 2, c260390A2g, null);
        meta_introduction = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("left_tag", 3, C0A2Z.LIZJ, null);
        meta_left_tag = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("left_period", 4, c260390A2g, null);
        meta_left_period = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("left_icon", 6, new C21247617yh("webcast.data.TitleIcon"), AFLambdaS301S0000000_5.get$arr$(2698));
        meta_left_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("left_toast", 5, c260390A2g, null);
        meta_left_toast = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ui_type", 7, C260330A2a.LIZJ, null);
        meta_ui_type = c21247917yk7;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("portrait_show", 8, c260360A2d, null);
        meta_portrait_show = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("landscape_show", 9, c260360A2d, null);
        meta_landscape_show = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk9, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomTitle.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomTitle");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(RoomTitle.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
