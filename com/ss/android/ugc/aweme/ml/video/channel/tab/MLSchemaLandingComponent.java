package com.ss.android.ugc.aweme.ml.video.channel.tab;

import X.C039G;
import X.C0O4K;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLSchemaLandingComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class MLSchemaLandingComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public volatile boolean a;

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE_VIEW, false, "onCreateView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MLSchemaLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ;
        LifecycleOwner viewLifecycleOwner;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ()) != null) {
            Fragment fragment = getFragment();
            if (fragment != null) {
                viewLifecycleOwner = fragment.getViewLifecycleOwner();
            } else {
                viewLifecycleOwner = null;
            }
            iHomePageRouteServiceLJIIIIZZ.LJFF(viewLifecycleOwner, new IRouteListener() { // from class: X.0cNO
                @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(type, "type");
                }

                /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
                @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
                    String string;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(type, "type");
                    if (!Intrinsics.areEqual(tabId, "homepage_mediumvideo")) {
                        return;
                    }
                    MLSchemaLandingComponent mLSchemaLandingComponent = this.a;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        if (!mLSchemaLandingComponent.a) {
                            List<IInterceptor> listLJIILLIIL = MLVideoChannelImpl.LJJIL().LJIILLIIL();
                            if (listLJIILLIIL != null) {
                                Iterator<T> it = listLJIILLIIL.iterator();
                                while (it.hasNext()) {
                                    SmartRouter.addInterceptor((IInterceptor) it.next());
                                }
                            }
                            mLSchemaLandingComponent.a = true;
                        }
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    Bundle routeParams = HomePageRouteServiceImpl.LJIIIIZZ().getRouteParams();
                    Context context = null;
                    if (routeParams != null && (string = routeParams.getString("ug_after_landing_url")) != null && string.length() != 0) {
                        Fragment fragment2 = this.a.getFragment();
                        if (fragment2 != null) {
                            context = fragment2.getContext();
                        }
                        SmartRouter.buildRoute(context, string).open();
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                public final void Lx(Bundle params, String tabId, String scene) {
                    boolean z2;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(params, "params");
                    String string = params.getString("ug_jx_data_feature");
                    if (StringExtKt.isNotNullOrEmpty(string) && string != null && string.length() != 0) {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            if (jSONObject.optInt("ug_feature_enable") == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            String strOptString = jSONObject.optString("ug_info_gid_wakeup");
                            String strOptString2 = jSONObject.optString("ug_info_gid_wakeup_position");
                            String strOptString3 = jSONObject.optString("ug_info_push_wakeup_type");
                            int iOptInt = jSONObject.optInt("ug_info_wakeup_ua_duration");
                            boolean zOptBoolean = jSONObject.optBoolean("ug_info_wakeup_ua_like");
                            boolean zOptBoolean2 = jSONObject.optBoolean("ug_info_wakeup_ua_favourite");
                            Intrinsics.checkNotNull(strOptString);
                            Intrinsics.checkNotNull(strOptString2);
                            C1013680cNP.LIZLLL(new C1013690cNQ(z2, strOptString, strOptString2, strOptString3, Integer.valueOf(iOptInt), Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2)));
                            C1013690cNQ c1013690cNQ = C1013680cNP.LIZLLL;
                            if (c1013690cNQ != null && c1013690cNQ.LIZ) {
                                FragmentBundleDataDelegateKt.put(params, "ug_after_landing_url", Uri.parse(params.getString("ug_after_landing_url")).buildUpon().appendQueryParameter("ug_jx_data_feature", string).build().toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ug.mlu", "hugfea", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    C1013620cNJ.LIZ(tabId, scene, params);
                }
            });
        }
    }
}
