package com.bytedance.photodraweeview;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.photodraweeview.transition.ITransitionParams;
import com.bytedance.photodraweeview.transition.TransitionView;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ExtensionsKt {
    public static final void LIZIZ(View gone) {
        Intrinsics.checkNotNullParameter(gone, "$this$gone");
        gone.setVisibility(8);
    }

    public static final void LIZLLL(View visible) {
        Intrinsics.checkNotNullParameter(visible, "$this$visible");
        visible.setVisibility(0);
    }

    public static final int getDp(Number dp) {
        Intrinsics.checkNotNullParameter(dp, "$this$dp");
        float fFloatValue = dp.floatValue();
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
        return (int) TypedValue.applyDimension(1, fFloatValue, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics());
    }

    public static final GenericDraweeView LIZ(View findTopGenericDraweeView) {
        Intrinsics.checkNotNullParameter(findTopGenericDraweeView, "$this$findTopGenericDraweeView");
        if (findTopGenericDraweeView instanceof GenericDraweeView) {
            return (GenericDraweeView) findTopGenericDraweeView;
        }
        if (findTopGenericDraweeView instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) findTopGenericDraweeView;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(i)");
                GenericDraweeView genericDraweeViewLIZ = LIZ(childAt);
                if (genericDraweeViewLIZ instanceof GenericDraweeView) {
                    return genericDraweeViewLIZ;
                }
            }
        }
        return null;
    }

    public static final void LIZJ(TransitionView updateTransitionParamsFrom, ITransitionParams transitionParams) {
        Intrinsics.checkNotNullParameter(updateTransitionParamsFrom, "$this$updateTransitionParamsFrom");
        Intrinsics.checkNotNullParameter(transitionParams, "transitionParams");
        updateTransitionParamsFrom.setDragTransitionEnabled(transitionParams.isDragTransitionEnabled());
        updateTransitionParamsFrom.setMaxDragTransitionFactor(transitionParams.getMaxDragTransitionFactor());
        updateTransitionParamsFrom.setTransitionAnimationDuration(transitionParams.getTransitionAnimationDuration());
        updateTransitionParamsFrom.setSingleTagDismissEnabled(transitionParams.isSingleTagDismissEnabled());
        updateTransitionParamsFrom.setEnterTransitionStartRect(transitionParams.getEnterTransitionStartRect());
        updateTransitionParamsFrom.setRestoreTransitionProvider(transitionParams.getRestoreTransitionProvider());
        updateTransitionParamsFrom.setDismissAnimationType(transitionParams.getDismissAnimationType());
        updateTransitionParamsFrom.setPos(transitionParams.getPos());
    }

    public static View findCenterView$default(RecyclerView findCenterView, OrientationHelper orientationHelper, Integer num, int i, Object obj) {
        RecyclerView.LayoutManager layoutManager;
        int childCount;
        int end;
        int position;
        int iAbs;
        View view = null;
        if ((i & 2) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(findCenterView, "$this$findCenterView");
        if (orientationHelper != null && (layoutManager = findCenterView.getLayoutManager()) != null && (childCount = layoutManager.getChildCount()) != 0) {
            if (layoutManager.getClipToPadding()) {
                end = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
            } else {
                end = orientationHelper.getEnd() / 2;
            }
            int i2 = UserPublishActiveness.INVALID_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = layoutManager.getChildAt(i3);
                if (childAt != null) {
                    position = layoutManager.getPosition(childAt);
                } else {
                    position = -1;
                }
                if ((num == null || position != num.intValue()) && (iAbs = Math.abs((orientationHelper.getDecoratedStart(childAt) + (orientationHelper.getDecoratedMeasurement(childAt) / 2)) - end)) < i2) {
                    view = childAt;
                    i2 = iAbs;
                }
            }
        }
        return view;
    }
}
