package com.ss.android.ugc.aweme.poi.dcard.alienCard;

import X.AbstractC1674240tYp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.poi.dcard.DCardStats;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LifeServiceAlienCardFactory extends AbsAlienCardFactory {
    public static LifeServiceAlienCardFactory LJJ() {
        return new LifeServiceAlienCardFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final boolean LJIL() {
        return true;
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.LIFE_SERVICE;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new AbstractC1674240tYp() { // from class: X.0cKf
            @Override // X.AbstractC1674240tYp
            public final List<String> LJIIJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("dcardUpdateStats");
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJJLI(String eventName, JSONObject optJSONObject) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                super.LJIJJLI(eventName, optJSONObject);
                if (Intrinsics.areEqual(eventName, "dcardUpdateStats")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleUpdateStatsEvent params=");
                    sb.append(optJSONObject);
                    ALog.d("DCardAlienCard", StringBuilderCache.release(sb));
                    String strOptString = optJSONObject.optString("aweme_id");
                    String strOptString2 = optJSONObject.optString("invokeId");
                    String strOptString3 = optJSONObject.optString(Scene.SCENE_SERVICE);
                    if (strOptString != null && strOptString.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z && strOptString3 != null && strOptString3.length() != 0) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        JSONArray jSONArrayOptJSONArray = optJSONObject.optJSONArray("poiIds");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                arrayList.add(jSONArrayOptJSONArray.get(i).toString());
                            }
                        }
                        DCardStats.Companion.getClass();
                        DCardStats dCardStats = DCardStats.allStats.get(strOptString);
                        if (dCardStats == null) {
                            dCardStats = new DCardStats();
                            dCardStats.setScene(strOptString3);
                        }
                        if (optJSONObject.has("isDislike")) {
                            dCardStats.setDislike(optJSONObject.optBoolean("isDislike"));
                        }
                        if (optJSONObject.has("isSkip")) {
                            dCardStats.setSkip(optJSONObject.optBoolean("isSkip"));
                        }
                        if (optJSONObject.has("lastSelectTimestamp")) {
                            dCardStats.setLastSelectTimestamp(optJSONObject.optLong("lastSelectTimestamp"));
                        }
                        if (optJSONObject.has("poiIds")) {
                            dCardStats.setPoiIds(arrayList);
                        }
                        C1011970cKe.LIZ(strOptString, dCardStats);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", true);
                        jSONObject.put("aweme_id", strOptString);
                        jSONObject.put("invokeId", strOptString2);
                        LJJ("dcardUpdateStatsResult", jSONObject);
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", false);
                    jSONObject2.put("aweme_id", strOptString);
                    jSONObject2.put("invokeId", strOptString2);
                    LJJ("dcardUpdateStatsResult", jSONObject2);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map LJIJ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.alienCard.LifeServiceAlienCardFactory.LJIJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LJIJJLI(com.bytedance.ies.hunter.base.HunterContext r7, com.bytedance.ies.hunter.base.HunterContext r8) {
        /*
            r6 = this;
            java.lang.String r1 = "toString(...)"
            java.lang.String r0 = "oldHunterContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "newHunterContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.poi.dcard.experiment.AlienCardCacheOnShowExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6b
            android.net.Uri r0 = r7.LIZIZ     // Catch: java.lang.Exception -> L57
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Exception -> L57
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)     // Catch: java.lang.Exception -> L57
            android.net.Uri r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L57
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Exception -> L57
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)     // Catch: java.lang.Exception -> L57
            com.bytedance.ies.hunter.data.HunterDynamicData r0 = r7.LJIILIIL     // Catch: java.lang.Exception -> L57
            java.lang.String r3 = "aweme_id"
            r2 = 0
            if (r0 == 0) goto L34
            goto L36
        L34:
            r1 = r2
            goto L3e
        L36:
            org.json.JSONObject r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L34
            java.lang.String r1 = r0.optString(r3)     // Catch: java.lang.Exception -> L57
        L3e:
            com.bytedance.ies.hunter.data.HunterDynamicData r0 = r8.LJIILIIL     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L4a
            org.json.JSONObject r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L4a
            java.lang.String r2 = r0.optString(r3)     // Catch: java.lang.Exception -> L57
        L4a:
            boolean r0 = android.text.TextUtils.equals(r5, r4)     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L63
            boolean r0 = android.text.TextUtils.equals(r1, r2)     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L63
            goto L65
        L57:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.dc.ali2.lif6"
            java.lang.String r2 = "meecaost"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L63:
            r0 = 0
            goto L66
        L65:
            r0 = 1
        L66:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L6b:
            java.lang.Boolean r0 = super.LJIJJLI(r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.alienCard.LifeServiceAlienCardFactory.LJIJJLI(com.bytedance.ies.hunter.base.HunterContext, com.bytedance.ies.hunter.base.HunterContext):java.lang.Boolean");
    }
}
