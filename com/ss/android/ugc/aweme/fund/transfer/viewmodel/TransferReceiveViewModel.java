package com.ss.android.ugc.aweme.fund.transfer.viewmodel;

import X.C0MPA;
import X.C0MRZ;
import X.C1736770vBg;
import X.C1745320vPT;
import X.C1AX1;
import X.C1AX2;
import X.C20437114rG;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC557060LmH;
import Y.AConsumerS133S0100000_46;
import android.content.res.Resources;
import android.util.LruCache;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.api.TransferApi;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferDetailStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferOpenResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS143S0101000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS91S0201000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class TransferReceiveViewModel extends ViewModel {
    public static final /* synthetic */ int o = 0;
    public TransferReceiveParams a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(303));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(467));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(468));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(503));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(BuildConfig.VERSION_CODE));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(304));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(470));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(471));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(410));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(469));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(473));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10313m = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(305));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(472));

    public final NextLiveData<Boolean> Zk1() {
        return (NextLiveData) this.d.getValue();
    }

    public final NextLiveData<TransferDetailResponse> al1() {
        return (NextLiveData) this.b.getValue();
    }

    public final NextLiveData<Boolean> bl1() {
        return (NextLiveData) this.i.getValue();
    }

    public final NextLiveData<TransferOpenResponse> cl1() {
        return (NextLiveData) this.g.getValue();
    }

    public final void gl1(Integer num) {
        final Message chatMessage;
        String str;
        TransferReceiveParams transferReceiveParams = this.a;
        if (transferReceiveParams != null && (chatMessage = transferReceiveParams.getChatMessage()) != null && num != null) {
            Map<String, String> localExt = chatMessage.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            if (num.intValue() == TransferDetailStatus.STATUS_NEW.getValue()) {
                str = "0";
            } else if (num.intValue() == TransferDetailStatus.STATUS_SUCCESS.getValue()) {
                str = ProfileManager.VERSION;
            } else if (num.intValue() == TransferDetailStatus.STATUS_REFUSED.getValue()) {
                str = "2";
            } else if (num.intValue() != TransferDetailStatus.STATUS_OVERDUE.getValue()) {
                return;
            } else {
                str = "3";
            }
            localExt.put("a:trans_status", str);
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0Jjx
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    String uuid = chatMessage.getUuid();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                    EventBusWrapper.post(new C504670Jjy(uuid));
                }
            };
            UpdateMessageParam.LJIIIIZZ.getClass();
            UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
            builder.LIZLLL = true;
            messageOperatorImplLIZ.LJIILIIL(chatMessage, iRequestListener, builder.LIZ());
        }
    }

    public final void dl1(String str) {
        if (str != null && str.length() != 0) {
            Boolean value = Zk1().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                return;
            }
            Zk1().setValue(bool);
            ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 471);
            ALambdaS930S0100000_46 aLambdaS930S0100000_462 = new ALambdaS930S0100000_46(this, 470);
            TransferApi.LIZ.getClass();
            if (str != null && str.length() != 0) {
                Single.fromObservable(TransferApi.Companion.LIZ().getTransferDetail(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS930S0100000_46, 70), new AConsumerS133S0100000_46((Function1) aLambdaS930S0100000_462, 70));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TransferApi request params invalid: orderNo=");
            sb.append(str);
            aLambdaS930S0100000_462.invoke(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return;
        }
        ((LiveData) this.c.getValue()).setValue(new IllegalArgumentException("getTransferDetail oderNo invalid"));
    }

    public final void el1(TransferReceiveActivity ctx) {
        TransferDetailResponse detailResponse;
        String transferOrderNo;
        TransferDetailResponse detailResponse2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TransferReceiveParams transferReceiveParams = this.a;
        String transferOrderNo2 = null;
        if (transferReceiveParams != null && (detailResponse = transferReceiveParams.getDetailResponse()) != null && (transferOrderNo = detailResponse.getTransferOrderNo()) != null && transferOrderNo.length() != 0) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            CJPayKotlinExtensionsKt.postDelaySafely(ctx, new ALambdaS571S0200000_46(booleanRef, this, 66), 500L);
            TransferReceiveParams transferReceiveParams2 = this.a;
            if (transferReceiveParams2 != null && (detailResponse2 = transferReceiveParams2.getDetailResponse()) != null) {
                transferOrderNo2 = detailResponse2.getTransferOrderNo();
            }
            Intrinsics.checkNotNull(transferOrderNo2);
            C1AX2 c1ax2 = new C1AX2(transferOrderNo2);
            ALambdaS518S0200000_46 aLambdaS518S0200000_46 = new ALambdaS518S0200000_46(booleanRef, this, 105);
            ALambdaS518S0200000_46 aLambdaS518S0200000_462 = new ALambdaS518S0200000_46(booleanRef, this, 104);
            TransferApi.LIZ.getClass();
            if (c1ax2.LIZ.length() > 0) {
                Intrinsics.checkNotNull(Single.fromObservable(TransferApi.Companion.LIZ().remindReceiveTransfer(c1ax2.LIZ, c1ax2.LIZIZ, c1ax2.LIZJ, c1ax2.LIZLLL)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS518S0200000_46, 70), new AConsumerS133S0100000_46((Function1) aLambdaS518S0200000_462, 70)));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TransferApi request params invalid: orderNo=");
            sb.append(c1ax2.LIZ);
            aLambdaS518S0200000_462.invoke(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return;
        }
        ((LiveData) this.n.getValue()).setValue(new IllegalArgumentException("sendReceiveRemind oderNo invalid"));
        C0MRZ.LIZIZ("TransferReceiveViewModel", "sendReceiveRemind oderNo invalid");
    }

    public final void Yk1(int i, final String str) throws Resources.NotFoundException {
        boolean z;
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        String strLIZJ4;
        Long lValueOf;
        Long lValueOf2;
        TransferDetailResponse detailResponse;
        TransferDetailResponse detailResponse2;
        final C1AX1 c1ax1 = (C1AX1) ((LruCache) this.e.getValue()).get(str);
        if (c1ax1 == null) {
            c1ax1 = (C1AX1) ((LiveData) this.f.getValue()).getValue();
        }
        TransferOpenResponse value = cl1().getValue();
        if (c1ax1 != null && value != null) {
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            final Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
            TransferReceiveParams transferReceiveParams = this.a;
            if (transferReceiveParams != null && transferReceiveParams.isGroupChat()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (i != 1) {
                    if (i != 2) {
                        strLIZJ3 = C23435090c.LIZJ(R.string.__res_0x7f114c11);
                        strLIZJ4 = C23435090c.LIZJ(R.string.__res_0x7f114c11);
                    } else {
                        strLIZJ3 = C23435090c.LIZJ(R.string.__res_0x7f114c2e);
                        strLIZJ4 = C23435090c.LIZJ(R.string.__res_0x7f114c31);
                    }
                } else {
                    strLIZJ3 = C23435090c.LIZJ(R.string.__res_0x7f114c2d);
                    strLIZJ4 = C23435090c.LIZJ(R.string.__res_0x7f114c30);
                }
                TransferGroupContent transferGroupContent = new TransferGroupContent();
                transferGroupContent.setAmount((int) value.getAmount());
                transferGroupContent.setOrderNo(value.getTransferOrderNo());
                transferGroupContent.setHint(strLIZJ4);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C23435090c.LIZJ(R.string.__res_0x7f114c1b));
                sb.append(strLIZJ3);
                transferGroupContent.setSenderHint(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C23435090c.LIZJ(R.string.__res_0x7f114c1b));
                sb2.append(strLIZJ4);
                transferGroupContent.setReceiverHint(StringBuilderCache.release(sb2));
                transferGroupContent.setTransferType(i);
                TransferReceiveParams transferReceiveParams2 = this.a;
                if (transferReceiveParams2 != null && (detailResponse2 = transferReceiveParams2.getDetailResponse()) != null) {
                    lValueOf = Long.valueOf(detailResponse2.getCreateUid());
                } else {
                    lValueOf = null;
                }
                transferGroupContent.setSenderUid(String.valueOf(lValueOf));
                TransferReceiveParams transferReceiveParams3 = this.a;
                if (transferReceiveParams3 != null && (detailResponse = transferReceiveParams3.getDetailResponse()) != null) {
                    lValueOf2 = Long.valueOf(detailResponse.getTargetUid());
                } else {
                    lValueOf2 = null;
                }
                transferGroupContent.setReceiverUid(String.valueOf(lValueOf2));
                messageBuild.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
                messageBuild.setMsgType(149);
                messageBuild.setContent(GsonUtil.LJIIJJI(transferGroupContent));
            } else {
                if (i != 1) {
                    if (i != 2) {
                        strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c11);
                        strLIZJ2 = C23435090c.LIZJ(R.string.__res_0x7f114c11);
                    } else {
                        strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c31);
                        strLIZJ2 = C23435090c.LIZJ(R.string.__res_0x7f114c2e);
                    }
                } else {
                    strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c30);
                    strLIZJ2 = C23435090c.LIZJ(R.string.__res_0x7f114c2d);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(C23435090c.LIZJ(R.string.__res_0x7f114c1b));
                sb3.append(strLIZJ);
                String strRelease = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(C23435090c.LIZJ(R.string.__res_0x7f114c1b));
                sb4.append(strLIZJ2);
                String strRelease2 = StringBuilderCache.release(sb4);
                Intrinsics.checkNotNullExpressionValue(strRelease2, "toString(...)");
                TransferContent transferContent = new TransferContent();
                transferContent.setAmount((int) value.getAmount());
                transferContent.setOrderNo(value.getTransferOrderNo());
                transferContent.setHint(strLIZJ);
                transferContent.setSenderHint(strRelease);
                transferContent.setReceiverHint(strRelease2);
                transferContent.setTransferType(i);
                messageBuild.setMsgType(135);
                messageBuild.setContent(GsonUtil.LJIIJJI(transferContent));
            }
            messageBuild.setUuid(c1ax1.LIZJ);
            messageBuild.setSender(C568800MCl.LIZLLL());
            messageBuild.setSecSender(C568800MCl.LIZJ());
            messageBuild.setCreatedAt(System.currentTimeMillis());
            messageBuild.setMsgStatus(2);
            TransferReceiveParams transferReceiveParams4 = this.a;
            Intrinsics.checkNotNull(transferReceiveParams4);
            messageBuild.setConversationId(transferReceiveParams4.getConversationId());
            TransferReceiveParams transferReceiveParams5 = this.a;
            Intrinsics.checkNotNull(transferReceiveParams5);
            messageBuild.setConversationShortId(transferReceiveParams5.getConversationShortId());
            Map<String, String> ext = messageBuild.getExt();
            Intrinsics.checkNotNull(ext);
            ext.put("a:hint_type", "25");
            C1736770vBg.LIZ(messageBuild, new Runnable() { // from class: X.1AXY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message lastMessage;
                    if (C1745320vPT.LIZ().LJII(messageBuild.getConversationId(), messageBuild.getUuid()) != null) {
                        IMLog.i("zs find real msg");
                        return;
                    }
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    TransferReceiveParams transferReceiveParams6 = this.a;
                    Intrinsics.checkNotNull(transferReceiveParams6);
                    Conversation conversationLJII = c20433414qfLIZ.LJII(transferReceiveParams6.getConversationId());
                    if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
                        Message message = messageBuild;
                        message.setIndex(lastMessage.getIndex() + 1);
                        message.setOrderIndex(lastMessage.getOrderIndex() + 1);
                    } else {
                        Message message2 = messageBuild;
                        message2.setIndex(1L);
                        message2.setOrderIndex(1L);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("addTransferReceiveMessage orderNum= ");
                    sb5.append(str);
                    sb5.append(", openRequest=");
                    sb5.append(c1ax1);
                    C0MRZ.LIZJ("TransferReceiveViewModel", StringBuilderCache.release(sb5));
                }
            }, null, null);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("addTransferReceiveMessage invalid: ");
        sb5.append(c1ax1);
        sb5.append(", ");
        sb5.append(value);
        C0MRZ.LIZIZ("TransferReceiveViewModel", StringBuilderCache.release(sb5));
    }

    public final void fl1(int i, String str, String str2) {
        if (str != null && str.length() != 0) {
            bl1().setValue(Boolean.TRUE);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1AX1 c1ax1 = new C1AX1(str, i, string);
            ((LiveData) this.f.getValue()).setValue(c1ax1);
            if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c1ax1.LIZLLL = str2;
                TransferOpenResponse value = cl1().getValue();
                if (value != null) {
                    value.LJJLIIIJLJLI();
                }
            }
            ALambdaS91S0201000_46 aLambdaS91S0201000_46 = new ALambdaS91S0201000_46(this, c1ax1, i, 5);
            ALambdaS143S0101000_46 aLambdaS143S0101000_46 = new ALambdaS143S0101000_46(this, i, 6);
            TransferApi.LIZ.getClass();
            if (c1ax1.LIZ.length() > 0 && c1ax1.LIZJ.length() > 0) {
                Single.fromObservable(TransferApi.Companion.LIZ().transferOpen(c1ax1.LIZ, c1ax1.LIZLLL, c1ax1.LIZIZ, c1ax1.LIZJ, TTCJPayUtils.Companion.getInstance().getSDKVersion())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS91S0201000_46, 70), new AConsumerS133S0100000_46((Function1) aLambdaS143S0101000_46, 70));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TransferApi request params invalid, request=");
            sb.append(c1ax1);
            aLambdaS143S0101000_46.invoke(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return;
        }
        ((LiveData) this.h.getValue()).setValue(new IllegalArgumentException("transferOpen oderNo invalid"));
    }
}
