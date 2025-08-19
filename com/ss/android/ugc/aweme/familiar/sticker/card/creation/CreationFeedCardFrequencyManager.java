package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import X.AbstractC2236911Ca6;
import X.C1675600tb1;
import X.C2236831CZy;
import X.C2236891Ca4;
import X.C500300Jcv;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676680tcl;
import X.InterfaceC1677010tdI;
import X.InterfaceC2236921Ca7;
import android.content.Context;
import android.text.format.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardDebugToastExperiment;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.CreationCardPreloadOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ITemplateService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public abstract class CreationFeedCardFrequencyManager implements InterfaceC1677010tdI {
    public final InterfaceC1659530tB6 LIZIZ;
    public final AbstractC2236911Ca6 LIZJ;
    public final InterfaceC2236921Ca7 LIZLLL;

    public abstract String LJFF();

    public final Integer LIZLLL() {
        AbstractC2236911Ca6 abstractC2236911Ca6 = this.LIZJ;
        if (!DateUtils.isToday(abstractC2236911Ca6.LIZ())) {
            return abstractC2236911Ca6.LIZ.LJIIZILJ(0);
        }
        return abstractC2236911Ca6.LIZ.LJIIZILJ(abstractC2236911Ca6.LIZIZ().getInt("next_display_card_type_index", 0));
    }

    public final String LIZJ() {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(this.LIZJ.LIZIZ().getLong("next_creation_card_insert_time", 0L)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("todayDisplayTimes = ");
        sb.append(this.LIZJ.LIZIZ().getInt("display_count", 0));
        sb.append("\nperDayDisplayTimesLimit = ");
        sb.append(this.LIZLLL.LJJII());
        sb.append("\nnextInsertFormatTime = ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LJ() {
        String cutSameSdkVersion;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("effect_sdk_version", IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion());
        ITemplateService iTemplateService = (ITemplateService) ServiceManagerExt.getOrNull(ITemplateService.class);
        if (iTemplateService == null || (cutSameSdkVersion = iTemplateService.getCutSameSdkVersion()) == null) {
            cutSameSdkVersion = "";
        }
        linkedHashMap.put("cut_same_sdk_version", cutSameSdkVersion);
        Integer numLIZLLL = LIZLLL();
        if (numLIZLLL != null) {
            linkedHashMap.put("card_type", Integer.valueOf(numLIZLLL.intValue()));
        }
        return linkedHashMap;
    }

    public static void LIZIZ(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Iterator it = awemeList.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (!RelationService.INSTANCE.isRecUserBigCard(aweme) || !LJIIIIZZ(aweme)) {
            }
        }
    }

    public static boolean LJI(List awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        if ((awemes instanceof Collection) && awemes.isEmpty()) {
            return false;
        }
        Iterator it = awemes.iterator();
        while (it.hasNext()) {
            if (((Aweme) it.next()).isAd()) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJII(List awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        if (!(awemes instanceof Collection) || !awemes.isEmpty()) {
            Iterator it = awemes.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                Set<String> set = C1675600tb1.LIZ;
                if (C1675600tb1.LIZJ(aweme) && !LJIIIIZZ(aweme)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        String str;
        Set<String> set = C1675600tb1.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (RelationService.INSTANCE.isRecUserBigCard(aweme)) {
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str = mobParams.get("rec_user_large_card_unique_key");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "push_people")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIJJI(final C2236831CZy cardResult) {
        Intrinsics.checkNotNullParameter(cardResult, "cardResult");
        if (((Boolean) CreationCardPreloadOptimize.LIZ.getValue()).booleanValue()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.14Sm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.LJIIL(cardResult);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.car.cre2.CreationFeedCardFrequencyManager$onFeedDynamicRequestResult$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            LJIIL(cardResult);
        }
    }

    public final void LJIIL(C2236831CZy c2236831CZy) {
        Integer numValueOf;
        JSONObject jSONObject;
        JSONObject jSONObject2 = c2236831CZy.LIZLLL;
        if (jSONObject2 != null) {
            numValueOf = Integer.valueOf(jSONObject2.optInt("card_type"));
        } else {
            numValueOf = null;
        }
        if (c2236831CZy.LIZ == 0 && numValueOf != null && numValueOf.intValue() == 2) {
            try {
                JSONObject jSONObject3 = c2236831CZy.LIZLLL;
                if (jSONObject3 != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "new_face_sticker")) != null) {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "effect_id");
                    if (string != null) {
                        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS137S1100000_12(string, this, 19));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.car.cre2.cre45", "preefifnee", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final Integer LJIILIIL(boolean z) {
        AbstractC2236911Ca6 abstractC2236911Ca6 = this.LIZJ;
        if (z) {
            Integer numLJJ = abstractC2236911Ca6.LIZ.LJJ();
            if (numLJJ != null) {
                int iIntValue = numLJJ.intValue();
                int i = abstractC2236911Ca6.LIZIZ().getInt("negative_action_times", 0) + 1;
                if (i >= iIntValue) {
                    abstractC2236911Ca6.LIZIZ().storeInt("negative_action_times", 0);
                    abstractC2236911Ca6.LJFF(false, Negative.PASSIVE);
                    return Integer.valueOf(-i);
                }
                abstractC2236911Ca6.LIZIZ().storeInt("negative_action_times", i);
                return Integer.valueOf(i);
            }
            return null;
        }
        abstractC2236911Ca6.LIZIZ().storeInt("negative_action_times", 0);
        return 0;
    }

    @Override // X.InterfaceC1677010tdI
    public int LIZ(List<? extends Aweme> list) {
        boolean z;
        int iIntValue;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return -2;
        }
        int feedFetchCount = list.get(0).getFeedFetchCount();
        C2236891Ca4.LIZIZ = RangesKt___RangesKt.coerceAtLeast(Math.min(list.size(), this.LIZLLL.LJIJI()), 3);
        C2236891Ca4.LIZ = RangesKt___RangesKt.coerceAtLeast(Math.max(C2236891Ca4.LIZ, this.LIZLLL.LJJIII()), 1);
        DisableFrequencyControlStrategy.LIZ();
        if (C2236891Ca4.LIZ != feedFetchCount) {
            return -2;
        }
        if (LJI(list)) {
            C2236891Ca4.LIZ++;
            return 2;
        }
        if (LJII(list)) {
            C2236891Ca4.LIZ++;
            return 3;
        }
        LIZIZ(list);
        String strLJFF = LJFF();
        Integer numLIZLLL = LIZLLL();
        if (numLIZLLL != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = -1;
        }
        if (C500300Jcv.LIZ(iIntValue, strLJFF)) {
            this.LIZJ.LJ();
            return 4;
        }
        final Map<String, Object> mapLJ = LJ();
        int i = C2236891Ca4.LIZIZ;
        LJIIIZ(i, mapLJ);
        AlienCardTemplateManager.LIZ.LJ(BusinessIdModel.CREATION.getBusinessId(), i, i, this.LIZIZ, mapLJ, new InterfaceC1676680tcl() { // from class: X.1Ca3
            @Override // X.InterfaceC1676680tcl
            public final void LIZ(C1030540cob result) {
                Aweme aweme;
                FeedEventCardInfo feedEventCardInfo;
                FeedCardTemplateInfo feedCardTemplateInfo;
                String str;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.LJIIJ(result.LIZIZ, 0, result.LIZ, mapLJ);
                JSONObject jSONObject = null;
                C2236831CZy c2236831CZy = new C2236831CZy(0, 0, null, 15);
                int i2 = 1;
                if (result.LIZ == 1) {
                    i2 = 0;
                }
                c2236831CZy.LIZ = i2;
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                if (alienCardFetchResponse != null) {
                    List<Aweme> awemeList = alienCardFetchResponse.getAwemeList();
                    if (awemeList != null && (aweme = awemeList.get(0)) != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
                        jSONObject = new JSONObject(str);
                    }
                    c2236831CZy.LIZLLL = jSONObject;
                }
                c2236831CZy.LIZIZ = result.LIZ;
                String str2 = result.LIZIZ;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c2236831CZy.LIZJ = str2;
                this.LIZ.LJIIJJI(c2236831CZy);
            }

            @Override // X.InterfaceC1676680tcl
            public final void LJIIIIZZ(C1030540cob result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.LJIIJ(result.LIZIZ, 1, result.LIZ, mapLJ);
                C2236891Ca4.LIZ++;
                if (result.LIZ == 6) {
                    this.LIZ.LIZJ.LJ();
                    AbstractC2236911Ca6 abstractC2236911Ca6 = this.LIZ.LIZJ;
                    if (!DateUtils.isToday(abstractC2236911Ca6.LIZ())) {
                        abstractC2236911Ca6.LIZIZ().storeInt("card_null_or_empty_count", 0);
                    }
                    abstractC2236911Ca6.LIZIZ().storeInt("card_null_or_empty_count", abstractC2236911Ca6.LIZIZ().getInt("card_null_or_empty_count", 0) + 1);
                    AbstractC2236911Ca6 abstractC2236911Ca62 = this.LIZ.LIZJ;
                    if (!DateUtils.isToday(abstractC2236911Ca62.LIZ())) {
                        abstractC2236911Ca62.LIZIZ().storeInt("card_null_or_empty_count", 0);
                    }
                    int i2 = abstractC2236911Ca62.LIZIZ().getInt("card_null_or_empty_count", 0);
                    int iLJIJJ = this.LIZ.LIZLLL.LJIJJ();
                    if (i2 >= iLJIJJ) {
                        this.LIZ.LJIILJJIL(true, null);
                        if (((Boolean) CreationFeedCardDebugToastExperiment.LIZIZ.getValue()).booleanValue()) {
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("促投稿卡片 above ");
                            sb.append(iLJIJJ);
                            sb.append(" times empty");
                            DuxToast.showText(applicationContext, StringBuilderCache.release(sb));
                        }
                    }
                }
                this.LIZ.LJIIJJI(new C2236831CZy(1, result.LIZ, result.LIZIZ, 8));
            }
        }, null);
        return -1;
    }

    public final void LJIILJJIL(boolean z, Negative negative) {
        this.LIZJ.LJFF(z, negative);
    }

    public final void LJIIIZ(int i, Map requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : ((LinkedHashMap) requestParams).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue().toString());
        }
        eventMapBuilderNewBuilder.appendParam("offset", i);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, LJFF());
        eventMapBuilderNewBuilder.appendParam("code", -1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("creation_feed_card_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager", "com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager", "mobRequest", "(Ljava/util/Map;I)V", "0");
    }

    public CreationFeedCardFrequencyManager(InterfaceC1659530tB6 interfaceC1659530tB6, AbstractC2236911Ca6 abstractC2236911Ca6, InterfaceC2236921Ca7 interfaceC2236921Ca7) {
        this.LIZIZ = interfaceC1659530tB6;
        this.LIZJ = abstractC2236911Ca6;
        this.LIZLLL = interfaceC2236921Ca7;
    }

    public final void LJIIJ(String message, int i, int i2, Map requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(message, "message");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : requestParams.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue().toString());
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, LJFF());
        eventMapBuilderNewBuilder.appendParam("code", i);
        eventMapBuilderNewBuilder.appendParam("state", i2);
        eventMapBuilderNewBuilder.appendParam("message", message);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("creation_feed_card_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager", "com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager", "mobResponse", "(Ljava/util/Map;IILjava/lang/String;)V", "0");
    }
}
