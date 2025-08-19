package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C07WH;
import X.C09OH;
import X.C09OI;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GiftConsumeRemindMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GiftConsumeRemindMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IGiftConsumeRemindMessage>, IGiftConsumeRemindMessage {
    public static final C09OI Companion = new C09OI();
    public static final InterfaceC21248117ym<GiftConsumeRemindMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_lynx_param;
    public static final InterfaceC21252217zR meta_lynx_schema;
    public static final InterfaceC21252217zR meta_remind_type;

    @SerializedName("lynx_param")
    public LynxParam _lynxParam;

    @SerializedName("lynx_schema")
    public String _lynxSchema;

    @SerializedName("remind_type")
    public int _remindType;
    public final transient FlexModelDelegate<IGiftConsumeRemindMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage
    public LynxParam getLynxParam() {
        return this._lynxParam;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage
    public String getLynxSchema() {
        return this._lynxSchema;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage
    public int getRemindType() {
        return this._remindType;
    }

    public final LynxParam get_lynxParam() {
        return this._lynxParam;
    }

    public final String get_lynxSchema() {
        return this._lynxSchema;
    }

    public final int get_remindType() {
        return this._remindType;
    }

    public void setLynxParam(LynxParam lynxParam) {
        Intrinsics.checkNotNullParameter(lynxParam, "<set-?>");
        this._lynxParam = lynxParam;
    }

    public void setLynxSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._lynxSchema = str;
    }

    public void setRemindType(int i) {
        this._remindType = i;
    }

    public final void set_lynxParam(LynxParam value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._lynxParam = value;
    }

    public final void set_lynxSchema(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._lynxSchema = value;
    }

    public final void set_remindType(int i) {
        this._remindType = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGiftConsumeRemindMessage> getDelegate() {
        return this.delegate;
    }

    @ProtoMessage("webcast.im.LynxParam")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LynxParam extends FlexModelBase<IGiftConsumeRemindMessage.ILynxParam> implements IGiftConsumeRemindMessage.ILynxParam, InterfaceC2508409lX, C07WH {
        public static final C09OH Companion = new C09OH();
        public static final InterfaceC21248117ym<LynxParam> META;
        public static final InterfaceC21252217zR meta_expire_day_text;
        public static final InterfaceC21252217zR meta_main_text;
        public static final InterfaceC21252217zR meta_style;
        public static final InterfaceC21252217zR meta_sub_text;

        @SerializedName("expire_day_text")
        public String expireDayText;

        @SerializedName("main_text")
        public String mainText;

        @SerializedName("sub_text")
        public String subText;

        @SerializedName("style")
        public int type;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LynxParam(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage.ILynxParam
        public String getExpireDayText() {
            return (String) getDataNode().get(meta_expire_day_text, "7天内不提醒");
        }

        @Override // com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage.ILynxParam
        public String getMainText() {
            return (String) getDataNode().get(meta_main_text, "今日消费已达设置额，要理性消费哦~");
        }

        @Override // com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage.ILynxParam
        public String getSubText() {
            return (String) getDataNode().get(meta_sub_text, "已有80%用户开启智能提醒，智能提醒更懂你");
        }

        @Override // com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage.ILynxParam
        public int getType() {
            return ((Integer) getDataNode().get(meta_style, 0)).intValue();
        }

        public void setExpireDayText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_expire_day_text, str);
        }

        public void setMainText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_main_text, str);
        }

        public void setSubText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_sub_text, str);
        }

        public void setType(int i) {
            getDataNode().set(meta_style, Integer.valueOf(i));
        }

        public LynxParam() {
            super(IGiftConsumeRemindMessage.ILynxParam.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("style", 1, C260330A2a.LIZJ, null);
            meta_style = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("main_text", 2, c260390A2g, null);
            meta_main_text = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("expire_day_text", 3, c260390A2g, null);
            meta_expire_day_text = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("sub_text", 4, c260390A2g, null);
            meta_sub_text = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LynxParam.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LynxParam");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            META = new C21247817yj(LynxParam.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    public GiftConsumeRemindMessage() {
        this.type = MessageType.GIFT_CONSUMER_REMAIN_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGiftConsumeRemindMessage.class, this);
        this._lynxSchema = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Frevenue_consume_calm_douyin%2Fpages%2Fcalm_warning%2Ftemplate.js&gravity=bottom&type=popup&rate_height=394";
        this._lynxParam = new LynxParam();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("lynx_schema", 2, C260390A2g.LIZJ, null);
        meta_lynx_schema = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("lynx_param", 3, new C21247617yh("webcast.im.LynxParam"), AFLambdaS301S0000000_5.get$arr$(1507));
        meta_lynx_param = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("remind_type", 4, C260330A2a.LIZJ, null);
        meta_remind_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1506));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftConsumeRemindMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftConsumeRemindMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GiftConsumeRemindMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftConsumeRemindMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftConsumeRemindMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftConsumeRemindMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GIFT_CONSUMER_REMAIN_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGiftConsumeRemindMessage.class, this);
        this._lynxSchema = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Frevenue_consume_calm_douyin%2Fpages%2Fcalm_warning%2Ftemplate.js&gravity=bottom&type=popup&rate_height=394";
        this._lynxParam = new LynxParam();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
