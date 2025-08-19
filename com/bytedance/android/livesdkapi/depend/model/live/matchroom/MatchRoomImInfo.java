package com.bytedance.android.livesdkapi.depend.model.live.matchroom;

import X.C0A89;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class MatchRoomImInfo implements InterfaceC2508409lX {
    public static final C0A89 Companion = new C0A89();
    public static final InterfaceC21248117ym<MatchRoomImInfo> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("icon")
    public IImageModel _icon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String _title;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchRoomImInfo(ProtoReader reader) {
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

    public final IImageModel getIcon() {
        return this._icon;
    }

    public final String getTitle() {
        return this._title;
    }

    public final IImageModel get_icon() {
        return this._icon;
    }

    public final String get_title() {
        return this._title;
    }

    public final void setIcon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void set_icon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public final void set_title(String str) {
        this._title = str;
    }

    public MatchRoomImInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3081));
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, C260390A2g.LIZJ, null);
        meta_title = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchRoomImInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchRoomImInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(MatchRoomImInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
