package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AF4;
import X.C1607300ror;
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
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LiveStatusInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LiveStatusInfo extends FlexModelBase<ILiveStatusInfo> implements ILiveStatusInfo, InterfaceC2508409lX, C07WH {
    public static final C0AF4 Companion = new C0AF4();
    public static final InterfaceC21248117ym<LiveStatusInfo> META;
    public static final InterfaceC21252217zR meta_live_notify_light;
    public static final InterfaceC21252217zR meta_live_status;
    public static final InterfaceC21252217zR meta_live_user;
    public static final InterfaceC21252217zR meta_preview_text;

    @SerializedName("live_notify_light")
    public Map<Integer, ? extends ImageModel> liveNotifyLight;

    @SerializedName("live_status")
    public int liveStatus;

    @SerializedName("live_user")
    public User liveUser;
    public NullableCachedModelProperty<User> liveUserDelegate;

    @SerializedName("preview_text")
    public String previewText;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo
    public int getLiveStatus() {
        return ((Integer) getDataNode().get(meta_live_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo
    public User getLiveUser() {
        return this.liveUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo
    public String getPreviewText() {
        return (String) getDataNode().get(meta_preview_text, "");
    }

    public void setLiveNotifyLight(Map<Integer, ? extends ImageModel> map) {
        getDataNode().set(meta_live_notify_light, map);
    }

    public void setLiveStatus(int i) {
        getDataNode().set(meta_live_status, Integer.valueOf(i));
    }

    public void setLiveUser(User user) {
        this.liveUserDelegate.setValue(user);
    }

    public void setPreviewText(String str) {
        getDataNode().set(meta_preview_text, str);
    }

    public LiveStatusInfo() {
        super(ILiveStatusInfo.class);
        this.liveUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_live_user, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo
    public Map<Integer, ImageModel> getLiveNotifyLight() {
        return (Map) getDataNode().get(meta_live_notify_light, new LinkedHashMap());
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("live_status", 1, c260330A2a, null);
        meta_live_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2573));
        meta_live_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_notify_light", 3, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(2572));
        meta_live_notify_light = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("preview_text", 4, C260390A2g.LIZJ, null);
        meta_preview_text = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveStatusInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LiveStatusInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LiveStatusInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveStatusInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.liveUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_live_user, null);
        getDataNode().initWith(reader, META);
    }
}
