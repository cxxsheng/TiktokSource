package com.ss.android.ugc.aweme.setting.ui.widget;

import X.AnonymousClass1164;
import X.C0XNL;
import X.C781802uj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingSwitchTitle;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacySettingsRelationAndPrivacySectionView extends LinearLayout {
    public final CommonItemView a;
    public final CommonItemView b;
    public final CommonItemView c;
    public final CommonItemView d;
    public final CommonItemView e;
    public final CommonItemView f;
    public final CommonItemView g;
    public final CommonItemView h;
    public final CommonItemView i;
    public final CommonItemView j;
    public final CommonItemView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final CommonItemView f12319m;
    public final CommonItemView n;
    public final CommonItemView o;
    public final CommonItemView p;
    public final CommonItemView q;

    public final CommonItemView getBlockList() {
        return this.p;
    }

    public final CommonItemView getFansPage() {
        return this.f;
    }

    public final CommonItemView getFindMyWay() {
        return this.a;
    }

    public final CommonItemView getFollowList() {
        return this.e;
    }

    public final CommonItemView getFollowingAndFollowerList() {
        return this.d;
    }

    public final CommonItemView getMateAddPermission() {
        return this.b;
    }

    public final CommonItemView getNotFriendCanSeeSomeStoryCover() {
        return this.o;
    }

    public final CommonItemView getNotLetHimSee() {
        return this.k;
    }

    public final CommonItemView getNotSeeDaily() {
        return this.f12319m;
    }

    public final CommonItemView getNotSeeHim() {
        return this.j;
    }

    public final CommonItemView getNotShowDaily() {
        return this.n;
    }

    public final CommonItemView getPrivateAccount() {
        return this.q;
    }

    public final CommonItemView getRecentlyRemovedFriendList() {
        return this.h;
    }

    public final CommonItemView getRecommendFamiliar() {
        return this.c;
    }

    public final CommonItemView getRecommendFamiliarToMe() {
        return this.g;
    }

    public final CommonItemView getShowIronFans() {
        return this.i;
    }

    public final View getStoryPermissionContainer() {
        return this.l;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.w.PrivacySettingsRelationAndPrivacySectionView", "com_ss_android_ugc_aweme_setting_ui_widget_PrivacySettingsRelationAndPrivacySectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacySettingsRelationAndPrivacySectionView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d331a, this, true);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xyv);
        if (textView != null) {
            textView.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f117dfa));
        }
        this.a = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_find_my_way);
        CommonItemView commonItemView = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_mate_add_permission);
        CommonItemView commonItemView2 = null;
        if (commonItemView != null) {
            commonItemView.setLeftTextOnly((String) MateAddPermissionSettingSwitchTitle.LIZ.getValue());
        } else {
            commonItemView = null;
        }
        this.b = commonItemView;
        CommonItemView commonItemView3 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_recommend_familiar);
        commonItemView3.setLeftTextOnly(CloseRecommendPageSettings.LIZ(((C781802uj) CloseRecommendPageSettings.LIZIZ.getValue()).LIZJ(), "推荐可能认识的人"));
        this.c = commonItemView3;
        this.d = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_follow_and_follower_list);
        this.e = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_follow_list);
        this.f = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_fans_page);
        this.g = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_less_recommend_to_me);
        this.h = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_recently_removed_friend_list);
        this.i = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_follow_disable_iron_fans);
        CommonItemView commonItemView4 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_not_see_him);
        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
        commonItemView4.setLeftTextOnly(anonymousClass1164.LJIJI().LJIIL());
        this.j = commonItemView4;
        CommonItemView commonItemView5 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_not_let_him_see);
        commonItemView5.setLeftTextOnly(anonymousClass1164.LJIJI().LJIILJJIL());
        this.k = commonItemView5;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y_c_res_0x7f0aa485);
        CommonItemView commonItemView6 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_not_see_daily);
        commonItemView6.setLeftTextOnly(anonymousClass1164.LJIJI().LJIIJJI());
        this.f12319m = commonItemView6;
        CommonItemView commonItemView7 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_not_show_daily);
        commonItemView7.setLeftTextOnly(anonymousClass1164.LJIJI().LJIILLIIL());
        this.n = commonItemView7;
        CommonItemView commonItemView8 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_not_friend_see_some_story);
        if (commonItemView8 != null) {
            commonItemView8.setLeftTextOnly(anonymousClass1164.LJIJI().LJ());
            commonItemView2 = commonItemView8;
        }
        this.o = commonItemView2;
        this.p = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_block_list);
        this.q = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.privacy_item_private_account);
    }
}
