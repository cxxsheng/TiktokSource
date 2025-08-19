package com.ss.android.ugc.aweme.detail.ultra.component.extra;

import X.C0L3C;
import X.C0LOB;
import X.C1066960dlL;
import X.C1289380jY5;
import X.C14HE;
import X.C21633819en;
import X.C549580LaD;
import X.C822060W6n;
import X.InterfaceC551280Lcx;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.experiment.DetailFeedAdaptationOpt;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.nita.inflate.DetailInflateCommitter;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import java.util.List;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class PerfComponent extends C0LOB implements InterfaceC551280Lcx, InterfaceC551290Lcy {
    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            C822060W6n.LIZ = false;
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            C822060W6n.LIZ = true;
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.FRAGMENT) {
            AbstractFeedAdapter abstractFeedAdapter = LJIILL().R90().mAdapter;
            if (abstractFeedAdapter != null) {
                abstractFeedAdapter.LJJIJLIJ();
                return;
            }
            return;
        }
        C1066960dlL.LIZ = false;
        C1289380jY5.LIZLLL();
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.FRAGMENT) {
            AbstractFeedAdapter abstractFeedAdapter = LJIILL().R90().mAdapter;
            if (abstractFeedAdapter != null) {
                abstractFeedAdapter.e = true;
                return;
            }
            return;
        }
        C1066960dlL.LIZ = true;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            ImmersionBar.with(LJIILL().getActivity()).destroy();
            C0L3C.LIZIZ.LIZ(LJIILL().getActivity());
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.FRAGMENT) {
            return;
        }
        PerfServiceImpl.LIZ().createOrGetRoutePageReport("detail", LJIILL().getActivity());
        String aid = LJIILL().LJJIL().getAid();
        if (!TextUtils.isEmpty(aid)) {
            C0L3C.LIZIZ.LIZJ(LJIILL().getActivity(), new ALambdaS189S1100000_13(this, aid, 0));
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJLLL();
        DetailInflateCommitter.LIZ().preloadOtherView(LJIILL().getActivity(), new int[]{R.layout.__res_0x7f0d0448, CommentServiceImpl.LLLL().LLJLL(), R.layout.__res_0x7f0d0b48, R.layout.__res_0x7f0d0888});
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        Intrinsics.checkNotNullExpressionValue(iPushParamsManagerLJI, "getService(...)");
        iPushParamsManagerLJI.LIZ(LJIILL().getActivity());
        C21633819en.LIZIZ(LJIILL().getActivity(), iPushParamsManagerLJI);
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        List<String> list = DetailFeedAdaptationOpt.LIZ;
        if (DetailFeedAdaptationOpt.LIZ(C549580LaD.LIZ(LJIILL())) || ((intent = LJIILL().getActivity().getIntent()) != null && intent.getBooleanExtra("pre_handle_space", false))) {
            View view2 = LJIILL().R90().mTopSpace;
            if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                layoutParams2.height = C14HE.LJIIJJI();
            }
            BottomSpace bottomSpace = LJIILL().R90().mBottomSpace;
            if (bottomSpace != null && (layoutParams = bottomSpace.getLayoutParams()) != null) {
                layoutParams.height = C14HE.LJIJ;
            }
        }
    }
}
