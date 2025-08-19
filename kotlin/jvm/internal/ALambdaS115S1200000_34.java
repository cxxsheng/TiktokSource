package kotlin.jvm.internal;

import X.C0FQE;
import X.C1431005c9;
import X.C15NB;
import X.C1747460vSv;
import X.C1747500vSz;
import X.C1747820vTV;
import X.C1750640vY3;
import X.C804190VZu;
import X.C970260bFN;
import Y.ACallableS127S0200000_34;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.assistenthelper.fragment.SmartAssistantDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleChatAtLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.model.SuggestMsgResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.FansGroupEmojiReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.PetElfCacheLogic;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import com.ss.android.ugc.aweme.im.streak.pet.route.PetElfRoute;
import com.ss.android.ugc.aweme.im.streak.pet.util.ChatRoomStreakDataCache;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class ALambdaS115S1200000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1200000_34(FansGroupEmojiReplyCellLogic fansGroupEmojiReplyCellLogic, String str, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = fansGroupEmojiReplyCellLogic;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S1200000_34(String str, String str2, List<Message> list, SessionInfo sessionInfo) {
        super(1);
        this.$t = sessionInfo;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = list;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        GreetEmojiList greetEmojiList = (GreetEmojiList) obj;
        if (greetEmojiList != null) {
            ((Function1) aLambdaS115S1200000_34.l1).invoke(greetEmojiList);
        } else {
            ((AutoGreetingEmojiBarLogic) aLambdaS115S1200000_34.l2).fetchFromNet(aLambdaS115S1200000_34.s0, (Function1) aLambdaS115S1200000_34.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        String uid;
        IMUser iMUser = (IMUser) obj;
        FansGroupEmojiReplyCellLogic fansGroupEmojiReplyCellLogic = (FansGroupEmojiReplyCellLogic) aLambdaS115S1200000_34.l2;
        String str = aLambdaS115S1200000_34.s0;
        Context context = (Context) aLambdaS115S1200000_34.l1;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        fansGroupEmojiReplyCellLogic.reply(str, context, uid);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PetElfRoute) aLambdaS115S1200000_34.l2).streakDoAction(it, (Context) aLambdaS115S1200000_34.l1, aLambdaS115S1200000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zLJJJI = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJI(((InputPanelParams) aLambdaS115S1200000_34.l2).LIZ.getSingleChatFromUserId(), ((InputPanelParams) aLambdaS115S1200000_34.l2).LIZ.getConversationId(), aLambdaS115S1200000_34.s0);
        if (zBooleanValue && zLJJJI) {
            z = true;
        } else {
            z = false;
        }
        ((Function1) aLambdaS115S1200000_34.l1).invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zLJJJJJL = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJJJL(((InputPanelParams) aLambdaS115S1200000_34.l2).LIZ.getSingleChatFromUserId(), ((InputPanelParams) aLambdaS115S1200000_34.l2).LIZ.getConversationId(), aLambdaS115S1200000_34.s0);
        if (zBooleanValue && zLJJJJJL) {
            z = true;
        } else {
            z = false;
        }
        ((Function1) aLambdaS115S1200000_34.l1).invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) throws JSONException {
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Conversation conversation = it.LIZ;
        Map<String, Object> map = IMChatMilestoneSetting.LIZ;
        C1747460vSv.LIZJ((Context) aLambdaS115S1200000_34.l1, conversation, (Message) aLambdaS115S1200000_34.l2, "continued_chat_notice", null, IMChatMilestoneSetting.LIZ(aLambdaS115S1200000_34.s0, conversation.isGroupChat()), 16);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        IMentionCompatible inputMentionCompatible;
        MentionServiceLogic mentionApi;
        List<IMMember> list = (List) obj;
        if (list != null) {
            SingleChatAtLogic singleChatAtLogic = (SingleChatAtLogic) aLambdaS115S1200000_34.l2;
            String str = aLambdaS115S1200000_34.s0;
            for (IMMember iMMember : list) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                PetAIMsgAtUtil.LIZIZ(linkedHashMap);
                if (ImInputDrawerExp.LIZ(Integer.valueOf(singleChatAtLogic.sessionInfo.getChatType()))) {
                    if (iMMember != null && (mentionApi = singleChatAtLogic.getMentionApi()) != null) {
                        mentionApi.addMentionText(iMMember, linkedHashMap);
                    }
                } else if (iMMember != null && (inputMentionCompatible = singleChatAtLogic.getInputMentionCompatible()) != null) {
                    inputMentionCompatible.addMentionText(iMMember, linkedHashMap);
                }
                if ((iMMember instanceof SingleChatAIMember) && str != null) {
                    singleChatAtLogic.mobAtPetAI(str);
                }
            }
        }
        Consumer consumer = (Consumer) aLambdaS115S1200000_34.l1;
        if (consumer != null) {
            consumer.accept(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        Context context = (Context) obj;
        if (context == null) {
            IMLog2.LJIIJ(IMModuleTag.PRELOAD, "preloadContext == null ", null);
        } else {
            NitaPreloader nitaPreloader = NitaPreloader.LIZIZ;
            String str = aLambdaS115S1200000_34.s0;
            List list = (List) aLambdaS115S1200000_34.l1;
            SessionInfo sessionInfo = (SessionInfo) aLambdaS115S1200000_34.l2;
            nitaPreloader.getClass();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Lazy lazy = NitaPreloader.LJ;
            ?? r0 = ((Map) lazy.getValue()).get(str);
            objectRef.element = r0;
            if (r0 == 0) {
                objectRef.element = new CopyOnWriteArrayList();
                ((Map) lazy.getValue()).put(str, objectRef.element);
            }
            Task.call(new ACallableS127S0200000_34(list, objectRef, 23), ImThreadManager.LJFF());
            PlatformAbility.LIZIZ.getBullet().LJIIIIZZ(list, sessionInfo, context);
            nitaPreloader.LJII(aLambdaS115S1200000_34.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        FragmentActivity fragmentActivity;
        SuggestMsgResponse suggestMsgResponse = (SuggestMsgResponse) obj;
        List<SuggestMsg> listLJJLIIIJLLLLLLLZ = suggestMsgResponse.LJJLIIIJLLLLLLLZ();
        Long lLJJLIIIJLJLI = suggestMsgResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLLLLLLLZ != null && !listLJJLIIIJLLLLLLLZ.isEmpty()) {
            Activity activityLIZIZ = C804190VZu.LIZIZ();
            if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null) {
                C1431005c9 c1431005c9 = SmartAssistantDialogFragment.Companion;
                SmartAssistantDialogFragment.EnterParams enterParams = new SmartAssistantDialogFragment.EnterParams(((SessionInfo) aLambdaS115S1200000_34.l2).getConversationId(), lLJJLIIIJLJLI, C0FQE.LIZ(), aLambdaS115S1200000_34.s0, listLJJLIIIJLLLLLLLZ);
                c1431005c9.getClass();
                Bundle bundle = new Bundle();
                bundle.putParcelable("params", enterParams);
                SmartAssistantDialogFragment smartAssistantDialogFragment = new SmartAssistantDialogFragment();
                smartAssistantDialogFragment.setArguments(bundle);
                smartAssistantDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "SmartAssistantDialogFragment");
            } else {
                IMLog.LIZJ("activity=null");
            }
        } else {
            DuxToast.showText((Context) aLambdaS115S1200000_34.l1, R.string.__res_0x7f114b15);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS115S1200000_34 aLambdaS115S1200000_34, Object obj) {
        C1747820vTV c1747820vTV;
        String strLIZ;
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String conversationId = aLambdaS115S1200000_34.s0;
        C15NB data = (C15NB) aLambdaS115S1200000_34.l1;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, C15NB> map = ChatRoomStreakDataCache.LIZ;
        if (((LinkedHashMap) map).get(conversationId) != null) {
            map.put(conversationId, data);
        }
        ((PetElfCacheLogic) aLambdaS115S1200000_34.l2).getClass();
        if (it.LIZ.isSingleChat()) {
            C15NB c15nb = it.LIZIZ;
            if ((c15nb != null && (c1747820vTV = c15nb.i) != null && (strLIZ = c1747820vTV.LIZ()) != null && (!Intrinsics.areEqual(strLIZ, "0"))) || !C1750640vY3.LIZ(it.LIZIZ.a)) {
                PetInviteCache.LJI(it, false, AFLambdaS392S0000000_34.get$arr$(268));
                FlameAchieveCache.LJIIJ(it, false, false, null, 14);
            }
        } else if (it.LIZ.isGroupChat() && (C1747500vSz.LIZLLL(it.LIZ) || !C1750640vY3.LIZ(it.LIZIZ.a))) {
            FlameAchieveCache.LJIIJ(it, false, false, null, 14);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS115S1200000_34 r7, java.lang.Object r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS115S1200000_34.invoke$10(kotlin.jvm.internal.ALambdaS115S1200000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S1200000_34(Function1 function1, Function1<? super GreetEmojiList, Unit> function12, AutoGreetingEmojiBarLogic autoGreetingEmojiBarLogic, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.l2 = function12;
        this.s0 = autoGreetingEmojiBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1200000_34(Activity activity, Conversation conversation, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.l2 = conversation;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1200000_34(Context context, SessionInfo sessionInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = sessionInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S1200000_34(Consumer consumer, Consumer<List<SingleChatAIMember>> consumer2, SingleChatAtLogic singleChatAtLogic, String str) {
        super(1);
        this.$t = str;
        this.l1 = consumer;
        this.l2 = consumer2;
        this.s0 = singleChatAtLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1200000_34(PetElfRoute petElfRoute, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = petElfRoute;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S1200000_34(InputPanelParams inputPanelParams, InputPanelParams inputPanelParams2, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = inputPanelParams;
        this.s0 = inputPanelParams2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1200000_34(String str, C15NB c15nb, PetElfCacheLogic petElfCacheLogic, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c15nb;
        this.l2 = petElfCacheLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1200000_34(String str, Context context, Message message, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
        this.l2 = message;
    }
}
