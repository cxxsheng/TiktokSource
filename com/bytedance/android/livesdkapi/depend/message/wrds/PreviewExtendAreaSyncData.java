package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C263630AEs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewAreaActionConfig;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewAreaPart;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewExtendAreaSyncData")
/* loaded from: classes51.dex */
public final class PreviewExtendAreaSyncData implements InterfaceC2508409lX {
    public static final C263630AEs Companion = new C263630AEs();
    public static final InterfaceC21248117ym<PreviewExtendAreaSyncData> META;
    public static final InterfaceC21252217zR meta_action_cfg;
    public static final InterfaceC21252217zR meta_bottom_part;
    public static final InterfaceC21252217zR meta_button_part;
    public static final InterfaceC21252217zR meta_extend_icon;
    public static final InterfaceC21252217zR meta_extend_pre_text;
    public static final InterfaceC21252217zR meta_extend_text;
    public static final InterfaceC21252217zR meta_extend_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_extra_business;
    public static final InterfaceC21252217zR meta_extra_enter_room;
    public static final InterfaceC21252217zR meta_icon_type;
    public static final InterfaceC21252217zR meta_mid_part;
    public static final InterfaceC21252217zR meta_need_delimiter;
    public static final InterfaceC21252217zR meta_pass_through_extra_json;
    public static final InterfaceC21252217zR meta_right_part;
    public static final InterfaceC21252217zR meta_ui_type;
    public static final InterfaceC21252217zR meta_use_marquee;
    public static final InterfaceC21252217zR meta_use_pass_through_extra_json;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("action_cfg")
    public PreviewAreaActionConfig _actionCfg;

    @SerializedName("bottom_part")
    public List<PreviewAreaPart> _bottomPart;

    @SerializedName("button_part")
    public String _buttonPart;

    @SerializedName("extend_icon")
    public ImageModel _extendIcon;

    @SerializedName("extend_pre_text")
    public String _extendPreText;

    @SerializedName("extend_text")
    public String _extendText;

    @SerializedName("extend_type")
    public int _extendType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String _extra;

    @SerializedName("extra_business")
    public String _extraBusiness;

    @SerializedName("extra_enter_room")
    public Map<String, String> _extraEnterRoom;

    @SerializedName("icon_type")
    public int _icontype;

    @SerializedName("mid_part")
    public List<PreviewAreaPart> _midPart;

    @SerializedName("need_delimiter")
    public boolean _needDelimiter;

    @SerializedName("pass_through_extra_json")
    public String _passThroughJson;

    @SerializedName("right_part")
    public List<PreviewAreaPart> _rightPart;

    @SerializedName("ui_type")
    public int _uiType;

    @SerializedName("use_pass_through_extra_json")
    public Boolean _useJson;

    @SerializedName("use_marquee")
    public int _useMarquee;

    @SerializedName("version")
    public Integer _version;
    public transient FlexDataNode dataNode;

