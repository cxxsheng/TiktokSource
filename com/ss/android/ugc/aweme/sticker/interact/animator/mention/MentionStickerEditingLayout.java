package com.ss.android.ugc.aweme.sticker.interact.animator.mention;

import X.C0GA0;
import X.C0XNL;
import X.InterfaceC1385060m2P;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use MentionStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "MentionStickerEditComponent", imports = {}))
/* loaded from: classes11.dex */
public class MentionStickerEditingLayout extends BaseSocialStickerEditingLayout<User> {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12781m;
    public int n;
    public int[] o;
    public Integer p;
    public Drawable q;
    public Drawable r;
    public AtFriendViewDelegate s;

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public String getCustomTypefaceName() {
        return null;
    }

    public final void setUIFeatures(C0GA0 c0ga0) {
    }

    public final int getMTextBold() {
        return this.n;
    }

    public final Integer getMTextColor() {
        return this.p;
    }

    public final int[] getMTextColorArray() {
        return this.o;
    }

    public final Typeface getTypeFace() {
        return (Typeface) this.f12781m.getValue();
    }

    public final Drawable getBackgroundDrawable() {
        Drawable drawable = this.q;
        Intrinsics.checkNotNull(drawable);
        Drawable.ConstantState constantState = drawable.getConstantState();
        Intrinsics.checkNotNull(constantState);
        Drawable drawableMutate = constantState.newDrawable().mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        return drawableMutate;
    }

    public final Drawable getIconPic() {
        Drawable drawable = this.r;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            Intrinsics.checkNotNull(constantState);
            return constantState.newDrawable().mutate();
        }
        return null;
    }

    public final void setMTextBold(int i) {
        this.n = i;
    }

    public final void setMTextColor(Integer num) {
        this.p = num;
    }

    public final void setMTextColorArray(int[] iArr) {
        this.o = iArr;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public final void LIZIZ(ViewGroup viewGroup) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AtFriendViewDelegate atFriendViewDelegate = null;
        AtFriendViewDelegate atFriendViewDelegate2 = new AtFriendViewDelegate(context, null, 0, false);
        this.s = atFriendViewDelegate2;
        atFriendViewDelegate2.setAtFriendViewCallback(new InterfaceC1385060m2P() { // from class: X.0U26
            @Override // X.InterfaceC1385060m2P
            public final void LJJJJ(User user) {
                BaseSocialStickerInputView<User> mInputView = this.a.getMInputView();
                if (mInputView != null) {
                    mInputView.setCurModel(user);
                }
                BaseSocialStickerInputView<User> mInputView2 = this.a.getMInputView();
                if (mInputView2 != null) {
                    mInputView2.LJIIIZ();
                }
                this.a.LIZ();
            }
        });
        if (viewGroup != null) {
            AtFriendViewDelegate atFriendViewDelegate3 = this.s;
            if (atFriendViewDelegate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionSearchListView");
            } else {
                atFriendViewDelegate = atFriendViewDelegate3;
            }
            viewGroup.addView(atFriendViewDelegate, new FrameLayout.LayoutParams(-1, -2, 80));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.MentionStickerEditingLayout", "com_ss_android_ugc_aweme_sticker_interact_animator_mention_MentionStickerEditingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public void setSearchListMarginBottom(int i) {
        AtFriendViewDelegate atFriendViewDelegate = this.s;
        AtFriendViewDelegate atFriendViewDelegate2 = null;
        if (atFriendViewDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionSearchListView");
            atFriendViewDelegate = null;
        }
        ViewGroup.LayoutParams layoutParams = atFriendViewDelegate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = i;
        AtFriendViewDelegate atFriendViewDelegate3 = this.s;
        if (atFriendViewDelegate3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionSearchListView");
        } else {
            atFriendViewDelegate2 = atFriendViewDelegate3;
        }
        atFriendViewDelegate2.requestLayout();
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public void setSearchListViewVisibility(int i) {
        AtFriendViewDelegate atFriendViewDelegate = this.s;
        AtFriendViewDelegate atFriendViewDelegate2 = null;
        if (atFriendViewDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionSearchListView");
            atFriendViewDelegate = null;
        }
        atFriendViewDelegate.setVisibility(i);
        if (i == 0) {
            AtFriendViewDelegate atFriendViewDelegate3 = this.s;
            if (atFriendViewDelegate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionSearchListView");
            } else {
                atFriendViewDelegate2 = atFriendViewDelegate3;
            }
            atFriendViewDelegate2.setAlpha(1.0f);
            return;
        }
        AtFriendViewDelegate atFriendViewDelegate4 = this.s;
        if (atFriendViewDelegate4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionSearchListView");
        } else {
            atFriendViewDelegate2 = atFriendViewDelegate4;
        }
        atFriendViewDelegate2.LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionStickerEditingLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12781m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 335));
        this.n = 1;
        this.o = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060550), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060552), 0};
        this.q = getResources().getDrawable(R.drawable.__res_0x7f080c2f);
        this.r = getResources().getDrawable(R.drawable.__res_0x7f08459b);
        new InputFilter() { // from class: X.0TKk
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                int length;
                if (spanned != null) {
                    length = spanned.length();
                } else {
                    length = -(i4 - i3);
                }
                int i5 = 20 - length;
                int i6 = i2 - i;
                if (i5 < i6) {
                    CreativeStyleToastFactory.LIZJ(this.a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f11220c));
                }
                if (i5 <= 0) {
                    return "";
                }
                if (i5 >= i6) {
                    return null;
                }
                int i7 = i5 + i;
                Intrinsics.checkNotNull(charSequence);
                if (Character.isHighSurrogate(charSequence.charAt(i7 - 1)) && i7 - 1 == i) {
                    return "";
                }
                return charSequence.subSequence(i, i7);
            }
        };
    }
}
