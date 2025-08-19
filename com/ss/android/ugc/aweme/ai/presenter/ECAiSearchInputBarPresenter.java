package com.ss.android.ugc.aweme.ai.presenter;

import O.O;
import X.C0OBJ;
import X.C0OBO;
import X.C1171180gTR;
import X.C1181120gjT;
import X.C1183170gmm;
import X.C1183260gmv;
import X.C1183320gn1;
import X.C1183350gn4;
import X.C1214590hbS;
import X.C1214610hbU;
import X.C894320Yvz;
import X.InterfaceC1214620hbV;
import Y.AObserverS256S0100000_26;
import android.content.Context;
import android.net.Uri;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.google.gson.Gson;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.lynx.AiInputLynxCard;
import com.ss.android.ugc.aweme.ai.model.AiInputBoxModel;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchInputBarPresenter;
import com.ss.android.ugc.aweme.ai.voice.ECSearchASRManager;
import com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SuspensionLayer;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECAiSearchInputBarPresenter extends C0OBJ {
    public final ECAiSearchResultFragment a;
    public C1183260gmv b;
    public AiInputLynxCard c;
    public FrameLayout d;
    public C1214590hbS e;
    public final C1183170gmm f;
    public final List<String> g;
    public final C1214610hbU h;
    public final C1183320gn1 i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ECSearchASRManager eCSearchASRManager;
        SpeechEngine speechEngine;
        C1214590hbS c1214590hbS = this.e;
        if (c1214590hbS != null && (eCSearchASRManager = c1214590hbS.a) != null && (speechEngine = eCSearchASRManager.LIZ) != null) {
            speechEngine.sendDirective(1100, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        ECSearchASRManager eCSearchASRManager;
        super.onUnBind();
        LLJL();
        C1214590hbS c1214590hbS = this.e;
        if (c1214590hbS != null && (eCSearchASRManager = c1214590hbS.a) != null) {
            SpeechEngine speechEngine = eCSearchASRManager.LIZ;
            if (speechEngine != null) {
                speechEngine.destroyEngine();
            }
            eCSearchASRManager.LIZ = null;
        }
    }

    public final void LLJL() {
        EventCenter.unregisterJsEventSubscriber("startNewSearch", this.f);
        Iterator<T> it = this.g.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.h);
        }
        AiInputLynxCard aiInputLynxCard = this.c;
        if (aiInputLynxCard != null) {
            ((LynxView) aiInputLynxCard.LJ.getValue()).destroy();
        }
        this.c = null;
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0gmm] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0hbU] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0gn1] */
    public ECAiSearchInputBarPresenter(ECAiSearchResultFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        this.a = baseFragment;
        this.f = new JsEventSubscriber() { // from class: X.0gmm
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String jSONString;
                String string;
                String jSONString2;
                XReadableMap map;
                String jSONString3;
                String jSONString4;
                Map<String, ? extends Object> map2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    ECAiSearchInputBarPresenter eCAiSearchInputBarPresenter = this.a;
                    int i = params.getInt("type");
                    XReadableMap map3 = params.getMap("data");
                    eCAiSearchInputBarPresenter.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startNewSearch: ");
                    sb.append(i);
                    sb.append(", ");
                    C1183260gmv c1183260gmv = null;
                    if (map3 != null) {
                        jSONString = FormatExtensionKtKt.toJSONString(map3);
                    } else {
                        jSONString = null;
                    }
                    sb.append(jSONString);
                    C1181120gjT.LIZLLL("ECAiSearchInputBarPresenter", StringBuilderCache.release(sb));
                    if (map3 != null) {
                        string = map3.getString("query");
                    } else {
                        string = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startNewSearch, data = ");
                    if (map3 != null) {
                        jSONString2 = FormatExtensionKtKt.toJSONString(map3);
                    } else {
                        jSONString2 = null;
                    }
                    sb2.append(jSONString2);
                    Logger.d("ECAiSearchInputBarPresenter", StringBuilderCache.release(sb2));
                    if (map3 != null) {
                        map = map3.getMap("extra_request_params");
                    } else {
                        map = null;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("startNewSearch, extraRequestParams = ");
                    if (map != null) {
                        jSONString3 = FormatExtensionKtKt.toJSONString(map);
                    } else {
                        jSONString3 = null;
                    }
                    sb3.append(jSONString3);
                    Logger.d("ECAiSearchInputBarPresenter", StringBuilderCache.release(sb3));
                    if (StringExtKt.isNotNullOrEmpty(string) && i == 1) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("startNewSearch: ");
                        sb4.append(i);
                        sb4.append(", ");
                        if (map3 != null) {
                            jSONString4 = FormatExtensionKtKt.toJSONString(map3);
                        } else {
                            jSONString4 = null;
                        }
                        sb4.append(jSONString4);
                        Logger.d("ECAiSearchInputBarPresenter", StringBuilderCache.release(sb4));
                        try {
                            C1183260gmv c1183260gmv2 = eCAiSearchInputBarPresenter.b;
                            if (c1183260gmv2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                c1183260gmv2 = null;
                            }
                            ECSearchParam eCSearchParam = c1183260gmv2.c;
                            if (eCSearchParam == null) {
                                eCSearchParam = new ECSearchParam(1, false, null, "", null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, 0, null, null, null, null, null, null, null, null, null, "", null, null, null, null, 0, "commodity_center", "", null, null, null, null, 0, 0, null, null, false, 1, null, null, 0.73f, false, null, null, null, null, null, null, null, null, null, 0, null, null, 0L, false, null, null, null);
                            }
                            eCSearchParam.setKeyword(string);
                            if (map == null) {
                                map2 = null;
                            } else {
                                map2 = map.toMap();
                            }
                            eCSearchParam.setExtraRequestParams(map2);
                            SearchResultParam searchResultParam = new SearchResultParam();
                            searchResultParam.setKeyword(string);
                            searchResultParam.setSearchFrom("normal_search");
                            searchResultParam.setEnterMethod("normal_search");
                            eCSearchParam.setSearchResultParam(searchResultParam);
                            C1183260gmv c1183260gmv3 = eCAiSearchInputBarPresenter.b;
                            if (c1183260gmv3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                c1183260gmv3 = null;
                            }
                            c1183260gmv3.getClass();
                            c1183260gmv3.c = eCSearchParam;
                            c1183260gmv3.i.keyword = eCSearchParam.getKeyword();
                            C1183260gmv c1183260gmv4 = eCAiSearchInputBarPresenter.b;
                            if (c1183260gmv4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            } else {
                                c1183260gmv = c1183260gmv4;
                            }
                            c1183260gmv.al1(RefreshTrigger.RefreshOthers);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchInputBarPresenter", "startNewSearch", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        };
        this.g = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"asrSetup", "asrStartRecognition", "asrFinishTalking", "asrStopRecognition", "asrDestroy"});
        this.h = new JsEventSubscriber() { // from class: X.0hbU
            /* JADX WARN: Code restructure failed: missing block: B:117:0x0198, code lost:
            
                if (r2.b == true) goto L103;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r14) {
                /*
                    Method dump skipped, instructions count: 530
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1214610hbU.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        };
        this.i = new InterfaceC1214620hbV() { // from class: X.0gn1
            @Override // X.InterfaceC1214620hbV
            public final void LIZ() throws JSONException {
                this.LIZ.LLJLIL("engine_stop", null);
            }

            @Override // X.InterfaceC1214620hbV
            public final void LIZIZ() throws JSONException {
                this.LIZ.LLJLIL("engine_start", null);
            }

            @Override // X.InterfaceC1214620hbV
            public final void LIZJ(JSONObject jSONObject) throws JSONException {
                this.LIZ.LLJLIL("engine_error", jSONObject);
            }

            @Override // X.InterfaceC1214620hbV
            public final void LIZLLL(JSONObject jSONObject) throws JSONException {
                this.LIZ.LLJLIL("engine_final_result", jSONObject);
            }

            @Override // X.InterfaceC1214620hbV
            public final void LJ(JSONObject jSONObject) throws JSONException {
                this.LIZ.LLJLIL("engine_partial_result", jSONObject);
            }
        };
    }

    public final void LLJLILLLLZIIL(Object obj) {
        Integer numValueOf;
        C1181120gjT.LIZLLL("ECAiSearchInputBarPresenter", "updateInputBoxData: data: " + obj);
        if (this.c == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("data", ECHybridGsonUtilKt.toJSONObject(obj));
            StringBuilder sb = new StringBuilder("updateInputBoxData: param: ");
            sb.append(FormatExtensionKtKt.toJSONString(jSONObject));
            sb.append(", aiInputLynxCard:");
            AiInputLynxCard aiInputLynxCard = this.c;
            if (aiInputLynxCard != null) {
                numValueOf = Integer.valueOf(aiInputLynxCard.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1181120gjT.LIZLLL("ECAiSearchInputBarPresenter", sb.toString());
            AiInputLynxCard aiInputLynxCard2 = this.c;
            if (aiInputLynxCard2 != null) {
                aiInputLynxCard2.LIZIZ("updateInputBoxData", jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchInputBarPresenter", "updateInputBoxData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C1214590hbS c1214590hbS;
        Object aiInputBox;
        String schema;
        SuspensionLayer suspensionLayer;
        MutableLiveData<Object> mutableLiveData;
        getFragment().getLifecycle().addObserver(this);
        this.b = (C1183260gmv) getQContext().vmOfFragment(C1183260gmv.class);
        Fragment fragment = getFragment();
        String jSONString = null;
        if (fragment != null && fragment.isAdded()) {
            try {
                c1214590hbS = (C1214590hbS) ViewModelProviders.of(fragment).get(C1214590hbS.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.voi.ECSearchVoiceInputViewModel$Companion", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            c1214590hbS = null;
        }
        this.e = c1214590hbS;
        this.d = (FrameLayout) getQuery().find(R.id._c_res_0x7f0a0654).viewNullable();
        C1183260gmv c1183260gmv = this.b;
        if (c1183260gmv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv = null;
        }
        c1183260gmv.f3011m.observe(C0OBO.LIZJ(getQContext()), new AObserverS256S0100000_26(this, 1));
        C1183260gmv c1183260gmv2 = this.b;
        if (c1183260gmv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv2 = null;
        }
        c1183260gmv2.f.observe(C0OBO.LIZJ(getQContext()), new AObserverS256S0100000_26(this, 2));
        C1183260gmv c1183260gmv3 = this.b;
        if (c1183260gmv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv3 = null;
        }
        ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel = c1183260gmv3.l;
        if (eCAiLynxCardDataViewModel != null && (mutableLiveData = eCAiLynxCardDataViewModel.c) != null) {
            mutableLiveData.observe(getFragment(), new AObserverS256S0100000_26(this, 3));
        }
        C1183260gmv c1183260gmv4 = this.b;
        if (c1183260gmv4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv4 = null;
        }
        c1183260gmv4.n.observe(getFragment(), new AObserverS256S0100000_26(this, 4));
        C1183260gmv c1183260gmv5 = this.b;
        if (c1183260gmv5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv5 = null;
        }
        if (c1183260gmv5.s != null) {
            C1183260gmv c1183260gmv6 = this.b;
            if (c1183260gmv6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1183260gmv6 = null;
            }
            ECSearchCommodityResponse eCSearchCommodityResponse = c1183260gmv6.s;
            if (eCSearchCommodityResponse != null) {
                PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
                if (pageDataLJJLIIIJLLLLLLLZ != null && (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ.getSuspensionLayer()) != null) {
                    aiInputBox = suspensionLayer.getAiInputBox();
                } else {
                    aiInputBox = null;
                }
                try {
                    C1183260gmv c1183260gmv7 = this.b;
                    if (c1183260gmv7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1183260gmv7 = null;
                    }
                    Gson gson = c1183260gmv7.b;
                    if (aiInputBox != null) {
                        jSONString = FormatExtensionKtKt.toJSONString(aiInputBox);
                    }
                    AiInputBoxModel aiInputBoxModel = (AiInputBoxModel) gson.fromJson(jSONString, AiInputBoxModel.class);
                    if (aiInputBoxModel != null && (schema = aiInputBoxModel.getSchema()) != null && StringExtKt.isNotNullOrEmpty(schema)) {
                        String schema2 = aiInputBoxModel.getSchema();
                        if (schema2 == null) {
                            schema2 = "";
                        }
                        LLJJL(schema2, true);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ai.pre.ECAiSearchInputBarPresenter", "reBindCacheData", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void LLJLIL(String type, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.c == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", type);
            jSONObject2.put("data", jSONObject);
            C1181120gjT.LIZLLL("ECAiSearchInputBarPresenter", O.C("sendAsrEngineDataToFe: param: ", FormatExtensionKtKt.toJSONString(jSONObject2)));
            AiInputLynxCard aiInputLynxCard = this.c;
            if (aiInputLynxCard != null) {
                aiInputLynxCard.LIZIZ("asrEngineCallback", jSONObject2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchInputBarPresenter", "sendAsrEngineDataToFe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [T, java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0gmz] */
    public final void LLJJL(String str, final boolean z) {
        String enterFrom;
        String keyword;
        String imprId;
        String ecomSceneId;
        String enterFromSecond;
        String enterMethod;
        String previousPage;
        String originAiProductInfo;
        String str2;
        final AnnieXLynxView annieXLynxView;
        SearchResultParam searchResultParam;
        LLJL();
        Context contextRequireContext = getFragment().requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap();
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(map, (HashMap<String, Object>) 13);
        C1183260gmv c1183260gmv = this.b;
        if (c1183260gmv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv = null;
        }
        aLambdaS941S0100000_4.invoke("log_pb", c1183260gmv.j);
        C1183260gmv c1183260gmv2 = this.b;
        if (c1183260gmv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv2 = null;
        }
        ECSearchParam eCSearchParam = c1183260gmv2.c;
        if (eCSearchParam == null || (enterFrom = eCSearchParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        aLambdaS941S0100000_4.invoke("enter_from", enterFrom);
        aLambdaS941S0100000_4.invoke("search_id", C1171180gTR.LIZIZ(this.a.hashCode()));
        C1183260gmv c1183260gmv3 = this.b;
        if (c1183260gmv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv3 = null;
        }
        ECSearchParam eCSearchParam2 = c1183260gmv3.c;
        if (eCSearchParam2 != null && (searchResultParam = eCSearchParam2.getSearchResultParam()) != null) {
            keyword = searchResultParam.getKeyword();
        } else {
            keyword = null;
        }
        aLambdaS941S0100000_4.invoke("search_keyword", keyword);
        C1183260gmv c1183260gmv4 = this.b;
        if (c1183260gmv4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv4 = null;
        }
        LogPbBean logPbBean = c1183260gmv4.j;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        aLambdaS941S0100000_4.invoke("impr_id", imprId);
        C1183260gmv c1183260gmv5 = this.b;
        if (c1183260gmv5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv5 = null;
        }
        ECSearchParam eCSearchParam3 = c1183260gmv5.c;
        if (eCSearchParam3 != null) {
            ecomSceneId = eCSearchParam3.getEcomSceneId();
        } else {
            ecomSceneId = null;
        }
        aLambdaS941S0100000_4.invoke("ecom_scene_id", ecomSceneId);
        C1183260gmv c1183260gmv6 = this.b;
        if (c1183260gmv6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv6 = null;
        }
        ECSearchParam eCSearchParam4 = c1183260gmv6.c;
        if (eCSearchParam4 != null) {
            enterFromSecond = eCSearchParam4.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        aLambdaS941S0100000_4.invoke("enter_from_second", enterFromSecond);
        C1183260gmv c1183260gmv7 = this.b;
        if (c1183260gmv7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv7 = null;
        }
        ECSearchParam eCSearchParam5 = c1183260gmv7.c;
        if (eCSearchParam5 != null) {
            enterMethod = eCSearchParam5.getEnterMethod();
        } else {
            enterMethod = null;
        }
        aLambdaS941S0100000_4.invoke("enter_method", enterMethod);
        C1183260gmv c1183260gmv8 = this.b;
        if (c1183260gmv8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv8 = null;
        }
        ECSearchParam eCSearchParam6 = c1183260gmv8.c;
        if (eCSearchParam6 != null) {
            previousPage = eCSearchParam6.getPreviousPage();
        } else {
            previousPage = null;
        }
        aLambdaS941S0100000_4.invoke("previous_page", previousPage);
        C1183260gmv c1183260gmv9 = this.b;
        if (c1183260gmv9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv9 = null;
        }
        ECSearchParam eCSearchParam7 = c1183260gmv9.c;
        if (eCSearchParam7 != null) {
            originAiProductInfo = eCSearchParam7.getOriginAiProductInfo();
        } else {
            originAiProductInfo = null;
        }
        if (StringExtKt.isNotNullOrEmpty(originAiProductInfo)) {
            str2 = "product_inquiry";
        } else {
            str2 = "normal_search";
        }
        aLambdaS941S0100000_4.invoke("search_type", str2);
        HashMap map2 = new HashMap();
        map2.put("log_data", map);
        TemplateData templateDataFromString = TemplateData.fromString(FormatExtensionKtKt.toJSONString(map2));
        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
        this.c = new AiInputLynxCard(contextRequireContext, uri, templateDataFromString);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new ECAiSearchInputBarPresenter$createInputBoxView$1(this, null), 2, null);
        AiInputLynxCard aiInputLynxCard = this.c;
        if (aiInputLynxCard != null) {
            annieXLynxView = (AnnieXLynxView) aiInputLynxCard.LJ.getValue();
        } else {
            annieXLynxView = null;
        }
        EventCenter.registerJsEventSubscriber("startNewSearch", this.f);
        Iterator<T> it = this.g.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.h);
        }
        final AiInputLynxCard aiInputLynxCard2 = this.c;
        if (aiInputLynxCard2 != null) {
            final ?? r4 = new C1183350gn4() { // from class: X.0gmz
                @Override // X.InterfaceC1183360gn5
                public final void LIZIZ() {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 8388691;
                    FrameLayout frameLayout = this.LIZ.d;
                    if (frameLayout != null) {
                        frameLayout.addView(annieXLynxView, layoutParams);
                    }
                    C1183260gmv c1183260gmv10 = this.LIZ.b;
                    C1183260gmv c1183260gmv11 = null;
                    if (c1183260gmv10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1183260gmv10 = null;
                    }
                    C1183290gmy c1183290gmy = c1183260gmv10.q;
                    c1183290gmy.getClass();
                    c1183290gmy.LJIIIZ = System.currentTimeMillis();
                    C1183260gmv c1183260gmv12 = this.LIZ.b;
                    if (c1183260gmv12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1183260gmv12 = null;
                    }
                    c1183260gmv12.q.LJIIJ = true;
                    if (z) {
                        C1183260gmv c1183260gmv13 = this.LIZ.b;
                        if (c1183260gmv13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            c1183260gmv11 = c1183260gmv13;
                        }
                        Object value = c1183260gmv11.n.getValue();
                        if (value != null) {
                            this.LIZ.LLJLILLLLZIIL(value);
                        }
                    }
                }

                @Override // X.InterfaceC1183360gn5
                public final void LIZ(Uri uri2) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                }

                @Override // X.InterfaceC1183360gn5
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1183260gmv c1183260gmv10 = this.LIZ.b;
                    if (c1183260gmv10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1183260gmv10 = null;
                    }
                    c1183260gmv10.q.LJIIJ = false;
                }
            };
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new AtomicBoolean(false);
            ((AnnieXLynxView) aiInputLynxCard2.LJ.getValue()).load((AnnieXLynxModel) aiInputLynxCard2.LIZLLL.getValue(), null, new C894320Yvz() { // from class: X.0gnH
                @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadUriSuccess(Uri uri2, AnnieXLynxView annieXLynxView2) {
                    InterfaceC1183360gn5 interfaceC1183360gn5 = r4;
                    if (interfaceC1183360gn5 != null) {
                        interfaceC1183360gn5.LIZIZ();
                    }
                }

                @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadStart(Uri uri2, AnnieXLynxView annieXLynxView2) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    InterfaceC1183360gn5 interfaceC1183360gn5 = r4;
                    if (interfaceC1183360gn5 != null) {
                        interfaceC1183360gn5.LIZ(uri2);
                    }
                }

                @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (objectRef.element.get()) {
                        ALog.e("InputLynxCard", "onLoadFailed hasCallbackLoadFailed", e);
                        return;
                    }
                    objectRef.element.set(true);
                    InterfaceC1183360gn5 interfaceC1183360gn5 = r4;
                    if (interfaceC1183360gn5 != null) {
                        interfaceC1183360gn5.onLoadFail(uri2, e);
                    }
                }

                @Override // X.C894320Yvz
                public final void LIZ(AnnieXLynxView annieXLynxView2, int i, String str3) {
                    if (objectRef.element.get()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadFailed hasCallbackLoadFailed, errorCode = ");
                        sb.append(i);
                        sb.append(", errorMsg = ");
                        sb.append(str3);
                        Log.e("InputLynxCard", StringBuilderCache.release(sb));
                        return;
                    }
                    objectRef.element.set(true);
                    InterfaceC1183360gn5 interfaceC1183360gn5 = r4;
                    if (interfaceC1183360gn5 != null) {
                        Uri originalUri = ((AnnieXLynxModel) aiInputLynxCard2.LIZLLL.getValue()).getOriginalUri();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("errorCode=");
                        sb2.append(i);
                        sb2.append(" errorMsg=");
                        sb2.append(str3);
                        interfaceC1183360gn5.onLoadFail(originalUri, new Throwable(StringBuilderCache.release(sb2)));
                    }
                }
            });
        }
    }
}
