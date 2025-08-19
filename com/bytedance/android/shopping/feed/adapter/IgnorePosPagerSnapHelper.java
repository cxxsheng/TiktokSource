package com.bytedance.android.shopping.feed.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IgnorePosPagerSnapHelper extends PagerSnapHelper {
    public final List<Integer> LIZ = new ArrayList();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IgnorePosPagerSnapHelper$ecInflowHolderPosOpt$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.feed.adapter.IgnorePosPagerSnapHelper$ecInflowHolderPosOpt$2
        /* JADX WARN: Removed duplicated region for block: B:32:0x007f A[PHI: r0
          0x007f: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00af, B:31:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Integer invoke() {
            /*
                r5 = this;
                r0 = 0
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                r4 = 1
                java.lang.String r2 = "ecom_inflow_holder_pos_opt"
                if (r0 == 0) goto L67
                com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
                java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
                if (r0 == 0) goto L35
                com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
                if (r0 == 0) goto L35
                java.lang.Object r0 = r0.getRawValue(r2)
                if (r0 == 0) goto L35
            L26:
                java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            L2a:
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
            L35:
                boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                if (r0 == 0) goto L53
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L4d
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L4e
            L4d:
                r0 = r3
            L4e:
                java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
                goto L26
            L53:
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L65
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L26
            L65:
                r0 = r3
                goto L26
            L67:
                com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
                java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
                if (r0 == 0) goto L81
                com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
                if (r0 == 0) goto L81
                java.lang.Object r0 = r0.getRawValue(r2)
                if (r0 == 0) goto L81
            L7f:
                r3 = r0
                goto L2a
            L81:
                boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                if (r0 == 0) goto L9f
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L99
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L9a
            L99:
                r0 = r3
            L9a:
                java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
                goto L2a
            L9f:
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L2a
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L7f
                goto L2a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.adapter.IgnorePosPagerSnapHelper$ecInflowHolderPosOpt$2.invoke():java.lang.Object");
        }
    });
    public double LIZJ;

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelperCreateVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
            Intrinsics.checkNotNullExpressionValue(orientationHelperCreateVerticalHelper, "createVerticalHelper(...)");
            return LIZ(layoutManager, orientationHelperCreateVerticalHelper);
        }
        if (layoutManager.canScrollHorizontally()) {
            OrientationHelper orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
            Intrinsics.checkNotNullExpressionValue(orientationHelperCreateHorizontalHelper, "createHorizontalHelper(...)");
            return LIZ(layoutManager, orientationHelperCreateHorizontalHelper);
        }
        return null;
    }

    public final View LIZ(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int end;
        int position;
        int iAbs;
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount != 0) {
            if (layoutManager.getClipToPadding()) {
                end = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
            } else {
                end = orientationHelper.getEnd() / 2;
            }
            int i = UserPublishActiveness.INVALID_VALUE;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = layoutManager.getChildAt(i2);
                if (childAt != null) {
                    position = layoutManager.getPosition(childAt);
                } else {
                    position = -1;
                }
                if (!((ArrayList) this.LIZ).contains(Integer.valueOf(position)) && childAt != null && (iAbs = Math.abs((orientationHelper.getDecoratedStart(childAt) + (orientationHelper.getDecoratedMeasurement(childAt) / 2)) - end)) < i) {
                    view = childAt;
                    i = iAbs;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Context context;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (((Number) this.LIZIZ.getValue()).intValue() == 1) {
            int[] iArr = new int[2];
            iArr[0] = 0;
            if (targetView instanceof BaseCardDetailView) {
                OrientationHelper orientationHelperCreateVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
                Intrinsics.checkNotNullExpressionValue(orientationHelperCreateVerticalHelper, "createVerticalHelper(...)");
                if (this.LIZJ == 0.0d && (context = targetView.getContext()) != null) {
                    this.LIZJ = (ScreenUtils.getScreenHeight(context) * 0.05d) + ScreenUtils.getStatusBarHeightNew();
                }
                iArr[1] = (orientationHelperCreateVerticalHelper.getDecoratedStart(targetView) - orientationHelperCreateVerticalHelper.getStartAfterPadding()) - ((int) this.LIZJ);
                return iArr;
            }
            OrientationHelper orientationHelperCreateVerticalHelper2 = OrientationHelper.createVerticalHelper(layoutManager);
            Intrinsics.checkNotNullExpressionValue(orientationHelperCreateVerticalHelper2, "createVerticalHelper(...)");
            iArr[1] = (orientationHelperCreateVerticalHelper2.getDecoratedStart(targetView) + (orientationHelperCreateVerticalHelper2.getDecoratedMeasurement(targetView) / 2)) - (orientationHelperCreateVerticalHelper2.getStartAfterPadding() + (orientationHelperCreateVerticalHelper2.getTotalSpace() / 2));
            return iArr;
        }
        return super.calculateDistanceToFinalSnap(layoutManager, targetView);
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        int iFindTargetSnapPosition = super.findTargetSnapPosition(layoutManager, i, i2);
        if (!layoutManager.canScrollHorizontally() ? i2 > 0 : i > 0) {
            z = true;
        } else {
            z = false;
        }
        if (((ArrayList) this.LIZ).contains(Integer.valueOf(iFindTargetSnapPosition))) {
            if (z) {
                return iFindTargetSnapPosition + 1;
            }
            return iFindTargetSnapPosition - 1;
        }
        return iFindTargetSnapPosition;
    }
}
