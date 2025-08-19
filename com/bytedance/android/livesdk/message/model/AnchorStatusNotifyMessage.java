package com.bytedance.android.livesdk.message.model;

import X.C09V6;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2405509Ny;
import X.C2422809Up;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.RealtimeStatusNotifyMessage")
/* loaded from: classes51.dex */
public final class AnchorStatusNotifyMessage extends BaseLiveMessage implements Serializable, InterfaceC2508409lX {
    public static final C2405509Ny Companion = new C2405509Ny();
    public static final InterfaceC21248117ym<AnchorStatusNotifyMessage> META;
    public static final InterfaceC21252217zR meta_bar_message;
    public static final InterfaceC21252217zR meta_bar_style;
    public static final InterfaceC21252217zR meta_biz_message;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_schema_url;
    public static final InterfaceC21252217zR meta_show_type;
    public static final InterfaceC21252217zR meta_suggest;

    @SerializedName("bar_message")
    public C2422809Up _barMessage;

    @SerializedName("bar_style")
    public BarStyle _barStyle;

    @SerializedName("biz_message")
    public C09V6 _bizMessage;

    @SerializedName("schema_url")
    public String _schemaUrl;

    @SerializedName("show_type")
    public int _showType;

    @SerializedName("suggest")
    public RealtimeSuggest _suggest;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final C2422809Up getBarMessage() {
        return this._barMessage;
    }

    public final BarStyle getBarStyle() {
        return this._barStyle;
    }

    public final C09V6 getBizMessage() {
        return this._bizMessage;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getSchemaUrl() {
        return this._schemaUrl;
    }

    public final int getShowType() {
        return this._showType;
    }

    public final RealtimeSuggest getSuggest() {
        return this._suggest;
    }

    public final C2422809Up get_barMessage() {
        return this._barMessage;
    }

    public final BarStyle get_barStyle() {
        return this._barStyle;
    }

    public final C09V6 get_bizMessage() {
        return this._bizMessage;
    }

    public final String get_schemaUrl() {
        return this._schemaUrl;
    }

    public final int get_showType() {
        return this._showType;
    }

    public final RealtimeSuggest get_suggest() {
        return this._suggest;
    }

    public final void setBarMessage(C2422809Up c2422809Up) {
        this._barMessage = c2422809Up;
    }

    public final void setBarStyle(BarStyle barStyle) {
        this._barStyle = barStyle;
    }

    public final void setBizMessage(C09V6 c09v6) {
        this._bizMessage = c09v6;
    }

    public final void setSchemaUrl(String str) {
        this._schemaUrl = str;
    }

    public final void setShowType(int i) {
        this._showType = i;
    }

    public final void setSuggest(RealtimeSuggest realtimeSuggest) {
        this._suggest = realtimeSuggest;
    }

    public final void set_barMessage(C2422809Up c2422809Up) {
        this._barMessage = c2422809Up;
    }

    public final void set_barStyle(BarStyle barStyle) {
        this._barStyle = barStyle;
    }

    public final void set_bizMessage(C09V6 c09v6) {
        this._bizMessage = c09v6;
    }

    public final void set_schemaUrl(String str) {
        this._schemaUrl = str;
    }

    public final void set_showType(int i) {
        this._showType = i;
    }

    public final void set_suggest(RealtimeSuggest realtimeSuggest) {
        this._suggest = realtimeSuggest;
    }

    public AnchorStatusNotifyMessage() {
        this.type = MessageType.ANCHOR_STATUS_SUGGEST_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final boolean isBarType() {
        if (getShowType() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isSuggestType() {
        if (getShowType() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isSuggestLegal() {
        String str;
        RealtimeSuggest suggest = getSuggest();
        if (suggest != null && (str = suggest.c) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            RealtimeSuggest suggest2 = getSuggest();
            Integer numValueOf = null;
            if (suggest2 != null && Integer.valueOf(suggest2.e) != null) {
                RealtimeSuggest suggest3 = getSuggest();
                if (suggest3 != null) {
                    numValueOf = Integer.valueOf(suggest3.e);
                }
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("suggest", 2, new C21247617yh("webcast.im.RealtimeSuggest"), AFLambdaS301S0000000_5.get$arr$(1296));
        meta_suggest = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("biz_message", 3, new C21247617yh("webcast.im.BizMessage"), AFLambdaS301S0000000_5.get$arr$(1294));
        meta_biz_message = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bar_message", 4, new C21247617yh("webcast.im.BarMessage"), AFLambdaS301S0000000_5.get$arr$(1292));
        meta_bar_message = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("show_type", 6, C260330A2a.LIZJ, null);
        meta_show_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bar_style", 7, new C21247617yh("webcast.im.BarStyle"), AFLambdaS301S0000000_5.get$arr$(1293));
        meta_bar_style = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("schema_url", 8, C260390A2g.LIZJ, null);
        meta_schema_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1295));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorStatusNotifyMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RealtimeStatusNotifyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(AnchorStatusNotifyMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorStatusNotifyMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ANCHOR_STATUS_SUGGEST_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
