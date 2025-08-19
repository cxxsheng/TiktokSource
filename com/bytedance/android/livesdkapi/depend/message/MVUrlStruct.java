package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2563009uL;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MVUrlStruct extends FlexModelBase<IMVUrlStruct> implements IMVUrlStruct, InterfaceC2508409lX, C07WH {
    public static final C2563009uL Companion = new C2563009uL();
    public static final InterfaceC21248117ym<MVUrlStruct> META;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_key;
    public static final InterfaceC21252217zR meta_url_list;
    public static final InterfaceC21252217zR meta_width;

    @SerializedName("height")
    public long height;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_key")
    public String urlKey;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public long width;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MVUrlStruct(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public long getHeight() {
        return ((Long) getDataNode().get(meta_height, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public String getUri() {
        return (String) getDataNode().get(meta_uri, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public String getUrlKey() {
        return (String) getDataNode().get(meta_url_key, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public long getWidth() {
        return ((Long) getDataNode().get(meta_width, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public void setHeight(long j) {
        getDataNode().set(meta_height, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public void setUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_uri, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public void setUrlKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_url_key, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public void setUrlList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getDataNode().set(meta_url_list, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public void setWidth(long j) {
        getDataNode().set(meta_width, Long.valueOf(j));
    }

    public MVUrlStruct() {
        super(IMVUrlStruct.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct
    public List<String> getUrlList() {
        return (List) getDataNode().get(meta_url_list, CollectionsKt__CollectionsKt.emptyList());
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("uri", 1, c260390A2g, null);
        meta_uri = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("url_list", 2, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("width", 3, c0a2z, null);
        meta_width = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("height", 4, c0a2z, null);
        meta_height = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("url_key", 5, c260390A2g, null);
        meta_url_key = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MVUrlStruct.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MVUrlStruct");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(MVUrlStruct.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
