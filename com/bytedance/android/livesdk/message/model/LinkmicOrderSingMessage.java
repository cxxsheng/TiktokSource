package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2407309Oq;
import X.C2407409Or;
import X.C2407509Os;
import X.C2407609Ot;
import X.C2407709Ou;
import X.C2407809Ov;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionToastContent;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingFinishContent;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingMVActionContent;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.model.interact.CurrentOrderSingItemV2;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.OrderSingMVInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicOrderSingMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicOrderSingMessage extends BaseLiveMessage implements ILinkmicOrderSingMessage, FlexModel.Delegated<ILinkmicOrderSingMessage> {
    public static final C2407809Ov Companion = new C2407809Ov();
    public static final InterfaceC21248117ym<LinkmicOrderSingMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_order_sing_action_content;
    public static final InterfaceC21252217zR meta_order_sing_action_toast_content;
    public static final InterfaceC21252217zR meta_order_sing_create_content;
    public static final InterfaceC21252217zR meta_order_sing_finish_content;
    public static final InterfaceC21252217zR meta_order_sing_mv_action_content;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int _messageType;

    @SerializedName("order_sing_action_content")
    public LinkmicOrderSingActionContent _orderSingActionContent;

    @SerializedName("order_sing_action_toast_content")
    public LinkmicOrderSingActionToastContent _orderSingActionToastContent;

    @SerializedName("order_sing_create_content")
    public LinkmicOrderSingCreateContent _orderSingCreateContent;

    @SerializedName("order_sing_finish_content")
    public LinkmicOrderSingFinishContent _orderSingFinishContent;

    @SerializedName("order_sing_mv_action_content")
    public LinkmicOrderSingMVActionContent _orderSingMVActionContent;
    public final transient FlexModelDelegate<ILinkmicOrderSingMessage> delegate;

    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage
    public int getMessageType() {
        return this._messageType;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage
    public LinkmicOrderSingActionContent getOrderSingActionContent() {
        return this._orderSingActionContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage
    public LinkmicOrderSingActionToastContent getOrderSingActionToastContent() {
        return this._orderSingActionToastContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage
    public LinkmicOrderSingCreateContent getOrderSingCreateContent() {
        return this._orderSingCreateContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage
    public LinkmicOrderSingFinishContent getOrderSingFinishContent() {
        return this._orderSingFinishContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage
    public LinkmicOrderSingMVActionContent getOrderSingMVActionContent() {
        return this._orderSingMVActionContent;
    }

    public final int get_messageType() {
        return this._messageType;
    }

    public final LinkmicOrderSingActionContent get_orderSingActionContent() {
        return this._orderSingActionContent;
    }

    public final LinkmicOrderSingActionToastContent get_orderSingActionToastContent() {
        return this._orderSingActionToastContent;
    }

    public final LinkmicOrderSingCreateContent get_orderSingCreateContent() {
        return this._orderSingCreateContent;
    }

    public final LinkmicOrderSingFinishContent get_orderSingFinishContent() {
        return this._orderSingFinishContent;
    }

    public final LinkmicOrderSingMVActionContent get_orderSingMVActionContent() {
        return this._orderSingMVActionContent;
    }

    public void setMessageType(int i) {
        this._messageType = i;
    }

    public void setOrderSingActionContent(LinkmicOrderSingActionContent linkmicOrderSingActionContent) {
        this._orderSingActionContent = linkmicOrderSingActionContent;
    }

    public void setOrderSingActionToastContent(LinkmicOrderSingActionToastContent linkmicOrderSingActionToastContent) {
        this._orderSingActionToastContent = linkmicOrderSingActionToastContent;
    }

    public void setOrderSingCreateContent(LinkmicOrderSingCreateContent linkmicOrderSingCreateContent) {
        this._orderSingCreateContent = linkmicOrderSingCreateContent;
    }

    public void setOrderSingFinishContent(LinkmicOrderSingFinishContent linkmicOrderSingFinishContent) {
        this._orderSingFinishContent = linkmicOrderSingFinishContent;
    }

    public void setOrderSingMVActionContent(LinkmicOrderSingMVActionContent linkmicOrderSingMVActionContent) {
        this._orderSingMVActionContent = linkmicOrderSingMVActionContent;
    }

    public final void set_messageType(int i) {
        this._messageType = i;
    }

    public final void set_orderSingActionContent(LinkmicOrderSingActionContent linkmicOrderSingActionContent) {
        this._orderSingActionContent = linkmicOrderSingActionContent;
    }

    public final void set_orderSingActionToastContent(LinkmicOrderSingActionToastContent linkmicOrderSingActionToastContent) {
        this._orderSingActionToastContent = linkmicOrderSingActionToastContent;
    }

    public final void set_orderSingCreateContent(LinkmicOrderSingCreateContent linkmicOrderSingCreateContent) {
        this._orderSingCreateContent = linkmicOrderSingCreateContent;
    }

    public final void set_orderSingFinishContent(LinkmicOrderSingFinishContent linkmicOrderSingFinishContent) {
        this._orderSingFinishContent = linkmicOrderSingFinishContent;
    }

    public final void set_orderSingMVActionContent(LinkmicOrderSingMVActionContent linkmicOrderSingMVActionContent) {
        this._orderSingMVActionContent = linkmicOrderSingMVActionContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicOrderSingMessage> getDelegate() {
        return this.delegate;
    }

    @ProtoMessage("webcast.im.LinkmicOrderSingActionToastContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicOrderSingActionToastContent extends FlexModelBase<ILinkmicOrderSingActionToastContent> implements ILinkmicOrderSingActionToastContent, InterfaceC2508409lX, C07WH {
        public static final C2407409Or Companion = new C2407409Or();
        public static final InterfaceC21248117ym<LinkmicOrderSingActionToastContent> META;
        public static final InterfaceC21252217zR meta_finish_sing_toast;
        public static final InterfaceC21252217zR meta_oder_sing_toast;
        public static final InterfaceC21252217zR meta_order_sing_action_toast;
        public static final InterfaceC21252217zR meta_start_sing_toast;

        @SerializedName("finish_sing_toast")
        public String finishSingToast;

        @SerializedName("oder_sing_toast")
        public String oderSingToast;

        @SerializedName("order_sing_action_toast")
        public String orderSingActionToast;

        @SerializedName("start_sing_toast")
        public String startSingToast;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicOrderSingActionToastContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionToastContent
        public String getFinishSingToast() {
            return (String) getDataNode().get(meta_finish_sing_toast, null);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionToastContent
        public String getOderSingToast() {
            return (String) getDataNode().get(meta_oder_sing_toast, null);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionToastContent
        public String getOrderSingActionToast() {
            return (String) getDataNode().get(meta_order_sing_action_toast, null);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionToastContent
        public String getStartSingToast() {
            return (String) getDataNode().get(meta_start_sing_toast, null);
        }

        public void setFinishSingToast(String str) {
            getDataNode().set(meta_finish_sing_toast, str);
        }

        public void setOderSingToast(String str) {
            getDataNode().set(meta_oder_sing_toast, str);
        }

        public void setOrderSingActionToast(String str) {
            getDataNode().set(meta_order_sing_action_toast, str);
        }

        public void setStartSingToast(String str) {
            getDataNode().set(meta_start_sing_toast, str);
        }

        public LinkmicOrderSingActionToastContent() {
            super(ILinkmicOrderSingActionToastContent.class);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("start_sing_toast", 1, c260390A2g, null);
            meta_start_sing_toast = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("finish_sing_toast", 2, c260390A2g, null);
            meta_finish_sing_toast = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("oder_sing_toast", 3, c260390A2g, null);
            meta_oder_sing_toast = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("order_sing_action_toast", 4, c260390A2g, null);
            meta_order_sing_action_toast = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingActionToastContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingActionToastContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            META = new C21247817yj(LinkmicOrderSingActionToastContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.LinkmicOrderSingCreateContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicOrderSingCreateContent extends FlexModelBase<ILinkmicOrderSingCreateContent> implements ILinkmicOrderSingCreateContent, InterfaceC2508409lX, C07WH {
        public static final C2407509Os Companion = new C2407509Os();
        public static final InterfaceC21248117ym<LinkmicOrderSingCreateContent> META;
        public static final InterfaceC21252217zR meta_ai_lyrics;
        public static final InterfaceC21252217zR meta_audition_gift_ids;
        public static final InterfaceC21252217zR meta_auto_enlarge;
        public static final InterfaceC21252217zR meta_gift_id;
        public static final InterfaceC21252217zR meta_gift_ids;
        public static final InterfaceC21252217zR meta_open_order_sing_toast;
        public static final InterfaceC21252217zR meta_show_gift_info;

        @SerializedName("ai_lyrics")
        public final boolean aiLyrics;

        @SerializedName("audition_gift_ids")
        public final List<Long> auditionGiftIds;

        @SerializedName("auto_enlarge")
        public boolean autoEnlarge;

        @SerializedName("gift_id")
        public int giftId;

        @SerializedName("gift_ids")
        public final List<Long> giftIds;
        public final int mode;

        @SerializedName("open_order_sing_toast")
        public String openOrderSingToast;

        @SerializedName("show_gift_info")
        public final Boolean showGiftInfo;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicOrderSingCreateContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getMode$annotations() {
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public boolean getAiLyrics() {
            return ((Boolean) getDataNode().get(meta_ai_lyrics, Boolean.FALSE)).booleanValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public List<Long> getAuditionGiftIds() {
            return (List) getDataNode().get(meta_audition_gift_ids, new ArrayList());
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public boolean getAutoEnlarge() {
            return ((Boolean) getDataNode().get(meta_auto_enlarge, Boolean.FALSE)).booleanValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public int getGiftId() {
            Long l = (Long) getDataNode().get(meta_gift_id, 0L);
            return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public List<Long> getGiftIds() {
            return (List) getDataNode().get(meta_gift_ids, new ArrayList());
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public String getOpenOrderSingToast() {
            return (String) getDataNode().get(meta_open_order_sing_toast, null);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public Boolean getShowGiftInfo() {
            return (Boolean) getDataNode().get(meta_show_gift_info, null);
        }

        public void setAutoEnlarge(boolean z) {
            getDataNode().set(meta_auto_enlarge, Boolean.valueOf(z));
        }

        public void setGiftId(int i) {
            getDataNode().set(meta_gift_id, Long.valueOf(i));
        }

        public void setOpenOrderSingToast(String str) {
            getDataNode().set(meta_open_order_sing_toast, str);
        }

        public LinkmicOrderSingCreateContent() {
            super(ILinkmicOrderSingCreateContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingCreateContent
        public Integer getMode() {
            return Integer.valueOf(this.mode);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("open_order_sing_toast", 1, C260390A2g.LIZJ, null);
            meta_open_order_sing_toast = c21247917yk;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("gift_id", 2, c0a2z, null);
            meta_gift_id = c21247917yk2;
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("auto_enlarge", 3, c260360A2d, null);
            meta_auto_enlarge = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("gift_ids", 4, new C1607280rop(c0a2z), null);
            meta_gift_ids = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("audition_gift_ids", 5, new C1607280rop(c0a2z), null);
            meta_audition_gift_ids = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("show_gift_info", 6, c260360A2d, null);
            meta_show_gift_info = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("ai_lyrics", 7, c260360A2d, null);
            meta_ai_lyrics = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk7, c21247917yk5, c21247917yk6, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingCreateContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingCreateContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            META = new C21247817yj(LinkmicOrderSingCreateContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.LinkmicOrderSingFinishContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicOrderSingFinishContent extends FlexModelBase<ILinkmicOrderSingFinishContent> implements ILinkmicOrderSingFinishContent, InterfaceC2508409lX, C07WH {
        public static final C2407609Ot Companion = new C2407609Ot();
        public static final InterfaceC21248117ym<LinkmicOrderSingFinishContent> META;
        public static final InterfaceC21252217zR meta_auto_enlarge;
        public static final InterfaceC21252217zR meta_close_order_sing_toast;

        @SerializedName("auto_enlarge")
        public boolean autoEnlarge;

        @SerializedName("close_order_sing_toast")
        public String closeOrderSingToast;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicOrderSingFinishContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingFinishContent
        public boolean getAutoEnlarge() {
            return ((Boolean) getDataNode().get(meta_auto_enlarge, Boolean.FALSE)).booleanValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingFinishContent
        public String getCloseOrderSingToast() {
            return (String) getDataNode().get(meta_close_order_sing_toast, null);
        }

        public void setAutoEnlarge(boolean z) {
            getDataNode().set(meta_auto_enlarge, Boolean.valueOf(z));
        }

        public void setCloseOrderSingToast(String str) {
            getDataNode().set(meta_close_order_sing_toast, str);
        }

        public LinkmicOrderSingFinishContent() {
            super(ILinkmicOrderSingFinishContent.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("close_order_sing_toast", 1, C260390A2g.LIZJ, null);
            meta_close_order_sing_toast = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("auto_enlarge", 2, C260360A2d.LIZJ, null);
            meta_auto_enlarge = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingFinishContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingFinishContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(LinkmicOrderSingFinishContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public long getMessageId() {
        return super.getMessageId();
    }

    @ProtoMessage("webcast.im.LinkmicOrderSingMVActionContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicOrderSingMVActionContent extends FlexModelBase<ILinkmicOrderSingMVActionContent> implements ILinkmicOrderSingMVActionContent, InterfaceC2508409lX, C07WH {
        public static final C2407709Ou Companion = new C2407709Ou();
        public static final InterfaceC21248117ym<LinkmicOrderSingMVActionContent> META;
        public static final InterfaceC21252217zR meta_item_id;
        public static final InterfaceC21252217zR meta_mv_info;
        public static final InterfaceC21252217zR meta_mv_op;
        public static final InterfaceC21252217zR meta_op_source;
        public static final InterfaceC21252217zR meta_op_toast;
        public static final InterfaceC21252217zR meta_singer_id;
        public static final InterfaceC21252217zR meta_singer_open_id;

        @SerializedName("singer_id")
        public final Long _singerId;

        @SerializedName("singer_open_id")
        public final String _singerOpenId;

        @SerializedName("item_id")
        public String itemId;

        @SerializedName("mv_info")
        public OrderSingMVInfo mvInfo;
        public NullableCachedModelProperty<OrderSingMVInfo> mvInfoDelegate;

        @SerializedName("mv_op")
        public int mvOperate;

        @SerializedName("op_source")
        public String opSource;

        @SerializedName("op_toast")
        public String opToast;

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMVActionContent
        public String getItemId() {
            return (String) getDataNode().get(meta_item_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMVActionContent
        public OrderSingMVInfo getMvInfo() {
            return this.mvInfoDelegate.getValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMVActionContent
        public String getOpSource() {
            return (String) getDataNode().get(meta_op_source, "");
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMVActionContent
        public String getOpToast() {
            return (String) getDataNode().get(meta_op_toast, "");
        }

        public final Long get_singerId() {
            return (Long) getDataNode().get(meta_singer_id, null);
        }

        public final String get_singerOpenId() {
            return (String) getDataNode().get(meta_singer_open_id, null);
        }

        public void setItemId(String str) {
            getDataNode().set(meta_item_id, str);
        }

        public void setMvInfo(OrderSingMVInfo orderSingMVInfo) {
            this.mvInfoDelegate.setValue(orderSingMVInfo);
        }

        public void setMvOperate(int i) {
            getDataNode().set(meta_mv_op, Integer.valueOf(i));
        }

        public void setOpSource(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_op_source, str);
        }

        public void setOpToast(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_op_toast, str);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMVActionContent
        public String getSingerId() {
            return UserIdCompat.Companion.userId(get_singerId(), get_singerOpenId());
        }

        public LinkmicOrderSingMVActionContent() {
            super(ILinkmicOrderSingMVActionContent.class);
            this.mvInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_info, null);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMVActionContent
        public int getMvOperate() {
            return ((Integer) getDataNode().get(meta_mv_op, Integer.valueOf(MVOperation.MVOperation_Unknown.getValue()))).intValue();
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("singer_id", 5, C0A2Z.LIZJ, null);
            meta_singer_id = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("singer_open_id", 5000, c260390A2g, null);
            meta_singer_open_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("mv_op", 1, C260330A2a.LIZJ, null);
            meta_mv_op = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("mv_info", 2, new C21247617yh("webcast.data.OrderSingMVInfo"), AFLambdaS301S0000000_5.get$arr$(1904));
            meta_mv_info = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("op_toast", 3, c260390A2g, null);
            meta_op_toast = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("item_id", 4, c260390A2g, null);
            meta_item_id = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("op_source", 6, c260390A2g, null);
            meta_op_source = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk6, c21247917yk5, c21247917yk7, c21247917yk4, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingMVActionContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingMVActionContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            META = new C21247817yj(LinkmicOrderSingMVActionContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicOrderSingMVActionContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.mvInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_info, null);
            getDataNode().initWith(reader, META);
        }
    }

    public LinkmicOrderSingMessage() {
        this.type = MessageType.LINK_MIC_ORDER_SING_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicOrderSingMessage.class, this);
    }

    @ProtoMessage("webcast.im.LinkmicOrderSingActionContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicOrderSingActionContent extends FlexModelBase<ILinkmicOrderSingActionContent> implements ILinkmicOrderSingActionContent, InterfaceC2508409lX, C07WH {
        public static final C2407309Oq Companion = new C2407309Oq();
        public static final InterfaceC21248117ym<LinkmicOrderSingActionContent> META;
        public static final InterfaceC21252217zR meta_audition_gift_icon;
        public static final InterfaceC21252217zR meta_current_order_sing_item;
        public static final InterfaceC21252217zR meta_order_sing_gift_icon;
        public static final InterfaceC21252217zR meta_order_sing_item_action;
        public static final InterfaceC21252217zR meta_order_sing_item_id;
        public static final InterfaceC21252217zR meta_order_user;
        public static final InterfaceC21252217zR meta_timestamp;

        @SerializedName("audition_gift_icon")
        public final IImageModel auditionGiftIcon;
        public NullableCachedModelProperty<IImageModel> auditionGiftIconDelegate;

        @SerializedName("current_order_sing_item")
        public CurrentOrderSingItemV2 currentOrderSingItem;
        public NullableCachedModelProperty<CurrentOrderSingItemV2> currentOrderSingItemDelegate;

        @SerializedName("order_sing_gift_icon")
        public final ImageModel orderSingGiftIcon;
        public NullableCachedModelProperty<ImageModel> orderSingGiftIconDelegate;

        @SerializedName("order_sing_item_action")
        public int orderSingItemAction;

        @SerializedName("order_sing_item_id")
        public String orderSingItemId;

        @SerializedName("order_user")
        public User orderUser;
        public NullableCachedModelProperty<User> orderUserDelegate;

        @SerializedName("timestamp")
        public long timestamp;

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent
        public IImageModel getAuditionGiftIcon() {
            return this.auditionGiftIconDelegate.getValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent
        public CurrentOrderSingItemV2 getCurrentOrderSingItem() {
            return this.currentOrderSingItemDelegate.getValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent
        public ImageModel getOrderSingGiftIcon() {
            return this.orderSingGiftIconDelegate.getValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent
        public int getOrderSingItemAction() {
            return ((Integer) getDataNode().get(meta_order_sing_item_action, 0)).intValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent
        public String getOrderSingItemId() {
            return (String) getDataNode().get(meta_order_sing_item_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent
        public User getOrderUser() {
            return this.orderUserDelegate.getValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingActionContent
        public long getTimestamp() {
            return ((Long) getDataNode().get(meta_timestamp, 0L)).longValue();
        }

        public void setCurrentOrderSingItem(CurrentOrderSingItemV2 currentOrderSingItemV2) {
            this.currentOrderSingItemDelegate.setValue(currentOrderSingItemV2);
        }

        public void setOrderSingItemAction(int i) {
            getDataNode().set(meta_order_sing_item_action, Integer.valueOf(i));
        }

        public void setOrderSingItemId(String str) {
            getDataNode().set(meta_order_sing_item_id, str);
        }

        public void setOrderUser(User user) {
            this.orderUserDelegate.setValue(user);
        }

        public void setTimestamp(long j) {
            getDataNode().set(meta_timestamp, Long.valueOf(j));
        }

        public LinkmicOrderSingActionContent() {
            super(ILinkmicOrderSingActionContent.class);
            this.orderUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_user, null);
            this.currentOrderSingItemDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_current_order_sing_item, null);
            this.orderSingGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_sing_gift_icon, null);
            this.auditionGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_audition_gift_icon, null);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("order_sing_item_id", 1, C260390A2g.LIZJ, null);
            meta_order_sing_item_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("order_sing_item_action", 2, C260330A2a.LIZJ, null);
            meta_order_sing_item_action = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("order_user", 3, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1903));
            meta_order_user = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("timestamp", 4, C0A2Z.LIZJ, null);
            meta_timestamp = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("current_order_sing_item", 5, new C21247617yh("webcast.data.CurrentOrderSingItemV2"), AFLambdaS301S0000000_5.get$arr$(1901));
            meta_current_order_sing_item = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("order_sing_gift_icon", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1902));
            meta_order_sing_gift_icon = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("audition_gift_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1900));
            meta_audition_gift_icon = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk4, c21247917yk7};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingActionContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingActionContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            META = new C21247817yj(LinkmicOrderSingActionContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicOrderSingActionContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.orderUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_user, null);
            this.currentOrderSingItemDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_current_order_sing_item, null);
            this.orderSingGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_order_sing_gift_icon, null);
            this.auditionGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_audition_gift_icon, null);
            getDataNode().initWith(reader, META);
        }
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C0A2Z.LIZJ, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("order_sing_create_content", 3, new C21247617yh("webcast.im.LinkmicOrderSingCreateContent"), AFLambdaS301S0000000_5.get$arr$(1897));
        meta_order_sing_create_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("order_sing_finish_content", 4, new C21247617yh("webcast.im.LinkmicOrderSingFinishContent"), AFLambdaS301S0000000_5.get$arr$(1898));
        meta_order_sing_finish_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("order_sing_action_toast_content", 5, new C21247617yh("webcast.im.LinkmicOrderSingActionToastContent"), AFLambdaS301S0000000_5.get$arr$(1896));
        meta_order_sing_action_toast_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("order_sing_action_content", 6, new C21247617yh("webcast.im.LinkmicOrderSingActionContent"), AFLambdaS301S0000000_5.get$arr$(1895));
        meta_order_sing_action_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("order_sing_mv_action_content", 7, new C21247617yh("webcast.im.LinkmicOrderSingMVActionContent"), AFLambdaS301S0000000_5.get$arr$(1899));
        meta_order_sing_mv_action_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1894));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkmicOrderSingMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicOrderSingMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicOrderSingMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicOrderSingMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_ORDER_SING_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicOrderSingMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
