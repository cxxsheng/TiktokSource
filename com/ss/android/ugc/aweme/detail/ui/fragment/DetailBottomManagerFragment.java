package com.ss.android.ugc.aweme.detail.ui.fragment;

import X.C0LMC;
import X.C0LML;
import X.C0LUY;
import X.C1345300l0H;
import X.C1351460lAD;
import X.C21629419e5;
import X.C508700JqT;
import X.C547910LUc;
import X.C554170Lhc;
import X.InterfaceC2238708j8;
import X.InterfaceC550250LbI;
import Y.AObjectS151S0100000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.experiment.VideoDetailMeasureOpt;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class DetailBottomManagerFragment extends Fragment implements InterfaceC550250LbI, SceneInterface {
    public View c;
    public ViewGroup d;
    public ViewGroup e;
    public VideoItemParams f;
    public C0LMC g;
    public FeedParam h;
    public FragmentManager j;
    public List<? extends C0LUY> k;

    /* renamed from: m, reason: collision with root package name */
    public C0LML f9334m;
    public int n;
    public C547910LUc o;
    public boolean l = true;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(76));
    public final Set<C0LUY> q = new LinkedHashSet();

    @Override // X.InterfaceC550250LbI
    public final Fragment getFragment() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ui/fragment/DetailBottomManagerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DetailBottomManagerFragment";
    }

    @Override // X.InterfaceC550250LbI
    public final BaseListFragmentPanel D8() {
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            return null;
        }
        return c0lmc;
    }

    @Override // X.InterfaceC550250LbI
    public final LifecycleOwner Ha() {
        if (getView() != null) {
            return getViewLifecycleOwner();
        }
        return null;
    }

    @Override // X.InterfaceC550250LbI
    public final FeedParam LJJIL() {
        FeedParam feedParam = this.h;
        if (feedParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedParams");
            return null;
        }
        return feedParam;
    }

    @Override // X.InterfaceC550250LbI
    public final Aweme b2() {
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c0lmc = null;
        }
        return c0lmc.LLLLL();
    }

    @Override // X.InterfaceC550250LbI
    public final C547910LUc getViewModel() {
        C547910LUc c547910LUc = this.o;
        if (c547910LUc == null) {
            return C554170Lhc.LIZ(this);
        }
        return c547910LUc;
    }

    @Override // X.InterfaceC550250LbI
    public final InterfaceC2238708j8<C21629419e5> nL() {
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            return null;
        }
        return c0lmc;
    }

    @Override // X.InterfaceC550250LbI
    public final C0LMC r2() {
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            return null;
        }
        return c0lmc;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Iterator<C0LUY> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.q.clear();
        super.onDestroy();
    }

    @Override // X.InterfaceC550250LbI
    public final void QQ(boolean z) {
        this.l = z;
    }

    @Override // X.InterfaceC550250LbI
    public final void W6(int i) {
        MutableLiveData<Integer> mutableLiveData;
        C547910LUc c547910LUc = this.o;
        if (c547910LUc != null && (mutableLiveData = c547910LUc.k) != null) {
            mutableLiveData.postValue(Integer.valueOf(i));
        }
    }

    public final void wV(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        C547910LUc c547910LUc = this.o;
        if (c547910LUc != null && (mutableLiveData = c547910LUc.h) != null) {
            mutableLiveData.postValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC550250LbI
    public final ViewGroup Az(boolean z) {
        String str;
        if (z) {
            ViewGroup viewGroup = this.d;
            if (viewGroup == null) {
                str = "mTopContainer";
            } else {
                return viewGroup;
            }
        } else {
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 != null) {
                return viewGroup2;
            }
            str = "mBottomContainer";
        }
        Intrinsics.throwUninitializedPropertyAccessException(str);
        return null;
    }

    @Override // X.InterfaceC550250LbI
    public final void Nu(boolean z) {
        this.l = z;
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c0lmc = null;
        }
        C0LML c0lmlLLLLILI = c0lmc.LLLLILI();
        if (c0lmlLLLLILI != null) {
            c0lmlLLLLILI.LP(z);
        }
    }

    @Override // X.InterfaceC550250LbI
    public final String getEnterFrom(boolean z) {
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c0lmc = null;
        }
        String enterFrom = c0lmc.getEnterFrom(true);
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        return enterFrom;
    }

    public final void onDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C547910LUc c547910LUc = this.o;
        if (c547910LUc != null) {
            c547910LUc.a = true;
            MutableLiveData<Boolean> mutableLiveData = c547910LUc.h;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(Boolean.valueOf(event.LIZ));
            }
        }
    }

    @Override // X.InterfaceC550250LbI
    public void onInternalEvent(C21629419e5 event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c0lmc = null;
        }
        c0lmc.onInternalEvent(event);
    }

    @Override // X.InterfaceC550250LbI
    public void onReplyInternalEvent(C21629419e5 event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c0lmc = null;
        }
        c0lmc.onReplyInternalEvent(event);
    }

    @Override // X.InterfaceC550250LbI
    public final void Of(boolean z) {
        float f;
        C0LMC c0lmc = this.g;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c0lmc = null;
        }
        C0LML c0lmlLLLLILI = c0lmc.LLLLILI();
        if (c0lmlLLLLILI != null) {
            if (z) {
                f = 0.3f;
            } else {
                f = 1.0f;
            }
            c0lmlLLLLILI.aJ(f);
            c0lmlLLLLILI.Db(!z);
        }
    }

    @Override // X.InterfaceC550250LbI
    public final void x6(boolean z) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionBeginTransaction2;
        C0LMC c0lmc = this.g;
        C0LMC c0lmc2 = null;
        if (c0lmc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c0lmc = null;
        }
        if (c0lmc.LLLLILI() == null || BravoCommentDetailFeedInputOptAB.LIZIZ()) {
            return;
        }
        if (z) {
            FragmentManager fragmentManager = this.j;
            if (fragmentManager != null && (fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction()) != null) {
                C0LMC c0lmc3 = this.g;
                if (c0lmc3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                } else {
                    c0lmc2 = c0lmc3;
                }
                Object objLLLLILI = c0lmc2.LLLLILI();
                Intrinsics.checkNotNull(objLLLLILI, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                fragmentTransactionBeginTransaction2.show((Fragment) objLLLLILI);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                return;
            }
            return;
        }
        FragmentManager fragmentManager2 = this.j;
        if (fragmentManager2 == null || (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) == null) {
            return;
        }
        C0LMC c0lmc4 = this.g;
        if (c0lmc4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
        } else {
            c0lmc2 = c0lmc4;
        }
        Object objLLLLILI2 = c0lmc2.LLLLILI();
        Intrinsics.checkNotNull(objLLLLILI2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        fragmentTransactionBeginTransaction.hide((Fragment) objLLLLILI2);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void vV(C0LMC fragmentPanel, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentPanel, "fragmentPanel");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.g = fragmentPanel;
        this.j = fragmentManager;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fzm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C1345300l0H.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0237 A[EDGE_INSN: B:150:0x0237->B:57:0x0103 BREAK  A[LOOP:8: B:144:0x021d->B:194:?]] */
    @Override // X.InterfaceC550250LbI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HH(com.ss.android.ugc.aweme.feed.model.Aweme r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ui.fragment.DetailBottomManagerFragment.HH(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Serializable serializable;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<FeedParam> mutableLiveData3;
        MutableLiveData<VideoItemParams> mutableLiveData4;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b3f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fzm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y93);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("feed_param");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.param.FeedParam");
        this.h = (FeedParam) serializable;
        this.f = new VideoItemParams();
        FeedParam feedParam = this.h;
        if (feedParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedParams");
            feedParam = null;
        }
        VideoItemParams videoItemParams = this.f;
        if (videoItemParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams = null;
        }
        videoItemParams.LJLIIIL(feedParam.getEventType());
        VideoItemParams videoItemParams2 = this.f;
        if (videoItemParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams2 = null;
        }
        videoItemParams2.LJLL(feedParam.getPageType());
        VideoItemParams videoItemParams3 = this.f;
        if (videoItemParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams3 = null;
        }
        videoItemParams3.fragment = this;
        VideoItemParams videoItemParams4 = this.f;
        if (videoItemParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams4 = null;
        }
        videoItemParams4.LJLILLLLZI(feedParam);
        VideoItemParams videoItemParams5 = this.f;
        if (videoItemParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams5 = null;
        }
        videoItemParams5.isFromPostList = feedParam.isFromPostList();
        FeedParam feedParam2 = this.h;
        if (feedParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedParams");
            feedParam2 = null;
        }
        if (!Intrinsics.areEqual(feedParam2.getEventType(), "video_reply")) {
            FeedParam feedParam3 = this.h;
            if (feedParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFeedParams");
                feedParam3 = null;
            }
            if (!feedParam3.isVideoDiary()) {
                z = true;
            }
        }
        this.l = z;
        C547910LUc c547910LUcLIZ = C554170Lhc.LIZ(this);
        this.o = c547910LUcLIZ;
        if (c547910LUcLIZ != null && (mutableLiveData4 = c547910LUcLIZ.c) != null) {
            VideoItemParams videoItemParams6 = this.f;
            if (videoItemParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
                videoItemParams6 = null;
            }
            mutableLiveData4.setValue(videoItemParams6);
        }
        C547910LUc c547910LUc = this.o;
        if (c547910LUc != null && (mutableLiveData3 = c547910LUc.d) != null) {
            FeedParam feedParam4 = this.h;
            if (feedParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFeedParams");
                feedParam4 = null;
            }
            mutableLiveData3.setValue(feedParam4);
        }
        C547910LUc c547910LUc2 = this.o;
        if (c547910LUc2 != null && (mutableLiveData2 = c547910LUc2.e) != null) {
            mutableLiveData2.setValue(Integer.valueOf(this.n));
        }
        C547910LUc c547910LUc3 = this.o;
        if (c547910LUc3 != null && (mutableLiveData = c547910LUc3.h) != null) {
            mutableLiveData.observe(this, new C508700JqT(new ALambdaS897S0100000_13(this, 118)));
        }
        VideoItemParams videoItemParams7 = this.f;
        if (videoItemParams7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams7 = null;
        }
        Fragment fragment = videoItemParams7.fragment;
        if (fragment != null) {
            ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
            VideoItemParams videoItemParams8 = this.f;
            if (videoItemParams8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
                videoItemParams8 = null;
            }
            String eventType = videoItemParams8.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            iCleanModeExecutorLJJIIJ.observeNonHolderClean(fragment, eventType, new AObjectS151S0100000_13(this, 24));
        }
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        return view2;
    }

    @JvmStatic
    public static final DetailBottomManagerFragment uV(View view, FragmentManager fragmentManager, FeedParam params, C0LMC fragmentPanel) {
        View relativeLayout;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fragmentPanel, "fragmentPanel");
        if (view == null || fragmentManager == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fya);
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("new_fragment_detail_bottom_container");
        if (fragmentFindFragmentByTag != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                boolean z = fragmentFindFragmentByTag instanceof DetailBottomManagerFragment;
                if (!z) {
                    return null;
                }
                DetailBottomManagerFragment detailBottomManagerFragment = (DetailBottomManagerFragment) fragmentFindFragmentByTag;
                if (detailBottomManagerFragment != null) {
                    detailBottomManagerFragment.vV(fragmentPanel, fragmentManager);
                }
                if (!z) {
                    return null;
                }
                return (DetailBottomManagerFragment) fragmentFindFragmentByTag;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            }
            DetailBottomManagerFragment detailBottomManagerFragment2 = new DetailBottomManagerFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("feed_param", params);
            detailBottomManagerFragment2.setArguments(bundle);
            detailBottomManagerFragment2.vV(fragmentPanel, fragmentManager);
            FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.fya, detailBottomManagerFragment2, "new_fragment_detail_bottom_container");
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            return detailBottomManagerFragment2;
        }
        if (((Number) VideoDetailMeasureOpt.LIZ.getValue()).intValue() != 0) {
            relativeLayout = new MeasureOnceRelativeLayout2(viewGroup.getContext(), null);
        } else {
            relativeLayout = new RelativeLayout(viewGroup.getContext());
        }
        relativeLayout.setId(R.id.fya);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.ss.android.ugc.aweme.detail.ui.fragment.DetailBottomManagerFragment$Companion.newInstance()");
        viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        DetailBottomManagerFragment detailBottomManagerFragment22 = new DetailBottomManagerFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("feed_param", params);
        detailBottomManagerFragment22.setArguments(bundle2);
        detailBottomManagerFragment22.vV(fragmentPanel, fragmentManager);
        FragmentTransaction fragmentTransactionBeginTransaction22 = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction22.add(R.id.fya, detailBottomManagerFragment22, "new_fragment_detail_bottom_container");
        fragmentTransactionBeginTransaction22.commitAllowingStateLoss();
        return detailBottomManagerFragment22;
    }
}
