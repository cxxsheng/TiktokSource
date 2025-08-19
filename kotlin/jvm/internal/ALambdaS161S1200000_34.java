package kotlin.jvm.internal;

import X.C1717500ugb;
import X.C1721670unK;
import X.C1754270vdu;
import X.C1754740vef;
import X.C1849320y7D;
import X.C1866710yZG;
import Y.ACallableS30S1200000_34;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.DeleteConversionRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusUpdateHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS161S1200000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1200000_34(Context context, IMUser iMUser, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l2 = iMUser;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S1200000_34(Context context, Context context2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = context;
        this.s0 = context2;
        this.l2 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        ((DeleteConversionRoute) aLambdaS161S1200000_34.l2).deleteConversation((Context) aLambdaS161S1200000_34.l1, aLambdaS161S1200000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        IMFeedLiveChannel.Companion.LIZ((Context) aLambdaS161S1200000_34.l1, (IMUser) aLambdaS161S1200000_34.l2, aLambdaS161S1200000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        SpecialResourceLoader specialResourceLoader = (SpecialResourceLoader) aLambdaS161S1200000_34.l2;
        List list = (List) aLambdaS161S1200000_34.l1;
        String str = aLambdaS161S1200000_34.s0;
        specialResourceLoader.getClass();
        Task.callInBackground(new ACallableS30S1200000_34(list, specialResourceLoader, str, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        SearchableEditText searchableEditTextM869getEditText = ((InputUI) aLambdaS161S1200000_34.l2).m869getEditText();
        if (searchableEditTextM869getEditText != null) {
            searchableEditTextM869getEditText.setText(aLambdaS161S1200000_34.s0);
        }
        ((InputUI) aLambdaS161S1200000_34.l2).sendMsgExt.putAll((Map) aLambdaS161S1200000_34.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        C1754740vef c1754740vef = C1754740vef.LIZ;
        Context context = (Context) aLambdaS161S1200000_34.l1;
        String str = aLambdaS161S1200000_34.s0;
        ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1((Function0) aLambdaS161S1200000_34.l2, (Function0<Unit>) 192);
        c1754740vef.getClass();
        C1754740vef.LJ(context, str, false, aLambdaS885S0100000_1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS161S1200000_34 aLambdaS161S1200000_34) throws JSONException {
        ((JSONObject) aLambdaS161S1200000_34.l2).put("source", "msg_center");
        ((JSONObject) aLambdaS161S1200000_34.l2).put("role", ((Conversation) aLambdaS161S1200000_34.l1).getRole());
        JSONObject jSONObject = (JSONObject) aLambdaS161S1200000_34.l2;
        String str = aLambdaS161S1200000_34.s0;
        if (str == null) {
            str = "";
        }
        jSONObject.put("sec_uid", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS161S1200000_34 aLambdaS161S1200000_34) throws JSONException {
        ((JSONObject) aLambdaS161S1200000_34.l2).put("source", "msg_center");
        ((JSONObject) aLambdaS161S1200000_34.l2).put("role", ((Conversation) aLambdaS161S1200000_34.l1).getRole());
        JSONObject jSONObject = (JSONObject) aLambdaS161S1200000_34.l2;
        String str = aLambdaS161S1200000_34.s0;
        if (str == null) {
            str = "";
        }
        jSONObject.put("sec_uid", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        boolean z;
        UserActiveStatusUpdateHelper userActiveStatusUpdateHelper = (UserActiveStatusUpdateHelper) aLambdaS161S1200000_34.l2;
        List<Message> list = (List) aLambdaS161S1200000_34.l1;
        String str = aLambdaS161S1200000_34.s0;
        userActiveStatusUpdateHelper.getClass();
        if (UserActiveStatusManager.LJIJJ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis();
            loop0: while (true) {
                z = false;
                for (Message message : list) {
                    if (message != null) {
                        if (userActiveStatusUpdateHelper.LIZ(message, message.getSecSender(), message.getCreatedAt(), jCurrentTimeMillis, linkedHashMap, str) || z) {
                            z = true;
                        }
                    }
                }
            }
            if (z) {
                C1754270vdu.LJI().LIZIZ();
            }
            userActiveStatusUpdateHelper.LIZIZ(str, linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        C1717500ugb c1717500ugbLIZ;
        MutableLiveData<C1717500ugb> mutableLiveData = ((InputDrawerUI) aLambdaS161S1200000_34.l2).tempLiveData;
        C1717500ugb value = mutableLiveData.getValue();
        if (value != null) {
            c1717500ugbLIZ = C1717500ugb.LIZ(value, aLambdaS161S1200000_34.s0, Intrinsics.areEqual((Boolean) aLambdaS161S1200000_34.l1, Boolean.TRUE), false, null, 0, 0, 56);
        } else {
            c1717500ugbLIZ = null;
        }
        mutableLiveData.setValue(c1717500ugbLIZ);
        ((InputDrawerUI) aLambdaS161S1200000_34.l2).getExposureState().postValue(((InputDrawerUI) aLambdaS161S1200000_34.l2).tempLiveData.getValue());
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update for exposureState：");
        sb.append(((InputDrawerUI) aLambdaS161S1200000_34.l2).getExposureState().getValue());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r3
      0x0049: PHI (r3v3 com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible) = 
      (r3v2 com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible)
      (r3v4 com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible)
     binds: [B:9:0x0033, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS161S1200000_34 r4) {
        /*
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible) r0
            android.widget.EditText r3 = r0.getEditTextView()
            if (r3 == 0) goto L1e
            java.lang.String r2 = r4.s0
            android.text.Editable r1 = r3.getText()
            int r0 = r3.getSelectionStart()
            r1.insert(r0, r2)
            java.lang.String r1 = "InputTextChannel.openChannel"
            java.lang.String r0 = "chat_room_input"
            com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LJII(r3, r1, r0)
        L1e:
            java.lang.Object r4 = r4.l1
            android.content.Context r4 = (android.content.Context) r4
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            r2 = 0
            if (r0 == 0) goto L4f
            if (r4 == 0) goto L4f
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi.class
            com.ss.android.ugc.aweme.RipsScene r1 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r3 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r4, r0, r1)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible r3 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible) r3
            if (r3 != 0) goto L49
            if (r4 == 0) goto L52
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r4, r0, r1)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi) r1
        L3f:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible
            if (r0 == 0) goto L44
            r2 = r1
        L44:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible r2 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible) r2
            r3 = r2
            if (r3 == 0) goto L4f
        L49:
            r2 = 0
            r1 = 4
            r0 = 1
            r3.switchInput(r1, r0, r2)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            r1 = r2
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS161S1200000_34.invoke$4(kotlin.jvm.internal.ALambdaS161S1200000_34):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS161S1200000_34 aLambdaS161S1200000_34) {
        String str;
        String str2;
        InputPanelParams inputPanelParams = (InputPanelParams) aLambdaS161S1200000_34.l2;
        String str3 = aLambdaS161S1200000_34.s0;
        List list = (List) aLambdaS161S1200000_34.l1;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", inputPanelParams.LIZ.getConversationId());
        c1849320y7D.LJJIFFI("to_user_id", inputPanelParams.LIZ.getSingleChatFromUserId());
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        c1849320y7D.LJJIFFI("from_user_id", platformAbility.getAccount().getCurUserId());
        if (inputPanelParams.LIZ.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("style", "fill");
        c1849320y7D.LJJIFFI("show_type", str3);
        String strLIZLLL = inputPanelParams.LIZLLL();
        if (strLIZLLL != null && IMExtensionsKt.isNonNullOrEmpty(strLIZLLL)) {
            c1849320y7D.LJJIFFI("group_type", strLIZLLL);
        }
        String strLJ = inputPanelParams.LJ();
        if (IMExtensionsKt.isNonNullOrEmpty(strLJ)) {
            c1849320y7D.LJJIFFI("is_host", strLJ);
        }
        if (Intrinsics.areEqual(((C1721670unK) CollectionsKt___CollectionsKt.last(list)).LJJI, "edit_fast_reply")) {
            c1849320y7D.LJJIFFI("quick_text_cnt", String.valueOf(list.size() - 1));
        }
        User curUser = platformAbility.getAccount().getCurUser();
        if (platformAbility.getEnterprise().isEnterpriseVerified(curUser)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_enterprise", str2);
        if (Intrinsics.areEqual(ProfileManager.VERSION, str2)) {
            c1849320y7D.LJJIFFI("role_id", platformAbility.getEnterprise().LIZJ(curUser));
            c1849320y7D.LJJIFFI("page_name", "chat");
        }
        ActionbarMobHelper.LIZ(c1849320y7D, (C1721670unK) CollectionsKt___CollectionsKt.firstOrNull(list));
        C1866710yZG.LJFF("chat_action_bar_show", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1200000_34(InputDrawerUI inputDrawerUI, String str, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l2 = inputDrawerUI;
        this.s0 = str;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S1200000_34(InputPanelParams inputPanelParams, InputPanelParams inputPanelParams2, String str, List<C1721670unK> list) {
        super(0);
        this.$t = list;
        this.l2 = inputPanelParams;
        this.s0 = inputPanelParams2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S1200000_34(InputUI inputUI, InputUI<inputLogic> inputUI2, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = inputUI;
        this.s0 = inputUI2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1200000_34(IInputFuncCompatible iInputFuncCompatible, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = iInputFuncCompatible;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S1200000_34(UserActiveStatusUpdateHelper userActiveStatusUpdateHelper, UserActiveStatusUpdateHelper userActiveStatusUpdateHelper2, List<Message> list, String str) {
        super(0);
        this.$t = str;
        this.l2 = userActiveStatusUpdateHelper;
        this.l1 = userActiveStatusUpdateHelper2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1200000_34(JSONObject jSONObject, Conversation conversation, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = jSONObject;
        this.l1 = conversation;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S1200000_34(SpecialResourceLoader specialResourceLoader, SpecialResourceLoader specialResourceLoader2, List<SpecialResources> list, String str) {
        super(0);
        this.$t = str;
        this.l2 = specialResourceLoader;
        this.l1 = specialResourceLoader2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1200000_34(DeleteConversionRoute deleteConversionRoute, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = deleteConversionRoute;
        this.l1 = context;
        this.s0 = str;
    }
}
