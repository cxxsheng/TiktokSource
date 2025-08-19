package com.bytedance.android.livesdk.message.model;

import X.C09PK;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260050A0y;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RoomHighlightAreaContainerMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C09PK Companion = new C09PK();
    public static final InterfaceC21248117ym<RoomHighlightAreaContainerMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_highlight_area_container;
    public static final InterfaceC21252217zR meta_public_area_common;

    @SerializedName("highlight_area_container")
    public C260050A0y _highlightAreaContainer;

    @SerializedName("public_area_common")
    public PublicAreaCommon _publicAreaCommon;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final C260050A0y getHighlightAreaContainer() {
        return this._highlightAreaContainer;
    }

    public final PublicAreaCommon getPublicAreaCommon() {
        return this._publicAreaCommon;
    }

    public final C260050A0y get_highlightAreaContainer() {
        return this._highlightAreaContainer;
    }

    public final PublicAreaCommon get_publicAreaCommon() {
        return this._publicAreaCommon;
    }

    public final void setHighlightAreaContainer(C260050A0y c260050A0y) {
        this._highlightAreaContainer = c260050A0y;
    }

    public final void setPublicAreaCommon(PublicAreaCommon publicAreaCommon) {
        this._publicAreaCommon = publicAreaCommon;
    }

    public final void set_highlightAreaContainer(C260050A0y c260050A0y) {
        this._highlightAreaContainer = c260050A0y;
    }

    public final void set_publicAreaCommon(PublicAreaCommon publicAreaCommon) {
        this._publicAreaCommon = publicAreaCommon;
    }

    public RoomHighlightAreaContainerMessage() {
        this.type = MessageType.ROOM_HIGHLIGHT_AREA_CONTAINER_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("highlight_area_container", 2, new C21247617yh("webcast.data.HighlightAreaContainer"), AFLambdaS301S0000000_5.get$arr$(2120));
        meta_highlight_area_container = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("public_area_common", 3, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2121));
        meta_public_area_common = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2119));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomHighlightAreaContainerMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomHighlightAreaContainerMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomHighlightAreaContainerMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomHighlightAreaContainerMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ROOM_HIGHLIGHT_AREA_CONTAINER_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
