package com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui;

import X.C0R1K;
import X.C0SA1;
import X.C693630R2o;
import X.C703340Rbd;
import X.C714770Ru4;
import X.C714850RuC;
import X.InterfaceC618630O8c;
import X.InterfaceC714740Ru1;
import X.InterfaceC714820Ru9;
import X.InterfaceC714860RuD;
import Y.ACListenerS51S0100000_14;
import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.ktv.KtvAudioParam;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.ktv.edit.ItemState;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningState;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui.KtvTuningPanelScene;
import com.ss.android.ugc.aweme.tools.ktv.experiment.KtvDefaultVolumeBgmPosition;
import com.ss.android.ugc.aweme.tools.ktv.experiment.KtvDefaultVolumeVoicePosition;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleSeekBar;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class KtvTuningPanelScene extends Scene implements BaseJediView {
    public final InterfaceC714740Ru1 a;
    public final Lazy b;
    public View c;
    public StyleSeekBar d;
    public StyleSeekBar e;
    public StyleTextView f;
    public StyleTextView g;
    public AudioTrackDelayCursorView h;
    public StyleTextView i;
    public RecyclerView j;
    public C0SA1 k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public C703340Rbd f13609m;

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final KtvTuningViewModel LLJJIJIIJIL() {
        return (KtvTuningViewModel) this.b.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = LLJJIJIIJIL().g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Ru6] */
    public final void LLJJIJIL() {
        final KtvTuningViewModel ktvTuningViewModelLLJJIJIIJIL = LLJJIJIIJIL();
        C714770Ru4 c714770Ru4 = ktvTuningViewModelLLJJIJIIJIL.n;
        ?? r2 = new InterfaceC714860RuD() { // from class: X.0Ru6
            @Override // X.InterfaceC714860RuD
            public final void onLoadFailed() {
                KtvTuningViewModel ktvTuningViewModel = ktvTuningViewModelLLJJIJIIJIL;
                ktvTuningViewModel.getClass();
                ktvTuningViewModel.setState(AFLambdaS373S0000000_17.get$arr$(267));
            }

            @Override // X.InterfaceC714860RuD
            public final void onLoading() {
                KtvTuningViewModel ktvTuningViewModel = ktvTuningViewModelLLJJIJIIJIL;
                ktvTuningViewModel.getClass();
                ktvTuningViewModel.setState(AFLambdaS373S0000000_17.get$arr$(273));
            }

            @Override // X.InterfaceC714860RuD
            public final void LIZ(List<? extends Effect> effects) {
                ReverberationData reverberation;
                Intrinsics.checkNotNullParameter(effects, "effects");
                ((ArrayList) ktvTuningViewModelLLJJIJIIJIL.e).clear();
                TuningData tuningDataLJFF = ktvTuningViewModelLLJJIJIIJIL.c.LJFF();
                if (tuningDataLJFF != null) {
                    reverberation = tuningDataLJFF.getReverberation();
                } else {
                    reverberation = null;
                }
                KtvTuningViewModel ktvTuningViewModel = ktvTuningViewModelLLJJIJIIJIL;
                for (Effect effect : effects) {
                    if (reverberation != null && Intrinsics.areEqual(effect.getEffect_id(), reverberation.getId())) {
                        C705580RfF c705580RfF = C705580RfF.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ktv_resource selected reverberation id: ");
                        sb.append(reverberation.getId());
                        sb.append(" res_id: ");
                        sb.append(reverberation.getResId());
                        c705580RfF.logD(StringBuilderCache.release(sb));
                        List<C714780Ru5> list = ktvTuningViewModel.e;
                        C714780Ru5 c714780Ru5 = new C714780Ru5();
                        c714780Ru5.LIZ = effect;
                        c714780Ru5.LIZ(ItemState.SELECTED);
                        ((ArrayList) list).add(c714780Ru5);
                    } else {
                        C714770Ru4 c714770Ru42 = ktvTuningViewModel.n;
                        if (c714770Ru42.LIZ.LLZZ(new Effect(effect))) {
                            List<C714780Ru5> list2 = ktvTuningViewModel.e;
                            C714780Ru5 c714780Ru52 = new C714780Ru5();
                            c714780Ru52.LIZ = effect;
                            c714780Ru52.LIZ(ItemState.DOWNLOADED);
                            ((ArrayList) list2).add(c714780Ru52);
                        } else {
                            List<C714780Ru5> list3 = ktvTuningViewModel.e;
                            C714780Ru5 c714780Ru53 = new C714780Ru5();
                            c714780Ru53.LIZ = effect;
                            c714780Ru53.LIZ(ItemState.NOT_DOWNLOAD);
                            ((ArrayList) list3).add(c714780Ru53);
                        }
                    }
                }
                KtvTuningViewModel ktvTuningViewModel2 = ktvTuningViewModelLLJJIJIIJIL;
                ktvTuningViewModel2.getClass();
                ktvTuningViewModel2.setState(new ALambdaS901S0100000_17(ktvTuningViewModel2, 753));
            }
        };
        c714770Ru4.getClass();
        if (!((ArrayList) c714770Ru4.LIZIZ).isEmpty()) {
            r2.LIZ(c714770Ru4.LIZIZ);
        } else {
            c714770Ru4.LIZ.LIZLLL(new C714850RuC(c714770Ru4, r2));
        }
    }

    public final void LLJJJ() {
        StyleTextView styleTextView = this.f;
        StyleTextView styleTextView2 = null;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useRecommendVolumeBtn");
            styleTextView = null;
        }
        styleTextView.setVisibility(0);
        StyleTextView styleTextView3 = this.g;
        if (styleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendVolumeTip");
        } else {
            styleTextView2 = styleTextView3;
        }
        styleTextView2.setVisibility(8);
        TuningData tuningDataLJFF = LLJJIJIIJIL().c.LJFF();
        if (tuningDataLJFF != null) {
            tuningDataLJFF.setUseRecommendVolume(false);
        }
    }

    public final void LLJJJIL() {
        TuningData tuningDataLJFF = LLJJIJIIJIL().c.LJFF();
        if (tuningDataLJFF != null) {
            tuningDataLJFF.setUseRecommendVolume(true);
        }
        StyleTextView styleTextView = this.f;
        StyleTextView styleTextView2 = null;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useRecommendVolumeBtn");
            styleTextView = null;
        }
        styleTextView.setVisibility(8);
        StyleTextView styleTextView3 = this.g;
        if (styleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendVolumeTip");
        } else {
            styleTextView2 = styleTextView3;
        }
        styleTextView2.setVisibility(0);
    }

    public KtvTuningPanelScene(InterfaceC714740Ru1 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(KtvTuningViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 32));
    }

    public final void LLJJL(int i) {
        StyleTextView styleTextView = null;
        if (i > 0) {
            StyleTextView styleTextView2 = this.i;
            if (styleTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceDelayTipView");
            } else {
                styleTextView = styleTextView2;
            }
            styleTextView.setText(getResources().getString(R.string.__res_0x7f11b7c4, Integer.valueOf(Math.abs(i))));
            return;
        }
        if (i < 0) {
            StyleTextView styleTextView3 = this.i;
            if (styleTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceDelayTipView");
            } else {
                styleTextView = styleTextView3;
            }
            styleTextView.setText(getResources().getString(R.string.__res_0x7f11b7c1, Integer.valueOf(Math.abs(i))));
            return;
        }
        StyleTextView styleTextView4 = this.i;
        if (styleTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceDelayTipView");
        } else {
            styleTextView = styleTextView4;
        }
        styleTextView.setText(getResources().getString(R.string.__res_0x7f11b7c6));
    }

    /* JADX WARN: Type inference failed for: r0v66, types: [X.0Ru7] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        float fFloatValue;
        float fFloatValue2;
        int delayByUser;
        int delayByUser2;
        KtvAudioParam subTrack;
        KtvAudioParam voiceTrack;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id._0uu_res_0x7f0aaebd);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.c = viewRequireViewById;
        ViewGroup viewGroup = null;
        viewRequireViewById.setImportantForAccessibility(2);
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS54S0100000_17(this, 67));
        View viewRequireViewById2 = requireViewById(R.id._0uj_res_0x7f0aaeb2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById2, new View.OnClickListener() { // from class: X.04ic
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1216304ic.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1216304ic viewOnClickListenerC1216304ic, View view2) {
                String simpleName;
                viewOnClickListenerC1216304ic.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1216304ic.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.kt.edi.tuning.ui.KtvTuningPanelScene$initView$2", "com_ss_android_ugc_aweme_tools_ktv_edit_tuning_ui_KtvTuningPanelScene$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewRequireViewById3 = requireViewById(R.id._0uy_res_0x7f0aaec1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        StyleSeekBar styleSeekBar = (StyleSeekBar) viewRequireViewById3;
        this.d = styleSeekBar;
        if (styleSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceVolumeBar");
            styleSeekBar = null;
        }
        styleSeekBar.setShowText(false);
        TuningData tuningDataLJFF = LLJJIJIIJIL().c.LJFF();
        if (tuningDataLJFF != null && (voiceTrack = tuningDataLJFF.getVoiceTrack()) != null) {
            fFloatValue = voiceTrack.getVolume();
        } else {
            fFloatValue = ((Number) KtvDefaultVolumeVoicePosition.LIZ.getValue()).floatValue();
        }
        float f = 100;
        int i = (int) ((fFloatValue / 2.0f) * f);
        if (i < 0 || i >= 101) {
            i = 75;
        }
        StyleSeekBar styleSeekBar2 = this.d;
        if (styleSeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceVolumeBar");
            styleSeekBar2 = null;
        }
        styleSeekBar2.setProgress(i);
        StyleSeekBar styleSeekBar3 = this.d;
        if (styleSeekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceVolumeBar");
            styleSeekBar3 = null;
        }
        styleSeekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0S26
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                int progress;
                InterfaceC714740Ru1 interfaceC714740Ru1 = this.a.a;
                if (seekBar != null) {
                    progress = seekBar.getProgress();
                } else {
                    progress = 0;
                }
                interfaceC714740Ru1.LJIIJJI(progress, "voice");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                this.a.LLJJJ();
                this.a.LLJJIJIIJIL().il1((i2 / 100.0f) * 2.0f);
            }
        });
        View viewRequireViewById4 = requireViewById(R.id._0ux_res_0x7f0aaec0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        StyleSeekBar styleSeekBar4 = (StyleSeekBar) viewRequireViewById4;
        this.e = styleSeekBar4;
        if (styleSeekBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgmVolumeBar");
            styleSeekBar4 = null;
        }
        styleSeekBar4.setShowText(false);
        TuningData tuningDataLJFF2 = LLJJIJIIJIL().c.LJFF();
        if (tuningDataLJFF2 != null && (subTrack = tuningDataLJFF2.getSubTrack()) != null) {
            fFloatValue2 = subTrack.getVolume();
        } else {
            fFloatValue2 = ((Number) KtvDefaultVolumeBgmPosition.LIZ.getValue()).floatValue();
        }
        int i2 = (int) ((fFloatValue2 / 2.0f) * f);
        if (i2 < 0 || i2 >= 101) {
            i2 = 50;
        }
        StyleSeekBar styleSeekBar5 = this.e;
        if (styleSeekBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgmVolumeBar");
            styleSeekBar5 = null;
        }
        styleSeekBar5.setProgress(i2);
        StyleSeekBar styleSeekBar6 = this.e;
        if (styleSeekBar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgmVolumeBar");
            styleSeekBar6 = null;
        }
        styleSeekBar6.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0S25
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                int progress;
                InterfaceC714740Ru1 interfaceC714740Ru1 = this.a.a;
                if (seekBar != null) {
                    progress = seekBar.getProgress();
                } else {
                    progress = 0;
                }
                interfaceC714740Ru1.LJIIJJI(progress, "background");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                this.a.LLJJJ();
                this.a.LLJJIJIIJIL().fl1((i3 / 100.0f) * 2.0f);
            }
        });
        View viewRequireViewById5 = requireViewById(R.id._4yf_res_0x7f0ac882);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        AudioTrackDelayCursorView audioTrackDelayCursorView = (AudioTrackDelayCursorView) viewRequireViewById5;
        this.h = audioTrackDelayCursorView;
        if (audioTrackDelayCursorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceAudioTrackDelayCursor");
            audioTrackDelayCursorView = null;
        }
        TuningData tuningDataLJFF3 = this.a.LJFF();
        if (tuningDataLJFF3 != null) {
            delayByUser = tuningDataLJFF3.getDelayByUser();
        } else {
            delayByUser = 0;
        }
        audioTrackDelayCursorView.f13608m = delayByUser;
        AudioTrackDelayCursorView audioTrackDelayCursorView2 = this.h;
        if (audioTrackDelayCursorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceAudioTrackDelayCursor");
            audioTrackDelayCursorView2 = null;
        }
        audioTrackDelayCursorView2.setCallback(new InterfaceC618630O8c() { // from class: X.0Rwi
            @Override // X.InterfaceC618630O8c
            public final void LIZIZ(int i3) {
                this.LIZ.LLJJL(i3);
            }

            @Override // X.InterfaceC618630O8c
            public final void LIZ(int i3) {
                this.LIZ.LLJJIJIIJIL().f.onNext(Integer.valueOf(i3));
                this.LIZ.a.LJIIJJI(i3, "volume_balance");
            }
        });
        View viewRequireViewById6 = requireViewById(R.id._4ye_res_0x7f0ac881);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById6, new ACListenerS51S0100000_14(this, 46));
        View viewRequireViewById7 = requireViewById(R.id._4yg_res_0x7f0ac883);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById7, new ACListenerS51S0100000_14(this, 47));
        View viewRequireViewById8 = requireViewById(R.id._4yi_res_0x7f0ac885);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        StyleTextView styleTextView = (StyleTextView) viewRequireViewById8;
        this.i = styleTextView;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceDelayTipView");
            styleTextView = null;
        }
        styleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061bec));
        TuningData tuningDataLJFF4 = this.a.LJFF();
        if (tuningDataLJFF4 != null) {
            delayByUser2 = tuningDataLJFF4.getDelayByUser();
        } else {
            delayByUser2 = 0;
        }
        LLJJL(delayByUser2);
        View viewRequireViewById9 = requireViewById(R.id._3zd_res_0x7f0ac25d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        StyleTextView styleTextView2 = (StyleTextView) viewRequireViewById9;
        this.f = styleTextView2;
        if (styleTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useRecommendVolumeBtn");
            styleTextView2 = null;
        }
        styleTextView2.setText(StyleRecommendTextManager.LIZ(7));
        StyleTextView styleTextView3 = this.f;
        if (styleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useRecommendVolumeBtn");
            styleTextView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView3, new ACListenerS54S0100000_17(this, 68));
        View viewRequireViewById10 = requireViewById(R.id.ak3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.g = (StyleTextView) viewRequireViewById10;
        TuningData tuningDataLJFF5 = LLJJIJIIJIL().c.LJFF();
        if (tuningDataLJFF5 != null && !tuningDataLJFF5.getUseRecommendVolume()) {
            LLJJJ();
        } else {
            LLJJJIL();
        }
        View viewRequireViewById11 = requireViewById(R.id.v6__res_0x7f0a910b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById11;
        this.j = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reverberationRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.k = new C0SA1(new InterfaceC714820Ru9() { // from class: X.0Ru7
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0S28] */
            @Override // X.InterfaceC714820Ru9
            public final void LIZ(C714780Ru5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Effect effect = data.LIZ;
                if (effect != null) {
                    final KtvTuningPanelScene ktvTuningPanelScene = this.LIZ;
                    KtvTuningViewModel ktvTuningViewModelLLJJIJIIJIL = ktvTuningPanelScene.LLJJIJIIJIL();
                    Effect effect2 = new Effect(effect);
                    ?? r2 = new InterfaceC714830RuA() { // from class: X.0S28
                        @Override // X.InterfaceC714830RuA
                        public final void onRefresh() {
                            C0SA1 c0sa1 = ktvTuningPanelScene.k;
                            if (c0sa1 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("reverberationAdapter");
                                c0sa1 = null;
                            }
                            c0sa1.notifyDataSetChanged();
                        }
                    };
                    ktvTuningViewModelLLJJIJIIJIL.getClass();
                    C714770Ru4 c714770Ru4 = ktvTuningViewModelLLJJIJIIJIL.n;
                    C714760Ru3 c714760Ru3 = new C714760Ru3(ktvTuningViewModelLLJJIJIIJIL, r2, effect2);
                    c714770Ru4.getClass();
                    c714770Ru4.LIZ.LJII(effect2, c714760Ru3);
                }
            }
        });
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reverberationRv");
            recyclerView2 = null;
        }
        C0SA1 c0sa1 = this.k;
        if (c0sa1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reverberationAdapter");
            c0sa1 = null;
        }
        recyclerView2.setAdapter(c0sa1);
        View viewRequireViewById12 = requireViewById(R.id.v6__res_0x7f0a910c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewRequireViewById12;
        this.l = viewGroup2;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reverberationContainer");
        } else {
            viewGroup = viewGroup2;
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS387S0000000_29.get$arr$(406)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS886S0100000_2(this, 409)));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, layoutParams);
        viewGroup.addView(c703340Rbd);
        this.f13609m = c703340Rbd;
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LLJJIJIIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui.KtvTuningPanelScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((KtvTuningState) obj).getReverberations();
            }
        }, null, new ALambdaS954S0100000_17(this, 90), 2, null);
        selectNonNullSubscribe(LLJJIJIIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui.KtvTuningPanelScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((KtvTuningState) obj).getFetchError();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 91));
        selectNonNullSubscribe(LLJJIJIIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui.KtvTuningPanelScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((KtvTuningState) obj).getOnLoad();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 92));
        LLJJIJIL();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e44, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        LLJJIJIIJIL().init();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
