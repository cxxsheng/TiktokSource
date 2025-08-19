package com.ss.android.ugc.aweme.bizmodule.common.pendant;

import X.AbstractC1127610fLA;
import X.AbstractC1128580fMj;
import X.C1002280c51;
import X.C1127580fL7;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyInnerFeedPendantComponent extends AbsFeedComponent {
    public C1127580fL7 j;
    public C1002280c51 k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NearbyInnerFeedPendantComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        FloatLayerServiceImpl.LJI().LIZLLL("nearby_inner_feed_pendant");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyInnerFeedPendantComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 107));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0c51] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0fL7] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        HashMap<String, String> map;
        String str;
        C1002280c51 c1002280c51;
        super.onCreate(bundle);
        final Pair pair = (Pair) this.l.getValue();
        this.j = new AbstractC1127610fLA(pair) { // from class: X.0fL7
            public final Pair<Float, Float> LIZIZ;
            public final Boolean LIZJ;
            public final C1130450fPk LIZLLL;

            @Override // X.InterfaceC1129060fNV
            public final void getExtra() {
            }

            @Override // X.InterfaceC1129060fNV
            public final String getName() {
                return "nearby_inner_feed_pendant";
            }

            @Override // X.InterfaceC1129060fNV
            public final int getPriority() {
                return 1001;
            }

            @Override // X.InterfaceC1129060fNV
            public final void getType() {
            }

            @Override // X.InterfaceC1129060fNV
            public final Boolean LJ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1129060fNV
            public final Pair<Float, Float> LJII() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1129060fNV
            public final C1130450fPk LJIIIIZZ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1127610fLA, X.InterfaceC1129060fNV
            public final Set<C1127460fKv> LJFF() {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(new C1127460fKv("detail", (String) null, (String) null, 14));
                return linkedHashSet;
            }

            @Override // X.InterfaceC1129060fNV
            public final Set<String> LJIIIZ() {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add("SceneEvent");
                linkedHashSet.add("TeenagerMode");
                linkedHashSet.add("PinchMode");
                return linkedHashSet;
            }

            {
                Intrinsics.checkNotNullParameter(pair, "initPosition");
                this.LIZIZ = pair;
                this.LIZJ = Boolean.FALSE;
                this.LIZLLL = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, false, 0, -134217729);
            }
        };
        FeedParam paramP = this.a.getParamP();
        if (paramP != null && (map = paramP.extra) != null && (str = map.get("show_nearby_pendant_schema")) != null) {
            this.k = new AbstractC1128580fMj(str) { // from class: X.0c51
                public final String d;

                {
                    Intrinsics.checkNotNullParameter(str, "innerFeedPendantSchema");
                    this.d = str;
                }

                @Override // X.InterfaceC1129150fNe
                public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return !C1020003s3.LIZIZ(this.d);
                }

                @Override // X.AbstractC1128580fMj
                public final View LLZ(Context context, C1129130fNc layerInfo) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    contextProviderFactory.registerHolder(LynxInitDataWrapper.class, new LynxInitDataWrapper());
                    IBulletLifeCycle.Base base = new IBulletLifeCycle.Base() { // from class: X.0XU9
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onLoadFail(uri, e);
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            super.onLoadUriSuccess(uri, iKitViewService);
                        }
                    };
                    Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        currentActivity = context;
                    }
                    BulletContainerView bulletContainerView = new BulletContainerView(currentActivity, null, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, new ViewGroup.LayoutParams(-2, -2));
                    Uri uriBuild = Uri.parse(this.d).buildUpon().build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    bulletContainerView.loadUri(uriBuild, null, contextProviderFactory, base);
                    return bulletContainerView;
                }
            };
            FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
            if (floatLayerServiceLJI != null) {
                floatLayerServiceLJI.initService();
                C1127580fL7 c1127580fL7 = this.j;
                if (c1127580fL7 != null && (c1002280c51 = this.k) != null) {
                    floatLayerServiceLJI.LJFF(true, c1127580fL7, new ALambdaS907S0100000_23(c1002280c51, 262));
                }
            }
        }
    }
}
