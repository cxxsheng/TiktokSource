package com.bytedance.xbridge.cn.gen;

import X.AbstractC874610YCq;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.model.CompilationEntranceParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.util.SearchMixFeedMobHelper;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class xbridge2_Creator_openMixVideo {
    public static IDLXBridgeMethod create() {
        return new AbstractC874610YCq() { // from class: X.0YCS
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v45, types: [T, com.ss.android.ugc.aweme.feed.model.MixStruct] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                boolean z;
                Aweme aweme;
                int i;
                String strOptString;
                String strOptString2;
                FragmentActivity fragmentActivity;
                String str = "";
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                        DmtToast.makeNegativeToast((Context) provideContext(Context.class), R.string.network_unavailable).show();
                        return;
                    }
                    JSONObject json = params.toJSON();
                    String strOptString3 = json.optString("aweme");
                    if (strOptString3 != null && strOptString3.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        aweme = null;
                    } else {
                        aweme = (Aweme) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString3, new TypeToken<Aweme>() { // from class: X.0YCT
                        }.getType());
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (aweme != null) {
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        Intrinsics.checkNotNullExpressionValue(iAwemeServiceLJIJI, "getService(...)");
                        iAwemeServiceLJIJI.LLIIIZ(aweme);
                        p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ("key_container_dig_mix", aweme.getAid()));
                        if (pVarLIZJ != null && pVarLIZJ.LJI != null) {
                            C0Y1L.LIZIZ().LIZLLL(pVarLIZJ.LJI);
                            C0Y1L.LIZIZ().LIZJ = -1L;
                            C0Y1L.LIZIZ().LJII = true;
                        }
                        objectRef.element = aweme.getMixInfo();
                    }
                    String strOptString4 = json.optString("panelStatus", "closed");
                    boolean z2 = C860370XiK.LIZ;
                    if (z2) {
                        i = C0YQR.LIZ;
                    } else {
                        i = -1;
                    }
                    C892520Yt5 c892520Yt5 = (C892520Yt5) C524630Kb4.LIZ(getContextProviderFactory(), C892520Yt5.class);
                    if (c892520Yt5 != null) {
                        ItemMobParam itemMobParamLIZ = SearchMixFeedMobHelper.LIZ(SearchResultActivity.M, c892520Yt5.LIZ);
                        if (itemMobParamLIZ != null) {
                            itemMobParamLIZ.LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XOpenMixVideoMethod$handle$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ String invoke(Aweme aweme2) {
                                    String str2;
                                    MixStruct mixStruct = objectRef.element;
                                    if (mixStruct == null || (str2 = mixStruct.mixId) == null) {
                                        return "";
                                    }
                                    return str2;
                                }
                            };
                            itemMobParamLIZ.LJIIL(AFLambdaS353S0000000_1.get$arr$(149));
                        }
                        C878160YQh.LIZ.LIZ(itemMobParamLIZ);
                    }
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                        C865590Xqk.LIZ(fragmentActivity, "general_search").a = true;
                    }
                    if (((Context) provideContext(Context.class)) != null && objectRef.element != 0) {
                        JSONObject jSONObjectOptJSONObject = json.optJSONObject("log");
                        if (jSONObjectOptJSONObject == null) {
                            strOptString = "";
                            strOptString2 = "";
                        } else {
                            strOptString2 = jSONObjectOptJSONObject.optString("event_type");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            strOptString = jSONObjectOptJSONObject.optString("search_id");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        }
                        Context context = (Context) provideContext(Context.class);
                        Intrinsics.checkNotNull(context);
                        CompilationEntranceParam compilationEntranceParam = new CompilationEntranceParam();
                        compilationEntranceParam.LJIJJ((MixStruct) objectRef.element);
                        compilationEntranceParam.LJIJ(strOptString2);
                        compilationEntranceParam.LJJ(strOptString);
                        compilationEntranceParam.LJIILL(aweme);
                        compilationEntranceParam.LJIILJJIL(i);
                        compilationEntranceParam.LJJII(z2);
                        Intrinsics.checkNotNull(strOptString4);
                        compilationEntranceParam.LJIJJLI(strOptString4);
                        SearchInternal.LJI(context, compilationEntranceParam, null, true);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC874580YCn.class)), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "mixInfo can not be empty", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop9", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "OpenMixVideoMethod");
                    String message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, str, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
