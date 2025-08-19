package com.ss.android.ugc.aweme.music.ui.pad.v2;

import X.C853520XTn;
import Y.ACListenerS42S0100000_4;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.v2.MusicDetailFragment;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class PadSplitMusicDetailFragment extends MusicDetailFragment {
    public static final /* synthetic */ int z = 0;
    public int x;
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 440));

    @Override // com.ss.android.ugc.aweme.music.v2.MusicDetailFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/music/ui/pad/v2/PadSplitMusicDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.music.v2.MusicDetailFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadSplitMusicDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.music.v2.MusicDetailFragment
    public final LifecycleOwner getLifecycleOwner() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return viewLifecycleOwner;
    }

    @Override // com.ss.android.ugc.aweme.music.v2.MusicDetailFragment
    public final ViewModelProvider zV() {
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        return viewModelProviderOf;
    }

    @Override // com.ss.android.ugc.aweme.music.v2.MusicDetailFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (mutableLiveDataLJIIZILJ = IPadMultiScreenDelegate.INSTANCE.LJIIZILJ(activity)) != null) {
            mutableLiveDataLJIIZILJ.removeObserver((Observer) this.y.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.music.v2.MusicDetailFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        FragmentActivity activity;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!StringsKt__StringsJVMKt.equals(Build.BRAND, "xiaomi", true) && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rr6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), C853520XTn.LIZJ(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f083167);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 432));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (mutableLiveDataLJIIZILJ = IPadMultiScreenDelegate.INSTANCE.LJIIZILJ(activity2)) != null) {
            mutableLiveDataLJIIZILJ.observe(activity2, (Observer) this.y.getValue());
        }
    }
}
