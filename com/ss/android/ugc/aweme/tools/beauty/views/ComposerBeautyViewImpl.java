package com.ss.android.ugc.aweme.tools.beauty.views;

import X.C0XNL;
import X.C1366610lYe;
import X.C1369710lde;
import X.C1369720ldf;
import X.C1369810ldo;
import X.C1374850llw;
import X.C1393100mFN;
import X.C1393170mFU;
import X.C1393190mFW;
import X.C1393200mFX;
import X.C1394500mHd;
import X.C2235331CUe;
import X.C696830REw;
import X.InterfaceC1367340lZp;
import X.InterfaceC1392830mEw;
import X.InterfaceC1393130mFQ;
import X.InterfaceC1393240mFb;
import X.InterfaceC1393520mG3;
import X.InterfaceC1393770mGS;
import X.InterfaceC744600T2p;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS166S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautyExclusiveFlag;
import com.ss.android.ugc.aweme.tools.beauty.views.ComposerBeautyViewImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.style.StyleView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "please use InternalBeautyPanel instead")
/* loaded from: classes24.dex */
public final class ComposerBeautyViewImpl extends FrameLayout implements InterfaceC1392830mEw, ByteXGenericLifecycleObserver {
    public final C1369810ldo A;
    public final C1369810ldo B;
    public ComposerBeauty C;
    public ComposerBeauty D;
    public boolean E;
    public ComposerBeauty F;
    public C1394500mHd G;
    public ViewGroup H;
    public final C1393200mFX I;

    /* renamed from: J, reason: collision with root package name */
    public final C1393190mFW f13072J;
    public final Map<BeautyCategory, List<ComposerBeauty>> K;
    public final Function2<ComposerBeauty, Integer, Unit> L;
    public final Function2<ComposerBeauty, Integer, Unit> M;
    public InterfaceC1393770mGS N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13073O;
    public final InterfaceC1393240mFb a;
    public C1393100mFN b;
    public InterfaceC1393770mGS c;
    public InterfaceC1393130mFQ d;
    public InterfaceC1393520mG3 e;
    public final View f;
    public final View g;
    public final BeautyStyleFrameLayout h;
    public final RelativeLayout i;
    public final StyleTabLayout j;
    public final StyleView k;
    public final StyleRecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public final RelativeLayout f13074m;
    public final FrameLayout n;
    public final TextView o;
    public final StyleRecyclerView p;
    public final StyleTextView q;
    public final BeautySeekBar r;
    public final BeautySeekBar s;

    /* renamed from: t, reason: collision with root package name */
    public final LinearLayout f13075t;
    public final RelativeLayout u;
    public final ViewGroup v;
    public final BeautySwitchView w;
    public final ImageView x;
    public final TextView y;
    public final TextView z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void setProgressbarColor(int i) {
    }

