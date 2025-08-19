package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2406109Oe;
import X.C2406209Of;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILinkMicReviewMessage;
import com.bytedance.android.live.base.model.message.ILinkmicReviewNormalPaidDescContent;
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

@ProtoMessage("webcast.im.LinkmicReviewMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicReviewMessage extends BaseLiveMessage implements ILinkMicReviewMessage, FlexModel.Delegated<ILinkMicReviewMessage> {
    public static final C2406209Of Companion = new C2406209Of();
    public static final InterfaceC21248117ym<LinkMicReviewMessage> META;
    public static final long PaidDescFailed;
    public static final long PaidDescPassed;
    public static final long PaidDescUnknown = 0;
    public static final long TypeReview_NormalPaidLinkmicDesc;
    public static final long TypeReview_Unknown = 0;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_normal_paid_desc_content;

    @SerializedName("msg_type")
    public long _msgType;

    @SerializedName("normal_paid_desc_content")
    public LinkmicReviewNormalPaidDescContent _normalPaidDescContent;
    public final transient FlexModelDelegate<ILinkMicReviewMessage> delegate;

    @Override // com.bytedance.android.live.base.model.message.ILinkMicReviewMessage
    public long getMsgType() {
        return this._msgType;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicReviewMessage
    public LinkmicReviewNormalPaidDescContent getNormalPaidDescContent() {
        return this._normalPaidDescContent;
    }

    public final long get_msgType() {
        return this._msgType;
    }

    public final LinkmicReviewNormalPaidDescContent get_normalPaidDescContent() {
        return this._normalPaidDescContent;
    }

    public void setMsgType(long j) {
        this._msgType = j;
    }

    public void setNormalPaidDescContent(LinkmicReviewNormalPaidDescContent linkmicReviewNormalPaidDescContent) {
        this._normalPaidDescContent = linkmicReviewNormalPaidDescContent;
    }

    public final void set_msgType(long j) {
        this._msgType = j;
    }

    public final void set_normalPaidDescContent(LinkmicReviewNormalPaidDescContent linkmicReviewNormalPaidDescContent) {
        this._normalPaidDescContent = linkmicReviewNormalPaidDescContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicReviewMessage> getDelegate() {
        return this.delegate;
    }

    @ProtoMessage("webcast.im.LinkmicReviewNormalPaidDescContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicReviewNormalPaidDescContent extends FlexModelBase<ILinkmicReviewNormalPaidDescContent> implements ILinkmicReviewNormalPaidDescContent, InterfaceC2508409lX, C07WH {
        public static final C2406109Oe Companion = new C2406109Oe();
        public static final InterfaceC21248117ym<LinkmicReviewNormalPaidDescContent> META;
        public static final InterfaceC21252217zR meta_status;
        public static final InterfaceC21252217zR meta_toast;

        @SerializedName("status")
        public long status;

        @SerializedName("toast")
        public String toast;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicReviewNormalPaidDescContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicReviewNormalPaidDescContent
        public String getToast() {
            return (String) getDataNode().get(meta_toast, null);
        }

        public void setStatus(long j) {
            getDataNode().set(meta_status, Integer.valueOf((int) j));
        }

        public void setToast(String str) {
            getDataNode().set(meta_toast, str);
        }

        public LinkmicReviewNormalPaidDescContent() {
            super(ILinkmicReviewNormalPaidDescContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkmicReviewNormalPaidDescContent
        public long getStatus() {
            Long lValueOf;
            LinkMicReviewMessage.Companion.getClass();
            Integer num = (Integer) getDataNode().get(meta_status, Integer.valueOf(((Integer) Long.valueOf(LinkMicReviewMessage.PaidDescUnknown)).intValue()));
            if (num == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(num.longValue());
            }
            return lValueOf.longValue();
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
            meta_status = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
            meta_toast = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicReviewNormalPaidDescContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicReviewNormalPaidDescContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(LinkmicReviewNormalPaidDescContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public long getMessageId() {
        return super.getMessageId();
    }

    public LinkMicReviewMessage() {
        this.type = MessageType.LINK_MIC_REVIEW;
        this.delegate = new FlexModelDelegate<>(ILinkMicReviewMessage.class, this);
        this._msgType = TypeReview_Unknown;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("normal_paid_desc_content", 21, new C21247617yh("webcast.im.LinkmicReviewNormalPaidDescContent"), AFLambdaS301S0000000_5.get$arr$(1803));
        meta_normal_paid_desc_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1802));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicReviewMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicReviewMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMicReviewMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        TypeReview_NormalPaidLinkmicDesc = 1L;
        PaidDescPassed = 1L;
        PaidDescFailed = 2L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkMicReviewMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicReviewMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkMicReviewMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicReviewMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicReviewMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_REVIEW;
        this.delegate = new FlexModelDelegate<>(ILinkMicReviewMessage.class, this);
        this._msgType = TypeReview_Unknown;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
