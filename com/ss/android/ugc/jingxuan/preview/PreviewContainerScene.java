package com.ss.android.ugc.jingxuan.preview;

import X.C0SOF;
import X.C1373670lk2;
import X.C1758120vk7;
import X.C470420IQb;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.jingxuan.preview.cover.CoverPreviewRootScene;
import com.ss.android.ugc.jingxuan.preview.video.VideoPreviewRootScene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PreviewContainerScene extends UIScene<C470420IQb, C1758120vk7> implements ViewPager.OnPageChangeListener, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        ViewPager viewPager = (ViewPager) this.b.getValue();
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener(this);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        getUiActions().LIZIZ.invoke(Integer.valueOf(i));
    }

    public PreviewContainerScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 268));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 267));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewPager viewPager = (ViewPager) this.b.getValue();
        if (viewPager != null) {
            viewPager.setCurrentItem(0);
            viewPager.setPageMargin(C0SOF.LIZ(40));
            viewPager.setClipChildren(false);
            final ObjectContainer objectContainer = this.a;
            viewPager.setAdapter(new ScenePageAdapter(this, objectContainer) { // from class: X.0QU1
                public final ObjectContainer a;
                public final Map<Integer, AbstractC2201941Azt> b;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return 2;
                }

                @Override // com.bytedance.scene.ui.ScenePageAdapter
                public final AbstractC2201941Azt getItem(int i) {
                    AbstractC2201941Azt videoPreviewRootScene;
                    if (!this.b.containsKey(Integer.valueOf(i))) {
                        Integer numValueOf = Integer.valueOf(i);
                        Map<Integer, AbstractC2201941Azt> map = this.b;
                        if (i == 0) {
                            videoPreviewRootScene = new CoverPreviewRootScene(this.a);
                        } else {
                            videoPreviewRootScene = new VideoPreviewRootScene(this.a);
                        }
                        map.put(numValueOf, videoPreviewRootScene);
                    }
                    Object obj = ((LinkedHashMap) this.b).get(Integer.valueOf(i));
                    Intrinsics.checkNotNull(obj);
                    return (AbstractC2201941Azt) obj;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "groupScene");
                    Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                    this.a = objectContainer;
                    this.b = new LinkedHashMap();
                }
            });
            viewPager.addOnPageChangeListener(this);
        }
        View view2 = (View) this.c.getValue();
        if (view2 != null) {
            C1373670lk2.LIZLLL(view2, new ALambdaS880S0100000_49(this, 266));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1fe4, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
