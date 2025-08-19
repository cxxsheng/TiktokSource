package com.bytedance.bdp.app.miniapp.se.business.preference;

import X.C1801750wsU;
import X.C1801830wsc;
import X.C1801910wsk;
import X.C1I70;
import com.bytedance.bdp.app.miniapp.se.subscribe.constant.SubscribeMessageConstant$ReminderStatus;
import com.bytedance.bdp.app.miniapp.se.subscribe.constant.SubscribeMessageConstant$ReminderType;
import com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.tt.miniapp.business.preference.PreferenceServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SePreferenceServiceImpl extends PreferenceServiceImpl {
    @Override // com.tt.miniapp.business.preference.PreferenceServiceImpl, com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService
    public JSONObject getSubscriptionsSetting() {
        String str;
        ArrayList arrayList;
        JSONObject jSONObject = new JSONObject();
        SubscribeMessageService subscribeMessageService = (SubscribeMessageService) getAppContext().getService(SubscribeMessageService.class);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        for (C1801750wsU c1801750wsU : subscribeMessageService.getAskedTemplateInfo()) {
            Long lLIZ = c1801750wsU.LIZ();
            if (lLIZ != null && lLIZ.longValue() == 1) {
                str = "accept";
            } else {
                str = "reject";
            }
            JsonUtils.Companion companion = JsonUtils.Companion;
            companion.safePutObj(jSONObject3, c1801750wsU.LIZJ(), str);
            String strLIZJ = c1801750wsU.LIZJ();
            JSONObject jSONObject4 = new JSONObject();
            companion.safePutObj(jSONObject4, "status", str);
            companion.safePutObj(jSONObject4, "alwaysSubscribe", Boolean.valueOf(Intrinsics.areEqual(c1801750wsU.LIZIZ(), Boolean.TRUE)));
            List<C1801830wsc> listLIZLLL = c1801750wsU.LIZLLL();
            if (listLIZLLL != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listLIZLLL) {
                    Long lLIZ2 = ((C1801830wsc) obj).LIZ();
                    long status = SubscribeMessageConstant$ReminderStatus.NOT_USED.getStatus();
                    if (lLIZ2 == null || lLIZ2.longValue() != status) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    C1801830wsc c1801830wsc = (C1801830wsc) it.next();
                    JSONObject jSONObject5 = new JSONObject();
                    JsonUtils.Companion companion2 = JsonUtils.Companion;
                    C1I70 c1i70 = SubscribeMessageConstant$ReminderType.Companion;
                    Long lLIZIZ = c1801830wsc.LIZIZ();
                    c1i70.getClass();
                    companion2.safePutObj(jSONObject5, "reminderType", C1I70.LIZ(lLIZIZ));
                    C1801910wsk c1801910wsk = SubscribeMessageConstant$ReminderStatus.Companion;
                    Long lLIZ3 = c1801830wsc.LIZ();
                    c1801910wsk.getClass();
                    companion2.safePutObj(jSONObject5, "reminderStatus", C1801910wsk.LIZ(lLIZ3));
                    arrayList.add(jSONObject5);
                }
            } else {
                arrayList = null;
            }
            companion.safePutObj(jSONObject4, "allowReminderWay", new JSONArray((Collection) arrayList));
            companion.safePutObj(jSONObject2, strLIZJ, jSONObject4);
        }
        JsonUtils.Companion companion3 = JsonUtils.Companion;
        companion3.safePutObj(jSONObject, "templateSettings", jSONObject2);
        companion3.safePutObj(jSONObject, "itemSettings", jSONObject3);
        companion3.safePutObj(jSONObject, "mainSwitch", Boolean.valueOf(subscribeMessageService.isMainSwitchOn()));
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SePreferenceServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
