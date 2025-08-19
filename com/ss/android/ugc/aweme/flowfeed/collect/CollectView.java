package com.ss.android.ugc.aweme.flowfeed.collect;

import X.C1077650e2a;
import Y.ACListenerS19S0200000_6;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public class CollectView {
    public static final String LJFF;
    public static final String LJI;
    public final View LIZ;
    public final CollectHelper LIZIZ;
    public final LottieAnimationView LIZJ;
    public final DmtTextView LIZLLL;
    public State LJ;

    public static final class b {
    }

    public final View getRootView() {
        return this.LIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State AnimToCollect;
        public static final State AnimToUnCollect;
        public static final State Collect;
        public static final State UnCollect;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("AnimToCollect", 0);
            AnimToCollect = state;
            State state2 = new State("AnimToUnCollect", 1);
            AnimToUnCollect = state2;
            State state3 = new State("UnCollect", 2);
            UnCollect = state3;
            State state4 = new State("Collect", 3);
            Collect = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    static {
        String str;
        if (TiktokSkinHelper.isNightMode()) {
            str = "flowfeed_collect_anim_img_star_night/";
        } else {
            str = "flowfeed_collect_anim_img_star/";
        }
        LJFF = str;
        LJI = "flowfeed_collect_anim.json";
    }

    public static final class a implements Animator.AnimatorListener {
        public DelegateAnimatorListener _d_p;

        /* renamed from: com.ss.android.ugc.aweme.flowfeed.collect.CollectView$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0253a {
            public static final /* synthetic */ int[] LIZ;

            static {
                int[] iArr = new int[State.values().length];
                try {
                    iArr[State.AnimToCollect.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.col.CollectView$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[State.AnimToUnCollect.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.flo4.col.CollectView$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                LIZ = iArr;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            State state;
            Intrinsics.checkNotNullParameter(animation, "animation");
            CollectView collectView = CollectView.this;
            int i = C0253a.LIZ[collectView.LJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    state = CollectView.this.LJ;
                } else {
                    state = State.UnCollect;
                }
            } else {
                state = State.Collect;
            }
            collectView.LIZJ(state);
        }
    }

    public final void LIZJ(State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.LJ = state;
    }

    public void LIZLLL(boolean z) {
        new ALambdaS112S0110000_48(z, this, 1).invoke(this.LIZJ);
    }

    public void LJ(boolean z) {
        new ALambdaS112S0110000_48(z, this, 2).invoke(this.LIZJ);
    }

    public final void LIZIZ(Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS19S0200000_6(this, listener, 89));
    }

    public final void LIZ(long j, boolean z, boolean z2) {
        Pair pair;
        int i;
        if (z) {
            LIZLLL(z2);
        } else {
            LJ(z2);
        }
        CollectHelper collectHelper = this.LIZIZ;
        collectHelper.getClass();
        if (j <= 0) {
            String string = collectHelper.LIZ.getString(R.string.__res_0x7f111c12);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pair = TuplesKt.to(string, Boolean.FALSE);
        } else {
            C1077650e2a c1077650e2a = C1077650e2a.LIZ;
            String string2 = collectHelper.LIZ.getString(R.string.__res_0x7f111c12);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            pair = TuplesKt.to(StringsKt__StringsJVMKt.replace$default(C1077650e2a.LIZIZ(c1077650e2a, j, string2, false, Intrinsics.areEqual(collectHelper.LIZIZ, "trending_detail_page"), false, 20), "w", "万", false, 4, (Object) null), Boolean.TRUE);
        }
        String text = (String) pair.getFirst();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZLLL.setText(text);
        Context context = this.LIZ.getContext();
        if (z) {
            i = R.string.__res_0x7f11157e;
        } else {
            i = R.string.__res_0x7f1115cb;
        }
        Object[] objArr = new Object[1];
        if (!zBooleanValue) {
            text = "";
        }
        objArr[0] = text;
        String string3 = context.getString(i, objArr);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Intrinsics.checkNotNullExpressionValue(this.LIZ.getContext(), "getContext(...)");
        this.LIZLLL.setContentDescription(string3);
        this.LIZJ.setContentDescription(string3);
    }

    public CollectView(View rootView, CollectHelper helper, String str, String assetName) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        this.LIZ = rootView;
        this.LIZIZ = helper;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d5n);
        this.LIZJ = lottieAnimationView;
        this.LIZLLL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1yo_res_0x7f0ab5a3);
        this.LJ = State.UnCollect;
        lottieAnimationView.setImageAssetsFolder(str);
        lottieAnimationView.setAnimation(assetName);
        lottieAnimationView.addAnimatorListener(new a());
    }
}
