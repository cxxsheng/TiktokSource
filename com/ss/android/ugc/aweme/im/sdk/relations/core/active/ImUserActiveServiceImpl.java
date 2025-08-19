package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C09B3;
import X.C1854450yFU;
import X.C1854490yFY;
import X.C396430FZm;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ActiveStatusV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusSceneSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImUserActiveServiceImpl implements IImUserActiveService {
    public static final Lazy<ImUserActiveServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS334S0000000_36.get$arr$(644));

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final boolean LJFF() {
        return UserActiveStatusManager.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final Pair<Boolean, String> LJIIIIZZ(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        return UserActiveStatusManager.LJIILJJIL(secUid);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final Long LJIIIZ(String secId) {
        Intrinsics.checkNotNullParameter(secId, "secId");
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        return UserActiveStatusManager.LJIIJ(secId);
    }

    public static boolean LJIIJJI(UserActiveFetchScene userActiveFetchScene) {
        if ((!UserActiveStatusSceneSwitchSettings.LIZ(userActiveFetchScene) || !ActiveStatusV2Experiment.LIZ(userActiveFetchScene)) && userActiveFetchScene != UserActiveFetchScene.SOCIAL_HEARTBEAT) {
            return false;
        }
        return true;
    }

    public static FragmentActivity LJIIL(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof FragmentActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final IUserActiveViewModel LIZJ(Context context, UserActiveFetchScene userActiveFetchScene) {
        return LJIILIIL(context, userActiveFetchScene, true, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final IUserActiveViewModel getUserViewModel(Fragment fragment, UserActiveFetchScene userActiveFetchScene) {
        return LJIILJJIL(fragment, userActiveFetchScene, true, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final C1854490yFY LIZ(Fragment fragment, UserActiveFetchScene userActiveFetchScene) {
        if (userActiveFetchScene != null && LJIIJJI(userActiveFetchScene)) {
            C1854490yFY c1854490yFY = new C1854490yFY();
            c1854490yFY.LIZJ(fragment, userActiveFetchScene);
            return c1854490yFY;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final C1854490yFY LJI(Context context, UserActiveFetchScene userActiveFetchScene) {
        FragmentActivity fragmentActivityLJIIL;
        if (userActiveFetchScene == null || !LJIIJJI(userActiveFetchScene) || (fragmentActivityLJIIL = LJIIL(context)) == null) {
            return null;
        }
        C1854490yFY c1854490yFY = new C1854490yFY();
        c1854490yFY.LIZJ(fragmentActivityLJIIL, userActiveFetchScene);
        return c1854490yFY;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final ActiveStatusViewHolderHolder LIZIZ(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Fragment fragment) {
        if (imageView == null || userActiveFetchScene == null || !LJIIJJI(userActiveFetchScene) || !(fragment instanceof LifecycleOwner)) {
            return null;
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = new ActiveStatusViewHolderHolder(imageView);
        activeStatusViewHolderHolder.LJI(fragment, userActiveFetchScene);
        return activeStatusViewHolderHolder;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final ActiveStatusViewHolderHolder LJ(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Context context) {
        FragmentActivity fragmentActivityLJIIL;
        if (imageView == null || userActiveFetchScene == null || !LJIIJJI(userActiveFetchScene) || (fragmentActivityLJIIL = LJIIL(context)) == null) {
            return null;
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = new ActiveStatusViewHolderHolder(imageView);
        activeStatusViewHolderHolder.LJI(fragmentActivityLJIIL, userActiveFetchScene);
        return activeStatusViewHolderHolder;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final C1854450yFU LJIIJ(View view, UserActiveFetchScene userActiveFetchScene, Context context) {
        FragmentActivity fragmentActivityLJIIL;
        IUserActiveViewModel iUserActiveViewModel;
        C09B3<Integer> c09b3Xu;
        if (view == null || userActiveFetchScene == null || !LJIIJJI(userActiveFetchScene) || (fragmentActivityLJIIL = LJIIL(context)) == null) {
            return null;
        }
        final C1854450yFU c1854450yFU = new C1854450yFU(view);
        c1854450yFU.LJ = fragmentActivityLJIIL;
        c1854450yFU.LJFF = userActiveFetchScene;
        if (fragmentActivityLJIIL instanceof Fragment) {
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            LifecycleOwner lifecycleOwner = c1854450yFU.LJ;
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            UserActiveFetchScene userActiveFetchScene2 = c1854450yFU.LJFF;
            imUserActiveServiceImplLIZ.getClass();
            c1854450yFU.LIZIZ = LJIILJJIL((Fragment) lifecycleOwner, userActiveFetchScene2, false, false);
        } else {
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ2 = C396430FZm.LIZ();
            Object obj = c1854450yFU.LJ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            UserActiveFetchScene userActiveFetchScene3 = c1854450yFU.LJFF;
            imUserActiveServiceImplLIZ2.getClass();
            c1854450yFU.LIZIZ = LJIILIIL((Context) obj, userActiveFetchScene3, false, false);
        }
        LifecycleOwner lifecycleOwner2 = c1854450yFU.LJ;
        if (lifecycleOwner2 != null && (iUserActiveViewModel = c1854450yFU.LIZIZ) != null && (c09b3Xu = iUserActiveViewModel.xu()) != null) {
            c09b3Xu.observe(lifecycleOwner2, c1854450yFU.LJII);
        }
        c1854450yFU.LJ();
        c1854450yFU.LIZ.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0yFW
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1854450yFU c1854450yFU2 = c1854450yFU;
                c1854450yFU2.getClass();
                EventBusWrapper.register(c1854450yFU2);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                c1854450yFU.onDetachedFromWindow();
            }
        });
        return c1854450yFU;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final ActiveStatusViewHolderHolder LIZLLL(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Fragment fragment, boolean z) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = null;
        if (imageView == null) {
            return null;
        }
        if (userActiveFetchScene != null && LJIIJJI(userActiveFetchScene) && (fragment instanceof LifecycleOwner)) {
            activeStatusViewHolderHolder = new ActiveStatusViewHolderHolder(imageView);
            activeStatusViewHolderHolder.LJI(fragment, userActiveFetchScene);
            if (z) {
                IUserActiveViewModel iUserActiveViewModel = activeStatusViewHolderHolder.LIZIZ;
                if (iUserActiveViewModel != null) {
                    iUserActiveViewModel.QE(0);
                }
                activeStatusViewHolderHolder.LJII(true, activeStatusViewHolderHolder.LJIIIIZZ);
            } else {
                activeStatusViewHolderHolder.LJFF();
                return activeStatusViewHolderHolder;
            }
        }
        return activeStatusViewHolderHolder;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IImUserActiveService
    public final ActiveStatusViewHolderHolder LJII(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Context context, boolean z) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = null;
        if (imageView != null && userActiveFetchScene != null && LJIIJJI(userActiveFetchScene)) {
            FragmentActivity fragmentActivityLJIIL = LJIIL(context);
            if (fragmentActivityLJIIL == null) {
                return null;
            }
            activeStatusViewHolderHolder = new ActiveStatusViewHolderHolder(imageView);
            activeStatusViewHolderHolder.LJI(fragmentActivityLJIIL, userActiveFetchScene);
            if (z) {
                IUserActiveViewModel iUserActiveViewModel = activeStatusViewHolderHolder.LIZIZ;
                if (iUserActiveViewModel != null) {
                    iUserActiveViewModel.QE(0);
                }
                activeStatusViewHolderHolder.LJII(true, activeStatusViewHolderHolder.LJIIIIZZ);
                return activeStatusViewHolderHolder;
            }
            activeStatusViewHolderHolder.LJFF();
        }
        return activeStatusViewHolderHolder;
    }

    public static IUserActiveViewModel LJIILIIL(Context context, UserActiveFetchScene userActiveFetchScene, boolean z, boolean z2) {
        Lifecycle lifecycle;
        FragmentActivity activity = LJIIL(context);
        if (activity == null || activity.getApplication() == null || !LJIIJJI(userActiveFetchScene)) {
            return null;
        }
        if (userActiveFetchScene != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userActiveFetchScene.getValue());
            sb.append(activity.hashCode());
            String strRelease = StringBuilderCache.release(sb);
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            UserActiveComponent userActiveComponentLJIIIIZZ = UserActiveStatusManager.LJIIIIZZ(userActiveFetchScene, strRelease, z2);
            if (userActiveComponentLJIIIIZZ == null) {
                return null;
            }
            if (z && userActiveComponentLJIIIIZZ.e == null) {
                userActiveComponentLJIIIIZZ.e = activity;
                activity.getLifecycle().addObserver(userActiveComponentLJIIIIZZ);
            }
            return userActiveComponentLJIIIIZZ;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        CommonListUserActiveViewModel commonListUserActiveViewModel = (CommonListUserActiveViewModel) ViewModelProviders.of(activity).get(CommonListUserActiveViewModel.class);
        if (!(activity instanceof LifecycleOwner)) {
            activity = null;
        }
        if (commonListUserActiveViewModel.g == null) {
            commonListUserActiveViewModel.g = activity;
            if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
                lifecycle.addObserver(commonListUserActiveViewModel);
            }
        }
        return commonListUserActiveViewModel;
    }

    public static IUserActiveViewModel LJIILJJIL(Fragment fragment, UserActiveFetchScene userActiveFetchScene, boolean z, boolean z2) {
        if (fragment != null && fragment.getActivity() != null) {
            FragmentActivity activity = fragment.getActivity();
            Intrinsics.checkNotNull(activity);
            if (activity.getApplication() != null && !fragment.isDetached() && LJIIJJI(userActiveFetchScene)) {
                if (userActiveFetchScene != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(userActiveFetchScene.getValue());
                    sb.append(fragment.hashCode());
                    String strRelease = StringBuilderCache.release(sb);
                    UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                    UserActiveComponent userActiveComponentLJIIIIZZ = UserActiveStatusManager.LJIIIIZZ(userActiveFetchScene, strRelease, z2);
                    if (userActiveComponentLJIIIIZZ == null) {
                        return null;
                    }
                    if (z && userActiveComponentLJIIIIZZ.e == null) {
                        userActiveComponentLJIIIIZZ.e = fragment;
                        fragment.getLifecycle().addObserver(userActiveComponentLJIIIIZZ);
                    }
                    return userActiveComponentLJIIIIZZ;
                }
                CommonListUserActiveViewModel commonListUserActiveViewModel = (CommonListUserActiveViewModel) ViewModelProviders.of(fragment).get(CommonListUserActiveViewModel.class);
                if (commonListUserActiveViewModel.g == null) {
                    commonListUserActiveViewModel.g = fragment;
                    Lifecycle lifecycle = fragment.getLifecycle();
                    if (lifecycle != null) {
                        lifecycle.addObserver(commonListUserActiveViewModel);
                    }
                }
                return commonListUserActiveViewModel;
            }
        }
        return null;
    }
}
