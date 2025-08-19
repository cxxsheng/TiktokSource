package com.ss.android.ugc.aweme.ad.feed.gesture;

import X.C146D;
import X.C1657820t8L;
import X.C19BR;
import X.C788130Up6;
import X.InterfaceC944310aZW;
import Y.AObjectS87S0200000_33;
import android.content.ComponentCallbacks2;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdFeedGestureComponent extends BaseAdFeedComponent {
    public final String A;
    public boolean B;
    public final AdFeedGestureComponent$onTouchListener$1 C;
    public IFeedSlidesPhotosVM D;
    public final AObjectS87S0200000_33 E;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_FEED_GESTURE;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsJVMKt.listOf(null);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1657820t8L c1657820t8LWC;
        super.LJJJJLI();
        LJJLIIIJL();
        this.B = false;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.D;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null) {
            c1657820t8LWC.LJFF(this.E);
        }
        this.D = null;
    }

    public final void LJJLIIIJJIZ() {
        LifecycleOwner lifecycleOwner;
        ScrollableViewPager viewPager;
        AdALogHelper.LJIIIIZZ(this.A, "addTouchEventListener");
        ComponentCallbacks2 componentCallbacks2LIZ = ContextExtKt.LIZ(this.a.getContext());
        if ((componentCallbacks2LIZ instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2LIZ) != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, lifecycleOwner);
            if (iScrollSwitchAbility != null && (viewPager = iScrollSwitchAbility.getViewPager()) != null) {
                viewPager.y4.add(this.C);
            }
        }
    }

    public final void LJJLIIIJL() {
        LifecycleOwner lifecycleOwner;
        ScrollableViewPager viewPager;
        AdALogHelper.LJIIIIZZ(this.A, "removeTouchEventListener");
        ComponentCallbacks2 componentCallbacks2LIZ = ContextExtKt.LIZ(this.a.getContext());
        if ((componentCallbacks2LIZ instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2LIZ) != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, lifecycleOwner);
            if (iScrollSwitchAbility != null && (viewPager = iScrollSwitchAbility.getViewPager()) != null) {
                viewPager.y4.remove(this.C);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1657820t8L c1657820t8LWC;
        super.LJJJJJL();
        this.B = false;
        if (AwemeRawAdExtensions.LJIIJ(this.a.getAweme())) {
            AdALogHelper.LJIIIIZZ(this.A, "observe slidesPhotoPosition");
            Fragment fragment = this.a.getFragment();
            if (fragment != null) {
                IFeedSlidesPhotosVM feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
                this.D = feedSlidesPhotosVM;
                if (feedSlidesPhotosVM != null && (c1657820t8LWC = feedSlidesPhotosVM.wC()) != null) {
                    c1657820t8LWC.LIZ(fragment, this.E, true, AFLambdaS377S0000000_19.get$arr$(33));
                    return;
                }
                return;
            }
            return;
        }
        LJJLIIIJJIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.ad.feed.gesture.AdFeedGestureComponent$onTouchListener$1] */
    public AdFeedGestureComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = "AdFeedGesture";
        this.C = new C19BR(provider, this) { // from class: com.ss.android.ugc.aweme.ad.feed.gesture.AdFeedGestureComponent$onTouchListener$1
            public final Lazy LIZ;

            @Override // X.C19BR
            public void onViewPagerTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ((GestureDetectorCompat) this.LIZ.getValue()).onTouchEvent(event);
            }

            {
                this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(provider, this, 13));
            }
        };
        this.E = new AObjectS87S0200000_33(provider, this, 2);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        String str = this.A;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause ");
        sb.append(i);
        AdALogHelper.LJIIIIZZ(str, StringBuilderCache.release(sb));
        this.B = false;
    }
}
