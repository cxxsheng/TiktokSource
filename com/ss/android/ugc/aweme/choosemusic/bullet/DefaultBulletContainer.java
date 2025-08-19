package com.ss.android.ugc.aweme.choosemusic.bullet;

import X.C0LYF;
import X.C1333460khB;
import X.C892770YtU;
import X.C892800YtX;
import X.InterfaceC1333420kh7;
import X.InterfaceC373400Edj;
import X.InterfaceC893040Ytv;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.choosemusic.bullet.mob.CardDataMobEvent;
import com.ss.android.ugc.aweme.choosemusic.bullet.ui.ItemListChangeViewRefHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
public abstract class DefaultBulletContainer extends IBulletLifeCycle.Base implements InterfaceC893040Ytv, View.OnAttachStateChangeListener, InterfaceC373400Edj, InterfaceC1333420kh7, ByteXGenericLifecycleObserver {
    public final C0LYF a;
    public final int b;
    public String c;
    public Integer d;
    public final FragmentActivity e;
    public boolean f;
    public IBulletContainer g;
    public boolean h;
    public boolean i;
    public DynamicPatch j;
    public final List<IEvent> k;
    public final Lazy l;

    public abstract JSONObject LJJIJIIJIL();

    public abstract void LJJIJL(DynamicPatch dynamicPatch);

    public abstract void LJJIJLIJ(String str);

    public abstract void LJJIL(String str);

    public abstract void LJJIZ(String str);

    public abstract void LJJJ(int i, String str);

