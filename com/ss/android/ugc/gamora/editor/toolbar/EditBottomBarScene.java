package com.ss.android.ugc.gamora.editor.toolbar;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0R1K;
import X.C0RKJ;
import X.C0S91;
import X.C677770QbU;
import X.C680150QfK;
import X.C680170QfM;
import X.C680400Qfj;
import X.C693630R2o;
import X.C701690RXo;
import X.C721530SBw;
import X.C722230SEo;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import Y.AObjectS154S0100000_16;
import Y.AObjectS155S0100000_17;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.changemusic.MusicTimeStruct;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.setting.CallLocateOnEditNextStep;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS101S1000000_53;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class EditBottomBarScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final Lazy d;
    public RelativeLayout e;
    public View f;
    public DmtTextView g;
    public LinearLayout h;
    public final Map<Integer, View> i;
    public Map<Integer, View> j;
    public View k;
    public EditToolbarHelper l;

    /* renamed from: m, reason: collision with root package name */
    public EditMusicViewModel f13890m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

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

    public final EditToolbarViewModel LLJJIJIL() {
        return (EditToolbarViewModel) this.d.getValue();
    }

    public final VideoPublishEditModel LLJJJ() {
        return (VideoPublishEditModel) this.b.getValue(this, n[0]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        EditToolbarHelper editToolbarHelper = this.l;
        if (editToolbarHelper != null) {
            editToolbarHelper.LIZ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditBottomBarScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
    }

    public final void LLJJJIL() {
        if (!this.j.isEmpty() && !this.i.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.j);
            linkedHashMap.putAll(this.i);
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            new C722230SEo((FragmentActivity) activity, linkedHashMap, LLJJJ(), LLJJIJIL());
        }
    }

    public EditBottomBarScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditToolbarViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 43));
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    public final void LLJJIJIIJIL(boolean z) {
        int i;
        C677770QbU c677770QbU;
        if (z) {
            i = R.drawable.__res_0x7f08328b;
        } else {
            i = R.drawable.__res_0x7f08294a;
        }
        Object obj = ((LinkedHashMap) this.i).get(1);
        if ((obj instanceof C677770QbU) && (c677770QbU = (C677770QbU) obj) != null) {
            Drawable drawable = ContextCompat.getDrawable(requireActivity(), i);
            Intrinsics.checkNotNull(drawable);
            c677770QbU.setIcon(drawable);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C680400Qfj.LIZIZ(this, (ComponentActivity) activity, SceneExtensionsKt.LJ(this)).LIZ(EditMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.f13890m = (EditMusicViewModel) jediViewModelLIZ;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        boolean z;
        EditToolbarHelper editToolbarHelper;
        super.onActivityCreated(bundle);
        selectNonNullSubscribe(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditBottomBarScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getBottomBarItems();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 132));
        selectNonNullSubscribe(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditBottomBarScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getPromptTitleBarViewMap();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 133));
        if (!VideoPublishEditModelExt.LJJIIZI(LLJJJ())) {
            LiveData liveData = (LiveData) LLJJIJIL().r.getValue();
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData.observe((androidx.core.app.ComponentActivity) activity, new AObjectS155S0100000_17(this, 126));
        } else {
            LiveData liveData2 = (LiveData) LLJJIJIL().s.getValue();
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData2.observe((androidx.core.app.ComponentActivity) activity2, new AObjectS155S0100000_17(this, NitaOptAB.OPEN_ALL));
        }
        ((InterfaceC716520Rwt) this.c.getValue()).S().observe(this, new AObjectS154S0100000_16(this, 40));
        View view = (View) ((LinkedHashMap) this.i).get(9);
        if (view != null && (editToolbarHelper = this.l) != null) {
            editToolbarHelper.LIZIZ(this, (C677770QbU) view);
        }
        ArrayList arrayList = new ArrayList();
        if (VideoPublishEditModelExt.LJJIIZI(LLJJJ())) {
            z = false;
            arrayList.add(new C0S91(1, R.drawable.__res_0x7f08294a, R.string.__res_0x7f1160bd, false, 24));
        } else {
            arrayList.add(new C0S91(1, R.drawable.__res_0x7f08294a, R.string.__res_0x7f1160bd, false, 24));
            if (!LLJJJ().isImageEditMode()) {
                arrayList.add(new C0S91(2, R.drawable.__res_0x7f083312, R.string.__res_0x7f112a5d, false, 24));
            }
            arrayList.add(new C0S91(3, R.drawable.__res_0x7f0832b0, R.string.__res_0x7f11b8d3, false, 24));
            z = false;
            arrayList.add(new C0S91(4, R.drawable.__res_0x7f0832ae, R.string.__res_0x7f1185e8, false, 24));
        }
        EditToolbarViewModel editToolbarViewModelLLJJIJIL = LLJJIJIL();
        editToolbarViewModelLLJJIJIL.getClass();
        editToolbarViewModelLLJJIJIL.setState(new ALambdaS937S0100000_53(arrayList, (List<C0S91>) 169));
        if (!VideoPublishEditModelExt.LJJLIIIJ(LLJJJ())) {
            LLJJIJIL().hX(1, z);
        }
        VideoPublishEditModel videoPublishEditModelLLJJJ = LLJJJ();
        Intrinsics.checkNotNullParameter(videoPublishEditModelLLJJJ, "<this>");
        if (videoPublishEditModelLLJJJ.isStickPointMode()) {
            LLJJIJIL().il1(1, z);
        }
        EditToolbarViewModel editToolbarViewModelLLJJIJIL2 = LLJJIJIL();
        String string = requireActivity().getString(R.string.__res_0x7f117a89);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        editToolbarViewModelLLJJIJIL2.getClass();
        editToolbarViewModelLLJJIJIL2.setState(new ALambdaS101S1000000_53(string, 9));
        editToolbarViewModelLLJJIJIL2.b.setValue(string);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        EditNextBtnConfig nextBtnConfig;
        String text;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.n_g_res_0x7f0a5fac);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.e = (RelativeLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.b4z);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.h = (LinearLayout) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.r_v_res_0x7f0a786e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.f = viewRequireViewById3;
        EditUiConfigSessionReference editUiConfigSessionReference = LLJJJ().editUiConfig;
        View view2 = null;
        if (editUiConfigSessionReference != null && (nextBtnConfig = editUiConfigSessionReference.getNextBtnConfig()) != null && (text = nextBtnConfig.getText()) != null) {
            View view3 = this.f;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextStep");
                view3 = null;
            }
            if ((view3 instanceof TextView) && (textView = (TextView) view3) != null) {
                textView.setText(text);
            }
        }
        this.g = (DmtTextView) requireViewById(R.id.r_l_res_0x7f0a7864);
        if (VideoPublishEditModelExt.LJJIIZI(LLJJJ())) {
            View view4 = this.f;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextStep");
            } else {
                view2 = view4;
            }
            view2.setVisibility(8);
            DmtTextView dmtTextView = this.g;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.g;
            if (dmtTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditBottomBarScene$initNextStepView$2
                    {
                        super(600L);
                    }

                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View view5) {
                        Object objValueOf;
                        EditOriginalAudioStruct editOriginalAudioStruct;
                        CreativeMonitorExperiment.LJII("replace_music_confirm", new ALambdaS900S0100000_16(this.d, 1206));
                        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) this.d.c.getValue();
                        EditBottomBarScene editBottomBarScene = this.d;
                        editBottomBarScene.getClass();
                        MusicTimeStruct musicTimeStruct = new MusicTimeStruct(editBottomBarScene.LLJJJ().mMusicStart / 1000.0f, editBottomBarScene.LLJJJ().mMusicEnd / 1000.0f);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        AVMusic aVMusic = C701690RXo.LJ().LIZ;
                        if (aVMusic == null) {
                            objValueOf = "";
                        } else {
                            objValueOf = Long.valueOf(aVMusic.id);
                        }
                        sb.append(objValueOf);
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        float f = 100;
                        sb2.append((int) (editBottomBarScene.LLJJJ().musicVolume * f));
                        sb2.append('%');
                        String strRelease2 = StringBuilderCache.release(sb2);
                        boolean enableMusicLoop = editBottomBarScene.LLJJJ().getEditMusicModel().getEnableMusicLoop();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("");
                        sb3.append(editBottomBarScene.LLJJJ().getEditMusicModel().getMMusicRecType());
                        EditMusicStruct editMusicStruct = new EditMusicStruct(strRelease, strRelease2, enableMusicLoop ? 1 : 0, musicTimeStruct, StringBuilderCache.release(sb3), editBottomBarScene.LLJJJ().getEditMusicModel().getMMusicShowRank(), null, false);
                        String stringExtra = editBottomBarScene.requireActivity().getIntent().getStringExtra("key_change_ban_voice_vid");
                        if (stringExtra != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append((int) (editBottomBarScene.LLJJJ().voiceVolume * f));
                            sb4.append('%');
                            editOriginalAudioStruct = new EditOriginalAudioStruct(stringExtra, StringBuilderCache.release(sb4), Boolean.FALSE);
                        } else {
                            editOriginalAudioStruct = null;
                        }
                        interfaceC716300RwX.sE(new C721530SBw(editBottomBarScene.requireActivity().getIntent().getStringExtra("key_change_ban_music_aweme_id"), editBottomBarScene.requireActivity().getIntent().getStringExtra("key_change_ban_music_video_id"), editBottomBarScene.requireActivity().getIntent().getStringExtra("key_change_ban_music_aweme_cover"), editMusicStruct, editOriginalAudioStruct));
                    }
                });
                return;
            }
            return;
        }
        View view5 = this.f;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStep");
            view5 = null;
        }
        view5.setVisibility(0);
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(8);
        }
        View view6 = this.f;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStep");
            view6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TqU
            {
                super(600L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view7) {
                C1G59.LIZJ(C1776250wDM.LIZIZ, "VEVideoPublishEditActivity nextStep OnClick");
                if (CallLocateOnEditNextStep.isEnable()) {
                    CreativeSecurityMonitorUtils.LIZ(9, "try_refresh_location");
                    if (C3169014q.LIZ()) {
                        C2268221DjV.LIZ().getLocationService().tryRefreshLocation(C1GAI.LJFF(9));
                    }
                }
                this.d.LLJJJ().clickGoNextBtnTime = System.currentTimeMillis();
                CameraVBoost.LIZ();
                ((InterfaceC716520Rwt) this.d.c.getValue()).Uh1(true);
                ((InterfaceC716520Rwt) this.d.c.getValue()).bg();
            }
        });
        if (getActivity() == null) {
            return;
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.getResources().getDisplayMetrics().density > 1.5f) {
            return;
        }
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        if (C0RKJ.LIZ(activity2)) {
            View view7 = this.f;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextStep");
            } else {
                view2 = view7;
            }
            view2.setBackground(activity2.getResources().getDrawable(R.drawable.__res_0x7f080567));
            return;
        }
        View view8 = this.f;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStep");
        } else {
            view2 = view8;
        }
        view2.setBackground(activity2.getResources().getDrawable(R.drawable.__res_0x7f080566));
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.app.Activity r0 = r3.getActivity()
            r2 = 0
            if (r0 == 0) goto L42
            android.app.Activity r1 = r3.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r1 = r0.density
            r0 = 1069547520(0x3fc00000, float:1.5)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L42
            r0 = 2131570109(0x7f0d2dbd, float:1.8765863E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r4, r0, r5, r2)
        L34:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r3.k = r0
            if (r0 != 0) goto L41
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L41:
            return r0
        L42:
            r0 = 2131570108(0x7f0d2dbc, float:1.8765861E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r4, r0, r5, r2)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.EditBottomBarScene.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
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
