package com.ss.android.ugc.aweme.im.sdk.share;

import X.C0G0D;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754310vdy;
import X.C1835810xlQ;
import X.C1838230xpK;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import Y.AContinuationS297S0200000_8;
import android.content.Context;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class CreateGroupShareUtil {
    public static final CreateGroupShareUtil LIZ = new CreateGroupShareUtil();

    public static boolean LJI(IMContact iMContact) {
        IMConversation iMConversation;
        if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && IMEnum.ConversationType.GROUP_CHAT == iMConversation.getConversationType()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(int i) {
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            C1745020vOz.LIZIZ(contextLIZJ, R.string.__res_0x7f1112ff, 0, 12);
        } else {
            C1745020vOz.LIZJ(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114beb, 10), 12);
        }
        return true;
    }

    public static int LJFF(Set set) {
        IMUser iMUser;
        if (set == null || set.isEmpty()) {
            return 0;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            IMContact iMContact = (IMContact) it.next();
            LIZ.getClass();
            if (LJI(iMContact)) {
                linkedHashSet.add(iMContact);
            } else if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null && iMUser.getFollowStatus() == 2) {
                linkedHashSet2.add(iMContact);
            } else {
                linkedHashSet3.add(iMContact);
            }
        }
        if (!(!linkedHashSet.isEmpty()) && !(!linkedHashSet3.isEmpty())) {
            return 0;
        }
        return 2;
    }

    public final void LIZLLL(List<IMContact> list, Function1<? super Long, Unit> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this != null) {
            callback.invoke(null);
            return;
        }
        Intrinsics.checkNotNull(list);
        List list2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(callback, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 294);
        Intrinsics.checkNotNullParameter(list2, "list");
        LJ(list2, null, aLambdaS892S0100000_8);
    }

    public static void LIZIZ(Context context, String msg, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(msg, "msg");
        List list2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ALambdaS134S1100000_8 aLambdaS134S1100000_8 = new ALambdaS134S1100000_8(context, msg, 13);
        Intrinsics.checkNotNullParameter(list2, "list");
        LJ(list2, null, aLambdaS134S1100000_8);
    }

    public final void LIZJ(Set<IMContact> set, SharePackage sharePackage, Function1<? super Pair<Boolean, ? extends IMContact>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((set == null || set.isEmpty()) && 1 != 0 && this != null) {
            callback.invoke(new Pair(Boolean.FALSE, null));
        } else {
            Intrinsics.checkNotNull(set);
            LJ(CollectionsKt___CollectionsKt.toMutableList((Collection) set), sharePackage, new ALambdaS892S0100000_8(callback, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 293));
        }
    }

    public static void LJ(List list, final SharePackage sharePackage, final Function1 callback2) {
        Long longOrNull;
        IMUser iMUser;
        String uid;
        Bundle extras;
        String string;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(callback2, "callback2");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ (obj instanceof IMUser)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            CrashlyticsWrapper.log("ShareCreateGroupDelegate list contain group");
            callback2.invoke(null);
            return;
        }
        HashMap map = new HashMap();
        final String str = "share";
        map.put("enter_method", "share");
        C1866710yZG.LJFF("create_group_click", map);
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("enter_method", "share")) != null) {
            str = string;
        }
        C1838230xpK.LIZ(str, str);
        CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
        final CreateGroupParams createGroupParams = new CreateGroupParams();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMContact iMContact = (IMContact) it.next();
            if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null && (uid = iMUser.getUid()) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
            } else {
                longOrNull = null;
            }
            arrayList2.add(Long.valueOf(C0G0D.LJII(longOrNull)));
        }
        createGroupParams.addUserIdList(arrayList2);
        createGroupParams.setFrom("CreateGroupShareUtil");
        createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", str), TuplesKt.to("enter_method", str), TuplesKt.to("call_from", "CreateGroupShareUtil"), TuplesKt.to("qos_type", "direct_method")));
        createGroupParams.setShowGroupPasswordCard(true);
        createGroupParams.setCallbackForInner(new Function2<Conversation, C1835810xlQ, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.share.CreateGroupShareUtil$createGroupConversation$4$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Conversation conversation, C1835810xlQ c1835810xlQ) {
                String str2;
                Bundle extras2;
                Conversation conversation2 = conversation;
                C1835810xlQ c1835810xlQ2 = c1835810xlQ;
                String string2 = null;
                if (conversation2 != null) {
                    SharePackage sharePackage2 = sharePackage;
                    String str3 = str;
                    if (sharePackage2 != null && (extras2 = sharePackage2.getExtras()) != null) {
                        string2 = extras2.getString("aid");
                    }
                    C1848800y6N.LJJIJ(conversation2.getConversationId(), "success", str3, null, null, null, null, String.valueOf(conversation2.getMemberCount()), string2, null, null, null, null, 130288);
                    if (c1835810xlQ2 != null && (str2 = c1835810xlQ2.LJ) != null && str2.length() > 0) {
                        Task.delay(1000L).continueWith(new AContinuationS297S0200000_8(conversation2, c1835810xlQ2, 2), ImThreadManager.LIZ());
                    }
                } else {
                    if (c1835810xlQ2 != null) {
                        string2 = c1835810xlQ2.LJ;
                    }
                    CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, string2);
                    int iIntValue = -1;
                    if (checkMsgInfo != null) {
                        Context contextLIZJ = C1740710vI2.LIZJ();
                        String statusMsg = checkMsgInfo.getStatusMsg();
                        if (statusMsg == null) {
                            statusMsg = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc);
                            Intrinsics.checkNotNullExpressionValue(statusMsg, "getString(...)");
                        }
                        C1745020vOz.LJ(contextLIZJ, statusMsg);
                        if (c1835810xlQ2 != null) {
                            Integer statusCode = checkMsgInfo.getStatusCode();
                            if (statusCode != null) {
                                iIntValue = statusCode.intValue();
                            }
                            c1835810xlQ2.LJFF = iIntValue;
                        }
                    } else {
                        C1745020vOz.LJ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc));
                        if (c1835810xlQ2 != null) {
                            c1835810xlQ2.LJFF = -1;
                        }
                    }
                    C1848800y6N.LJJIJ(null, "failure", "share", null, null, null, null, null, null, null, null, null, null, 131056);
                }
                callback2.invoke(conversation2);
                return Unit.INSTANCE;
            }
        });
        createGroupHelper.getClass();
        CreateGroupHelper.LIZ(createGroupParams);
    }
}
