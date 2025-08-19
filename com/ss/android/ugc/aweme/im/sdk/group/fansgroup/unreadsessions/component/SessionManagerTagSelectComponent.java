package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component;

import X.C1835930xlc;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS173S0100000_36;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.components.common.ViewComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionManagerTagSelectComponent extends ViewComponent<View> {
    public final PrivateSessionsManageLiveDatas i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10718m;
    public final Lazy n;
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.ViewComponent, com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent, X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2386981IPl
    public final int getVisibility() {
        View viewLJIJI = LJIJI();
        if (viewLJIJI != null) {
            return viewLJIJI.getVisibility();
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        this.i.LIZ().observe(this, new AObjectS173S0100000_36(this, 37));
        View viewLJIJI = LJIJI();
        if (viewLJIJI != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIJI, new ACListenerS40S0100000_2(this, 2764));
        }
        ViewGroup viewGroup = (ViewGroup) this.f10718m.getValue();
        if (viewGroup != null) {
            LJIJJ(viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.n.getValue();
        if (viewGroup2 != null) {
            LJIJJ(viewGroup2);
        }
        Iterator it = ((ArrayList) this.j.getValue()).iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            C1835930xlc c1835930xlc = (C1835930xlc) it.next();
            Object obj = ((ArrayList) this.o.getValue()).get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            DmtTextView dmtTextView = (DmtTextView) obj;
            dmtTextView.setText(c1835930xlc.LIZIZ);
            dmtTextView.setTag(c1835930xlc);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(this, dmtTextView, 709));
            if (Intrinsics.areEqual(c1835930xlc.LIZ, "key_important") && !Intrinsics.areEqual(this.i.LIZ().getValue(), c1835930xlc)) {
                this.i.LIZ().setValue(c1835930xlc);
            }
            i = i2;
        }
    }

    public final void LJIJJ(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DmtTextView) {
                    ((ArrayList) this.o.getValue()).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                    LJIJJ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
                if (i != childCount) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void LJIJJLI(boolean z) {
        if (z) {
            TextView textView = (TextView) this.k.getValue();
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.TextPrimary));
            }
            View view = (View) this.l.getValue();
            if (view != null) {
                view.setAlpha(1.0f);
                return;
            }
            return;
        }
        TextView textView2 = (TextView) this.k.getValue();
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.__res_0x7f060198));
        }
        View view2 = (View) this.l.getValue();
        if (view2 == null) {
            return;
        }
        view2.setAlpha(0.6f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionManagerTagSelectComponent(View tagSelectContainer, PrivateSessionsManageLiveDatas sessionLiveDatas) {
        super(tagSelectContainer);
        Intrinsics.checkNotNullParameter(tagSelectContainer, "tagSelectContainer");
        Intrinsics.checkNotNullParameter(sessionLiveDatas, "sessionLiveDatas");
        this.i = sessionLiveDatas;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(541));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 506));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 505));
        this.f10718m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 507));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 508));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(540));
    }
}
