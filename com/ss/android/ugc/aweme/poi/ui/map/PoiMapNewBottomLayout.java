package com.ss.android.ugc.aweme.poi.ui.map;

import X.AnonymousClass1610;
import X.C0XNL;
import X.C160F;
import X.C1911010zii;
import X.C1911340zjF;
import X.C19911712oi;
import X.InterfaceC207486160z;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiMapNewBottomLayout extends FrameLayout implements InterfaceC207486160z {
    public Map<Integer, View> a;
    public final Lazy b;
    public Function2<? super Integer, ? super Integer, Unit> c;
    public final int d;
    public final int e;
    public AnonymousClass1610 f;
    public final int g;
    public final int h;
    public final CustomBottomBehavior<FrameLayout> i;
    public int j;
    public boolean k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11767m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f11768t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;

    @Override // X.InterfaceC207486160z
    public final void I21() {
        LJ();
    }

    @Override // X.InterfaceC207486160z
    public final void eZ0() {
        AnonymousClass1610 anonymousClass1610 = this.f;
        if (anonymousClass1610 != null) {
            anonymousClass1610.LLLLZIL();
        }
        CustomBottomBehavior<FrameLayout> customBottomBehavior = this.i;
        if (customBottomBehavior != null) {
            customBottomBehavior.d = 1;
        }
    }

    public final C160F getMapModel() {
        return (C160F) this.b.getValue();
    }

    public final boolean getHasHotPoiAweme() {
        MutableLiveData<PoiDetail> mutableLiveData;
        PoiDetail value;
        C160F mapModel = getMapModel();
        boolean z = false;
        if (mapModel != null && (mutableLiveData = mapModel.f) != null && (value = mutableLiveData.getValue()) != null && value.aroundHotPoiCount == 0) {
            z = true;
        }
        return !z;
    }

    public final void LJ() {
        this.x = true;
        this.s = LIZJ(true);
        LIZ(R.id.ts5).setVisibility(8);
        if (this.j == 4) {
            CustomBottomBehavior<FrameLayout> customBottomBehavior = this.i;
            if (customBottomBehavior != null) {
                customBottomBehavior.LJIIZILJ(this.s, true);
            }
            AnonymousClass1610 anonymousClass1610 = this.f;
            if (anonymousClass1610 != null) {
                anonymousClass1610.LLLLZIL();
            }
            CustomBottomBehavior<FrameLayout> customBottomBehavior2 = this.i;
            if (customBottomBehavior2 != null) {
                customBottomBehavior2.d = 3;
            }
            LIZIZ();
            return;
        }
        this.k = true;
    }

    public final void LIZLLL() {
        boolean z;
        if (AccountProxyService.userService().getHMRegion().LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!SimpleLocationHelper.Companion.isLocationEnabled() && !z) {
            LIZ(R.id.s_b_res_0x7f0a7edc).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.s_a_res_0x7f0a7edb), new ACListenerS40S0100000_2(this, 3431));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.s_v), new ACListenerS49S0100000_12(this, 46));
            return;
        }
        LIZ(R.id.s_b_res_0x7f0a7edc).setVisibility(8);
    }

    public final void LIZIZ() {
        boolean z;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        if (LIZ(R.id.s_b_res_0x7f0a7edc).getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ViewGroup.LayoutParams layoutParams3 = LIZ(R.id.s_b_res_0x7f0a7edc).getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.bottomMargin = this.s + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                View viewLIZ = LIZ(R.id.s_b_res_0x7f0a7edc);
                if (viewLIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams2);
                }
            }
        }
        if (LIZ(R.id.ttr).getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams4 = LIZ(R.id.ttr).getLayoutParams();
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.bottomMargin = this.s + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                View viewLIZ2 = LIZ(R.id.ttr);
                if (viewLIZ2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, layoutParams);
                }
            }
            if (LIZ(R.id.s_b_res_0x7f0a7edc).getVisibility() == 0) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.160u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LIZ(R.id.s_b_res_0x7f0a7edc).getRight() + 20 >= this.a.LIZ(R.id.ttr).getLeft()) {
                            this.a.LIZ(R.id.tts).setVisibility(8);
                        }
                    }
                });
            } else {
                LIZ(R.id.tts).setVisibility(0);
            }
        }
    }

    public final int LIZJ(boolean z) {
        int i;
        int i2;
        if (z) {
            i = this.f11767m;
            i2 = this.p;
        } else {
            i = this.l + this.f11767m;
            i2 = this.q;
        }
        int i3 = i + i2;
        this.u = i3 - this.s;
        return i3;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.map.PoiMapNewBottomLayout", "com_ss_android_ugc_aweme_poi_ui_map_PoiMapNewBottomLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC207486160z
    public final void Ji0(PoiAroundHotAwemeResponse poiAroundHotAwemeResponse) {
        ArrayList arrayList;
        List<Aweme> awemeList;
        CustomBottomBehavior<FrameLayout> customBottomBehavior = this.i;
        if (customBottomBehavior != null) {
            customBottomBehavior.d = 1;
        }
        if (poiAroundHotAwemeResponse != null && poiAroundHotAwemeResponse.getHasMore() == 0) {
            AnonymousClass1610 anonymousClass1610 = this.f;
            if (anonymousClass1610 != null) {
                anonymousClass1610.LLLLLLLLLL();
            }
        } else {
            AnonymousClass1610 anonymousClass16102 = this.f;
            if (anonymousClass16102 != null) {
                anonymousClass16102.resetLoadMoreState();
            }
        }
        AnonymousClass1610 anonymousClass16103 = this.f;
        if (anonymousClass16103 != null) {
            if (poiAroundHotAwemeResponse != null && (awemeList = poiAroundHotAwemeResponse.getAwemeList()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
                Iterator<T> it = awemeList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C19911712oi(1, it.next()));
                }
            } else {
                arrayList = null;
            }
            anonymousClass16103.LLLLZI(arrayList);
        }
    }

    @Override // X.InterfaceC207486160z
    public final void G21(PoiAroundHotAwemeResponse poiAroundHotAwemeResponse) {
        List<Aweme> arrayList;
        List<Aweme> awemeList;
        AnonymousClass1610 anonymousClass1610;
        List<T> list;
        List<T> list2;
        if (poiAroundHotAwemeResponse == null || (arrayList = poiAroundHotAwemeResponse.getAwemeList()) == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.isEmpty()) {
            AnonymousClass1610 anonymousClass16102 = this.f;
            if (anonymousClass16102 != null) {
                anonymousClass16102.LLLLZIL();
            }
            AnonymousClass1610 anonymousClass16103 = this.f;
            if (anonymousClass16103 != null) {
                anonymousClass16103.setShowFooter(true);
            }
            if (poiAroundHotAwemeResponse != null && poiAroundHotAwemeResponse.getHasMore() == 0) {
                AnonymousClass1610 anonymousClass16104 = this.f;
                if (anonymousClass16104 != null) {
                    anonymousClass16104.LLLLLLLLLL();
                }
            } else {
                AnonymousClass1610 anonymousClass16105 = this.f;
                if (anonymousClass16105 != null) {
                    anonymousClass16105.resetLoadMoreState();
                }
            }
            AnonymousClass1610 anonymousClass16106 = this.f;
            if (anonymousClass16106 != null && (list2 = anonymousClass16106.mItems) != 0) {
                list2.add(new C19911712oi(2, ""));
            }
            for (Aweme aweme : arrayList) {
                AnonymousClass1610 anonymousClass16107 = this.f;
                if (anonymousClass16107 != null && (list = anonymousClass16107.mItems) != 0) {
                    list.add(new C19911712oi(1, aweme));
                }
            }
            if (poiAroundHotAwemeResponse != null && (awemeList = poiAroundHotAwemeResponse.getAwemeList()) != null && (anonymousClass1610 = this.f) != null) {
                anonymousClass1610.notifyItemRangeInserted(1, awemeList.size());
            }
            CustomBottomBehavior<FrameLayout> customBottomBehavior = this.i;
            if (customBottomBehavior != null) {
                customBottomBehavior.d = 1;
                return;
            }
            return;
        }
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMapNewBottomLayout(Context context, AttributeSet attributeSet) {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(context, 498));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int statusBarHeight = UIUtils.getStatusBarHeight(context);
        this.g = statusBarHeight;
        this.h = ScreenUtil.INSTANCE.getScreenHeight();
        this.j = 5;
        this.l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.f11767m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.n = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.p = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.r = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2962, this);
        ViewGroup.LayoutParams layoutParams3 = LIZ(R.id.t6n).getLayoutParams();
        if ((layoutParams3 instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams3) != null) {
            C1911340zjF c1911340zjF = new C1911340zjF(context);
            c1911340zjF.LIZIZ = false;
            layoutParams2.setBehavior(c1911340zjF.LIZ());
        }
        this.i = C1911010zii.LIZ(LIZ(R.id.t6n));
        View viewLIZ = LIZ(R.id.t___res_0x7f0a84ef);
        if (viewLIZ != null && (layoutParams = viewLIZ.getLayoutParams()) != null) {
            layoutParams.height = statusBarHeight;
            View viewLIZ2 = LIZ(R.id.t___res_0x7f0a84ef);
            if (viewLIZ2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, layoutParams);
            }
        }
    }
}