    @Deprecated(message = "新版本统一使用bottom_part")
    public static /* synthetic */ void getButtonPart$annotations() {
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Deprecated(message = "新版本统一使用mid_part代替")
    public static /* synthetic */ void getExtendPreText$annotations() {
    }

    @Deprecated(message = "新版本统一使用mid_part代替")
    public static /* synthetic */ void getExtendText$annotations() {
    }

    @Deprecated(message = "新版本统一使用使用part来做分割线")
    public static /* synthetic */ void getNeedDelimiter$annotations() {
    }

    public final PreviewAreaActionConfig getActionCfg() {
        return this._actionCfg;
    }

    public final List<PreviewAreaPart> getBottomPart() {
        return this._bottomPart;
    }

    public final String getButtonPart() {
        return this._buttonPart;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ImageModel getExtendIcon() {
        return this._extendIcon;
    }

    public final String getExtendPreText() {
        return this._extendPreText;
    }

    public final String getExtendText() {
        return this._extendText;
    }

    public final int getExtendType() {
        return this._extendType;
    }

    public final String getExtra() {
        return this._extra;
    }

    public final String getExtraBusiness() {
        return this._extraBusiness;
    }

    public final Map<String, String> getExtraEnterRoom() {
        return this._extraEnterRoom;
    }

    public final int getIcontype() {
        return this._icontype;
    }

    public final List<PreviewAreaPart> getMidPart() {
        return this._midPart;
    }

    public final boolean getNeedDelimiter() {
        return this._needDelimiter;
    }

    public final String getPassThroughJson() {
        return this._passThroughJson;
    }

    public final List<PreviewAreaPart> getRightPart() {
        return this._rightPart;
    }

    public final int getUiType() {
        return this._uiType;
    }

    public final Boolean getUseJson() {
        return this._useJson;
    }

    public final int getUseMarquee() {
        return this._useMarquee;
    }

    public final Integer getVersion() {
        return this._version;
    }

    public final PreviewAreaActionConfig get_actionCfg() {
        return this._actionCfg;
    }

    public final List<PreviewAreaPart> get_bottomPart() {
        return this._bottomPart;
    }

    public final String get_buttonPart() {
        return this._buttonPart;
    }

    public final ImageModel get_extendIcon() {
        return this._extendIcon;
    }

    public final String get_extendPreText() {
        return this._extendPreText;
    }

    public final String get_extendText() {
        return this._extendText;
    }

    public final int get_extendType() {
        return this._extendType;
    }

    public final String get_extra() {
        return this._extra;
    }

    public final String get_extraBusiness() {
        return this._extraBusiness;
    }

    public final Map<String, String> get_extraEnterRoom() {
        return this._extraEnterRoom;
    }

    public final int get_icontype() {
        return this._icontype;
    }

    public final List<PreviewAreaPart> get_midPart() {
        return this._midPart;
    }

    public final boolean get_needDelimiter() {
        return this._needDelimiter;
    }

    public final String get_passThroughJson() {
        return this._passThroughJson;
    }

    public final List<PreviewAreaPart> get_rightPart() {
        return this._rightPart;
    }

    public final int get_uiType() {
        return this._uiType;
    }

    public final Boolean get_useJson() {
        return this._useJson;
    }

    public final int get_useMarquee() {
        return this._useMarquee;
    }

    public final Integer get_version() {
        return this._version;
    }

    public final void setActionCfg(PreviewAreaActionConfig previewAreaActionConfig) {
        this._actionCfg = previewAreaActionConfig;
    }

    public final void setBottomPart(List<PreviewAreaPart> list) {
        this._bottomPart = list;
    }

    public final void setButtonPart(String str) {
        this._buttonPart = str;
    }

    public final void setExtendIcon(ImageModel imageModel) {
        this._extendIcon = imageModel;
    }

    public final void setExtendPreText(String str) {
        this._extendPreText = str;
    }

    public final void setExtendText(String str) {
        this._extendText = str;
    }

    public final void setExtendType(int i) {
        this._extendType = i;
    }

    public final void setExtra(String str) {
        this._extra = str;
    }

    public final void setExtraBusiness(String str) {
        this._extraBusiness = str;
    }

    public final void setExtraEnterRoom(Map<String, String> map) {
        this._extraEnterRoom = map;
    }

    public final void setIcontype(int i) {
        this._icontype = i;
    }

    public final void setMidPart(List<PreviewAreaPart> list) {
        this._midPart = list;
    }

    public final void setNeedDelimiter(boolean z) {
        this._needDelimiter = z;
    }

    public final void setPassThroughJson(String str) {
        this._passThroughJson = str;
    }

    public final void setRightPart(List<PreviewAreaPart> list) {
        this._rightPart = list;
    }

    public final void setUiType(int i) {
        this._uiType = i;
    }

    public final void setUseJson(Boolean bool) {
        this._useJson = bool;
    }

    public final void setUseMarquee(int i) {
        this._useMarquee = i;
    }

    public final void setVersion(Integer num) {
        this._version = num;
    }

    public final void set_actionCfg(PreviewAreaActionConfig previewAreaActionConfig) {
        this._actionCfg = previewAreaActionConfig;
    }

    public final void set_bottomPart(List<PreviewAreaPart> list) {
        this._bottomPart = list;
    }

    public final void set_buttonPart(String str) {
        this._buttonPart = str;
    }

    public final void set_extendIcon(ImageModel imageModel) {
        this._extendIcon = imageModel;
    }

    public final void set_extendPreText(String str) {
        this._extendPreText = str;
    }

    public final void set_extendText(String str) {
        this._extendText = str;
    }

    public final void set_extendType(int i) {
        this._extendType = i;
    }

    public final void set_extra(String str) {
        this._extra = str;
    }

    public final void set_extraBusiness(String str) {
        this._extraBusiness = str;
    }

    public final void set_extraEnterRoom(Map<String, String> map) {
        this._extraEnterRoom = map;
    }

    public final void set_icontype(int i) {
        this._icontype = i;
    }

    public final void set_midPart(List<PreviewAreaPart> list) {
        this._midPart = list;
    }

    public final void set_needDelimiter(boolean z) {
        this._needDelimiter = z;
    }

    public final void set_passThroughJson(String str) {
        this._passThroughJson = str;
    }

    public final void set_rightPart(List<PreviewAreaPart> list) {
        this._rightPart = list;
    }

    public final void set_uiType(int i) {
        this._uiType = i;
    }

    public final void set_useJson(Boolean bool) {
        this._useJson = bool;
    }

    public final void set_useMarquee(int i) {
        this._useMarquee = i;
    }

    public final void set_version(Integer num) {
        this._version = num;
    }

    public PreviewExtendAreaSyncData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._version = 0;
        this._useJson = Boolean.FALSE;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int extendType = getExtendType() * 31;
        String extendText = getExtendText();
        int iHashCode3 = 0;
        if (extendText != null) {
            iHashCode = extendText.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (extendType + iHashCode) * 31;
        String extendPreText = getExtendPreText();
        if (extendPreText != null) {
            iHashCode2 = extendPreText.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        ImageModel extendIcon = getExtendIcon();
        if (extendIcon != null) {
            iHashCode3 = extendIcon.hashCode();
        }
        return i2 + iHashCode3;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("extend_icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2476));
        meta_extend_icon = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("use_marquee", 6, c260330A2a, null);
        meta_use_marquee = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("extend_type", 4, c260330A2a, null);
        meta_extend_type = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, c260390A2g, null);
        meta_extra = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("icon_type", 7, c260330A2a, null);
        meta_icon_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("right_part", 8, new C1607280rop(new C21247617yh("webcast.im.PreviewExtendAreaSyncData.Part")), AFLambdaS301S0000000_5.get$arr$(2478));
        meta_right_part = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("mid_part", 10, new C1607280rop(new C21247617yh("webcast.im.PreviewExtendAreaSyncData.Part")), AFLambdaS301S0000000_5.get$arr$(2477));
        meta_mid_part = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("bottom_part", 12, new C1607280rop(new C21247617yh("webcast.im.PreviewExtendAreaSyncData.Part")), AFLambdaS301S0000000_5.get$arr$(2475));
        meta_bottom_part = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("version", 14, c260330A2a, null);
        meta_version = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("action_cfg", 17, new C21247617yh("webcast.im.PreviewExtendAreaSyncData.ActionConfig"), AFLambdaS301S0000000_5.get$arr$(2474));
        meta_action_cfg = c21247917yk10;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk11 = new C21247917yk("use_pass_through_extra_json", 18, c260360A2d, null);
        meta_use_pass_through_extra_json = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("pass_through_extra_json", 19, c260390A2g, null);
        meta_pass_through_extra_json = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("button_part", 9, c260390A2g, null);
        meta_button_part = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("extend_pre_text", 2, c260390A2g, null);
        meta_extend_pre_text = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("extend_text", 3, c260390A2g, null);
        meta_extend_text = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("need_delimiter", 11, c260360A2d, null);
        meta_need_delimiter = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("extra_business", 21, c260390A2g, null);
        meta_extra_business = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("extra_enter_room", 20, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra_enter_room = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("ui_type", 13, c260330A2a, null);
        meta_ui_type = c21247917yk19;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk16, c21247917yk14, c21247917yk7, c21247917yk9, c21247917yk17, c21247917yk2, c21247917yk15, c21247917yk19, c21247917yk11, c21247917yk8, c21247917yk18, c21247917yk4, c21247917yk12, c21247917yk3, c21247917yk10, c21247917yk6, c21247917yk5, c21247917yk13};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewExtendAreaSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewExtendAreaSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        META = new C21247717yi(PreviewExtendAreaSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewExtendAreaSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._version = 0;
        this._useJson = Boolean.FALSE;
        getDataNode().initWith(reader, META);
        if (this._rightPart == null) {
            this._rightPart = new ArrayList();
        }
        if (this._midPart == null) {
            this._midPart = new ArrayList();
        }
        if (this._bottomPart == null) {
            this._bottomPart = new ArrayList();
        }
        if (this._extraEnterRoom == null) {
            this._extraEnterRoom = new LinkedHashMap();
        }
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PreviewExtendAreaSyncData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.message.wrds.PreviewExtendAreaSyncData");
        PreviewExtendAreaSyncData previewExtendAreaSyncData = (PreviewExtendAreaSyncData) obj;
        if (getExtendType() == previewExtendAreaSyncData.getExtendType() && Intrinsics.areEqual(getExtendText(), previewExtendAreaSyncData.getExtendText()) && Intrinsics.areEqual(getExtendPreText(), previewExtendAreaSyncData.getExtendPreText())) {
            return true;
        }
        return false;
    }
}
