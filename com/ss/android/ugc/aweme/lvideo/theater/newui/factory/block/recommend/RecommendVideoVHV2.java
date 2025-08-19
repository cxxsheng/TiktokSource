package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend;

import X.C099J;
import X.C09GZ;
import X.C09HB;
import X.C09HC;
import X.C09HD;
import X.C09L0;
import X.C1683170tnE;
import X.C1B93;
import X.C1B9A;
import X.C2383109Fi;
import X.C2383509Fm;
import X.C2384109Fs;
import X.C2384309Fu;
import X.C2385109Gc;
import X.C2392609Iz;
import X.C829960WaN;
import android.text.TextUtils;
import android.util.Range;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.InfoPanelModuleV2Kt;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class RecommendVideoVHV2 extends C09L0 implements C1B93, OIDisplayListener, ByteXGenericLifecycleObserver {
    public static final C2385109Gc s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f11150t;
    public static final TrackUtils.Module u;
    public static final TrackUtils.Module v;
    public final Fragment e;
    public final C1683170tnE<RecommendVideoVHV2, RecommendVideoPresenterV2> f;
    public final Function1<String, Unit> g;
    public final C2383109Fi h;
    public C09HC i;
    public boolean j;
    public final C2392609Iz k;
    public final C2392609Iz l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f11151m;
    public Job n;
    public String o;
    public EntFeedItemType p;
    public C2384309Fu q;
    public C2384109Fs r;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.01f;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.C09L0
    public final void onViewRecycled() throws JSONException {
        this.f.LIZJ();
        C09HC c09hc = this.i;
        if (c09hc != null) {
            c09hc.LIZ();
        }
        this.i = null;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String aid;
        Aweme aweme = this.f11151m;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return aid;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String aid;
        Aweme aweme = this.f11151m;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return String.valueOf(hashCode());
        }
        return aid;
    }

    public final HolderRootVM j2() {
        try {
            C2383109Fi c2383109Fi = this.h;
            return (HolderRootVM) new ViewModelProvider(c2383109Fi, c2383109Fi.c).get(HolderRootVM.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.fac.blo.rec2.rec75", "gholroovm", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.09Gc] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecommendVideoVHV2.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecommendVideoVHV2.class, "pageVM", "getPageVM()Lcom/ss/android/ugc/aweme/lvideo/theater/TheaterPageVM;", 0);
        Reflection.property1(propertyReference1Impl2);
        f11150t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        s = new Object() { // from class: X.09Gc
        };
        u = TrackUtils.Module.MAIN_RECOMMEND_V2;
        v = TrackUtils.Module.Recommend;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() throws JSONException {
        if (this.e.getHost() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.e.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.h);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.f.LIZJ();
        C09HC c09hc = this.i;
        if (c09hc != null) {
            c09hc.LIZ();
        }
        this.i = null;
    }

    public final void i2() {
        if (this.e.getHost() != null && !this.j) {
            this.j = true;
            FragmentTransaction fragmentTransactionBeginTransaction = this.e.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(this.h, "RecommendVideoVHV2");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.q = new C2384309Fu(false, contextState);
        HolderRootVM holderRootVMJ2 = j2();
        if (holderRootVMJ2 != null) {
            C2384309Fu focusState = this.q;
            Intrinsics.checkNotNullParameter(focusState, "focusState");
            holderRootVMJ2.d.setValue(focusState);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.r = new C2384109Fs(true, contextState);
        HolderRootVM holderRootVMJ2 = j2();
        if (holderRootVMJ2 != null) {
            C2384109Fs displayState = this.r;
            Intrinsics.checkNotNullParameter(displayState, "displayState");
            holderRootVMJ2.g.setValue(displayState);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        String aid;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        this.q = new C2384309Fu(true, contextState);
        HolderRootVM holderRootVMJ2 = j2();
        if (holderRootVMJ2 != null) {
            C2384309Fu focusState = this.q;
            Intrinsics.checkNotNullParameter(focusState, "focusState");
            holderRootVMJ2.d.setValue(focusState);
        }
        Aweme aweme = this.f11151m;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            this.g.invoke(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        if (!this.e.isAdded()) {
            return;
        }
        this.r = new C2384109Fs(true, contextState);
        HolderRootVM holderRootVMJ2 = j2();
        if (holderRootVMJ2 != null) {
            C2384109Fs displayState = this.r;
            Intrinsics.checkNotNullParameter(displayState, "displayState");
            holderRootVMJ2.g.setValue(displayState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce A[PHI: r3
      0x00ce: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String), (r3v6 java.lang.String) binds: [B:60:0x00cb, B:40:0x008b, B:42:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d2 A[PHI: r1 r3
      0x00d2: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v9 java.lang.String), (r1v9 java.lang.String) binds: [B:63:0x00cf, B:45:0x0095, B:47:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String), (r3v5 java.lang.String) binds: [B:63:0x00cf, B:45:0x0095, B:47:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k2(com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoVHV2 r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoVHV2.k2(com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoVHV2, java.lang.String):void");
    }

    public final void h2(C2383509Fm data, String str) {
        String aid;
        String aid2;
        TheaterPageVM theaterPageVM;
        HolderRootVM holderRootVMJ2;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        this.itemView.setKeepScreenOn(true);
        i2();
        C09HC c09hc = this.i;
        if (c09hc != null) {
            c09hc.LIZ();
        }
        C09HC c09hc2 = new C09HC(this.e);
        this.i = c09hc2;
        C09HD c09hd = c09hc2.b;
        c09hd.getClass();
        c09hd.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        c09hd.handleLifecycleEvent(Lifecycle.Event.ON_START);
        data.h = this.h;
        data.i = this.e;
        data.j = this.i;
        C2384109Fs c2384109Fs = this.r;
        Intrinsics.checkNotNullParameter(c2384109Fs, "<set-?>");
        data.e = c2384109Fs;
        C2384309Fu c2384309Fu = this.q;
        Intrinsics.checkNotNullParameter(c2384309Fu, "<set-?>");
        data.f = c2384309Fu;
        this.p = data.a;
        this.o = str;
        this.f11151m = data.b;
        C09HC c09hc3 = this.i;
        if (c09hc3 != null && (holderRootVMJ2 = j2()) != null && (mutableLiveData = holderRootVMJ2.b) != null) {
            mutableLiveData.observe(c09hc3, new C099J(new ALambdaS888S0100000_4(this, 555)));
        }
        UrlModel urlModelLIZ = data.LIZ();
        if (urlModelLIZ != null && (theaterPageVM = (TheaterPageVM) this.l.LIZIZ(f11150t[1])) != null) {
            this.n = InfoPanelModuleV2Kt.LIZ(this, LifecycleOwnerKt.getLifecycleScope(this.e), theaterPageVM, urlModelLIZ);
        }
        this.f.LIZ(data);
        AwemeService.LJIJI().LLIIIZ(this.f11151m);
        Aweme aweme = this.f11151m;
        String aid3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
            Aweme aweme2 = this.f11151m;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            Intrinsics.checkNotNull(aid2);
            if (iRelatedVideoServiceLIZ.LJIILL(aid2) == null) {
                IRelatedVideoService iRelatedVideoServiceLIZ2 = RelatedVideoServiceImpl.LIZ();
                Aweme aweme3 = this.f11151m;
                if (aweme3 != null) {
                    aid3 = aweme3.getAid();
                }
                Intrinsics.checkNotNull(aid3);
                Aweme aweme4 = this.f11151m;
                Intrinsics.checkNotNull(aweme4);
                iRelatedVideoServiceLIZ2.LJJIZ(0L, aweme4, aid3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendVideoVHV2(Fragment parentPagerFragment, C1683170tnE<RecommendVideoVHV2, RecommendVideoPresenterV2> playerContext, Function1<? super String, Unit> onFocused, C09GZ c09gz) {
        Lifecycle lifecycle;
        super(playerContext.LIZIZ.rootView());
        Intrinsics.checkNotNullParameter(parentPagerFragment, "parentPagerFragment");
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        this.e = parentPagerFragment;
        this.f = playerContext;
        this.g = onFocused;
        this.h = new C2383109Fi(0);
        playerContext.LIZJ = this;
        FragmentActivity activity = parentPagerFragment.getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        i2();
        this.k = new C2392609Iz(new ALambdaS279S0300000_4(parentPagerFragment, new ALambdaS835S0100000_4(parentPagerFragment, 570), (Function0) null, 31));
        this.l = new C2392609Iz(new ALambdaS279S0300000_4(parentPagerFragment, new ALambdaS835S0100000_4(parentPagerFragment, 570), (Function0) null, 32));
        this.p = EntFeedItemType.UNKNOWN;
        this.q = new C2384309Fu(0);
        this.r = new C2384109Fs(0);
    }
}
