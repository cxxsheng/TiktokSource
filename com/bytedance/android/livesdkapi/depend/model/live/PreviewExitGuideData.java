package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C0AF8;
import X.C1607280rop;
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
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.PreviewExitGuide")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewExitGuideData extends FlexModelBase<IPreviewExitGuideData> implements IPreviewExitGuideData, InterfaceC2508409lX, C07WH {
    public static final C0AF8 Companion = new C0AF8();
    public static final InterfaceC21248117ym<PreviewExitGuideData> META;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_latest_live_record;
    public static final InterfaceC21252217zR meta_less_freq;
    public static final InterfaceC21252217zR meta_main_text;
    public static final InterfaceC21252217zR meta_schema_url;
    public static final InterfaceC21252217zR meta_sub_text;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user_list;

    @SerializedName("button_text")
    public String buttText;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("latest_live_record")
    public final long lastLiveRecord;

    @IgnoreProtoFieldCheck
    @SerializedName("less_freq")
    public final Integer lessFreq;

    @SerializedName("main_text")
    public String mainText;

    @SerializedName("schema_url")
    public String schema;

    @SerializedName("sub_text")
    public String subText;

    @SerializedName("tag")
    public final String tag;

    @SerializedName("type")
    public Integer type;

    @SerializedName("user_list")
    public final List<User> userList;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public String getButtText() {
        return (String) getDataNode().get(meta_button_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public Long getLastLiveRecord() {
        return (Long) getDataNode().get(meta_latest_live_record, 0L);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public Integer getLessFreq() {
        return (Integer) getDataNode().get(meta_less_freq, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public String getMainText() {
        return (String) getDataNode().get(meta_main_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public String getSchema() {
        return (String) getDataNode().get(meta_schema_url, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public String getSubText() {
        return (String) getDataNode().get(meta_sub_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public String getTag() {
        return (String) getDataNode().get(meta_tag, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public Integer getType() {
        return (Integer) getDataNode().get(meta_type, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData
    public List<User> getUserList() {
        return (List) getDataNode().get(meta_user_list, new ArrayList());
    }

    public void setButtText(String str) {
        getDataNode().set(meta_button_text, str);
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    public void setMainText(String str) {
        getDataNode().set(meta_main_text, str);
    }

    public void setSchema(String str) {
        getDataNode().set(meta_schema_url, str);
    }

    public void setSubText(String str) {
        getDataNode().set(meta_sub_text, str);
    }

    public void setType(Integer num) {
        getDataNode().set(meta_type, num);
    }

    public PreviewExitGuideData() {
        super(IPreviewExitGuideData.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2614));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("main_text", 2, c260390A2g, null);
        meta_main_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sub_text", 3, c260390A2g, null);
        meta_sub_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema_url", 4, c260390A2g, null);
        meta_schema_url = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("type", 5, c260330A2a, null);
        meta_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("button_text", 6, c260390A2g, null);
        meta_button_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("latest_live_record", 7, C0A2Z.LIZJ, null);
        meta_latest_live_record = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user_list", 8, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(2615));
        meta_user_list = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("tag", 9, c260390A2g, null);
        meta_tag = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("less_freq", 10, c260330A2a, null);
        meta_less_freq = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk10, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk9, c21247917yk5, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewExitGuideData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewExitGuide");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(PreviewExitGuideData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewExitGuideData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
