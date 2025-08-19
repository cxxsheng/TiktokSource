package com.ss.android.ugc.aweme.services.social.closefriends;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;

/* loaded from: classes24.dex */
public interface IMomentCameraFragment {

    /* loaded from: classes30.dex */
    public interface OnStateChangeListener {
        void onBrushClick();

        void onStateChange(MomentStageChangeEvent momentStageChangeEvent);

        void onTextStickerMoveBegin();

        void onTextStickerMoveEnd();
    }

    void attachTabHost(ViewGroup viewGroup);

    boolean dealBackPressed();

    Fragment getFragment();

    void initPermissionLayout(ViewGroup viewGroup, ImageView imageView, Function0<Unit> function0, Function1<? super Function0<Unit>, Unit> function1);

    void nav2DefaultTab();

    void setCameraSwitch(boolean z);

    void setCameraViewAlpha(float f);

    void setViewBackgroundColor(int i);

    void updatePermissionStatusIfNeed();

    public static final class DefaultImpls {
        public static void nav2DefaultTab(IMomentCameraFragment iMomentCameraFragment) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void initPermissionLayout$default(IMomentCameraFragment iMomentCameraFragment, ViewGroup viewGroup, ImageView imageView, Function0 function0, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    imageView = null;
                }
                if ((i & 4) != 0) {
                    function0 = AFLambdaS327S0000000_29.get$arr$(501);
                }
                if ((i & 8) != 0) {
                    function1 = AFLambdaS387S0000000_29.get$arr$(171);
                }
                iMomentCameraFragment.initPermissionLayout(viewGroup, imageView, function0, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initPermissionLayout");
        }
    }
}
