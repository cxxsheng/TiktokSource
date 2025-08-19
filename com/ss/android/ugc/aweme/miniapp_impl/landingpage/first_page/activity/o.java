package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class o implements DraggableMiniAppRecyclerViewAdapter.c {
    public final /* synthetic */ MiniAppLandingPageActivity LIZ;

    public o(MiniAppLandingPageActivity miniAppLandingPageActivity) {
        this.LIZ = miniAppLandingPageActivity;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter.c
    public final void LIZ(View item, LandingPageMiniAppInfo miniAppInfo, DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType type) throws Resources.NotFoundException {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(type, "type");
        MiniAppLandingPageActivity miniAppLandingPageActivity = this.LIZ;
        if (miniAppLandingPageActivity.w) {
            return;
        }
        miniAppLandingPageActivity.w = true;
        miniAppLandingPageActivity.K = miniAppInfo;
        miniAppLandingPageActivity.z = type;
        if (type == DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.RECENT_USED) {
            miniAppLandingPageActivity.j4();
            linearLayout = miniAppLandingPageActivity.d;
        } else {
            miniAppLandingPageActivity.h4();
            linearLayout = miniAppLandingPageActivity.f11244m;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(miniAppLandingPageActivity, R.anim.__res_0x7f01006f);
        animationLoadAnimation.setAnimationListener(new u(linearLayout));
        if (linearLayout != null) {
            linearLayout.startAnimation(animationLoadAnimation);
        }
        Rect rect = new Rect();
        item.getGlobalVisibleRect(rect);
        item.setVisibility(4);
        MiniAppLandingPageActivity miniAppLandingPageActivity2 = this.LIZ;
        int i = rect.left;
        int i2 = rect.top;
        String icon = miniAppInfo.getIcon();
        Intrinsics.checkNotNull(icon);
        SmartImageView smartImageView = miniAppLandingPageActivity2.x;
        if (smartImageView != null) {
            float dimension = miniAppLandingPageActivity2.getResources().getDimension(R.dimen.__res_0x7f070834) / miniAppLandingPageActivity2.getResources().getDimension(R.dimen.__res_0x7f070833);
            smartImageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.leftMargin = i;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(icon);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            smartImageView.animate().scaleX(dimension).scaleY(dimension).alpha(0.8f).start();
            smartImageView.requestLayout();
        }
        this.LIZ.L = item;
    }
}
