package com.bytedance.android.ug.expore.suggestion.oppo.card;

import X.C0I09;
import X.C463150HzC;
import X.C463200HzH;
import X.C463750I0k;
import X.C463800I0p;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.model.ReportAction;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class BaseCardStrategy {
    public volatile C463750I0k LIZ;
    public volatile ServiceCard LIZIZ;

    public abstract String LIZ();

    public void LJ() {
    }

    public void LJII(JSONObject params, C463750I0k currentMessage) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
    }

    public void LIZJ(ServiceCard card, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(card, "card");
        C463150HzC.LIZ(4, "OppoSeedlingCard", "on click");
    }

    public void LIZLLL(ServiceCard card, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(card, "card");
        LIZIZ(card, "on hide");
    }

    public void LJI(ServiceCard card, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(card, "card");
        LIZIZ(card, "on update data");
    }

    public void LJFF(ServiceCard card, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(card, "card");
        LIZIZ(card, "on show");
        this.LIZIZ = card;
        C463750I0k c463750I0k = this.LIZ;
        if (c463750I0k != null) {
            C0I09.LIZ(ReportAction.SHOW, c463750I0k);
        }
    }

    public String LJIIIIZZ(ServiceCard card, C463750I0k currentMessage) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        String strLIZLLL = currentMessage.LIZLLL();
        if (strLIZLLL == null) {
            return null;
        }
        int i = UserEngagementManager.LIZ;
        return C463200HzH.LIZ.LIZIZ().convertUriWithCardInfo(card, strLIZLLL);
    }

    public final void LIZIZ(ServiceCard serviceCard, String message) {
        Intrinsics.checkNotNullParameter(serviceCard, "serviceCard");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(serviceCard.getHost());
        sb.append(serviceCard.getIndexId());
        sb.append('_');
        sb.append(LIZ());
        sb.append(": ");
        sb.append(message);
        C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb));
    }

    public final void LJIIJ(ServiceCard card, C463750I0k currentMessage, boolean z) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        this.LIZ = currentMessage;
        try {
            currentMessage.LJI(currentMessage.LJII);
            C463800I0p c463800I0pLJ = currentMessage.LJ();
            if (c463800I0pLJ != null) {
                c463800I0pLJ.LIZJ(c463800I0pLJ.LIZJ);
            }
            currentMessage.LJII(LJIIIIZZ(card, currentMessage));
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), currentMessage);
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            LJII(jSONObjectAnyToJSONObject, currentMessage);
            int i = UserEngagementManager.LIZ;
            C463200HzH.LIZ.LIZIZ().updateCardUIData(card, jSONObjectAnyToJSONObject, z);
            C0I09.LIZ(ReportAction.DONATION, currentMessage);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update message success: ");
            sb.append(jSONObjectAnyToJSONObject);
            LIZIZ(card, StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.opp.car.bas153", "ud", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update message failed: ");
            sb2.append(e.getMessage());
            C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(com.bytedance.user.engagement.service.model.ServiceCard r12, X.C463750I0k r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy.LJIIIZ(com.bytedance.user.engagement.service.model.ServiceCard, X.0I0k, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
