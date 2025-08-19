package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC2201941Azt;
import X.AbstractC2274651Dts;
import X.C0S08;
import X.C2274291DtI;
import X.C719930S5s;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPreviewPageScene;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPreviewPageV2Scene;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.previewv2.PublishPreviewV2LandingFakePersonalPage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniPreviewPageV2Scene extends AbstractC2274651Dts {
    public final C0S08 a;
    public final Lazy b;
    public boolean c;

    public InfiniPreviewPageV2Scene(C0S08 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 509));
        this.c = true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        final InfiniPreviewPageScene infiniPreviewPageScene = new InfiniPreviewPageScene(this.a);
        final C0S08 c0s08 = this.a;
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2201941Azt[]{infiniPreviewPageScene, new AbstractC2201941Azt(c0s08) { // from class: X.0Sc4
            public final C0S08 a;

            {
                Intrinsics.checkNotNullParameter(c0s08, "params");
                this.a = c0s08;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
            @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onActivityCreated(android.os.Bundle r6) throws android.content.res.Resources.NotFoundException {
                /*
                    r5 = this;
                    super.onActivityCreated(r6)
                    android.view.View r2 = r5.getView()
                    android.content.res.Resources r1 = r5.getResources()
                    r0 = 2131099955(0x7f060133, float:1.7812278E38)
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
                    r2.setBackgroundColor(r0)
                    android.view.View r1 = r5.getView()
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.profile.view.DoubleColumnView"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    X.0Xa3 r1 = (X.C855240Xa3) r1
                    android.view.ViewGroup r4 = r1.getTipLayout()
                    android.view.View r0 = r5.getView()
                    android.content.Context r0 = r0.getContext()
                    if (r0 == 0) goto L5b
                    android.content.res.Resources r3 = r0.getResources()
                    java.lang.String r0 = "getResources(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                    java.lang.String r2 = "android"
                    java.lang.String r1 = "status_bar_height"
                    java.lang.String r0 = "dimen"
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r3, r1, r0, r2)
                    if (r0 <= 0) goto L5b
                    int r2 = r3.getDimensionPixelSize(r0)
                L47:
                    android.view.View r0 = r5.getView()
                    android.content.Context r1 = r0.getContext()
                    r0 = 1109917696(0x42280000, float:42.0)
                    float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    int r0 = (int) r0
                    int r2 = r2 + r0
                    X.C1376050lns.LIZIZ(r2, r4)
                    return
                L5b:
                    r2 = 0
                    goto L47
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C729090Sc4.onActivityCreated(android.os.Bundle):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
            @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.view.ViewGroup onCreateView(android.view.LayoutInflater r14, android.view.ViewGroup r15, android.os.Bundle r16) {
                /*
                    Method dump skipped, instructions count: 314
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C729090Sc4.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.ViewGroup");
            }
        }});
        ((ViewPager) this.b.getValue()).setAdapter(new C719930S5s(this, this.a, listListOf));
        ((ViewPager) this.b.getValue()).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Rz1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (!(listListOf.get(i) instanceof InfiniPreviewPageScene)) {
                    InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = infiniPreviewPageScene.b;
                    if (infiniWindowsPreviewComponent != null) {
                        infiniWindowsPreviewComponent.mj(C1373030lj0.LIZIZ);
                        return;
                    }
                    return;
                }
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = infiniPreviewPageScene.b;
                if (infiniWindowsPreviewComponent2 == null) {
                    return;
                }
                infiniWindowsPreviewComponent2.rW(C1373030lj0.LIZIZ);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (this.a.c) {
                    if (!((Boolean) PublishPreviewV2LandingFakePersonalPage.LIZ.getValue()).booleanValue()) {
                        CreationData creation = this.a.a.LIZ;
                        Intrinsics.checkNotNullParameter(creation, "creation");
                        boolean zLLLJ = CreationReviewerExtKt.LLLJ(creation);
                        if (!ABManager.getInstance().getBooleanValue(true, "creation_publish_preview_v2_landing_fake_personal_page_only_images", 31744, false) || !zLLLJ) {
                            return;
                        }
                    }
                    InfiniPreviewPageV2Scene infiniPreviewPageV2Scene = this.a;
                    final InfiniPreviewPageScene infiniPreviewPageScene2 = infiniPreviewPageScene;
                    SceneExtensionsKt.LIZLLL(infiniPreviewPageV2Scene, new Runnable() { // from class: X.0Rz2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = infiniPreviewPageScene2.b;
                            if (infiniWindowsPreviewComponent != null) {
                                infiniWindowsPreviewComponent.mj(C1373030lj0.LIZIZ);
                            }
                        }
                    }, 400L);
                    this.a.c = false;
                }
            }
        });
        C2274291DtI.LIZIZ(this, false, new ALambdaS490S0200000_17(this, infiniPreviewPageScene, 239), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 426));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e33, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
