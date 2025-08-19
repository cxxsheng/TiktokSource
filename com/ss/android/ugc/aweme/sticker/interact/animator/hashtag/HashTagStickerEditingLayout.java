package com.ss.android.ugc.aweme.sticker.interact.animator.hashtag;

import X.C0GA0;
import X.C0U27;
import X.C0U2B;
import X.C0U3E;
import X.C0U4F;
import X.C0XNL;
import X.C288300BBp;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerEditingLayout;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use HashTagStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "HashTagStickerEditComponent", imports = {}))
/* loaded from: classes11.dex */
public class HashTagStickerEditingLayout extends BaseSocialStickerEditingLayout<C0U4F> {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12777m;
    public int n;
    public int[] o;
    public Integer p;
    public Drawable q;
    public Drawable r;
    public HashTagStickerListView s;

    /* renamed from: t, reason: collision with root package name */
    public final C288300BBp f12778t;
    public final C0U2B u;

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
        return (Typeface) this.f12777m.getValue();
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
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawable = this.r;
        if (drawable != null && (constantState = drawable.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
            return drawableNewDrawable.mutate();
        }
        return null;
    }

    public BaseSocialStickerInputView<C0U4F> LIZLLL() {
        Float fValueOf;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0U27 c0u27 = new C0U27(context);
        SocialTouchableEditText mEditTextView = c0u27.getMEditTextView();
        if (mEditTextView != null) {
            mEditTextView.setTypeface(getTypeFace(), this.n);
            mEditTextView.setFilters(new InputFilter[]{this.f12778t, this.u});
            mEditTextView.addTextChangedListener(new TextWatcher() { // from class: X.0U29
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    String str;
                    C0U4F curModel;
                    AVChallenge aVChallenge;
                    Intrinsics.checkNotNullParameter(s, "s");
                    String string = s.toString();
                    BaseSocialStickerInputView<C0U4F> mInputView = this.a.getMInputView();
                    if (mInputView != null) {
                        mInputView.LIZ(true);
                    }
                    BaseSocialStickerInputView<C0U4F> mInputView2 = this.a.getMInputView();
                    HashTagStickerListView hashTagStickerListView = null;
                    if (mInputView2 != null && (curModel = mInputView2.getCurModel()) != null && (aVChallenge = curModel.LIZ) != null) {
                        str = aVChallenge.challengeName;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, string)) {
                        return;
                    }
                    AVChallenge aVChallenge2 = new AVChallenge();
                    aVChallenge2.challengeName = string;
                    BaseSocialStickerInputView<C0U4F> mInputView3 = this.a.getMInputView();
                    if (mInputView3 != null) {
                        C0U4G c0u4g = new C0U4G();
                        c0u4g.LIZIZ(aVChallenge2);
                        mInputView3.setCurModel(C0U4F.LIZ(c0u4g, false));
                    }
                    HashTagStickerEditingLayout hashTagStickerEditingLayout = this.a;
                    String string2 = s.toString();
                    BaseSocialStickerInputView<C0U4F> mInputView4 = this.a.getMInputView();
                    if (mInputView4 != null) {
                        mInputView4.getCurModel();
                    }
                    HashTagStickerListView hashTagStickerListView2 = hashTagStickerEditingLayout.s;
                    if (hashTagStickerListView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHashTagSearchListView");
                    } else {
                        hashTagStickerListView = hashTagStickerListView2;
                    }
                    hashTagStickerListView.LIZLLL(string2);
                }
            });
            if (this.o != null) {
                mEditTextView.setShaderColors(this.o);
            } else {
                Integer num = this.p;
                if (num != null) {
                    Intrinsics.checkNotNull(num);
                    mEditTextView.setTextColor(num.intValue());
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0u27, R.id.kje).setBackground(getBackgroundDrawable());
        c0u27.setIconDrawable(getIconPic());
        if (c0u27.getIconDrawable() != null) {
            fValueOf = Float.valueOf(r2.getIntrinsicHeight() / r2.getIntrinsicWidth());
        } else {
            fValueOf = null;
        }
        c0u27.setIconHeightToWidth(fValueOf);
        if (c0u27.getIconDrawable() != null) {
            c0u27.setIconSizeWithTextSizeInSp(c0u27.getMaxTextSize());
            return c0u27;
        }
        c0u27.getMIconView().setTypeface(Typeface.createFromAsset(c0u27.getContext().getAssets(), "hashtag_sticker_iconfont.ttf"));
        TextView mIconView = c0u27.getMIconView();
        char[] chars = Character.toChars(59648);
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
        mIconView.setText(new String(chars));
        c0u27.getMIconView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0u27.getResources(), R.color.__res_0x7f060548));
        return c0u27;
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

    public final void setModel(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        HashTagStickerListView hashTagStickerListView = this.s;
        if (hashTagStickerListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagSearchListView");
            hashTagStickerListView = null;
        }
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(model, 332);
        hashTagStickerListView.getClass();
        hashTagStickerListView.d = aLambdaS849S0100000_18;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public void setSearchListViewVisibility(int i) {
        HashTagStickerListView hashTagStickerListView = this.s;
        HashTagStickerListView hashTagStickerListView2 = null;
        if (hashTagStickerListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagSearchListView");
            hashTagStickerListView = null;
        }
        hashTagStickerListView.setVisibility(i);
        if (i == 0) {
            HashTagStickerListView hashTagStickerListView3 = this.s;
            if (hashTagStickerListView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHashTagSearchListView");
            } else {
                hashTagStickerListView2 = hashTagStickerListView3;
            }
            hashTagStickerListView2.setAlpha(1.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public final void LIZIZ(ViewGroup viewGroup) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HashTagStickerListView hashTagStickerListView = null;
        HashTagStickerListView hashTagStickerListView2 = new HashTagStickerListView(context, null);
        this.s = hashTagStickerListView2;
        hashTagStickerListView2.setOnHashTagItemClickListener(new C0U3E<C0U4F>() { // from class: X.0U2C
            @Override // X.C0U3E
            public final void LJJII(View view, int i, C0U4F c0u4f) {
                BaseSocialStickerInputView<C0U4F> mInputView = this.a.getMInputView();
                if (mInputView != null) {
                    mInputView.setCurModel(c0u4f);
                }
                BaseSocialStickerInputView<C0U4F> mInputView2 = this.a.getMInputView();
                if (mInputView2 != null) {
                    mInputView2.LJIIIZ();
                }
                this.a.LIZ();
            }
        });
        if (viewGroup != null) {
            HashTagStickerListView hashTagStickerListView3 = this.s;
            if (hashTagStickerListView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHashTagSearchListView");
            } else {
                hashTagStickerListView = hashTagStickerListView3;
            }
            viewGroup.addView(hashTagStickerListView, new FrameLayout.LayoutParams(-1, -2, 80));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.has4.HashTagStickerEditingLayout", "com_ss_android_ugc_aweme_sticker_interact_animator_hashtag_HashTagStickerEditingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public void setSearchListMarginBottom(int i) {
        HashTagStickerListView hashTagStickerListView = this.s;
        HashTagStickerListView hashTagStickerListView2 = null;
        if (hashTagStickerListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagSearchListView");
            hashTagStickerListView = null;
        }
        ViewGroup.LayoutParams layoutParams = hashTagStickerListView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = i;
        HashTagStickerListView hashTagStickerListView3 = this.s;
        if (hashTagStickerListView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHashTagSearchListView");
        } else {
            hashTagStickerListView2 = hashTagStickerListView3;
        }
        hashTagStickerListView2.requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0U2B] */
    public HashTagStickerEditingLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12777m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 333));
        this.n = 1;
        this.o = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060549), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06054a), 0};
        this.q = getResources().getDrawable(R.drawable.__res_0x7f080b99);
        this.r = getResources().getDrawable(R.drawable.__res_0x7f082402);
        this.f12778t = C288300BBp.a;
        this.u = new InputFilter() { // from class: X.0U2B
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                Intrinsics.checkNotNull(spanned);
                int length = 20 - (spanned.length() - (i4 - i3));
                int i5 = i2 - i;
                if (length < i5) {
                    CreativeStyleToastFactory.LIZJ(this.a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f11220c));
                }
                if (length <= 0) {
                    return "";
                }
                if (length >= i5) {
                    return null;
                }
                int i6 = length + i;
                Intrinsics.checkNotNull(charSequence);
                if (Character.isHighSurrogate(charSequence.charAt(i6 - 1)) && i6 - 1 == i) {
                    return "";
                }
                return charSequence.subSequence(i, i6);
            }
        };
    }
}
