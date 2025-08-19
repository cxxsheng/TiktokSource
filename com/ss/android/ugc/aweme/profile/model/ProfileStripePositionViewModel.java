package com.ss.android.ugc.aweme.profile.model;

import X.C11ET;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS45S0010000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public final class ProfileStripePositionViewModel extends JediViewModel<StripeStatusState> {
    public static final Companion Companion = new Companion();
    public static ConcurrentHashMap<String, StripePosition> stripePositionMap = new ConcurrentHashMap<>();

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new StripeStatusState(null, false, null, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class StripePosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StripePosition[] $VALUES;
        public static final StripePosition IN_POST_TAB;
        public static final StripePosition MOVE_UP_UNDER_CARD;

        public static EnumEntries<StripePosition> getEntries() {
            return $ENTRIES;
        }

        public static StripePosition[] values() {
            return (StripePosition[]) $VALUES.clone();
        }

        static {
            StripePosition stripePosition = new StripePosition("MOVE_UP_UNDER_CARD", 0);
            MOVE_UP_UNDER_CARD = stripePosition;
            StripePosition stripePosition2 = new StripePosition("IN_POST_TAB", 1);
            IN_POST_TAB = stripePosition2;
            StripePosition[] stripePositionArr = {stripePosition, stripePosition2};
            $VALUES = stripePositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stripePositionArr);
        }

        public static StripePosition valueOf(String str) {
            return (StripePosition) Enum.valueOf(StripePosition.class, str);
        }

        public StripePosition(String str, int i) {
        }
    }

    public final void Zk1() {
        setState(new ALambdaS45S0010000_38(true, 6));
    }

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static ProfileStripePositionViewModel LIZ(Fragment fragment) {
            FragmentActivity activity;
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            return LIZIZ(activity);
        }

        public static ProfileStripePositionViewModel LIZIZ(FragmentActivity fragmentActivity) {
            if (fragmentActivity == null) {
                return null;
            }
            try {
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory() { // from class: com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel$Companion$viewModel$1
                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final <T extends ViewModel> T create(Class<T> modelClass) {
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        return new ProfileStripePositionViewModel();
                    }
                });
                String name = ProfileStripePositionViewModel.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) ProfileStripePositionViewModel.class);
                ((ProfileStripePositionViewModel) viewModel).initialize(AFLambdaS386S0000000_28.get$arr$(130));
                return (ProfileStripePositionViewModel) viewModel;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.pro235", "vmod", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public final void al1(boolean z) {
        setState(new ALambdaS45S0010000_38(z, 7));
    }

    public final void bl1(boolean z) {
        setState(new ALambdaS45S0010000_38(z, 8));
    }

    public final void cl1(C11ET c11et) {
        setState(new ALambdaS922S0100000_38(c11et, 683));
    }

    public final void Yk1(Function1 subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JediViewModel.subscribe$default(this, null, new ALambdaS903S0100000_19(subscriber, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 561), 1, null);
    }
}
