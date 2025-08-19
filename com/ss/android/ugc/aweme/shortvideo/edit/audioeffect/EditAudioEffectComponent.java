package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.C0GX3;
import X.C0S06;
import X.C0S07;
import X.C0S1H;
import X.C0S7E;
import X.C0S7F;
import X.C0SFF;
import X.C0SJ8;
import X.C0SJZ;
import X.C0SKB;
import X.C1473905j4;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C696830REw;
import X.C723400SJb;
import X.C723420SJd;
import X.C723430SJe;
import X.C723560SJr;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC718410Rzw;
import X.InterfaceC722240SEp;
import X.InterfaceC722280SEt;
import Y.AObjectS155S0100000_17;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionMobHelper;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditAudioEffectComponent extends UiComponent<EditAudioEffectViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f12412m;
    public final C680160QfL n;
    public final C680160QfL o;
    public String p;
    public final Lazy q;
    public final Function1<Lifecycle, EditAudioEffectViewModel> r;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditAudioEffectViewModel> x0() {
        return this.r;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        VEApiComponentProxy.a.Jb();
    }

    public final VideoPublishEditModel D0() {
        return (VideoPublishEditModel) this.f12412m.getValue(this, s[3]);
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        VEApiComponentProxy vEApiComponentProxy = VEApiComponentProxy.a;
        ((ArrayList) VEApiComponentProxy.b).clear();
        ((ArrayList) VEApiComponentProxy.c).clear();
        vEApiComponentProxy.LIZ(D0(), (InterfaceC716520Rwt) this.l.getValue(this, s[2]), new ALambdaS901S0100000_17(this, 133));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditAudioEffectComponent.class, "veVoiceEffectApiComponent", "getVeVoiceEffectApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/audioeffect/VEVoiceEffectApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditAudioEffectComponent.class, "vcOriginalAudioApiComponent", "getVcOriginalAudioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/audioeffect/vc/VCOriginalAudioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditAudioEffectComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditAudioEffectComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EditAudioEffectComponent.class, "vcRequestApiComponent", "getVcRequestApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/audioeffect/vc/VoiceConversionRequestApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EditAudioEffectComponent.class, "streamVCOriginalAudioApiComponent", "getStreamVCOriginalAudioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/audioeffect/streamvc/StreamVCOriginalAudioLogicComponentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        AudioEffectParam audioEffectParam;
        String voiceConversionAudioPath;
        super.onCreate();
        VEApiComponentProxy vEApiComponentProxy = VEApiComponentProxy.a;
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = s;
        vEApiComponentProxy.LIZJ((C0SJ8) c680150QfK.getValue(this, kPropertyArr[0]));
        if (C0S06.LIZ(D0())) {
            if (C0S07.LIZ(D0())) {
                C0SJ8 c0sj8 = (C0SJ8) this.o.getValue(this, kPropertyArr[5]);
                if (c0sj8 != null) {
                    vEApiComponentProxy.LIZJ(c0sj8);
                }
            } else {
                C0SJ8 c0sj82 = (C0SJ8) this.k.getValue(this, kPropertyArr[1]);
                if (c0sj82 != null) {
                    vEApiComponentProxy.LIZJ(c0sj82);
                }
                final VoiceConversionMobHelper voiceConversionMobHelper = new VoiceConversionMobHelper();
                InterfaceC722240SEp interfaceC722240SEp = (InterfaceC722240SEp) this.n.getValue(this, kPropertyArr[4]);
                if (interfaceC722240SEp != null) {
                    interfaceC722240SEp.Pu0(new InterfaceC722280SEt() { // from class: X.0SF4
                        @Override // X.InterfaceC722280SEt
                        public final void LIZ(C722290SEu<?> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            voiceConversionMobHelper.LIZ(result.LIZ, result.LIZIZ);
                        }
                    });
                }
            }
        }
        ((InterfaceC716520Rwt) this.l.getValue(this, kPropertyArr[2])).X41().observe(this, new AObjectS155S0100000_17(this, 12));
        if (D0().fromDraft() && (audioEffectParam = D0().veAudioEffectParam) != null && audioEffectParam.m970isVoiceConversion()) {
            AudioEffectParam audioEffectParam2 = D0().veAudioEffectParam;
            if (audioEffectParam2 != null) {
                voiceConversionAudioPath = audioEffectParam2.getVoiceConversionAudioPath();
            } else {
                voiceConversionAudioPath = null;
            }
            this.p = voiceConversionAudioPath;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Throwable {
        C0SJZ c0sjz;
        C723400SJb c723400SJb;
        C0SJZ c0sjz2;
        C723400SJb c723400SJb2;
        final EditAudioEffectScene editAudioEffectScene = (EditAudioEffectScene) this.q.getValue();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) editAudioEffectScene.getParentScene();
        if (abstractC2274651Dts != null) {
            abstractC2274651Dts.show(editAudioEffectScene);
        }
        editAudioEffectScene.l = (C0S1H) ((InterfaceC716520Rwt) editAudioEffectScene.D.getValue()).Ll().getValue();
        FrameLayout frameLayout = editAudioEffectScene.A;
        PagerAdapter adapter = null;
        FrameLayout frameLayout2 = null;
        PagerAdapter adapter2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        Activity activity = editAudioEffectScene.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FrameLayout frameLayout3 = editAudioEffectScene.A;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            frameLayout3 = null;
        }
        if (editAudioEffectScene.b == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d0327, frameLayout3, false);
            editAudioEffectScene.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._18k_res_0x7f0ab72f);
            }
            View view = editAudioEffectScene.b;
            if (view != null) {
                frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ofr);
            }
            editAudioEffectScene.k = new C723560SJr(frameLayout2);
            View view2 = editAudioEffectScene.b;
            Intrinsics.checkNotNull(view2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._40u_res_0x7f0ac8e1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0SJR
                {
                    super(LivePhotoEditExperiments.DEFAULT, 2);
                }

                @Override // X.AbstractViewOnClickListenerC1395280mIt
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    editAudioEffectScene.hide();
                    ((InterfaceC716520Rwt) editAudioEffectScene.D.getValue()).tc(true, false, true);
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setImportantForAccessibility(1);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext().getString(R.string.__res_0x7f110109));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View view3 = editAudioEffectScene.b;
            if (view3 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ibt);
                editAudioEffectScene.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    editAudioEffectScene.p = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.lkj);
                    View view4 = editAudioEffectScene.o;
                    if (view4 != null) {
                        editAudioEffectScene.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.y_1_res_0x7f0aa49e);
                        View view5 = editAudioEffectScene.b;
                        Intrinsics.checkNotNull(view5);
                        editAudioEffectScene.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4zx_res_0x7f0ac8bc);
                        View view6 = editAudioEffectScene.b;
                        if (view6 != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._4zw_res_0x7f0ac8bb);
                            editAudioEffectScene.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                editAudioEffectScene.g = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.i60);
                                View view7 = editAudioEffectScene.d;
                                if (view7 != null) {
                                    editAudioEffectScene.f = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.x_g_res_0x7f0a9eb0);
                                    View view8 = editAudioEffectScene.d;
                                    if (view8 != null) {
                                        editAudioEffectScene.e = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.c8e);
                                        View view9 = editAudioEffectScene.d;
                                        if (view9 != null) {
                                            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.c8a);
                                            editAudioEffectScene.v = dmtStatusView;
                                            if (dmtStatusView != null) {
                                                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(editAudioEffectScene.getActivity());
                                                builderCreateDefaultBuilder.setColorMode(1);
                                                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                                            }
                                            View view10 = editAudioEffectScene.d;
                                            if (view10 != null) {
                                                editAudioEffectScene.w = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.c8b);
                                                View view11 = editAudioEffectScene.d;
                                                if (view11 != null) {
                                                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.pv4);
                                                    editAudioEffectScene.x = textView;
                                                    if (textView != null) {
                                                        textView.setText("网络不佳，请点击重试");
                                                    }
                                                    TextView textView2 = editAudioEffectScene.x;
                                                    if (textView2 != null) {
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new DebounceOnClickListener() { // from class: X.0SJW
                                                            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                                                            public final void doClick(View view12) {
                                                                EditAudioEffectScene editAudioEffectScene2 = editAudioEffectScene;
                                                                editAudioEffectScene2.getClass();
                                                                Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
                                                                AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
                                                                C0SJV c0sjv = new C0SJV(editAudioEffectScene2);
                                                                audioEffectManagerLIZ.getClass();
                                                                AudioEffectManager.LIZIZ(c0sjv);
                                                                editAudioEffectScene.LLJJIJIIJIL();
                                                            }
                                                        });
                                                    }
                                                    View view12 = editAudioEffectScene.b;
                                                    Intrinsics.checkNotNull(view12);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id._4z4_res_0x7f0ac8c3);
                                                    View view13 = editAudioEffectScene.b;
                                                    Intrinsics.checkNotNull(view13);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id._4z5_res_0x7f0ac8c4);
                                                    View view14 = editAudioEffectScene.c;
                                                    if (view14 != null) {
                                                        view14.setVisibility(8);
                                                    }
                                                    editAudioEffectScene.initData();
                                                    View view15 = editAudioEffectScene.b;
                                                    Intrinsics.checkNotNull(view15);
                                                    View view16 = editAudioEffectScene.d;
                                                    if (view16 != null) {
                                                        long j = 0;
                                                        DefaultViewTransition defaultViewTransition = new DefaultViewTransition((ViewGroup) frameLayout3, view15, view16, j, j, (Interpolator) null, true, (Pair) (0 == true ? 1 : 0), 376);
                                                        editAudioEffectScene.h = defaultViewTransition;
                                                        Intrinsics.checkNotNull(defaultViewTransition);
                                                        defaultViewTransition.LJIIIZ = new C0SKB() { // from class: X.0SJt
                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZJ() {
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void onShowEnd() {
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZIZ() {
                                                                editAudioEffectScene.getClass();
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZ() {
                                                                editAudioEffectScene.getClass();
                                                                C723570SJs c723570SJs = editAudioEffectScene.i;
                                                                if (c723570SJs != null) {
                                                                    c723570SJs.LIZ();
                                                                }
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZLLL(float f, int i, int i2) {
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LJ(float f, int i, int i2) {
                                                            }
                                                        };
                                                    } else {
                                                        "Required value was null.".toString();
                                                        throw new IllegalArgumentException("Required value was null.");
                                                    }
                                                } else {
                                                    "Required value was null.".toString();
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                            } else {
                                                "Required value was null.".toString();
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                        } else {
                                            "Required value was null.".toString();
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                    } else {
                                        "Required value was null.".toString();
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                } else {
                                    "Required value was null.".toString();
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                            } else {
                                "Required value was null.".toString();
                                throw new IllegalArgumentException("Required value was null.");
                            }
                        } else {
                            "Required value was null.".toString();
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        } else {
            C723430SJe c723430SJe = editAudioEffectScene.j;
            if (c723430SJe != null) {
                Effect effectLLLLJI = c723430SJe.LLLLJI(c723430SJe.g);
                if (effectLLLLJI == null) {
                    ViewPager viewPager = editAudioEffectScene.e;
                    if (viewPager != null) {
                        adapter2 = viewPager.getAdapter();
                    }
                    C723420SJd c723420SJd = (C723420SJd) adapter2;
                    if (c723420SJd != null && (c0sjz2 = c723420SJd.j) != null && (c723400SJb2 = c0sjz2.k) != null) {
                        c723400SJb2.LLLLLJLJLL(-1);
                    }
                } else if (C0SFF.LIZ(effectLLLLJI) && editAudioEffectScene.LLJJL().veAudioEffectParam == null) {
                    ViewPager viewPager2 = editAudioEffectScene.e;
                    if (viewPager2 != null) {
                        adapter = viewPager2.getAdapter();
                    }
                    C723420SJd c723420SJd2 = (C723420SJd) adapter;
                    if (c723420SJd2 != null && (c0sjz = c723420SJd2.j) != null && (c723400SJb = c0sjz.k) != null) {
                        c723400SJb.LLLLLJLJLL(-1);
                    }
                }
            }
            editAudioEffectScene.initData();
            editAudioEffectScene.LLJJL();
        }
        View view17 = editAudioEffectScene.b;
        if (view17 != null) {
            view17.setVisibility(4);
        }
        C0GX3 c0gx3 = editAudioEffectScene.y;
        if (c0gx3 != null) {
            c0gx3.LJJLIL(editAudioEffectScene.z);
        }
        DefaultViewTransition defaultViewTransition2 = editAudioEffectScene.h;
        if (defaultViewTransition2 != null) {
            defaultViewTransition2.startTransition(new C696830REw() { // from class: X.0SJS
                @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZIZ() {
                    View view18 = editAudioEffectScene.b;
                    if (view18 != null) {
                        view18.setVisibility(0);
                    }
                    editAudioEffectScene.getClass();
                }
            });
        }
        C2268221DjV.LIZ().getPublishService().LJJ(editAudioEffectScene.l);
        VEApiComponentProxy.a.LIZIZ();
    }

    public EditAudioEffectComponent(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = C680170QfM.LIZ(diContainer, InterfaceC718410Rzw.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0S7F.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.f12412m = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC722240SEp.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0S7E.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 175));
        this.r = new ALambdaS901S0100000_17(this, 134);
    }
}
