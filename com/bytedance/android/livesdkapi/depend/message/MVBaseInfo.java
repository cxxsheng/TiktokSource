package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2562909uK;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MVBaseInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MVBaseInfo extends FlexModelBase<IMVBaseInfo> implements IMVBaseInfo, InterfaceC2508409lX, C07WH {
    public static final C2562909uK Companion = new C2562909uK();
    public static final InterfaceC21248117ym<MVBaseInfo> META;
    public static final InterfaceC21252217zR meta_cover_url;
    public static final InterfaceC21252217zR meta_download_addr;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_vid;

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("download_addr")
    public final IMVUrlStruct downloadAddr;
    public CachedModelProperty<IMVUrlStruct> downloadAddrDelegate;

    @SerializedName("duration")
    public final int duration;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("vid")
    public final String vid;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo
    public String getCoverUrl() {
        return (String) getDataNode().get(meta_cover_url, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo
    public IMVUrlStruct getDownloadAddr() {
        return this.downloadAddrDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo
    public int getDuration() {
        return ((Integer) getDataNode().get(meta_duration, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo
    public String getTitle() {
        return (String) getDataNode().get(meta_title, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo
    public String getVid() {
        return (String) getDataNode().get(meta_vid, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo
    public void setCoverUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_cover_url, str);
    }

    public MVBaseInfo() {
        super(IMVBaseInfo.class);
        InterfaceC21252217zR interfaceC21252217zR = meta_download_addr;
        this.downloadAddrDelegate = new CachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new MVUrlStruct());
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("vid", 1, c260390A2g, null);
        meta_vid = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cover_url", 2, c260390A2g, null);
        meta_cover_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("duration", 4, C260330A2a.LIZJ, null);
        meta_duration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("download_addr", 5, new C21247617yh("webcast.data.MVUrlStruct"), AFLambdaS301S0000000_5.get$arr$(2424));
        meta_download_addr = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MVBaseInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MVBaseInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(MVBaseInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MVBaseInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        InterfaceC21252217zR interfaceC21252217zR = meta_download_addr;
        this.downloadAddrDelegate = new CachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new MVUrlStruct());
        getDataNode().initWith(reader, META);
    }
}
