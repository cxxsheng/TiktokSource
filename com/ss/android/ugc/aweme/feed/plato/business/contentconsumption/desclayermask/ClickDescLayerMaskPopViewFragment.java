package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask;

import X.AnonymousClass1463;
import X.C1025120cfr;
import X.C1229520hzX;
import X.C1229530hzY;
import X.C1230270i0k;
import X.C1230300i0n;
import X.C1230400i0x;
import X.C1351460lAD;
import X.C20222813xn;
import X.InterfaceC1969107gk;
import Y.ACallableS0S1100000_1;
import Y.AObserverS256S0100000_26;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.module.ClickDescFeedLayerMaskRootModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ClickDescLayerMaskPopViewFragment extends DialogFragment implements QViewModelOwner, SceneInterface {
    public static final C1230270i0k Companion = new C1230270i0k();
    public C1230400i0x feedLayerMaskActivityVM;
    public C1229530hzY feedLayerMaskVM;
    public boolean isAddView;
    public VideoItemParams videoItemParams;
    public final QUIManager quiManager = new QUIManager();
    public String enterMethod = "";

    @JvmStatic
    public static final ClickDescLayerMaskPopViewFragment show(FragmentManager fragmentManager, VideoItemParams videoItemParams, Function1<? super Bundle, Unit> function1) {
        Companion.getClass();
        return C1230270i0k.LIZ(fragmentManager, videoItemParams, function1);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/plato/business/contentconsumption/desclayermask/ClickDescLayerMaskPopViewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ClickDescLayerMaskPopViewFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new C1229520hzX();
    }

    private final void removeObservers() {
        C1229530hzY c1229530hzY = this.feedLayerMaskVM;
        if (c1229530hzY != null) {
            c1229530hzY.b.removeObservers(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (getFragmentManager() != null) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (getFragmentManager() != null) {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        this.quiManager.unbind(ClickDescFeedLayerMaskRootModule.class);
        removeObservers();
    }

    private final int getFeedFromPage() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (activity instanceof IMainActivity) {
                return 1;
            }
            if (activity instanceof AnonymousClass1463) {
                return 2;
            }
            if (activity instanceof InterfaceC1969107gk) {
                return 3;
            }
            return -1;
        }
        return -1;
    }

    private final void setBackgroundColor() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    private final void setDismissObserver() {
        C1229530hzY c1229530hzY = this.feedLayerMaskVM;
        if (c1229530hzY != null) {
            c1229530hzY.b.observe(this, new AObserverS256S0100000_26(this, 23));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        QLiveData<Boolean> qLiveData;
        super.onPause();
        C1230300i0n scene = C1230300i0n.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PopViewManagerDelegate.LJIILL(scene);
        C1230400i0x c1230400i0x = this.feedLayerMaskActivityVM;
        if (c1230400i0x != null && (qLiveData = c1230400i0x.a) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        QLiveData<Boolean> qLiveData;
        super.onResume();
        C1230400i0x c1230400i0x = this.feedLayerMaskActivityVM;
        if (c1230400i0x != null && (qLiveData = c1230400i0x.a) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        triggerCleanMode(true);
        C1230300i0n scene = C1230300i0n.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PopViewManagerDelegate.LJIJI(scene);
    }

    private final void setFeedLayerMaskVM() {
        String string;
        C1229530hzY c1229530hzY = this.feedLayerMaskVM;
        if (c1229530hzY == null) {
            c1229530hzY = (C1229530hzY) ViewModelProviders.of(this, getFactory()).get(C1229530hzY.class);
            Bundle arguments = getArguments();
            if (arguments != null && (string = arguments.getString("enter_method")) != null) {
                c1229530hzY.g.postValue(string);
            }
            c1229530hzY.k.postValue(Long.valueOf(SystemClock.elapsedRealtime()));
        }
        this.feedLayerMaskVM = c1229530hzY;
        C1230400i0x c1230400i0x = this.feedLayerMaskActivityVM;
        if (c1230400i0x == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                c1230400i0x = (C1230400i0x) ViewModelProviders.of(activity, getFactory()).get(C1230400i0x.class);
            } else {
                c1230400i0x = null;
            }
        }
        this.feedLayerMaskActivityVM = c1230400i0x;
    }

    private final void initQuick(Context context) {
        this.quiManager.init(new ClickDescFeedLayerMaskRootModule(null), context, this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        initQuick(context);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        triggerCleanMode(false);
        EventBusWrapper.unregister(this);
    }

    public final void titleToastCloseEvent(String str) {
        Task.call(new ACallableS0S1100000_1(this, str, 1), MobClickHelper.getExecutorService());
    }

    private final void addQuickView(View view) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ubj);
        if (viewGroup != null) {
            viewGroup.addView(this.quiManager.rootView());
        }
    }

    @JvmStatic
    public static final ClickDescLayerMaskPopViewFragment show(FragmentManager manager) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(manager, "manager");
        return C1230270i0k.LIZ(manager, null, null);
    }

    private final void triggerCleanMode(boolean z) {
        int iHashCode;
        int feedFromPage = getFeedFromPage();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new C1351460lAD(z, feedFromPage, 8, iHashCode));
    }

    @Subscribe
    public final void onRefreshEnd(C20222813xn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isAdded() && !isDetached()) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        View view;
        super.onViewStateRestored(bundle);
        if (bundle != null && (view = getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0i0l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissAllowingStateLoss();
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        super.onCreate(bundle);
        setStyle(1, R.style.Theme.Light.NoTitleBar);
        setFeedLayerMaskVM();
        setDismissObserver();
        this.isAddView = false;
        VideoItemParams videoItemParams = this.videoItemParams;
        C1025120cfr c1025120cfr2 = null;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        if (c1025120cfr instanceof QViewModelOwner) {
            c1025120cfr2 = c1025120cfr;
        }
        if (c1025120cfr != null && c1025120cfr2 != null && (feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr2.getFactory()).get(FeedItemFragmentVM.class)) != null && (qLiveData = feedItemFragmentVM.H0) != null && (value = qLiveData.getValue()) != null) {
            value.LJLJLJ(this);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            videoItemParams2.LJLJLJ(this);
        }
        this.quiManager.bind(ClickDescFeedLayerMaskRootModule.class, this.videoItemParams);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setBackgroundColor();
        if (!this.isAddView) {
            addQuickView(view);
            this.isAddView = true;
            EventBusWrapper.register(this);
        }
    }

    @JvmStatic
    public static final ClickDescLayerMaskPopViewFragment show(FragmentManager manager, VideoItemParams videoItemParams) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(manager, "manager");
        return C1230270i0k.LIZ(manager, videoItemParams, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(com.ss.android.ugc.aweme.R.style.__res_0x7f1206ee);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d086e, viewGroup, false);
    }
}
