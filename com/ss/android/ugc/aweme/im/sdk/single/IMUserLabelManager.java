package com.ss.android.ugc.aweme.im.sdk.single;

import X.C0FF8;
import X.C0FQE;
import X.C568800MCl;
import Y.ACallableS392S0100000_4;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.model.UserInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class IMUserLabelManager {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(IMUser iMUser) {
        if (iMUser == null || !iMUser.isLabelInfoValid() || System.currentTimeMillis() - iMUser.getLastUpdateUserLabelInfoTime() > 86400000) {
            return true;
        }
        return false;
    }

    public static IMUser LIZIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!C568800MCl.LJFF()) {
            return (IMUser) ((LinkedHashMap) LIZJ(CollectionsKt__CollectionsKt.mutableListOf(conversation))).get(conversation.getConversationId());
        }
        throw new IllegalStateException("cannot call in main thread");
    }

    public static Map LIZJ(List conversationList) {
        List<IMContact> listLIZLLL;
        Intrinsics.checkNotNullParameter(conversationList, "conversationList");
        if (!C568800MCl.LJFF()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int size = conversationList.size();
            for (int i = 0; i < size; i++) {
                Conversation conversation = (Conversation) conversationList.get(i);
                String strLJIJ = ConversationExtKt.LJIJ(conversation);
                if (strLJIJ != null) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "IMUserLabelManager-fetchLabelSync";
                    userRequestParam.LIZIZ = strLJIJ;
                    IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                    if (LJ(iMUserLJJIFFI)) {
                        linkedHashMap2.put(strLJIJ, conversation.getConversationId());
                        arrayList.add(strLJIJ);
                    } else {
                        linkedHashMap.put(conversation.getConversationId(), iMUserLJJIFFI);
                    }
                }
            }
            if ((!arrayList.isEmpty()) && (listLIZLLL = LIZLLL(arrayList)) != null) {
                for (IMContact iMContact : listLIZLLL) {
                    if (iMContact != null && iMContact.getSecUid() != null) {
                        String secUid = iMContact.getSecUid();
                        Intrinsics.checkNotNull(secUid);
                        Object obj = linkedHashMap2.get(secUid);
                        if (obj != null) {
                            linkedHashMap.put(obj, iMContact);
                        }
                    }
                }
            }
            return linkedHashMap;
        }
        throw new IllegalStateException("cannot call in main thread");
    }

    public static List LIZLLL(List list) {
        List listLIZLLL;
        List mutableList;
        List<IMUser> data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("secUids size ");
        sb.append(list.size());
        IMLog.i(StringBuilderCache.release(sb));
        if (list.size() <= 50) {
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            IMContactAdaptDataLayer.LIZ.getClass();
            String ownerSecUid = null;
            if (IMContactAdaptDataLayer.LJIIJ()) {
                return (List) BuildersKt__BuildersKt.runBlocking$default(null, new IMUserLabelManager$fetchUserLabelInner$resultList$1$1(list, strLIZ, null), 1, null);
            }
            BuildersKt__Builders_commonKt.launch$default(IMContactAdaptDataLayer.LJ(), null, null, new IMUserLabelManager$fetchUserLabelInner$resultList$2$1(list, null), 3, null);
            UserInfo userInfoLIZIZ = CommonNetApiUtil.LIZIZ(list);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (userInfoLIZIZ != null && (data = userInfoLIZIZ.getData()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
                for (IMUser iMUser : data) {
                    iMUser.setLastUpdateUserLabelInfoTime(jCurrentTimeMillis);
                    arrayList.add(iMUser);
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            } else {
                mutableList = null;
            }
            if (userInfoLIZIZ != null) {
                ownerSecUid = userInfoLIZIZ.getOwnerSecUid();
            }
            IMUserRepository.LJJJJIZL("fetchUserLabelInner", strLIZ, null, ownerSecUid, mutableList);
            return mutableList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (list.size() - i > 50) {
            int i2 = i + 50;
            List listLIZLLL2 = LIZLLL(list.subList(i, i2));
            if (listLIZLLL2 != null) {
                arrayList2.addAll(listLIZLLL2);
            }
            i = i2;
        }
        if (i < list.size() && (listLIZLLL = LIZLLL(list.subList(i, list.size()))) != null) {
            arrayList2.addAll(listLIZLLL);
        }
        return arrayList2;
    }

    public static void LIZ(final Function1 function1, IMUser iMUser) {
        String secUid;
        List<IMContact> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(iMUser);
        final Function1<List<? extends IMUser>, Unit> function12 = new Function1<List<? extends IMUser>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager$fetchLabel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMUser> list) {
                List<? extends IMUser> list2 = list;
                if (list2 != null && (!list2.isEmpty())) {
                    IMUser iMUser2 = list2.get(0);
                    Function1<IMUser, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(iMUser2);
                    }
                } else {
                    Function1<IMUser, Unit> function14 = function1;
                    if (function14 != null) {
                        function14.invoke(null);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMutableListOf, 10));
        for (IMContact iMContact : listMutableListOf) {
            if (iMContact == null || (secUid = iMContact.getSecUid()) == null) {
                secUid = "";
            }
            arrayList.add(secUid);
        }
        ImTask.callInBackground("IMUserLabelManager_fetchLabel", new ACallableS392S0100000_4(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), 23)).continueWith(new Continuation() { // from class: X.02ha
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.isCompleted()) {
                    Function1<List<? extends IMUser>, Unit> function13 = function12;
                    if (function13 != 0) {
                        function13.invoke(task.getResult());
                    }
                } else if (task.isFaulted()) {
                    Function1<List<? extends IMUser>, Unit> function14 = function12;
                    if (function14 != null) {
                        function14.invoke(null);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the error ");
                    sb.append(task.getError());
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
