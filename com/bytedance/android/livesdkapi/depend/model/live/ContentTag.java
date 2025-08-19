package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C261870A7y;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.Appearance.ContentTag")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ContentTag extends FlexModelBase<IContentTag> implements IContentTag, InterfaceC2508409lX, C07WH {
    public static final C261870A7y Companion = new C261870A7y();
    public static final InterfaceC21248117ym<ContentTag> META;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("text")
    public String text;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentTag(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IContentTag
    public String getText() {
        return (String) getDataNode().get(meta_text, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IContentTag
    public void setText(String str) {
        getDataNode().set(meta_text, str);
    }

    public ContentTag() {
        super(IContentTag.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("text", 1, C260390A2g.LIZJ, null);
        meta_text = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ContentTag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Appearance.ContentTag");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(ContentTag.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
