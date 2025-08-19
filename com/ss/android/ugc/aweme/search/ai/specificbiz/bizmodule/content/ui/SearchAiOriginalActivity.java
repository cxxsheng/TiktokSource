package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.ui;

import X.AbstractC21647719h2;
import X.C08ZI;
import X.C0LNI;
import X.C0XE4;
import X.C1068390dne;
import X.C1190750gz0;
import X.C1191840h0l;
import X.C1200500hEj;
import X.C1204920hLr;
import X.C1226430huY;
import X.C1226440huZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19UB;
import X.C2209221BRt;
import X.C841900Wtd;
import X.C901100ZGn;
import X.InterfaceC1226460hub;
import X.InterfaceC1296730jjw;
import X.InterfaceC2209461BSr;
import X.InterfaceC2354961H0h;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.settings.SearchAiOriginalInteractOptimize;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.viewpager.SearchFragmentViewPager;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class SearchAiOriginalActivity extends C0XE4 implements InterfaceC2209461BSr, C0LNI {
    public C1068390dne a;
    public C1204920hLr b;
    public long c;
    public String d;
    public Aweme e;
    public C901100ZGn f;
    public SearchFragmentViewPager g;
    public C1226430huY h;
    public C1226440huZ i;
    public C2209221BRt k;
    public AbstractC21647719h2 l;

    /* renamed from: m, reason: collision with root package name */
    public int f12019m;
    public List<? extends InterfaceC1226460hub> j = CollectionsKt__CollectionsKt.emptyList();
    public final String n = "SearchAiContentActivity";

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return null;
    }

    @Override // X.C0LNI
    public final InterfaceC1296730jjw getHelper() {
        return this.i;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0XE4
    public final int getLayout() {
        boolean zBooleanValue = ((Boolean) SearchAiOriginalInteractOptimize.LIZ.getValue()).booleanValue();
        boolean zLIZ = SearchAiOriginalInteractOptimize.LIZ();
        if (zBooleanValue) {
            if (!zLIZ) {
                return R.layout.__res_0x7f0d015a;
            }
            return R.layout.__res_0x7f0d015b;
        }
        if (zLIZ) {
            return R.layout.__res_0x7f0d015c;
        }
        return R.layout.__res_0x7f0d0159;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws Resources.NotFoundException {
        SearchFragmentViewPager searchFragmentViewPager;
        if (SearchAiOriginalInteractOptimize.LIZ() && this.f12019m == 1 && (searchFragmentViewPager = this.g) != null) {
            searchFragmentViewPager.LJJJ(0, true);
            return;
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this)) {
            return;
        }
        if (this.e != null) {
            C08ZI.LIZLLL();
        }
        C1068390dne c1068390dne = this.a;
        if (c1068390dne == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicVM");
            c1068390dne = null;
        }
        c1068390dne.getClass();
        c1068390dne.f.setValue("system_back");
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.ui.SearchAiOriginalActivity", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_content_ui_SearchAiOriginalActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.ui.SearchAiOriginalActivity", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_content_ui_SearchAiOriginalActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        int i;
        if (SearchAiOriginalInteractOptimize.LIZ()) {
            StatusBarUtils.setTransparentSystemUI(this);
            StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
            return;
        }
        if (C1190750gz0.LIZLLL()) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.__res_0x7f06013d;
        }
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C1204920hLr c1204920hLr = null;
        if (isFinishing()) {
            C1200500hEj.LIZIZ(this.n, "onDestroy: 当前为正常退出");
            Aweme aweme = this.e;
            if (aweme != null) {
                String str = this.d;
                C1068390dne c1068390dne = this.a;
                if (c1068390dne == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                    c1068390dne = null;
                }
                LogPbBean logPbBean = c1068390dne.i;
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.c);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                C08ZI.LIZ(eventMapBuilderNewBuilder, str, aweme, logPbBean);
                eventMapBuilderNewBuilder.appendParam("duration", iCurrentTimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("original_page_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "mobOriginalPageExitEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/LogPbBean;I)V", "0");
                String str2 = this.d;
                C1068390dne c1068390dne2 = this.a;
                if (c1068390dne2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                    c1068390dne2 = null;
                }
                LogPbBean logPbBean2 = c1068390dne2.i;
                int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - this.c);
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("page_name", "ai_chat_original_page");
                eventMapBuilderNewBuilder2.appendParam("duration", iCurrentTimeMillis2);
                C08ZI.LIZ(eventMapBuilderNewBuilder2, str2, aweme, logPbBean2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("play_time", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "mobPlayTimeEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/LogPbBean;I)V", "0");
            }
        }
        EventBusWrapper.unregister(this);
        C1204920hLr c1204920hLr2 = this.b;
        if (c1204920hLr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiOriginalPageDataVM");
        } else {
            c1204920hLr = c1204920hLr2;
        }
        c1204920hLr.a = false;
        super.onDestroy();
    }

    @Subscribe
    public final void onAwemeDeleted(DeleteAwemeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1200500hEj.LIZIZ(this.n, "接收到了dislike的事件");
        ISearchAiService iSearchAiServiceLIZ = C1191840h0l.LIZ();
        if (iSearchAiServiceLIZ != null && iSearchAiServiceLIZ.LJLLLL(event.LIZ)) {
            EventBusWrapper.post(new C19UB(29, event.LIZ));
            C1068390dne c1068390dne = this.a;
            if (c1068390dne == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                c1068390dne = null;
            }
            c1068390dne.getClass();
            c1068390dne.f.setValue("delete");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareUpdateEvent(IMFakeWriteAwemeShareCountEvent iMFakeWriteAwemeShareCountEvent) {
        C1200500hEj.LIZIZ(this.n, "接收到了分享成功的事件");
        C1068390dne c1068390dne = null;
        if (iMFakeWriteAwemeShareCountEvent != null && iMFakeWriteAwemeShareCountEvent.getAid() != null) {
            int addCount = iMFakeWriteAwemeShareCountEvent.getAddCount();
            C1068390dne c1068390dne2 = this.a;
            if (c1068390dne2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
            } else {
                c1068390dne = c1068390dne2;
            }
            c1068390dne.d.setValue(Integer.valueOf(addCount));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03a6  */
    /* JADX WARN: Type inference failed for: r8v12, types: [X.0huZ] */
    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r25) throws java.lang.NoSuchMethodException, android.content.res.Resources.NotFoundException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.ui.SearchAiOriginalActivity.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchAiOriginalActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(String str, final boolean z) {
        if (!z) {
            return;
        }
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(str);
        if (c841900WtdLIZIZ == null) {
            return;
        }
        SwipeDismissFrameLayout swipeDismissFrameLayout = (SwipeDismissFrameLayout) findViewById(R.id.acd);
        swipeDismissFrameLayout.setEnableSwipeDismiss(true);
        swipeDismissFrameLayout.setEnableDragDown(true);
        swipeDismissFrameLayout.setDismissMinDragWidthRatio(0.25f);
        findViewById(R.id.wul);
        final DuxImageView duxImageView = (DuxImageView) findViewById(R.id.wuk);
        final View viewFindViewById = findViewById(R.id.giw);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        swipeDismissFrameLayout.LIZIZ(this, c841900WtdLIZIZ);
        Bitmap bitmap = c841900WtdLIZIZ.LJ;
        if (bitmap != null && !bitmap.isRecycled()) {
            duxImageView.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ.LJ));
        }
        swipeDismissFrameLayout.LIZ(new InterfaceC2354961H0h() { // from class: X.0huS
            @Override // X.InterfaceC2354961H0h
            public final void LIZ(SwipeDismissFrameLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                layout.getIsDragDown();
            }

            @Override // X.InterfaceC2354961H0h
            public final void LIZIZ(SwipeDismissFrameLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                viewFindViewById.setAlpha(0.0f);
            }

            @Override // X.InterfaceC2354961H0h
            public final boolean LIZLLL(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                return !z;
            }

            @Override // X.InterfaceC2354961H0h
            public final void LIZJ(SwipeDismissFrameLayout layout, float f) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                viewFindViewById.setAlpha(1.0f - f);
            }

            @Override // X.InterfaceC2354961H0h
            public final void LJ(SwipeDismissFrameLayout layout, boolean z2) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                if (!z2) {
                    duxImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                    }
                    duxImageView.setAlpha(1.0f);
                    duxImageView.setScaleX(1.0f);
                    duxImageView.setScaleY(1.0f);
                    duxImageView.setVisibility(0);
                    C1068390dne c1068390dne = this.a;
                    if (c1068390dne == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                        c1068390dne = null;
                    }
                    c1068390dne.getClass();
                    c1068390dne.f.setValue("drag");
                    return;
                }
                this.finish();
                this.overridePendingTransition(0, 0);
            }
        });
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean Da(Bundle args, String to) throws Resources.NotFoundException {
        C1226430huY c1226430huY;
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(args, "args");
        int i = 0;
        boolean z = args.getBoolean("checkShowing", false);
        boolean z2 = args.getBoolean("smoothScroll", false);
        if (z) {
            AbstractC21647719h2 abstractC21647719h2 = this.l;
            if (abstractC21647719h2 == null || abstractC21647719h2.isCurrentPager(to)) {
                return false;
            }
            C1226430huY c1226430huY2 = this.h;
            if (c1226430huY2 != null) {
                List<? extends InterfaceC1226460hub> list = c1226430huY2.e;
                if (list == null || ((list instanceof Collection) && list.isEmpty())) {
                    abstractC21647719h2.setShowPage(to);
                } else {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (TextUtils.equals(to, ((InterfaceC1226460hub) it.next()).getName())) {
                            break;
                        }
                    }
                    abstractC21647719h2.setShowPage(to);
                }
            }
        }
        SearchFragmentViewPager searchFragmentViewPager = this.g;
        if (searchFragmentViewPager == null || (c1226430huY = this.h) == null) {
            return false;
        }
        List<? extends InterfaceC1226460hub> list2 = c1226430huY.e;
        if (list2 != null) {
            Iterator<? extends InterfaceC1226460hub> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (TextUtils.equals(to, it2.next().getName())) {
                    break;
                }
                i++;
            }
            i = -1;
        } else {
            i = -1;
        }
        searchFragmentViewPager.LJJJ(i, z2);
        return true;
    }
}
