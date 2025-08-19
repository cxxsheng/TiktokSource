package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AFA;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C445510HSg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.data.PreviewExposeData.PreviewExtendArea")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewExtendArea extends FlexModelBase<IPreviewExtendArea> implements IPreviewExtendArea, InterfaceC2508409lX, C07WH, Parcelable {
    public static final Parcelable.Creator<PreviewExtendArea> CREATOR = new C445510HSg(PreviewExtendArea.class);
    public static final C0AFA Companion = new C0AFA();
    public static final InterfaceC21248117ym<PreviewExtendArea> META;
    public static final InterfaceC21252217zR meta_action_cfg;
    public static final InterfaceC21252217zR meta_bottom_part;
    public static final InterfaceC21252217zR meta_button_part;
    public static final InterfaceC21252217zR meta_clickable_area;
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
    public static final InterfaceC21252217zR meta_no_need_poll;
    public static final InterfaceC21252217zR meta_pass_through_extra_json;
    public static final InterfaceC21252217zR meta_right_part;
    public static final InterfaceC21252217zR meta_use_marquee;
    public static final InterfaceC21252217zR meta_use_pass_through_extra_json;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("action_cfg")
    public ActionConfig actionCfg;
    public NullableCachedModelProperty<ActionConfig> actionCfgDelegate;

    @SerializedName("bottom_part")
    public List<Part> bottomPart;

    @SerializedName("button_part")
    public String buttonPart;

    @SerializedName("clickable_area")
    public Integer enableClickableArea;

    @SerializedName("extend_icon")
    public ImageModel extendIcon;
    public NullableCachedModelProperty<ImageModel> extendIconDelegate;

    @SerializedName("extend_pre_text")
    public String extendPreText;

    @SerializedName("extend_text")
    public String extendText;

    @SerializedName("extend_type")
    public int extendType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("extra_business")
    public String extraBusiness;

    @SerializedName("extra_enter_room")
    public Map<String, String> extraEnterRoom;
    public boolean hasExtendAreaShown;

    @SerializedName("icon_type")
    public int icontype;
    public Boolean isVSComponent;
    public LiveLifeModel liveLifeModel;

    @SerializedName("mid_part")
    public List<Part> midPart;

    @SerializedName("need_delimiter")
    public boolean needDelimiter;

    @SerializedName("no_need_poll")
    public Boolean noNeedPoll;

    @SerializedName("pass_through_extra_json")
    public String passThroughJson;

    @SerializedName("right_part")
    public List<Part> rightPart;

    @SerializedName("use_pass_through_extra_json")
    public Boolean useJson;

    @SerializedName("use_marquee")
    public int useMarquee;

    @SerializedName("version")
    public Integer version;

    @Deprecated(message = "新版本统一使用bottom_part")
    public static /* synthetic */ void getButtonPart$annotations() {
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public ActionConfig getActionCfg() {
        return this.actionCfgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public List<Part> getBottomPart() {
        return (List) getDataNode().get(meta_bottom_part, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public String getButtonPart() {
        return (String) getDataNode().get(meta_button_part, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public Integer getEnableClickableArea() {
        return (Integer) getDataNode().get(meta_clickable_area, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public ImageModel getExtendIcon() {
        return this.extendIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public String getExtendPreText() {
        return (String) getDataNode().get(meta_extend_pre_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public String getExtendText() {
        return (String) getDataNode().get(meta_extend_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public int getExtendType() {
        return ((Integer) getDataNode().get(meta_extend_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public String getExtra() {
        return (String) getDataNode().get(meta_extra, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public String getExtraBusiness() {
        return (String) getDataNode().get(meta_extra_business, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public Map<String, String> getExtraEnterRoom() {
        return (Map) getDataNode().get(meta_extra_enter_room, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public int getIcontype() {
        return ((Integer) getDataNode().get(meta_icon_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public List<Part> getMidPart() {
        return (List) getDataNode().get(meta_mid_part, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public boolean getNeedDelimiter() {
        return ((Boolean) getDataNode().get(meta_need_delimiter, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public Boolean getNoNeedPoll() {
        return (Boolean) getDataNode().get(meta_no_need_poll, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public String getPassThroughJson() {
        return (String) getDataNode().get(meta_pass_through_extra_json, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public List<Part> getRightPart() {
        return (List) getDataNode().get(meta_right_part, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public Boolean getUseJson() {
        return (Boolean) getDataNode().get(meta_use_pass_through_extra_json, Boolean.FALSE);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public int getUseMarquee() {
        return ((Integer) getDataNode().get(meta_use_marquee, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public Integer getVersion() {
        return (Integer) getDataNode().get(meta_version, 0);
    }

    public void setActionCfg(ActionConfig actionConfig) {
        this.actionCfgDelegate.setValue(actionConfig);
    }

    public void setBottomPart(List<Part> list) {
        getDataNode().set(meta_bottom_part, list);
    }

    public void setButtonPart(String str) {
        getDataNode().set(meta_button_part, str);
    }

    public void setEnableClickableArea(Integer num) {
        getDataNode().set(meta_clickable_area, num);
    }

    public void setExtendIcon(ImageModel imageModel) {
        this.extendIconDelegate.setValue(imageModel);
    }

    public void setExtendPreText(String str) {
        getDataNode().set(meta_extend_pre_text, str);
    }

    public void setExtendText(String str) {
        getDataNode().set(meta_extend_text, str);
    }

    public void setExtendType(int i) {
        getDataNode().set(meta_extend_type, Integer.valueOf(i));
    }

    public void setExtra(String str) {
        getDataNode().set(meta_extra, str);
    }

    public void setExtraBusiness(String str) {
        getDataNode().set(meta_extra_business, str);
    }

    public void setExtraEnterRoom(Map<String, String> map) {
        getDataNode().set(meta_extra_enter_room, map);
    }

    public void setIcontype(int i) {
        getDataNode().set(meta_icon_type, Integer.valueOf(i));
    }

    public void setMidPart(List<Part> list) {
        getDataNode().set(meta_mid_part, list);
    }

    public void setNeedDelimiter(boolean z) {
        getDataNode().set(meta_need_delimiter, Boolean.valueOf(z));
    }

    public void setNoNeedPoll(Boolean bool) {
        getDataNode().set(meta_no_need_poll, bool);
    }

    public void setPassThroughJson(String str) {
        getDataNode().set(meta_pass_through_extra_json, str);
    }

    public void setRightPart(List<Part> list) {
        getDataNode().set(meta_right_part, list);
    }

    public void setUseJson(Boolean bool) {
        getDataNode().set(meta_use_pass_through_extra_json, bool);
    }

    public void setUseMarquee(int i) {
        getDataNode().set(meta_use_marquee, Integer.valueOf(i));
    }

    public void setVersion(Integer num) {
        getDataNode().set(meta_version, num);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.extendIcon, i);
        parcel.writeInt(this.useMarquee);
        parcel.writeInt(this.extendType);
        parcel.writeString(this.extra);
        parcel.writeInt(this.icontype);
        parcel.writeTypedList(this.rightPart);
        parcel.writeTypedList(this.midPart);
        parcel.writeTypedList(this.bottomPart);
        if (this.version == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.version.intValue());
        }
        if (this.enableClickableArea == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.enableClickableArea.intValue());
        }
        parcel.writeParcelable(this.actionCfg, i);
        if (this.useJson == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.useJson.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.passThroughJson);
        parcel.writeByte(this.hasExtendAreaShown ? (byte) 1 : (byte) 0);
        parcel.writeString(this.buttonPart);
        parcel.writeString(this.extendPreText);
        parcel.writeString(this.extendText);
        parcel.writeByte(this.needDelimiter ? (byte) 1 : (byte) 0);
        parcel.writeString(this.extraBusiness);
        parcel.writeMap(this.extraEnterRoom);
        if (this.noNeedPoll == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.noNeedPoll.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isVSComponent == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isVSComponent.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.liveLifeModel, i);
        parcel.writeParcelable(this.extendIconDelegate, i);
        parcel.writeParcelable(this.actionCfgDelegate, i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes16.dex */
    public static final class IconType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IconType[] $VALUES;
        public static final IconType BigIcon;
        public static final IconType Icon;

        @Deprecated(message = "")
        public static final IconType ProductCover;
        public static final IconType UnKnownType;
        public final int value;

        public static EnumEntries<IconType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static IconType[] values() {
            return (IconType[]) $VALUES.clone();
        }

        static {
            IconType iconType = new IconType("UnKnownType", 0, 0);
            UnKnownType = iconType;
            IconType iconType2 = new IconType("Icon", 1, 1);
            Icon = iconType2;
            IconType iconType3 = new IconType("ProductCover", 2, 2);
            ProductCover = iconType3;
            IconType iconType4 = new IconType("BigIcon", 3, 3);
            BigIcon = iconType4;
            IconType[] iconTypeArr = {iconType, iconType2, iconType3, iconType4};
            $VALUES = iconTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconTypeArr);
        }

        public static IconType valueOf(String str) {
            return (IconType) Enum.valueOf(IconType.class, str);
        }

        public IconType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean getHasExtendAreaShown() {
        return this.hasExtendAreaShown;
    }

    public final LiveLifeModel getLiveLifeModel() {
        return this.liveLifeModel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea
    public boolean useWithTitleConfig() {
        return isVSComponentType();
    }

    public PreviewExtendArea() {
        super(IPreviewExtendArea.class);
        this.extendIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_extend_icon, null);
        this.actionCfgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_action_cfg, null);
    }

    public final boolean canShowGoldTaskArea() {
        if (!Intrinsics.areEqual(getUseJson(), Boolean.TRUE)) {
            return true;
        }
        try {
            if (new JSONObject(getPassThroughJson()).optLong("timestamp") > System.currentTimeMillis() / 1000) {
                return true;
            }
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.pre85", "cansgoltaare", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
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

    private final boolean isVSComponentType() {
        Boolean bool = this.isVSComponent;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        if (!TextUtils.isEmpty(getExtraBusiness())) {
            try {
                String extraBusiness = getExtraBusiness();
                Intrinsics.checkNotNull(extraBusiness);
                int i = JSONObjectProtectorUtils.getInt(new JSONObject(extraBusiness), "vs_component_type");
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                this.isVSComponent = Boolean.valueOf(z);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.pre85", "isvscom2ty", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (this.isVSComponent == null) {
            this.isVSComponent = Boolean.FALSE;
        }
        Boolean bool2 = this.isVSComponent;
        Intrinsics.checkNotNull(bool2);
        return bool2.booleanValue();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("extend_icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2636));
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
        C21247917yk c21247917yk6 = new C21247917yk("right_part", 8, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea.Part")), AFLambdaS301S0000000_5.get$arr$(2638));
        meta_right_part = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("mid_part", 10, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea.Part")), AFLambdaS301S0000000_5.get$arr$(2637));
        meta_mid_part = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("bottom_part", 12, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea.Part")), AFLambdaS301S0000000_5.get$arr$(2635));
        meta_bottom_part = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("version", 14, c260330A2a, null);
        meta_version = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("clickable_area", 24, c260330A2a, null);
        meta_clickable_area = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("action_cfg", 17, new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea.ActionConfig"), AFLambdaS301S0000000_5.get$arr$(2634));
        meta_action_cfg = c21247917yk11;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk12 = new C21247917yk("use_pass_through_extra_json", 18, c260360A2d, null);
        meta_use_pass_through_extra_json = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("pass_through_extra_json", 19, c260390A2g, null);
        meta_pass_through_extra_json = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("button_part", 9, c260390A2g, null);
        meta_button_part = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("extend_pre_text", 2, c260390A2g, null);
        meta_extend_pre_text = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("extend_text", 3, c260390A2g, null);
        meta_extend_text = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("need_delimiter", 11, c260360A2d, null);
        meta_need_delimiter = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("extra_business", 21, c260390A2g, null);
        meta_extra_business = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("extra_enter_room", 20, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra_enter_room = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("no_need_poll", 22, c260360A2d, null);
        meta_no_need_poll = c21247917yk20;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk17, c21247917yk15, c21247917yk7, c21247917yk9, c21247917yk20, c21247917yk18, c21247917yk2, c21247917yk16, c21247917yk12, c21247917yk8, c21247917yk19, c21247917yk4, c21247917yk10, c21247917yk13, c21247917yk3, c21247917yk11, c21247917yk6, c21247917yk5, c21247917yk14};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewExtendArea.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 20);
        META = new C21247817yj(PreviewExtendArea.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setHasExtendAreaShown(boolean z) {
        this.hasExtendAreaShown = z;
    }

    public final void setLiveLifeModel(LiveLifeModel liveLifeModel) {
        this.liveLifeModel = liveLifeModel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewExtendArea(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.extendIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_extend_icon, null);
        this.actionCfgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_action_cfg, null);
        getDataNode().initWith(reader, META);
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
        if (!Intrinsics.areEqual(PreviewExtendArea.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea");
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        if (getExtendType() == previewExtendArea.getExtendType() && Intrinsics.areEqual(getExtendText(), previewExtendArea.getExtendText()) && Intrinsics.areEqual(getExtendPreText(), previewExtendArea.getExtendPreText())) {
            return true;
        }
        return false;
    }

    public PreviewExtendArea(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        super(IPreviewExtendArea.class);
        this.extendIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_extend_icon, null);
        this.actionCfgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_action_cfg, null);
        this.extendIcon = (ImageModel) parcel.readParcelable(ImageModel.class.getClassLoader());
        this.useMarquee = parcel.readInt();
        this.extendType = parcel.readInt();
        this.extra = parcel.readString();
        this.icontype = parcel.readInt();
        Parcelable.Creator<Part> creator = Part.CREATOR;
        this.rightPart = parcel.createTypedArrayList(creator);
        this.midPart = parcel.createTypedArrayList(creator);
        this.bottomPart = parcel.createTypedArrayList(creator);
        if (parcel.readByte() == 0) {
            this.version = null;
        } else {
            this.version = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.enableClickableArea = null;
        } else {
            this.enableClickableArea = Integer.valueOf(parcel.readInt());
        }
        this.actionCfg = (ActionConfig) parcel.readParcelable(ActionConfig.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.useJson = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.useJson = Boolean.valueOf(z);
        }
        this.passThroughJson = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hasExtendAreaShown = z2;
        this.buttonPart = parcel.readString();
        this.extendPreText = parcel.readString();
        this.extendText = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.needDelimiter = z3;
        this.extraBusiness = parcel.readString();
        this.extraEnterRoom = parcel.readHashMap(PreviewExtendArea.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.noNeedPoll = null;
        } else {
            if (parcel.readByte() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.noNeedPoll = Boolean.valueOf(z4);
        }
        if (parcel.readByte() == 0) {
            this.isVSComponent = null;
        } else {
            this.isVSComponent = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.liveLifeModel = (LiveLifeModel) parcel.readParcelable(LiveLifeModel.class.getClassLoader());
        this.extendIconDelegate = (NullableCachedModelProperty) parcel.readParcelable(NullableCachedModelProperty.class.getClassLoader());
        this.actionCfgDelegate = (NullableCachedModelProperty) parcel.readParcelable(NullableCachedModelProperty.class.getClassLoader());
    }
}
