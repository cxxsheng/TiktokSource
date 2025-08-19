package com.ss.android.ugc.aweme.homepage.monitor.scroll;

import X.C788130Up6;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.ScrollLogScene;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorOptExp;
import com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ScrollInBottomMonitorHandler implements IHomeScrollMonitorHandler {
    public static volatile ScrollInBottomMonitorHandler LIZIZ;
    public boolean LIZ;

    public static ScrollInBottomMonitorHandler LIZLLL() {
        if (LIZIZ == null) {
            synchronized (ScrollInBottomMonitorHandler.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ScrollInBottomMonitorHandler();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final void LIZJ(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final boolean isEnable() {
        if ((HomeScrollMonitorOptExp.LIZ() & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final void LIZIZ(String msg, ScrollLogScene scrollLogScene) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(scrollLogScene, "scrollLogScene");
        if (scrollLogScene == ScrollLogScene.SCROLL_IN_BOTTOM) {
            this.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final String LIZ(UploadReason reason, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        ScrollableViewPager viewPager = null;
        if (!this.LIZ) {
            return null;
        }
        this.LIZ = false;
        if (fragmentActivity == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, fragmentActivity);
        if (iScrollSwitchAbility != null) {
            viewPager = iScrollSwitchAbility.getViewPager();
        }
        if ((viewPager instanceof MainScrollableViewPager) && viewPager != null) {
            viewPager.LJJJJJL();
            return "Clear scroll area cache";
        }
        return "Clear scroll area cache";
    }
}
