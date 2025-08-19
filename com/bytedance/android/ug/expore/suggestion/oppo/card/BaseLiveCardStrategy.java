package com.bytedance.android.ug.expore.suggestion.oppo.card;

import O.O;
import X.C404620Fmz;
import X.C463150HzC;
import X.C463200HzH;
import X.C463430Hze;
import X.C463700I0f;
import X.C463750I0k;
import X.C463770I0m;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.android.ug.expore.suggestion.SuggestionCacheUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class BaseLiveCardStrategy extends BaseCardStrategy {
    public final Mutex LIZJ = MutexKt.Mutex$default(false, 1, null);
    public long LIZLLL;
    public final TransmitHandler LJ;
    public boolean LJFF;

    public abstract int LJIILIIL();

    public BaseLiveCardStrategy() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseLiveCardStrategy_<init>_handler");
        this.LJ = transmitHandler;
    }

    public final LinkedList<C463430Hze> LJIIL(ServiceCard serviceCard) {
        String strC = O.C("live_data_list_", C463700I0f.LIZ(serviceCard));
        LIZIZ(serviceCard, O.C("get cache live data list, liveDataCacheKey is: ", strC));
        String string = SuggestionCacheUtils.LIZ().getString(strC, "");
        if (TextUtils.isEmpty(string)) {
            return new LinkedList<>();
        }
        try {
            Object objFromJson = GsonUtil.getGson().fromJson(string, new TypeToken<LinkedList<C463430Hze>>() { // from class: X.0I0n
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            return (LinkedList) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.opp.car.bas33", "gcalivdli", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(serviceCard, O.C("parse cache live data exception", e.getMessage()));
            return new LinkedList<>();
        }
    }

    public final void LJIILJJIL(ServiceCard serviceCard) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("intentType", LJIILIIL());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.opp.car.bas33", "rremsee5car", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeSeedlingCard failed ");
            sb.append(e.getMessage());
            C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb));
        }
        C463150HzC.LIZIZ("OppoSeedlingCard", "report remove seedling card");
        int i = UserEngagementManager.LIZ;
        C463200HzH.LIZ.LIZIZ().sendEvent(new C404620Fmz(16103, "CANCEL_INTENT_EVENT", jSONObject, 8));
        LJIILL(serviceCard, new LinkedList());
    }

    public static void LJIILL(ServiceCard serviceCard, LinkedList linkedList) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_data_list_");
        sb.append(C463700I0f.LIZ(serviceCard));
        SuggestionCacheUtils.LIZ().storeString(StringBuilderCache.release(sb), GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedList));
    }

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final String LJIIIIZZ(ServiceCard card, C463750I0k currentMessage) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        String strLJIIIIZZ = super.LJIIIIZZ(card, currentMessage);
        if (strLJIIIIZZ == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLJIIIIZZ).buildUpon();
        builderBuildUpon.appendQueryParameter("liveId", currentMessage.LIZ);
        return builderBuildUpon.toString();
    }

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final void LIZJ(ServiceCard card, JSONObject jSONObject) {
        String strOptString;
        String queryParameter;
        Intrinsics.checkNotNullParameter(card, "card");
        super.LIZJ(card, jSONObject);
        C463430Hze c463430Hze = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("uri");
        } else {
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            LIZIZ(card, "empty uri, stop execute");
            return;
        }
        try {
            queryParameter = Uri.parse(strOptString).getQueryParameter("liveId");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.opp.car.bas33", "ocarcl", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(card, O.C("onCardClick exception，", e.getMessage()));
            queryParameter = "";
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        LIZIZ(card, O.C("on click for liveId = ", queryParameter));
        Iterator<C463430Hze> it = LJIIL(card).iterator();
        while (it.hasNext()) {
            C463430Hze next = it.next();
            if (TextUtils.equals(queryParameter, next.LIZ)) {
                c463430Hze = next;
            }
        }
        if (c463430Hze != null) {
            LJIILLIIL(card, c463430Hze, "mode_on_click");
            this.LJFF = true;
        }
    }

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final void LJFF(final ServiceCard card, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(card, "card");
        super.LJFF(card, jSONObject);
        if (this.LJFF) {
            LIZIZ(card, "has update by other times, give up execute");
            this.LJFF = false;
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0I0l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILLIIL(card, null, "mode_on_hide");
            }
        };
        QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
        if (jCurrentTimeMillis < 2000) {
            LIZIZ(card, "update too much, reject runnable execute");
        } else if (jCurrentTimeMillis < 5000) {
            LIZIZ(card, "update too much, delay for runnable execute");
            this.LJ.postDelayed(runnable, Math.max(5000 - jCurrentTimeMillis, 1000L));
        } else {
            this.LJ.postDelayed(runnable, 1000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.user.engagement.service.model.ServiceCard r6, org.json.JSONObject r7) {
        /*
            r5 = this;
            java.lang.String r0 = "card"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.LJI(r6, r7)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "origin data is "
            r1.append(r0)
            if (r7 == 0) goto L27
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7)
        L18:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.LIZIZ(r6, r0)
            java.lang.String r3 = ""
            if (r7 == 0) goto L31
            goto L29
        L27:
            r0 = 0
            goto L18
        L29:
            java.lang.String r0 = "message"
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Exception -> L6b
            if (r0 != 0) goto L32
        L31:
            r0 = r3
        L32:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6b
            r1.<init>(r0)     // Catch: java.lang.Exception -> L6b
            java.lang.String r0 = "id"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Exception -> L6b
            if (r2 != 0) goto L40
            r2 = r3
        L40:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L6b
            if (r0 == 0) goto L4c
            java.lang.String r0 = "invalid live id"
            r5.LIZIZ(r6, r0)     // Catch: java.lang.Exception -> L6b
            return
        L4c:
            java.lang.String r0 = "scene"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Exception -> L6b
            if (r0 == 0) goto L56
            r3 = r0
        L56:
            java.lang.String r0 = "scene_priority"
            int r0 = r1.optInt(r0)     // Catch: java.lang.Exception -> L6b
            X.0Hze r1 = new X.0Hze     // Catch: java.lang.Exception -> L6b
            r1.<init>(r2, r3, r0)     // Catch: java.lang.Exception -> L6b
            java.lang.String r0 = "mode_on_update"
            r5.LJIILLIIL(r6, r1, r0)     // Catch: java.lang.Exception -> L6b
            r0 = 1
            r5.LJFF = r0     // Catch: java.lang.Exception -> L6b
            return
        L6b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ug.exp.sug.opp.car.bas33"
            java.lang.String r0 = "oud"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parse intent params exception: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.LIZIZ(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.suggestion.oppo.card.BaseLiveCardStrategy.LJI(com.bytedance.user.engagement.service.model.ServiceCard, org.json.JSONObject):void");
    }

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final void LJII(JSONObject params, C463750I0k currentMessage) throws JSONException {
        Integer numLIZ;
        long jLongValue;
        SimpleDateFormat simpleDateFormat;
        Long lLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("live_info");
        boolean z = true;
        if (jSONObjectOptJSONObject != null) {
            C463770I0m c463770I0mLIZJ = currentMessage.LIZJ();
            if (c463770I0mLIZJ != null && (lLIZIZ = c463770I0mLIZJ.LIZIZ()) != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            long j = jLongValue * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j);
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTimeInMillis(jCurrentTimeMillis);
            if (calendar2.get(1) == calendar3.get(1) && calendar2.get(6) == calendar3.get(6)) {
                simpleDateFormat = new SimpleDateFormat("今日HH:mm", Locale.getDefault());
            } else {
                simpleDateFormat = new SimpleDateFormat("M月d日HH:mm", Locale.getDefault());
            }
            String str = simpleDateFormat.format(calendar.getTime());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            jSONObjectOptJSONObject.put("start_time_str", str);
        }
        C463770I0m c463770I0mLIZJ2 = currentMessage.LIZJ();
        if (c463770I0mLIZJ2 != null && (numLIZ = c463770I0mLIZJ2.LIZ()) != null && numLIZ.intValue() > 1) {
            z = false;
        }
        params.put("is_prepare", z);
    }

    public final void LJIILLIIL(ServiceCard serviceCard, C463430Hze c463430Hze, String str) {
        LIZIZ(serviceCard, "updateDataAsync execute");
        this.LIZLLL = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new BaseLiveCardStrategy$updateDataAsync$1(this, serviceCard, c463430Hze, str, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(com.bytedance.user.engagement.service.model.ServiceCard r18, X.C463430Hze r19, java.lang.String r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.suggestion.oppo.card.BaseLiveCardStrategy.LJIIJJI(com.bytedance.user.engagement.service.model.ServiceCard, X.0Hze, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
