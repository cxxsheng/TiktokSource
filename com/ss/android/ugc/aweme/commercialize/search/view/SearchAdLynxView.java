package com.ss.android.ugc.aweme.commercialize.search.view;

import X.C097L;
import X.C0G0D;
import X.C0XNL;
import X.C0YOQ;
import X.C1526730piu;
import X.C19779812Kj;
import X.C894360Yw3;
import X.C894370Yw4;
import X.InterfaceC1572150quA;
import X.InterfaceC894340Yw1;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.experiment.SearchAdPerfOptimizationAB;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.commercialize.utils.AdBcmUtilServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdLynxView extends BulletContainerView {
    public static final /* synthetic */ int n = 0;
    public Aweme a;
    public InterfaceC894340Yw1 b;
    public ICommercializeFlowFeedCallback c;
    public int d;
    public String e;
    public String f;
    public String g;
    public boolean h;
    public final Lazy i;
    public final MutableSharedFlow<C097L> j;
    public final Lazy k;
    public final C894360Yw3 l;

    /* renamed from: m, reason: collision with root package name */
    public String f9206m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchAdLynxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final InterfaceC894340Yw1 getCallback() {
        return this.b;
    }

    public final String getLynxButtonUrl() {
        return this.g;
    }

    public final String getSearchId() {
        return this.f9206m;
    }

    public final ICommercializeFlowFeedCallback getVideoFlowFeedCallback() {
        return this.c;
    }

    public final CoroutineScope getCoroutineScope() {
        return (CoroutineScope) this.k.getValue();
    }

    public final Class<?> getMLynxViewClass() {
        return (Class) this.i.getValue();
    }

    private final ContextProviderFactory getContextProviderFactory() {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, getInitData());
        ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback = this.c;
        if (iCommercializeFlowFeedCallback != null) {
            contextProviderFactory.registerHolder(C894370Yw4.class, new C894370Yw4(iCommercializeFlowFeedCallback));
        }
        return contextProviderFactory;
    }

    private final LynxInitDataWrapper getInitData() {
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        String str = this.e;
        if (str == null) {
            str = "";
        }
        LynxInitDataWrapper lynxInitDataWrapperFromString = companion.fromString(str);
        String str2 = this.f9206m;
        if (str2 != null && str2.length() != 0) {
            lynxInitDataWrapperFromString.put("searchId", this.f9206m);
        }
        return lynxInitDataWrapperFromString;
    }

    public final AdLynxContainerModel getAdSearchOutflowCouponInfo() {
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        Aweme aweme = this.a;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel()) != null) {
            for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                if (adLynxContainerModel2 != null && adLynxContainerModel2.getLynxType() == 2) {
                    return adLynxContainerModel2;
                }
            }
        }
        return null;
    }

    public final void LJJIFFI() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.h) {
            Rect rect = new Rect();
            AwemeRawAd awemeRawAdLIZIZ2 = null;
            if (getGlobalVisibleRect(rect) && !rect.isEmpty() && this.d == 1) {
                String str = this.g;
                Aweme aweme = this.a;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C0YOQ.LJ(str, awemeRawAdLIZIZ, 1, null, 56);
                onEvent(new IEvent() { // from class: X.0Yw5
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "viewShow";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return null;
                    }
                });
                return;
            }
            String str2 = this.g;
            Aweme aweme2 = this.a;
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            C0YOQ.LJ(str2, awemeRawAdLIZIZ2, 0, this.f, 48);
            InterfaceC894340Yw1 interfaceC894340Yw1 = this.b;
            if (interfaceC894340Yw1 != null) {
                interfaceC894340Yw1.LIZIZ();
            }
        }
    }

    private final Bundle getBundle() {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z;
        String json;
        Gson gson;
        List<String> urlList;
        Bundle bundle = new Bundle();
        Aweme aweme = this.a;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            bundle.putLong("ad_id", C0G0D.LJII(awemeRawAdLIZIZ.getCreativeId()));
            if (awemeRawAdLIZIZ.getGroupId() != null) {
                bundle.putLong("aweme_group_id", C0G0D.LJII(awemeRawAdLIZIZ.getGroupId()));
            }
            UrlModel clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList();
            if (clickTrackUrlList != null && (urlList = clickTrackUrlList.getUrlList()) != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = urlList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                bundle.putString("track_url_list", jSONArray.toString());
            }
            bundle.putString("bundle_download_app_log_extra", awemeRawAdLIZIZ.getLogExtra());
            try {
                InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                if (interfaceC1572150quALIZ != null && (gson = interfaceC1572150quALIZ.getGson()) != null) {
                    json = gson.toJson(awemeRawAdLIZIZ);
                } else {
                    json = null;
                }
                bundle.putString("raw_ad_data", json);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.sea306", "gbun", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
            boolean z2 = true;
            if ((SearchAdPerfOptimizationAB.LIZ() & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                bundle.putInt("thread_strategy", ThreadStrategyForRendering.MULTI_THREADS.id());
                bundle.putBoolean("render_temp_in_main", false);
                bundle.putBoolean("read_res_info_in_main", false);
            } else {
                if ((SearchAdPerfOptimizationAB.LIZ() & 16) == 0) {
                    z2 = false;
                }
                if (z2) {
                    bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
                    return bundle;
                }
            }
        }
        return bundle;
    }

    public final void setCallback(InterfaceC894340Yw1 interfaceC894340Yw1) {
        this.b = interfaceC894340Yw1;
    }

    public final void setLynxButtonUrl(String str) {
        this.g = str;
    }

    public final void setSearchId(String str) {
        this.f9206m = str;
    }

    public final void setVideoFlowFeedCallback(ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback) {
        this.c = iCommercializeFlowFeedCallback;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.sea306", "com_ss_android_ugc_aweme_commercialize_search_view_SearchAdLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJI(Aweme aweme, List<Integer> list) {
        SearchAdPerfMeasureUtilsKt.LIZJ("SearchAdLynxView:bind", new ALambdaS295S0300000_21(this, (SearchAdLynxView) aweme, (Aweme) list, (List<Integer>) 5));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Yw3] */
    public SearchAdLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "loading";
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(324));
        MutableSharedFlow<C097L> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.j = mutableSharedFlowMutableSharedFlow$default;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(242));
        this.l = new IBulletLifeCycle.Base() { // from class: X.0Yw3
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.getClass();
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.getClass();
                SearchAdLynxView searchAdLynxView = this.a;
                SearchAdPerfMeasureUtilsKt.LJ(searchAdLynxView.j, searchAdLynxView.getCoroutineScope(), new C097N(SystemClock.elapsedRealtime()));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
                this.a.f = e.getMessage();
                String lynxButtonUrl = this.a.getLynxButtonUrl();
                Aweme aweme = this.a.a;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C0YOQ.LIZJ(lynxButtonUrl, awemeRawAdLIZIZ, 0, this.a.f, 48);
                SearchAdLynxView searchAdLynxView = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFail ");
                sb.append(e.getMessage());
                StringBuilderCache.release(sb);
                searchAdLynxView.getClass();
                SearchAdLynxView searchAdLynxView2 = this.a;
                searchAdLynxView2.d = 2;
                searchAdLynxView2.LJJIFFI();
                InterfaceC894340Yw1 callback = this.a.getCallback();
                if (callback != null) {
                    callback.LIZ(e);
                }
                SearchAdLynxView searchAdLynxView3 = this.a;
                MutableSharedFlow<C097L> mutableSharedFlow = searchAdLynxView3.j;
                CoroutineScope coroutineScope = searchAdLynxView3.getCoroutineScope();
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                SearchAdPerfMeasureUtilsKt.LJ(mutableSharedFlow, coroutineScope, new C097K(string, e.getMessage()));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                AwemeRawAd awemeRawAdLIZIZ;
                JSONObject jSONObject;
                View viewRealView;
                String str;
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.getClass();
                String lynxButtonUrl = this.a.getLynxButtonUrl();
                Aweme aweme = this.a.a;
                Object objRealView = null;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                boolean booleanValue = true;
                C0YOQ.LIZJ(lynxButtonUrl, awemeRawAdLIZIZ, 1, null, 56);
                SearchAdLynxView searchAdLynxView = this.a;
                searchAdLynxView.d = 1;
                searchAdLynxView.LJJIFFI();
                InterfaceC894340Yw1 callback = this.a.getCallback();
                if (callback != null) {
                    callback.loadSuccess();
                }
                try {
                    str = this.a.e;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.SearchAdLynxView$lynxCallBack$1", "olourisu", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (str != null) {
                    jSONObject = new JSONObject(str);
                } else {
                    jSONObject = null;
                }
                try {
                    booleanValue = SettingsManager.getInstance().getBooleanValue("search_ad_use_reflect_lynx_view", true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.set1.sea279", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (booleanValue) {
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    Class<?> mLynxViewClass = this.a.getMLynxViewClass();
                    if (mLynxViewClass != null) {
                        if (viewRealView != null) {
                            objRealView = Boolean.valueOf(viewRealView.getClass().isAssignableFrom(mLynxViewClass));
                        }
                        if (Intrinsics.areEqual(objRealView, Boolean.TRUE) && iKitViewService != null) {
                            iKitViewService.sendEvent("searchOutflowDataUpdate", jSONObject);
                        }
                    }
                } else {
                    if (iKitViewService != null) {
                        objRealView = iKitViewService.realView();
                    }
                    if (objRealView instanceof LynxView) {
                        iKitViewService.sendEvent("searchOutflowDataUpdate", jSONObject);
                    }
                }
                SearchAdLynxView searchAdLynxView2 = this.a;
                MutableSharedFlow<C097L> mutableSharedFlow = searchAdLynxView2.j;
                CoroutineScope coroutineScope = searchAdLynxView2.getCoroutineScope();
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                SearchAdPerfMeasureUtilsKt.LJ(mutableSharedFlow, coroutineScope, new C097M(string));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                this.a.getClass();
            }
        };
        SearchViewCheckShowService.LJI().LIZLLL(this, new Runnable() { // from class: X.0Yw0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                SearchAdLynxView searchAdLynxView = this.a;
                String str = searchAdLynxView.g;
                Aweme aweme = searchAdLynxView.a;
                AwemeRawAd awemeRawAdLIZIZ3 = null;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C0YOQ.LIZIZ("adtrace_try_show", str, awemeRawAdLIZIZ, null, null, null, null, true, 64);
                int i2 = searchAdLynxView.d;
                if (i2 == 1) {
                    String str2 = searchAdLynxView.g;
                    Aweme aweme2 = searchAdLynxView.a;
                    if (aweme2 != null) {
                        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    } else {
                        awemeRawAdLIZIZ2 = null;
                    }
                    C0YOQ.LJ(str2, awemeRawAdLIZIZ2, 1, null, 56);
                    searchAdLynxView.onEvent(new IEvent() { // from class: X.0Yw2
                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "viewShow";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return null;
                        }
                    });
                } else if (i2 == 2) {
                    String str3 = searchAdLynxView.g;
                    Aweme aweme3 = searchAdLynxView.a;
                    if (aweme3 != null) {
                        awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3);
                    }
                    C0YOQ.LJ(str3, awemeRawAdLIZIZ3, 0, searchAdLynxView.f, 48);
                    InterfaceC894340Yw1 interfaceC894340Yw1 = searchAdLynxView.b;
                    if (interfaceC894340Yw1 != null) {
                        interfaceC894340Yw1.LIZIZ();
                    }
                } else {
                    searchAdLynxView.h = true;
                }
                Aweme aweme4 = searchAdLynxView.a;
                if (aweme4 != null) {
                    BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via((View) searchAdLynxView), AdBcmUtilServiceImpl.LIZIZ().LIZ(aweme4), false);
                }
            }
        });
        SearchAdPerfMeasureUtilsKt.LIZ(mutableSharedFlowMutableSharedFlow$default, getCoroutineScope());
    }

    public final void LJJ(Aweme aweme, String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z = true;
        if (str != null && str.length() != 0) {
            this.d = 0;
            this.a = aweme;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("&downgrade_open_ad_router_method=true");
            String strRelease = StringBuilderCache.release(sb);
            this.g = strRelease;
            this.e = str2;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C0YOQ.LIZLLL(strRelease, awemeRawAdLIZIZ, 12);
            if (((SearchAdPerfOptimizationAB.LIZ() >> 8) & 16) == 0) {
                z = false;
            }
            if (z) {
                Bundle bundle = getBundle();
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ad_commerce");
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                loadUri(BulletUriBuilder.LIZIZ(strRelease, listListOf, bundle, new C1526730piu(context)), bundle, getContextProviderFactory(), this.l);
                return;
            }
            List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("ad_commerce");
            Bundle bundle2 = getBundle();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            loadUri(BulletUriBuilder.LIZIZ(strRelease, listListOf2, bundle2, new C1526730piu(context2)), getBundle(), getContextProviderFactory(), this.l);
        }
    }

    public /* synthetic */ SearchAdLynxView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
