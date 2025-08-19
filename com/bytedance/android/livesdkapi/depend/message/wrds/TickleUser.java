package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263660AEv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewPromotionSyncData.TickleUser")
/* loaded from: classes51.dex */
public final class TickleUser implements InterfaceC2508409lX {
    public static final C263660AEv Companion = new C263660AEv();
    public static final InterfaceC21248117ym<TickleUser> META;
    public static final InterfaceC21252217zR meta_action_name;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_preview_reach_text;

    @SerializedName("action_name")
    public String _actionName;

    @SerializedName("icon")
    public ImageModel _icon;

    @SerializedName("preview_reach_text")
    public String _reachText;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TickleUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getActionName() {
        return this._actionName;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ImageModel getIcon() {
        return this._icon;
    }

    public final String getReachText() {
        return this._reachText;
    }

    public final String get_actionName() {
        return this._actionName;
    }

    public final ImageModel get_icon() {
        return this._icon;
    }

    public final String get_reachText() {
        return this._reachText;
    }

    public final void setActionName(String str) {
        this._actionName = str;
    }

    public final void setIcon(ImageModel imageModel) {
        this._icon = imageModel;
    }

    public final void setReachText(String str) {
        this._reachText = str;
    }

    public final void set_actionName(String str) {
        this._actionName = str;
    }

    public final void set_icon(ImageModel imageModel) {
        this._icon = imageModel;
    }

    public final void set_reachText(String str) {
        this._reachText = str;
    }

    public TickleUser() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TickleUser(icon=");
        sb.append(getIcon());
        sb.append(", actionName=");
        sb.append(getActionName());
        sb.append(", reachText=");
        sb.append(getReachText());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2488));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("action_name", 2, c260390A2g, null);
        meta_action_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("preview_reach_text", 3, c260390A2g, null);
        meta_preview_reach_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TickleUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewPromotionSyncData.TickleUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(TickleUser.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
