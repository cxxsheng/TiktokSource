package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import X.AbstractC546470LOo;
import X.AbstractC551380Ld7;
import X.C0LO1;
import X.C0LOB;
import X.C0LOW;
import X.C1217320hfr;
import X.C1296630jjm;
import X.C1296640jjn;
import X.C1296650jjo;
import X.C1351360lA3;
import X.C1681590tkg;
import X.C1994307ko;
import X.C23459091a;
import X.C23460091b;
import X.C2387501IRl;
import X.C546160LNj;
import X.C546190LNm;
import X.C551150Lck;
import X.C551160Lcl;
import X.C551210Lcq;
import X.C551260Lcv;
import X.C551270Lcw;
import X.C551300Lcz;
import X.C551510LdK;
import X.C551520LdL;
import X.C562730LvQ;
import X.C564150Lxi;
import X.InterfaceC534800KrT;
import X.InterfaceC549570LaC;
import X.InterfaceC551280Lcx;
import X.InterfaceC551290Lcy;
import X.InterfaceC551310Ld0;
import X.InterfaceC551340Ld3;
import X.InterfaceC551800Ldn;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.comment.CommentWatermarkServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentWatermarkService;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.detail.ab.DetailWaterMaskExp;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouterKt;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.MobComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.enter.EnterAnimComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.enter.FakeCoverComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.exit.DragExitComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.exit.ExitAnimComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.data.DataObserverComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.navigation.BottomNavigationManager;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.navigation.TopNavigationManager;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.component.business.CommercializeComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.business.EnterProfileEventComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.business.HomePageComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.business.UGComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.business.comment.CommentComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.AwemeStatusComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.LongPressComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.PerfComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.PlayComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.ScreenAdaptionComponent;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.detail.ultra.config.style.DefaultTopNavigationStyle;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.ObjectHelperImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.SearchComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class UltraDetailFeedContextImpl extends C0LOB implements InterfaceC549570LaC, InterfaceC551280Lcx, InterfaceC551290Lcy, InterfaceC551800Ldn {
    public final /* synthetic */ ObjectHelperImpl b;
    public final NavigationParams c;
    public final Function2<C551160Lcl, NavigationParams, Unit> d;
    public final DetailFeedScene e;
    public FragmentActivity f;
    public final Lazy g;
    public Fragment h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9335m;
    public final Lazy n;
    public boolean o;
    public boolean p;
    public final Lazy q;
    public final Lazy r;

    @Override // X.InterfaceC551800Ldn
    public final <MODEL> MODEL LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (MODEL) this.b.LIZIZ(key);
    }

    @Override // X.InterfaceC551800Ldn
    public final void LJIIJ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.LJIIJ(value, key);
    }

    @Override // X.InterfaceC549570LaC
    public final Fragment getFragment() {
        return this.h;
    }

    @Override // X.InterfaceC549570LaC
    public final DetailFeedScene getScene() {
        return this.e;
    }

    @Override // X.InterfaceC549570LaC
    public final FeedParam LJJIL() {
        return Iw().d;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
        LJIL().finish();
    }

    @Override // X.InterfaceC549570LaC
    public final RepositoryComponent Fu0() {
        return (RepositoryComponent) this.j.getValue();
    }

    public final C551260Lcv LJIL() {
        return (C551260Lcv) this.q.getValue();
    }

    @Override // X.InterfaceC549570LaC
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final PageStateContextComponent Iw() {
        return (PageStateContextComponent) this.l.getValue();
    }

    @Override // X.InterfaceC549570LaC
    public final LifecycleCoroutineScope LLJIJIL() {
        return LifecycleOwnerKt.getLifecycleScope(getActivity());
    }

    @Override // X.InterfaceC549570LaC
    public final C546190LNm R90() {
        return Iw().LJJ();
    }

    @Override // X.InterfaceC549570LaC
    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity = this.f;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_activity");
            return null;
        }
        return fragmentActivity;
    }

    @Override // X.InterfaceC549570LaC
    public final List<C0LOB> getComponents() {
        return CollectionsKt___CollectionsKt.toList((ArrayList) this.i.getValue());
    }

    @Override // X.InterfaceC549570LaC
    public final C551150Lck getConfig() {
        return (C551150Lck) this.g.getValue();
    }

    @Override // X.InterfaceC549570LaC
    public final ViewContextComponent kV() {
        return (ViewContextComponent) this.k.getValue();
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return LJIL().onBackPressed();
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        Iterator<T> it = getComponents().iterator();
        while (it.hasNext()) {
            ((C0LOB) it.next()).LJIIZILJ();
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
        R90().onDestroyView();
        C551270Lcw c551270Lcw = (C551270Lcw) this.r.getValue();
        if (c551270Lcw != null) {
            c551270Lcw.onDestroyView();
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
        LJIL().onWindowFocusChanged(z);
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        LJIL().dispatchTouchEvent(ev);
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        LJIL().onConfigurationChanged(newConfig);
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        LJIL().onSaveInstanceState(outState);
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C551270Lcw c551270Lcw = (C551270Lcw) this.r.getValue();
        if (c551270Lcw != null) {
            c551270Lcw.LIZ(context);
        }
    }

    @Override // X.C0LOB
    public final void LJIJ(C1681590tkg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = getComponents().iterator();
        while (it.hasNext()) {
            ((C0LOB) it.next()).LJIJ(event);
        }
    }

    @Override // X.C0LOB
    public final void LJIJI(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Iterator<T> it = getComponents().iterator();
        while (it.hasNext()) {
            ((C0LOB) it.next()).LJIJI(pageName);
        }
    }

    public final void LJIJJ(C0LOB component) {
        Intrinsics.checkNotNullParameter(component, "component");
        ((ArrayList) this.i.getValue()).add(component);
        component.getClass();
        component.a = this;
        if (component.LJIILJJIL()) {
            EventBusWrapper.register(component);
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
        C551270Lcw c551270Lcw;
        if (this.o && (c551270Lcw = (C551270Lcw) this.r.getValue()) != null) {
            c551270Lcw.setUserVisibleHint(z);
        }
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(final Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.c.LJII.invoke(new InterfaceC551340Ld3(aweme) { // from class: X.0Ld1
            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }
        });
        Iterator<T> it = getComponents().iterator();
        while (it.hasNext()) {
            ((C0LOB) it.next()).LJIILLIIL(aweme);
        }
    }

    @Override // X.InterfaceC549570LaC
    public final <T extends C0LOB> T LZ(KClass<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.i.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getClass(), JvmClassMappingKt.getJavaClass((KClass) clazz))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0LOB)) {
            return null;
        }
        return (T) next;
    }

    @Override // X.InterfaceC549570LaC
    public final <T extends C0LOB> T XR0(KClass<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.i.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getClass(), JvmClassMappingKt.getJavaClass((KClass) clazz))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl.requiredComponent");
        return (T) next;
    }

    public final void LJIJJLI(FragmentActivity activity) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.p) {
            return;
        }
        this.f = activity;
        this.p = true;
        LJIL();
        PageStateContextComponent pageStateContextComponentIw = Iw();
        DetailFeedParam value = DetailFeedRouterKt.LIZ(getActivity()).getValue();
        if (value == null) {
            value = new FeedParam();
            C2387501IRl.LJII(value, getActivity().getIntent());
            value.setEventType(this.e.getValue());
            value.setPreviousPage(this.c.LIZIZ);
            value.setFrom(this.c.LIZIZ);
            if (value.getAid() == null) {
                C551510LdK c551510LdK = this.c.LIZJ;
                if (c551510LdK != null && (aweme = c551510LdK.LIZIZ) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                value.setAid(aid);
            }
        }
        pageStateContextComponentIw.getClass();
        pageStateContextComponentIw.d = value;
        C562730LvQ c562730LvQ = C1994307ko.b;
        FragmentActivity activity2 = getActivity();
        FeedParam feedParam = Iw().d;
        c562730LvQ.getClass();
        C562730LvQ.LIZIZ(activity2, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher
    public final <I extends InterfaceC534800KrT> void M70(I action, IDispatcher.EventType eventType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ((DispatcherViewModel) this.n.getValue()).M70(action, eventType);
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        R90().onViewCreated(view, bundle);
        C551270Lcw c551270Lcw = (C551270Lcw) this.r.getValue();
        if (c551270Lcw != null) {
            c551270Lcw.onViewCreated(view, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v86, types: [T, kotlin.Unit] */
    public UltraDetailFeedContextImpl(NavigationParams navigationParams, Function2<? super C551160Lcl, ? super NavigationParams, Unit> constructionConfigBuilder) {
        Intrinsics.checkNotNullParameter(navigationParams, "navigationParams");
        Intrinsics.checkNotNullParameter(constructionConfigBuilder, "constructionConfigBuilder");
        this.b = new ObjectHelperImpl();
        this.c = navigationParams;
        this.d = constructionConfigBuilder;
        this.e = navigationParams.LIZ;
        this.g = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 201));
        this.i = FeedDescExternalKt.LIZLLL(AFLambdaS310S0000000_13.get$arr$(78));
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 206));
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 207));
        this.l = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 205));
        this.f9335m = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailFeedSingletonCenter-");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = (LinkedHashMap) C564150Lxi.a;
        Object linkedHashMap2 = linkedHashMap.get(strRelease);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(strRelease, linkedHashMap2);
        }
        ((Map) linkedHashMap2).put("ultra_detail_feed_context", this);
        this.f9335m = strRelease;
        C551150Lck params = getConfig();
        Intrinsics.checkNotNullParameter(params, "params");
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.add(new PageStateContextComponent());
        listCreateListBuilder.add(new ViewContextComponent());
        listCreateListBuilder.add(new DataObserverComponent());
        listCreateListBuilder.add(params.LIZJ);
        listCreateListBuilder.add(new RepositoryComponent());
        listCreateListBuilder.add(new C551520LdL());
        listCreateListBuilder.add(new EnterAnimComponent());
        C551210Lcq c551210Lcq = params.LIZ.LJIIIIZZ;
        if (c551210Lcq.LIZ) {
            if (c551210Lcq.LIZJ) {
                listCreateListBuilder.add(new C1296630jjm());
            } else {
                listCreateListBuilder.add(new DragExitComponent());
            }
        }
        listCreateListBuilder.add(new ExitAnimComponent());
        InterfaceC551310Ld0 interfaceC551310Ld0 = params.LIZ.LJII;
        if (interfaceC551310Ld0 instanceof C551300Lcz) {
            C551300Lcz c551300Lcz = (C551300Lcz) interfaceC551310Ld0;
            c551300Lcz.getClass();
            ArrayList arrayList = new ArrayList();
            InterfaceC551310Ld0 interfaceC551310Ld02 = c551300Lcz.a;
            if (interfaceC551310Ld02 instanceof AbstractC551380Ld7) {
                arrayList.add(interfaceC551310Ld02);
            }
            InterfaceC551310Ld0 interfaceC551310Ld03 = c551300Lcz.b;
            if (interfaceC551310Ld03 instanceof AbstractC551380Ld7) {
                arrayList.add(interfaceC551310Ld03);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                listCreateListBuilder.add(it.next());
            }
        }
        listCreateListBuilder.add(new MobComponent());
        listCreateListBuilder.add(new ViewPagerFragmentComponent());
        listCreateListBuilder.add(new TopNavigationManager());
        listCreateListBuilder.add(new BottomNavigationManager());
        if (params.LIZ.LIZIZ) {
            listCreateListBuilder.add(new C546160LNj());
        }
        listCreateListBuilder.add(new LongPressComponent());
        if (params.LIZ.LIZJ) {
            listCreateListBuilder.add(new FakeCoverComponent());
        }
        listCreateListBuilder.add(new C0LOB() { // from class: X.0lA4
            public boolean b;

            @Override // X.C0LOB
            public final void LJIJ(C1681590tkg event) {
                Fragment fragment;
                View view;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullParameter(event, "event");
                if (((Boolean) DetailWaterMaskExp.LIZ.getValue()).booleanValue() && !this.b && (fragment = LJIILL().getFragment()) != null && (view = fragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f00)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    try {
                        CommentWatermarkService.LIZ.getClass();
                        CommentWatermarkServiceImpl.LIZIZ().LIZ(WatermarkVersion.smooth_watermark, LJIILL().getActivity(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        this.b = true;
                        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).isDetailFeedWaterMarkDebugOpen()) {
                            ColorDrawable colorDrawable = new ColorDrawable();
                            colorDrawable.setColor(-16711936);
                            colorDrawable.setAlpha(20);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setForeground(colorDrawable);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.com3.ext15.WaterMaskComponent", "sewat1mas", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "DetailWaterMark");
                    }
                }
            }
        });
        listCreateListBuilder.add(new C1351360lA3());
        listCreateListBuilder.add(new PlayComponent());
        listCreateListBuilder.add(new C1296640jjn());
        listCreateListBuilder.add(new C1296650jjo());
        listCreateListBuilder.add(new ScreenAdaptionComponent());
        listCreateListBuilder.add(new C1217320hfr());
        listCreateListBuilder.add(new PerfComponent());
        listCreateListBuilder.add(new PermissionComponent());
        listCreateListBuilder.add(new AwemeStatusComponent());
        listCreateListBuilder.add(new EnterProfileEventComponent());
        C0LOW c0low = params.LIZ.LIZLLL;
        Intrinsics.checkNotNullParameter(c0low, "<this>");
        if ((c0low instanceof DefaultTopNavigationStyle) && ((DefaultTopNavigationStyle) c0low).LIZIZ != DefaultTopNavigationStyle.SearchEntranceStyle.NONE) {
            listCreateListBuilder.add(new SearchComponent());
        }
        List<Object> listLJJI = PhotosService.LIZIZ.LJJI();
        if (listLJJI != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLJJI) {
                if ((obj instanceof C0LOB) && obj != null) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                listCreateListBuilder.add(it2.next());
            }
        }
        listCreateListBuilder.add(new HomePageComponent());
        listCreateListBuilder.add(new CommentComponent());
        listCreateListBuilder.add(new UGComponent());
        listCreateListBuilder.add(new C0LO1());
        listCreateListBuilder.add(new CommercializeComponent());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Iterator<T> it3 = params.LIZ.LJI.iterator();
        while (it3.hasNext()) {
            listCreateListBuilder.add(it3.next());
        }
        Iterator<T> it4 = params.LIZIZ.LJ.iterator();
        while (it4.hasNext()) {
            listCreateListBuilder.add(it4.next());
        }
        Iterator it5 = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder).iterator();
        while (it5.hasNext()) {
            LJIJJ((C0LOB) it5.next());
        }
        RepositoryComponent repositoryComponent = (RepositoryComponent) this.j.getValue();
        AbstractC546470LOo abstractC546470LOo = getConfig().LIZJ;
        repositoryComponent.getClass();
        Intrinsics.checkNotNullParameter(abstractC546470LOo, "<set-?>");
        repositoryComponent.b = abstractC546470LOo;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 202));
        this.q = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, CameraPositionSearchWaitTime.DEFAULT));
        this.r = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 204));
    }

    @Override // X.InterfaceC549570LaC
    public final <I extends InterfaceC534800KrT> Job y80(KClass<I> eventKClass, CoroutineDispatcher dispatcher, Function1<? super I, Unit> block) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        DispatcherViewModel dispatcherViewModel = (DispatcherViewModel) this.n.getValue();
        CoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(getActivity());
        dispatcherViewModel.getClass();
        String qualifiedName = eventKClass.getQualifiedName();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) dispatcherViewModel.a.getValue();
        Object objLIZ = concurrentHashMap.get(qualifiedName);
        if (objLIZ == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, (objLIZ = C23460091b.LIZ()))) != null) {
            objLIZ = objPutIfAbsent;
        }
        C23459091a c23459091a = (C23459091a) objLIZ;
        if (lifecycleScope == null) {
            lifecycleScope = ViewModelKt.getViewModelScope(dispatcherViewModel);
        }
        return BuildersKt__Builders_commonKt.launch$default(lifecycleScope, dispatcher, null, new DispatcherViewModel$observeEvent$1(c23459091a, block, null), 2, null);
    }
}
