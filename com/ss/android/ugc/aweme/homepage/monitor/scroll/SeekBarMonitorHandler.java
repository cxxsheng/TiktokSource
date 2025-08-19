package com.ss.android.ugc.aweme.homepage.monitor.scroll;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.ScrollLogScene;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorOptExp;
import com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SeekBarMonitorHandler implements IHomeScrollMonitorHandler {
    public static volatile SeekBarMonitorHandler LIZ;

    public static SeekBarMonitorHandler LIZLLL() {
        if (LIZ == null) {
            synchronized (SeekBarMonitorHandler.class) {
                if (LIZ == null) {
                    LIZ = new SeekBarMonitorHandler();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final boolean isEnable() {
        if ((HomeScrollMonitorOptExp.LIZ() & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final void LIZJ(Context context) {
        FragmentActivity fragmentActivity;
        if (context == null) {
            return;
        }
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        Activity activity = ViewUtils.getActivity(context);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        iCleanModeExecutorLJJIIJ.observeNonHolderClean(fragmentActivity, new Observer() { // from class: X.19WQ
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C19WV mPFScrollMonitorAbility;
                CleanModeCommand command = (CleanModeCommand) obj;
                Intrinsics.checkNotNullParameter(command, "command");
                if (Intrinsics.areEqual(command.LIZIZ, "seekBarDrag") && (mPFScrollMonitorAbility = EzHomePage.INSTANCE.getMPFScrollMonitorAbility()) != null) {
                    mPFScrollMonitorAbility.cg0(false);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final String LIZ(UploadReason reason, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler
    public final void LIZIZ(String msg, ScrollLogScene scrollLogScene) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(scrollLogScene, "scrollLogScene");
    }
}
