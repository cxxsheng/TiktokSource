package com.ss.android.ugc.aweme.feed.component;

import X.C03ID;
import X.C03IG;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import X.InterfaceC2195308c8;
import X.InterfaceC2287261EXx;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class RigDetectSlideComponent extends AbsFeedComponent {
    public int j;
    public boolean k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RigDetectSlideComponent";
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent$onViewCreated$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass4(Object obj) {
            super(0, obj, RigDetectSlideComponent.class, "checkIsCleanModeOn", "checkIsCleanModeOn()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Fragment fragment;
            VideoItemParams videoItemParams;
            VideoItemParams videoItemParams2;
            AbsFeedComponent absFeedComponent = (AbsFeedComponent) this.receiver;
            absFeedComponent.getClass();
            CleanModeService cleanModeService = CleanModeService.INSTANCE;
            IFeedViewHolder currentViewHolderP = absFeedComponent.a.getCurrentViewHolderP();
            String eventType = null;
            if (currentViewHolderP != null && (videoItemParams2 = currentViewHolderP.getVideoItemParams()) != null) {
                fragment = videoItemParams2.fragment;
            } else {
                fragment = null;
            }
            IFeedViewHolder currentViewHolderP2 = absFeedComponent.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null && (videoItemParams = currentViewHolderP2.getVideoItemParams()) != null) {
                eventType = videoItemParams.getEventType();
            }
            return Boolean.valueOf(cleanModeService.isCleanModeOn(fragment, eventType));
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent$onViewCreated$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Integer> {
        public AnonymousClass2(Object obj) {
            super(0, obj, RigDetectSlideComponent.class, "getCurrentPosition", "getCurrentPosition()I", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Integer numValueOf;
            int iLJIJ;
            VideoItemParams videoItemParams;
            VideoItemParams videoItemParams2;
            AbsFeedComponent absFeedComponent = (AbsFeedComponent) this.receiver;
            absFeedComponent.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentPosition: ");
            IFeedViewHolder currentViewHolderP = absFeedComponent.a.getCurrentViewHolderP();
            if (currentViewHolderP != null && (videoItemParams2 = currentViewHolderP.getVideoItemParams()) != null) {
                numValueOf = Integer.valueOf(videoItemParams2.LJIJ());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            IFeedViewHolder currentViewHolderP2 = absFeedComponent.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null && (videoItemParams = currentViewHolderP2.getVideoItemParams()) != null) {
                iLJIJ = videoItemParams.LJIJ();
            } else {
                iLJIJ = -1;
            }
            return Integer.valueOf(iLJIJ);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent$onViewCreated$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Rect> {
        public AnonymousClass3(Object obj) {
            super(0, obj, RigDetectSlideComponent.class, "getKeyViewLocation", "getKeyViewLocation()Landroid/graphics/Rect;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Rect invoke() {
            View rootView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            VideoItemParams videoItemParams;
            InterfaceC2195308c8 interfaceC2195308c8;
            IFeedViewHolder currentViewHolderP = ((AbsFeedComponent) this.receiver).a.getCurrentViewHolderP();
            if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (interfaceC2195308c8 = videoItemParams.mFeedUGView) != null) {
                rootView = interfaceC2195308c8.getRootView();
            } else {
                rootView = null;
            }
            Rect rect = new Rect(-1, -1, -1, -1);
            if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.user_avatar)) != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                int i = iArr[0];
                return new Rect(i, iArr[1], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() + i, iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
            }
            return rect;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent$onViewCreated$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass1(Object obj) {
            super(0, obj, RigDetectSlideComponent.class, "isFreezeDetectorCanCheck", "isFreezeDetectorCanCheck()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            RigDetectSlideComponent rigDetectSlideComponent = (RigDetectSlideComponent) this.receiver;
            boolean z = false;
            if (rigDetectSlideComponent.j <= 3) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tag", "is_first_feed");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("FreezeDetector", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "isFreezeDetectorCanCheck", "()Z", "0");
            } else if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("tag", "internet_error");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("FreezeDetector", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "isFreezeDetectorCanCheck", "()Z", "0");
            } else if (rigDetectSlideComponent.a.feedPlayerContext().LJIJ()) {
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("tag", "vedio_is_pause");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("FreezeDetector", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "isFreezeDetectorCanCheck", "()Z", "0");
            } else if (!C21629519e6.LJJJIL(rigDetectSlideComponent.getCurrentAweme()) && !C21629519e6.LJJJJI(rigDetectSlideComponent.getCurrentAweme())) {
                z = true;
            } else {
                EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder4.appendParam("tag", "vedio_is_photo(s)");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("FreezeDetector", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "com.ss.android.ugc.aweme.feed.component.RigDetectSlideComponent", "isFreezeDetectorCanCheck", "()Z", "0");
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigDetectSlideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Object objInvoke;
        C03ID c03id;
        Object objInvoke2;
        Object objInvoke3;
        Object objInvoke4;
        Object objInvoke5;
        Object objInvoke6;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(C03ID.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof C03ID)) {
                objInvoke = null;
            }
            C03ID c03id2 = (C03ID) objInvoke;
            if (c03id2 == null || !c03id2.JudgeFreezeScreenDectorIsEnable() || this.k) {
                return;
            }
            this.k = true;
            try {
                Function0<Object> function02 = C03IG.LIZ.get(C03ID.class);
                if (function02 != null) {
                    objInvoke6 = function02.invoke();
                } else {
                    objInvoke6 = null;
                }
                if (!(objInvoke6 instanceof C03ID)) {
                    objInvoke6 = null;
                }
                c03id = (C03ID) objInvoke6;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.com3.RigDetectSlideComponent", "setRectChecker", "java/lang/Throwable", ProfileManager.VERSION);
                c03id = null;
            }
            if (c03id != null) {
                c03id.setFreezeDetectorLocationChecker("hotPage", AFLambdaS297S0000000_1.get$arr$(292));
            }
            try {
                Function0<Object> function03 = C03IG.LIZ.get(C03ID.class);
                if (function03 != null) {
                    objInvoke5 = function03.invoke();
                } else {
                    objInvoke5 = null;
                }
                if (!(objInvoke5 instanceof C03ID)) {
                    objInvoke5 = null;
                }
                C03ID c03id3 = (C03ID) objInvoke5;
                if (c03id3 != null) {
                    c03id3.setIsFreezeDetectorCanCheck("hotPage", new AnonymousClass1(this));
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.com3.RigDetectSlideComponent", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                Function0<Object> function04 = C03IG.LIZ.get(C03ID.class);
                if (function04 != null) {
                    objInvoke4 = function04.invoke();
                } else {
                    objInvoke4 = null;
                }
                if (!(objInvoke4 instanceof C03ID)) {
                    objInvoke4 = null;
                }
                C03ID c03id4 = (C03ID) objInvoke4;
                if (c03id4 != null) {
                    c03id4.getCurrentPosition(new AnonymousClass2(this));
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.f.com3.RigDetectSlideComponent", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                Function0<Object> function05 = C03IG.LIZ.get(C03ID.class);
                if (function05 != null) {
                    objInvoke3 = function05.invoke();
                } else {
                    objInvoke3 = null;
                }
                if (!(objInvoke3 instanceof C03ID)) {
                    objInvoke3 = null;
                }
                C03ID c03id5 = (C03ID) objInvoke3;
                if (c03id5 != null) {
                    c03id5.getKeyViewLocation("hotPage", new AnonymousClass3(this));
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.f.com3.RigDetectSlideComponent", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                Function0<Object> function06 = C03IG.LIZ.get(C03ID.class);
                if (function06 != null) {
                    objInvoke2 = function06.invoke();
                } else {
                    objInvoke2 = null;
                }
                if (!(objInvoke2 instanceof C03ID)) {
                    objInvoke2 = null;
                }
                C03ID c03id6 = (C03ID) objInvoke2;
                if (c03id6 != null) {
                    c03id6.setIsCleanModeOn(new AnonymousClass4(this));
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.f.com3.RigDetectSlideComponent", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
            if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                verticalViewPagerLJFF.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.03IE
                    @Override // X.InterfaceC2287261EXx
                    public final /* synthetic */ void RR() {
                    }

                    @Override // X.InterfaceC2287261EXx
                    public final /* synthetic */ void onCurrentPageDataChanged() {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final /* synthetic */ void onPageSelected(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        VideoItemParams videoItemParams;
                        InterfaceC2195308c8 interfaceC2195308c8;
                        final View rootView;
                        RigDetectSlideComponent rigDetectSlideComponent = this.a;
                        int i2 = rigDetectSlideComponent.j;
                        if (i2 < 5) {
                            i2++;
                        }
                        rigDetectSlideComponent.j = i2;
                        if (i == 0) {
                            IFeedViewHolder currentViewHolderP = rigDetectSlideComponent.a.getCurrentViewHolderP();
                            if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (interfaceC2195308c8 = videoItemParams.mFeedUGView) != null && (rootView = interfaceC2195308c8.getRootView()) != null) {
                                TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.03IF
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Object objInvoke7;
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.user_avatar);
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x1__res_0x7f0a9cee);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                            int[] iArr = new int[2];
                                            int[] iArr2 = new int[2];
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iArr2);
                                            if (iArr[0] > 0 && iArr[1] > 0 && iArr2[0] > 0 && iArr2[1] > 0) {
                                                try {
                                                    Function0<Object> function07 = C03IG.LIZ.get(C03ID.class);
                                                    if (function07 != null) {
                                                        objInvoke7 = function07.invoke();
                                                    } else {
                                                        objInvoke7 = null;
                                                    }
                                                    if (!(objInvoke7 instanceof C03ID)) {
                                                        objInvoke7 = null;
                                                    }
                                                    C03ID c03id7 = (C03ID) objInvoke7;
                                                    if (c03id7 != null) {
                                                        int i3 = iArr[0];
                                                        c03id7.setFreezeScreenRectValue("hotPage", new Rect(i3, iArr[1], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() + i3, iArr2[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight()));
                                                    }
                                                } catch (Throwable th6) {
                                                    CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.f.com3.RigDetectSlideComponent$getPageRect$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                }
                                            }
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        rigDetectSlideComponent.getClass();
                    }
                });
            }
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.f.com3.RigDetectSlideComponent", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
