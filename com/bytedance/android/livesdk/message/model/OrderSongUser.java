package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2521209nb;
import X.C260390A2g;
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

@ProtoMessage("webcast.data.OrderSongUser")
/* loaded from: classes51.dex */
public final class OrderSongUser implements InterfaceC2508409lX {
    public static final C2521209nb Companion = new C2521209nb();
    public static final InterfaceC21248117ym<OrderSongUser> META;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_open_id;

    @SerializedName("avatar_thumb")
    public ImageModel _avatarThumb;

    @SerializedName("id")
    public Long _id;

    @SerializedName("nickname")
    public String _nickname;

    @SerializedName("open_id")
    public String _openId;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderSongUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final ImageModel getAvatarThumb() {
        return this._avatarThumb;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Long getId() {
        return this._id;
    }

    public final String getNickname() {
        return this._nickname;
    }

    public final String getOpenId() {
        return this._openId;
    }

    public final ImageModel get_avatarThumb() {
        return this._avatarThumb;
    }

    public final Long get_id() {
        return this._id;
    }

    public final String get_nickname() {
        return this._nickname;
    }

    public final String get_openId() {
        return this._openId;
    }

    public final void set_avatarThumb(ImageModel imageModel) {
        this._avatarThumb = imageModel;
    }

    public final void set_id(Long l) {
        this._id = l;
    }

    public final void set_nickname(String str) {
        this._nickname = str;
    }

    public final void set_openId(String str) {
        this._openId = str;
    }

    public OrderSongUser() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("nickname", 2, c260390A2g, null);
        meta_nickname = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("avatar_thumb", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2030));
        meta_avatar_thumb = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OrderSongUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OrderSongUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(OrderSongUser.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
