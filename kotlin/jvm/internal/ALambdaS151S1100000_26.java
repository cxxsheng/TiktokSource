package kotlin.jvm.internal;

import X.C1205590hMw;
import X.C1214430hbC;
import X.C1214550hbO;
import X.InterfaceC1057950dWo;
import X.InterfaceC1214200hap;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Response;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.service.ColdStartResponse;
import com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.search_article.presenter.FeedLongArticleLynxPresenter;
import com.ss.android.ugc.aweme.feed.search_article.tracker.ArticleFeedLoadStatusEvent;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.tts.TTSDebugDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.zlink.DefaultLinkManagerImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import defpackage.SearchAiStreamControlVM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ALambdaS151S1100000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        ALog.e("LongLinkClickImpl", "Throwable=", (Throwable) obj);
        HubbleLongLinkClickImpl hubbleLongLinkClickImpl = (HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1;
        hubbleLongLinkClickImpl.hasGetFetchResponse = true;
        hubbleLongLinkClickImpl.mobCodeStartRequestFinish(aLambdaS151S1100000_26.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ClipboardCompat.setText(((TTSDebugDialog) aLambdaS151S1100000_26.l1).getActivity(), "", aLambdaS151S1100000_26.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ClipboardCompat.setText(((TTSDebugDialog) aLambdaS151S1100000_26.l1).getActivity(), "", aLambdaS151S1100000_26.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() != null && (Intrinsics.areEqual(it.getId(), aLambdaS151S1100000_26.s0) || AnswerUtilsKt.LJIIJ(it, aLambdaS151S1100000_26.s0))) {
            AiCardClientDataHolder aiCardClientDataHolder = ((SearchAiStreamControlVM) aLambdaS151S1100000_26.l1).LIZ;
            String id = it.getId();
            Intrinsics.checkNotNull(id);
            aiCardClientDataHolder.LJIIJ(id);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() != null && (Intrinsics.areEqual(it.getId(), aLambdaS151S1100000_26.s0) || AnswerUtilsKt.LJIIJ(it, aLambdaS151S1100000_26.s0))) {
            AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) aLambdaS151S1100000_26.l1;
            String id = it.getId();
            Intrinsics.checkNotNull(id);
            aiCardClientDataHolder.LJIIJ(id);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        SsResponse ssResponse = (SsResponse) obj;
        ssResponse.code();
        Response responseRaw = ssResponse.raw();
        if (responseRaw != null) {
            responseRaw.getReason();
        }
        final C1214550hbO c1214550hbO = new C1214550hbO((String) ssResponse.body());
        final C1214430hbC c1214430hbC = (C1214430hbC) ((InterfaceC1214200hap) aLambdaS151S1100000_26.l1);
        c1214430hbC.LIZIZ.LJ.post(new Runnable() { // from class: X.0hbF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1214500hbJ c1214500hbJ;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                JSONObject jSONObjectOptJSONObject3;
                JSONObject jSONObjectOptJSONObject4;
                String str = c1214550hbO.LIZ;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        c1214500hbJ = new C1214500hbJ();
                        JSONObject jSONObject = new JSONObject(str);
                        c1214500hbJ.LIZ = JSONObjectProtectorUtils.getString(jSONObject, "msg");
                        c1214500hbJ.LIZIZ = JSONObjectProtectorUtils.getString(jSONObject, "code");
                        if (jSONObject.has("data")) {
                            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "task_list");
                            ArrayList arrayList = new ArrayList();
                            boolean zOptBoolean = false;
                            for (int i = 0; i < jSONArray.length(); i++) {
                                arrayList.add(jSONArray.get(i));
                            }
                            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "delay_task_list");
                            ArrayList arrayList2 = new ArrayList();
                            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                arrayList2.add(jSONArray2.get(i2));
                            }
                            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "task_settings");
                            HashMap map = new HashMap();
                            Iterator<String> itKeys = jSONObject3.keys();
                            if (!"{}".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)) && itKeys.hasNext()) {
                                String string = itKeys.next().toString();
                                map.put(string, JSONObjectProtectorUtils.getJSONObject(jSONObject3, string));
                                JSONObject jSONObjectOptJSONObject5 = jSONObject3.optJSONObject(string);
                                if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("survey_task")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("common_config")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("appearance")) != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("mobile")) != null) {
                                    zOptBoolean = jSONObjectOptJSONObject4.optBoolean("native_global_dialog");
                                }
                            }
                            c1214500hbJ.LIZJ = new C1214490hbI(arrayList, arrayList2, map, zOptBoolean);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fee63.ent1.SurveyResponse", "paj", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else {
                    c1214500hbJ = null;
                }
                c1214430hbC.LIZ.LIZ(c1214500hbJ);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        ISearchService it = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MPFOnNewIntentComponent$showSearchTips$1_invoke");
        final InterfaceC1057950dWo interfaceC1057950dWo = (InterfaceC1057950dWo) aLambdaS151S1100000_26.l1;
        final String str = aLambdaS151S1100000_26.s0;
        transmitHandler.postDelayed(new Runnable() { // from class: X.0gNT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1166630gM6 searchTaskModel;
                InterfaceC1057950dWo interfaceC1057950dWo2 = interfaceC1057950dWo;
                String strLJIIL = str;
                if (strLJIIL == null && ((searchTaskModel = C1IUN.LIZJ.LLLLZI().getSearchTaskModel()) == null || (strLJIIL = searchTaskModel.LJIIL()) == null)) {
                    strLJIIL = "";
                }
                interfaceC1057950dWo2.hz(strLJIIL);
            }
        }, 30L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zAreEqual = Intrinsics.areEqual(((AiCardClientDataHolder) it.getValue()).c, aLambdaS151S1100000_26.s0);
        if (zAreEqual) {
            AiDataHolderViewModel aiDataHolderViewModel = (AiDataHolderViewModel) aLambdaS151S1100000_26.l1;
            aiDataHolderViewModel.e.setValue(it.getValue());
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        Throwable th = (Throwable) obj;
        FeedCommonLogger.LIZ.e("LongArticleLynx", "/aweme/v1/aweme/detail/ request failed", th);
        ArticleFeedLoadStatusEvent articleFeedLoadStatusEvent = new ArticleFeedLoadStatusEvent();
        articleFeedLoadStatusEvent.LJIJJ = aLambdaS151S1100000_26.s0;
        articleFeedLoadStatusEvent.LIZJ = ((FeedLongArticleLynxPresenter) aLambdaS151S1100000_26.l1).videoItemParams.getEventType();
        articleFeedLoadStatusEvent.LJIJJLI = false;
        if (th instanceof ApiServerException) {
            ApiException apiException = (ApiException) th;
            articleFeedLoadStatusEvent.LJIL = String.valueOf(apiException.getErrorCode());
            articleFeedLoadStatusEvent.LJJ = apiException.getMessage();
        } else {
            articleFeedLoadStatusEvent.LJIL = GeckoXAdapter.INVALID_BUCKET_ID;
            articleFeedLoadStatusEvent.LJJ = th.getMessage();
        }
        articleFeedLoadStatusEvent.post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        String strReplace$default;
        FeedStructModel model = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        boolean zAreEqual = Intrinsics.areEqual(model.getId(), aLambdaS151S1100000_26.s0);
        if (zAreEqual) {
            List<FeedStructModel> flatList = model.getFeedModel().getFlatList();
            AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) aLambdaS151S1100000_26.l1;
            for (FeedStructModel feedStructModel : flatList) {
                C1205590hMw c1205590hMwLIZIZ = aiCardClientDataHolder.LIZIZ();
                String id = feedStructModel.getId();
                if (id != null) {
                    c1205590hMwLIZIZ.getClass();
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(id, "_replace", "", false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                TypeIntrinsics.asMutableMap(c1205590hMwLIZIZ.LIZJ).remove(strReplace$default);
            }
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS151S1100000_26 aLambdaS151S1100000_26, Object obj) {
        Integer numValueOf;
        ColdStartResponse coldStartResponse = (ColdStartResponse) obj;
        ((HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1).mobCodeStartRequestFinish(aLambdaS151S1100000_26.s0, coldStartResponse);
        ((HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1).hasGetFetchResponse = true;
        if (coldStartResponse != null && coldStartResponse.status_code == 0) {
            HubbleLongLinkClickImpl.jumpSchema = coldStartResponse.LJJLIIJ();
            JsonObject jsonObjectLJJLIIIJLJLI = coldStartResponse.LJJLIIIJLJLI();
            JsonObject jsonObjectLJJLIIIJLLLLLLLZ = coldStartResponse.LJJLIIIJLLLLLLLZ();
            if (jsonObjectLJJLIIIJLJLI != null) {
                DefaultLinkManagerImpl.LIZ().refreshParamByColdStart(jsonObjectLJJLIIIJLJLI.toString());
            }
            if (jsonObjectLJJLIIIJLLLLLLLZ != null) {
                DefaultLinkManagerImpl.LIZ().newBieGuideParamByColdStart(jsonObjectLJJLIIIJLLLLLLLZ.toString());
            }
            if (HubbleLongLinkClickImpl.forceLoginSuccessed) {
                ((HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1).doRouterSchema();
                ((HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1).doFeedRefresh();
            } else if (HubbleLongLinkClickImpl.forceLoginCanceled) {
                if (!((HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1).isNeedLogin(HubbleLongLinkClickImpl.jumpSchema)) {
                    ((HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1).doRouterSchema();
                }
                ((HubbleLongLinkClickImpl) aLambdaS151S1100000_26.l1).doFeedRefresh();
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code=");
            if (coldStartResponse != null) {
                numValueOf = Integer.valueOf(coldStartResponse.status_code);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALog.e("LongLinkClickImpl", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(String str, AiDataHolderViewModel aiDataHolderViewModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aiDataHolderViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(TTSDebugDialog tTSDebugDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = tTSDebugDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(String str, FeedLongArticleLynxPresenter feedLongArticleLynxPresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = feedLongArticleLynxPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(String str, AiCardClientDataHolder aiCardClientDataHolder, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aiCardClientDataHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(String str, InterfaceC1214200hap interfaceC1214200hap, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC1214200hap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(String str, SearchAiStreamControlVM searchAiStreamControlVM, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = searchAiStreamControlVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(InterfaceC1057950dWo interfaceC1057950dWo, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1057950dWo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1100000_26(HubbleLongLinkClickImpl hubbleLongLinkClickImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = hubbleLongLinkClickImpl;
        this.s0 = str;
    }
}
