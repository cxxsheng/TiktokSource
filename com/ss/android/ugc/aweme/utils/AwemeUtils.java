package com.ss.android.ugc.aweme.utils;

import X.AbstractC21647719h2;
import X.C140Z;
import X.C19WD;
import X.C1BSX;
import X.C1BXO;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1090940eO1;
import X.InterfaceC1339640kr9;
import X.InterfaceC1659480tB1;
import X.InterfaceC1688750twE;
import X.InterfaceC2209291BSa;
import X.InterfaceC2238708j8;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes40.dex */
public final class AwemeUtils {
    public static final AwemeUtils LIZ = new AwemeUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(473));

    public static String LIZ() {
        String eventType;
        VideoItemParams videoItemParamsLIZLLL = LIZLLL();
        if (videoItemParamsLIZLLL == null || (eventType = videoItemParamsLIZLLL.getEventType()) == null) {
            return "homepage_hot";
        }
        return eventType;
    }

    public static BaseListFragmentPanel LIZJ() {
        Fragment fragmentPc1;
        Object obj;
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            fragmentPc1 = iMFPageAbility.Pc1();
        } else {
            fragmentPc1 = null;
        }
        if (fragmentPc1 instanceof InterfaceC1090940eO1) {
            Object objLJJLIL = ((InterfaceC1090940eO1) fragmentPc1).LJJLIL();
            if (objLJJLIL instanceof C19WD) {
                obj = (C19WD) objLJJLIL;
            } else {
                obj = null;
            }
            if (obj instanceof C140Z) {
                return ((C140Z) obj).HV();
            }
        }
        if (!(fragmentPc1 instanceof C140Z)) {
            return null;
        }
        return ((C140Z) fragmentPc1).HV();
    }

    public static boolean LJ() {
        ComponentActivity componentActivity;
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (iGoldLikeInteractionLIZ == null || !iGoldLikeInteractionLIZ.getJumpToFamiliarFromTaskPage()) {
            return false;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) currentActivity) == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, componentActivity);
        if (interfaceC1659480tB1 == null || !interfaceC1659480tB1.LLIIL(componentActivity)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:7:0x0011, B:9:0x001b, B:11:0x001f, B:12:0x0026, B:14:0x002a, B:31:0x005b, B:33:0x005f, B:35:0x0069, B:36:0x006c, B:38:0x0081, B:40:0x0085, B:25:0x004f, B:27:0x0053, B:15:0x002f, B:17:0x0033, B:18:0x003b, B:20:0x003f, B:21:0x0047), top: B:52:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:7:0x0011, B:9:0x001b, B:11:0x001f, B:12:0x0026, B:14:0x002a, B:31:0x005b, B:33:0x005f, B:35:0x0069, B:36:0x006c, B:38:0x0081, B:40:0x0085, B:25:0x004f, B:27:0x0053, B:15:0x002f, B:17:0x0033, B:18:0x003b, B:20:0x003f, B:21:0x0047), top: B:52:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.VideoItemParams LIZLLL() {
        /*
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r3 = r0.getCurrentActivity()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            r5 = 0
            if (r0 == 0) goto Lba
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            if (r3 == 0) goto Lba
            com.ss.android.ugc.aweme.utils.AwemeUtils r0 = com.ss.android.ugc.aweme.utils.AwemeUtils.LIZ
            X.19h2 r0 = X.C565630M0g.LIZ(r3)     // Catch: java.lang.Throwable -> L8a
            androidx.fragment.app.Fragment r2 = r0.Yk1()     // Catch: java.lang.Throwable -> L8a
            if (r2 == 0) goto L5a
            boolean r0 = r2 instanceof X.InterfaceC2209291BSa     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L2f
            r0 = r2
            X.1BSa r0 = (X.InterfaceC2209291BSa) r0     // Catch: java.lang.Throwable -> L8a
            X.1B2O r1 = r0.u2()     // Catch: java.lang.Throwable -> L8a
        L26:
            boolean r0 = r1 instanceof X.C140Z     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L4f
            X.08j8 r2 = LIZIZ(r1)     // Catch: java.lang.Throwable -> L8a
            goto L57
        L2f:
            boolean r0 = r2 instanceof X.C1BSX     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L3b
            r0 = r2
            X.1BSX r0 = (X.C1BSX) r0     // Catch: java.lang.Throwable -> L8a
            androidx.fragment.app.Fragment r1 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L8a
            goto L26
        L3b:
            boolean r0 = r2 instanceof X.C1BXO     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L47
            r0 = r2
            X.1BXO r0 = (X.C1BXO) r0     // Catch: java.lang.Throwable -> L8a
            androidx.fragment.app.Fragment r1 = r0.LLILII()     // Catch: java.lang.Throwable -> L8a
            goto L26
        L47:
            boolean r0 = r2 instanceof X.C140Z     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L4d
            r1 = r2
            goto L26
        L4d:
            r1 = r5
            goto L26
        L4f:
            boolean r0 = r2 instanceof X.InterfaceC2209291BSa     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r2 = LIZJ()     // Catch: java.lang.Throwable -> L8a
        L57:
            if (r2 != 0) goto La8
            goto L5b
        L5a:
            r2 = r5
        L5b:
            boolean r0 = r3 instanceof X.AnonymousClass1463     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L6c
            X.1463 r3 = (X.AnonymousClass1463) r3     // Catch: java.lang.Throwable -> L8a
            X.07iN r2 = r3.LLIFFJFJJ()     // Catch: java.lang.Throwable -> L8a
            boolean r0 = r2 instanceof X.InterfaceC2238708j8     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto La7
            X.08j8 r2 = (X.InterfaceC2238708j8) r2     // Catch: java.lang.Throwable -> L8a
            goto La8
        L6c:
            androidx.fragment.app.FragmentManager r0 = r3.getSupportFragmentManager()     // Catch: java.lang.Throwable -> L8a
            java.util.List r1 = r0.getFragments()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = "getFragments(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)     // Catch: java.lang.Throwable -> L8a
            boolean r0 = r1 instanceof X.C140Z     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto La8
            X.140Z r1 = (X.C140Z) r1     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto La8
            X.08j8 r2 = LIZIZ(r1)     // Catch: java.lang.Throwable -> L8a
            goto La8
        L8a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ut.awe90"
            java.lang.String r0 = "gelisfac"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "getEventListenerFromActivity fail: "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "AwemeUtils"
            X.C779860Ubl.LIZIZ(r0, r1)
            r2 = r5
            goto La8
        La7:
            r2 = r5
        La8:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r2 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r2
            if (r2 == 0) goto Lba
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r2.getCurViewHolder()
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = r0.getVideoItemParams()
        Lba:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.AwemeUtils.LIZLLL():com.ss.android.ugc.aweme.feed.model.VideoItemParams");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC2238708j8 LIZIZ(Fragment fragment) {
        InterfaceC2238708j8 interfaceC2238708j8;
        Fragment fragmentLLILII;
        if (fragment instanceof C140Z) {
            return ((C140Z) fragment).HV();
        }
        if (fragment instanceof InterfaceC1339640kr9) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                AbstractC21647719h2.w.getClass();
                Fragment fragmentYk1 = C565630M0g.LIZ(activity).Yk1();
                if (fragmentYk1 != 0) {
                    boolean z = fragmentYk1 instanceof InterfaceC2209291BSa;
                    if (z) {
                        fragmentLLILII = ((InterfaceC2209291BSa) fragmentYk1).u2();
                    } else if (fragmentYk1 instanceof C1BSX) {
                        fragmentLLILII = ((C1BSX) fragmentYk1).LIZIZ();
                    } else if (fragmentYk1 instanceof C1BXO) {
                        fragmentLLILII = ((C1BXO) fragmentYk1).LLILII();
                    } else {
                        boolean z2 = fragmentYk1 instanceof C140Z;
                        fragmentLLILII = fragmentYk1;
                        if (!z2) {
                            fragmentLLILII = null;
                        }
                    }
                    if (fragmentLLILII instanceof C140Z) {
                        LIZ.getClass();
                        return LIZIZ(fragmentLLILII);
                    }
                    if (z) {
                        LIZ.getClass();
                        BaseListFragmentPanel baseListFragmentPanelLIZJ = LIZJ();
                        if (baseListFragmentPanelLIZJ != null) {
                            return baseListFragmentPanelLIZJ;
                        }
                    }
                }
            }
        } else if (fragment instanceof InterfaceC1688750twE) {
            IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragment).r2();
            if ((iBaseListFragmentPanelR2 instanceof InterfaceC2238708j8) && (interfaceC2238708j8 = (InterfaceC2238708j8) iBaseListFragmentPanelR2) != null) {
                return interfaceC2238708j8;
            }
        }
        return null;
    }
}
