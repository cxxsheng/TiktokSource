package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2533509pa;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.Meta")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewMeta extends FlexModelBase<IPreviewMeta> implements IPreviewMeta, InterfaceC2508409lX, C07WH {
    public static final C2533509pa Companion = new C2533509pa();
    public static final InterfaceC21248117ym<PreviewMeta> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_host;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("host")
    public MetaHostInfo host;
    public NullableCachedModelProperty<MetaHostInfo> hostDelegate;

    @SerializedName("type")
    public int type;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewMeta
    public String getContent() {
        return (String) getDataNode().get(meta_content, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewMeta
    public MetaHostInfo getHost() {
        return this.hostDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewMeta
    public int getType() {
        return ((Integer) getDataNode().get(meta_type, 0)).intValue();
    }

    public void setContent(String str) {
        getDataNode().set(meta_content, str);
    }

    public void setHost(MetaHostInfo metaHostInfo) {
        this.hostDelegate.setValue(metaHostInfo);
    }

    public void setType(int i) {
        getDataNode().set(meta_type, Integer.valueOf(i));
    }

    public PreviewMeta() {
        super(IPreviewMeta.class);
        this.hostDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_host, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("host", 2, new C21247617yh("webcast.data.PreviewExposeData.Meta.Host"), AFLambdaS301S0000000_5.get$arr$(2642));
        meta_host = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
        meta_content = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewMeta.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.Meta");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(PreviewMeta.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewMeta(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.hostDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_host, null);
        getDataNode().initWith(reader, META);
    }
}
