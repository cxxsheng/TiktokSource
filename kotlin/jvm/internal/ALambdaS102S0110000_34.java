package kotlin.jvm.internal;

import X.C11A6;
import X.C15NB;
import X.C15NF;
import X.C1709360uTT;
import X.C1742900vLZ;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C2166608Ub;
import X.C572500MQr;
import X.C970260bFN;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.SingleInputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LegacySendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LegacySendStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.FansGroupEmojiReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.FansGroupEmojiReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.InvalidCoverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.InvalidCoverState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult.ConsultTrayLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS102S0110000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(C1742900vLZ c1742900vLZ, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1742900vLZ;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(Conversation conversation, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversation;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(UrlModel urlModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = urlModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(InvalidCoverCellLogic invalidCoverCellLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = invalidCoverCellLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(IProfileCardEntryView iProfileCardEntryView, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = iProfileCardEntryView;
        this.z1 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        C572500MQr setState = (C572500MQr) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<C2166608Ub> dataList = ((ConsultTrayLogic) aLambdaS102S0110000_34.l0).phraseList;
        boolean z = aLambdaS102S0110000_34.z1;
        setState.getClass();
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return new C572500MQr(dataList, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((SingleInputUI) aLambdaS102S0110000_34.l0).setSilentLayoutVisibility(aLambdaS102S0110000_34.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        IEmojiChoosePanel iEmojiChoosePanel;
        if (((Boolean) obj).booleanValue() && (iEmojiChoosePanel = ((InputPanelUI) aLambdaS102S0110000_34.l0).emojiChoosePanel) != null) {
            iEmojiChoosePanel.LJFF(aLambdaS102S0110000_34.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        LegacySendState setState = (LegacySendState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS102S0110000_34.z1, ((LegacySendStateCellLogic) aLambdaS102S0110000_34.l0).getCurrentMessage(), setState.stateContext, setState.isWallpaperFinalSet);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        FansGroupEmojiReplyState setState = (FansGroupEmojiReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, ((FansGroupEmojiReplyCellLogic) aLambdaS102S0110000_34.l0).getBgRes(aLambdaS102S0110000_34.z1), setState.emojiList, setState.click);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        Throwable th = (Throwable) obj;
        if (aLambdaS102S0110000_34.z1) {
            ((C1742900vLZ) aLambdaS102S0110000_34.l0).Zk1().LIZIZ(th);
        } else {
            ((C1742900vLZ) aLambdaS102S0110000_34.l0).al1().LIZIZ(th);
        }
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        InvalidCoverState setState = (InvalidCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.contentValid, setState.titleText, setState.subText, ((InvalidCoverCellLogic) aLambdaS102S0110000_34.l0).getBackgroundRes(aLambdaS102S0110000_34.z1), setState.width, setState.needBorder);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        CardEntryResponse cardEntryResponse = (CardEntryResponse) obj;
        if (cardEntryResponse != null) {
            ((IProfileCardEntryView) aLambdaS102S0110000_34.l0).LJIILJJIL(cardEntryResponse.getTitle());
            if (!aLambdaS102S0110000_34.z1) {
                if (C1865790yXm.LJIILJJIL()) {
                    ((IProfileCardEntryView) aLambdaS102S0110000_34.l0).LJI(cardEntryResponse.LJJLIIIJLLLLLLLZ());
                } else {
                    ((IProfileCardEntryView) aLambdaS102S0110000_34.l0).LJI(cardEntryResponse.LJJLIIJ());
                }
            }
            ((IProfileCardEntryView) aLambdaS102S0110000_34.l0).LJIIIZ(cardEntryResponse.getSubtitle());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        AvatarState setState = (AvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, (UrlModel) aLambdaS102S0110000_34.l0, setState.resId, aLambdaS102S0110000_34.z1, setState.uiEnable, setState.contentDesc, setState.visibility, setState.clickListener, setState.longClickListener, setState.doubleClickListener, setState.blurAvatar, setState.blurRadius);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        LegacySendState setState = (LegacySendState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS102S0110000_34.z1;
        Message currentMessage = ((LegacySendStateCellLogic) aLambdaS102S0110000_34.l0).getCurrentMessage();
        LegacySendStateCellLogic legacySendStateCellLogic = (LegacySendStateCellLogic) aLambdaS102S0110000_34.l0;
        return new LegacySendState(z, currentMessage, legacySendStateCellLogic.ctx, legacySendStateCellLogic.getCellInteract().isWallpaperFinalSet());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        String barText;
        C1709360uTT setState = (C1709360uTT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS102S0110000_34.z1) {
            CharSequence barText2 = ((GeneralFloatingBar) aLambdaS102S0110000_34.l0).getBarText2();
            if (barText2 != null) {
                barText = barText2.toString();
            } else {
                barText = null;
            }
        } else {
            barText = ((GeneralFloatingBar) aLambdaS102S0110000_34.l0).getBarText();
        }
        return C1709360uTT.LIZIZ(setState, false, barText, ((GeneralFloatingBar) aLambdaS102S0110000_34.l0).getBtnText(), ((GeneralFloatingBar) aLambdaS102S0110000_34.l0).getBtnAction(), Integer.valueOf(((GeneralFloatingBar) aLambdaS102S0110000_34.l0).getBarType()), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) {
        AudioEmojiState setState = (AudioEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).getSessionInfo();
        Message currentMessage = ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).getCurrentMessage();
        boolean zIsSelfMessage = ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).isSelfMessage();
        stateHelper.getClass();
        boolean zLJIILJJIL = StateHelper.LJIILJJIL(currentMessage, zIsSelfMessage, sessionInfo);
        boolean zCanShow = ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).canShow();
        boolean z = aLambdaS102S0110000_34.z1;
        return setState.copy(zLJIILJJIL, zCanShow, z, ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).playUUid(z), ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).getCurrentMessage(), ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).getSessionInfo(), ((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0).content, Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon_wallpaper), Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon), new ALambdaS1019S0100000_34((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0, 3), new ALambdaS918S0100000_34((AudioEmojiCellLogic) aLambdaS102S0110000_34.l0, 587));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS102S0110000_34 aLambdaS102S0110000_34, Object obj) throws JSONException {
        String str;
        String str2;
        String str3;
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        Conversation conversation = (Conversation) aLambdaS102S0110000_34.l0;
        boolean z = aLambdaS102S0110000_34.z1;
        jSONObject.put("conversation_id", conversation.getConversationId());
        if (conversation.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        jSONObject.put("chat_type", str);
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        jSONObject.put("to_status", str2);
        jSONObject.put("to_user_id", C11A6.LJII(conversation));
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(conversationId);
        if (c15nbLIZLLL != null) {
            str3 = c15nbLIZLLL.c;
        } else {
            str3 = null;
        }
        jSONObject.put("if_streak", !Intrinsics.areEqual(str3, StreakLevel.LEVEL_NO_LEVEL.getLevel()) ? 1 : 0);
        for (Map.Entry<String, String> entry : it.LIZIZ.p.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        C1866710yZG.LJI("streak_show_status", jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[LOOP:0: B:39:0x0098->B:41:0x009e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS102S0110000_34 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS102S0110000_34.invoke$0(kotlin.jvm.internal.ALambdaS102S0110000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(boolean z, GeneralFloatingBar generalFloatingBar, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = generalFloatingBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(boolean z, C1742900vLZ c1742900vLZ, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c1742900vLZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(boolean z, LegacySendStateCellLogic legacySendStateCellLogic, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = legacySendStateCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(AudioEmojiCellLogic audioEmojiCellLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = audioEmojiCellLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(InputPanelUI inputPanelUI, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = inputPanelUI;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(SingleInputUI singleInputUI, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = singleInputUI;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(ConsultTrayLogic consultTrayLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = consultTrayLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0110000_34(FansGroupEmojiReplyCellLogic fansGroupEmojiReplyCellLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = fansGroupEmojiReplyCellLogic;
        this.z1 = z;
    }
}
