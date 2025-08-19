package com.ss.android.ugc.aweme.adaptation.singlecreation.utils;

import X.AbstractC2274071Dsw;
import X.AbstractC2275091Dua;
import X.C1775970wCu;
import X.C1898460zOT;
import X.C2268221DjV;
import X.C2268861DkX;
import X.C2268901Dkb;
import X.C2274001Dsp;
import X.C2275051DuW;
import X.C2275151Dug;
import X.C421590GYg;
import X.C620802Nn;
import X.InterfaceC2273981Dsn;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SCLauncherUtilKt {
    public static final void LIZIZ(final InterfaceC2273981Dsn activity, final SCreationPageTag sceneTag, final Bundle bundle, final C2268861DkX c2268861DkX) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.adaptation.singlecreation.utils.SCLauncherUtilKt$innerLaunchPageInSCActivity$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Code restructure failed: missing block: B:105:0x0288, code lost:
            
                com.ss.android.ugc.aweme.adaptation.singlecreation.utils.SCLauncherUtilKt.LIZLLL(r9, r10, r11, r12, r13, r14, r15, r1);
             */
            /* JADX WARN: Removed duplicated region for block: B:112:0x02be  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x02c5  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x02ee  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x02f2  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x030e  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x01ca  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 851
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.adaptation.singlecreation.utils.SCLauncherUtilKt$innerLaunchPageInSCActivity$1.invoke():java.lang.Object");
            }
        });
    }

    public static final void LIZ(InterfaceC2273981Dsn interfaceC2273981Dsn, String str, Object obj, int i) {
        List<Scene> sceneList;
        C2274001Dsp c2274001Dsp;
        Intrinsics.checkNotNullParameter(interfaceC2273981Dsn, "<this>");
        NavigationScene navigationSceneLJJIJ = interfaceC2273981Dsn.LJJIJ();
        if (navigationSceneLJJIJ != null && (sceneList = navigationSceneLJJIJ.getSceneList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : sceneList) {
                if (obj2 instanceof AbstractC2274071Dsw) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                AbstractC2274071Dsw abstractC2274071Dsw = (AbstractC2274071Dsw) next;
                if (str == null || Intrinsics.areEqual(abstractC2274071Dsw.c, str)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                AbstractC2274071Dsw abstractC2274071Dsw2 = (AbstractC2274071Dsw) it2.next();
                if ((obj instanceof C2274001Dsp) && (c2274001Dsp = (C2274001Dsp) obj) != null) {
                    abstractC2274071Dsw2.getClass();
                    abstractC2274071Dsw2.onActivityResult(i, c2274001Dsp.LIZ, c2274001Dsp.LIZIZ);
                }
            }
        }
    }

    public static final void LIZJ(Context context, SCreationPageTag sCreationPageTag, Bundle bundle, Integer num, Bundle bundle2) {
        Intent intent = new Intent(context, C2268221DjV.LIZ().LJJLJLI().LIZIZ());
        intent.putExtras(bundle);
        intent.putExtra("sc_activity", true);
        intent.putExtra("single_creation_page", sCreationPageTag.getTag());
        if (num != null) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intrinsics.checkNotNullParameter(context, "<this>");
            Activity activityLIZ = C421590GYg.LIZ(context);
            if (activityLIZ != null) {
                int iIntValue = num.intValue();
                largeTransaction.getClass();
                LargeTransaction.LIZJ(intent, false);
                activityLIZ.startActivityForResult(intent, iIntValue, bundle2);
                return;
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        LargeTransaction.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        LargeTransaction.LIZJ(intent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle2);
    }

    public static final void LIZLLL(Bundle bundle, final AbstractC2274071Dsw abstractC2274071Dsw, C2268861DkX c2268861DkX, InterfaceC2273981Dsn interfaceC2273981Dsn, SCreationPageTag sCreationPageTag, AbstractC2274071Dsw abstractC2274071Dsw2, NavigationScene navigationScene, C2268901Dkb c2268901Dkb) {
        final AbstractC2275091Dua c2275151Dug;
        C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_creation pushScene usePostInLifecycle=");
        sb.append(c2268901Dkb.LIZIZ);
        sb.append(", forDisableTranslucent=");
        sb.append(c2268901Dkb.LIZJ);
        sb.append(",forDisableAnim=");
        sb.append(c2268901Dkb.LIZLLL);
        sb.append(", hideView=");
        sb.append(c2268901Dkb.LJ);
        sb.append(",  args: ");
        sb.append(bundle);
        ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
        abstractC2274071Dsw.setArguments(bundle);
        if (c2268861DkX == null) {
            c2268861DkX = new C2268861DkX();
        }
        PublishPageAnimation.AnimPair animPairLLJJL = abstractC2274071Dsw.LLJJL();
        if (animPairLLJJL == null) {
            animPairLLJJL = new PublishPageAnimation.AnimPair(0, 0);
        }
        int iLIZ = C1775970wCu.LIZ(animPairLLJJL.a);
        int iLIZ2 = C1775970wCu.LIZ(animPairLLJJL.b);
        if ((iLIZ != 0 || iLIZ2 != 0) && !c2268901Dkb.LIZLLL) {
            c2275151Dug = new C2275151Dug(interfaceC2273981Dsn.getActivity(), iLIZ, iLIZ2);
        } else {
            c2275151Dug = new C2275051DuW();
        }
        if (c2268901Dkb.LJ && c2268901Dkb.LIZIZ && sCreationPageTag == SCreationPageTag.EDIT) {
            abstractC2274071Dsw2.LJJIII();
        }
        c2275151Dug.LIZIZ = new Runnable() { // from class: X.1Dso
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                abstractC2274071Dsw.onEnterAnimationComplete();
                c2275151Dug.LIZIZ = null;
            }
        };
        c2268861DkX.LIZJ = c2275151Dug;
        c2268861DkX.LIZLLL = c2268901Dkb.LIZ;
        c2268861DkX.LJ = c2268901Dkb.LIZIZ;
        c2268861DkX.LIZ = !c2268901Dkb.LIZJ;
        navigationScene.LLLILZLLLI(abstractC2274071Dsw, c2268861DkX.LIZ());
    }
}
