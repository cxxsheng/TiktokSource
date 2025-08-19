package kotlin.jvm.internal;

import X.C0FF8;
import X.C1754270vdu;
import X.InterfaceC1753900vdJ;
import android.content.Context;
import android.util.Pair;
import com.bd.im.model.group.tag.DisplayTagCategory;
import com.bd.im.model.group.tag.DisplayTagChooseKey;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.DisplayTagSwitch;
import com.bd.im.model.group.tag.TagCustomizedType;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.TagApplicationCellRender;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.WatchBallMatchTogetherRoute;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusUpdateHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS99S1300000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS99S1300000_34 aLambdaS99S1300000_34) {
        ((WatchBallMatchTogetherRoute) aLambdaS99S1300000_34.l3).doRealAction((Conversation) aLambdaS99S1300000_34.l2, aLambdaS99S1300000_34.s0, (Context) aLambdaS99S1300000_34.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S1300000_34 aLambdaS99S1300000_34) {
        Pair pairLIZ;
        List<InterfaceC1753900vdJ> list = (List) aLambdaS99S1300000_34.l3;
        Message message = (Message) aLambdaS99S1300000_34.l2;
        Map map = (Map) aLambdaS99S1300000_34.l1;
        String str = aLambdaS99S1300000_34.s0;
        for (InterfaceC1753900vdJ interfaceC1753900vdJ : list) {
            if (interfaceC1753900vdJ.LIZIZ(message) && (pairLIZ = interfaceC1753900vdJ.LIZ(null, message, str, map)) != null) {
                map.put(pairLIZ.first, pairLIZ.second);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS99S1300000_34 aLambdaS99S1300000_34) {
        SearchableEditText searchableEditTextM869getEditText = ((InputUI) aLambdaS99S1300000_34.l3).m869getEditText();
        if (searchableEditTextM869getEditText != null) {
            String nickname = aLambdaS99S1300000_34.s0;
            String uidS = ((IMMember) aLambdaS99S1300000_34.l2).getUidS();
            if (uidS == null) {
                uidS = "";
            }
            Map<String, String> map = (Map) aLambdaS99S1300000_34.l1;
            Intrinsics.checkNotNullParameter(nickname, "nickname");
            searchableEditTextM869getEditText.LIZLLL(0, nickname, uidS, map);
        }
        ((InputUI) aLambdaS99S1300000_34.l3).switchInput(4, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS99S1300000_34 aLambdaS99S1300000_34) {
        ((MentionServiceLogic) aLambdaS99S1300000_34.l3).LJIIZILJ().addMentionText(aLambdaS99S1300000_34.s0, ((IMMember) aLambdaS99S1300000_34.l2).getUidS(), (Map) aLambdaS99S1300000_34.l1);
        ((MentionServiceLogic) aLambdaS99S1300000_34.l3).LJIIZILJ().switchInput(4, true, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS99S1300000_34 r5) {
        /*
            java.lang.Object r2 = r5.l2
            java.util.Map r2 = (java.util.Map) r2
            r4 = 0
            if (r2 == 0) goto L1f
            java.lang.Object r0 = r5.l3
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI) r0
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType r1 = (com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType) r1
            com.ss.android.ugc.aweme.im.widget.SearchableEditText r0 = r0.m869getEditText()
            if (r0 == 0) goto L1f
            boolean r0 = r0.LJ(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 != 0) goto L42
        L1f:
            java.lang.Object r0 = r5.l3
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI) r0
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType r1 = (com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType) r1
            com.ss.android.ugc.aweme.im.widget.SearchableEditText r3 = r0.m869getEditText()
            if (r3 == 0) goto L42
            java.lang.String r0 = "atCollectionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r2 = r1.getTitle()
            int r0 = r1.getType()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r0 = 2
            r3.LIZLLL(r0, r2, r1, r4)
        L42:
            java.lang.Object r0 = r5.l3
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI) r0
            com.ss.android.ugc.aweme.im.widget.SearchableEditText r0 = r0.m869getEditText()
            if (r0 == 0) goto L69
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L69
            java.lang.String r1 = r5.s0
            if (r1 == 0) goto L69
            java.lang.Object r0 = r5.l3
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI) r0
            com.ss.android.ugc.aweme.im.widget.SearchableEditText r0 = r0.m869getEditText()
            if (r0 == 0) goto L69
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L69
            r0.append(r1)
        L69:
            java.lang.Object r3 = r5.l3
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI r3 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI) r3
            r2 = 0
            r1 = 4
            r0 = 1
            r3.switchInput(r1, r0, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS99S1300000_34.invoke$1(kotlin.jvm.internal.ALambdaS99S1300000_34):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS99S1300000_34 aLambdaS99S1300000_34) {
        Map<String, String> map = (Map) aLambdaS99S1300000_34.l2;
        if (map != null) {
            MentionServiceLogic mentionServiceLogic = (MentionServiceLogic) aLambdaS99S1300000_34.l3;
            mentionServiceLogic.LJIIZILJ().addMentionText((AtCollectionType) aLambdaS99S1300000_34.l1, map);
        } else {
            MentionServiceLogic mentionServiceLogic2 = (MentionServiceLogic) aLambdaS99S1300000_34.l3;
            mentionServiceLogic2.LJIIZILJ().addMentionText((AtCollectionType) aLambdaS99S1300000_34.l1, null);
        }
        String str = aLambdaS99S1300000_34.s0;
        if (str != null) {
            ((MentionServiceLogic) aLambdaS99S1300000_34.l3).LJIIZILJ().appendText(str);
        }
        ((MentionServiceLogic) aLambdaS99S1300000_34.l3).LJIIZILJ().switchInput(4, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS99S1300000_34 aLambdaS99S1300000_34) {
        DisplayTagSetting displayTagSettingCopy;
        if (Intrinsics.areEqual(aLambdaS99S1300000_34.s0, ((TagApplication) aLambdaS99S1300000_34.l2).getTagKey())) {
            displayTagSettingCopy = new DisplayTagSetting(DisplayTagSwitch.CLOSE.getSwitch(), DisplayTagChooseKey.ACTIVE_INFO_ITEM.getKey(), DisplayTagCategory.ACTIVE_INFO_ITEM.getCategory(), "", Integer.valueOf(TagCustomizedType.DEFAULT.getType()));
        } else {
            DisplayTagSetting displayTagSetting = (DisplayTagSetting) aLambdaS99S1300000_34.l1;
            displayTagSettingCopy = displayTagSetting.copy(displayTagSetting.tagSwitch, displayTagSetting.choose, displayTagSetting.tagCategory, "", Integer.valueOf(TagCustomizedType.DEFAULT.getType()));
        }
        ((TagApplicationCellRender) aLambdaS99S1300000_34.l3).LJIIZILJ(displayTagSettingCopy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS99S1300000_34 aLambdaS99S1300000_34) {
        if (UserActiveStatusManager.LJIJJ()) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LIZ = aLambdaS99S1300000_34.s0;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "receive_msg";
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ == null) {
                IMLog.i("UpdateHelper", "updateCacheOfUserActiveOnLikeChange,getUser == null");
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((UserActiveStatusUpdateHelper) aLambdaS99S1300000_34.l3).LIZ((Message) aLambdaS99S1300000_34.l1, iMUserLJJ.getSecUid(), ((Long) aLambdaS99S1300000_34.l2).longValue() * 1000, System.currentTimeMillis(), linkedHashMap, "property_modify")) {
                    ((UserActiveStatusUpdateHelper) aLambdaS99S1300000_34.l3).getClass();
                    C1754270vdu.LJI().LIZIZ();
                }
                ((UserActiveStatusUpdateHelper) aLambdaS99S1300000_34.l3).LIZIZ("property_modify", linkedHashMap);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S1300000_34(List list, List<InterfaceC1753900vdJ> list2, Message message, Map<String, String> map, String str) {
        super(0);
        this.$t = str;
        this.l3 = list;
        this.l2 = list2;
        this.l1 = message;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S1300000_34(MentionServiceLogic mentionServiceLogic, MentionServiceLogic mentionServiceLogic2, String str, IMMember iMMember, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = mentionServiceLogic;
        this.s0 = mentionServiceLogic2;
        this.l2 = str;
        this.l1 = iMMember;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1300000_34(String str, TagApplication tagApplication, DisplayTagSetting displayTagSetting, TagApplicationCellRender tagApplicationCellRender, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = tagApplication;
        this.l1 = displayTagSetting;
        this.l3 = tagApplicationCellRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1300000_34(String str, UserActiveStatusUpdateHelper userActiveStatusUpdateHelper, Message message, Long l, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = userActiveStatusUpdateHelper;
        this.l1 = message;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1300000_34(WatchBallMatchTogetherRoute watchBallMatchTogetherRoute, Conversation conversation, String str, Context context, int i) {
        super(0);
        this.$t = i;
        this.l3 = watchBallMatchTogetherRoute;
        this.l2 = conversation;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S1300000_34(Map map, Map<String, String> map2, MentionServiceLogic mentionServiceLogic, String str, AtCollectionType atCollectionType) {
        super(0);
        this.$t = atCollectionType;
        this.l2 = map;
        this.l3 = map2;
        this.s0 = mentionServiceLogic;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S1300000_34(Map map, Map<String, String> map2, GroupInputUI groupInputUI, String str, AtCollectionType atCollectionType) {
        super(0);
        this.$t = atCollectionType;
        this.l2 = map;
        this.l3 = map2;
        this.s0 = groupInputUI;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S1300000_34(InputUI inputUI, InputUI<inputLogic> inputUI2, String str, IMMember iMMember, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = inputUI;
        this.s0 = inputUI2;
        this.l2 = str;
        this.l1 = iMMember;
    }
}
