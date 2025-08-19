package com.ss.android.ugc.aweme.social.utils;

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
import com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public final class PrivateTabViewModel extends JediViewModel<PrivateEntranceState> {
    public static final /* synthetic */ int a = 0;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PrivateEntranceState(EntranceStatus.REQUESTING);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EntranceStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EntranceStatus[] $VALUES;
        public static final EntranceStatus ERROR;
        public static final EntranceStatus HIDE;
        public static final EntranceStatus REQUESTING;
        public static final EntranceStatus RETRY;
        public static final EntranceStatus SHOW;

        public static EnumEntries<EntranceStatus> getEntries() {
            return $ENTRIES;
        }

        public static EntranceStatus[] values() {
            return (EntranceStatus[]) $VALUES.clone();
        }

        static {
            EntranceStatus entranceStatus = new EntranceStatus("RETRY", 0);
            RETRY = entranceStatus;
            EntranceStatus entranceStatus2 = new EntranceStatus("REQUESTING", 1);
            REQUESTING = entranceStatus2;
            EntranceStatus entranceStatus3 = new EntranceStatus("ERROR", 2);
            ERROR = entranceStatus3;
            EntranceStatus entranceStatus4 = new EntranceStatus("SHOW", 3);
            SHOW = entranceStatus4;
            EntranceStatus entranceStatus5 = new EntranceStatus("HIDE", 4);
            HIDE = entranceStatus5;
            EntranceStatus[] entranceStatusArr = {entranceStatus, entranceStatus2, entranceStatus3, entranceStatus4, entranceStatus5};
            $VALUES = entranceStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(entranceStatusArr);
        }

        public static EntranceStatus valueOf(String str) {
            return (EntranceStatus) Enum.valueOf(EntranceStatus.class, str);
        }

        public EntranceStatus(String str, int i) {
        }
    }

    public final void Zk1(EntranceStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        setState(new ALambdaS922S0100000_38(status, 897));
    }

    public final void Yk1(Function1 subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JediViewModel.subscribe$default(this, null, new ALambdaS922S0100000_38(subscriber, (Function1<? super FriendSearchHint, Unit>) 896), 1, null);
    }

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static PrivateTabViewModel LIZ(FragmentActivity fragmentActivity) {
            if (fragmentActivity == null) {
                return null;
            }
            try {
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory() { // from class: X.0BMI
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
                        return new PrivateTabViewModel();
                    }
                });
                String name = PrivateTabViewModel.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) PrivateTabViewModel.class);
                ((PrivateTabViewModel) viewModel).initialize(AFLambdaS386S0000000_28.get$arr$(145));
                return (PrivateTabViewModel) viewModel;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.ut.pri43", "vmod", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
