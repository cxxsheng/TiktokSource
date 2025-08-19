package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C263690AEy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomFeedData.FollowTopAppearance")
/* loaded from: classes51.dex */
public final class FollowTopAppearance implements InterfaceC2508409lX {
    public static final C263690AEy Companion = new C263690AEy();
    public static final InterfaceC21248117ym<FollowTopAppearance> META;
    public static final InterfaceC21252217zR meta_cut_position;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_style;

    @SerializedName("cut_position")
    public StreamCutPosition _cutPosition;

    @SerializedName("image")
    public ImageModel _image;

    @SerializedName("style")
    public int _style;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FollowTopAppearance(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final StreamCutPosition getCutPosition() {
        return this._cutPosition;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ImageModel getImage() {
        return this._image;
    }

    public final int getStyle() {
        return this._style;
    }

    public final StreamCutPosition get_cutPosition() {
        return this._cutPosition;
    }

    public final ImageModel get_image() {
        return this._image;
    }

    public final int get_style() {
        return this._style;
    }

    public final void set_cutPosition(StreamCutPosition streamCutPosition) {
        this._cutPosition = streamCutPosition;
    }

    public final void set_image(ImageModel imageModel) {
        this._image = imageModel;
    }

    public final void set_style(int i) {
        this._style = i;
    }

    public FollowTopAppearance() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("style", 1, C260330A2a.LIZJ, null);
        meta_style = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cut_position", 2, new C21247617yh("webcast.data.RoomFeedData.StreamCutPosition"), AFLambdaS301S0000000_5.get$arr$(2548));
        meta_cut_position = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2549));
        meta_image = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FollowTopAppearance.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.FollowTopAppearance");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(FollowTopAppearance.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
