package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AF0;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomFeedData")
/* loaded from: classes51.dex */
public final class RoomFeedData implements InterfaceC2508409lX {
    public static final C0AF0 Companion = new C0AF0();
    public static final InterfaceC21248117ym<RoomFeedData> META;
    public static final InterfaceC21252217zR meta_cut_position;
    public static final InterfaceC21252217zR meta_drawer_config;
    public static final InterfaceC21252217zR meta_follow_top_appearance;
    public static final InterfaceC21252217zR meta_module_title;
    public static final InterfaceC21252217zR meta_relation_label;

    @SerializedName("cut_position")
    public StreamCutPosition _cutPosition;

    @SerializedName("drawer_config")
    public DrawerConfig _drawerConfig;

    @SerializedName("follow_top_appearance")
    public FollowTopAppearance _followTopAppearance;

    @SerializedName("module_title")
    public String _moduleTitle;

    @SerializedName("relation_label")
    public LabelInfo _relationLabel;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final StreamCutPosition getCutPosition() {
        return this._cutPosition;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final DrawerConfig getDrawerConfig() {
        return this._drawerConfig;
    }

    public final FollowTopAppearance getFollowTopAppearance() {
        return this._followTopAppearance;
    }

    public final String getModuleTitle() {
        return this._moduleTitle;
    }

    public final LabelInfo getRelationLabel() {
        return this._relationLabel;
    }

    public final StreamCutPosition get_cutPosition() {
        return this._cutPosition;
    }

    public final DrawerConfig get_drawerConfig() {
        return this._drawerConfig;
    }

    public final FollowTopAppearance get_followTopAppearance() {
        return this._followTopAppearance;
    }

    public final String get_moduleTitle() {
        return this._moduleTitle;
    }

    public final LabelInfo get_relationLabel() {
        return this._relationLabel;
    }

    public final void setCutPosition(StreamCutPosition streamCutPosition) {
        this._cutPosition = streamCutPosition;
    }

    public final void setDrawerConfig(DrawerConfig drawerConfig) {
        this._drawerConfig = drawerConfig;
    }

    public final void setModuleTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._moduleTitle = str;
    }

    public final void set_cutPosition(StreamCutPosition streamCutPosition) {
        this._cutPosition = streamCutPosition;
    }

    public final void set_drawerConfig(DrawerConfig drawerConfig) {
        this._drawerConfig = drawerConfig;
    }

    public final void set_followTopAppearance(FollowTopAppearance followTopAppearance) {
        this._followTopAppearance = followTopAppearance;
    }

    public final void set_moduleTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._moduleTitle = value;
    }

    public final void set_relationLabel(LabelInfo labelInfo) {
        this._relationLabel = labelInfo;
    }

    public RoomFeedData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._moduleTitle = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("relation_label", 1, new C21247617yh("webcast.data.LabelInfo"), AFLambdaS301S0000000_5.get$arr$(2675));
        meta_relation_label = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("follow_top_appearance", 2, new C21247617yh("webcast.data.RoomFeedData.FollowTopAppearance"), AFLambdaS301S0000000_5.get$arr$(2674));
        meta_follow_top_appearance = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("cut_position", 3, new C21247617yh("webcast.data.RoomFeedData.StreamCutPosition"), AFLambdaS301S0000000_5.get$arr$(2672));
        meta_cut_position = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("drawer_config", 4, new C21247617yh("webcast.data.RoomFeedData.DrawerConfig"), AFLambdaS301S0000000_5.get$arr$(2673));
        meta_drawer_config = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("module_title", 7, C260390A2g.LIZJ, null);
        meta_module_title = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomFeedData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(RoomFeedData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomFeedData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._moduleTitle = "";
        getDataNode().initWith(reader, META);
    }
}
