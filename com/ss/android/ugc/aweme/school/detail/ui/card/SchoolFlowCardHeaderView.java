package com.ss.android.ugc.aweme.school.detail.ui.card;

import X.C0XNL;
import X.C1345890l1E;
import X.C207520162h;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS58S0100000_21;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.view.MixVideoAvatarImageWithVerify;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SchoolFlowCardHeaderView extends FrameLayout {
    public final View a;
    public final FrameLayout b;
    public final CircleImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public AConsumerS106S0100000_19 g;
    public MixVideoAvatarImageWithVerify h;
    public Aweme i;

    private final String getTimeText() {
        Aweme aweme = this.i;
        if (aweme == null) {
            return null;
        }
        return C207520162h.LIZIZ(getContext(), aweme.getCreateTime() * 1000);
    }

    private final UserVerify getUserVerify() {
        User author;
        IRoom liveRoom;
        IBaseUser owner;
        String uri;
        List<String> urls;
        Integer numValueOf;
        String customVerify;
        String enterpriseVerifyReason;
        User author2;
        Aweme aweme = this.i;
        boolean z = false;
        int iValueOf = 0;
        if (aweme != null && aweme.isLive()) {
            z = true;
        }
        UserCertInfo accountCertInfoStruct = null;
        if (z) {
            Aweme aweme2 = this.i;
            if (aweme2 == null || (liveRoom = aweme2.getLiveRoom()) == null || (owner = liveRoom.getOwner()) == null || owner.getAvatarThumb() == null || owner.getAuthenticationInfo() == null) {
                return null;
            }
            UrlModel urlModel = new UrlModel();
            IImageModel avatarThumb = owner.getAvatarThumb();
            if (avatarThumb != null) {
                uri = avatarThumb.getUri();
            } else {
                uri = null;
            }
            urlModel.setUri(uri);
            IImageModel avatarThumb2 = owner.getAvatarThumb();
            if (avatarThumb2 != null) {
                urls = avatarThumb2.getUrls();
            } else {
                urls = null;
            }
            urlModel.setUrlList(urls);
            IImageModel avatarThumb3 = owner.getAvatarThumb();
            if (avatarThumb3 != null) {
                numValueOf = Integer.valueOf(avatarThumb3.getWidth());
            } else {
                numValueOf = 0;
            }
            urlModel.setWidth(numValueOf);
            IImageModel avatarThumb4 = owner.getAvatarThumb();
            if (avatarThumb4 != null) {
                iValueOf = Integer.valueOf(avatarThumb4.getHeight());
            }
            urlModel.setHeight(iValueOf);
            IAuthenticationInfo authenticationInfo = owner.getAuthenticationInfo();
            if (authenticationInfo != null) {
                customVerify = authenticationInfo.getCustomVerify();
            } else {
                customVerify = null;
            }
            IAuthenticationInfo authenticationInfo2 = owner.getAuthenticationInfo();
            if (authenticationInfo2 != null) {
                enterpriseVerifyReason = authenticationInfo2.getEnterpriseVerifyReason();
            } else {
                enterpriseVerifyReason = null;
            }
            Aweme aweme3 = this.i;
            if (aweme3 != null && (author2 = aweme3.getAuthor()) != null) {
                accountCertInfoStruct = author2.getAccountCertInfoStruct();
            }
            return new UserVerify(urlModel, customVerify, enterpriseVerifyReason, -1, null, accountCertInfoStruct);
        }
        Aweme aweme4 = this.i;
        if (aweme4 == null || (author = aweme4.getAuthor()) == null) {
            return null;
        }
        return new UserVerify(author.getAvatarThumb(), author.getCustomVerify(), author.getEnterpriseVerifyReason(), Integer.valueOf(author.getVerificationType()), author.getWeiboVerify(), author.getAccountCertInfoStruct());
    }

    public final void LIZ() {
        final CharSequence text;
        int verifyIconSize;
        int verifyIconSize2;
        UserCertInfo userCertInfo;
        String labelText;
        GenericDraweeHierarchy hierarchy;
        RoundingParams roundingParams;
        String nickname;
        UrlModel avatarThumb;
        Aweme aweme = this.i;
        if (aweme == null) {
            return;
        }
        String string = null;
        if (aweme.getAuthor() != null) {
            View view = this.a;
            if (view != null) {
                view.setVisibility(0);
            }
            if (this.g == null) {
                this.g = new AConsumerS106S0100000_19(this, 205);
            }
            int iDp2px = UnitUtils.dp2px(32.0d);
            CircleImageView circleImageView = this.c;
            User author = aweme.getAuthor();
            if (author != null) {
                avatarThumb = author.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            FrescoHelper.LIZLLL(circleImageView, avatarThumb, iDp2px, iDp2px, null);
        }
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            String strLIZLLL = UserNameUtils.LIZLLL(author2);
            if (!TextUtils.isEmpty(strLIZLLL)) {
                TextView textView = this.d;
                if (textView != null) {
                    textView.setText(strLIZLLL);
                }
            } else {
                Context context = getContext();
                User author3 = aweme.getAuthor();
                if (author3 != null) {
                    nickname = author3.getNickname();
                } else {
                    nickname = null;
                }
                SpannableString spannableStringLIZLLL = C1345890l1E.LIZLLL(context, 0, aweme.getNicknamePosition(), nickname);
                TextView textView2 = this.d;
                if (textView2 != null) {
                    textView2.setText(spannableStringLIZLLL);
                }
            }
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            text = textView3.getText();
        } else {
            text = null;
        }
        CircleImageView circleImageView2 = this.c;
        if (circleImageView2 != null) {
            Resources resources = circleImageView2.getResources();
            if (resources != null) {
                string = resources.getString(R.string.__res_0x7f110838, text);
            }
            circleImageView2.setContentDescription(string);
        }
        CircleImageView circleImageView3 = this.c;
        if (circleImageView3 != null && (hierarchy = circleImageView3.getHierarchy()) != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderWidth(UnitUtils.dp2px(0.5d));
            roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.LineReverse2));
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            ViewCompat.setAccessibilityDelegate(textView4, new AccessibilityDelegateCompat() { // from class: X.093Z
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setTooltipText(host.getResources().getString(R.string.__res_0x7f1130e1));
                    host.setContentDescription(text);
                }
            });
        }
        UserVerify userVerify = getUserVerify();
        if (userVerify != null && (userCertInfo = userVerify.getUserCertInfo()) != null && (labelText = userCertInfo.getLabelText()) != null && labelText.length() != 0) {
            TextView textView5 = this.f;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            TextView textView6 = this.f;
            if (textView6 != null) {
                textView6.setText(labelText);
            }
            TextView textView7 = this.e;
            if (textView7 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" · ");
                sb.append(getTimeText());
                textView7.setText(StringBuilderCache.release(sb));
            }
        } else {
            TextView textView8 = this.f;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            TextView textView9 = this.e;
            if (textView9 != null) {
                textView9.setText(getTimeText());
            }
        }
        CircleImageView circleImageView4 = this.c;
        if (circleImageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleImageView4, new ACListenerS58S0100000_21(this, 66));
        }
        TextView textView10 = this.d;
        if (textView10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView10, new ACListenerS42S0100000_4(this, 491));
        }
        if (this.h == null) {
            this.h = new MixVideoAvatarImageWithVerify(getContext());
            View view2 = this.a;
            if (view2 != null && (view2 instanceof ViewGroup)) {
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view2).setClipChildren(false);
            }
            FrameLayout frameLayout = this.b;
            if (frameLayout != null) {
                frameLayout.setClipChildren(false);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            float fDip2Px = UIUtils.dip2Px(getContext(), 40.0f);
            MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify = this.h;
            if (mixVideoAvatarImageWithVerify != null) {
                verifyIconSize = mixVideoAvatarImageWithVerify.getVerifyIconSize();
            } else {
                verifyIconSize = 0;
            }
            float f = 2;
            layoutParams.leftMargin = (int) ((fDip2Px - verifyIconSize) / f);
            float fDip2Px2 = UIUtils.dip2Px(getContext(), 40.0f);
            MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify2 = this.h;
            if (mixVideoAvatarImageWithVerify2 != null) {
                verifyIconSize2 = mixVideoAvatarImageWithVerify2.getVerifyIconSize();
            } else {
                verifyIconSize2 = 0;
            }
            layoutParams.topMargin = (int) ((fDip2Px2 - verifyIconSize2) / f);
            FrameLayout frameLayout2 = this.b;
            if (frameLayout2 != null) {
                frameLayout2.addView(this.h, layoutParams);
            }
        }
        MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify3 = this.h;
        if (mixVideoAvatarImageWithVerify3 != null) {
            mixVideoAvatarImageWithVerify3.setVisibility(0);
        }
        MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify4 = this.h;
        if (mixVideoAvatarImageWithVerify4 != null) {
            mixVideoAvatarImageWithVerify4.setUserData(userVerify);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.car.sch8", "com_ss_android_ugc_aweme_school_detail_ui_card_SchoolFlowCardHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolFlowCardHeaderView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4597, this, true);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ocl);
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_t_res_0x7f0a5f91);
        this.c = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.user_avatar);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_user_name);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._21__res_0x7f0abc7f);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3i__res_0x7f0abfd1);
    }
}
