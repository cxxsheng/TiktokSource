package com.ss.android.ugc.aweme.comment.viewmodel;

import X.C1058120dX5;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentHeaderHeightFixSetting;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class CommentOrientationViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(230));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(229));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(228));
    public boolean d;
    public boolean e;
    public Long f;

    public final MutableLiveData<Integer> Zk1() {
        return (MutableLiveData) this.a.getValue();
    }

    public final boolean dl1() {
        Integer value = Zk1().getValue();
        if (value != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isPortrait() {
        Integer value = Zk1().getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean cl1(View view) {
        ViewPager viewPager;
        PagerAdapter adapter;
        if (!((Boolean) CommentHeaderHeightFixSetting.LIZ.getValue()).booleanValue() || !(view instanceof ViewPager) || (viewPager = (ViewPager) view) == null || (adapter = viewPager.getAdapter()) == null || adapter.getCount() <= 1) {
            return true;
        }
        return false;
    }

    public final int al1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isPortrait() && !this.e) {
            Long l = this.f;
            if (l != null) {
                return (int) l.longValue();
            }
            if (C1058120dX5.LIZIZ()) {
                return C1058120dX5.LIZ(context);
            }
            return -2;
        }
        return -2;
    }

    public void gl1(View bgView) {
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBgView bgView=");
        sb.append(bgView);
        CrashlyticsWrapper.log(4, "CommentOrientation", StringBuilderCache.release(sb));
        if (dl1()) {
            Drawable background = bgView.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setCornerRadii(new float[]{UnitUtils.dp2px(8.0d), UnitUtils.dp2px(8.0d), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        }
    }

    public boolean fl1(FragmentActivity activity, VideoCommentPageParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity.getResources().getConfiguration().orientation == 2 && TextUtils.equals(param.getEnterFrom(), "landscape_mode")) || param.getOrientationMode() == 1) {
            return true;
        }
        return false;
    }

    public final void kl1(Context context, View viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        int iAl1 = al1(context);
        viewGroup.getLayoutParams().height = iAl1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewGroupHeight afterH=");
        sb.append(iAl1);
        CrashlyticsWrapper.log(4, "CommentOrientation", StringBuilderCache.release(sb));
        viewGroup.requestLayout();
    }

    public int bl1(Context context, boolean z) throws Resources.NotFoundException {
        int iDp2px;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getViewPagerHeight withExtra=");
        sb.append(z);
        sb.append(", isPortrait=");
        sb.append(isPortrait());
        sb.append(", initLandscape=");
        sb.append(this.e);
        sb.append(", customHeight=");
        sb.append(this.f);
        CrashlyticsWrapper.log(4, "CommentOrientation", StringBuilderCache.release(sb));
        if (isPortrait() && !this.e && (!C1058120dX5.LIZIZ()) && this.f == null) {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701e1);
            if (z) {
                iDp2px = UnitUtils.dp2px(40.0d);
            } else {
                iDp2px = 0;
            }
            return dimensionPixelSize + iDp2px;
        }
        return -1;
    }

    public final void el1(int i, boolean z) {
        this.d = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOrientation orientation=");
        sb.append(i);
        sb.append(", orientationLiveData=");
        sb.append(Zk1().getValue());
        sb.append(", initLandscape=");
        sb.append(this.e);
        sb.append(", resetInitLandscape=");
        sb.append(z);
        CrashlyticsWrapper.log(4, "CommentOrientation", StringBuilderCache.release(sb));
        Integer value = Zk1().getValue();
        if (value != null && value.intValue() == i && !this.e) {
            return;
        }
        if (z) {
            this.e = false;
        }
        Zk1().setValue(Integer.valueOf(i));
    }

    public final void hl1(Context context, View container) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        if (isPortrait() && !this.e) {
            iLIZJ = -1;
        } else {
            iLIZJ = (int) CommentHelper.LIZJ(context, true);
        }
        layoutParams.width = iLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCommentPanelWidth width=");
        sb.append(container.getLayoutParams().width);
        CrashlyticsWrapper.log(4, "CommentOrientation", StringBuilderCache.release(sb));
        container.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void il1(androidx.fragment.app.FragmentActivity r10, com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout r11) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateNestedLayoutOrientation initLandscape="
            r1.append(r0)
            boolean r0 = r9.e
            r1.append(r0)
            java.lang.String r0 = ", isLandscape="
            r1.append(r0)
            boolean r0 = r9.dl1()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4 = 4
            java.lang.String r3 = "CommentOrientation"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r3, r0)
            boolean r0 = r9.dl1()
            r7 = 1
            r5 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            r8 = -1
            r2 = 0
            r6 = 0
            if (r0 != 0) goto L7a
            boolean r0 = r9.e
            if (r0 != 0) goto L7a
            if (r11 == 0) goto L65
            r11.setOrientation(r7)
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto L4d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto L4d
            r0.width = r8
        L4d:
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto L5b
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto L5b
            r0.height = r6
        L5b:
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto L65
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
        L65:
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
            if (r2 == 0) goto L6b
            r2.weight = r1
        L6b:
            if (r11 == 0) goto L79
            r11.setTranslationX(r5)
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto L79
            r0.requestLayout()
        L79:
            return
        L7a:
            if (r11 == 0) goto Le7
            r11.setOrientation(r6)
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto L8d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto L8d
            r0.width = r6
        L8d:
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto L9b
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto L9b
            r0.height = r8
        L9b:
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto Le7
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
        La5:
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            if (r0 == 0) goto Lab
            r0.weight = r1
        Lab:
            if (r11 == 0) goto Lb0
            r11.setTranslationY(r5)
        Lb0:
            boolean r0 = r9.e
            if (r0 == 0) goto Le4
            if (r11 == 0) goto Lc6
            float r0 = com.ss.android.ugc.aweme.comment.util.CommentHelper.LIZJ(r10, r7)
            r11.setTranslationX(r0)
        Lbd:
            android.view.View r0 = r11.getPlaceHolderView()
            if (r0 == 0) goto Lc6
            r0.requestLayout()
        Lc6:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateNestedLayoutOrientation translationX="
            r1.append(r0)
            if (r11 == 0) goto Ld9
            float r0 = r11.getTranslationX()
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
        Ld9:
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r3, r0)
            return
        Le4:
            if (r11 == 0) goto Lc6
            goto Lbd
        Le7:
            r0 = r2
            goto La5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel.il1(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout):void");
    }

    public final void ll1(Context context, View viewPager, boolean z) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        int iBl1 = bl1(context, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewPagerHeight withExtra=");
        sb.append(z);
        sb.append(", afterH=");
        sb.append(iBl1);
        CrashlyticsWrapper.log(4, "CommentOrientation", StringBuilderCache.release(sb));
        viewPager.getLayoutParams().height = iBl1;
        viewPager.requestLayout();
    }

    public final void jl1(FragmentActivity context, CommentNestedLayout commentNestedLayout, ViewGroup bgView, View viewPager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commentNestedLayout, "commentNestedLayout");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        gl1(bgView);
        hl1(context, commentNestedLayout);
        il1(context, commentNestedLayout);
        kl1(context, bgView);
        ll1(context, viewPager, cl1(viewPager));
    }

    public static void Yk1(CommentOrientationViewModel commentOrientationViewModel, Context context, View viewGroup, View viewPager, Long l, int i) throws Resources.NotFoundException {
        if ((i & 16) != 0) {
            l = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        commentOrientationViewModel.f = l;
        commentOrientationViewModel.kl1(context, viewGroup);
        commentOrientationViewModel.ll1(context, viewPager, cl1(viewPager));
    }
}
