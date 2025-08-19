package com.ss.android.ugc.aweme.fund.transfer.viewmodel;

import X.C0MPA;
import X.C0MRZ;
import X.C1736770vBg;
import X.C1AX0;
import X.C20437114rG;
import X.C2185101AWz;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC557060LmH;
import Y.AConsumerS133S0100000_46;
import android.content.res.Resources;
import android.util.LruCache;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.fund.transfer.api.TransferApi;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferPayStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferPayStatusResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TransferSendViewModel extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10314m = 0;
    public boolean a;
    public TransferSendParams c;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(505));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(306));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(474));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(475));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(506));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(307));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(476));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(477));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(343));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(344));

    public final NextLiveData<Pair<TransferPayStatus, String>> bl1() {
        return (NextLiveData) this.l.getValue();
    }

    public final NextLiveData<Boolean> cl1() {
        return (NextLiveData) this.j.getValue();
    }

    public final NextLiveData<TransferSendResponse> dl1() {
        return (NextLiveData) this.h.getValue();
    }

    public final void el1(TransferSendParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getReceiverUid() <= 0) {
            return;
        }
        ((LiveData) this.f.getValue()).setValue(Boolean.TRUE);
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 473);
        ALambdaS930S0100000_46 aLambdaS930S0100000_462 = new ALambdaS930S0100000_46(this, 472);
        TransferApi.Companion companion = TransferApi.LIZ;
        long receiverUid = params.getReceiverUid();
        long conversationShortId = params.getConversationShortId();
        companion.getClass();
        if (receiverUid > 0 && conversationShortId > 0) {
            Single.fromObservable(TransferApi.Companion.LIZ().transferPreConsult(receiverUid, conversationShortId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS930S0100000_46, 70), new AConsumerS133S0100000_46((Function1) aLambdaS930S0100000_462, 70));
        } else {
            aLambdaS930S0100000_462.invoke(new IllegalArgumentException("TransferApi receiverUid cannot be empty"));
        }
    }

    public final void Yk1(String str) throws Resources.NotFoundException {
        C2185101AWz c2185101AWz = (C2185101AWz) ((LruCache) this.b.getValue()).get(str);
        if (c2185101AWz == null) {
            c2185101AWz = (C2185101AWz) ((LiveData) this.g.getValue()).getValue();
        }
        TransferSendResponse value = dl1().getValue();
        if (c2185101AWz != null && value != null) {
            String strLIZJ = c2185101AWz.LIZLLL;
            if (!IMExtensionsKt.isNonNullOrEmpty(strLIZJ) || strLIZJ == null) {
                strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c11);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C23435090c.LIZJ(R.string.__res_0x7f114c1b));
            sb.append(strLIZJ);
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            final Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
            TransferSendParams transferSendParams = this.c;
            if (transferSendParams != null && transferSendParams.isGroupChat()) {
                messageBuild.setMsgType(149);
                TransferGroupContent transferGroupContent = new TransferGroupContent();
                transferGroupContent.setAmount((int) c2185101AWz.LIZJ);
                transferGroupContent.setOrderNo(value.getTransferOrderNo());
                transferGroupContent.setHint(strLIZJ);
                transferGroupContent.setSenderHint(strRelease);
                transferGroupContent.setReceiverHint(strRelease);
                transferGroupContent.setTransferType(0);
                transferGroupContent.setSenderUid(AccountService.LIZLLL().userService().getCurUserId());
                transferGroupContent.setReceiverUid(String.valueOf(c2185101AWz.LIZ));
                messageBuild.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
                messageBuild.setContent(GsonUtil.LJIIJJI(transferGroupContent));
            } else {
                TransferContent transferContent = new TransferContent();
                transferContent.setAmount((int) c2185101AWz.LIZJ);
                transferContent.setOrderNo(value.getTransferOrderNo());
                transferContent.setHint(strLIZJ);
                transferContent.setSenderHint(strRelease);
                transferContent.setReceiverHint(strRelease);
                transferContent.setTransferType(0);
                messageBuild.setMsgType(135);
                messageBuild.setContent(GsonUtil.LJIIJJI(transferContent));
            }
            messageBuild.setUuid(c2185101AWz.LJ);
            messageBuild.setSender(C568800MCl.LIZLLL());
            messageBuild.setSecSender(C568800MCl.LIZJ());
            messageBuild.setCreatedAt(System.currentTimeMillis());
            messageBuild.setMsgStatus(2);
            TransferSendParams transferSendParams2 = this.c;
            Intrinsics.checkNotNull(transferSendParams2);
            messageBuild.setConversationId(transferSendParams2.getConversationId());
            TransferSendParams transferSendParams3 = this.c;
            Intrinsics.checkNotNull(transferSendParams3);
            messageBuild.setConversationShortId(transferSendParams3.getConversationShortId());
            Map<String, String> ext = messageBuild.getExt();
            Intrinsics.checkNotNull(ext);
            ext.put("a:hint_type", "25");
            C1736770vBg.LIZ(messageBuild, new Runnable() { // from class: X.1AXZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String conversationId;
                    Message lastMessage;
                    MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                    TransferSendParams transferSendParams4 = this.a.c;
                    if (transferSendParams4 != null) {
                        conversationId = transferSendParams4.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    Message messageLJII = messageOperatorImplLIZ.LJII(conversationId, messageBuild.getUuid());
                    if (messageLJII != null) {
                        IMLog.i("zs find real msg");
                        messageBuild.setContent(messageLJII.getContent());
                        messageBuild.setMsgType(messageLJII.getMsgType());
                        messageBuild.setExt(messageLJII.getExt());
                        messageBuild.setLocalExt(messageLJII.getLocalExt());
                        messageBuild.setMsgId(messageLJII.getMsgId());
                        messageBuild.setMsgStatus(messageLJII.getMsgStatus());
                        messageBuild.setIndex(messageLJII.getIndex());
                        messageBuild.setOrderIndex(messageLJII.getOrderIndex());
                        return;
                    }
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    TransferSendParams transferSendParams5 = this.a.c;
                    Intrinsics.checkNotNull(transferSendParams5);
                    Conversation conversationLJII = c20433414qfLIZ.LJII(transferSendParams5.getConversationId());
                    if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
                        Message message = messageBuild;
                        message.setIndex(lastMessage.getIndex() + 1);
                        message.setOrderIndex(lastMessage.getOrderIndex() + 1);
                    } else {
                        Message message2 = messageBuild;
                        message2.setIndex(1L);
                        message2.setOrderIndex(1L);
                        C0MRZ.LIZIZ("TransferSendViewModel", "addTransferSendMessage conversation or lastMessage null");
                    }
                }
            }, null, null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addTransferSendMessage invalid: ");
        sb2.append(c2185101AWz);
        sb2.append(", ");
        sb2.append(value);
        C0MRZ.LIZIZ("TransferSendViewModel", StringBuilderCache.release(sb2));
    }

    public final void al1(String str) {
        String transferOrderNo;
        long conversationShortId;
        String str2;
        if (!this.a && str != null && str.length() != 0) {
            Object value = ((LruCache) this.b.getValue()).get(str);
            if (value == null) {
                value = ((LiveData) this.g.getValue()).getValue();
            }
            TransferSendResponse value2 = dl1().getValue();
            if (value != null && value2 != null) {
                cl1().setValue(Boolean.TRUE);
                C1AX0 c1ax0 = (C1AX0) ((LiveData) this.k.getValue()).getValue();
                if (c1ax0 != null) {
                    c1ax0.LIZLLL++;
                } else {
                    TransferSendResponse value3 = dl1().getValue();
                    String str3 = "";
                    if (value3 == null || (transferOrderNo = value3.getTransferOrderNo()) == null) {
                        transferOrderNo = "";
                    }
                    TransferSendParams transferSendParams = this.c;
                    if (transferSendParams != null) {
                        conversationShortId = transferSendParams.getConversationShortId();
                    } else {
                        conversationShortId = 0;
                    }
                    C2185101AWz c2185101AWz = (C2185101AWz) ((LiveData) this.g.getValue()).getValue();
                    if (c2185101AWz != null && (str2 = c2185101AWz.LJ) != null) {
                        str3 = str2;
                    }
                    c1ax0 = new C1AX0(transferOrderNo, conversationShortId, str3);
                    ((LiveData) this.k.getValue()).setValue(c1ax0);
                }
                if (c1ax0.LIZLLL >= 10) {
                    cl1().setValue(Boolean.FALSE);
                    bl1().setValue(new Pair<>(TransferPayStatus.PAY_FAIL, C23435090c.LIZJ(R.string.__res_0x7f114810)));
                    return;
                } else {
                    ALambdaS170S1100000_46 aLambdaS170S1100000_46 = new ALambdaS170S1100000_46(this, str, 23);
                    ALambdaS170S1100000_46 aLambdaS170S1100000_462 = new ALambdaS170S1100000_46(this, str, 22);
                    TransferApi.LIZ.getClass();
                    Single.fromObservable(TransferApi.Companion.LIZ().getTransferPayStatus(c1ax0.LIZ, c1ax0.LIZLLL, c1ax0.LIZIZ, c1ax0.LIZJ)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS170S1100000_46, 70), new AConsumerS133S0100000_46((Function1) aLambdaS170S1100000_462, 70));
                    return;
                }
            }
            cl1().setValue(Boolean.FALSE);
            return;
        }
        cl1().setValue(Boolean.FALSE);
    }

    public final void Zk1(TransferPayStatusResponse transferPayStatusResponse, final String str) {
        C1AX0 c1ax0;
        int iLJJLIIJ = 1;
        if (transferPayStatusResponse == null || !transferPayStatusResponse.LJJLIIIJLJLI() ? !((c1ax0 = (C1AX0) ((LiveData) this.k.getValue()).getValue()) == null || c1ax0.LIZLLL + 1 >= 10) : (iLJJLIIJ = transferPayStatusResponse.LJJLIIJ()) > 0) {
            Task.delay(iLJJLIIJ * 1000).continueWith(new Continuation() { // from class: X.1AQH
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    this.a.al1(str);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } else {
            cl1().setValue(Boolean.FALSE);
            bl1().setValue(new Pair<>(TransferPayStatus.PAY_FAIL, C23435090c.LIZJ(R.string.__res_0x7f114810)));
        }
    }

    public final void fl1(long j, String postscriptText, boolean z) {
        String teaSource;
        Intrinsics.checkNotNullParameter(postscriptText, "postscriptText");
        Boolean value = cl1().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        cl1().setValue(bool);
        TransferSendParams transferSendParams = this.c;
        Intrinsics.checkNotNull(transferSendParams);
        long receiverUid = transferSendParams.getReceiverUid();
        TransferSendParams transferSendParams2 = this.c;
        Intrinsics.checkNotNull(transferSendParams2);
        long conversationShortId = transferSendParams2.getConversationShortId();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C2185101AWz c2185101AWz = new C2185101AWz(receiverUid, conversationShortId, j, postscriptText, string);
        TransferSendParams transferSendParams3 = this.c;
        if (transferSendParams3 == null || (teaSource = transferSendParams3.getTeaSource()) == null) {
            teaSource = "";
        }
        c2185101AWz.LJII = teaSource;
        ((LiveData) this.g.getValue()).setValue(c2185101AWz);
        TransferSendResponse value2 = dl1().getValue();
        if (value2 != null && z && IMExtensionsKt.isNonNullOrEmpty(value2.LJJLJLI())) {
            String transferOrderNo = value2.getTransferOrderNo();
            Intrinsics.checkNotNull(transferOrderNo);
            Intrinsics.checkNotNullParameter(transferOrderNo, "<set-?>");
            c2185101AWz.LJFF = transferOrderNo;
            String strLJJLJLI = value2.LJJLJLI();
            Intrinsics.checkNotNull(strLJJLJLI);
            Intrinsics.checkNotNullParameter(strLJJLJLI, "<set-?>");
            c2185101AWz.LJI = strLJJLJLI;
            value2.LJJLIIIJLJLI();
        }
        ALambdaS518S0200000_46 aLambdaS518S0200000_46 = new ALambdaS518S0200000_46(this, c2185101AWz, 106);
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 474);
        TransferApi.LIZ.getClass();
        if (c2185101AWz.LIZ > 0 && c2185101AWz.LIZIZ > 0 && c2185101AWz.LIZJ > 0 && c2185101AWz.LJ.length() > 0) {
            Single.fromObservable(TransferApi.Companion.LIZ().transferSend(c2185101AWz.LIZ, c2185101AWz.LIZIZ, c2185101AWz.LIZJ, c2185101AWz.LIZLLL, c2185101AWz.LJ, c2185101AWz.LJFF, c2185101AWz.LJI, TTCJPayUtils.Companion.getInstance().getSDKVersion(), c2185101AWz.LJII)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS518S0200000_46, 70), new AConsumerS133S0100000_46((Function1) aLambdaS930S0100000_46, 70));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferApi request params invalid, request=");
        sb.append(c2185101AWz);
        aLambdaS930S0100000_46.invoke(new IllegalArgumentException(StringBuilderCache.release(sb)));
    }
}
