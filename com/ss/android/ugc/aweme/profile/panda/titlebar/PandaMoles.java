package com.ss.android.ugc.aweme.profile.panda.titlebar;

import X.C0G0D;
import X.C0XVG;
import X.C0XZ1;
import X.C0XZ6;
import X.C0XZ8;
import X.C10RI;
import X.C10TV;
import X.InterfaceC647430PKw;
import X.InterfaceC946940adl;
import Y.AComparatorS73S0000000_20;
import Y.AObjectS158S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.view.UnClickableFrameLayout;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class PandaMoles extends C10TV implements ByteXGenericLifecycleObserver {
    public int A;
    public ViewGroup d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 614));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 600));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 603));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 601));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 602));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 604));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 605));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 606));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11837m = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 607));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 610));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 608));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 609));
    public final List<C0XZ1> q = new ArrayList();
    public final List<C0XZ1> r = new ArrayList();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 613));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11838t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 615));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 611));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 612));
    public final ValueAnimator w = ValueAnimator.ofFloat(0.0f, 1.0f);
    public User x;
    public float y;
    public float z;

    @Override // X.C10TV
    public String LJJIJIL() {
        return "PandaTitleBar";
    }

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    public abstract List<Class<? extends C0XZ1>> LJJZ();

    public void LJLIL() {
    }

    public void LJLLL() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJLLILLLL(TitleBarEvent.EVENT_ON_DESTROY, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LJLLILLLL(TitleBarEvent.EVENT_ON_PAUSE, null);
    }

    @Override // X.C10TV
    public void LJJIIZI() {
        this.x = null;
        LJZ(null);
        LJLLILLLL(TitleBarEvent.EVENT_CLEAR_DATA, null);
    }

    public final View LJJZZIII() {
        return (View) this.u.getValue();
    }

    public final View LJL() {
        return (View) this.v.getValue();
    }

    public final RelativeLayout LJLIIIL() {
        return (RelativeLayout) this.s.getValue();
    }

    public final View LJLIIL() {
        return (View) this.f11838t.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        LJLLILLLL(TitleBarEvent.EVENT_ON_RESUME, null);
        List<C0XZ1> list = this.r;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (true ^ ((C0XZ1) next).LIZ()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            LJLJJLL((C0XZ1) it2.next());
        }
        List<C0XZ1> list2 = this.q;
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = ((ArrayList) list2).iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            C0XZ1 c0xz1 = (C0XZ1) next2;
            if (!((ArrayList) this.r).contains(c0xz1) && c0xz1.LIZ()) {
                arrayList2.add(next2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            LJLJL((C0XZ1) it4.next());
        }
    }

    @Override // X.C10TV
    public void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.x = user;
        LJZ(user);
        LJLLILLLL(TitleBarEvent.EVENT_LOAD_FULL_USER, user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.x = user;
        LJZ(user);
        LJLLILLLL(TitleBarEvent.EVENT_LOAD_SIMPLE_USER, user);
    }

    public final void LJZ(User user) {
        Iterator<C0XZ1> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().c = user;
        }
    }

    public final <T extends C0XZ1> T LJJLJLI(Class<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Iterator it = ((ArrayList) this.q).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0XZ1) next).getClass(), clazz)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            T t2 = (T) next;
            if (t2 == null) {
                return null;
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.tit.pan17", "finmol1bcla", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLL(Fragment childFragment) {
        FansShakeView fansShakeView;
        Intrinsics.checkNotNullParameter(childFragment, "childFragment");
        C0XZ8 c0xz8 = (C0XZ8) LJJLJLI(C0XZ8.class);
        if (c0xz8 != null && (fansShakeView = c0xz8.f) != null && (childFragment instanceof InterfaceC946940adl)) {
            final FansShakeStateManager fansShakeStateManager = fansShakeView.k;
            fansShakeStateManager.getClass();
            ((InterfaceC946940adl) childFragment).setCallback(new InterfaceC647430PKw() { // from class: X.119g
                @Override // X.InterfaceC647430PKw
                public final void LIZ() {
                }

                @Override // X.InterfaceC647430PKw
                public final void onCancel() {
                }

                @Override // X.InterfaceC647430PKw
                public final void onSuccess() {
                    Context context = fansShakeStateManager.LJI;
                    if (context != null) {
                        DmtToast.makePositiveToast(context, R.string.__res_0x7f112f1e).show();
                    }
                    if (ProfileUrgeLiveExperiment.LIZ()) {
                        fansShakeStateManager.LIZJ = true;
                    }
                    FansShakeStateManager fansShakeStateManager2 = fansShakeStateManager;
                    fansShakeStateManager2.LJIIIZ.LIZ = 5;
                    User user = fansShakeStateManager2.LJII;
                    if (user != null && user.getUrgeDetail() != null) {
                        fansShakeStateManager.LJII.getUrgeDetail().setUserUrged(3);
                    }
                    FansShakeView fansShakeView2 = (FansShakeView) fansShakeStateManager.LJIIIIZZ;
                    fansShakeView2.LIZ(fansShakeView2.p);
                }
            });
        }
    }

    public final void LJLJI(Class<? extends C0XZ1> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.q).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getClass(), clazz)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0XZ1 c0xz1 = (C0XZ1) next;
        if (c0xz1 != null) {
            if (!((ArrayList) this.r).contains(c0xz1) && c0xz1.LIZ()) {
                LJLJL(c0xz1);
            } else {
                if (!((ArrayList) this.r).contains(c0xz1) || c0xz1.LIZ()) {
                    return;
                }
                LJLJJLL(c0xz1);
            }
        }
    }

    public final LinearLayout LJLI(C0XZ1 c0xz1) {
        MoleInfo moleInfoLJ = c0xz1.LJ();
        MoleArea area = moleInfoLJ.getArea();
        MoleArea moleArea = MoleArea.LEFT;
        if (area == moleArea && moleInfoLJ.getFloor() == MoleFloor.STABLE_FLOOR) {
            return (LinearLayout) this.g.getValue();
        }
        if (moleInfoLJ.getArea() == moleArea && moleInfoLJ.getFloor() == MoleFloor.FIRST_FLOOR) {
            return (LinearLayout) this.h.getValue();
        }
        if (moleInfoLJ.getArea() == moleArea && moleInfoLJ.getFloor() == MoleFloor.SECOND_FLOOR) {
            return (LinearLayout) this.i.getValue();
        }
        MoleArea area2 = moleInfoLJ.getArea();
        MoleArea moleArea2 = MoleArea.MIDDLE;
        if (area2 == moleArea2 && moleInfoLJ.getFloor() == MoleFloor.FIRST_FLOOR) {
            return (LinearLayout) this.k.getValue();
        }
        if (moleInfoLJ.getArea() == moleArea2 && moleInfoLJ.getFloor() == MoleFloor.SECOND_FLOOR) {
            return (LinearLayout) this.l.getValue();
        }
        MoleArea area3 = moleInfoLJ.getArea();
        MoleArea moleArea3 = MoleArea.RIGHT;
        if (area3 == moleArea3 && moleInfoLJ.getFloor() == MoleFloor.STABLE_FLOOR) {
            return (LinearLayout) this.n.getValue();
        }
        if (moleInfoLJ.getArea() == moleArea3 && moleInfoLJ.getFloor() == MoleFloor.FIRST_FLOOR) {
            return (LinearLayout) this.o.getValue();
        }
        if (moleInfoLJ.getArea() == moleArea3 && moleInfoLJ.getFloor() == MoleFloor.SECOND_FLOOR) {
            return (LinearLayout) this.p.getValue();
        }
        return null;
    }

    public final void LJLJJLL(C0XZ1 targetMole) {
        int iIndexOf;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(targetMole, "targetMole");
        MoleArea area = targetMole.LJ().getArea();
        MoleFloor floor = targetMole.LJ().getFloor();
        List<C0XZ1> list = this.r;
        ArrayList arrayList = new ArrayList();
        for (C0XZ1 c0xz1 : list) {
            C0XZ1 c0xz12 = c0xz1;
            if (c0xz12.LJ().getArea() == area && c0xz12.LJ().getFloor() == floor) {
                arrayList.add(c0xz1);
            }
        }
        if (targetMole.LJ().getArea() == MoleArea.RIGHT) {
            iIndexOf = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS73S0000000_20(7)).indexOf(targetMole);
        } else {
            iIndexOf = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS73S0000000_20(6)).indexOf(targetMole);
        }
        LinearLayout linearLayoutLJLI = LJLI(targetMole);
        if (iIndexOf >= 0) {
            if (linearLayoutLJLI != null) {
                numValueOf = Integer.valueOf(linearLayoutLJLI.getChildCount());
            } else {
                numValueOf = null;
            }
            if (iIndexOf < C0G0D.LJI(numValueOf) && linearLayoutLJLI != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayoutLJLI, iIndexOf);
            }
        }
        targetMole.LJIIL();
        targetMole.a = false;
        ((ArrayList) this.r).remove(targetMole);
    }

    public final void LJLJL(C0XZ1 targetMole) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(targetMole, "targetMole");
        Iterator it = ((ArrayList) this.q).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0XZ1 c0xz1 = (C0XZ1) next;
            if (c0xz1.LJ().getArea() == targetMole.LJ().getArea() && c0xz1.LJ().getFloor() == targetMole.LJ().getFloor() && c0xz1.LJ().getPriorityX() == targetMole.LJ().getPriorityX() && c0xz1.LJ().getPriorityY() > targetMole.LJ().getPriorityY() && c0xz1.LIZ()) {
                if (next != null) {
                    return;
                }
            }
        }
        MoleArea area = targetMole.LJ().getArea();
        MoleFloor floor = targetMole.LJ().getFloor();
        List<C0XZ1> list = this.r;
        ArrayList arrayList = new ArrayList();
        for (C0XZ1 c0xz12 : list) {
            C0XZ1 c0xz13 = c0xz12;
            if (c0xz13.LJ().getArea() == area && c0xz13.LJ().getFloor() == floor) {
                arrayList.add(c0xz12);
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS73S0000000_20(8));
        ListIterator listIterator = listSortedWith.listIterator(listSortedWith.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((C0XZ1) listIterator.previous()).LJ().getPriorityX() < targetMole.LJ().getPriorityX()) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        LJJLJ(targetMole, Integer.valueOf(iNextIndex + 1));
    }

    public final void LJLLILLLL(TitleBarEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<C0XZ1> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().onEvent(event, user);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(X.C0XZ1 r8, java.lang.Integer r9) {
        /*
            r7 = this;
            android.widget.LinearLayout r5 = r7.LJLI(r8)
            if (r5 != 0) goto L7
            return
        L7:
            android.view.View r4 = r8.LJIIIZ()
            if (r4 != 0) goto Le
            return
        Le:
            android.view.ViewParent r1 = r4.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L1d
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L1d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r4)
        L1d:
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            if (r3 != 0) goto L29
            android.view.ViewGroup$MarginLayoutParams r3 = new android.view.ViewGroup$MarginLayoutParams
            r0 = -2
            r3.<init>(r0, r0)
        L29:
            java.lang.Integer r0 = r8.LJIIJ()
            r2 = 1
            if (r0 == 0) goto L9b
            int r6 = r0.intValue()
        L34:
            com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo r0 = r8.LJ()
            com.ss.android.ugc.aweme.profile.panda.titlebar.MoleArea r1 = r0.getArea()
            com.ss.android.ugc.aweme.profile.panda.titlebar.MoleArea r0 = com.ss.android.ugc.aweme.profile.panda.titlebar.MoleArea.RIGHT
            if (r1 != r0) goto L81
            boolean r0 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L4c
            r0 = r3
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            if (r0 == 0) goto L4c
            r0.setMarginStart(r6)
        L4c:
            if (r9 == 0) goto L7c
            int r1 = r5.getChildCount()
            int r0 = r9.intValue()
            int r1 = r1 - r0
            r5.addView(r4, r1, r3)
        L5a:
            r8.LJIJ()
            r8.a = r2
            int r1 = r7.A
            float r0 = r7.y
            r8.LJIJI(r0, r1)
            float r1 = r7.y
            float r0 = r7.z
            LJLLLL(r8, r1, r0)
            float r1 = r7.y
            float r0 = r7.z
            LJLLLLLL(r8, r1, r0)
            java.util.List<X.0XZ1> r0 = r7.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r8)
            return
        L7c:
            r0 = 0
            r5.addView(r4, r0, r3)
            goto L5a
        L81:
            boolean r0 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L8d
            r0 = r3
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            if (r0 == 0) goto L8d
            r0.setMarginEnd(r6)
        L8d:
            if (r9 == 0) goto L97
            int r0 = r9.intValue()
            r5.addView(r4, r0, r3)
            goto L5a
        L97:
            r5.addView(r4, r3)
            goto L5a
        L9b:
            boolean r0 = com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp.LIZ()
            if (r0 != 0) goto Lce
            com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil r0 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LJIL()
            if (r0 != 0) goto Lba
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lce
        Lba:
            r0 = 6
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r6 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L34
        Lce:
            r0 = 12
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r6 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles.LJJLJ(X.0XZ1, java.lang.Integer):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup == null) {
            CrashlyticsWrapper.catchException(new RuntimeException("panda user title bar root view is null"));
            return new View(activity);
        }
        this.d = viewGroup;
        LJLIL();
        View viewLJJZZIII = LJJZZIII();
        if (viewLJJZZIII != null && (layoutParams = viewLJJZZIII.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(LJJIJIIJI());
        }
        View viewLJJZZIII2 = LJJZZIII();
        if (viewLJJZZIII2 != null) {
            viewLJJZZIII2.setAlpha(0.0f);
        }
        if (LJL() != null) {
            View viewLJL = LJL();
            Intrinsics.checkNotNull(viewLJL);
            viewLJL.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(LJJIJIIJI());
        }
        ((ArrayList) this.q).clear();
        Iterator<T> it = LJJZ().iterator();
        while (it.hasNext()) {
            try {
                C0XZ1 c0xz1 = (C0XZ1) ((Class) it.next()).newInstance();
                c0xz1.getClass();
                c0xz1.b = this;
                BasePandaFragment fragment = c0xz1.LJII();
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                c0xz1.d = (C0XVG) ViewModelProviders.of(fragment).get(C0XVG.class);
                c0xz1.LJIILIIL();
                List<C0XZ1> list = this.q;
                Intrinsics.checkNotNull(c0xz1);
                ((ArrayList) list).add(c0xz1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.tit.pan17", "inalmol", "java/lang/Throwable", ProfileManager.VERSION);
                C10RI.LIZIZ(th);
            }
        }
        ((ArrayList) this.r).clear();
        List<C0XZ1> list2 = this.q;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ArrayList) list2).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((C0XZ1) next).LIZ()) {
                arrayList.add(next);
            }
        }
        MoleArea moleArea = MoleArea.LEFT;
        MoleFloor moleFloor = MoleFloor.STABLE_FLOOR;
        LJLLJ(arrayList, moleArea, moleFloor, (LinearLayout) this.g.getValue());
        MoleFloor moleFloor2 = MoleFloor.FIRST_FLOOR;
        LJLLJ(arrayList, moleArea, moleFloor2, (LinearLayout) this.h.getValue());
        MoleFloor moleFloor3 = MoleFloor.SECOND_FLOOR;
        LJLLJ(arrayList, moleArea, moleFloor3, (LinearLayout) this.i.getValue());
        MoleArea moleArea2 = MoleArea.MIDDLE;
        LJLLJ(arrayList, moleArea2, moleFloor2, (LinearLayout) this.k.getValue());
        LJLLJ(arrayList, moleArea2, moleFloor3, (LinearLayout) this.l.getValue());
        MoleArea moleArea3 = MoleArea.RIGHT;
        LJLLJ(arrayList, moleArea3, moleFloor, (LinearLayout) this.n.getValue());
        LJLLJ(arrayList, moleArea3, moleFloor2, (LinearLayout) this.o.getValue());
        LJLLJ(arrayList, moleArea3, moleFloor3, (LinearLayout) this.p.getValue());
        LJJLIIIJILLIZJL(this);
        LJJLIIJ(new AObjectS158S0100000_20(this, 79));
        LJJLIIIJLLLLLLLZ(new AObjectS158S0100000_20(this, 80));
        BasePandaFragment fragment2 = LJJJIL();
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        ViewModelProviders.of(fragment2).get(C0XVG.class);
        return this.d;
    }

    public static void LJLLLL(C0XZ1 c0xz1, float f, float f2) {
        View viewLJIIIZ;
        c0xz1.getClass();
        if (!(c0xz1 instanceof MoleQuickTop)) {
            int i = C0XZ6.LIZ[c0xz1.LJ().getFloor().ordinal()];
            if (i != 1) {
                if (i == 2 && (viewLJIIIZ = c0xz1.LJIIIZ()) != null) {
                    viewLJIIIZ.setAlpha(f);
                    return;
                }
                return;
            }
            View viewLJIIIZ2 = c0xz1.LJIIIZ();
            if (viewLJIIIZ2 == null) {
                return;
            }
            viewLJIIIZ2.setAlpha(1 - f2);
        }
    }

    public static void LJLLLLLL(C0XZ1 c0xz1, float f, float f2) {
        UnClickableFrameLayout unClickableFrameLayout;
        UnClickableFrameLayout unClickableFrameLayout2;
        if (c0xz1.LJ().getFloor() == MoleFloor.STABLE_FLOOR) {
            return;
        }
        boolean z = true;
        boolean z2 = false;
        if (c0xz1.LJ().getFloor() == MoleFloor.FIRST_FLOOR) {
            if (f2 == 1.0f) {
                z2 = true;
            }
            boolean z3 = !z2;
            View viewLJIIIZ = c0xz1.LJIIIZ();
            if (viewLJIIIZ != null) {
                viewLJIIIZ.setClickable(z3);
            }
            View viewLJIIIZ2 = c0xz1.LJIIIZ();
            if (viewLJIIIZ2 != null) {
                viewLJIIIZ2.setEnabled(z3);
            }
            View viewLJIIIZ3 = c0xz1.LJIIIZ();
            if ((viewLJIIIZ3 instanceof UnClickableFrameLayout) && (unClickableFrameLayout2 = (UnClickableFrameLayout) viewLJIIIZ3) != null) {
                unClickableFrameLayout2.setIsChildrenClickable(z3);
                return;
            }
            return;
        }
        if (c0xz1.LJ().getFloor() != MoleFloor.SECOND_FLOOR) {
            return;
        }
        if (f != 1.0f) {
            z = false;
        }
        View viewLJIIIZ4 = c0xz1.LJIIIZ();
        if (viewLJIIIZ4 != null) {
            viewLJIIIZ4.setClickable(z);
        }
        View viewLJIIIZ5 = c0xz1.LJIIIZ();
        if (viewLJIIIZ5 != null) {
            viewLJIIIZ5.setEnabled(z);
        }
        View viewLJIIIZ6 = c0xz1.LJIIIZ();
        if (!(viewLJIIIZ6 instanceof UnClickableFrameLayout) || (unClickableFrameLayout = (UnClickableFrameLayout) viewLJIIIZ6) == null) {
            return;
        }
        unClickableFrameLayout.setIsChildrenClickable(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[PHI: r1
      0x0033: PHI (r1v2 float) = (r1v1 float), (r1v3 float) binds: [B:9:0x002c, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJLLI(float r6, int r7, int r8) {
        /*
            r5 = this;
            boolean r0 = r5.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            java.util.List<X.0XZ1> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r4 = r0.iterator()
        Lf:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r3 = r4.next()
            X.0XZ1 r3 = (X.C0XZ1) r3
            float r2 = (float) r7
            androidx.fragment.app.FragmentActivity r1 = r5.LJJIJIIJI()
            r0 = 56
            float r0 = (float) r0
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            float r2 = r2 / r0
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto L33
            r1 = 0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L34
        L33:
            r2 = r1
        L34:
            r3.LJIIZILJ(r6, r7, r8)
            LJLLLL(r3, r6, r2)
            LJLLLLLL(r3, r6, r2)
            r5.y = r6
            r5.z = r2
            r5.A = r7
            goto Lf
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles.LJLLI(float, int, int):void");
    }

    public final void LJLLJ(List<? extends C0XZ1> list, MoleArea moleArea, MoleFloor moleFloor, LinearLayout linearLayout) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        ArrayList arrayList = new ArrayList();
        for (C0XZ1 c0xz1 : list) {
            C0XZ1 c0xz12 = c0xz1;
            if (c0xz12.LJ().getArea() == moleArea && c0xz12.LJ().getFloor() == moleFloor) {
                arrayList.add(c0xz1);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Integer numValueOf = Integer.valueOf(((C0XZ1) next).LJ().getPriorityX());
            Object arrayList2 = linkedHashMap.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        Iterator it2 = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap).entrySet().iterator();
        while (it2.hasNext()) {
            Object value = ((Map.Entry) it2.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            C0XZ1 c0xz13 = (C0XZ1) CollectionsKt___CollectionsKt.getOrNull(CollectionsKt___CollectionsKt.sortedWith((Iterable) value, new AComparatorS73S0000000_20(9)), 0);
            if (c0xz13 != null) {
                LJJLJ(c0xz13, null);
            }
        }
        if (linearLayout != null) {
            Integer numValueOf2 = Integer.valueOf(linearLayout.getChildCount());
            if (numValueOf2.intValue() > 0) {
                int iIntValue = numValueOf2.intValue();
                if (moleArea == MoleArea.MIDDLE && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, iIntValue - 1)) != null) {
                    LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 0);
                }
            }
        }
    }
}