    public final void setProgressbarDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }

    public final C1369810ldo getAlbumAdapter() {
        return this.B;
    }

    public final InterfaceC1393130mFQ getBeautyBuried() {
        return this.d;
    }

    public final InterfaceC1393520mG3 getBeautyOnInteractListener() {
        return this.e;
    }

    public final InterfaceC1393770mGS getBeautyViewListener() {
        return this.c;
    }

    public final C1369810ldo getCategoryAdapter() {
        return this.A;
    }

    public ViewGroup getContainer() {
        return this.H;
    }

    public final ComposerBeauty getCurSelectAlbumBeauty() {
        return this.D;
    }

    public final ComposerBeauty getCurSelectBeauty() {
        return this.C;
    }

    public final InterfaceC1393770mGS getOnBeautyViewListener() {
        return this.N;
    }

    public final C1393200mFX getResetHelper() {
        return this.I;
    }

    public final View getRoot() {
        return this.f;
    }

    public final C1393190mFW getSeekBarHelper() {
        return this.f13072J;
    }

    public final InterfaceC1393240mFb getSource() {
        return this.a;
    }

    public final BeautySwitchView getSwEnableBeauty() {
        return this.w;
    }

    public final TextView getTvFirstPbTitle() {
        return this.y;
    }

    public final TextView getTvSecondPbTitle() {
        return this.z;
    }

    public final C1393100mFN getViewConfig() {
        return this.b;
    }

    public final BeautySeekBar getPbProgressBar() {
        BeautySeekBar pbProgressBar = this.r;
        Intrinsics.checkNotNullExpressionValue(pbProgressBar, "pbProgressBar");
        return pbProgressBar;
    }

    public final ImageView getResetIcon() {
        ImageView ivClearIcon = this.x;
        Intrinsics.checkNotNullExpressionValue(ivClearIcon, "ivClearIcon");
        return ivClearIcon;
    }

    public final RelativeLayout getRlClearContainer() {
        RelativeLayout rlClearContainer = this.u;
        Intrinsics.checkNotNullExpressionValue(rlClearContainer, "rlClearContainer");
        return rlClearContainer;
    }

    public final BeautySeekBar getSecondPbProgressBar() {
        BeautySeekBar secondPbProgressBar = this.s;
        Intrinsics.checkNotNullExpressionValue(secondPbProgressBar, "secondPbProgressBar");
        return secondPbProgressBar;
    }

    @Override // X.InterfaceC1392830mEw
    public final void hide() {
        if (!this.f13073O) {
            return;
        }
        this.f13073O = false;
        C1394500mHd c1394500mHd = this.G;
        if (c1394500mHd != null) {
            c1394500mHd.endTransition(new C696830REw());
        }
        InterfaceC1393130mFQ interfaceC1393130mFQ = this.d;
        if (interfaceC1393130mFQ != null) {
            interfaceC1393130mFQ.LJIIIZ(this.F);
        }
        InterfaceC1393770mGS interfaceC1393770mGS = this.N;
        if (interfaceC1393770mGS != null) {
            interfaceC1393770mGS.onDismiss();
        }
        InterfaceC1393770mGS interfaceC1393770mGS2 = this.c;
        if (interfaceC1393770mGS2 != null) {
            interfaceC1393770mGS2.onDismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0043 A[SYNTHETIC] */
    @Override // X.InterfaceC1392830mEw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.views.ComposerBeautyViewImpl.show():void");
    }

    public final void setBeautyBuried(InterfaceC1393130mFQ interfaceC1393130mFQ) {
        this.d = interfaceC1393130mFQ;
    }

    public final void setBeautyOnInteractListener(InterfaceC1393520mG3 interfaceC1393520mG3) {
        this.e = interfaceC1393520mG3;
    }

    public void setListener(InterfaceC1393770mGS interfaceC1393770mGS) {
        this.N = interfaceC1393770mGS;
    }

    public final void setOnBeautyViewListener(InterfaceC1393770mGS interfaceC1393770mGS) {
        this.N = interfaceC1393770mGS;
    }

    public void setOnInteractListener(InterfaceC1393520mG3 interfaceC1393520mG3) {
        this.e = interfaceC1393520mG3;
    }

    public final void setShow(boolean z) {
        this.f13073O = z;
    }

    public final void setCurSelectAlbumBeauty(ComposerBeauty beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        this.D = beauty;
    }

    public final void setCurSelectBeauty(ComposerBeauty beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        this.C = beauty;
    }

    public final void setViewConfig(C1393100mFN c1393100mFN) {
        Intrinsics.checkNotNullParameter(c1393100mFN, "<set-?>");
        this.b = c1393100mFN;
    }

    public final void setBeautyViewListener(InterfaceC1393770mGS interfaceC1393770mGS) {
        this.c = interfaceC1393770mGS;
        if (interfaceC1393770mGS != null) {
            interfaceC1393770mGS.LIZ(this.w.h);
        }
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            this.f13075t.setVisibility(0);
        } else {
            this.f13075t.setVisibility(8);
        }
    }

    public final void setBeautyShowDot(ComposerBeauty composerBeauty) {
        if (this.b.LIZIZ && !this.w.h) {
            return;
        }
        this.a.LJJJJL(composerBeauty);
    }

    @Override // X.InterfaceC1392830mEw
    public void setContainer(ViewGroup value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.H = value;
        this.G = new C1394500mHd(this, this.f, value);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.vie3.ComposerBeautyViewImpl", "com_ss_android_ugc_aweme_tools_beauty_views_ComposerBeautyViewImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTabItemAlign(int i) {
        if (i == 1) {
            this.j.setTabMode(1);
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams2.leftMargin = (int) UIUtils.dip2Px(context, 76.0f);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams2.setMarginStart((int) UIUtils.dip2Px(context2, 76.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams2);
            return;
        }
        int iDip2Px = 0;
        this.j.setTabMode(0);
        ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        if (this.b.LIZIZ) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iDip2Px = (int) UIUtils.dip2Px(context3, 56.0f);
        }
        layoutParams4.leftMargin = iDip2Px;
        layoutParams4.setMarginStart(iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams4);
    }

    public final void LIZ(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float fLIZ;
        float fLIZ2;
        float f5;
        RelativeLayout relativeLayout = this.i;
        float[] fArr = new float[2];
        float f6 = 0.0f;
        if (z) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            f = -C1366610lYe.LIZ(context);
        } else {
            f = 0.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 0.0f;
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            f2 = -C1366610lYe.LIZ(context2);
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "translationX", fArr);
        RelativeLayout relativeLayout2 = this.i;
        float[] fArr2 = new float[2];
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
        }
        fArr2[0] = f3;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        fArr2[1] = f4;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout2, "alpha", fArr2);
        RelativeLayout relativeLayout3 = this.f13074m;
        float[] fArr3 = new float[2];
        if (z) {
            fLIZ = 0.0f;
        } else {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            fLIZ = C1366610lYe.LIZ(context3);
        }
        fArr3[0] = fLIZ;
        if (z) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            fLIZ2 = C1366610lYe.LIZ(context4);
        } else {
            fLIZ2 = 0.0f;
        }
        fArr3[1] = fLIZ2;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout3, "translationX", fArr3);
        RelativeLayout relativeLayout4 = this.f13074m;
        float[] fArr4 = new float[2];
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        fArr4[0] = f5;
        if (!z) {
            f6 = 1.0f;
        }
        fArr4[1] = f6;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(relativeLayout4, "alpha", fArr4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0mGN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (z) {
                    this.f13074m.setVisibility(8);
                } else {
                    this.i.setVisibility(8);
                }
            }
        });
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void LIZIZ(final List<BeautyCategory> list) {
        Object next;
        C1374850llw tabAt;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.l.setLayoutManager(linearLayoutManager);
        this.l.setAdapter(this.A);
        RecyclerView.ItemAnimator itemAnimator = this.l.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getContext());
        linearLayoutManager2.setOrientation(0);
        this.p.setLayoutManager(linearLayoutManager2);
        this.p.setAdapter(this.B);
        RecyclerView.ItemAnimator itemAnimator2 = this.l.getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.setChangeDuration(0L);
        }
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (BeautyCategory beautyCategory : list) {
            arrayList2.add(beautyCategory.getCategoryResponse().getId());
            arrayList.add(beautyCategory.getCategoryResponse().getName());
        }
        if (arrayList.size() <= 1) {
            this.j.setHideIndicatorView(true);
        } else {
            this.j.setHideIndicatorView(false);
        }
        if (list.size() > 4) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
        setTabItemAlign(list.size());
        this.j.removeAllTabs();
        for (BeautyCategory beautyCategory2 : list) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(context);
            if (TextUtils.isEmpty(beautyCategory2.getCategoryResponse().getIcon_normal_url())) {
                c1369710ldeLIZ.setText(beautyCategory2.getCategoryResponse().getName());
            } else {
                String icon_normal_url = beautyCategory2.getCategoryResponse().getIcon_normal_url();
                if (icon_normal_url != null) {
                    c1369710ldeLIZ.setImage(icon_normal_url);
                }
            }
            C1374850llw c1374850llwNewTab = this.j.newTab();
            c1374850llwNewTab.LJ = c1369710ldeLIZ;
            c1374850llwNewTab.LIZJ();
            C2235331CUe c2235331CUe = c1374850llwNewTab.LJII;
            if (c2235331CUe != null) {
                c2235331CUe.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2235331CUe.getContext(), R.color.transparent));
            }
            this.j.addTab(c1374850llwNewTab, false);
        }
        this.j.setOnTabClickListener(new InterfaceC1367340lZp() { // from class: X.0mFO
            @Override // X.InterfaceC1367340lZp
            public final void LIZ(C1374850llw c1374850llw) {
                Object next2;
                c1374850llw.LIZIZ();
                List<BeautyCategory> list2 = list;
                ArrayList<String> arrayList3 = arrayList2;
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (Intrinsics.areEqual(arrayList3.get(c1374850llw.LIZLLL), ((BeautyCategory) next2).getCategoryResponse().getId())) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                BeautyCategory beautyCategory3 = (BeautyCategory) next2;
                if (beautyCategory3 != null) {
                    ComposerBeautyViewImpl composerBeautyViewImpl = this;
                    InterfaceC1393130mFQ beautyBuried = composerBeautyViewImpl.getBeautyBuried();
                    if (beautyBuried != null) {
                        beautyBuried.LIZ(beautyCategory3);
                    }
                    InterfaceC1393520mG3 beautyOnInteractListener = composerBeautyViewImpl.getBeautyOnInteractListener();
                    if (beautyOnInteractListener != null) {
                        beautyOnInteractListener.LIZIZ(beautyCategory3);
                    }
                }
            }
        });
        StyleTabLayout styleTabLayout = this.j;
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p() { // from class: X.0mF6
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                ComposerBeauty composerBeauty;
                Object next2;
                Intrinsics.checkNotNullParameter(tab, "tab");
                List<BeautyCategory> list2 = list;
                ArrayList<String> arrayList3 = arrayList2;
                Iterator<T> it = list2.iterator();
                while (true) {
                    composerBeauty = null;
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (Intrinsics.areEqual(arrayList3.get(tab.LIZLLL), ((BeautyCategory) next2).getCategoryResponse().getId())) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                BeautyCategory beautyCategory3 = (BeautyCategory) next2;
                if (beautyCategory3 != null) {
                    ComposerBeautyViewImpl composerBeautyViewImpl = this;
                    composerBeautyViewImpl.getSource().LJIJ(beautyCategory3);
                    C1369810ldo.LLLLJI(composerBeautyViewImpl.A, beautyCategory3.getBeautyList(), false, false, false, 14);
                    Iterator<ComposerBeauty> it2 = composerBeautyViewImpl.A.d.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ComposerBeauty next3 = it2.next();
                        if (next3.getSelected()) {
                            composerBeauty = next3;
                            break;
                        }
                    }
                    ComposerBeautyViewImpl.LIZJ(composerBeautyViewImpl, composerBeauty, false, false, 30);
                }
            }
        };
        styleTabLayout.getClass();
        styleTabLayout.a = interfaceC744600T2p;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((BeautyCategory) next).getSelected()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BeautyCategory beautyCategory3 = (BeautyCategory) next;
        if (beautyCategory3 != null && (tabAt = this.j.getTabAt(list.indexOf(beautyCategory3))) != null) {
            tabAt.LIZIZ();
            InterfaceC1393520mG3 interfaceC1393520mG3 = this.e;
            if (interfaceC1393520mG3 != null) {
                interfaceC1393520mG3.LIZIZ(beautyCategory3);
            }
        }
        if (this.a.LJJJJIZL().getHasTitle()) {
            this.b.LJI.getClass();
            this.j.setVisibility(0);
        } else {
            this.j.setVisibility(4);
        }
        this.A.e = this.L;
        this.B.e = this.M;
        if (this.E) {
            LIZJ(this, this.D, true, false, 20);
        } else {
            LIZJ(this, this.C, false, false, 22);
        }
    }

    public static final void LJ(ComposerBeauty composerBeauty, ComposerBeautyViewImpl composerBeautyViewImpl) {
        int[] iArrCheckComposerNodeExclusion;
        int[] iArrCheckComposerNodeExclusion2;
        if (composerBeauty.getExtra().isNone()) {
            InterfaceC1393770mGS interfaceC1393770mGS = composerBeautyViewImpl.c;
            if (interfaceC1393770mGS != null && (iArrCheckComposerNodeExclusion2 = interfaceC1393770mGS.checkComposerNodeExclusion(composerBeauty.getEffect().getUnzipPath(), "")) != null && iArrCheckComposerNodeExclusion2.length == 2 && iArrCheckComposerNodeExclusion2[0] == 0 && iArrCheckComposerNodeExclusion2[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                composerBeauty.setEnable(false);
                return;
            }
            return;
        }
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items == null) {
            return;
        }
        for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
            InterfaceC1393770mGS interfaceC1393770mGS2 = composerBeautyViewImpl.c;
            if (interfaceC1393770mGS2 != null && (iArrCheckComposerNodeExclusion = interfaceC1393770mGS2.checkComposerNodeExclusion(composerBeauty.getEffect().getUnzipPath(), itemsBean.getTag())) != null && iArrCheckComposerNodeExclusion.length == 2 && iArrCheckComposerNodeExclusion[0] == 0 && iArrCheckComposerNodeExclusion[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                composerBeauty.setEnable(false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerBeautyViewImpl(Context context, InterfaceC1393240mFb source, C1393100mFN viewConfig) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        this.a = source;
        this.b = viewConfig;
        this.e = viewConfig.LIZJ;
        viewConfig.LIZLLL.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d02d8, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "let(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._36i_res_0x7f0ac37c);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = (BeautyStyleFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ixc);
        this.i = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wa__res_0x7f0a924f);
        this.j = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0rj_res_0x7f0aae27);
        this.k = (StyleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._36h_res_0x7f0ac37b);
        StyleRecyclerView rvCategoryContent = (StyleRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wmr);
        this.l = rvCategoryContent;
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wa8);
        this.f13074m = relativeLayout;
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ixa);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1yx_res_0x7f0ab5ac);
        StyleRecyclerView rvAlbumContent = (StyleRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wmq);
        this.p = rvAlbumContent;
        this.q = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1yz_res_0x7f0ab5ae);
        this.r = (BeautySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s9c);
        this.s = (BeautySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s9d);
        this.f13075t = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wa__res_0x7f0a9252);
        this.u = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wa_);
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ixb);
        this.w = (BeautySwitchView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iph);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mr3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._29l_res_0x7f0abda9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.y = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._29m_res_0x7f0abdaa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.z = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1393100mFN c1393100mFN = this.b;
        Intrinsics.checkNotNullExpressionValue(rvCategoryContent, "rvCategoryContent");
        this.A = new C1369810ldo(c1393100mFN, rvCategoryContent);
        C1393100mFN c1393100mFN2 = this.b;
        Intrinsics.checkNotNullExpressionValue(rvAlbumContent, "rvAlbumContent");
        this.B = new C1369810ldo(c1393100mFN2, rvAlbumContent);
        this.H = new FrameLayout(context);
        this.I = new C1393200mFX(source, this);
        this.f13072J = new C1393190mFW(source, this);
        this.K = new LinkedHashMap();
        this.L = new ALambdaS966S0100000_29(this, 40);
        this.M = new ALambdaS966S0100000_29(this, 39);
        if (context instanceof AppCompatActivity) {
            ComponentActivity componentActivity = (ComponentActivity) context;
            componentActivity.getLifecycle().addObserver(this);
            source.LJIIJ().safeObserve(componentActivity, new AObjectS166S0100000_29(this, 217));
            source.LJIJI().observe(componentActivity, new AObjectS166S0100000_29(this, 218));
        }
        relativeLayout.setAlpha(0.0f);
        relativeLayout.setTranslationX(C1366610lYe.LIZ(context));
        if (this.b.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4203));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
        }
    }

    public static void LIZJ(ComposerBeautyViewImpl composerBeautyViewImpl, ComposerBeauty composerBeauty, boolean z, boolean z2, int i) {
        boolean z3;
        ComposerBeauty composerBeauty2;
        boolean z4;
        boolean z5;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 16) != 0) {
            composerBeauty2 = composerBeauty;
        } else {
            composerBeauty2 = null;
        }
        if (z3) {
            InterfaceC1393130mFQ interfaceC1393130mFQ = composerBeautyViewImpl.d;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LJIIIZ(composerBeautyViewImpl.F);
            }
            composerBeautyViewImpl.F = composerBeauty2;
        }
        if (composerBeauty == null) {
            composerBeautyViewImpl.LIZLLL(false);
            return;
        }
        if (z) {
            Iterator<ComposerBeauty> it = composerBeautyViewImpl.B.d.iterator();
            while (it.hasNext()) {
                ComposerBeauty next = it.next();
                if (Intrinsics.areEqual(next, composerBeauty) && next.getEnable()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                next.setSelected(z5);
            }
        } else {
            Iterator<ComposerBeauty> it2 = composerBeautyViewImpl.A.d.iterator();
            while (it2.hasNext()) {
                ComposerBeauty next2 = it2.next();
                if (Intrinsics.areEqual(next2, composerBeauty) && next2.getEnable()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                next2.setSelected(z4);
            }
        }
        if (composerBeauty.isCollectionType()) {
            composerBeautyViewImpl.LIZLLL(false);
            return;
        }
        if (!composerBeauty.getExtra().isNone() && composerBeauty.getEnable()) {
            composerBeautyViewImpl.LIZLLL(true);
        } else {
            composerBeautyViewImpl.LIZLLL(false);
        }
        if (C1393170mFU.LJFF(composerBeauty)) {
            composerBeautyViewImpl.D = composerBeauty;
        } else {
            composerBeautyViewImpl.C = composerBeauty;
        }
        composerBeautyViewImpl.f13072J.LIZJ();
        composerBeautyViewImpl.s.setVisibility(8);
        composerBeautyViewImpl.f13072J.LJFF(composerBeauty, z2, true);
        composerBeautyViewImpl.I.LIZIZ();
    }
}
