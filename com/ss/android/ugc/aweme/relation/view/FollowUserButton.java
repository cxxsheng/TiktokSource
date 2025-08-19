package com.ss.android.ugc.aweme.relation.view;

import X.C0XNL;
import X.C1855070yGU;
import X.C19315810an;
import X.InterfaceC1382030lxW;
import X.InterfaceC1844340xzB;
import X.InterfaceC19320710ba;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.service.RelationService;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FollowUserButton extends FrameLayout implements InterfaceC1382030lxW {
    public int a;
    public RelationActionConfig b;
    public FollowUserButtonTextConfig c;
    public User d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public final Lazy k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FollowUserButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getMUnFollowedTextColorResId() {
        return R.color.ConstTextInverse;
    }

    public static /* synthetic */ void getTheme$annotations() {
    }

    public final void setFromUserCardView(boolean z) {
    }

    public final RelationActionConfig getConfig() {
        return this.b;
    }

    public final FollowUserButtonTextConfig getFollowUserButtonTextConfig() {
        return this.c;
    }

    public final int getMCurrentStatus() {
        return this.a;
    }

    public int getMFollowedBackgroundResId() {
        return this.g;
    }

    public final int getTheme() {
        return this.f;
    }

    public final TextView getTextView() {
        return getMTextView();
    }

    public final TextView getMTextView() {
        return (TextView) this.k.getValue();
    }

    private final int getMFollowedTextColorResId() {
        int i = this.f;
        if (i != 1) {
            if (i != 2) {
                return R.color.TextPrimary;
            }
            return R.color.ConstTextInverse;
        }
        return R.color.TextReverse;
    }

    public final CharSequence getFollowBackText() throws Resources.NotFoundException {
        String followBackText;
        FollowUserButtonTextConfig followUserButtonTextConfig = this.c;
        if (followUserButtonTextConfig != null && (followBackText = followUserButtonTextConfig.getFollowBackText()) != null) {
            return followBackText;
        }
        CharSequence text = getResources().getText(R.string.__res_0x7f1174ff);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final CharSequence getFollowText() throws Resources.NotFoundException {
        String followText;
        FollowUserButtonTextConfig followUserButtonTextConfig = this.c;
        if (followUserButtonTextConfig != null && (followText = followUserButtonTextConfig.getFollowText()) != null) {
            return followText;
        }
        CharSequence text = getResources().getText(R.string.__res_0x7f11314f);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final CharSequence getFollowedText() throws Resources.NotFoundException {
        String followedText;
        FollowUserButtonTextConfig followUserButtonTextConfig = this.c;
        if (followUserButtonTextConfig != null && (followedText = followUserButtonTextConfig.getFollowedText()) != null) {
            return followedText;
        }
        CharSequence text = getResources().getText(R.string.__res_0x7f1132a2);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        LifecycleOwner lifecycleOwner;
        RelationActionConfig relationActionConfig = this.b;
        if (relationActionConfig == null || (lifecycleOwner = relationActionConfig.LIZ) == null) {
            Activity activity = ViewUtils.getActivity(this);
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (ComponentActivity) activity;
        }
        return lifecycleOwner;
    }

    public final CharSequence getRequestedText() throws Resources.NotFoundException {
        String requestedText;
        FollowUserButtonTextConfig followUserButtonTextConfig = this.c;
        if (followUserButtonTextConfig != null && (requestedText = followUserButtonTextConfig.getRequestedText()) != null) {
            return requestedText;
        }
        CharSequence text = getResources().getText(R.string.__res_0x7f113291);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final CharSequence getDoubleFollowedText() {
        CharSequence text;
        FollowUserButtonTextConfig followUserButtonTextConfig = this.c;
        if (followUserButtonTextConfig == null || (text = followUserButtonTextConfig.getDoubleFollowedText()) == null) {
            text = getResources().getText(R.string.__res_0x7f1125b7);
        }
        Intrinsics.checkNotNull(text);
        RelationActionConfig relationActionConfig = this.b;
        String uid = null;
        if (relationActionConfig != null) {
            Integer numValueOf = Integer.valueOf(relationActionConfig.LJ);
            int i = 1;
            if (numValueOf != null) {
                if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                    if (numValueOf.intValue() == 3) {
                        InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
                        User user = this.d;
                        if (user != null) {
                            uid = user.getUid();
                        }
                        return interfaceC1844340xzBLJFF.LJII(uid);
                    }
                    return text;
                }
                InterfaceC19320710ba guideLightInteractionAfterFollowRecUserCard = RelationService.INSTANCE.getGuideLightInteractionAfterFollowRecUserCard();
                TextView textView = getTextView();
                User user2 = this.d;
                RelationActionConfig relationActionConfig2 = this.b;
                if (relationActionConfig2 != null) {
                    i = relationActionConfig2.LJ;
                }
                return guideLightInteractionAfterFollowRecUserCard.LIZ(text, textView, user2, i);
            }
            return text;
        }
        return text;
    }

    public final void setConfig(RelationActionConfig relationActionConfig) {
        this.b = relationActionConfig;
    }

    public final void setFollowUserButtonTextConfig(FollowUserButtonTextConfig followUserButtonTextConfig) {
        this.c = followUserButtonTextConfig;
    }

    public final void setFollowedBgResId(int i) {
        setMFollowedBackgroundResId(i);
    }

    public final void setMCurrentStatus(int i) {
        this.a = i;
    }

    public void setMFollowedBackgroundResId(int i) {
        this.g = i;
    }

    public final void setOnlineStatus(boolean z) {
        this.i = z;
    }

    public final void setPrivacyFollowRequestSupport(boolean z) {
        this.j = z;
    }

    public final void setShowFollowBackState(boolean z) {
        this.e = z;
    }

    public final void setTheme(int i) {
        this.f = i;
    }

    public final void setUnFollowBgResId(int i) {
        this.h = i;
    }

    public final void setUser(User user) {
        this.d = user;
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) throws Resources.NotFoundException {
        LJIIIZ(i, 0);
    }

    public final void setTextTypeface(Typeface typeface) {
        getMTextView().setTypeface(typeface);
    }

    private final void setTextAndContentDescription(CharSequence charSequence) {
        TextView mTextView = getMTextView();
        mTextView.setText(charSequence);
        mTextView.setImportantForAccessibility(2);
        setContentDescription(charSequence);
    }

    public final void setText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setTextAndContentDescription(text);
    }

    public final void setTextSize(float f) {
        getMTextView().setTextSize(1, f);
    }

    public final void setTextSizeSp(float f) {
        getMTextView().setTextSize(2, f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rel1.v.FollowUserButton", "com_ss_android_ugc_aweme_relation_view_FollowUserButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setFollowedText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setVisibility(0);
        setTextAndContentDescription(text);
        getMTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getMFollowedTextColorResId()));
        setBackgroundDrawable(ContextCompat.getDrawable(getContext(), getMFollowedBackgroundResId()));
    }

    public final void setUnFollowedText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setVisibility(0);
        setTextAndContentDescription(text);
        getMTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getMUnFollowedTextColorResId()));
        setBackgroundDrawable(ContextCompat.getDrawable(getContext(), this.h));
    }

    public void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        CharSequence followedText;
        int mFollowedTextColorResId;
        int mFollowedBackgroundResId;
        String uid;
        this.a = i;
        setVisibility(0);
        User user = this.d;
        if (this.j && user != null && C19315810an.LJIIJJI(user) && !C19315810an.LJIIJ(user)) {
            followedText = getContext().getString(R.string.__res_0x7f1184b0);
            Intrinsics.checkNotNullExpressionValue(followedText, "getString(...)");
            mFollowedTextColorResId = getMUnFollowedTextColorResId();
            mFollowedBackgroundResId = this.h;
        } else if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i2 == 1 && this.e) {
                            followedText = getFollowBackText();
                        } else {
                            followedText = getFollowText();
                        }
                        mFollowedTextColorResId = getMUnFollowedTextColorResId();
                        mFollowedBackgroundResId = this.h;
                    } else {
                        followedText = getRequestedText();
                        mFollowedTextColorResId = getMFollowedTextColorResId();
                        mFollowedBackgroundResId = getMFollowedBackgroundResId();
                    }
                } else {
                    setVisibility(8);
                    return;
                }
            } else {
                followedText = getDoubleFollowedText();
                if (this.i) {
                    RelationActionConfig relationActionConfig = this.b;
                    if (relationActionConfig == null || (mFollowedBackgroundResId = relationActionConfig.LJI) <= 0) {
                        mFollowedBackgroundResId = R.drawable.__res_0x7f085288;
                    }
                    mFollowedTextColorResId = R.color.__res_0x7f061a87;
                } else {
                    mFollowedTextColorResId = getMFollowedTextColorResId();
                    mFollowedBackgroundResId = getMFollowedBackgroundResId();
                }
                RelationActionConfig relationActionConfig2 = this.b;
                if (relationActionConfig2 != null && relationActionConfig2.LJ == 3) {
                    InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
                    User user2 = this.d;
                    if (user2 != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    if (interfaceC1844340xzBLJFF.LJI(uid) == 1) {
                        mFollowedTextColorResId = R.color.__res_0x7f0609ae;
                        mFollowedBackgroundResId = R.drawable.__res_0x7f0817b9;
                    }
                }
            }
        } else {
            followedText = getFollowedText();
            mFollowedTextColorResId = getMFollowedTextColorResId();
            mFollowedBackgroundResId = getMFollowedBackgroundResId();
        }
        setTextAndContentDescription(followedText);
        getMTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), mFollowedTextColorResId));
        setBackground(ContextCompat.getDrawable(getContext(), mFollowedBackgroundResId));
        if (i != 2) {
            this.i = false;
        }
    }

    public final void LIZ(int i, int i2, int i3) {
        int i4 = this.f;
        if (i4 != 1) {
            if (i4 != 2) {
                i = i3;
            }
        } else {
            i = i2;
        }
        setMFollowedBackgroundResId(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowUserButton(Context context, AttributeSet attributeSet, int i) throws Throwable {
        int i2;
        TextView textView;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = true;
        int i3 = this.f;
        if (i3 != 1) {
            if (i3 != 2) {
                i2 = R.drawable.__res_0x7f085283;
            } else {
                i2 = R.drawable.__res_0x7f085281;
            }
        } else {
            i2 = R.drawable.__res_0x7f085285;
        }
        this.g = i2;
        this.h = R.drawable.__res_0x7f0841e6;
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS833S0100000_2(this, 373));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cb0, this, true);
        setBackground(ContextCompat.getDrawable(context, this.h));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04085e}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getBoolean(0, false) && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ch_)) != null) {
            float textSize = textView.getTextSize();
            float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            textView.setTextSize(0, f > 1.15f ? (textSize / f) * 1.15f : textSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
