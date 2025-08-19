package com.bytedance.android.livesdkapi.depend.message;

import X.C0A1E;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MatchCollectionMessage")
/* loaded from: classes51.dex */
public final class MatchCollectionMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C0A1E Companion = new C0A1E();
    public static final InterfaceC21248117ym<MatchCollectionMessage> META;
    public static final InterfaceC21252217zR meta_collection_item;
    public static final InterfaceC21252217zR meta_common;

    @SerializedName("collection_item")
    public CollectionItem _collectionItem;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final CollectionItem getCollectionItem() {
        return this._collectionItem;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final CollectionItem get_collectionItem() {
        return this._collectionItem;
    }

    public final void setCollectionItem(CollectionItem collectionItem) {
        this._collectionItem = collectionItem;
    }

    public final void set_collectionItem(CollectionItem collectionItem) {
        this._collectionItem = collectionItem;
    }

    public MatchCollectionMessage() {
        this.type = MessageType.MATCH_COLLECTION_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("collection_item", 2, new C21247617yh("webcast.data.CollectionItem"), AFLambdaS301S0000000_5.get$arr$(2429));
        meta_collection_item = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2430));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchCollectionMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MatchCollectionMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(MatchCollectionMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchCollectionMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.MATCH_COLLECTION_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