    @Override // X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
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
        LJJJI("viewDisappear", new JSONObject());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.c != null) {
            LJJJI("viewAppear", new JSONObject());
        }
    }

    public boolean LJJIJ() {
        ISearchExperimentService iSearchExperimentService = (ISearchExperimentService) ServiceManagerExt.getOrNull(ISearchExperimentService.class);
        if (iSearchExperimentService != null) {
            return iSearchExperimentService.canLynxPreloadLayoutAsync();
        }
        return false;
    }

    private final void LJJIJIIJI() {
        if (this.c != null && this.g != null) {
            for (final IEvent iEvent : this.k) {
                IEvent iEvent2 = new IEvent(iEvent, this) { // from class: X.0kh4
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
                        if (this.h) {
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
                IBulletContainer iBulletContainer = this.g;
                if (iBulletContainer != null) {
                    iBulletContainer.onEvent(iEvent2);
                }
            }
            ((ArrayList) this.k).clear();
        }
    }

    @Subscribe
    public final void onEvent(C1333460khB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.i) {
        } else {
            throw null;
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

    public final LynxInitDataWrapper LJJIJIL(LynxInitDataWrapper templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        JSONObject jSONObjectLJJIJIIJIL = LJJIJIIJIL();
        Iterator<String> itKeys = jSONObjectLJJIJIIJIL.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            templateData.put(next, jSONObjectLJJIJIIJIL.get(next));
        }
        templateData.put("isPreload", Boolean.FALSE);
        return templateData;
    }

    public DefaultBulletContainer(C0LYF itemView) {
        FragmentActivity fragmentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = -1;
        Context context = itemView.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.e = fragmentActivity;
        this.f = true;
        this.k = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(159));
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        itemView.addOnAttachStateChangeListener(this);
        EventBusWrapper.register(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) throws JSONException {
        DynamicPatch dynamicPatch;
        String bulletSchema;
        String cardTypeName;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.f) {
            CardDataMobEvent cardDataMobEvent = new CardDataMobEvent();
            Map<String, String> map = cardDataMobEvent.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
            ((HashMap) map).put("card_type", "999");
            DynamicPatch dynamicPatch2 = this.j;
            if (dynamicPatch2 != null && (cardTypeName = dynamicPatch2.getCardTypeName()) != null) {
                Map<String, String> map2 = cardDataMobEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map2, "getParams(...)");
                ((HashMap) map2).put("card_name", cardTypeName);
            }
            DynamicPatch dynamicPatch3 = this.j;
            if ((dynamicPatch3 != null && (bulletSchema = dynamicPatch3.getSchema()) != null) || ((dynamicPatch = this.j) != null && (bulletSchema = dynamicPatch.getBulletSchema()) != null)) {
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
            LJJJI("pageScroll", jSONObject);
        }
        this.f = false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) throws JSONException {
        DynamicPatch dynamicPatch;
        String bulletSchema;
        String cardTypeName;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.f) {
            CardDataMobEvent cardDataMobEvent = new CardDataMobEvent();
            Map<String, String> map = cardDataMobEvent.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
            ((HashMap) map).put("card_type", "999");
            DynamicPatch dynamicPatch2 = this.j;
            if (dynamicPatch2 != null && (cardTypeName = dynamicPatch2.getCardTypeName()) != null) {
                Map<String, String> map2 = cardDataMobEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map2, "getParams(...)");
                ((HashMap) map2).put("card_name", cardTypeName);
            }
            Map<String, String> map3 = cardDataMobEvent.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(map3, "getParams(...)");
            ((HashMap) map3).put("card_event_type", "hide");
            DynamicPatch dynamicPatch3 = this.j;
            if ((dynamicPatch3 != null && (bulletSchema = dynamicPatch3.getSchema()) != null) || ((dynamicPatch = this.j) != null && (bulletSchema = dynamicPatch.getBulletSchema()) != null)) {
                Map<String, String> map4 = cardDataMobEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map4, "getParams(...)");
                ((HashMap) map4).put("schema", bulletSchema);
            }
            cardDataMobEvent.post();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            LJJJI("pageScroll", jSONObject);
        }
        this.f = true;
    }

    @Override // X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
        C892770YtU.LIZ(cls, jSONObject);
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.g = iBulletContainer;
    }

    public final void LJJJI(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.k).add(new IEvent(name, params) { // from class: X.0kh8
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
        LJJIJIIJI();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJJIL(string);
        this.a.LIZ();
        EnsureManager.ensureNotReachHere(e);
    }

    @Override // X.InterfaceC1333420kh7
    public final void LIZIZ(final Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IBulletContainer iBulletContainer = this.g;
        if (iBulletContainer != null) {
            final String str = null;
            iBulletContainer.onEvent(new IEvent(aweme, str) { // from class: X.0Yvx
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
        String sessionId;
        KitType kitType;
        FragmentActivity fragmentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(uri, "uri");
        KitType kitType2 = null;
        if (iKitViewService != null) {
            sessionId = iKitViewService.getSessionId();
        } else {
            sessionId = null;
        }
        this.c = sessionId;
        DynamicPatch dynamicPatch = this.j;
        if (dynamicPatch != null) {
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.WEB) {
                this.h = true;
                JSONObject jSONObjectLJJIJIIJIL = LJJIJIIJIL();
                jSONObjectLJJIJIIJIL.put("data", dynamicPatch.getRawData());
                LJJJI("postLynxCardData", jSONObjectLJJIJIIJIL);
            } else {
                if (iKitViewService != null) {
                    kitType2 = iKitViewService.getKitType();
                }
                if (kitType2 == KitType.LYNX) {
                    this.h = false;
                    View viewRealView = iKitViewService.realView();
                    if (viewRealView != null) {
                        int height = viewRealView.getHeight();
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        LJJJ(height, string);
                    }
                    if ((iKitViewService.realView() instanceof LynxView) && (fragmentActivity = this.e) != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                        final View viewRealView2 = iKitViewService.realView();
                        lifecycle.addObserver(new ByteXGenericLifecycleObserver(viewRealView2) { // from class: X.0HJm
                            public View a;
                            public final Class<?> b = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");

                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    onDestroy();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                            public final void onDestroy() {
                                View view = this.a;
                                if (view != null && view.getClass().isAssignableFrom(this.b)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.b.getDeclaredMethod("destroy", new Class[0]), view, new Object[0]);
                                }
                                this.a = null;
                            }

                            {
                                this.a = viewRealView2;
                            }
                        });
                    }
                }
            }
        }
        LJJIJIIJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZI(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r25, java.lang.Integer r26) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer.LJJIIZI(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, java.lang.Integer):boolean");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        double height;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        String scheme = uri.getScheme();
        if (scheme != null && (Intrinsics.areEqual(scheme, "https") || Intrinsics.areEqual(scheme, "http"))) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            DynamicPatch dynamicPatch = this.j;
            double width = 0.0d;
            if (dynamicPatch != null) {
                height = dynamicPatch.getHeight();
            } else {
                height = 0.0d;
            }
            layoutParams.height = UnitUtils.dp2px(height);
            ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
            DynamicPatch dynamicPatch2 = this.j;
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
