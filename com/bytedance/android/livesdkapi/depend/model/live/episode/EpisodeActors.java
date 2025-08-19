package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262560AAp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class EpisodeActors implements InterfaceC2508409lX {
    public static final C262560AAp Companion = new C262560AAp();
    public static final InterfaceC21248117ym<EpisodeActors> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_label;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_verify_type;

    @SerializedName("avatar")
    public IImageModel _avatar;

    @SerializedName("label")
    public String _label;

    @SerializedName("name")
    public String _name;

    @SerializedName("user_id")
    public int _userId;

    @SerializedName("verify_type")
    public int _verifyType;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpisodeActors(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final IImageModel getAvatar() {
        return this._avatar;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getLabel() {
        return this._label;
    }

    public final String getName() {
        return this._name;
    }

    public final int getUserId() {
        return this._userId;
    }

    public final int getVerifyType() {
        return this._verifyType;
    }

    public final IImageModel get_avatar() {
        return this._avatar;
    }

    public final String get_label() {
        return this._label;
    }

    public final String get_name() {
        return this._name;
    }

    public final int get_userId() {
        return this._userId;
    }

    public final int get_verifyType() {
        return this._verifyType;
    }

    public final void setAvatar(IImageModel iImageModel) {
        this._avatar = iImageModel;
    }

    public final void set_avatar(IImageModel iImageModel) {
        this._avatar = iImageModel;
    }

    public final void set_label(String str) {
        this._label = str;
    }

    public final void set_name(String str) {
        this._name = str;
    }

    public final void set_userId(int i) {
        this._userId = i;
    }

    public final void set_verifyType(int i) {
        this._verifyType = i;
    }

    public EpisodeActors() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("avatar", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2838));
        meta_avatar = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("verify_type", 4, c0a2z, null);
        meta_verify_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("label", 5, c260390A2g, null);
        meta_label = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EpisodeActors.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodeActors");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(EpisodeActors.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
