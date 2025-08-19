package kotlin.jvm.internal;

import X.AbstractC1859050yMu;
import X.C05I4;
import X.C0MPV;
import X.C0MT0;
import X.C1713370uZw;
import X.C1717200ug7;
import X.C1718770uie;
import X.C1718880uip;
import X.C1718900uir;
import X.C1718910uis;
import X.C1727110uw6;
import X.C1736770vBg;
import X.C1739710vGQ;
import X.C1739750vGU;
import X.C1744550vOE;
import X.C1744610vOK;
import X.C1748690vUu;
import X.C1750890vYS;
import X.C1751290vZ6;
import X.C1752820vbZ;
import X.C1754270vdu;
import X.C470940ISb;
import X.C559630LqQ;
import X.C831880WdT;
import X.InterfaceC1702310uI6;
import X.InterfaceC1710670uVa;
import X.InterfaceC1728110uxi;
import X.InterfaceC831900WdV;
import Y.AComparatorS62S0000000_8;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.SingleInputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.CameraWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.FeatureWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.SingleAudioWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.SingleCameraWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.SinglePlusPanelWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BaseReadSendStatusService;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS308S0300000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS308S0300000_34(C0MT0 c0mt0, C0MT0 c0mt02, BasicViewHolder<?> basicViewHolder, BaseReadSendStatusService baseReadSendStatusService) {
        super(0);
        this.$t = baseReadSendStatusService;
        this.l0 = c0mt0;
        this.l1 = c0mt02;
        this.l2 = basicViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(InterfaceC1728110uxi interfaceC1728110uxi, Context context, C1718900uir c1718900uir, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1728110uxi;
        this.l0 = context;
        this.l2 = c1718900uir;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(Message message, StoryPictureContent storyPictureContent, C1744610vOK c1744610vOK, int i) {
        super(0);
        this.$t = i;
        this.l1 = message;
        this.l0 = storyPictureContent;
        this.l2 = c1744610vOK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(Message message, StoryVideoContent storyVideoContent, C1744610vOK c1744610vOK, int i) {
        super(0);
        this.$t = i;
        this.l1 = message;
        this.l0 = storyVideoContent;
        this.l2 = c1744610vOK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS308S0300000_34(List list, List<Message> list2, Activity activity, SessionInfo sessionInfo) {
        super(0);
        this.$t = sessionInfo;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(JSONObject jSONObject, AbstractC1859050yMu abstractC1859050yMu, IMConsultSession iMConsultSession, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = abstractC1859050yMu;
        this.l2 = iMConsultSession;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new CameraWidgetUI(interfaceC1728110uxi, C1718880uip.LIZ(interfaceC1728110uxi));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new AudioWidgetUI(interfaceC1728110uxi, C1718880uip.LIZ(interfaceC1728110uxi));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new EmojiWidgetUI(interfaceC1728110uxi, C1718880uip.LIZ(interfaceC1728110uxi));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new PlusPanelWidgetUI(interfaceC1728110uxi, C1718880uip.LIZ(interfaceC1728110uxi));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new InputDrawerUI(interfaceC1728110uxi, null, C1718880uip.LIZ(interfaceC1728110uxi));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new FeatureWidgetUI(interfaceC1728110uxi, C1718880uip.LIZ(interfaceC1728110uxi));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new SingleInputDrawerUI(interfaceC1728110uxi, C1718770uie.LIZ((Context) aLambdaS308S0300000_34.l0, interfaceC1728110uxi, ((C1718910uis) aLambdaS308S0300000_34.l2).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new SingleCameraWidgetUI(interfaceC1728110uxi, C1718770uie.LIZ((Context) aLambdaS308S0300000_34.l0, interfaceC1728110uxi, ((C1718910uis) aLambdaS308S0300000_34.l2).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new FeatureWidgetUI(interfaceC1728110uxi, C1718770uie.LIZ((Context) aLambdaS308S0300000_34.l0, interfaceC1728110uxi, ((C1718910uis) aLambdaS308S0300000_34.l2).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new SingleAudioWidgetUI(interfaceC1728110uxi, C1718770uie.LIZ((Context) aLambdaS308S0300000_34.l0, interfaceC1728110uxi, ((C1718910uis) aLambdaS308S0300000_34.l2).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new EmojiWidgetUI(interfaceC1728110uxi, C1718770uie.LIZ((Context) aLambdaS308S0300000_34.l0, interfaceC1728110uxi, ((C1718910uis) aLambdaS308S0300000_34.l2).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS308S0300000_34.l1;
        return new SinglePlusPanelWidgetUI(interfaceC1728110uxi, C1718770uie.LIZ((Context) aLambdaS308S0300000_34.l0, interfaceC1728110uxi, ((C1718910uis) aLambdaS308S0300000_34.l2).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        return ((InterfaceC1710670uVa) aLambdaS308S0300000_34.l2).createView((Context) aLambdaS308S0300000_34.l0, (ViewGroup) aLambdaS308S0300000_34.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        return ((InterfaceC1702310uI6) aLambdaS308S0300000_34.l1).C((Message) aLambdaS308S0300000_34.l0, ((BaseReadSendStatusService) aLambdaS308S0300000_34.l2).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        return ((C0MT0) aLambdaS308S0300000_34.l0).LLJ((BasicViewHolder) aLambdaS308S0300000_34.l1, ((BaseReadSendStatusService) aLambdaS308S0300000_34.l2).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        ((C1750890vYS) aLambdaS308S0300000_34.l2).LJJIIJZLJL((AudioPlayStatus) aLambdaS308S0300000_34.l1, (C1751290vZ6) aLambdaS308S0300000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        Iterator it = ((List) aLambdaS308S0300000_34.l2).iterator();
        while (it.hasNext()) {
            if (((IMessageFilter) it.next()).filter((Message) aLambdaS308S0300000_34.l1)) {
                ((Collection) aLambdaS308S0300000_34.l0).add((Message) aLambdaS308S0300000_34.l1);
                it.remove();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        Context context = ((C1739750vGU) aLambdaS308S0300000_34.l2).LIZ.getContext();
        Context context2 = ((C1739750vGU) aLambdaS308S0300000_34.l2).LIZ.getContext();
        final C1739710vGQ c1739710vGQ = (C1739710vGQ) aLambdaS308S0300000_34.l1;
        final RecyclerView recyclerView = (RecyclerView) aLambdaS308S0300000_34.l0;
        final C1739750vGU c1739750vGU = (C1739750vGU) aLambdaS308S0300000_34.l2;
        C831880WdT.LIZ(context, context2, new InterfaceC831900WdV() { // from class: X.0vGV
            @Override // X.InterfaceC831900WdV
            public final void LIZ(Configuration configuration) {
                LLILZ(recyclerView, false, true, c1739750vGU.LIZ());
            }
        });
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        ComponentInfo componentInfoLIZ;
        if (((SendMsgServiceLogic) aLambdaS308S0300000_34.l2).i.isSingleChat()) {
            SendMsgServiceLogic sendMsgServiceLogic = (SendMsgServiceLogic) aLambdaS308S0300000_34.l2;
            Context context = (Context) aLambdaS308S0300000_34.l1;
            C1717200ug7 c1717200ug7 = (C1717200ug7) aLambdaS308S0300000_34.l0;
            sendMsgServiceLogic.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            if (c1717200ug7 != null && (componentInfoLIZ = c1717200ug7.LIZ()) != null) {
                C1713370uZw.LJFF(context, sendMsgServiceLogic.i.getConversationId(), componentInfoLIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        ((Message) aLambdaS308S0300000_34.l1).setContent(GsonUtil.LJIIJJI((StoryPictureContent) aLambdaS308S0300000_34.l0));
        final C1744610vOK c1744610vOK = (C1744610vOK) aLambdaS308S0300000_34.l2;
        final Message message = (Message) aLambdaS308S0300000_34.l1;
        C470940ISb.LIZIZ(new Runnable() { // from class: X.0vCg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
                C1744550vOE c1744550vOE = new C1744550vOE(c1744610vOK);
                multimediaSendLogger.getClass();
                MultimediaSendLogger.LIZJ(c1744550vOE);
                IMLog.i("PhotoMessageSenderAction send message start");
                C1736770vBg.LJJ(message, new IRequestListener<Message>() { // from class: X.0JiB
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        IMLog.i("PhotoMessageSenderAction send message success");
                        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "PhotoMessageSenderAction onFinish sendMessage onSuccess", null);
                        EventBusWrapper.post(new C503580JiD(message2));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PhotoMessageSenderAction send message error = ");
                        sb.append(iMError);
                        IMLog.i(StringBuilderCache.release(sb));
                        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PhotoMessageSenderAction onFinish sendMessage onFailure ");
                        sb2.append(iMError);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    }
                });
                IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PhotoMessageSenderAction onFinish sendMessage isSendDirect ");
                sb.append(message.getContent());
                sb.append(' ');
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        String str;
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith((List) aLambdaS308S0300000_34.l1, new AComparatorS62S0000000_8(10));
        C1727110uw6 c1727110uw6 = MsgPublishPreviewFragment.A;
        Activity activity = (Activity) aLambdaS308S0300000_34.l0;
        Intrinsics.checkNotNull(activity);
        ActionType actionType = ActionType.PET_AI;
        SessionInfo sessionInfo = (SessionInfo) aLambdaS308S0300000_34.l2;
        if (sessionInfo.getLoadingByHalfScreen()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        c1727110uw6.getClass();
        C1727110uw6.LIZ(activity, actionType, sessionInfo, listSortedWith, "long_press_publish", str, "long_press_publish", "private_message_publish_preview_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("holder is ");
        sb.append((InterfaceC1710670uVa) aLambdaS308S0300000_34.l2);
        return (View) C0MPV.LIZ("CellPerf/createHolderOpt", StringBuilderCache.release(sb), new ALambdaS308S0300000_34((InterfaceC1710670uVa) aLambdaS308S0300000_34.l2, (InterfaceC1710670uVa<? extends C05I4>) aLambdaS308S0300000_34.l0, (Context) aLambdaS308S0300000_34.l1, (ViewGroup) 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        ((Message) aLambdaS308S0300000_34.l1).setContent(GsonUtil.LJIIJJI((StoryVideoContent) aLambdaS308S0300000_34.l0));
        MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
        C1744550vOE c1744550vOE = new C1744550vOE((C1744610vOK) aLambdaS308S0300000_34.l2);
        multimediaSendLogger.getClass();
        MultimediaSendLogger.LIZJ(c1744550vOE);
        C1736770vBg.LJJ((Message) aLambdaS308S0300000_34.l1, new IRequestListener<Message>() { // from class: X.0JiC
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message) {
                EventBusWrapper.post(new C503580JiD(message));
            }
        });
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoMessageSenderAction onFinish sendMessage isSendDirect ");
        sb.append(((Message) aLambdaS308S0300000_34.l1).getContent());
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS308S0300000_34 aLambdaS308S0300000_34) throws JSONException {
        ((JSONObject) aLambdaS308S0300000_34.l0).put("source", "msg_center");
        ((JSONObject) aLambdaS308S0300000_34.l0).put("role", ((IMConsultSession) ((AbstractC1859050yMu) aLambdaS308S0300000_34.l1)).LJJLIL());
        JSONObject jSONObject = (JSONObject) aLambdaS308S0300000_34.l0;
        String strLJJLL = ((IMConsultSession) ((AbstractC1859050yMu) aLambdaS308S0300000_34.l1)).LJJLL();
        if (strLJJLL == null) {
            strLJJLL = "";
        }
        jSONObject.put("sec_uid", strLJJLL);
        if (((IMConsultSession) aLambdaS308S0300000_34.l2).C) {
            ((JSONObject) aLambdaS308S0300000_34.l0).put("show_back_icon", true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS308S0300000_34 aLambdaS308S0300000_34) {
        String str;
        IMConsultSession iMConsultSession = (IMConsultSession) aLambdaS308S0300000_34.l2;
        final Context context = (Context) aLambdaS308S0300000_34.l0;
        int iLJJLIL = ((IMConsultSession) aLambdaS308S0300000_34.l1).LJJLIL();
        String str2 = ((IMConsultSession) aLambdaS308S0300000_34.l1).v;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getSessionID$p$s814031694(...)");
        boolean zLJJZZI = ((IMConsultSession) aLambdaS308S0300000_34.l1).LJJZZI();
        iMConsultSession.getClass();
        if (ImAbNewReportV2Experiment.LIZ()) {
            C1752820vbZ c1752820vbZ = new C1752820vbZ(str2);
            if (C1748690vUu.LIZ(c1752820vbZ.LIZIZ)) {
                C559630LqQ.LJFF("chat mute illegal state already set", false, false, false, 14);
            }
            c1752820vbZ.LJ(C1754270vdu.LIZIZ().LJII(c1752820vbZ.LJI));
            c1752820vbZ.LIZIZ = "message_service";
            c1752820vbZ.LIZJ = "long_press";
            if (!zLJJZZI) {
                str = "on";
            } else {
                str = "off";
            }
            c1752820vbZ.LIZJ("to_status", str);
            c1752820vbZ.report();
        }
        IMConsultMsgManager.LIZLLL(Integer.valueOf(iLJJLIL), str2, !zLJJZZI, new IRequestListener<Conversation>() { // from class: X.0Eue
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                IMLog.LIZJ("changeStickTop suc");
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C398470Fd4.LIZJ(context, error, true);
                IMLog.LIZJ("changeStickTop onFailure");
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(C1750890vYS c1750890vYS, AudioPlayStatus audioPlayStatus, C1751290vZ6 c1751290vZ6, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1750890vYS;
        this.l1 = audioPlayStatus;
        this.l0 = c1751290vZ6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(SendMsgServiceLogic sendMsgServiceLogic, Context context, C1717200ug7 c1717200ug7, int i) {
        super(0);
        this.$t = i;
        this.l2 = sendMsgServiceLogic;
        this.l1 = context;
        this.l0 = c1717200ug7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS308S0300000_34(List list, List<IMessageFilter> list2, Message message, Collection<Message> collection) {
        super(0);
        this.$t = collection;
        this.l2 = list;
        this.l1 = list2;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(C1739750vGU c1739750vGU, C1739710vGQ c1739710vGQ, RecyclerView recyclerView, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1739750vGU;
        this.l1 = c1739710vGQ;
        this.l0 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(IMConsultSession iMConsultSession, Context context, IMConsultSession iMConsultSession2, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMConsultSession;
        this.l0 = context;
        this.l1 = iMConsultSession2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS308S0300000_34(InterfaceC1710670uVa interfaceC1710670uVa, InterfaceC1710670uVa<? extends C05I4> interfaceC1710670uVa2, Context context, ViewGroup viewGroup) {
        super(0);
        this.$t = viewGroup;
        this.l2 = interfaceC1710670uVa;
        this.l0 = interfaceC1710670uVa2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(InterfaceC1702310uI6 interfaceC1702310uI6, Message message, BaseReadSendStatusService baseReadSendStatusService, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1702310uI6;
        this.l0 = message;
        this.l2 = baseReadSendStatusService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0300000_34(InterfaceC1728110uxi interfaceC1728110uxi, Context context, C1718910uis c1718910uis, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1728110uxi;
        this.l0 = context;
        this.l2 = c1718910uis;
    }
}
