package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0DWW;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.lighten.core.ImageInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS101S1000000_53;
import kotlin.jvm.internal.ALambdaS52S0010000_53;
import kotlin.jvm.internal.ALambdaS61S0001000_53;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public final class ProfileViewModel extends JediViewModel<ProfileState> {
    public static final /* synthetic */ int a = 0;

    public final void fl1() {
        setState(new ALambdaS52S0010000_53(true, 3));
    }

    public final void gl1() {
        setState(new ALambdaS52S0010000_53(true, 4));
    }

    public final void kl1() {
        setState(new ALambdaS52S0010000_53(true, 7));
    }

    public final void ll1() {
        setState(new ALambdaS61S0001000_53(8, 2));
    }

    public final void ml1() {
        setState(new ALambdaS52S0010000_53(false, 8));
    }

    public final void nl1() {
        setState(new ALambdaS52S0010000_53(false, 9));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileState(null, null, null, null, C0DWW.LIZ, 0, 0, true, null, "", "", "", null, null, null, false, false, false, null, false, "", null, null, null, -1, Boolean.FALSE, -1, 0, null, null);
    }

    public final void al1(int i) {
        setState(new ALambdaS61S0001000_53(i, 0));
    }

    public final void bl1(int i) {
        setState(new ALambdaS61S0001000_53(i, 1));
    }

    public final void cl1(String str) {
        setState(new ALambdaS101S1000000_53(str, 4));
    }

    public final void dl1(String str) {
        setState(new ALambdaS101S1000000_53(str, 5));
    }

    public final void el1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 2));
    }

    public final void hl1(Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>> loadAvatar) {
        Intrinsics.checkNotNullParameter(loadAvatar, "loadAvatar");
        setState(new ALambdaS937S0100000_53(loadAvatar, (Async<? extends Pair<? extends UrlModel, ? extends ImageInfo>>) 86));
    }

    public final void il1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 5));
    }

    public final void jl1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 6));
    }

    public final void ol1(User u) {
        Intrinsics.checkNotNullParameter(u, "u");
        setState(new ALambdaS937S0100000_53(u, 87));
    }

    public final void Zk1(Function1 subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JediViewModel.selectSubscribe$default(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel$subscribeUser$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).getUser();
            }
        }, null, new ALambdaS885S0100000_1(subscriber, (Function1<? super Boolean, Unit>) 252), 2, null);
    }

    /* loaded from: classes22.dex */
    public static final class Companion {
        @JvmStatic
        public static ProfileViewModel LIZ(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment, new ViewModelProvider.Factory() { // from class: X.0jpN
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
                    return new ProfileViewModel();
                }
            });
            String name = ProfileViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ProfileViewModel profileViewModel = (ProfileViewModel) viewModelProviderOf.get(name, ProfileViewModel.class);
            profileViewModel.initialize(AFLambdaS386S0000000_28.get$arr$(133));
            return profileViewModel;
        }
    }

    public final void Yk1(PropertyReference1Impl prop1, Function1 subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JediViewModel.selectSubscribe$default(this, prop1, null, subscriber, 2, null);
    }
}
