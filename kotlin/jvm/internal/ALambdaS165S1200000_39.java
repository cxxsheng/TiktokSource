package kotlin.jvm.internal;

import O.O;
import X.AbstractC19869112hq;
import X.C122J;
import X.C124W;
import X.C12BF;
import X.C12BQ;
import X.C19633911l0;
import X.C19640311m2;
import X.C19654111oG;
import X.C197347123a;
import X.C197349123c;
import X.C19869012hp;
import X.InterfaceC2303931F0a;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.model.BcmPageInfo;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.business.gamedetail.component.lynx.GameDetailLynxWidget;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.livesdkapi.minigame.FollowCallback;
import com.bytedance.android.livesdkapi.minigame.IAudienceModule;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.service.plug.dynamic_container.service.optimize.BdpDynamicContainerSettings;
import com.bytedance.bdp.service.plug.dynamic_container.service.optimize.SchemaConfig;
import com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity;
import com.bytedance.gamecp.cloudgame_impl.api.LoginInfoResponse;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameSimpleDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveAudienceProxyImpl;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS165S1200000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(Fragment fragment, String str, ResumeFuncOrigin resumeFuncOrigin, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragment;
        this.s0 = str;
        this.l2 = resumeFuncOrigin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(Object obj, String str, PageInfo pageInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = pageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS165S1200000_39(String str, String str2, LoginInfoResponse loginInfoResponse, Function1<? super LoginType, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = loginInfoResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(String str, CloudGameSimpleDialog cloudGameSimpleDialog, CGAheadInitActivity cGAheadInitActivity, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = cloudGameSimpleDialog;
        this.l2 = cGAheadInitActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(String str, PopViewState popViewState, PopViewState popViewState2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = popViewState;
        this.l2 = popViewState2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS165S1200000_39 aLambdaS165S1200000_39) throws JSONException {
        PageShowLog pageShowLog = PageShowLog.LIZLLL;
        PageInfo pageInfo = (PageInfo) aLambdaS165S1200000_39.l1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS165S1200000_39.l2);
        jSONObject.put("pausedInfo", aLambdaS165S1200000_39.s0);
        return PageShowLog.LJ(pageShowLog, pageInfo, jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS165S1200000_39 aLambdaS165S1200000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("page", aLambdaS165S1200000_39.l1);
        jSONObject.putOpt("source_btm_token", aLambdaS165S1200000_39.s0);
        jSONObject.putOpt("page_info", (PageInfo) aLambdaS165S1200000_39.l2);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.openCloudGameLynxPage((Context) aLambdaS165S1200000_39.l1, aLambdaS165S1200000_39.s0, (Bundle) aLambdaS165S1200000_39.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.c((Context) aLambdaS165S1200000_39.l1, aLambdaS165S1200000_39.s0, (Bundle) aLambdaS165S1200000_39.l2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        C124W c124wLIZ = C197349123c.LIZ(aLambdaS165S1200000_39.s0);
        if (c124wLIZ != null) {
            c124wLIZ.LJLJJL("quit");
        }
        C122J.LIZIZ((CloudGameSimpleDialog) aLambdaS165S1200000_39.l1);
        ((CGAheadInitActivity) aLambdaS165S1200000_39.l2).D();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        IAudienceModule iAudienceModule = ((LiveAudienceProxyImpl) aLambdaS165S1200000_39.l2).LIZ;
        String str = aLambdaS165S1200000_39.s0;
        final IActionCallback iActionCallback = (IActionCallback) aLambdaS165S1200000_39.l1;
        iAudienceModule.follow(str, new FollowCallback() { // from class: X.11Iq
            @Override // com.bytedance.android.livesdkapi.minigame.FollowCallback
            public final void onResult(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("follow return result=");
                sb.append(z);
                String strRelease = StringBuilderCache.release(sb);
                int i = 0;
                AppBrandLogger.d("GLive.host.audience", strRelease);
                IActionCallback iActionCallback2 = iActionCallback;
                if (!z) {
                    i = -255;
                }
                iActionCallback2.onResult(i);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(", fragment state wrong, result is true");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(", from manual, return false");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(", nativeState is not resumed, result is true");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(", from UserVisibleHint, return false");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(", visible, result is false");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS165S1200000_39 aLambdaS165S1200000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("node", (InterfaceC2303931F0a) aLambdaS165S1200000_39.l1);
        jSONObject.put("pageInfo", (PageInfo) aLambdaS165S1200000_39.l2);
        jSONObject.put("page", aLambdaS165S1200000_39.s0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        if (((PageInfo) aLambdaS165S1200000_39.l2) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        sb.append(((PageInfo) aLambdaS165S1200000_39.l2) instanceof BcmPageInfo);
        sb.append(' ');
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(' ');
        sb.append((BcmParams) aLambdaS165S1200000_39.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        if (((PageInfo) aLambdaS165S1200000_39.l2) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        sb.append(((PageInfo) aLambdaS165S1200000_39.l2) instanceof BcmPageInfo);
        sb.append(' ');
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(' ');
        sb.append((BcmParams) aLambdaS165S1200000_39.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        C19640311m2.LIZ(1, new ALambdaS870S0100000_39((GameDetailLynxWidget) aLambdaS165S1200000_39.l2, 103));
        ((GameDetailLynxWidget) aLambdaS165S1200000_39.l2).Kh(aLambdaS165S1200000_39.s0, (C19654111oG) aLambdaS165S1200000_39.l1);
        ((GameDetailLynxWidget) aLambdaS165S1200000_39.l2).sendIntent(new C19633911l0(((C19654111oG) aLambdaS165S1200000_39.l1).LIZIZ, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        String str = aLambdaS165S1200000_39.s0;
        C12BQ c12bq = LoginType.Companion;
        Integer numValueOf = Integer.valueOf(((LoginInfoResponse) aLambdaS165S1200000_39.l1).d);
        c12bq.getClass();
        C12BF.LIZJ(str, C12BQ.LIZ(numValueOf));
        ((Function1) aLambdaS165S1200000_39.l2).invoke(C12BQ.LIZ(Integer.valueOf(((LoginInfoResponse) aLambdaS165S1200000_39.l1).d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(" change state from ");
        sb.append(((PopViewState) aLambdaS165S1200000_39.l1).name());
        sb.append(" to ");
        sb.append(((PopViewState) aLambdaS165S1200000_39.l2).name());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        if (((PageInfo) aLambdaS165S1200000_39.l2) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        sb.append(((PageInfo) aLambdaS165S1200000_39.l2) instanceof BcmPageInfo);
        sb.append(' ');
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(' ');
        sb.append((BcmParams) aLambdaS165S1200000_39.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(" change state from ");
        sb.append(((PopViewState) aLambdaS165S1200000_39.l1).name());
        sb.append(" to ");
        sb.append(((PopViewState) aLambdaS165S1200000_39.l2).name());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        if (((PageInfo) aLambdaS165S1200000_39.l2) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        sb.append(((PageInfo) aLambdaS165S1200000_39.l2) instanceof BcmPageInfo);
        sb.append(' ');
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(' ');
        sb.append((BcmParams) aLambdaS165S1200000_39.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS165S1200000_39 aLambdaS165S1200000_39) {
        Object objCreateFailure;
        String str = ((CloudGameFloatViewHelper) aLambdaS165S1200000_39.l2).d;
        String str2 = aLambdaS165S1200000_39.s0;
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS165S1200000_39.l1);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CloudGameFloatViewHelper$sendJSEventToControlPanel$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        C197347123a.LIZLLL(str, O.C("success to send JS event to control panel: ", str2, ", data: ", (String) objCreateFailure));
        HostProxy.getHostService().getBrowserService().sendEventToAllJsBridges(aLambdaS165S1200000_39.s0, (JSONObject) aLambdaS165S1200000_39.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.12hq, X.12ht, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8, types: [X.12hq, X.12hr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.12hq, X.12hs, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS165S1200000_39 aLambdaS165S1200000_39) throws JSONException {
        boolean zAreEqual;
        HashMap<String, List<String>> timingEnable;
        List<String> list;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timing=");
        sb.append(aLambdaS165S1200000_39.s0);
        sb.append(" startOptimize");
        BdpLogger.i("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb));
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_dynamic_container_optimize_ab");
        if (settingJson != null && settingJson.optInt("enable") == 1) {
            String str2 = BdpDynamicContainerSettings.LIZJ;
            if (str2 == null) {
                if (BdpDynamicContainerSettings.LIZ().optInt("optimize_enable") == 1) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                BdpDynamicContainerSettings.LIZJ = str;
                zAreEqual = Intrinsics.areEqual(str, ProfileManager.VERSION);
            } else {
                zAreEqual = Intrinsics.areEqual(str2, ProfileManager.VERSION);
            }
            if (!zAreEqual) {
                BdpLogger.i("BdpDynamicContainerOptimizer", "BdpDynamicContainerOptSettings.enable() == false");
            } else {
                HashMap<String, List<String>> map = BdpDynamicContainerSettings.LIZLLL;
                if (map == null) {
                    BdpDynamicContainerSettings.LIZLLL = new HashMap<>();
                    JSONObject jSONObjectOptJSONObject = BdpDynamicContainerSettings.LIZ().optJSONObject("optimize_enable_timing");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray != null) {
                                HashMap<String, List<String>> map2 = BdpDynamicContainerSettings.LIZLLL;
                                if (map2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("optimizeEnableTiming");
                                    map2 = null;
                                }
                                ArrayList arrayList = new ArrayList();
                                int length = jSONArrayOptJSONArray.length();
                                for (int i2 = 0; i2 < length; i2++) {
                                    if (jSONArrayOptJSONArray.get(i2) instanceof String) {
                                        Object obj = jSONArrayOptJSONArray.get(i2);
                                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                        arrayList.add(obj);
                                    }
                                }
                                map2.put(next, arrayList);
                            }
                        }
                    }
                    map = BdpDynamicContainerSettings.LIZLLL;
                    if (map == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optimizeEnableTiming");
                        map = null;
                    }
                }
                List<String> list2 = map.get(aLambdaS165S1200000_39.s0);
                if (list2 != null && !list2.isEmpty()) {
                    ArrayList<SchemaConfig> arrayList2 = BdpDynamicContainerSettings.LJ;
                    if (arrayList2 == null) {
                        BdpDynamicContainerSettings.LJ = new ArrayList<>();
                        JSONArray jSONArrayOptJSONArray2 = BdpDynamicContainerSettings.LIZ().optJSONArray("config");
                        if (jSONArrayOptJSONArray2 != null) {
                            int length2 = jSONArrayOptJSONArray2.length();
                            for (int i3 = 0; i3 < length2; i3++) {
                                try {
                                    SchemaConfig schemaConfig = (SchemaConfig) ((Gson) BdpDynamicContainerSettings.LIZ.getValue()).fromJson(jSONArrayOptJSONArray2.optString(i3), SchemaConfig.class);
                                    ArrayList<SchemaConfig> arrayList3 = BdpDynamicContainerSettings.LJ;
                                    if (arrayList3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("schemaConfigList");
                                        arrayList3 = null;
                                    }
                                    arrayList3.add(schemaConfig);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.dyn6.se.opt.bdp94", "insccon", "java/lang/Exception", ProfileManager.VERSION);
                                    BdpLogger.e("BdpDynamicContainerSettings", "");
                                }
                            }
                        }
                        arrayList2 = BdpDynamicContainerSettings.LJ;
                        if (arrayList2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("schemaConfigList");
                            arrayList2 = null;
                        }
                    }
                    String str3 = aLambdaS165S1200000_39.s0;
                    SchemaInfo schemaInfo = (SchemaInfo) aLambdaS165S1200000_39.l2;
                    final Context context = (Context) aLambdaS165S1200000_39.l1;
                    Iterator<SchemaConfig> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        final SchemaConfig next2 = it.next();
                        try {
                            String schema = next2.getSchema();
                            if (schema != null && schema.length() != 0 && (timingEnable = next2.getTimingEnable()) != null && (list = timingEnable.get(str3)) != null && !list.isEmpty()) {
                                if (list2.contains("preload") && list.contains("preload")) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (list2.contains("preRender") && list.contains("preRender")) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!list2.contains("prefetch") || !list.contains("prefetch")) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (z || z2 || z3) {
                                    if (!C19869012hp.LIZ(schemaInfo, next2)) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("not matchCondition timing=");
                                        sb2.append(str3);
                                        sb2.append(" schema=");
                                        sb2.append(next2.getSchema());
                                        BdpLogger.d("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb2));
                                    } else {
                                        try {
                                            BdpDynamicContainerService bdpDynamicContainerService = (BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class);
                                            Uri uri = Uri.parse(next2.getSchema());
                                            try {
                                                Intrinsics.checkNotNullExpressionValue(uri, "parse(config.schema)");
                                                final Uri uriHandleBulletSchema = bdpDynamicContainerService.handleBulletSchema(uri, schemaInfo);
                                                if (z) {
                                                    ?? r14 = new AbstractC19869112hq(uriHandleBulletSchema, next2) { // from class: X.12hr
                                                        public final void LJ() {
                                                            ((BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class)).preload(this.LIZIZ, this.LIZJ);
                                                        }

                                                        @Override // X.AbstractC19869112hq
                                                        public final String LIZ() {
                                                            String string;
                                                            ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
                                                            Uri uri2 = this.LIZIZ;
                                                            resourceLoaderUtils.getClass();
                                                            String strLIZIZ = ResourceLoaderUtils.LIZIZ(uri2);
                                                            if (strLIZIZ != null) {
                                                                string = Uri.parse(strLIZIZ).buildUpon().clearQuery().toString();
                                                                Intrinsics.checkNotNullExpressionValue(string, "parse(it).buildUpon().clearQuery().toString()");
                                                            } else {
                                                                string = "";
                                                            }
                                                            if (string.length() == 0) {
                                                                return super.LIZ();
                                                            }
                                                            return string;
                                                        }

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super("preload", uriHandleBulletSchema, next2);
                                                            Intrinsics.checkNotNullParameter(uriHandleBulletSchema, "uri");
                                                            Intrinsics.checkNotNullParameter(next2, "config");
                                                        }
                                                    };
                                                    ConcurrentHashMap<String, AbstractC19869112hq> concurrentHashMap = C19869012hp.LIZ;
                                                    AbstractC19869112hq abstractC19869112hq = (AbstractC19869112hq) concurrentHashMap.get(r14.LIZLLL());
                                                    if (abstractC19869112hq != null && abstractC19869112hq.LIZJ()) {
                                                        try {
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("timing=");
                                                            sb3.append(str3);
                                                            sb3.append(" preload task exist, uri=");
                                                            sb3.append(uriHandleBulletSchema);
                                                            sb3.append(' ');
                                                            BdpLogger.d("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb3));
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.dyn6.se.opt.BdpDynamicContainerOptimizer$startOptimize$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                            BdpLogger.e("BdpDynamicContainerOptimizer", e);
                                                        }
                                                    } else {
                                                        concurrentHashMap.remove(r14.LIZLLL());
                                                        concurrentHashMap.put(r14.LIZLLL(), r14);
                                                        r14.LJ = System.currentTimeMillis();
                                                        r14.LJ();
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("timing=");
                                                        sb4.append(str3);
                                                        sb4.append("  preload task run,uri=");
                                                        sb4.append(uriHandleBulletSchema);
                                                        BdpLogger.d("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb4));
                                                    }
                                                }
                                                if (z2) {
                                                    ?? r15 = new AbstractC19869112hq(context, uriHandleBulletSchema, next2) { // from class: X.12hs
                                                        public final Context LJFF;

                                                        public final void LJ() {
                                                            ((BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class)).preRender(this.LJFF, this.LIZIZ, this.LIZJ);
                                                        }

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super("preRender", uriHandleBulletSchema, next2);
                                                            Intrinsics.checkNotNullParameter(context, "context");
                                                            Intrinsics.checkNotNullParameter(uriHandleBulletSchema, "uri");
                                                            Intrinsics.checkNotNullParameter(next2, "config");
                                                            this.LJFF = context;
                                                        }
                                                    };
                                                    ConcurrentHashMap<String, AbstractC19869112hq> concurrentHashMap2 = C19869012hp.LIZ;
                                                    AbstractC19869112hq abstractC19869112hq2 = (AbstractC19869112hq) concurrentHashMap2.get(r15.LIZLLL());
                                                    if (abstractC19869112hq2 != null) {
                                                        i = 1;
                                                        if (abstractC19869112hq2.LIZJ()) {
                                                            StringBuilder sb5 = StringBuilderCache.get();
                                                            sb5.append("timing=");
                                                            sb5.append(str3);
                                                            sb5.append(" preRender task exist, uri=");
                                                            sb5.append(uriHandleBulletSchema);
                                                            BdpLogger.d("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb5));
                                                        }
                                                    } else {
                                                        i = 1;
                                                    }
                                                    concurrentHashMap2.remove(r15.LIZLLL());
                                                    concurrentHashMap2.put(r15.LIZLLL(), r15);
                                                    r15.LJ = System.currentTimeMillis();
                                                    r15.LJ();
                                                    Object[] objArr = new Object[i];
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append("timing=");
                                                    sb6.append(str3);
                                                    sb6.append(" preRender task run, uri=");
                                                    sb6.append(uriHandleBulletSchema);
                                                    objArr[0] = StringBuilderCache.release(sb6);
                                                    BdpLogger.d("BdpDynamicContainerOptimizer", objArr);
                                                }
                                                if (z3) {
                                                    ?? r142 = new AbstractC19869112hq(uriHandleBulletSchema, next2) { // from class: X.12ht
                                                        public final long LJFF;

                                                        @Override // X.AbstractC19869112hq
                                                        public final long LIZIZ() {
                                                            return this.LJFF;
                                                        }

                                                        public final void LJ() {
                                                            ((BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class)).prefetch(this.LIZIZ, this.LIZJ);
                                                        }

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super("prefetch", uriHandleBulletSchema, next2);
                                                            Intrinsics.checkNotNullParameter(uriHandleBulletSchema, "uri");
                                                            Intrinsics.checkNotNullParameter(next2, "config");
                                                            this.LJFF = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                                                        }
                                                    };
                                                    ConcurrentHashMap<String, AbstractC19869112hq> concurrentHashMap3 = C19869012hp.LIZ;
                                                    AbstractC19869112hq abstractC19869112hq3 = (AbstractC19869112hq) concurrentHashMap3.get(r142.LIZLLL());
                                                    if (abstractC19869112hq3 != null && abstractC19869112hq3.LIZJ()) {
                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                        sb7.append("timing=");
                                                        sb7.append(str3);
                                                        sb7.append(" prefetch task exist, uri=");
                                                        sb7.append(uriHandleBulletSchema);
                                                        BdpLogger.d("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb7));
                                                    } else {
                                                        concurrentHashMap3.remove(r142.LIZLLL());
                                                        concurrentHashMap3.put(r142.LIZLLL(), r142);
                                                        r142.LJ = System.currentTimeMillis();
                                                        r142.LJ();
                                                        StringBuilder sb8 = StringBuilderCache.get();
                                                        sb8.append("timing=");
                                                        sb8.append(str3);
                                                        sb8.append(" prefetch task run, uri=");
                                                        sb8.append(uriHandleBulletSchema);
                                                        BdpLogger.d("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb8));
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    }
                } else {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("timing=");
                    sb9.append(aLambdaS165S1200000_39.s0);
                    sb9.append(" enable is null or empty");
                    BdpLogger.i("BdpDynamicContainerOptimizer", StringBuilderCache.release(sb9));
                }
            }
        } else {
            BdpLogger.i("BdpDynamicContainerOptimizer", "HostSwitch== false");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(String str, SchemaInfo schemaInfo, Context context, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = schemaInfo;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(PageInfo pageInfo, ResumeFuncOrigin resumeFuncOrigin, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageInfo;
        this.l2 = resumeFuncOrigin;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(InterfaceC2303931F0a interfaceC2303931F0a, PageInfo pageInfo, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC2303931F0a;
        this.l2 = pageInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(CloudGameFloatViewHelper cloudGameFloatViewHelper, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = cloudGameFloatViewHelper;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(PageInfo pageInfo, String str, BcmParams bcmParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = pageInfo;
        this.s0 = str;
        this.l1 = bcmParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS165S1200000_39(GameDetailLynxWidget gameDetailLynxWidget, GameDetailLynxWidget<C19654111oG> gameDetailLynxWidget2, String str, C19654111oG c19654111oG) {
        super(0);
        this.$t = c19654111oG;
        this.l2 = gameDetailLynxWidget;
        this.s0 = gameDetailLynxWidget2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(LiveAudienceProxyImpl liveAudienceProxyImpl, String str, IActionCallback iActionCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = liveAudienceProxyImpl;
        this.s0 = str;
        this.l1 = iActionCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1200000_39(Context context, String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = bundle;
    }
}
