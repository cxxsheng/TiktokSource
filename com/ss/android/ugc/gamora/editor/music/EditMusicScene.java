package com.ss.android.ugc.gamora.editor.music;

import X.AbstractC720850S9g;
import X.C0R1K;
import X.C0R66;
import X.C0S1H;
import X.C0S9Q;
import X.C0SGI;
import X.C0SHE;
import X.C0TRM;
import X.C1DU3;
import X.C1DUZ;
import X.C1DWL;
import X.C2259771DQe;
import X.C2268221DjV;
import X.C428370GkC;
import X.C432510Gqs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680400Qfj;
import X.C693630R2o;
import X.C701690RXo;
import X.C706050Rg0;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C720870S9i;
import X.C720890S9k;
import X.C720910S9m;
import X.C731250SfY;
import X.C800350VLa;
import X.InterfaceC2259871DQo;
import X.InterfaceC2260621DTl;
import X.InterfaceC2260781DUb;
import X.InterfaceC680210QfQ;
import X.InterfaceC711470Rok;
import X.InterfaceC711480Rol;
import X.InterfaceC716010Rw4;
import X.InterfaceC716520Rwt;
import X.InterfaceC716890RxU;
import X.InterfaceC719860S5l;
import X.InterfaceC720390S7m;
import X.InterfaceC720800S9b;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC736600SoB;
import Y.ACListenerS54S0100000_17;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.ChooseMusicFinishEvent;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerState;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS29S1110000_17;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.ALambdaS997S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public final class EditMusicScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final ObjectContainer a;
    public final C0SGI b;
    public final C680150QfK c;
    public final boolean d;
    public final C680160QfL e;
    public final Lazy f;
    public C720910S9m g;
    public final C680150QfK h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13854m;
    public Pair<Boolean, Boolean> n;
    public EditMusicViewModel o;
    public EditLyricStickerViewModel p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13855t;
    public final C680160QfL u;
    public final Lazy v;
    public final Lazy w;
    public AbstractC720850S9g x;
    public final Lazy y;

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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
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

    public final InterfaceC716520Rwt LLJJL() {
        return (InterfaceC716520Rwt) this.f13855t.getValue();
    }

    public final VideoPublishEditModel LLJLIL() {
        return (VideoPublishEditModel) this.c.getValue(this, z[0]);
    }

    public final InterfaceC720800S9b LLJLLIL() {
        return (InterfaceC720800S9b) this.f.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void LLJJIJIL() {
        if (LLJLLIL().LJFF() == null) {
            return;
        }
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL = LLJLLIL();
        LLJLIL();
        interfaceC720800S9bLLJLLIL.LJJJJ();
        interfaceC720800S9bLLJLLIL.LIZJ(LLJLIL().musicVolume);
        interfaceC720800S9bLLJLLIL.LIZIZ(LLJLIL().voiceVolume);
        LLJJJ();
    }

    public final boolean LLJJJIL() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0S1H c0s1h = (C0S1H) LLJJL().Ll().getValue();
        if (c0s1h != null) {
            C715310Ruw.LIZLLL("findOriginVolume", c0s1h, new ALambdaS901S0100000_17(objectRef, (Ref.ObjectRef<String[]>) 832));
        }
        if (objectRef.element != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        C0S9Q c0s9q = (C0S9Q) this.e.getValue(this, z[1]);
        if (c0s9q != null) {
            c0s9q.wX0((C720870S9i) this.y.getValue());
        }
        LLJLLIL().onDestroy();
        C428370GkC.LIZJ(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditMusicScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditMusicScene.class, "musicStreamApi", "getMusicStreamApi()Lcom/ss/android/ugc/gamora/editor/IEditMusicStreamApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditMusicScene.class, "staticImageVideoOptMusicLoader", "getStaticImageVideoOptMusicLoader()Lcom/ss/android/ugc/gamora/editor/toolbar/StaticImageVideoAutoMusicLoader;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditMusicScene.class, "editAudioEffectApi", "getEditAudioEffectApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/audioeffect/EditAudioEffectApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EditMusicScene.class, "editSubtitleApi", "getEditSubtitleApi()Lcom/ss/android/ugc/gamora/editor/subtitle/EditSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LLJJJ() {
        boolean z2 = false;
        if (LLJLIL().enableMusic() && !LLJJJIL()) {
            LLJLLIL().LJJ(true);
            LLJLLIL().LJIILLIIL(false);
            if (!LLJLIL().getEditMusicModel().getUseMusicBeforeEdit() && !VideoPublishEditModelExt.LJJIIZI(LLJLIL()) && LLJLIL().getSmartVideoType() != 3 && !LLJLIL().isOriginTextMode() && !LLJLIL().isFastShoot() && !LLJLIL().isShootModeCombine() && !LLJLIL().hasRetake()) {
                LLJLLIL().LJJIJLIJ(true);
                return;
            }
            InterfaceC720800S9b interfaceC720800S9bLLJLLIL = LLJLLIL();
            if (LLJLIL().getMusicPath() != null) {
                z2 = true;
            }
            interfaceC720800S9bLLJLLIL.LJJIJLIJ(z2);
            return;
        }
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL2 = LLJLLIL();
        if (LLJLIL().getMusicPath() != null) {
            z2 = true;
        }
        interfaceC720800S9bLLJLLIL2.LJJIJLIJ(z2);
        if (LLJLIL().isFastImport()) {
            LLJLLIL().LJIILLIIL(true);
            this.l = true;
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = this.l;
        if (!LLJLIL().isCutSameVideoType() && !LLJLIL().isFastImport()) {
            C715310Ruw.LJ("", new ALambdaS542S0200000_17(booleanRef, this, 113));
        }
        LLJLLIL().LJIILLIIL(booleanRef.element);
    }

    public final void LLJLLL() {
        MusicBuzModel musicBuzModelLIZIZ;
        Intent intent;
        Intent intent2;
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL = LLJLLIL();
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        Serializable serializableExtra = null;
        if (aVMusic != null) {
            musicBuzModelLIZIZ = C1DWL.LIZIZ(aVMusic);
        } else {
            musicBuzModelLIZIZ = null;
        }
        interfaceC720800S9bLLJLLIL.LJJIIZI(musicBuzModelLIZIZ);
        if (LLJLIL().getEditMusicModel().getSingleSongMergedMusic() != null && LLJLIL().getEditMusicModel().getSingleSongMusic() != null) {
            InterfaceC720800S9b interfaceC720800S9bLLJLLIL2 = LLJLLIL();
            C2259771DQe c2259771DQe = MusicBuzModel.Companion;
            Music singleSongMusic = LLJLIL().getEditMusicModel().getSingleSongMusic();
            Intrinsics.checkNotNull(singleSongMusic);
            c2259771DQe.getClass();
            MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(singleSongMusic);
            Music singleSongMergedMusic = LLJLIL().getEditMusicModel().getSingleSongMergedMusic();
            Intrinsics.checkNotNull(singleSongMergedMusic);
            interfaceC720800S9bLLJLLIL2.LJIILIIL(new Pair<>(musicBuzModelLIZ, C2259771DQe.LIZ(singleSongMergedMusic)));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.hasExtra("extra_smart_video_background_music")) {
            Activity activity2 = getActivity();
            if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                serializableExtra = intent2.getSerializableExtra("extra_smart_video_background_music");
            }
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.AVMusic");
            arrayList.add(C1DWL.LIZIZ((AVMusic) serializableExtra));
        }
        StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) this.h.getValue(this, z[2]);
        AVMusic aVMusic2 = staticImageVideoAutoMusicLoader.LJFF;
        if ((aVMusic2 != null || (aVMusic2 = staticImageVideoAutoMusicLoader.LJ) != null) && aVMusic2.getMusicId() != null) {
            arrayList.add(C1DWL.LIZIZ(aVMusic2));
        }
        LLJLLIL().LJIJ(arrayList);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChooseMusicFinishWithUse(ChooseMusicFinishEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LLJLLIL().hide();
    }

    public final synchronized void LLJJIJIIJIL(AbstractC720850S9g state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.x = this.x.LIZ(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.0S9p] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C680400Qfj.LIZIZ(this, (ComponentActivity) activity, SceneExtensionsKt.LJ(this)).LIZ(EditMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.o = (EditMusicViewModel) jediViewModelLIZ;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C680400Qfj.LIZIZ(this, (ComponentActivity) activity2, SceneExtensionsKt.LJ(this)).LIZ(EditLyricStickerViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.p = (EditLyricStickerViewModel) jediViewModelLIZ2;
        ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 993);
        ALambdaS1003S0100000_16 aLambdaS1003S0100000_16 = new ALambdaS1003S0100000_16(this, 16);
        VideoPublishEditModel videoPublishEditModelLLJLIL = LLJLIL();
        if (videoPublishEditModelLLJLIL.isMvThemeVideoType()) {
            LLJLLIL().LJIIJJI(videoPublishEditModelLLJLIL.mvCreateVideoData.musicIds);
        }
        LLJLLIL().LJJI(((Boolean) aLambdaS848S0100000_17.invoke()).booleanValue());
        LLJLLIL().LJIJJ(new ALambdaS997S0100000_9(aLambdaS1003S0100000_16, (Function3<? super String, ? super Boolean, ? super String, Unit>) 18));
        LLJLLIL().LJJIIJZLJL(new ALambdaS541S0200000_16(videoPublishEditModelLLJLIL, this, 123));
        EditMusicViewModel editMusicViewModel = null;
        if (this.b.LIZJ) {
            EditMusicViewModel editMusicViewModel2 = this.o;
            if (editMusicViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                editMusicViewModel2 = null;
            }
            selectNonNullSubscribe(editMusicViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((EditMusicState) obj).getEnableCutMusic();
                }
            }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 115));
        }
        EditMusicViewModel editMusicViewModel3 = this.o;
        if (editMusicViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel3 = null;
        }
        selectNonNullSubscribe(editMusicViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getCleanSelectedMusic();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 116));
        EditMusicViewModel editMusicViewModel4 = this.o;
        if (editMusicViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel4 = null;
        }
        selectNonNullSubscribe(editMusicViewModel4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getClickChangeVolume();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 117));
        EditLyricStickerViewModel editLyricStickerViewModel = this.p;
        if (editLyricStickerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editLyricStickerViewModel");
            editLyricStickerViewModel = null;
        }
        selectNonNullSubscribe(editLyricStickerViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getCleanLyricSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 118));
        EditMusicViewModel editMusicViewModel5 = this.o;
        if (editMusicViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel5 = null;
        }
        selectNonNullSubscribe(editMusicViewModel5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getHideLyricIcon();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 112));
        LLJLIL().getMusicPath();
        EditMusicViewModel editMusicViewModel6 = this.o;
        if (editMusicViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel6 = null;
        }
        selectNonNullSubscribe(editMusicViewModel6, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getEnableChangeVoice();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 95));
        EditMusicViewModel editMusicViewModel7 = this.o;
        if (editMusicViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel7 = null;
        }
        selectNonNullSubscribe(editMusicViewModel7, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).isAdvancedEditDraft();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 113));
        EditMusicViewModel editMusicViewModel8 = this.o;
        if (editMusicViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel8 = null;
        }
        selectNonNullSubscribe(editMusicViewModel8, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getApplyWholeMusic();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 96));
        LLJLLIL().LJJIJ(new C1DU3() { // from class: X.0S9d
            @Override // X.C1DU3
            public final void LLILLJJLI(String tabName) {
                Intrinsics.checkNotNullParameter(tabName, "tabName");
            }

            @Override // X.C1DU3
            public final void LLII(MusicBuzModel musicBuzModel, int i, int i2, String tabName) {
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                EditMusicViewModel editMusicViewModel9 = this.a.o;
                if (editMusicViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                    editMusicViewModel9 = null;
                }
                editMusicViewModel9.getClass();
                editMusicViewModel9.setState(AFLambdaS413S0000000_53.get$arr$(352));
                this.a.LLJLIL().getEditMusicModel().setMMusicShowRank(i + 1);
                this.a.LLJLIL().getEditMusicModel().setMMusicRecType(i2);
            }
        });
        LLJLLIL().LJJIZ(new C706050Rg0() { // from class: X.0Rzf
            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZIZ() {
                boolean z2;
                MusicPanelContentView musicPanelContentViewLJJJ;
                EditMusicScene editMusicScene = this.LIZ;
                InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) editMusicScene.q.getValue();
                if (interfaceC730710Seg != null && interfaceC730710Seg.Ua()) {
                    z2 = true;
                } else {
                    z2 = this.LIZ.k;
                }
                editMusicScene.k = z2;
                EditMusicScene editMusicScene2 = this.LIZ;
                if (!editMusicScene2.k && (musicPanelContentViewLJJJ = editMusicScene2.LLJLLIL().LJJJ()) != null) {
                    musicPanelContentViewLJJJ.LJIIJ();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    r6 = this;
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r1 = r6.LIZ
                    boolean r0 = r1.i
                    r4 = 0
                    if (r0 == 0) goto L15
                    r1.i = r4
                    kotlin.Lazy r0 = r1.s
                    java.lang.Object r0 = r0.getValue()
                    X.0S7m r0 = (X.InterfaceC720390S7m) r0
                    r0.O2(r4, r4)
                    return
                L15:
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r1.LLJLIL()
                    boolean r0 = r0.isImageEditMode()
                    r5 = 1
                    if (r0 != 0) goto L69
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r3 = r6.LIZ
                    boolean r0 = r3.d
                    if (r0 == 0) goto L69
                    X.0QfL r2 = r3.u
                    kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.gamora.editor.music.EditMusicScene.z
                    r0 = 4
                    r0 = r1[r0]
                    java.lang.Object r0 = r2.getValue(r3, r0)
                    X.0Rol r0 = (X.InterfaceC711480Rol) r0
                    if (r0 == 0) goto L69
                    boolean r0 = r0.isShowing()
                    if (r0 != r5) goto L69
                L3b:
                    X.0RXo r0 = X.C701690RXo.LJ()
                    com.ss.android.ugc.aweme.shortvideo.AVMusic r1 = r0.LIZ
                    if (r1 == 0) goto L60
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r3 = r6.LIZ
                    com.ss.android.ugc.aweme.music.service.IMusicServiceV2 r0 = com.ss.android.ugc.aweme.music.MusicServiceV2Impl.LIZJ()
                    com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager r2 = r0.LJIJJ()
                    com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r1 = X.C1DWL.LIZIZ(r1)
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.LLJLIL()
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r0.getEditMusicModel()
                    java.lang.String r0 = r0.getSelectedFrom()
                    r2.LIZLLL(r0, r1)
                L60:
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r1 = r6.LIZ
                    boolean r0 = r1.j
                    if (r0 == 0) goto L73
                    r1.j = r4
                    return
                L69:
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r6.LIZ
                    X.0Rwt r0 = r0.LLJJL()
                    r0.tc(r5, r4, r5)
                    goto L3b
                L73:
                    X.0Tsv r0 = X.C2268221DjV.LIZ()
                    X.0S2O r3 = r0.getPublishService()
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r6.LIZ
                    android.app.Activity r2 = r0.getActivity()
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r6.LIZ
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r0.LLJLIL()
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r6.LIZ
                    X.0Rwt r0 = r0.LLJJL()
                    androidx.lifecycle.MutableLiveData r0 = r0.Ll()
                    java.lang.Object r0 = r0.getValue()
                    r3.LJIILIIL(r2, r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C718240Rzf.LIZ():void");
            }
        });
        LLJLLIL().LJJJI(new InterfaceC2260621DTl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene$setupListeners$3
            @Override // X.InterfaceC2260621DTl
            public final void LJJIL(MusicBuzModel musicBuzModel) {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LLJJIJIL() {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LLL() {
            }

            @Override // X.InterfaceC2260621DTl
            public final boolean Ti() {
                return false;
            }

            @Override // X.InterfaceC2260621DTl
            public final void j() {
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJLILLLLZI() {
                this.a.LLJJIJIL();
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJJIZ() {
                if (this.a.LLJLIL().getAdvanceEditorModel().isAdvancedEditDraft()) {
                    AdvancedEditMobHelperKt.LJJJJL(C2268221DjV.LIZ().LJJIIJ().LJJJI(this.a.LLJLIL(), null), MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "click_banner_dustbin"), TuplesKt.to("enter_from", "video_edit_page")));
                    Activity activityRequireActivity = this.a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                    C800350VLa c800350VLa = new C800350VLa(activityRequireActivity);
                    c800350VLa.LIZJ = c800350VLa.LIZ.getString(R.string.__res_0x7f11035a);
                    c800350VLa.LIZIZ(R.string.__res_0x7f110355, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.requireActivity(), R.color.__res_0x7f0601e7)), null, new ACListenerS54S0100000_17(this.a, 71));
                    c800350VLa.LJ(R.string.__res_0x7f1120b4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DmtBottomDialog(c800350VLa));
                }
            }

            @Override // X.InterfaceC2260621DTl
            public final void g0(boolean z2) {
                this.a.LLJLIL().getEditMusicModel().setVoiceVolumeDisable(z2);
                C0S1H c0s1h = (C0S1H) this.a.LLJJL().Ll().getValue();
                if (c0s1h != null) {
                    C715310Ruw.LIZLLL("setOriginVoiceMute", c0s1h, new ALambdaS87S0110000_17(this.a, z2, 28));
                }
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJIILIIL(MusicEditMobParams musicEditMobParams) {
                int duration;
                InterfaceC730710Seg interfaceC730710Seg;
                Intrinsics.checkNotNullParameter(musicEditMobParams, "musicEditMobParams");
                EditMusicScene editMusicScene = this.a;
                boolean z2 = true;
                editMusicScene.j = true;
                editMusicScene.LLJJL().Z31().setValue(C715290Ruu.LIZJ());
                if (this.a.LLJLIL().isImageEditMode()) {
                    duration = 60000;
                } else {
                    C0S1H c0s1h = (C0S1H) this.a.LLJJL().Ll().getValue();
                    if (c0s1h != null) {
                        duration = c0s1h.getDuration();
                    } else {
                        duration = 0;
                    }
                }
                EditMusicScene editMusicScene2 = this.a;
                InterfaceC716890RxU interfaceC716890RxU = editMusicScene2.b.LIZ;
                if (!editMusicScene2.LLJLIL().enableLyricSticker() || (interfaceC730710Seg = (InterfaceC730710Seg) this.a.q.getValue()) == null || !interfaceC730710Seg.Ua() || !this.a.k) {
                    z2 = false;
                }
                interfaceC716890RxU.e6(z2, duration, musicEditMobParams);
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJJJ(MusicBuzModel musicBuzModel) {
                if (VideoPublishEditModelExt.LJIIJJI(this.a.LLJLIL())) {
                    EditMusicScene editMusicScene = this.a;
                    editMusicScene.i = true;
                    EditMusicViewModel editMusicViewModel9 = editMusicScene.o;
                    if (editMusicViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                        editMusicViewModel9 = null;
                    }
                    editMusicViewModel9.getClass();
                    editMusicViewModel9.setState(AFLambdaS413S0000000_53.get$arr$(349));
                    editMusicViewModel9.a = false;
                    InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.a.q.getValue();
                    if (interfaceC730710Seg != null) {
                        interfaceC730710Seg.bp0(false);
                    }
                    VideoEditPageMobHelper.LJJIZ(this.a.LLJLIL(), Integer.valueOf(this.a.LLJLLIL().getRecommendType()), Integer.valueOf(VideoPublishEditModelExt.LIZIZ(VideoPublishEditModelExt.LJIJJLI(this.a.LLJJL()), this.a.LLJLIL())), "recommend_music");
                }
            }

            @Override // X.InterfaceC2260621DTl
            public final void LLLLZIL(boolean z2) {
                boolean zUa = false;
                if (z2 && this.a.LLJLIL().enableLyricSticker()) {
                    InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.a.q.getValue();
                    if (interfaceC730710Seg != null) {
                        zUa = interfaceC730710Seg.Ua();
                    }
                    if (zUa) {
                        MusicPanelContentView musicPanelContentViewLJJJ = this.a.LLJLLIL().LJJJ();
                        if (musicPanelContentViewLJJJ != null) {
                            musicPanelContentViewLJJJ.LJIJI(2);
                        }
                        this.a.k = true;
                        return;
                    }
                    MusicPanelContentView musicPanelContentViewLJJJ2 = this.a.LLJLLIL().LJJJ();
                    if (musicPanelContentViewLJJJ2 == null) {
                        return;
                    }
                    musicPanelContentViewLJJJ2.LJIJI(1);
                    return;
                }
                MusicPanelContentView musicPanelContentViewLJJJ3 = this.a.LLJLLIL().LJJJ();
                if (musicPanelContentViewLJJJ3 == null) {
                    return;
                }
                musicPanelContentViewLJJJ3.LJIJI(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
            @Override // X.InterfaceC2260621DTl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIL(int r13, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r14, java.lang.String r15) {
                /*
                    r12 = this;
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r12.a
                    X.0SGI r0 = r0.b
                    X.0RxU r4 = r0.LIZ
                    r3 = 0
                    if (r14 == 0) goto Lad
                    com.ss.android.ugc.aweme.shortvideo.AVMusic r6 = X.C1DWL.LIZ(r14)
                    X.0KkS r2 = X.C530450KkS.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onMusicChoose : chosen music info "
                    r1.append(r0)
                    boolean r0 = r6.isCommerceMusic()
                    r1.append(r0)
                    java.lang.String r0 = "  "
                    r1.append(r0)
                    java.lang.String r0 = r6.getName()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C1G59.LIZJ(r2, r0)
                L32:
                    r8 = 0
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r2 = r12.a
                    if (r14 == 0) goto Lab
                    com.ss.android.ugc.aweme.shortvideo.AVMusic r1 = X.C1DWL.LIZ(r14)
                L3b:
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r12.a
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.LLJLIL()
                    int r0 = r0.getVideoLength()
                    r2.getClass()
                    r11 = 1
                    if (r1 != 0) goto L92
                    r9 = 0
                L4c:
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r12.a
                    boolean r10 = r0.f13854m
                    r5 = r15
                    r7 = r13
                    r4.j6(r5, r6, r7, r8, r9, r10, r11)
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r12.a
                    X.0S9b r0 = r0.LLJLLIL()
                    if (r14 != 0) goto L5e
                    r11 = 0
                L5e:
                    r0.LJJIJLIJ(r11)
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r12.a
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.LLJLIL()
                    com.ss.ugc.aweme.creative.AdvanceEditorModel r0 = r0.getAdvanceEditorModel()
                    boolean r0 = r0.isAdvancedEditDraft()
                    if (r0 == 0) goto L91
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r0 = r12.a
                    X.0Rwt r0 = r0.LLJJL()
                    androidx.lifecycle.MutableLiveData r0 = r0.Ll()
                    java.lang.Object r3 = r0.getValue()
                    X.0S1H r3 = (X.C0S1H) r3
                    if (r3 == 0) goto L91
                    com.ss.android.ugc.gamora.editor.music.EditMusicScene r2 = r12.a
                    kotlin.jvm.internal.ALambdaS901S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS901S0100000_17
                    r0 = 833(0x341, float:1.167E-42)
                    r1.<init>(r2, r0)
                    java.lang.String r0 = "advancedActivityResult"
                    X.C715310Ruw.LIZLLL(r0, r3, r1)
                L91:
                    return
                L92:
                    boolean r0 = X.C0S9V.LIZJ(r0, r1)
                    if (r0 == 0) goto La9
                    com.ss.android.ugc.gamora.editor.music.EditMusicViewModel r0 = r2.o
                    if (r0 != 0) goto La7
                    java.lang.String r0 = "musicViewModel"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                La1:
                    boolean r0 = r3.c
                    if (r0 != 0) goto La9
                    r9 = 1
                    goto L4c
                La7:
                    r3 = r0
                    goto La1
                La9:
                    r9 = 0
                    goto L4c
                Lab:
                    r1 = r3
                    goto L3b
                Lad:
                    r6 = r3
                    goto L32
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.music.EditMusicScene$setupListeners$3.LJIIL(int, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, java.lang.String):void");
            }

            @Override // X.InterfaceC2260621DTl
            public final void LJIJJ(MusicBuzModel musicBuzModel, String categoryName, boolean z2, boolean z3, boolean z4) {
                EditRootScene editRootScene;
                InterfaceC716890RxU interfaceC716890RxULLLLIILLL;
                EditRootScene editRootScene2;
                InterfaceC716890RxU interfaceC716890RxULLLLIILLL2;
                Intrinsics.checkNotNullParameter(categoryName, "categoryName");
                AVMusic aVMusicLIZ = null;
                if (z2) {
                    if (this.a.LLJLIL().isTimeEffectApply()) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112a85, this.a.getActivity());
                        MusicPanelContentView musicPanelContentViewLJJJ = this.a.LLJLLIL().LJJJ();
                        if (musicPanelContentViewLJJJ != null) {
                            musicPanelContentViewLJJJ.LJIIJ();
                            return;
                        }
                        return;
                    }
                    Scene parentScene = this.a.getParentScene();
                    if ((parentScene instanceof EditRootScene) && (editRootScene2 = (EditRootScene) parentScene) != null && (interfaceC716890RxULLLLIILLL2 = editRootScene2.LLLLIILLL()) != null) {
                        if (musicBuzModel != null) {
                            aVMusicLIZ = C1DWL.LIZ(musicBuzModel);
                        }
                        interfaceC716890RxULLLLIILLL2.c6(aVMusicLIZ, false, z4, new ALambdaS29S1110000_17(z3, categoryName, this.a, 3));
                    }
                    this.a.k = true;
                    return;
                }
                if (z3) {
                    VideoEditPageMobHelper.LJJJJI(false, categoryName, this.a.b.LIZ.b6(), this.a.LLJLIL());
                    this.a.k = false;
                }
                Scene parentScene2 = this.a.getParentScene();
                if ((parentScene2 instanceof EditRootScene) && (editRootScene = (EditRootScene) parentScene2) != null && (interfaceC716890RxULLLLIILLL = editRootScene.LLLLIILLL()) != null) {
                    interfaceC716890RxULLLLIILLL.g6();
                }
            }
        });
        LLJLLIL().LJIIL(new InterfaceC2260781DUb() { // from class: X.0S9p
            @Override // X.InterfaceC2260781DUb
            public final void onPreShow() {
                this.LIZ.LLJLLL();
            }
        });
        LLJLLIL().LJJII(new C1DUZ() { // from class: X.0S9c
            @Override // X.C1DUZ
            public final void LIZ(String str, boolean z2) {
                String musicId;
                AVMusic aVMusic;
                EditMusicScene editMusicScene = this.LIZ;
                StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) editMusicScene.h.getValue(editMusicScene, EditMusicScene.z[2]);
                AVMusic aVMusic2 = staticImageVideoAutoMusicLoader.LJFF;
                if (aVMusic2 == null) {
                    aVMusic2 = staticImageVideoAutoMusicLoader.LJ;
                }
                if (str != null) {
                    String musicId2 = null;
                    if (aVMusic2 != null) {
                        musicId = aVMusic2.getMusicId();
                    } else {
                        musicId = null;
                    }
                    if (Intrinsics.areEqual(str, musicId)) {
                        aVMusic2.setCollected(z2);
                        return;
                    }
                    AVMusic aVMusic3 = C701690RXo.LJ().LIZ;
                    if (aVMusic3 != null) {
                        musicId2 = aVMusic3.getMusicId();
                    }
                    if (!Intrinsics.areEqual(str, musicId2) || (aVMusic = C701690RXo.LJ().LIZ) == null) {
                        return;
                    }
                    aVMusic.setCollected(z2);
                }
            }
        });
        LLJLLIL().LJII(new ALambdaS848S0100000_17(this, 995));
        if (LLJLIL().getSmartVideoType() == 3) {
            this.l = false;
        }
        EditMusicViewModel editMusicViewModel9 = this.o;
        if (editMusicViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
        } else {
            editMusicViewModel = editMusicViewModel9;
        }
        selectNonNullSubscribe(editMusicViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene.onActivityCreated.18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getMusicEditMobParams();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 114));
        C428370GkC.LIZIZ(this);
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.q.getValue();
        if (interfaceC730710Seg != null && (liveDataCe = interfaceC730710Seg.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJI(new InterfaceC736600SoB() { // from class: X.0S9f
                @Override // X.InterfaceC736600SoB
                public final void LJLLLLLL() {
                }

                @Override // X.InterfaceC736600SoB
                public final void LLLLLJIL(BaseSticker baseSticker, String str) {
                    C721720SCp.LIZIZ(baseSticker, str);
                }

                @Override // X.InterfaceC736600SoB
                public final void LLJLIL(BaseSticker sticker, String packUuid) {
                    MusicPanelContentView musicPanelContentViewLJJJ;
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                    if (sticker.LJJLI() == 3 && (musicPanelContentViewLJJJ = this.a.LLJLLIL().LJJJ()) != null) {
                        musicPanelContentViewLJJJ.LJIJI(2);
                    }
                }

                @Override // X.InterfaceC736600SoB
                public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
                    MusicPanelContentView musicPanelContentViewLJJJ;
                    Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                    if (baseSticker != null && baseSticker.LJJLI() == 3 && (musicPanelContentViewLJJJ = this.a.LLJLLIL().LJJJ()) != null) {
                        musicPanelContentViewLJJJ.LJIJI(1);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public EditMusicScene(ObjectContainer diContainer, C0SGI musicSelectionConfig) {
        boolean z2;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(musicSelectionConfig, "musicSelectionConfig");
        this.a = diContainer;
        this.b = musicSelectionConfig;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        if ((VideoPublishEditModelExt.LJIILIIL(LLJLIL()) || LLJLIL().hasCanvasSupportSubtitleEntrance() || LLJLIL().canvasSupportSubtitle()) && !VideoPublishEditModelExt.LJJIIZI(LLJLIL()) && !LLJLIL().isOriginTextMode()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d = z2;
        this.e = C680170QfM.LIZIZ(diContainer, C0S9Q.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 992));
        this.h = C680170QfM.LIZ(diContainer, StaticImageVideoAutoMusicLoader.class);
        this.l = true;
        this.n = new Pair<>(Boolean.FALSE, Boolean.TRUE);
        this.q = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 990));
        this.s = GamoraAlsExtKt.LIZ(this, InterfaceC720390S7m.class);
        this.f13855t = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC716010Rw4.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC711480Rol.class);
        this.v = GamoraAlsExtKt.LIZ(this, InterfaceC711470Rok.class);
        this.w = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        this.x = C720890S9k.LIZIZ;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 991));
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc7, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL = LLJLLIL();
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        LifecycleOwner lifecycleOwnerLJIIIZ = C0R66.LJIIIZ(this, (ComponentActivity) activity2);
        InterfaceC2259871DQo interfaceC2259871DQo = new InterfaceC2259871DQo() { // from class: X.0S9e
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0GR3, X.0S9m] */
            @Override // X.InterfaceC2259871DQo
            public final void LIZ(final InterfaceC706080Rg3 listener) {
                C0GX3 c0gx3;
                Intrinsics.checkNotNullParameter(listener, "listener");
                EditMusicScene editMusicScene = this.LIZ;
                ?? r2 = new C0GR3() { // from class: X.0S9m
                    @Override // X.C0GR3
                    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                        return listener.LIZ(i);
                    }
                };
                editMusicScene.g = r2;
                ComponentCallbacks2 activity3 = editMusicScene.getActivity();
                if ((activity3 instanceof C0GX3) && (c0gx3 = (C0GX3) activity3) != 0) {
                    c0gx3.LJJLIL(r2);
                }
            }

            @Override // X.InterfaceC2259871DQo
            public final void LIZIZ(InterfaceC706080Rg3 listener) {
                C0GX3 c0gx3;
                Intrinsics.checkNotNullParameter(listener, "listener");
                EditMusicScene editMusicScene = this.LIZ;
                C720910S9m c720910S9m = editMusicScene.g;
                if (c720910S9m != null) {
                    ComponentCallbacks2 activity3 = editMusicScene.getActivity();
                    if ((activity3 instanceof C0GX3) && (c0gx3 = (C0GX3) activity3) != null) {
                        c0gx3.LJJIJIIJIL(c720910S9m);
                    }
                }
            }
        };
        MusicEditMobParams.Builder builder = new MusicEditMobParams.Builder();
        String source = VideoEditPageMobHelper.LJII(LLJLIL());
        Intrinsics.checkNotNullParameter(source, "source");
        builder.LIZIZ = source;
        builder.LIZIZ(VideoEditPageMobHelper.LJIIIIZZ(LLJLIL()));
        String creationId = LLJLIL().getEditContextModel().getCreationId();
        String extra = "";
        if (creationId == null) {
            creationId = "";
        }
        builder.LIZ = creationId;
        String shootWay = LLJLIL().getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        builder.LIZJ = shootWay;
        builder.LJ = new ALambdaS847S0100000_16(this, 1145);
        String source2 = LLJLIL().getEditReportModel().getPhotoSource();
        Intrinsics.checkNotNullParameter(source2, "source");
        builder.LJII = source2;
        builder.LJIIIIZZ = new ALambdaS848S0100000_17(this, 994);
        if (C0TRM.LJIJI()) {
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("material_info", LLJLIL().getEditReportModel().getMaterialInfo());
                jsonObject.addProperty("follow_item_id", LLJLIL().getEditReportModel().getFollowItemId());
                extra = FormatExtensionKtKt.toJSONString(jsonObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.mu.EditMusicScene", "getRecommendExtra", "java/lang/Exception", ProfileManager.VERSION);
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ToolsLogUtil.e(c432510Gqs, String.valueOf(Unit.INSTANCE));
            }
        }
        Intrinsics.checkNotNullParameter(extra, "extra");
        builder.LJIIL = extra;
        builder.LJIILJJIL = LLJLIL().getEditReportModel().getCoreTrackParams().get("from_clip_id");
        builder.LJIILL = LLJLIL().getEditReportModel().getCoreTrackParams().get("from_material_id");
        interfaceC720800S9bLLJLLIL.LJIIJ(appCompatActivity, frameLayout, lifecycleOwnerLJIIIZ, interfaceC2259871DQo, builder.LIZ());
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL2 = LLJLLIL();
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        interfaceC720800S9bLLJLLIL2.LJIJI(MusicRecommendControl.LIZ(LLJLIL().getVideoEditorType(), LLJLIL().getEditContextModel().isClassicMvMode()));
        String str = null;
        C731250SfY uploadFrameResult = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().getUploadFrameResult(new C0SHE(null, null, null, null, 255));
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL3 = LLJLLIL();
        if (uploadFrameResult != null) {
            str = uploadFrameResult.LIZ;
        }
        interfaceC720800S9bLLJLLIL3.LIZLLL(str);
        C0S9Q c0s9q = (C0S9Q) this.e.getValue(this, z[1]);
        if (c0s9q != null) {
            c0s9q.Yy((C720870S9i) this.y.getValue());
        }
        return frameLayout;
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
