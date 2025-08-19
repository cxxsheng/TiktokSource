package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import X.C0Z6I;
import X.C0ZHL;
import X.C0ZHW;
import X.C1165780gKj;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C894710Ywc;
import X.C898510Z6o;
import X.C938603ev;
import X.InterfaceC887880Ylb;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchExperienceLynxAsyncRender;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchExperienceLynxAsyncRenderCachalotTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.ExpDiggModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ExpCachalotFeedViewModule extends C0Z6I {
    public InterfaceC887880Ylb<?, C898510Z6o> v;
    public ExpDiggModule w;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final CachalotAsyncConfig<FeedStructModel> Xg() {
        if (((SearchExperienceLynxAsyncRender.Config) SearchExperienceLynxAsyncRender.LIZIZ.getValue()).getEnable() && ((Boolean) SearchExperienceLynxAsyncRenderCachalotTrigger.LIZ.getValue()).booleanValue()) {
            return new CachalotAsyncConfig<>(new C2295561EmV(AFLambdaS482S0000000_21.get$arr$(5), new C894710Ywc() { // from class: X.0Yr8
                @Override // X.C894710Ywc, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return 60L;
                }

                @Override // X.C894710Ywc
                public final int LJII() {
                    Integer maxPreloadCount = ((SearchExperienceLynxAsyncRender.Config) SearchExperienceLynxAsyncRender.LIZIZ.getValue()).getMaxPreloadCount();
                    if (maxPreloadCount != null) {
                        return maxPreloadCount.intValue();
                    }
                    return 2;
                }
            }, new C2295541EmT("experience"), false, false, 50), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void U0(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        BtmSDK.INSTANCE.registerPageInstance(moduleContext.LIZIZ, "a1128.b4038", true);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Fragment fragment = moduleContext.LIZIZ;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment");
        ((TabSearchModuleFeedFragment) fragment).A = C1165780gKj.LJIIIZ;
        EventBusWrapper.register(this);
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        this.v = (InterfaceC887880Ylb) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof ExpDiggModule)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof ExpDiggModule)) {
            next2 = null;
        }
        this.w = (ExpDiggModule) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof C0ZHW)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        boolean z = next3 instanceof C0ZHW;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1 A[PHI: r2
      0x00d1: PHI (r2v11 int) = (r2v10 int), (r2v14 int) binds: [B:69:0x00ce, B:33:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r10) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.ExpCachalotFeedViewModule.onVideoEvent(X.19e5):void");
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        ViewGroup.LayoutParams layoutParams = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Y0(context2, view);
        if (fragment != null && (context = fragment.getContext()) != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary);
            View view2 = fragment.getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z2u);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = (int) C938603ev.LIZ(372);
                        layoutParams = layoutParams2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 16777215 & iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
    }
}
