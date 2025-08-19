package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C1147630frS;
import X.C146F;
import X.C1690660tzJ;
import X.C18DZ;
import X.C1B2O;
import X.C1BS2;
import X.C1BTG;
import X.C21626919dg;
import X.C2209211BRs;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC2209261BRx;
import X.InterfaceC2209561BTb;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MFPageChangeComponent extends BaseComponent<ViewModel> implements InterfaceC2209561BTb, C146F {
    public static boolean h;
    public static final /* synthetic */ Collection i;
    public FlippableViewPager a;
    public PagerAdapter b;
    public AbstractC21647719h2 c;
    public C21626919dg e;
    public C18DZ f;
    public boolean d = true;
    public final List<InterfaceC2209261BRx> g = new ArrayList();

    public static void LLFZ(C1B2O c1b2o, C1690660tzJ c1690660tzJ) {
        boolean zPush = SceneContextTracker.push(c1b2o, "handlePauseP", "fragment");
        c1b2o.handlePauseP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPageChangeComponent";
    }

    static {
        ArrayList arrayList = new ArrayList(3);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
        h = true;
    }

    @Deprecated(message = "已废弃，请勿改动")
    public final boolean LLII() {
        String str;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && (validTopActivity instanceof IMainActivity) && getActivity() != null) {
            AbstractC21647719h2 abstractC21647719h2 = this.c;
            if (abstractC21647719h2 != null) {
                str = abstractC21647719h2.j;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual("HOME", str) && C2209211BRs.LIZ(getActivity()).d.LIZJ("page_root") == "page_feed") {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C146F
    public final void vG0(final InterfaceC2209261BRx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BRw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((ArrayList) this.a.g).remove(listener);
            }
        });
    }

    @Override // X.C146F
    public final void yh0(final InterfaceC2209261BRx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BRv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!((ArrayList) this.a.g).contains(listener)) {
                    ((ArrayList) this.a.g).add(listener);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029b A[LOOP:2: B:134:0x0295->B:136:0x029b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x039b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x047c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:351:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ac  */
    /* JADX WARN: Type inference failed for: r0v137, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r11v36, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC2209561BTb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Po0(final int r23) {
        /*
            Method dump skipped, instructions count: 1673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageChangeComponent.Po0(int):void");
    }

    public final void LLI(C1B2O c1b2o, C1690660tzJ c1690660tzJ) {
        if (!LLII()) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleFragmentResume, not in home tab, ");
            sb.append(c1b2o);
            c1btg.LIZIZ("MainFragment", StringBuilderCache.release(sb), null);
            return;
        }
        if (c1b2o != null && c1b2o.isViewValid()) {
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handlePageResume ");
            sb2.append(c1b2o);
            String strRelease = StringBuilderCache.release(sb2);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg2.getClass();
                PLog.LJFF("MainFragment", strRelease);
            }
            c1b2o.handlePageResume(false);
            boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
            c1b2o.handleResumeP(c1690660tzJ);
            SceneContextTracker.pop(zPush);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i2, State state, Bundle bundle, C039G c039g, boolean z) {
        PagerAdapter pagerAdapterS4;
        super.run(i2, state, bundle, c039g, z);
        if (i2 == 101) {
            if (getFragment() != null) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                Fragment fragment = getFragment();
                Intrinsics.checkNotNull(fragment);
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2209561BTb.class, this, fragment);
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                C788130Up6.LIZ(C146F.class, this, activity);
                return;
            }
            return;
        }
        if (i2 == 102) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity2 = getActivity();
            c565630M0g.getClass();
            this.c = C565630M0g.LIZ(activity2);
            this.e = C0M4G.LIZ(getActivity());
            this.f = C1147630frS.LIZ(getActivity());
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
            FlippableViewPager viewPager = null;
            if (iMFViewPagerAbility != null) {
                pagerAdapterS4 = iMFViewPagerAbility.S4();
            } else {
                pagerAdapterS4 = null;
            }
            this.b = pagerAdapterS4;
            C1BS2 iMFViewPagerAbility2 = ezHomePage.getIMFViewPagerAbility();
            if (iMFViewPagerAbility2 != null) {
                viewPager = iMFViewPagerAbility2.getViewPager();
            }
            this.a = viewPager;
            AbstractC21647719h2 abstractC21647719h2 = this.c;
            if (abstractC21647719h2 != null) {
                abstractC21647719h2.Bl1(getActivity(), new AObjectS170S0100000_33(this, 239));
                return;
            }
            return;
        }
        if (i2 == 103 && getFragment() != null) {
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            Fragment fragment2 = getFragment();
            Intrinsics.checkNotNull(fragment2);
            c788130Up62.getClass();
            C788130Up6.LJIIIZ(InterfaceC2209561BTb.class, this, fragment2);
            FragmentActivity activity3 = getActivity();
            c788130Up62.getClass();
            C788130Up6.LJIIIZ(C146F.class, this, activity3);
        }
    }
}
