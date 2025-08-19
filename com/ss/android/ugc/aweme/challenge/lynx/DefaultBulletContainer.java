package com.ss.android.ugc.aweme.challenge.lynx;

import X.C0LYE;
import X.C892770YtU;
import X.C892800YtX;
import X.InterfaceC1333340kgz;
import X.InterfaceC373400Edj;
import X.InterfaceC893040Ytv;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.lynx.mob.CardDataMobEvent;
import com.ss.android.ugc.aweme.challenge.lynx.ui.ItemListChangeViewRefHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public abstract class DefaultBulletContainer extends IBulletLifeCycle.Base implements InterfaceC893040Ytv, View.OnAttachStateChangeListener, InterfaceC373400Edj, InterfaceC1333340kgz, ByteXGenericLifecycleObserver {
    public final C0LYE a;
    public final int b;
    public String c;
    public Integer d;
    public final FragmentActivity e;
    public Object f;
    public boolean g;
    public IBulletContainer h;
    public boolean i;
    public LogPbBean j;
    public DynamicPatch k;
    public final List<IEvent> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8856m;

    public abstract JSONObject LJJIJ();

    public abstract void LJJIJIIJI(String str);

    public abstract void LJJIJIIJIL(int i, String str);

    @Override // X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        return null;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LJJIJIL("viewDisappear", new JSONObject());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.c != null) {
            LJJIJIL("viewAppear", new JSONObject());
        }
    }

    private final void LJJIIZI() {
        if (this.c != null && this.h != null) {
            for (final IEvent iEvent : this.l) {
                IEvent iEvent2 = new IEvent(iEvent, this) { // from class: X.0kgv
                    public final String LIZ;
                    public final Object LIZIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        Object params;
                        this.LIZ = iEvent.getName();
                        if (this.i) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", 1);
                            jSONObject.put("reactId", this.c);
                            jSONObject.put("data", iEvent.getParams());
                            params = jSONObject;
                        } else {
                            params = iEvent.getParams();
                        }
                        this.LIZIZ = params;
                    }
                };
                IBulletContainer iBulletContainer = this.h;
                if (iBulletContainer != null) {
                    iBulletContainer.onEvent(iEvent2);
                }
            }
            ((ArrayList) this.l).clear();
        }
    }

    @Subscribe
    public final void onEvent(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.c)) {
            Lazy lazy = ItemListChangeViewRefHolder.LIZ;
            ((CopyOnWriteArrayList) ItemListChangeViewRefHolder.LIZ.getValue()).add(this);
        }
    }

    public DefaultBulletContainer(C0LYE itemView) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = -1;
        Activity activity = ViewUtils.getActivity(itemView);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        this.e = fragmentActivity;
        this.g = true;
        this.l = new ArrayList();
        this.f8856m = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(157));
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        EventBusWrapper.register(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) throws JSONException {
        DynamicPatch dynamicPatch;
        String bulletSchema;
        String cardTypeName;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.g) {
            CardDataMobEvent cardDataMobEvent = new CardDataMobEvent();
            Map<String, String> map = cardDataMobEvent.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
            ((HashMap) map).put("card_type", "999");
            DynamicPatch dynamicPatch2 = this.k;
            if (dynamicPatch2 != null && (cardTypeName = dynamicPatch2.getCardTypeName()) != null) {
                Map<String, String> map2 = cardDataMobEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map2, "getParams(...)");
                ((HashMap) map2).put("card_name", cardTypeName);
            }
            DynamicPatch dynamicPatch3 = this.k;
            if ((dynamicPatch3 != null && (bulletSchema = dynamicPatch3.getSchema()) != null) || ((dynamicPatch = this.k) != null && (bulletSchema = dynamicPatch.getBulletSchema()) != null)) {
                Map<String, String> map3 = cardDataMobEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map3, "getParams(...)");
                ((HashMap) map3).put("schema", bulletSchema);
            }
            Map<String, String> map4 = cardDataMobEvent.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(map4, "getParams(...)");
            ((HashMap) map4).put("card_event_type", "show");
            cardDataMobEvent.post();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "show");
            LJJIJIL("pageScroll", jSONObject);
        }
        this.g = false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) throws JSONException {
        DynamicPatch dynamicPatch;
        String bulletSchema;
        String cardTypeName;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.g) {
            CardDataMobEvent cardDataMobEvent = new CardDataMobEvent();
            Map<String, String> map = cardDataMobEvent.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
            ((HashMap) map).put("card_type", "999");
            DynamicPatch dynamicPatch2 = this.k;
            if (dynamicPatch2 != null && (cardTypeName = dynamicPatch2.getCardTypeName()) != null) {
                Map<String, String> map2 = cardDataMobEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map2, "getParams(...)");
                ((HashMap) map2).put("card_name", cardTypeName);
            }
            Map<String, String> map3 = cardDataMobEvent.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(map3, "getParams(...)");
            ((HashMap) map3).put("card_event_type", "hide");
            DynamicPatch dynamicPatch3 = this.k;
            if ((dynamicPatch3 != null && (bulletSchema = dynamicPatch3.getSchema()) != null) || ((dynamicPatch = this.k) != null && (bulletSchema = dynamicPatch.getBulletSchema()) != null)) {
                Map<String, String> map4 = cardDataMobEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map4, "getParams(...)");
                ((HashMap) map4).put("schema", bulletSchema);
            }
            cardDataMobEvent.post();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            LJJIJIL("pageScroll", jSONObject);
        }
        this.g = true;
    }

    @Override // X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
        C892770YtU.LIZ(cls, jSONObject);
        return null;
    }

    public final void LJJIJIL(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.l).add(new IEvent(name, params) { // from class: X.0kh0
            public final String LIZ;
            public final JSONObject LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = name;
                this.LIZIZ = params;
            }
        });
        LJJIIZI();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJJIJIIJI(string);
        this.a.LIZ();
        EnsureManager.ensureNotReachHere(e);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        String sessionId;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        this.h = iBulletContainer;
        if (iBulletContainer != null) {
            sessionId = iBulletContainer.getSessionId();
        } else {
            sessionId = null;
        }
        this.c = sessionId;
    }

    @Override // X.InterfaceC1333340kgz
    public final void LIZIZ(final Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IBulletContainer iBulletContainer = this.h;
        if (iBulletContainer != null) {
            final String str = null;
            iBulletContainer.onEvent(new IEvent(aweme, str) { // from class: X.0Yvw
                public final JSONObject LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "updateVideoCloseState";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scroll_aweme_id", aweme.getAid());
                    jSONObject.put("cid", aweme.getChallengeId());
                    if (str != null && str.length() != 0) {
                        jSONObject.put("close_from", str);
                    }
                    this.LIZ = jSONObject;
                }
            });
        }
        Lazy lazy = ItemListChangeViewRefHolder.LIZ;
        ((CopyOnWriteArrayList) ItemListChangeViewRefHolder.LIZ.getValue()).remove(this);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        final View viewRealView;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        DynamicPatch dynamicPatch = this.k;
        if (dynamicPatch != null) {
            if (viewRealView instanceof WebView) {
                this.i = true;
                JSONObject jSONObjectLJJIJ = LJJIJ();
                jSONObjectLJJIJ.put("data", dynamicPatch.getRawData());
                LJJIJIL("postLynxCardData", jSONObjectLJJIJ);
            } else if (viewRealView != null && viewRealView.getClass().isAssignableFrom(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView"))) {
                this.i = false;
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                LJJIJIIJIL(viewRealView.getHeight(), string);
                FragmentActivity fragmentActivity = this.e;
                if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver(viewRealView) { // from class: X.0HJn
                        public Object a;

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            Object obj = this.a;
                            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
                            if (obj != null && obj.getClass().isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("destroy", new Class[0]), obj, new Object[0]);
                            }
                            this.a = null;
                        }

                        {
                            this.a = viewRealView;
                        }
                    });
                }
                this.f = iKitViewService.realView();
            }
        }
        LJJIIZI();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        double height;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        String scheme = uri.getScheme();
        if (scheme != null && (Intrinsics.areEqual(scheme, "https") || Intrinsics.areEqual(scheme, "http"))) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            DynamicPatch dynamicPatch = this.k;
            double width = 0.0d;
            if (dynamicPatch != null) {
                height = dynamicPatch.getHeight();
            } else {
                height = 0.0d;
            }
            layoutParams.height = UnitUtils.dp2px(height);
            ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
            DynamicPatch dynamicPatch2 = this.k;
            if (dynamicPatch2 != null) {
                width = dynamicPatch2.getWidth();
            }
            layoutParams2.width = UnitUtils.dp2px(width);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uri:");
            sb.append(uri);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            EnsureManager.ensureNotReachHere(new Exception("Uri takeIf is null"));
        }
        if (this.a.getLayoutParams().height == 0 || this.a.getLayoutParams().width == 0) {
            EnsureManager.ensureNotReachHere(new Exception("ItemViewLayoutParams's height is zero !"));
        }
    }
}
