package com.ss.android.ugc.aweme.profile.model;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public final class CollectTabViewModel extends JediViewModel<CollectTabStatus> {
    public static final Companion Companion = new Companion();

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CollectTabStatus(CollectPosition.PROFILE);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CollectPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CollectPosition[] $VALUES;
        public static final CollectPosition ALL_FUNCTION;
        public static final CollectPosition PROFILE;

        public static EnumEntries<CollectPosition> getEntries() {
            return $ENTRIES;
        }

        public static CollectPosition[] values() {
            return (CollectPosition[]) $VALUES.clone();
        }

        static {
            CollectPosition collectPosition = new CollectPosition("PROFILE", 0);
            PROFILE = collectPosition;
            CollectPosition collectPosition2 = new CollectPosition("ALL_FUNCTION", 1);
            ALL_FUNCTION = collectPosition2;
            CollectPosition[] collectPositionArr = {collectPosition, collectPosition2};
            $VALUES = collectPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(collectPositionArr);
        }

        public static CollectPosition valueOf(String str) {
            return (CollectPosition) Enum.valueOf(CollectPosition.class, str);
        }

        public CollectPosition(String str, int i) {
        }
    }

    public final void Zk1(CollectPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        setState(new ALambdaS922S0100000_38(position, 682));
    }

    public final void Yk1(Function1 subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JediViewModel.subscribe$default(this, null, new ALambdaS922S0100000_38(subscriber, (Function1<? super FriendSearchHint, Unit>) 681), 1, null);
    }

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static CollectTabViewModel LIZ(FragmentActivity fragmentActivity) {
            if (fragmentActivity == null) {
                return null;
            }
            try {
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory() { // from class: com.ss.android.ugc.aweme.profile.model.CollectTabViewModel$Companion$viewModel$1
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
                        return new CollectTabViewModel();
                    }
                });
                String name = CollectTabViewModel.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) CollectTabViewModel.class);
                ((CollectTabViewModel) viewModel).initialize(AFLambdaS386S0000000_28.get$arr$(129));
                return (CollectTabViewModel) viewModel;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.mo.col49", "vmod", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
