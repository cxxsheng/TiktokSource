package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AB0;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class VSItemBar implements InterfaceC2508409lX {
    public static final C0AB0 Companion = new C0AB0();
    public static final InterfaceC21248117ym<VSItemBar> META;
    public static final InterfaceC21252217zR meta_collection_id;
    public static final InterfaceC21252217zR meta_content_type;
    public static final InterfaceC21252217zR meta_detail;
    public static final InterfaceC21252217zR meta_icon_dark;
    public static final InterfaceC21252217zR meta_icon_light;
    public static final InterfaceC21252217zR meta_seperator;
    public static final InterfaceC21252217zR meta_tab_id;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_watch_info_heat;
    public static final InterfaceC21252217zR meta_watch_info_pv;

    @SerializedName("collection_id")
    public long collectionId;

    @SerializedName("content_type")
    public String contentType;
    public transient FlexDataNode dataNode;

    @SerializedName("detail")
    public String detail;

    @SerializedName("icon_dark")
    public IImageModel iconDark;

    @SerializedName("icon_light")
    public IImageModel iconLight;

    @SerializedName("seperator")
    public String seperator;

    @SerializedName("tab_id")
    public int tabId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("watch_info_heat")
    public String watchInfoHeat;

    @SerializedName("watch_info_pv")
    public long watchPv;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public VSItemBar() {
        this.title = "";
        this.seperator = "";
        this.detail = "";
        this.watchInfoHeat = "";
        this.contentType = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon_dark", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2986));
        meta_icon_dark = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon_light", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2987));
        meta_icon_light = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("seperator", 4, c260390A2g, null);
        meta_seperator = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("detail", 5, c260390A2g, null);
        meta_detail = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("watch_info_pv", 6, c0a2z, null);
        meta_watch_info_pv = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("watch_info_heat", 7, c260390A2g, null);
        meta_watch_info_heat = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("collection_id", 8, c0a2z, null);
        meta_collection_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("tab_id", 9, C260330A2a.LIZJ, null);
        meta_tab_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("content_type", 10, c260390A2g, null);
        meta_content_type = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk9, c21247917yk, c21247917yk10, c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk5, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSItemBar.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSItemBar");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(VSItemBar.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSItemBar(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.title = "";
        this.seperator = "";
        this.detail = "";
        this.watchInfoHeat = "";
        this.contentType = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
