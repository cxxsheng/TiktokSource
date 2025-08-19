package com.ss.android.ugc.aweme.teen.search.model;

import X.C0BKJ;
import X.C1028703tS;
import X.C1305620jyH;
import X.C2201991Azy;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final class TeenSearchHistoryManager {
    public static final TeenSearchHistoryManager LIZ;
    public static final Gson LIZIZ;
    public static List<C0BKJ> LIZJ;
    public static final LinkedHashMap<String, List<C0BKJ>> LIZLLL;

    public static List LIZIZ() {
        if (((ArrayList) LIZJ).size() > 10) {
            return ((ArrayList) LIZJ).subList(0, 10);
        }
        return CollectionsKt___CollectionsKt.toList(LIZJ);
    }

    public static void LIZJ() {
        try {
            C2201991Azy.LIZLLL("teen_search").LJIIIIZZ("teen_search_history_v2", LIZIZ.toJson(LIZLLL, new TypeToken<LinkedHashMap<String, List<? extends C0BKJ>>>() { // from class: X.0BKR
            }.getType()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.mo.tee28", "useahisinsp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    static {
        String curUserId;
        TeenSearchHistoryManager teenSearchHistoryManager = new TeenSearchHistoryManager();
        LIZ = teenSearchHistoryManager;
        Gson gson = new Gson();
        LIZIZ = gson;
        LinkedHashMap<String, List<C0BKJ>> linkedHashMap = new LinkedHashMap<>(0, 0.75f, true);
        LIZLLL = linkedHashMap;
        C1305620jyH.LIZIZ.addLoginLogoutListener(new C1028703tS(new AnonymousClass1(teenSearchHistoryManager)));
        try {
            String strLIZJ = C2201991Azy.LIZLLL("teen_search").LIZJ("teen_search_history_v2", "");
            linkedHashMap.clear();
            if (!TextUtils.isEmpty(strLIZJ)) {
                linkedHashMap.putAll((Map) gson.fromJson(strLIZJ, new TypeToken<LinkedHashMap<String, List<? extends C0BKJ>>>() { // from class: X.0BKS
                }.getType()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.mo.tee28", "geallochisinsp", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (c1305620jyH.hasLogin()) {
            curUserId = c1305620jyH.getCurUserId();
        } else {
            curUserId = "TEEN_FAKE_USER";
        }
        LIZ.getClass();
        LIZJ = LIZ(curUserId);
    }

    public static List LIZ(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap<String, List<C0BKJ>> linkedHashMap = LIZLLL;
        List<C0BKJ> list = linkedHashMap.get(str);
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        linkedHashMap.put(str, arrayList);
        if (linkedHashMap.size() > 10) {
            linkedHashMap.remove(linkedHashMap.entrySet().iterator().next().getKey());
        }
        return arrayList;
    }

    /* renamed from: com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function4<Integer, Boolean, Integer, User, Unit> {
        public AnonymousClass1(Object obj) {
            super(4, obj, TeenSearchHistoryManager.class, "onAccountResult", "onAccountResult(IZILcom/ss/android/ugc/aweme/profile/model/User;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool, Integer num2, User user) {
            invoke(num.intValue(), bool.booleanValue(), num2.intValue(), user);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke(int r5, boolean r6, int r7, com.ss.android.ugc.aweme.profile.model.User r8) {
            /*
                r4 = this;
                java.lang.Object r0 = r4.receiver
                r0.getClass()
                r0 = 3
                r3 = 2
                r2 = 1
                if (r5 == r2) goto Lf
                if (r5 == r3) goto Lf
                if (r5 == r0) goto Lf
                return
            Lf:
                java.lang.String r1 = "TEEN_FAKE_USER"
                if (r5 == r2) goto L26
                if (r5 == r0) goto L26
            L15:
                if (r8 == 0) goto L1d
                java.lang.String r1 = r8.getUid()
                if (r1 != 0) goto L1f
            L1d:
                java.lang.String r1 = "0"
            L1f:
                java.util.List r0 = com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager.LIZ(r1)
                com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager.LIZJ = r0
                return
            L26:
                java.util.LinkedHashMap<java.lang.String, java.util.List<X.0BKJ>> r0 = com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager.LIZLLL
                r0.remove(r1)
                com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager.LIZJ()
                if (r5 == r2) goto L15
                if (r5 == r3) goto L15
                goto L1f
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager.AnonymousClass1.invoke(int, boolean, int, com.ss.android.ugc.aweme.profile.model.User):void");
        }
    }
}
