package com.ss.android.ugc.aweme.memories.component.bottom;

import X.C1383300lzZ;
import X.C1386930m5Q;
import X.C1387700m6f;
import X.C2005407mb;
import X.C736230Sna;
import X.InterfaceC1386740m57;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS30S0200000_17;
import Y.ACListenerS41S0200000_29;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryBottomUIOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class MemoriesBottomUIScene extends UIScene<C2005407mb, C1386930m5Q> implements InterfaceC1386740m57 {
    public ViewGroup a;
    public ViewGroup b;
    public View c;

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        MemoriesDataCenter.LJIIIIZZ(this);
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MemoriesDataCenter.LJ(this);
    }

    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = this.a;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup = null;
        }
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k46);
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup3 = null;
        }
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.dm5);
        if (PastMemoryBottomUIOptimize.LIZ() && (view2 = this.c) != null) {
            view2.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.a;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup4 = null;
        }
        viewGroup4.setAlpha(0.0f);
        ViewGroup viewGroup5 = this.a;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.ckp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnTouchListenerC1302204wT(100L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS30S0200000_17(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 4));
        }
        ViewGroup viewGroup6 = this.a;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.dpz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        ViewGroup viewGroup7 = this.a;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
        } else {
            viewGroup2 = viewGroup7;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ckq);
        if (PastMemoryThemeVideo.LIZ() && !PastMemoryOptimize.LIZ()) {
            Intrinsics.checkNotNull(textView);
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) C736230Sna.LIZ(149.0f);
                textView.requestLayout();
            }
        }
        textView.setBackground(AppCompatResources.getDrawable(textView.getContext(), R.drawable.__res_0x7f08059b));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.white));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ViewOnTouchListenerC1302204wT(100L));
        Intrinsics.checkNotNull(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0200000_29(textView, this, 21));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.bottom.MemoriesBottomUIScene.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2005407mb) obj).LIZ;
            }
        }, null, new ALambdaS885S0100000_1(view, 211), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> pair, int i, IThumbnailFling.FlingStatus flingStatus) {
        C1383300lzZ.LIZ(pair, flingStatus);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C1387700m6f.LIZ("memories MemoriesBottomUIScene:onCreateView");
        if (PastMemoryOptimize.LIZ()) {
            i = R.layout.__res_0x7f0d44a1;
        } else {
            i = R.layout.__res_0x7f0d44a0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            return null;
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1386740m57
    public final void m(int i, int i2, Pair curAwemePos) {
        boolean z;
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup = null;
        }
        viewGroup.setAlpha(1.0f);
        Aweme awemeInvoke = getUiActions().LIZ.invoke(Integer.valueOf(((Number) curAwemePos.getFirst()).intValue()));
        if ((awemeInvoke instanceof PlaceholderAweme) && ((PlaceholderAweme) awemeInvoke).getType() == PlaceholderAweme.StatusType.REQUEST_PERMISSION) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ckq);
        if (textView != null) {
            if (z) {
                textView.setBackground(AppCompatResources.getDrawable(textView.getContext(), R.drawable.__res_0x7f08059a));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061bec));
            } else {
                textView.setBackground(AppCompatResources.getDrawable(textView.getContext(), R.drawable.__res_0x7f08059b));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.white));
            }
        }
    }
}
