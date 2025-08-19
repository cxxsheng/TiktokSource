package com.ss.android.ugc.aweme.im.sdk.share.helper;

import X.C0LKR;
import X.C1082790eAs;
import X.C1711230uWU;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1841960xvL;
import X.C1844520xzT;
import X.C1844780xzt;
import X.C1845010y0G;
import X.C1845030y0I;
import X.C1865690yXc;
import X.C559630LqQ;
import Y.ACallableS129S0200000_36;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.setting.ActivityFinishingSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.IBottomToast;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMChatShareHelper {
    public static final IMChatShareHelper LIZ = new IMChatShareHelper();
    public static final int LIZIZ;
    public static String LIZJ;
    public static long LIZLLL;
    public static final int LJ;
    public static WeakReference<IBottomToast> LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class MarginBottomSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MarginBottomSource[] $VALUES;
        public static final MarginBottomSource FEED;
        public final String value = "feed";

        public static EnumEntries<MarginBottomSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static MarginBottomSource[] values() {
            return (MarginBottomSource[]) $VALUES.clone();
        }

        static {
            MarginBottomSource marginBottomSource = new MarginBottomSource();
            FEED = marginBottomSource;
            MarginBottomSource[] marginBottomSourceArr = {marginBottomSource};
            $VALUES = marginBottomSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(marginBottomSourceArr);
        }

        public static MarginBottomSource valueOf(String str) {
            return (MarginBottomSource) Enum.valueOf(MarginBottomSource.class, str);
        }
    }

    public static boolean LIZ() {
        if (!AbImShareCandidateReduceExp.LIZ().LIZ() && !C1748690vUu.LIZIZ(AbImShareCandidateReduceExp.LIZ().LIZJ())) {
            return false;
        }
        return true;
    }

    public static void LJIIJJI() {
        IBottomToast iBottomToast;
        WeakReference<IBottomToast> weakReference = LJFF;
        if (weakReference != null && (iBottomToast = weakReference.get()) != null) {
            iBottomToast.dismiss(false);
        }
    }

    static {
        AhaUtil.Companion.getClass();
        LIZIZ = C1865690yXc.LIZ(38.0f);
        LIZJ = "";
        LJ = C1865690yXc.LIZ(2.0f);
    }

    public static String LIZLLL() {
        List<C1082790eAs> listLIZIZ;
        StringBuilder sb = new StringBuilder("");
        C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
        if (c1844780xztLIZ != null && (listLIZIZ = c1844780xztLIZ.LIZIZ()) != null) {
            for (C1082790eAs c1082790eAs : listLIZIZ) {
                if (2 == c1082790eAs.LIZJ()) {
                    String strLIZIZ = c1082790eAs.LIZIZ();
                    if (strLIZIZ != null) {
                        sb.append(strLIZIZ);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                } else if (1 == c1082790eAs.LIZJ()) {
                    sb.append(C1754620veT.LIZJ(c1082790eAs.LJ()));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJIIIZ(List list) {
        if (list == null) {
            return;
        }
        try {
            C1754050vdY.LJ().LIZ.storeString("key_single_recent_share_info", GsonUtil.LJIIJJI(list));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "sesinrec5shinf1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
    }

    public static int LIZJ(List list) {
        List<C1082790eAs> listLIZIZ;
        int i = 0;
        if (list == null) {
            return 0;
        }
        C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
        if (c1844780xztLIZ != null && (listLIZIZ = c1844780xztLIZ.LIZIZ()) != null) {
            for (C1082790eAs c1082790eAs : listLIZIZ) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    IMContact iMContact = (IMContact) it.next();
                    if ((2 == c1082790eAs.LIZJ() && (iMContact instanceof IMConversation) && Intrinsics.areEqual(c1082790eAs.LIZIZ(), ((IMConversation) iMContact).getConversationId())) || (1 == c1082790eAs.LIZJ() && (iMContact instanceof IMUser) && Intrinsics.areEqual(c1082790eAs.LJ(), ((IMUser) iMContact).getUid()))) {
                        i++;
                        break;
                    }
                }
            }
        }
        return i;
    }

    public static boolean LJII(IMContact iMContact) {
        C1844780xzt c1844780xztLIZ;
        List<C1082790eAs> listLIZIZ;
        if (iMContact == null || (c1844780xztLIZ = C1845010y0G.LIZ()) == null || (listLIZIZ = c1844780xztLIZ.LIZIZ()) == null) {
            return false;
        }
        for (C1082790eAs c1082790eAs : listLIZIZ) {
            if ((2 == c1082790eAs.LIZJ() && (iMContact instanceof IMConversation) && Intrinsics.areEqual(c1082790eAs.LIZIZ(), ((IMConversation) iMContact).getConversationId())) || (1 == c1082790eAs.LIZJ() && (iMContact instanceof IMUser) && Intrinsics.areEqual(c1082790eAs.LJ(), ((IMUser) iMContact).getUid()))) {
                return true;
            }
        }
        return false;
    }

    public static void LJIIIIZZ(List list) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1845030y0I c1845030y0ILIZ = C1844520xzT.LIZ((IMContact) it.next());
                if (c1845030y0ILIZ != null) {
                    arrayList.add(c1845030y0ILIZ);
                }
            }
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C1845030y0I) it2.next()).LJFF());
            }
        } else {
            arrayList = null;
        }
        Task.call(new ACallableS129S0200000_36(arrayList2, arrayList, 12), ImThreadManager.LJFF());
    }

    public static int LJ(String str) {
        List listTake;
        Long lValueOf;
        if (str == null) {
            return 0;
        }
        List<Conversation> listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(AFLambdaS365S0000000_12.get$arr$(438));
        if (listLIZIZ != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            for (Conversation conversation : listLIZIZ) {
                Message lastMessage = conversation.getLastMessage();
                if (lastMessage != null) {
                    lValueOf = Long.valueOf(lastMessage.getCreatedAt());
                } else {
                    lValueOf = null;
                }
                arrayList.add(new Pair(lValueOf, conversation.getConversationId()));
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02By
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t3).getFirst(), (Long) ((Pair) t2).getFirst());
                }
            });
            if (listSortedWith != null && (listTake = CollectionsKt___CollectionsKt.take(listSortedWith, 3)) != null) {
                int i = 0;
                for (Object obj : listTake) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(str, ((Pair) obj).getSecond())) {
                        return i2;
                    }
                    i = i2;
                }
            }
        }
        return 0;
    }

    public static String LJFF(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            String string = context.getResources().getString(R.string.__res_0x7f1112e5);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getResources().getString(R.string.__res_0x7f1112e2);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static Activity LJI(FloatingTipsParams floatingTipsParams, Context context) {
        Context context2;
        boolean z;
        Activity topActivity = ActivityStack.getTopActivity();
        View view = floatingTipsParams.LIZ;
        Activity activity = null;
        if (view != null) {
            context2 = view.getContext();
        } else {
            context2 = null;
        }
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        }
        if (!((Boolean) ActivityFinishingSetting.LIZ.getValue()).booleanValue() || ((context instanceof Activity) && !((Activity) context).isFinishing())) {
            z = true;
        } else {
            z = false;
        }
        if (floatingTipsParams.LIZ != null && activity != null) {
            return activity;
        }
        if (!(context instanceof RelationSelectActivity) && (context instanceof Activity) && z) {
            return (Activity) context;
        }
        if (topActivity instanceof RelationSelectActivity) {
            return ActivityStack.getPreviousActivity();
        }
        return topActivity;
    }

    public static boolean LIZIZ(Context context, List curSelectList) {
        List<C1082790eAs> listLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curSelectList, "curSelectList");
        C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
        if (c1844780xztLIZ != null && (listLIZIZ = c1844780xztLIZ.LIZIZ()) != null) {
            int i = 0;
            for (C1082790eAs c1082790eAs : listLIZIZ) {
                int iLIZJ = c1082790eAs.LIZJ();
                Iterator it = curSelectList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        IMContact iMContact = (IMContact) it.next();
                        if (2 == iLIZJ) {
                            if (!(iMContact instanceof IMConversation) || !Intrinsics.areEqual(((IMConversation) iMContact).getConversationId(), c1082790eAs.LIZIZ())) {
                            }
                        } else if (1 != iLIZJ || !(iMContact instanceof IMUser) || !Intrinsics.areEqual(iMContact.getSecUid(), c1082790eAs.LIZLLL())) {
                        }
                    } else {
                        i++;
                        break;
                    }
                }
            }
            if (curSelectList.size() + i > 25) {
                C1745020vOz.LJIIIIZZ(context, context.getString(R.string.__res_0x7f114beb, 25), 0, 12);
                return false;
            }
        }
        return true;
    }

    public static void LJIIJ(IMChatShareHelper iMChatShareHelper, Context context, List contacts, String str, String str2, Integer num, Map map, int i) {
        Member member;
        Map extraMobParams = map;
        Integer num2 = num;
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            extraMobParams = new HashMap();
        }
        iMChatShareHelper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(extraMobParams, "extraMobParams");
        IMContact iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(contacts, 0);
        if (iMContact != null) {
            contacts.size();
            String str3 = "share_toast";
            if (!Intrinsics.areEqual(str2, PlatformAbility.LIZIZ.getAvTools().LJIJJLI())) {
                if (!TextUtils.equals(str, "long_press_group") && !TextUtils.equals(str, "click_share_comment_group")) {
                    if (TextUtils.equals(str, "click_invite_group_member_snack_bar")) {
                        if (str != null) {
                            str3 = str;
                        }
                        extraMobParams.put("enter_method", str3);
                    } else if (ABIMSendMessageResponseMobRefactor.LIZ() && TextUtils.equals(str, "push_interaction_toast")) {
                        str3 = "push_interaction_toast";
                    }
                } else if (str != null) {
                    str3 = str;
                }
            }
            String str4 = "";
            if (iMContact instanceof IMConversation) {
                IMConversation iMConversation = (IMConversation) iMContact;
                if (TextUtils.equals(iMConversation.getConversationId(), LIZJ) && System.currentTimeMillis() - LIZLLL <= 100) {
                    return;
                }
                LIZJ = iMConversation.getConversationId();
                LIZLLL = System.currentTimeMillis();
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                c0lkr.LIZLLL = iMConversation.getConversationId();
                if (str2 != null) {
                    str4 = str2;
                }
                c0lkr.LJI = str4;
                c0lkr.LJII = str3;
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setNeedHalfScreen(true);
                businessExtra.setEnterFromEnum(6);
                Conversation conversationLIZ = C1841960xvL.LIZ(iMContact);
                if (conversationLIZ != null) {
                    member = conversationLIZ.getMember();
                } else {
                    member = null;
                }
                businessExtra.setAutoFocus(!C1711230uWU.LIZLLL(member));
                businessExtra.setWithFastEmoji(true);
                businessExtra.setHalfContainerType(num2);
                c0lkr.LJIIIIZZ = businessExtra;
                c0lkr.LIZIZ(extraMobParams);
                iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                return;
            }
            if (!(iMContact instanceof IMUser)) {
                return;
            }
            IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
            C0LKR c0lkr2 = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr2.LIZIZ = ((IMUser) iMContact).getUid();
            if (str2 != null) {
                str4 = str2;
            }
            c0lkr2.LJI = str4;
            c0lkr2.LJII = str3;
            EnterChatParamsV2.BusinessExtra businessExtra2 = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra2.setNeedHalfScreen(true);
            businessExtra2.setEnterFromEnum(6);
            businessExtra2.setAutoFocus(true);
            businessExtra2.setWithFastEmoji(true);
            businessExtra2.setHalfContainerType(num2);
            c0lkr2.LJIIIIZZ = businessExtra2;
            c0lkr2.LIZIZ(extraMobParams);
            iChatRoomServiceLIZIZ2.LJJLIIIJJI(context, c0lkr2.LIZ(), null);
        }
    }
}
