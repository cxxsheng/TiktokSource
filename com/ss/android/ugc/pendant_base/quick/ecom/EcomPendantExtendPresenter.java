package com.ss.android.ugc.pendant_base.quick.ecom;

import X.C811380VlV;
import X.C811390VlW;
import X.C811400VlX;
import X.C920403bz;
import X.C920703c2;
import X.C995903oA;
import X.ViewOnClickListenerC1126890fK0;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IEcomPendant;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EcomPendantExtendPresenter extends QPresenter {
    public static final int i = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0708ee);
    public LottieAnimationView a;
    public ViewGroup b;
    public ViewGroup c;
    public TextView d;
    public TextView e;
    public boolean g;
    public int f = i;
    public ExtendAreaAnimationState h = ExtendAreaAnimationState.IDLE;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExtendAreaAnimationState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExtendAreaAnimationState[] $VALUES;
        public static final ExtendAreaAnimationState EXTENDED;
        public static final ExtendAreaAnimationState EXTENDING;
        public static final ExtendAreaAnimationState IDLE;
        public static final ExtendAreaAnimationState SHORTENING;

        public static EnumEntries<ExtendAreaAnimationState> getEntries() {
            return $ENTRIES;
        }

        public static ExtendAreaAnimationState[] values() {
            return (ExtendAreaAnimationState[]) $VALUES.clone();
        }

        static {
            ExtendAreaAnimationState extendAreaAnimationState = new ExtendAreaAnimationState("IDLE", 0);
            IDLE = extendAreaAnimationState;
            ExtendAreaAnimationState extendAreaAnimationState2 = new ExtendAreaAnimationState("EXTENDING", 1);
            EXTENDING = extendAreaAnimationState2;
            ExtendAreaAnimationState extendAreaAnimationState3 = new ExtendAreaAnimationState("EXTENDED", 2);
            EXTENDED = extendAreaAnimationState3;
            ExtendAreaAnimationState extendAreaAnimationState4 = new ExtendAreaAnimationState("SHORTENING", 3);
            SHORTENING = extendAreaAnimationState4;
            ExtendAreaAnimationState[] extendAreaAnimationStateArr = {extendAreaAnimationState, extendAreaAnimationState2, extendAreaAnimationState3, extendAreaAnimationState4};
            $VALUES = extendAreaAnimationStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(extendAreaAnimationStateArr);
        }

        public static ExtendAreaAnimationState valueOf(String str) {
            return (ExtendAreaAnimationState) Enum.valueOf(ExtendAreaAnimationState.class, str);
        }

        public ExtendAreaAnimationState(String str, int i) {
        }
    }

    public final TextView U() {
        TextView textView = this.e;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extendSubtitleTv");
        return null;
    }

    public final TextView V() {
        TextView textView = this.d;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extendTitleTv");
        return null;
    }

    public final LottieAnimationView W() {
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightLottie");
        return null;
    }

    public final ViewGroup Y() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightExtendLayout");
        return null;
    }

    public final ViewGroup Z() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightLayout");
        return null;
    }

    public final C811390VlW T() {
        FragmentActivity fragmentActivityLIZ = C920703c2.LIZ(getQContext());
        if (fragmentActivityLIZ != null) {
            return (C811390VlW) ViewModelProviders.of(fragmentActivityLIZ).get(C811390VlW.class);
        }
        return C920403bz.LIZ();
    }

    public final ViewOnClickListenerC1126890fK0 X() {
        View view = getQuery().view();
        while (!(view instanceof ViewOnClickListenerC1126890fK0)) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            view = (View) parent;
        }
        return (ViewOnClickListenerC1126890fK0) view;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<IEcomPendant.ExtendAreaUIStyle> mutableLiveData;
        MutableLiveData<C811400VlX> mutableLiveData2;
        MutableLiveData<C811380VlV> mutableLiveData3;
        FragmentActivity fragmentActivityLIZ = C920703c2.LIZ(getQContext());
        if (fragmentActivityLIZ == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.k2b).view();
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.b = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) getQuery().find(R.id.of7).view();
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.c = viewGroup2;
        TextView textView = (TextView) getQuery().find(R.id.h4k).view();
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
        TextView textView2 = (TextView) getQuery().find(R.id.h4e).view();
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.e = textView2;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.lsg).view();
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.a = lottieAnimationView;
        C811390VlW c811390VlWT = T();
        if (c811390VlWT != null && (mutableLiveData3 = c811390VlWT.a) != null) {
            mutableLiveData3.observe(fragmentActivityLIZ, new C995903oA(new ALambdaS903S0100000_19(this, 669)));
        }
        C811390VlW c811390VlWT2 = T();
        if (c811390VlWT2 != null && (mutableLiveData2 = c811390VlWT2.b) != null) {
            mutableLiveData2.observe(fragmentActivityLIZ, new C995903oA(new ALambdaS903S0100000_19(this, 670)));
        }
        C811390VlW c811390VlWT3 = T();
        if (c811390VlWT3 != null && (mutableLiveData = c811390VlWT3.d) != null) {
            mutableLiveData.observe(fragmentActivityLIZ, new C995903oA(new ALambdaS903S0100000_19(this, 671)));
        }
    }

    public static void a0(final TextView textView, final CharSequence charSequence) {
        if (Intrinsics.areEqual(textView.getText(), charSequence)) {
            return;
        }
        final float alpha = textView.getAlpha();
        textView.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.03Xs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                textView.setText(charSequence);
                textView.animate().alpha(alpha).setDuration(100L).start();
            }
        }).start();
    }
}
