package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2590409yl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge;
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
public final class OpenChorusContent extends FlexModelBase<IOpenChorusContentBridge> implements IOpenChorusContentBridge, InterfaceC2508409lX, C07WH {
    public static final C2590409yl Companion = new C2590409yl();
    public static final InterfaceC21248117ym<OpenChorusContent> META;
    public static final InterfaceC21252217zR meta_chorus_info;

    @SerializedName("chorus_info")
    public ChorusInfo chorusInfo;
    public NullableCachedModelProperty<ChorusInfo> chorusInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge
    public ChorusInfo getChorusInfo() {
        return this.chorusInfoDelegate.getValue();
    }

    public void setChorusInfo(ChorusInfo chorusInfo) {
        this.chorusInfoDelegate.setValue(chorusInfo);
    }

    public OpenChorusContent() {
        super(IOpenChorusContentBridge.class);
        this.chorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_chorus_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("chorus_info", 1, new C21247617yh("webcast.data.ChorusInfo"), AFLambdaS301S0000000_5.get$arr$(2001));
        meta_chorus_info = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenChorusContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OpenChorusContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(OpenChorusContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenChorusContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.chorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_chorus_info, null);
        getDataNode().initWith(reader, META);
    }
}
