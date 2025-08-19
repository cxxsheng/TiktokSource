package com.bytedance.android.shopping.commentfeed.view;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C0DS6;
import X.C0DX0;
import X.C0DX1;
import X.C2186791AbS;
import X.C344770DWu;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.AbsFragment;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.shopping.commentfeed.model.CommentDetailParams;
import com.bytedance.android.shopping.commentfeed.view.CommentDetailFragment;
import com.bytedance.android.shopping.commentfeed.widget.CommonPageLoadingView;
import com.bytedance.android.shopping.commentfeed.widget.OverScrolledViewPager;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class CommentDetailFragment extends AbsFragment {
    public static final /* synthetic */ int s = 0;
    public OverScrolledViewPager d;
    public ImageView e;
    public ViewGroup f;
    public CommentDetailParams g;
    public C0DX1 h;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public CommonPageLoadingView f7088m;
    public ECStatusView n;
    public boolean o;
    public boolean p;
    public final ViewModelLazy c = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C344770DWu.class), new ALambdaS838S0100000_7((Fragment) this, 546), AFLambdaS303S0000000_7.get$arr$(365));
    public boolean j = true;
    public final boolean q = C0DS6.LIZ();
    public final C0DX0 r = new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DX0
        {
            super(null, null, 3);
        }

        @Override // X.AbstractViewOnClickListenerC324150CgU
        public final void LIZ(View v) {
            CommentDetailFragment commentDetailFragment;
            CommentDetailParams commentDetailParams;
            Intrinsics.checkNotNullParameter(v, "v");
            C344770DWu c344770DWu = (C344770DWu) this.g.c.getValue();
            if (c344770DWu != null && (commentDetailParams = (commentDetailFragment = this.g).g) != null) {
                commentDetailFragment.uV(true);
                c344770DWu.Yk1(new C0DX7(commentDetailParams.getCommentCursor(), 12L, commentDetailParams.getProductId(), "detail", commentDetailFragment.q));
            }
        }
    };

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/commentfeed/view/CommentDetailFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentDetailFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        CommentDetailParams commentDetailParams;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("comment_detail");
        }
        if ((serializable instanceof CommentDetailParams) && (commentDetailParams = (CommentDetailParams) serializable) != null) {
            this.g = commentDetailParams;
        }
    }

    public final void uV(boolean z) {
        CommonPageLoadingView commonPageLoadingView = null;
        if (z) {
            CommonPageLoadingView commonPageLoadingView2 = this.f7088m;
            if (commonPageLoadingView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                commonPageLoadingView = commonPageLoadingView2;
            }
            commonPageLoadingView.setVisibility(0);
            commonPageLoadingView.a.reset();
            commonPageLoadingView.a.showLoading();
            return;
        }
        CommonPageLoadingView commonPageLoadingView3 = this.f7088m;
        if (commonPageLoadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            commonPageLoadingView = commonPageLoadingView3;
        }
        commonPageLoadingView.setVisibility(8);
        commonPageLoadingView.a.reset();
    }

    public final void vV(boolean z) {
        Window window;
        Window window2;
        OverScrolledViewPager overScrolledViewPager = null;
        if (z) {
            ViewGroup viewGroup = this.f;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup = null;
            }
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup2 = null;
            }
            Context context = viewGroup2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f06088f));
            ImageView imageView = this.e;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.__res_0x7f081962);
            View view = this.k;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("netWorkErrorView");
                view = null;
            }
            view.setVisibility(0);
            FragmentActivity activity = getActivity();
            if (activity != null && (window2 = activity.getWindow()) != null) {
                C2186791AbS.LIZ(window2, true);
            }
            OverScrolledViewPager overScrolledViewPager2 = this.d;
            if (overScrolledViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                overScrolledViewPager = overScrolledViewPager2;
            }
            overScrolledViewPager.setVisibility(4);
            return;
        }
        ViewGroup viewGroup3 = this.f;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        ViewGroup viewGroup4 = this.f;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup4 = null;
        }
        Context context2 = viewGroup4.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        viewGroup3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), R.color.__res_0x7f061906));
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView2 = null;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f081963);
        View view2 = this.k;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("netWorkErrorView");
            view2 = null;
        }
        view2.setVisibility(8);
        OverScrolledViewPager overScrolledViewPager3 = this.d;
        if (overScrolledViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            overScrolledViewPager = overScrolledViewPager3;
        }
        overScrolledViewPager.setVisibility(0);
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        C2186791AbS.LIZ(window, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x017b  */
    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentfeed.view.CommentDetailFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c6f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
