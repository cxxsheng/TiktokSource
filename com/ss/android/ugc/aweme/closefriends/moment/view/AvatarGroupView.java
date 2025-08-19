package com.ss.android.ugc.aweme.closefriends.moment.view;

import X.C04HK;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AvatarGroupView extends FrameLayout {
    public final int a;
    public final int b;
    public final int c;
    public List<BrowseItem> d;

    public final int LIZ(float f) {
        return (int) TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.v.AvatarGroupView", "com_ss_android_ugc_aweme_closefriends_moment_view_AvatarGroupView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAvatars(List<BrowseItem> list) {
        boolean z;
        UrlModel avatarThumb;
        this.d = list;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BrowseItem browseItem = (BrowseItem) obj;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int i3 = this.a;
                int i4 = this.b;
                int i5 = this.c;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                C04HK c04hk = new C04HK(context, i3, i4, i5, z);
                int i6 = this.a;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i6);
                layoutParams.setMargins(this.c * i, 0, 0, 0);
                layoutParams.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04hk, layoutParams);
                GenericDraweeHierarchy hierarchy = c04hk.getHierarchy();
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                hierarchy.setFailureImage(R.color.__res_0x7f060078);
                hierarchy.setPlaceholderImage(R.color.__res_0x7f060078);
                User user = browseItem.getUser();
                if (user != null) {
                    avatarThumb = user.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                FrescoHelper.LJIIJJI(avatarThumb, c04hk);
                addView(c04hk);
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04016e, R.attr.__res_0x7f040172, R.attr.__res_0x7f040173});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, LIZ(24.0f));
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, LIZ(16.0f));
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, LIZ(3.0f));
        typedArrayObtainStyledAttributes.recycle();
    }
}
