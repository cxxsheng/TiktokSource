package com.bytedance.android.livesdkapi.depend.message;

import X.C0AIG;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class TagDressPageItem implements InterfaceC2508409lX {
    public static final C0AIG Companion = new C0AIG();
    public static final InterfaceC21248117ym<TagDressPageItem> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_mic_pos_tag_info;

    @SerializedName("common")
    public DressPageItemCommon common;
    public transient FlexDataNode dataNode;

    @SerializedName("mic_pos_tag_info")
    public MicPosTagInfo micPosTagInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TagDressPageItem(ProtoReader reader) {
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

    public static final Type meta_common$_anonymous_() {
        DressPageItemCommon.Companion.getClass();
        return DressPageItemCommon.META;
    }

    public static final Type meta_mic_pos_tag_info$_anonymous_$0() {
        MicPosTagInfo.Companion.getClass();
        return MicPosTagInfo.META;
    }

    public TagDressPageItem() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.data.DressPageItemCommon"), new AObjectS15S0000000_5(331));
        meta_common = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("mic_pos_tag_info", 2, new C21247617yh("webcast.data.MicPosTagInfo"), new AObjectS15S0000000_5(333));
        meta_mic_pos_tag_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TagDressPageItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TagDressPageItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(TagDressPageItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
