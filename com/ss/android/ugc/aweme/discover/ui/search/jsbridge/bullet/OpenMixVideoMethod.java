package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.C0Y1L;
import X.C1166420gLl;
import X.C865590Xqk;
import X.C878160YQh;
import X.C892520Yt5;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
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
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class OpenMixVideoMethod extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenMixVideoMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openMixVideo";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, com.ss.android.ugc.aweme.feed.model.MixStruct] */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        boolean z;
        Aweme aweme;
        String strOptString;
        String strOptString2;
        C892520Yt5 c892520Yt5;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            String strOptString3 = params.optString("aweme");
            if (strOptString3 != null && strOptString3.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                aweme = null;
            } else {
                aweme = (Aweme) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString3, new TypeToken<Aweme>() { // from class: X.0YCV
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
            String strOptString4 = params.optString("panelStatus", "closed");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                C865590Xqk.LIZ(fragmentActivity, "general_search").a = true;
            }
            if (getContext() != null && objectRef.element != 0) {
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("log");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("event_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    strOptString2 = jSONObjectOptJSONObject.optString("search_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                } else {
                    strOptString = "";
                    strOptString2 = "";
                }
                IContextProvider provider = getContextProviderFactory().getProvider(C892520Yt5.class);
                if (provider != null && (c892520Yt5 = (C892520Yt5) provider.provideInstance()) != null) {
                    ItemMobParam itemMobParamLIZ = SearchMixFeedMobHelper.LIZ(SearchResultActivity.M, c892520Yt5.LIZ);
                    if (itemMobParamLIZ != null) {
                        itemMobParamLIZ.LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.OpenMixVideoMethod$handle$4$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ String invoke(Aweme aweme2) {
                                String str;
                                MixStruct mixStruct = objectRef.element;
                                if (mixStruct == null || (str = mixStruct.mixId) == null) {
                                    return "";
                                }
                                return str;
                            }
                        };
                        itemMobParamLIZ.LJIIL(AFLambdaS353S0000000_1.get$arr$(145));
                    }
                    C878160YQh.LIZ.LIZ(itemMobParamLIZ);
                }
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                CompilationEntranceParam compilationEntranceParam = new CompilationEntranceParam();
                compilationEntranceParam.LJIJJ((MixStruct) objectRef.element);
                compilationEntranceParam.LJIJ(strOptString);
                compilationEntranceParam.LJJ(strOptString2);
                compilationEntranceParam.LJIILL(aweme);
                Intrinsics.checkNotNull(strOptString4);
                compilationEntranceParam.LJIJJLI(strOptString4);
                SearchInternal.LJI(context, compilationEntranceParam, null, true);
                iReturn.onSuccess(new JSONObject());
                return;
            }
            iReturn.onFailed(0, "mixInfo can not be empty");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.ope113", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "OpenMixVideoMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
