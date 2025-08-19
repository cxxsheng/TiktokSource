package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C01ML;
import X.C0FCX;
import X.C1723450uqC;
import X.C1858430yLu;
import X.C407300FrJ;
import Y.AConsumerS123S0100000_36;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS117S1200000_36;
import kotlin.jvm.internal.ALambdaS63S1300000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UpsetSettingsExtHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(info, 10));
        Iterator it = info.iterator();
        while (it.hasNext()) {
            C407300FrJ c407300FrJ = (C407300FrJ) it.next();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c407300FrJ.LIZ);
            if (conversationLJII == null) {
                return;
            } else {
                arrayList.add(TuplesKt.to(conversationLJII, c407300FrJ));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Pair pair = (Pair) next;
            if (LIZIZ((Conversation) pair.getFirst(), ((C407300FrJ) pair.getSecond()).LIZIZ)) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            IMLog.LIZJ("no need to up set settingEx");
            return;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Pair pair2 = (Pair) it3.next();
            final long conversationShortId = ((Conversation) pair2.getFirst()).getConversationShortId();
            final int conversationType = ((Conversation) pair2.getFirst()).getConversationType();
            final List<C1858430yLu> list = ((C407300FrJ) pair2.getSecond()).LIZIZ;
            arrayList3.add(new Object(conversationShortId, conversationType, list) { // from class: X.0FrI

                @SerializedName("conversation_short_id")
                public long LIZ;

                @SerializedName("conversation_type")
                public int LIZIZ;

                @SerializedName("upsert_setting_biz_ext_req")
                public List<C1858430yLu> LIZJ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C407290FrI)) {
                        return false;
                    }
                    C407290FrI c407290FrI = (C407290FrI) obj;
                    return this.LIZ == c407290FrI.LIZ && this.LIZIZ == c407290FrI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c407290FrI.LIZJ);
                }

                public final int hashCode() {
                    long j = this.LIZ;
                    int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
                    List<C1858430yLu> list2 = this.LIZJ;
                    return i + (list2 == null ? 0 : list2.hashCode());
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UpsertConvInfo(shortId=");
                    sb.append(this.LIZ);
                    sb.append(", conversationType=");
                    sb.append(this.LIZIZ);
                    sb.append(", upsertSettingBizExt=");
                    sb.append(this.LIZJ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = conversationShortId;
                    this.LIZIZ = conversationType;
                    this.LIZJ = list;
                }
            });
        }
        CommonNetApiUtil.LIZ.batchUpsertSettingsExt(new C01ML(arrayList3)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS892S0100000_8(arrayList2, (List<? extends C0FCX>) 295), 76), new AConsumerS123S0100000_36(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper$batchUpsetSettingsExt$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("batch upsertSettingsExt error ");
                sb.append(th);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 76));
    }

    public static void LJ(String conversationId, List list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C1858430yLu c1858430yLu = (C1858430yLu) next;
                if (c1858430yLu.LIZ() != null && c1858430yLu.LIZIZ() != null) {
                    if (next != null) {
                        CommonNetApiUtil.LJIIIIZZ(conversationLJII.getConversationType(), conversationLJII.getConversationShortId(), list).subscribeOn(ImThreadManager.LIZLLL()).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS117S1200000_36(conversationLJII, (Conversation) list, (List<C1858430yLu>) conversationId, (String) 8), 76), new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(442), 76));
                        return;
                    }
                }
            }
        }
        IMLog.i("no ext update");
    }

    public static boolean LIZIZ(Conversation conversation, List list) {
        Map<String, String> linkedHashMap;
        Map<String, String> ext;
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo == null || (ext = settingInfo.getExt()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(ext)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C1858430yLu c1858430yLu = (C1858430yLu) obj;
                if (c1858430yLu.LIZ() != null && c1858430yLu.LIZIZ() != null && !Intrinsics.areEqual(c1858430yLu.LIZIZ(), linkedHashMap.get(c1858430yLu.LIZ()))) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                C1858430yLu c1858430yLu2 = (C1858430yLu) it.next();
                linkedHashMap.put(c1858430yLu2.LIZ(), c1858430yLu2.LIZIZ());
                z = true;
            }
            if (z) {
                ConversationSettingInfo settingInfo2 = conversation.getSettingInfo();
                if (settingInfo2 != null) {
                    settingInfo2.setExt(linkedHashMap);
                }
                return true;
            }
        }
        IMLog.i("no ext update");
        return false;
    }

    public static void LIZLLL(String conversationId, List list, Function0 function0) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            CommonNetApiUtil.LJIIIIZZ(conversationLJII.getConversationType(), conversationLJII.getConversationShortId(), list).subscribeOn(ImThreadManager.LIZLLL()).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS63S1300000_36(conversationLJII, (Conversation) list, (List<C1858430yLu>) conversationId, (String) function0, (Function0<Unit>) 4), 76), new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12((Function0) null, (Function0<Unit>) 472), 76));
        }
    }

    public static void LIZJ(String conversationId, List list, Function0 function0, int i) {
        Function0 function02 = function0;
        List list2 = list;
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            function02 = null;
        }
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null && LIZIZ(conversationLJII, list2)) {
            CommonNetApiUtil.LJIIIIZZ(conversationLJII.getConversationType(), conversationLJII.getConversationShortId(), list2).subscribeOn(ImThreadManager.LIZLLL()).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS63S1300000_36(conversationLJII, (Conversation) list2, (List<C1858430yLu>) conversationId, (String) function02, (Function0<Unit>) 3), 76), new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12((Function0) null, (Function0<Unit>) 471), 76));
        }
    }
}
