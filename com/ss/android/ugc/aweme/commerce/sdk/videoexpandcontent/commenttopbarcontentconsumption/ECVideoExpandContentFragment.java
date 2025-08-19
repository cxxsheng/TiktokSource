package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.commenttopbarcontentconsumption;

import X.C04DP;
import X.C1334050ki8;
import X.C1334060ki9;
import X.C19K3;
import X.C1EED;
import android.app.Dialog;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ECVideoExpandContentFragment extends ToggleBottomSheetFragment {
    public static final C1EED Companion = new Object() { // from class: X.1EED
    };
    public final C04DP closeListener;
    public int expandedHeight;
    public boolean isExpanded;
    public boolean isFirstResume;
    public boolean mIsVideoOriginalPlaying;
    public float mLastOffset;
    public int peekHeight;
    public final C19K3 playerService;
    public FrameLayout videoDoubleFeedContainer;
    public ECVideoDoubleFeedDetailFragment videoDoubleFeedDetailFragment;
    public VideoExpandContentParam videoExpandContentParam;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d0d6a;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public int getInitialState() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0d6b;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/videoexpandcontent/commenttopbarcontentconsumption/ECVideoExpandContentFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECVideoExpandContentFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public String getTAG() {
        return "javaClass";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public boolean skipCollapsed() {
        return false;
    }

    public final C04DP getCloseListener() {
        return this.closeListener;
    }

    private final void pauseVideoPlaying() {
        this.playerService.pauseVideoPlaying(this.videoDoubleFeedContainer);
    }

    private final void recoverAudio() {
        this.playerService.recoverAudio();
    }

    private final void recoverVideo() {
        this.playerService.recoverVideo();
    }

    private final void resumeVideoPlaying() {
        recoverAudio();
        recoverVideo();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public Integer getHeight() {
        return Integer.valueOf(this.expandedHeight);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public Integer getPeekHeightImpl() {
        return Integer.valueOf(this.peekHeight);
    }

    private final void recordVideoPlayRelativeInfo() {
        this.mIsVideoOriginalPlaying = this.playerService.isPlaying();
    }

    private final void toggleVideoStateByExpandedState() {
        if (isResumed()) {
            if (this.isExpanded) {
                pauseVideoPlaying();
            } else {
                resumeVideoPlaying();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        if (this.mIsVideoOriginalPlaying && !this.playerService.isPlaying()) {
            resumeVideoPlaying();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (!this.mIsVideoOriginalPlaying) {
            this.playerService.interruptResumePlayerOnResume(true, getContext());
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.isExpanded) {
            pauseVideoPlaying();
        }
        if (this.isFirstResume) {
            recordVideoPlayRelativeInfo();
            this.isFirstResume = false;
        }
    }

    public ECVideoExpandContentFragment() {
        if (C1334050ki8.LIZIZ == 0) {
            C1334060ki9.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        this.peekHeight = C1334050ki8.LIZIZ;
        if (C1334050ki8.LIZJ == 0) {
            C1334060ki9.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        this.expandedHeight = C1334050ki8.LIZJ;
        this.isFirstResume = true;
        this.playerService = new C19K3();
        this.closeListener = new C04DP() { // from class: X.1EEB
            {
                super(0);
            }

            @Override // X.C04DP
            public final void LIZ(View v) {
                DialogFragment dialogFragment;
                Intrinsics.checkNotNullParameter(v, "v");
                ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment = this.c.videoDoubleFeedDetailFragment;
                if (eCVideoDoubleFeedDetailFragment != null && !eCVideoDoubleFeedDetailFragment.isDetached() && !eCVideoDoubleFeedDetailFragment.isDestroyed() && eCVideoDoubleFeedDetailFragment.getActivity() != null && (dialogFragment = eCVideoDoubleFeedDetailFragment.o) != null) {
                    dialogFragment.dismiss();
                }
            }
        };
    }

    private final void initVideoDoubleFeedDetailFragment() {
        VideoDoubleFeedParam videoDoubleFeedParam;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment = new ECVideoDoubleFeedDetailFragment();
        Bundle bundle = new Bundle();
        VideoExpandContentParam videoExpandContentParam = this.videoExpandContentParam;
        if (videoExpandContentParam == null || (videoDoubleFeedParam = videoExpandContentParam.getVideoDoubleFeedParam()) == null) {
            videoDoubleFeedParam = new VideoDoubleFeedParam("", null, null, null, 0, 0, null, null);
        }
        bundle.putSerializable("param_key", videoDoubleFeedParam);
        eCVideoDoubleFeedDetailFragment.setArguments(bundle);
        eCVideoDoubleFeedDetailFragment.q = this.mIsVideoOriginalPlaying;
        eCVideoDoubleFeedDetailFragment.o = this;
        C04DP c04dp = this.closeListener;
        Intrinsics.checkNotNullParameter(c04dp, "<set-?>");
        eCVideoDoubleFeedDetailFragment.s = c04dp;
        this.videoDoubleFeedDetailFragment = eCVideoDoubleFeedDetailFragment;
        Intrinsics.checkNotNull(eCVideoDoubleFeedDetailFragment);
        fragmentTransactionBeginTransaction.add(R.id._4ey_res_0x7f0ac56f, eCVideoDoubleFeedDetailFragment);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        FrameLayout frameLayout;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            frameLayout = (FrameLayout) dialog.findViewById(R.id._4ey_res_0x7f0ac56f);
        } else {
            frameLayout = null;
        }
        this.videoDoubleFeedContainer = frameLayout;
        VideoExpandContentParam videoExpandContentParam = this.videoExpandContentParam;
        if (videoExpandContentParam != null && videoExpandContentParam.getSceneId() == 1) {
            initVideoDoubleFeedDetailFragment();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        VideoExpandContentParam videoExpandContentParam;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            obj = arguments.get("param_key");
        }
        if ((obj instanceof VideoExpandContentParam) && (videoExpandContentParam = (VideoExpandContentParam) obj) != null) {
            this.videoExpandContentParam = videoExpandContentParam;
            int totalPanelHeight = videoExpandContentParam.getTotalPanelHeight();
            if (totalPanelHeight > 0) {
                this.peekHeight = totalPanelHeight;
                if (videoExpandContentParam.getScreenSize() == 0) {
                    this.expandedHeight = totalPanelHeight;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public void stateChange(boolean z) {
        boolean z2;
        VideoExpandContentParam videoExpandContentParam;
        VideoExpandContentParam videoExpandContentParam2;
        super.stateChange(z);
        boolean z3 = true;
        if (z && (videoExpandContentParam2 = this.videoExpandContentParam) != null && videoExpandContentParam2.getScreenSize() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isExpanded = z2;
        ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment = this.videoDoubleFeedDetailFragment;
        if (eCVideoDoubleFeedDetailFragment != null) {
            if (!z || (videoExpandContentParam = this.videoExpandContentParam) == null || videoExpandContentParam.getScreenSize() != 1) {
                z3 = false;
            }
            eCVideoDoubleFeedDetailFragment.p = z3;
        }
        if (this.mIsVideoOriginalPlaying) {
            toggleVideoStateByExpandedState();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment
    public void onOffset(float f) {
        super.onOffset(f);
        if (this.mLastOffset < 0.4f && f >= 0.4f) {
            BottomSheetBehavior<View> bottomSheetBehaviorPossibleBehavior = possibleBehavior();
            if (bottomSheetBehaviorPossibleBehavior != null) {
                bottomSheetBehaviorPossibleBehavior.setState(3);
            }
            View viewPossibleSheet = possibleSheet();
            if (viewPossibleSheet != null) {
                viewPossibleSheet.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            }
        }
        if (this.mLastOffset >= 0.4f && f < 0.4f) {
            BottomSheetBehavior<View> bottomSheetBehaviorPossibleBehavior2 = possibleBehavior();
            if (bottomSheetBehaviorPossibleBehavior2 != null) {
                bottomSheetBehaviorPossibleBehavior2.setState(4);
            }
            View viewPossibleSheet2 = possibleSheet();
            if (viewPossibleSheet2 != null) {
                viewPossibleSheet2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            }
        }
        this.mLastOffset = f;
    }
}
