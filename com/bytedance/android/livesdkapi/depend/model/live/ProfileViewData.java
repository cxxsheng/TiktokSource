package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C264560AIh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.Text__ProtoDecoder;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ProfileViewData")
/* loaded from: classes51.dex */
public final class ProfileViewData implements InterfaceC2508409lX {
    public static final C264560AIh Companion = new C264560AIh();
    public static final InterfaceC21248117ym<ProfileViewData> META;
    public static final InterfaceC21252217zR meta_show_duration;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("show_duration")
    public long _showDuration;

    @SerializedName("source")
    public int _source;

    @SerializedName("sub_title")
    public Text _subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Text _title;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileViewData(ProtoReader reader) {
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

    public final long getShowDuration() {
        return this._showDuration;
    }

    public final int getSource() {
        return this._source;
    }

    public final Text getSubTitle() {
        return this._subTitle;
    }

    public final Text getTitle() {
        return this._title;
    }

    public final long get_showDuration() {
        return this._showDuration;
    }

    public final int get_source() {
        return this._source;
    }

    public final Text get_subTitle() {
        return this._subTitle;
    }

    public final Text get_title() {
        return this._title;
    }

    public final void setShowDuration(long j) {
        this._showDuration = j;
    }

    public final void setSource(int i) {
        this._source = i;
    }

    public final void setSubTitle(Text text) {
        this._subTitle = text;
    }

    public final void setTitle(Text text) {
        this._title = text;
    }

    public final void set_showDuration(long j) {
        this._showDuration = j;
    }

    public final void set_source(int i) {
        this._source = i;
    }

    public final void set_subTitle(Text text) {
        this._subTitle = text;
    }

    public final void set_title(Text text) {
        this._title = text;
    }

    public static final Type meta_sub_title$_anonymous_$0() {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Type meta_title$_anonymous_() {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public ProfileViewData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 2, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(419));
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_title", 3, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(421));
        meta_sub_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_duration", 4, C0A2Z.LIZJ, null);
        meta_show_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("source", 5, C260330A2a.LIZJ, null);
        meta_source = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProfileViewData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProfileViewData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileViewData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
