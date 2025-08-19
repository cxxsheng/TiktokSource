package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2504309ks;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.anchor.FeedLiveIdeaInfoResponse.Data")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewLiveAnchorPointData extends FlexModelBase<IPreviewLiveAnchorPointData> implements IPreviewLiveAnchorPointData, InterfaceC2508409lX, C07WH {
    public static final C2504309ks Companion = new C2504309ks();
    public static final InterfaceC21248117ym<PreviewLiveAnchorPointData> META;
    public static final InterfaceC21252217zR meta_button_schema_url;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_icon;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extraMap;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("button_schema_url")
    public final String schema;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewLiveAnchorPointData
    public String getButtonText() {
        return (String) getDataNode().get(meta_button_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewLiveAnchorPointData
    public String getContent() {
        return (String) getDataNode().get(meta_content, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewLiveAnchorPointData
    public Map<String, String> getExtraMap() {
        return (Map) getDataNode().get(meta_extra, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewLiveAnchorPointData
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewLiveAnchorPointData
    public String getSchema() {
        return (String) getDataNode().get(meta_button_schema_url, null);
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    public PreviewLiveAnchorPointData() {
        super(IPreviewLiveAnchorPointData.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2641));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("button_text", 3, c260390A2g, null);
        meta_button_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("button_schema_url", 4, c260390A2g, null);
        meta_button_schema_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewLiveAnchorPointData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.FeedLiveIdeaInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(PreviewLiveAnchorPointData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewLiveAnchorPointData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
