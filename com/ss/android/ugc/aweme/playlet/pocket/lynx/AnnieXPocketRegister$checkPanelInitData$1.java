package com.ss.android.ugc.aweme.playlet.pocket.lynx;

import X.C1456590ntm;
import X.C1695890u7k;
import X.C1695900u7l;
import X.C1697090u9g;
import X.C1698200uBT;
import X.C1698240uBX;
import android.text.TextUtils;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$checkPanelInitData$1", f = "AnnieXPocketRegister.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AnnieXPocketRegister$checkPanelInitData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $data;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ Map<String, Object> $updateDataMap;
    public final /* synthetic */ SeriesViewModel $viewModel;
    public int label;
    public final /* synthetic */ AnnieXPocketRegister this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnnieXPocketRegister$checkPanelInitData$1(List<? extends Aweme> list, AnnieXPocketRegister annieXPocketRegister, long j, SeriesViewModel seriesViewModel, Map<String, Object> map, Continuation<? super AnnieXPocketRegister$checkPanelInitData$1> continuation) {
        super(2, continuation);
        this.$data = list;
        this.this$0 = annieXPocketRegister;
        this.$startTime = j;
        this.$viewModel = seriesViewModel;
        this.$updateDataMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXPocketRegister$checkPanelInitData$1(this.$data, this.this$0, this.$startTime, this.$viewModel, this.$updateDataMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, org.json.JSONObject] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnnieXPocketRegister annieXPocketRegister;
        Aweme aweme;
        Map mutableMap;
        PlayletVideoParam playletVideoParam;
        String activeTab;
        String seriesId;
        String str;
        String activeTab2;
        T t2;
        T t3;
        EntertainmentProductStruct entertainmentProductStruct;
        String str2;
        C1698240uBX c1698240uBXLIZLLL;
        List<JSONObject> listLJ;
        List<? extends Aweme> list;
        String aid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Integer numValueOf = null;
            if (!CollectionUtils.isEmpty(this.$data)) {
                List<Aweme> list2 = this.$data;
                if (list2 != null) {
                    Aweme aweme2 = this.this$0.LIZLLL;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    c1698240uBXLIZLLL = AnnieXPocketRegister.LIZLLL(list2, aid, RequestType.refresh);
                    long j = this.$startTime;
                    AnnieXPocketRegister annieXPocketRegister2 = this.this$0;
                    C1698200uBT.LIZLLL(c1698240uBXLIZLLL, j, annieXPocketRegister2.LJIIL, annieXPocketRegister2.LIZLLL);
                } else {
                    c1698240uBXLIZLLL = null;
                }
                this.this$0.LJIIIIZZ(this.$viewModel, this.$updateDataMap, c1698240uBXLIZLLL);
                Map<String, Object> map = this.$updateDataMap;
                if (c1698240uBXLIZLLL != null && (list = c1698240uBXLIZLLL.LIZ) != null) {
                    listLJ = this.this$0.LJ(list, c1698240uBXLIZLLL.LIZLLL);
                } else {
                    listLJ = null;
                }
                map.put("playlet_list", listLJ);
            } else {
                ALog.d("AnnieXPocketRegister", "刷新checkPanelInitData playlet为空");
            }
            AnnieXPocketRegister annieXPocketRegister3 = this.this$0;
            if (annieXPocketRegister3.LIZ == null) {
                annieXPocketRegister3.LIZ = this.$viewModel.W.getValue();
            }
            AnnieXPocketRegister annieXPocketRegister4 = this.this$0;
            if (annieXPocketRegister4.LIZ == null) {
                annieXPocketRegister4.LIZ = this.$viewModel.H0.getValue();
            }
            if (this.this$0.LIZ != null) {
                this.$updateDataMap.put("series_info", new JSONObject(FormatExtensionKtKt.toJSONString(this.this$0.LIZ)));
            }
            Object value = this.$viewModel.y2.getValue();
            Map<String, Object> map2 = this.$updateDataMap;
            if (value == null) {
                value = MapsKt__MapsKt.emptyMap();
            }
            map2.put("marketingBarInfo", value);
            if (!TextUtils.isEmpty(this.this$0.LJII) && (aweme = (annieXPocketRegister = this.this$0).LIZLLL) != null) {
                String str3 = annieXPocketRegister.LJII;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                Map<String, String> mapLJII = C1697090u9g.LJII(str3, "url", new HashMap(), aweme, CollectionsKt__CollectionsJVMKt.listOf("from_group_id"), Boolean.FALSE);
                if (mapLJII != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                        if (entry.getValue() != null) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                } else {
                    mutableMap = null;
                }
                JsonObject jsonObject = new JsonObject();
                if (mutableMap != null) {
                    for (Map.Entry entry2 : mutableMap.entrySet()) {
                        jsonObject.addProperty((String) entry2.getKey(), (String) entry2.getValue());
                    }
                }
                C1695900u7l c1695900u7lLIZ = C1695890u7k.LIZ(annieXPocketRegister.LJ);
                if (c1695900u7lLIZ != null) {
                    playletVideoParam = c1695900u7lLIZ.a;
                } else {
                    playletVideoParam = null;
                }
                Aweme aweme3 = annieXPocketRegister.LIZLLL;
                if (aweme3 != null && (entertainmentProductStruct = aweme3.entertainmentProductInfo) != null && (str2 = entertainmentProductStruct.productIdStr) != null) {
                    str4 = str2;
                }
                jsonObject.addProperty("ce_spu_id", str4);
                jsonObject.addProperty(Scene.SCENE_SERVICE, String.valueOf(ApplyCouponScene.SeriesAwemeEnter.getSceneType()));
                if (playletVideoParam != null) {
                    activeTab = playletVideoParam.getActiveTab();
                } else {
                    activeTab = null;
                }
                jsonObject.addProperty("active_tab", activeTab);
                Aweme aweme4 = annieXPocketRegister.LIZLLL;
                if (aweme4 != null) {
                    seriesId = aweme4.getSeriesId();
                } else {
                    seriesId = null;
                }
                jsonObject.addProperty("series_id", seriesId);
                jsonObject.addProperty("theme", "dark");
                if (annieXPocketRegister.LJIIL == PocketDialogShowType.AUTO) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jsonObject.addProperty("auto_show_panel", str);
                if (playletVideoParam != null) {
                    activeTab2 = playletVideoParam.getActiveTab();
                } else {
                    activeTab2 = null;
                }
                if (Intrinsics.areEqual(activeTab2, "playlet_relative")) {
                    if (playletVideoParam != null) {
                        numValueOf = Integer.valueOf(playletVideoParam.getEnterPageType());
                    }
                    jsonObject.addProperty("active_relative_aweme_tag", String.valueOf(numValueOf));
                }
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("mob_extra", jsonObject);
                String jSONString = FormatExtensionKtKt.toJSONString(jsonObject2);
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("initial_data", jSONString);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (C1456590ntm.LIZ.getValue().booleanValue()) {
                    try {
                        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(jsonObject3);
                        Result.m1866constructorimpl(jSONObjectAnyToJSONObject);
                        t2 = jSONObjectAnyToJSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.poc.ly.AnnieXPocketRegister$checkPanelInitData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        t2 = objCreateFailure;
                    }
                    if (Result.m1873isSuccessimpl(t2)) {
                        objectRef.element = t2;
                    }
                }
                if (objectRef.element == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(jsonObject3.toString());
                        Result.m1866constructorimpl(jSONObject);
                        t3 = jSONObject;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pla2.poc.ly.AnnieXPocketRegister$checkPanelInitData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                        t3 = objCreateFailure2;
                    }
                    if (Result.m1873isSuccessimpl(t3)) {
                        objectRef.element = t3;
                    }
                    if (Result.m1869exceptionOrNullimpl(t3) != null) {
                        objectRef.element = new JSONObject();
                    }
                }
                AnnieXLynxView annieXLynxView = this.this$0.LIZJ;
                if (annieXLynxView != null) {
                    annieXLynxView.sendEvent("initial_data", objectRef.element, true);
                }
            }
            this.this$0.LJII(this.$updateDataMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
