package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.AbstractC726330SUi;
import X.C0SMR;
import X.C0SOR;
import X.C0SOS;
import X.C509180JrF;
import X.C711600Rox;
import X.C717220Ry1;
import X.C721270SAw;
import X.C723060SHt;
import X.C724320SMp;
import X.C724590SNq;
import X.C724740SOf;
import X.InterfaceC744940T3x;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.TransitionViewModel;
import com.ss.android.ugc.aweme.davinci.bottom.panel.VideoTransitionFragment;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.base.viewmodel.FragmentType;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListView;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoTransitionFragment extends DouyinMultiTabPanelFragment<TransitionViewModel> {
    public String B;
    public Map<Integer, View> A = new LinkedHashMap();
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 53));

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String CV() {
        return "video_transition";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean EV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment, com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/VideoTransitionFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment, com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoTransitionFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment, com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment, com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void MV() {
        ((TransitionViewModel) HV()).applyToAll();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void NV() {
        super.NV();
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.u.getValue();
        if (interfaceC744940T3x != null) {
            AdvancedEditMobHelperKt.LJIIIIZZ(interfaceC744940T3x, C711600Rox.LIZ(HV().getNleEditorContext()));
        }
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final BaseEditorViewModel RV() {
        C723060SHt c723060SHt = TransitionViewModel.Companion;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c723060SHt.getClass();
        return C723060SHt.LIZ(fragmentActivityRequireActivity);
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment, com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void zV() {
        super.zV();
        HV().getHide().setValue(FragmentType.TRANSITION);
        ((TransitionViewModel) HV()).setHasShow(false);
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final C0SOS wV() {
        String str;
        C0SOR c0sor = new C0SOR();
        C717220Ry1 c717220Ry1 = this.j;
        if (c717220Ry1 == null || (str = c717220Ry1.LIZLLL) == null) {
            str = "transition";
        }
        c0sor.LIZ = str;
        c0sor.LIZIZ = new C724740SOf(true, R.color.__res_0x7f0602e3, new VideoTransitionFragment$provideResourcePanelConfig$1(this), true, 3034);
        return new C0SOS(c0sor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String BV() {
        String string;
        NLESegmentTransition curSlotTransition = ((TransitionViewModel) HV()).getCurSlotTransition();
        if (curSlotTransition == null) {
            string = getString(ActionType.TRANSITION.getResId());
        } else {
            string = curSlotTransition.getExtra("transition_name") + ": " + Float.valueOf(((float) Math.floor((TimeUnit.MICROSECONDS.toMillis(curSlotTransition.LIZLLL()) / 1000.0f) * r3)) / 10) + 's';
        }
        Intrinsics.checkNotNull(string);
        String nameId = ActionType.TRANSITION.getNameId();
        String str = this.B;
        if (str == null) {
            str = "";
        }
        return GsonUtil.LIZIZ(new C0SMR(nameId, str, string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void OV() {
        Float fValueOf;
        boolean z;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.u.getValue();
        if (interfaceC744940T3x != null) {
            NLESegmentTransition curSlotTransition = ((TransitionViewModel) HV()).getCurSlotTransition();
            if (curSlotTransition == null) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(((float) Math.floor((TimeUnit.MICROSECONDS.toMillis(curSlotTransition.LIZLLL()) / 1000.0f) * r3)) / 10);
            }
            String curApplyTransitionId = ((TransitionViewModel) HV()).getCurApplyTransitionId();
            if (curSlotTransition == null) {
                z = true;
            } else {
                z = false;
            }
            AdvancedEditMobHelperKt.LJJJJZ(false, z, interfaceC744940T3x, C711600Rox.LIZ(HV().getNleEditorContext()), curApplyTransitionId, fValueOf);
        }
        super.OV();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void onConfirmClick() {
        Float fValueOf;
        boolean z;
        NLESegmentTransition curSlotTransition = ((TransitionViewModel) HV()).getCurSlotTransition();
        if (curSlotTransition == null) {
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(((float) Math.floor((TimeUnit.MICROSECONDS.toMillis(curSlotTransition.LIZLLL()) / 1000.0f) * r3)) / 10);
        }
        NLETrack selectedTrack = HV().getNleEditorContext().getSelectedTrack();
        if (selectedTrack != null) {
            selectedTrack.setExtra("track_extra_is_user_edit_video", "true");
        }
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.u.getValue();
        if (interfaceC744940T3x != null) {
            String curApplyTransitionId = ((TransitionViewModel) HV()).getCurApplyTransitionId();
            if (curSlotTransition == null) {
                z = true;
            } else {
                z = false;
            }
            AdvancedEditMobHelperKt.LJJJJZ(true, z, interfaceC744940T3x, C711600Rox.LIZ(HV().getNleEditorContext()), curApplyTransitionId, fValueOf);
        }
        super.onConfirmClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initState() {
        StringBuilder sb = StringBuilderCache.get();
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(timeUnit.toMillis(((TransitionViewModel) HV()).getMinDuration()) / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append('s');
        ((TextView) _$_findCachedViewById(R.id._05i_res_0x7f0ab06e)).setText(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(timeUnit.toMillis(((TransitionViewModel) HV()).getMaxDuration()) / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb2.append(str2);
        sb2.append('s');
        ((TextView) _$_findCachedViewById(R.id._05h_res_0x7f0ab06d)).setText(StringBuilderCache.release(sb2));
        ((TransitionViewModel) HV()).getSeekBarVisibilityChangeEvent().setValue(Boolean.valueOf(((TransitionViewModel) HV()).hasTransition()));
        CircleSeekBar circleSeekBar = (CircleSeekBar) _$_findCachedViewById(R.id._05k_res_0x7f0ab070);
        TransitionViewModel viewModel = (TransitionViewModel) HV();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        float defaultDuration = ((viewModel.getDefaultDuration() - viewModel.getMinDuration()) * 1.0f) / (viewModel.getMaxDuration() - viewModel.getMinDuration());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Transition p1----");
        sb3.append(defaultDuration);
        sb3.append(' ');
        C721270SAw.LIZ(StringBuilderCache.release(sb3));
        circleSeekBar.setCurrPosition((int) (defaultDuration * 100));
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment
    public final Fragment YV(C724320SMp category) {
        String str;
        Intrinsics.checkNotNullParameter(category, "category");
        Fragment fragmentInstantiate = Fragment.instantiate(requireContext(), TransitionTabItemFragment.class.getCanonicalName());
        Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "instantiate(...)");
        Bundle bundle = new Bundle();
        bundle.putString("category", category.LIZIZ);
        bundle.putString("category_name", category.LIZ);
        C717220Ry1 c717220Ry1 = this.j;
        if (c717220Ry1 == null || (str = c717220Ry1.LIZLLL) == null) {
            str = "transition";
        }
        bundle.putString("panel", str);
        fragmentInstantiate.setArguments(bundle);
        return fragmentInstantiate;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment, com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final View _$_findCachedViewById(int i) {
        if (this.A == null) {
            this.A = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.A.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.A.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment
    public final void onPageSelected(int i) {
        String strLJ;
        NLEResourceNode nLEResourceNodeLIZIZ;
        Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.getOrNull(this.s, i);
        if (fragment == null) {
            return;
        }
        XV(false);
        if ((fragment instanceof TransitionTabItemFragment) && fragment.isResumed()) {
            NLESegmentTransition curSlotTransition = ((TransitionViewModel) HV()).getCurSlotTransition();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (curSlotTransition != null && (nLEResourceNodeLIZIZ = curSlotTransition.LIZIZ()) != null) {
                strLJ = nLEResourceNodeLIZIZ.LJ();
            } else {
                strLJ = null;
            }
            View view = fragment.getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v5q);
            }
            ResourceListView resourceListView = (ResourceListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (strLJ == null) {
                strLJ = "";
            }
            ResourceListView.LIZLLL(resourceListView, strLJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
    /* JADX WARN: Type inference failed for: r0v48, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment, com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        NLESegmentTransition curSlotTransition;
        long j;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        HV().getShow().setValue(FragmentType.TRANSITION);
        ((TransitionViewModel) HV()).setHasShow(true);
        SV("转场");
        KV(_$_findCachedViewById(R.id._05k_res_0x7f0ab070));
        NLESegmentTransition curSlotTransition2 = ((TransitionViewModel) HV()).getCurSlotTransition();
        if (curSlotTransition2 == null) {
            this.B = getString(ActionType.TRANSITION.getResId());
        } else {
            String extra = curSlotTransition2.getExtra("transition_name");
            float fFloor = ((float) Math.floor((TimeUnit.MICROSECONDS.toMillis(curSlotTransition2.LIZLLL()) / 1000.0f) * r3)) / 10;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(extra);
            sb.append(": ");
            sb.append(fFloor);
            sb.append('s');
            this.B = StringBuilderCache.release(sb);
        }
        NLETrackSlot preNLESlot = ((TransitionViewModel) HV()).getPreNLESlot();
        if (preNLESlot != null && (curSlotTransition = ((TransitionViewModel) HV()).getCurSlotTransition()) != null) {
            long jLIZLLL = curSlotTransition.LIZLLL();
            long jLIZIZ = preNLESlot.LIZIZ();
            if (curSlotTransition.LIZJ()) {
                j = jLIZLLL;
            } else {
                j = jLIZLLL / 2;
            }
            long j2 = jLIZIZ - j;
            HV().getNleEditorContext().getPlayer().J0(j2, jLIZLLL + j2);
        }
        ((CircleSeekBar) _$_findCachedViewById(R.id._05k_res_0x7f0ab070)).setOnSliderChangeListener(new AbstractC726330SUi() { // from class: X.0SMb
            @Override // X.AbstractC726330SUi
            public final void LIZIZ(int i) {
                CircleSeekBar circleSeekBar = (CircleSeekBar) this.LIZ._$_findCachedViewById(R.id._05k_res_0x7f0ab070);
                if (circleSeekBar != null) {
                    circleSeekBar.setCurrPosition(i);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v25, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
            @Override // X.AbstractC726330SUi
            public final void LIZJ(int i) {
                ((TransitionViewModel) this.LIZ.HV()).updateTransition(((TransitionViewModel) this.LIZ.HV()).getMinDuration() + ((long) ((((TransitionViewModel) this.LIZ.HV()).getMaxDuration() - ((TransitionViewModel) this.LIZ.HV()).getMinDuration()) * (i / 100))), 1);
                this.LIZ.JV();
                InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.LIZ.u.getValue();
                if (interfaceC744940T3x != null) {
                    VideoTransitionFragment videoTransitionFragment = this.LIZ;
                    AdvancedEditMobHelperKt.LJIILIIL(interfaceC744940T3x, ((float) Math.floor((TimeUnit.MICROSECONDS.toMillis(r1) / 1000.0f) * r3)) / 10, ((TransitionViewModel) videoTransitionFragment.HV()).getCurApplyTransitionId(), C711600Rox.LIZ(videoTransitionFragment.HV().getNleEditorContext()));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v20, types: [com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel] */
            @Override // X.AbstractC726330SUi
            public final void LIZLLL(float f, int i, int i2) {
                TextView textView;
                View contentView;
                View contentView2;
                PopupWindow popupWindow = this.LIZ.k;
                TextView textView2 = null;
                if (popupWindow != null && (contentView2 = popupWindow.getContentView()) != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.tv_content);
                } else {
                    textView = null;
                }
                PopupWindow popupWindow2 = this.LIZ.k;
                if (popupWindow2 != null && (contentView = popupWindow2.getContentView()) != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3hy_res_0x7f0abf96);
                }
                float millis = TimeUnit.MICROSECONDS.toMillis(((TransitionViewModel) this.LIZ.HV()).getMinDuration() + ((long) ((((TransitionViewModel) this.LIZ.HV()).getMaxDuration() - ((TransitionViewModel) this.LIZ.HV()).getMinDuration()) * (i2 / 100)))) / 1000.0f;
                if (textView != null) {
                    String str = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(millis)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
                if (textView2 != null) {
                    textView2.setText("s");
                }
                if (i == 0) {
                    this.LIZ.HV().getNleEditorContext().getPlayer().pause();
                    VideoTransitionFragment videoTransitionFragment = this.LIZ;
                    videoTransitionFragment.TV(f, ((CircleSeekBar) this.LIZ._$_findCachedViewById(R.id._05k_res_0x7f0ab070)).getHandleCenterRelativeY() + ((CircleSeekBar) this.LIZ._$_findCachedViewById(R.id._05k_res_0x7f0ab070)).getHandleRadius(), videoTransitionFragment._$_findCachedViewById(R.id._05k_res_0x7f0ab070));
                } else {
                    VideoTransitionFragment videoTransitionFragment2 = this.LIZ;
                    videoTransitionFragment2.UV(f, videoTransitionFragment2._$_findCachedViewById(R.id._05k_res_0x7f0ab070));
                }
            }
        });
        C723060SHt c723060SHt = TransitionViewModel.Companion;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c723060SHt.getClass();
        C723060SHt.LIZ(fragmentActivityRequireActivity).getSeekBarVisibilityChangeEvent().observe((LifecycleOwner) this.C.getValue(), new C509180JrF(new ALambdaS901S0100000_17(this, 45)));
        ((TransitionViewModel) HV()).getPanelMinHeight().observe((LifecycleOwner) this.C.getValue(), new C509180JrF(new ALambdaS901S0100000_17(this, 46)));
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        C723060SHt.LIZ(fragmentActivityRequireActivity2).getSeekBarPositionChangeEvent().observe((LifecycleOwner) this.C.getValue(), new C509180JrF(new ALambdaS901S0100000_17(this, 47)));
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        C723060SHt.LIZ(fragmentActivityRequireActivity3).getOnChooseTransition().observe((LifecycleOwner) this.C.getValue(), new C509180JrF(new ALambdaS901S0100000_17(this, 48)));
        initState();
    }
}
