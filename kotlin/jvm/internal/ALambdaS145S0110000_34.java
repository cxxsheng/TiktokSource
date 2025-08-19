package kotlin.jvm.internal;

import X.C1747820vTV;
import X.C1748600vUl;
import X.C1750700vY9;
import X.C1754270vdu;
import X.C1866710yZG;
import X.C970230bFK;
import X.C970240bFL;
import X.C970260bFN;
import Y.ACallableS421S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ThreadChatBottomArea;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.refresh.fully.FullyUpdateStep;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.refresh.fully.NotifyAfterFullRefreshStep;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS145S0110000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS145S0110000_34 aLambdaS145S0110000_34) {
        DisplayTiming displayTiming;
        if (aLambdaS145S0110000_34.z1) {
            displayTiming = DisplayTiming.Lazy;
        } else {
            displayTiming = DisplayTiming.WithFirstFrame;
        }
        ((ThreadChatBottomArea) aLambdaS145S0110000_34.l0).doBind(((ThreadChatBottomArea) aLambdaS145S0110000_34.l0).configInput(displayTiming), displayTiming, aLambdaS145S0110000_34.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS145S0110000_34 aLambdaS145S0110000_34) {
        if (((FullyUpdateStep) aLambdaS145S0110000_34.l0).LJI().P0 && !aLambdaS145S0110000_34.z1) {
            ((FullyUpdateStep) aLambdaS145S0110000_34.l0).LJI().LJIIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS145S0110000_34 aLambdaS145S0110000_34) {
        if (aLambdaS145S0110000_34.z1) {
            if (((AbsWidgetUI) aLambdaS145S0110000_34.l0).getMyView().getVisibility() != 0) {
                View myView = ((AbsWidgetUI) aLambdaS145S0110000_34.l0).getMyView();
                myView.clearAnimation();
                ViewExtensionKt.LJI(myView);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(150L);
                myView.startAnimation(alphaAnimation);
            }
            return Unit.INSTANCE;
        }
        ViewExtensionKt.LJI(((AbsWidgetUI) aLambdaS145S0110000_34.l0).getMyView());
        ((AbsWidgetUI) aLambdaS145S0110000_34.l0).getChannel().LJIILIIL();
        if (((AbsWidgetUI) aLambdaS145S0110000_34.l0).getChannel().LJIIL()) {
            ((AbsWidgetUI) aLambdaS145S0110000_34.l0).bind();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS145S0110000_34 aLambdaS145S0110000_34) {
        ((ChatPadServiceLogic) aLambdaS145S0110000_34.l0).d.setValue(Boolean.valueOf(aLambdaS145S0110000_34.z1));
        ChatPadServiceLogic chatPadServiceLogic = (ChatPadServiceLogic) aLambdaS145S0110000_34.l0;
        ReadOnlyProperty readOnlyProperty = chatPadServiceLogic.e;
        KProperty<?>[] kPropertyArr = ChatPadServiceLogic.i;
        ListLogicApi listLogicApi = (ListLogicApi) readOnlyProperty.getValue(chatPadServiceLogic, kPropertyArr[0]);
        if (listLogicApi != null && listLogicApi.getInBottom()) {
            ChatPadServiceLogic chatPadServiceLogic2 = (ChatPadServiceLogic) aLambdaS145S0110000_34.l0;
            ListLogicApi listLogicApi2 = (ListLogicApi) chatPadServiceLogic2.e.getValue(chatPadServiceLogic2, kPropertyArr[0]);
            if (listLogicApi2 != null) {
                listLogicApi2.startSmoothScrollToBottom("chat_pad_service_logic_orientation_change");
            }
        }
        ChatPadServiceLogic chatPadServiceLogic3 = (ChatPadServiceLogic) aLambdaS145S0110000_34.l0;
        ListLogicApi listLogicApi3 = (ListLogicApi) chatPadServiceLogic3.e.getValue(chatPadServiceLogic3, kPropertyArr[0]);
        if (listLogicApi3 != null) {
            listLogicApi3.refresh();
        }
        Iterator it = ((List) ((ChatPadServiceLogic) aLambdaS145S0110000_34.l0).f.getValue()).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS145S0110000_34 aLambdaS145S0110000_34) throws JSONException {
        C970260bFN c970260bFN = (C970260bFN) aLambdaS145S0110000_34.l0;
        if (c970260bFN != null) {
            Conversation conversation = c970260bFN.LIZ;
            JSONObject jSONObject = new JSONObject();
            C970260bFN c970260bFN2 = (C970260bFN) aLambdaS145S0110000_34.l0;
            boolean z = aLambdaS145S0110000_34.z1;
            C1748600vUl.LIZ(jSONObject, c970260bFN2);
            jSONObject.put("group_category", ConversationExtKt.LJJJI(conversation));
            jSONObject.put("group_type", ConversationExtKt.LJJJLZIJ(conversation));
            jSONObject.put("group_create_type", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation));
            jSONObject.put("user_role", ChatProfileLogger.LIZLLL(conversation));
            jSONObject.put("is_hide", z ? 1 : 0);
            C1866710yZG.LJI("group_space_streak_monster_show", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS145S0110000_34 aLambdaS145S0110000_34) {
        Context contextRequireContext;
        ((MessagesFragment3) aLambdaS145S0110000_34.l0).g.setValue(Boolean.valueOf(!aLambdaS145S0110000_34.z1));
        if (!aLambdaS145S0110000_34.z1) {
            ImTask.callInBackground("logLiveWindowShow2", new ACallableS421S0100000_34((MessagesFragment3) aLambdaS145S0110000_34.l0, 43));
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        boolean z = aLambdaS145S0110000_34.z1;
        if (((MessagesFragment3) aLambdaS145S0110000_34.l0).enableContextProvider()) {
            contextRequireContext = (Context) ((MessagesFragment3) aLambdaS145S0110000_34.l0).y.getValue();
        } else {
            contextRequireContext = ((MessagesFragment3) aLambdaS145S0110000_34.l0).requireContext();
            Intrinsics.checkNotNull(contextRequireContext);
        }
        iChatRoomServiceLIZIZ.LJJLJLI(contextRequireContext, z);
        if (!aLambdaS145S0110000_34.z1) {
            ((MessagesFragment3) aLambdaS145S0110000_34.l0).OV();
        }
        if (aLambdaS145S0110000_34.z1) {
            ((MessagesFragment3) aLambdaS145S0110000_34.l0).getClass();
            PlatformAbility.LIZIZ.getLegacy().LJJIJ();
        }
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            boolean z2 = aLambdaS145S0110000_34.z1;
            C1750700vY9.LIZIZ = !z2;
            if (z2) {
                IMFluencyTaskPoolMgr.LIZIZ("session_list");
            } else if (!C1750700vY9.LIZ) {
                IMFluencyTaskPoolMgr.LJ("session_list");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS145S0110000_34 aLambdaS145S0110000_34) throws JSONException {
        String strLIZIZ;
        String strLIZ;
        Long lLIZIZ;
        C970260bFN c970260bFN = (C970260bFN) aLambdaS145S0110000_34.l0;
        if (c970260bFN != null) {
            Conversation conversation = c970260bFN.LIZ;
            C1747820vTV c1747820vTV = c970260bFN.LIZIZ.i;
            if (c1747820vTV != null) {
                strLIZIZ = c1747820vTV.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            C1747820vTV c1747820vTV2 = ((C970260bFN) aLambdaS145S0110000_34.l0).LIZIZ.i;
            if (c1747820vTV2 != null) {
                strLIZ = c1747820vTV2.LIZ();
            } else {
                strLIZ = null;
            }
            String str = ((C970260bFN) aLambdaS145S0110000_34.l0).LIZIZ.c;
            String strLJIL = ConversationExtKt.LJIL(conversation);
            C970240bFL c970240bFLLJ = FlameAchieveCache.LJ((C970260bFN) aLambdaS145S0110000_34.l0);
            JSONObject jSONObject = new JSONObject();
            C970260bFN c970260bFN2 = (C970260bFN) aLambdaS145S0110000_34.l0;
            boolean z = aLambdaS145S0110000_34.z1;
            C1748600vUl.LIZ(jSONObject, c970260bFN2);
            jSONObject.put("pet_id", strLIZ);
            jSONObject.put("monster_color", str);
            jSONObject.put("to_user_id", strLJIL);
            jSONObject.put("level", strLIZIZ);
            jSONObject.put("is_hide", z ? 1 : 0);
            if (c970240bFLLJ != null) {
                C970230bFK c970230bFKLIZ = c970240bFLLJ.LIZ();
                if (c970230bFKLIZ != null && (lLIZIZ = c970230bFKLIZ.LIZIZ()) != null) {
                    jSONObject.put("pet_type", String.valueOf(lLIZIZ.longValue()));
                }
                Map<String, String> mapLIZIZ = c970240bFLLJ.LIZIZ();
                if (mapLIZIZ != null) {
                    for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            C1866710yZG.LJI("streak_monster_show", jSONObject);
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobStreakMonsterShow petLevel");
            sb.append(strLIZIZ);
            sb.append(" petId");
            sb.append(strLIZ);
            sb.append(" petColor");
            sb.append(str);
            sb.append(" toUserId");
            sb.append(strLJIL);
            sb.append(" conversationId");
            sb.append(conversation.getConversationId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS145S0110000_34 aLambdaS145S0110000_34) {
        RecyclerView.LayoutManager layoutManager;
        Boolean boolValueOf;
        if (((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI().LJ() || (((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI().p1 && ((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI().P0 && !aLambdaS145S0110000_34.z1)) {
            RecyclerView recyclerView = ((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI().R;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager");
            int iLJIJJ = ((ChatLinearLayoutManager) layoutManager).LJIJJ();
            IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delay check inBottom=");
            sb.append(((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI().p1);
            sb.append(" isNewestData=");
            sb.append(((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI().P0);
            sb.append(" mRecyclerView.canScrollVertically(1)=");
            RecyclerView recyclerView2 = ((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI().R;
            if (recyclerView2 != null) {
                boolValueOf = Boolean.valueOf(recyclerView2.canScrollVertically(1));
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(" lastCompletelyItemPositionInScreen=");
            sb.append(iLJIJJ);
            sb.append(" getSize()=");
            sb.append(((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJIIL().LJIJI(AdapterController.TypeEnum.IN_MEMORY));
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (iLJIJJ != ((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJIIL().LJIJI(AdapterController.TypeEnum.IN_MEMORY) - 1) {
                ChatListHandlerContext chatListHandlerContextLJI = ((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJI();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateData delayCheck ");
                sb2.append(((NotifyAfterFullRefreshStep) aLambdaS145S0110000_34.l0).LJII().LIZIZ);
                chatListHandlerContextLJI.LJIIIIZZ(StringBuilderCache.release(sb2), true, null, -1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS145S0110000_34 r14) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS145S0110000_34.invoke$6(kotlin.jvm.internal.ALambdaS145S0110000_34):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0110000_34(C970260bFN c970260bFN, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c970260bFN;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0110000_34(FullyUpdateStep fullyUpdateStep, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = fullyUpdateStep;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0110000_34(MessagesFragment3 messagesFragment3, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = messagesFragment3;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0110000_34(ChatPadServiceLogic chatPadServiceLogic, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = chatPadServiceLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0110000_34(NotifyAfterFullRefreshStep notifyAfterFullRefreshStep, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = notifyAfterFullRefreshStep;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS145S0110000_34(boolean z, boolean z2, AbsWidgetUI<logic, state> absWidgetUI) {
        super(0);
        this.$t = absWidgetUI;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0110000_34(boolean z, IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = iMStoryVideoFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0110000_34(boolean z, ThreadChatBottomArea threadChatBottomArea, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = threadChatBottomArea;
    }
}
