package com.ss.android.ugc.aweme.pad_impl.feed.right_menu;

import X.C1094730eU8;
import X.C2265731DfU;
import X.C689430QuI;
import X.C807250Veq;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenSynchronizationExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes44.dex */
public final class PadBusinessRightMenuServiceImpl implements IPadBusinessRightMenuOptService {
    public static volatile PadBusinessRightMenuServiceImpl LIZ;

    public static PadBusinessRightMenuServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (PadBusinessRightMenuServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessRightMenuServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final boolean LIZJ() {
        Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final int LIZIZ() {
        Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        Activity topActivity = ActivityStack.getTopActivity();
        int height = 0;
        if (topActivity == null) {
            return 0;
        }
        View viewFindViewById = topActivity.findViewById(R.id.b_b_res_0x7f0a12fa);
        if (viewFindViewById != null) {
            height = viewFindViewById.getHeight();
        }
        return C689430QuI.LIZIZ(height);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final float LJFF() {
        Activity topActivity;
        FragmentActivity fragmentActivity;
        Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if ((LIZJ() || IFoldCommonServiceDelegate.INSTANCE.LJ() || FeedLargeScreenAdaption.LIZJ()) && (topActivity = ActivityStack.getTopActivity()) != null) {
            if (topActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) topActivity;
            } else {
                fragmentActivity = null;
            }
            C807250Veq c807250VeqLIZLLL = LIZLLL(fragmentActivity);
            if (c807250VeqLIZLLL != null) {
                float f = c807250VeqLIZLLL.LIZIZ / 418.0f;
                if (f <= 1.0f) {
                    return f;
                }
            }
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final ArrayList<Integer> LIZ() {
        Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        ArrayList<Integer> arrayListArrayListOf = C1094730eU8.LIZ;
        if (arrayListArrayListOf == null) {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(R.id.be6), Integer.valueOf(R.id.f6p), Integer.valueOf(R.id.comment_layout), Integer.valueOf(R.id.d6d), Integer.valueOf(R.id.w6m), Integer.valueOf(R.id.v2e));
            if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                arrayListArrayListOf.add(Integer.valueOf(R.id.rj3));
            }
            C1094730eU8.LIZ = arrayListArrayListOf;
        }
        return arrayListArrayListOf;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final float LJ() {
        Activity topActivity;
        FragmentActivity fragmentActivity;
        Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (LIZJ() || IFoldCommonServiceDelegate.INSTANCE.LJ() || FeedLargeScreenAdaption.LIZJ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (DuxWindowAdaptManager.LJIILL() && (topActivity = ActivityStack.getTopActivity()) != null) {
                if (topActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) topActivity;
                } else {
                    fragmentActivity = null;
                }
                C807250Veq c807250VeqLIZLLL = LIZLLL(fragmentActivity);
                if (c807250VeqLIZLLL != null) {
                    float f = c807250VeqLIZLLL.LIZIZ / 418.0f;
                    if (f <= 1.0f) {
                        return f;
                    }
                }
            }
        }
        return 1.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final C807250Veq LIZLLL(FragmentActivity fragmentActivity) {
        C807250Veq c807250Veq;
        Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (fragmentActivity == null) {
            return null;
        }
        NextLiveData nextLiveDataLIZ = C2265731DfU.LIZ(fragmentActivity);
        if (nextLiveDataLIZ == null || (c807250Veq = (C807250Veq) nextLiveDataLIZ.getValue()) == null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((Context) fragmentActivity);
            breakPointConfig.setOrientation(1);
            duxWindowAdaptManager.getClass();
            BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
            BreakPointConfig breakPointConfig2 = new BreakPointConfig((Context) fragmentActivity);
            breakPointConfig2.setOrientation(2);
            return C2265731DfU.LIZIZ(fragmentActivity, new BreakPointUpdate(2, breakPointClassLJIILIIL, DuxWindowAdaptManager.LJIILIIL(breakPointConfig2), DuxWindowAdaptManager.LJII(fragmentActivity)));
        }
        return c807250Veq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f9  */
    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final androidx.fragment.app.FragmentActivity r6, final androidx.lifecycle.LifecycleOwner r7, final kotlin.jvm.functions.Function1<? super X.C807250Veq, kotlin.Unit> r8) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.feed.right_menu.PadBusinessRightMenuServiceImpl.LJI(androidx.fragment.app.FragmentActivity, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1):void");
    }
}
