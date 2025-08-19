package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0ACY;
import X.C0ACZ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerRTCActionContent extends FlexModelBase<ILinkerRTCActionContent> implements ILinkerRTCActionContent, InterfaceC2508409lX, C07WH {
    public static final C0ACY Companion = new C0ACY();
    public static final InterfaceC21248117ym<LinkerRTCActionContent> META;
    public static final InterfaceC21252217zR meta_join_rtc_content;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName("type")
    public int actionType;

    @SerializedName("join_rtc_content")
    public ILinkerRTCActionJoinRTCContent joinRtcContent;
    public NullableCachedModelProperty<ILinkerRTCActionJoinRTCContent> joinRtcContentDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent
    public int getActionType() {
        return ((Integer) getDataNode().get(meta_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent
    public ILinkerRTCActionJoinRTCContent getJoinRtcContent() {
        return this.joinRtcContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent
    public void setActionType(int i) {
        getDataNode().set(meta_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent
    public void setJoinRtcContent(ILinkerRTCActionJoinRTCContent iLinkerRTCActionJoinRTCContent) {
        this.joinRtcContentDelegate.setValue(iLinkerRTCActionJoinRTCContent);
    }

    public static final Type meta_join_rtc_content$_anonymous_() {
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        return C0ACZ.LJFF;
    }

    public LinkerRTCActionContent() {
        super(ILinkerRTCActionContent.class);
        this.joinRtcContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_join_rtc_content, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("join_rtc_content", 2, new C21247617yh("webcast.im.LinkerRTCActionJoinRTCContent"), new AObjectS15S0000000_5(402));
        meta_join_rtc_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerRTCActionContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerRTCActionContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkerRTCActionContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerRTCActionContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.joinRtcContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_join_rtc_content, null);
        getDataNode().initWith(reader, META);
    }
}
