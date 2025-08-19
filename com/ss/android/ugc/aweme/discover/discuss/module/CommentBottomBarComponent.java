package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C896350YzG;
import X.InterfaceC1071160ds7;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentBottomBarComponent implements InterfaceC1071160ds7 {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1071160ds7
    public final void LIZJ(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1071160ds7
    public final View getView() {
        return (View) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1071160ds7
    public final void LIZ(ACListenerS42S0100000_4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = getView();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, listener);
        }
    }

    @Override // X.InterfaceC1071160ds7
    public final void LIZIZ(C896350YzG c896350YzG) {
        View view;
        TextView textView;
        if (c896350YzG != null && !c896350YzG.LIZLLL()) {
            View view2 = getView();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (c896350YzG.LJFF() != null && (view = getView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5g)) != null) {
                textView.setText(c896350YzG.LJFF());
                return;
            }
            return;
        }
        View view3 = getView();
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    public CommentBottomBarComponent(Context context, ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = context;
        this.LIZIZ = parentView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 449));
    }
}
