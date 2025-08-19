package com.ss.android.ugc.aweme.commentfeed;

import X.AbstractC1054300dQv;
import X.C0BE3;
import X.C1035830cx8;
import X.C1036530cyG;
import X.C1036780cyf;
import X.C1036850cym;
import X.C1056630dUg;
import X.C1065530dj2;
import X.C1690690tzM;
import X.C853480XTj;
import X.InterfaceC1035380cwP;
import X.InterfaceC1036670cyU;
import X.InterfaceC1038170d0u;
import X.InterfaceC1050720dL9;
import X.InterfaceC1052820dOX;
import X.InterfaceC1052840dOZ;
import X.InterfaceC374430EfO;
import android.R;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.experiment.CommentFeedPadRotateBugFixSettings;
import com.ss.android.ugc.aweme.comment.ui.CommentFeedDialogFragment;
import com.ss.android.ugc.aweme.commentfeed.animate.CommentFeedAnimate;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedRootUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NavigationBarColorCaller;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class CommentFeedFragment extends AbsFragment {
    public View A;
    public Integer B;
    public CommentFeedDialogFragment C;
    public C1035830cx8 c;
    public C1036850cym d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(229));
    public InterfaceC374430EfO f;
    public InterfaceC1038170d0u g;
    public InterfaceC1035380cwP h;
    public InterfaceC1036670cyU j;
    public InterfaceC1050720dL9 k;
    public AbstractC1054300dQv l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1052820dOX f9034m;
    public InterfaceC1052840dOZ n;
    public C1036780cyf o;
    public CommentFeedAnimate p;
    public Rect q;
    public FragmentManager r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f9035t;
    public Integer u;
    public boolean v;
    public final ISimPlayer w;
    public SmartImageView x;
    public SmartImageView y;
    public View z;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commentfeed/CommentFeedFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentFeedFragment";
    }

    public final C1036530cyG wV() {
        return C0BE3.LIZ(this);
    }

    public CommentFeedFragment() {
        ISimPlayer iSimPlayer = C1690690tzM.LIZ(true, true).LIZ;
        Intrinsics.checkNotNullExpressionValue(iSimPlayer, "getSimPlayer(...)");
        this.w = iSimPlayer;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        MutableLiveData<Lifecycle.Event> mutableLiveData;
        super.onPause();
        C1036530cyG c1036530cyGWV = wV();
        if (c1036530cyGWV != null && (mutableLiveData = c1036530cyGWV.f2825m) != null) {
            mutableLiveData.setValue(Lifecycle.Event.ON_PAUSE);
        }
    }

    public final void finish() {
        InterfaceC1052820dOX interfaceC1052820dOX;
        FragmentTransaction fragmentTransactionBeginTransaction;
        MutableLiveData<Boolean> mutableLiveData;
        C1036530cyG c1036530cyGWV = wV();
        if (c1036530cyGWV != null && (mutableLiveData = c1036530cyGWV.v) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        FragmentManager fragmentManager = this.r;
        Aweme aweme = null;
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        C1036530cyG c1036530cyGWV2 = wV();
        if (c1036530cyGWV2 != null && (interfaceC1052820dOX = c1036530cyGWV2.g) != null) {
            C1036850cym c1036850cym = this.d;
            if (c1036850cym != null) {
                aweme = c1036850cym.a;
            }
            interfaceC1052820dOX.LJIIJ(aweme);
        }
        CommentFeedDialogFragment commentFeedDialogFragment = this.C;
        if (commentFeedDialogFragment != null) {
            commentFeedDialogFragment.dismissAllowingStateLoss();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        Window window;
        int iIntValue;
        Integer num;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onDestroy();
        if (!C1065530dj2.LIZ() && (num = this.f9035t) != null) {
            int iIntValue2 = num.intValue();
            FragmentActivity activity = getActivity();
            if (activity != null && (window2 = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iIntValue2);
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            Integer num2 = this.B;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            window.setStatusBarColor(iIntValue);
        }
        Integer num3 = this.u;
        if (num3 != null) {
            C853480XTj.LIZ(getActivity(), num3.intValue(), NavigationBarColorCaller.COMMENT_FEED_CLOSE, false, null);
        }
        this.w.release();
        ((QUIManager) this.e.getValue()).unbind(CommentFeedRootUIModule.class);
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        MutableLiveData<Lifecycle.Event> mutableLiveData;
        FragmentActivity activity;
        Window window;
        super.onResume();
        if (!C1065530dj2.LIZ() && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
        C1035830cx8 c1035830cx8 = this.c;
        if (c1035830cx8 != null && c1035830cx8.LIZIZ) {
            requireActivity().getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: X.0XJT
                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    this.LIZ.uV(false, false);
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.CommentFeedFragment$onResume$1", "com_ss_android_ugc_aweme_commentfeed_CommentFeedFragment$onResume$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    super(true);
                }
            });
        }
        C1036530cyG c1036530cyGWV = wV();
        if (c1036530cyGWV != null && (mutableLiveData = c1036530cyGWV.f2825m) != null) {
            mutableLiveData.setValue(Lifecycle.Event.ON_RESUME);
        }
    }

    @Subscribe
    public final void onEvent(C1056630dUg c1056630dUg) {
        Intent intent;
        if (c1056630dUg != null && (intent = c1056630dUg.LIZ) != null && intent.getBooleanExtra("publish_not_jump_tab", false)) {
            return;
        }
        uV(false, false);
    }

    public final void xV(ViewGroup viewGroup) {
        Integer numValueOf;
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content).getY() == 0.0f) {
                StatusBarUtil.LJ(activity, false);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                numValueOf = Integer.valueOf(window.getNavigationBarColor());
            } else {
                numValueOf = null;
            }
            this.u = numValueOf;
            if (!C1065530dj2.LIZ()) {
                C853480XTj.LIZ(activity, ViewCompat.MEASURED_STATE_MASK, NavigationBarColorCaller.COMMENT_FEED_SHOW, false, null);
            }
        }
        if (!(getActivity() instanceof CommentFeedActivity)) {
            viewGroup.setPadding(0, UIUtils.getStatusBarHeight(requireContext()), 0, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (((Number) CommentFeedPadRotateBugFixSettings.LIZ.getValue()).intValue() == 1) {
            if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                return;
            }
            C1036530cyG c1036530cyGWV = wV();
            if (c1036530cyGWV != null && (mutableLiveData = c1036530cyGWV.q) != null && (value = mutableLiveData.getValue()) != null) {
                int iIntValue = value.intValue();
                int i = newConfig.orientation;
                if (i == 1) {
                    C1036530cyG c1036530cyGWV2 = wV();
                    if (c1036530cyGWV2 != null) {
                        c1036530cyGWV2.C.setValue(Integer.valueOf(iIntValue - 1));
                    }
                    C1036530cyG c1036530cyGWV3 = wV();
                    if (c1036530cyGWV3 != null) {
                        c1036530cyGWV3.C.setValue(Integer.valueOf(iIntValue));
                    }
                } else if (i == 2) {
                    C1036530cyG c1036530cyGWV4 = wV();
                    if (c1036530cyGWV4 != null) {
                        c1036530cyGWV4.al1(iIntValue, null);
                    }
                    C1036530cyG c1036530cyGWV5 = wV();
                    if (c1036530cyGWV5 != null) {
                        c1036530cyGWV5.C.setValue(Integer.valueOf(iIntValue));
                    }
                }
            }
            FrameLayout frameLayout = this.s;
            Intrinsics.checkNotNull(frameLayout);
            xV(frameLayout);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        CommentFeedAnimate commentFeedAnimate;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        C1036780cyf c1036780cyf = this.o;
        if (c1036780cyf != null) {
            c1036780cyf.LIZIZ = System.currentTimeMillis();
        }
        if (this.q != null && (commentFeedAnimate = this.p) != null) {
            commentFeedAnimate.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV(boolean r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment.uV(boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r22, android.view.ViewGroup r23, android.os.Bundle r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
