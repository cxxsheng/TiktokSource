package com.ss.android.ugc.aweme.services;

import X.C0R12;
import X.C0RZS;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C756900Tfp;
import X.InterfaceC2274211DtA;
import X.InterfaceC2274321DtL;
import X.InterfaceC2274331DtM;
import X.InterfaceC2274341DtN;
import X.InterfaceC2274351DtO;
import X.InterfaceC2274361DtP;
import X.InterfaceC2274371DtQ;
import X.InterfaceC2274381DtR;
import X.InterfaceC2274421DtV;
import X.InterfaceC694490R5w;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class RecordPageFragmentService implements IRecordPageFragmentService {
    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public Class<? extends CommonPageFragment> getRecordPageFragmentClass() {
        return VideoRecordFragment.class;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isVideoRecordFragmentInStack() {
        return C2317371Fga.LJJIJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isVideoRecordFragmentVisible() {
        return C2317371Fga.LJJIJIIJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean recordVideoShouldNotResumeVideo() {
        return C2317371Fga.LJJIJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public LiveData<Boolean> videoRecordFragmentState() {
        return C2317371Fga.LJJIJL;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void monitorStartRecord() {
        C756900Tfp.LIZ().LJJIIJZLJL(true);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isVideoRecordFragmentAdded() {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        VideoRecordFragment videoRecordFragment;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ == null || (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) == null || (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) == null || !(activityLogicDelegate instanceof VideoRecordFragment) || (videoRecordFragment = (VideoRecordFragment) activityLogicDelegate) == null) {
            return false;
        }
        return videoRecordFragment.isShowingFragment();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onActivityFinish() {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            activityLogicDelegate.mo975getActivityDelegate().finish((C0R12) activityLogicDelegate);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onBackPress() {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            return activityLogicDelegate.mo975getActivityDelegate().onBackPressed((InterfaceC2274421DtV) activityLogicDelegate);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void resetRecordFragment() {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            activityLogicDelegate.mo976getLogicDelegate().resetRecordFragment();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean interceptMainActivityFinishByVideoRecordFragment() {
        IABTestService iABTestServiceAbTestService;
        IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
        if (orDefault$default != null && (iABTestServiceAbTestService = orDefault$default.abTestService()) != null && iABTestServiceAbTestService.enableVideoRecordFragment()) {
            Application application = C2317371Fga.LIZ;
            if (isVideoRecordFragmentVisible()) {
                return onActivityFinish();
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean dispatchTouchEvent(MotionEvent event) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            return activityLogicDelegate.mo975getActivityDelegate().dispatchTouchEvent(event, (InterfaceC2274341DtN) activityLogicDelegate);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isRecordActivity(Activity activity) {
        C0RZS c0rzsLJIILLIIL;
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && c0rzsLJIILLIIL.isRecordActivity(activity)) {
            return true;
        }
        if (!ToolVideoRecordFragment.LIZ()) {
            return false;
        }
        return C2317371Fga.LJJIJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void onConfigurationChanged(Configuration newConfig) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            activityLogicDelegate.mo975getActivityDelegate().onConfigurationChanged(newConfig, (InterfaceC2274331DtM) activityLogicDelegate);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onNewIntent(Intent intent) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        Intrinsics.checkNotNullParameter(intent, "intent");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            activityLogicDelegate.mo975getActivityDelegate().onNewIntent(intent, (InterfaceC2274381DtR) activityLogicDelegate);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void exitRecordFragment(boolean z, boolean z2) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            activityLogicDelegate.mo976getLogicDelegate().exitRecordFragment(z, z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            return activityLogicDelegate.mo975getActivityDelegate().onKeyDown(i, keyEvent, (InterfaceC2274351DtO) activityLogicDelegate);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            return activityLogicDelegate.mo975getActivityDelegate().onKeyLongPress(i, keyEvent, (InterfaceC2274361DtP) activityLogicDelegate);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            return activityLogicDelegate.mo975getActivityDelegate().onKeyUp(i, keyEvent, (InterfaceC2274371DtQ) activityLogicDelegate);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void onActivityResult(int i, int i2, Intent intent) {
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        if ((i != 12345 || i2 != -1 || intent == null || !intent.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT") || !intent.getBooleanExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT", false)) && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            activityLogicDelegate.mo975getActivityDelegate().onActivityResult(i, i2, intent, (InterfaceC2274211DtA) activityLogicDelegate, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        C0RZS c0rzsLJIILLIIL;
        InterfaceC694490R5w activityLogicDelegate;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null && (activityLogicDelegate = c0rzsLJIILLIIL.getActivityLogicDelegate()) != null) {
            activityLogicDelegate.mo975getActivityDelegate().onRequestPermissionsResult(i, permissions, grantResults, (InterfaceC2274321DtL) activityLogicDelegate);
            return true;
        }
        return false;
    }
}
