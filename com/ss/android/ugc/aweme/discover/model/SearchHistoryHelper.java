package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPO;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS128S0101000_26;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchHistoryHelper {
    public static final SearchHistoryHelper INSTANCE = new SearchHistoryHelper();

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_history_");
        sb.append(LiveAudienceAvatarConfig.DEFAULT);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[PHI: r7
      0x003d: PHI (r7v3 int) = (r7v1 int), (r7v4 int) binds: [B:30:0x0086, B:14:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(com.ss.android.ugc.aweme.search.model.SearchEnterParam r7) {
        /*
            java.lang.String r0 = "enterParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0gOT r3 = X.C1168060gOP.LIZIZ(r7)
            com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager r1 = com.ss.android.ugc.aweme.discover.model.SearchHistoryManager.LJ(r7)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager r1 = (com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager) r1
            java.lang.String r0 = r7.getAuthorId()
            if (r0 != 0) goto L20
            java.lang.String r0 = ""
        L20:
            java.util.List r0 = r1.LJIILL(r0)
            r2.addAll(r0)
        L27:
            com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory r1 = r3.LJIIIZ()
            if (r1 == 0) goto L84
            java.lang.Integer r0 = r1.LIZIZ()
            if (r0 == 0) goto L84
            int r7 = r0.intValue()
        L37:
            java.util.List r6 = r1.LIZ()
            if (r6 != 0) goto L42
        L3d:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L42:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Iterator r3 = r2.iterator()
        L50:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.discover.model.SearchHistory r2 = (com.ss.android.ugc.aweme.discover.model.SearchHistory) r2
            java.lang.String r1 = r2.LIZLLL()
            if (r1 == 0) goto L7d
            java.lang.String r0 = r2.LJII()
            boolean r0 = r6.contains(r0)
            if (r0 != 0) goto L7d
            boolean r0 = r4.containsKey(r1)
            if (r0 != 0) goto L7d
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.put(r1, r0)
            r5.add(r2)
        L7d:
            int r0 = r5.size()
            if (r0 < r7) goto L50
        L83:
            return r5
        L84:
            r7 = 10
            if (r1 == 0) goto L3d
            goto L37
        L89:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager
            if (r0 == 0) goto Lac
            boolean r0 = com.ss.android.ugc.aweme.settings.SearchLifeHistorySettings.LIZ()
            if (r0 == 0) goto Lac
            r0 = r1
            com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager r0 = (com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager) r0
            if (r0 == 0) goto La0
            java.util.List r1 = r0.LJJIIJ(r7)
        L9c:
            r2.addAll(r1)
            goto L27
        La0:
            com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager r1 = (com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager) r1
            java.util.List r1 = r1.LIZJ()
            java.lang.String r0 = "getSearchHistory(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L9c
        Lac:
            java.util.List r1 = r1.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L9c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper.LIZ(com.ss.android.ugc.aweme.search.model.SearchEnterParam):java.util.List");
    }

    @JvmStatic
    public static final void LIZLLL(ICrossDeviceSearchHistoryManager manager, List list, int i, TemplateData templateData) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        try {
            LJ(manager, list, false, new ALambdaS128S0101000_26(i, templateData, 0));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.sea167", "gwra2cro2devdfotem1d", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "generate param error on getWrappedCrossDeviceDataForTempData");
        }
    }

    @JvmStatic
    public static final void LJ(ICrossDeviceSearchHistoryManager manager, List<? extends Object> list, boolean z, Function1<? super List<SearchHistoryPO>, Unit> function1) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        ALambdaS484S0200000_11 aLambdaS484S0200000_11 = new ALambdaS484S0200000_11((List) list, (List<? extends Object>) function1, (Function1<? super List<SearchHistoryPO>, Unit>) 19);
        boolean z2 = !z;
        List<SearchHistoryPO> listLJFF = manager.LJFF();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            if (!((SearchHistoryPO) obj).isDeleted()) {
                arrayList.add(obj);
            }
        }
        if (z2) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (hashSet.add(((SearchHistoryPO) next).getWord())) {
                    arrayList2.add(next);
                }
            }
            arrayList = arrayList2;
        }
        aLambdaS484S0200000_11.invoke(arrayList);
    }

    public static JSONObject LIZJ(ICrossDeviceSearchHistoryManager manager, boolean z, List list, final int i, final int i2) {
        final JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            LJ(manager, list, z, new Function1<List<? extends SearchHistoryPO>, Unit>() { // from class: com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper$getWrappedCrossDeviceDataForJSB$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends SearchHistoryPO> list2) throws JSONException {
                    List<? extends SearchHistoryPO> originData = list2;
                    Intrinsics.checkNotNullParameter(originData, "originData");
                    int size = originData.size();
                    int i3 = i2;
                    if (i3 < 0) {
                        i3 = size;
                    }
                    List<? extends SearchHistoryPO> listSubList = originData.subList(RangesKt___RangesKt.coerceIn(i, 0, size), RangesKt___RangesKt.coerceIn(i + i3, 0, size));
                    JSONArray jSONArray = new JSONArray();
                    for (SearchHistoryPO searchHistoryPO : listSubList) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("word", searchHistoryPO.getWord());
                        jSONObject2.put("type", searchHistoryPO.getType());
                        jSONObject2.put("timeStamp", searchHistoryPO.getTimestamp());
                        jSONObject2.put("deep_think", searchHistoryPO.getDeepThink());
                        jSONArray.put(jSONObject2);
                    }
                    jSONObject.put("cross_device_history_data", jSONArray);
                    jSONObject.put("cross_device_history_data_size", size);
                    return Unit.INSTANCE;
                }
            });
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.sea167", "gwra2cro2devdfojsb", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "generate param error on getWrappedCrossDeviceDataForJSB");
            return jSONObject;
        }
    }
}
