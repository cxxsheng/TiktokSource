package com.ss.android.ugc.gamora.editor;

import X.AbstractC2274651Dts;
import X.AbstractC707590RiU;
import X.C05CX;
import X.C05WL;
import X.C0GR3;
import X.C0GU1;
import X.C0GX3;
import X.C0R1K;
import X.C0R7N;
import X.C0RDZ;
import X.C0RK6;
import X.C0RXB;
import X.C0S1H;
import X.C0S1Z;
import X.C0S3S;
import X.C0S5B;
import X.C0S5Y;
import X.C0S6X;
import X.C0S7L;
import X.C0S80;
import X.C0S81;
import X.C0S82;
import X.C0S83;
import X.C0S87;
import X.C0S88;
import X.C0S8A;
import X.C0S8D;
import X.C0S8E;
import X.C0S8G;
import X.C0S8H;
import X.C0S8M;
import X.C0S9C;
import X.C0SA7;
import X.C0SFV;
import X.C0TAY;
import X.C0TKI;
import X.C0TL4;
import X.C1097490eYa;
import X.C1112560ewt;
import X.C1112660ex3;
import X.C1377880lqp;
import X.C1774640wAl;
import X.C1776250wDM;
import X.C1DRD;
import X.C1FJO;
import X.C1G59;
import X.C2268221DjV;
import X.C2312821FYf;
import X.C2317371Fga;
import X.C2325508x8;
import X.C420420GTt;
import X.C427620Giz;
import X.C430240GnD;
import X.C432860GrR;
import X.C542920LAx;
import X.C693630R2o;
import X.C701690RXo;
import X.C701730RXs;
import X.C702490RaG;
import X.C708720RkJ;
import X.C709700Rlt;
import X.C709730Rlw;
import X.C713310Rri;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C715650RvU;
import X.C718540S0j;
import X.C720440S7r;
import X.C720470S7u;
import X.C720480S7v;
import X.C732490ShY;
import X.C751360TSp;
import X.C754890Tca;
import X.C756090TeW;
import X.C765450Ttc;
import X.C908020Zcz;
import X.InterfaceC1375510ln0;
import X.InterfaceC1378630ls2;
import X.InterfaceC497690JWy;
import X.InterfaceC678630Qcs;
import X.InterfaceC679930Qey;
import X.InterfaceC709100Rkv;
import X.InterfaceC709170Rl2;
import X.InterfaceC711470Rok;
import X.InterfaceC711480Rol;
import X.InterfaceC715670RvW;
import X.InterfaceC716050Rw8;
import X.InterfaceC716300RwX;
import X.InterfaceC716750RxG;
import X.InterfaceC716890RxU;
import X.InterfaceC717520RyV;
import X.InterfaceC717540RyX;
import X.InterfaceC718520S0h;
import X.InterfaceC718560S0l;
import X.InterfaceC719000S2d;
import X.InterfaceC719860S5l;
import X.InterfaceC720390S7m;
import X.InterfaceC720490S7w;
import X.InterfaceC720500S7x;
import X.InterfaceC722080SDz;
import X.InterfaceC726790SWc;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC765020Tsv;
import Y.ACListenerS1S0220000_17;
import Y.ACListenerS544S0100000_17;
import Y.ACallableS404S0100000_17;
import Y.AConsumerS104S0100000_17;
import Y.AContinuationS303S0200000_17;
import Y.AFunctionS450S0100000_17;
import Y.ARunnableS353S0100000_17;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.TemplateResponseItem;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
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
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.familiar.EditActionHook;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateActivityResult;
import com.ss.android.ugc.aweme.infoSticker.StickerChallengeManager;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ActionHook;
import com.ss.android.ugc.aweme.services.social.composer.slabs.NextBtnConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.aweme.shortvideo.edit.differ.Scenario;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.view.DMTBottomListDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.cut_ui.process.CutProcessInterface;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.EditRootScene$saveDraft$2;
import com.ss.android.ugc.gamora.editor.dialog.SaveSettingsDialogKt;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi;
import com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditPermissionModule;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.mob.StickerRefactorMobUtils;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VESize;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.social.SocialData;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.editorfactory.VEVideoEditor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS11S0101100_16;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS193S1100000_17;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS5S1102000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class EditRootScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC715670RvW, C0RDZ {
    public static volatile boolean L1;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public Function0<Unit> C1;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final CompositeDisposable H0;
    public final Lazy H1;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13805J;
    public final Lazy K;
    public final Lazy L;
    public final C0S9C L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13806O;
    public final Lazy P;
    public final Lazy P0;
    public final Lazy Q;
    public final Lazy R;
    public InterfaceC726790SWc S;
    public StickerChallengeManager T;
    public C0SFV U;
    public InterfaceC679930Qey V;
    public C05CX V0;
    public long W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13807X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13808Y;
    public boolean Z;
    public final ObjectContainer a;
    public boolean b;
    public EditPermissionModule b1;
    public final Lazy c;
    public VideoPublishEditModel d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C720440S7r g1;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13809m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy p1;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13810t;
    public final Lazy u;
    public final Lazy u1;
    public final Lazy v;
    public final Lazy v1;
    public DMTBottomListDialog w;
    public final Lazy x;
    public VEAlgorithm x1;
    public final Lazy y;
    public boolean y1;
    public final Lazy z;

    @Override // X.C0RDZ
    public final boolean u6() {
        return this.Z;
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

    public final EditStickerAdaptApi Bg1() {
        return (EditStickerAdaptApi) this.h.getValue();
    }

    public final InterfaceC709170Rl2 LLLIIL() {
        return (InterfaceC709170Rl2) this.k.getValue();
    }

    public final InterfaceC716300RwX LLLIILIL() {
        return (InterfaceC716300RwX) this.f.getValue();
    }

    public final C0S5B LLLILZ() {
        return (C0S5B) this.A.getValue();
    }

    public final InterfaceC711480Rol LLLILZJ() {
        return (InterfaceC711480Rol) this.C.getValue();
    }

    public final InterfaceC719860S5l LLLILZLLLI() {
        return (InterfaceC719860S5l) this.q.getValue();
    }

    public final EditToolbarViewModel LLLIZZ() {
        return (EditToolbarViewModel) this.v.getValue();
    }

    public final C0S1H LLLJIL() {
        return (C0S1H) LLLIILIL().Ll().getValue();
    }

    public final CutSameMaterialViewModel LLLJL() {
        return (CutSameMaterialViewModel) this.Q.getValue();
    }

    public final CutSameTemplateViewModel LLLL() {
        return (CutSameTemplateViewModel) this.P.getValue();
    }

    public final VideoPublishEditModel LLLLIILL() {
        VideoPublishEditModel videoPublishEditModel = this.d;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mModel");
        return null;
    }

    public final InterfaceC716890RxU LLLLIILLL() {
        return (InterfaceC716890RxU) this.f13807X.getValue();
    }

    public final ObjectContainer getDiContainer() {
        return (ObjectContainer) this.H1.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final boolean ne() {
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 != null) {
            return editStickerAdaptApiBg1.ne();
        }
        return false;
    }

    public final boolean LLLLLIL() {
        EditStickerAdaptApi editStickerAdaptApiBg1;
        if (getActivity() == null || (editStickerAdaptApiBg1 = Bg1()) == null || !editStickerAdaptApiBg1.oa1()) {
            return false;
        }
        return true;
    }

    public final boolean LLLLLILLIL() {
        C0S3S c0s3s = (C0S3S) this.u.getValue();
        if (c0s3s == null || !c0s3s.LN0(Scenario.INIT)) {
            return false;
        }
        return true;
    }

    public final boolean LLLLLJLJLL() {
        if (getActivity() instanceof VEVideoPublishEditActivity) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity");
            return ((VEVideoPublishEditActivity) activity).V4();
        }
        return false;
    }

    public final void LLLLZIL() {
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 != null) {
            editStickerAdaptApiBg1.B71();
        }
        EditStickerAdaptApi editStickerAdaptApiBg12 = Bg1();
        if (editStickerAdaptApiBg12 != null) {
            editStickerAdaptApiBg12.Ba1();
        }
    }

    public final void LLLLZLLIL() {
        if (LLLLIILL().hasProp()) {
            if (!LLLLZI("effect")) {
                LLLLZI("camera");
                return;
            }
            return;
        }
        LLLLZI("camera");
    }

    public final void LLLZIL() {
        C0S1H c0s1hLLLJIL = LLLJIL();
        if (c0s1hLLLJIL != null) {
            C715310Ruw.LIZLLL("", c0s1hLLLJIL, new ALambdaS901S0100000_17(this, 782));
        }
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostResume() {
        super.onPostResume();
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", AFLambdaS371S0000000_16.get$arr$(501));
    }

    public final boolean LLLFF() {
        if ((!LLLLIILL().isDuet() || VideoPublishEditModelExt.LJIIIIZZ(LLLLIILL())) && !VideoPublishEditModelExt.LJJJ(LLLLIILL()) && !LLLLIILL().isReaction() && !VideoPublishEditModelExt.LJJJJL(LLLLIILL())) {
            return false;
        }
        return true;
    }

    public final void LLLZI() {
        if (this.V == null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = getResources().getString(R.string.__res_0x7f116cb7);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1303, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.V = interfaceC679930QeyLIZ;
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C0GX3 c0gx3;
        ComponentCallbacks2 activity = getActivity();
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.LJJLIL(this.g1);
        }
        this.H0.clear();
        VEAlgorithm vEAlgorithm = this.x1;
        if (vEAlgorithm != null) {
            vEAlgorithm.destroy();
        }
        super.onDestroyView();
    }

    public final void LLLLLLLLL() {
        String stickers;
        List listSplit$default;
        VEVideoEditor vEVideoEditorSA;
        if (LLLLIILL().multiSegmentPropClipsInfo != null && (stickers = LLLLIILL().getStickers()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickers, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty() && (vEVideoEditorSA = LLLIILIL().sA()) != null) {
            Keva keva = C0S1Z.LIZ;
            C0S1Z.LIZ(vEVideoEditorSA, (String) listSplit$default.get(0), (C0GU1) this.P0.getValue());
        }
    }

    public final void XG0() {
        CreationParamsConfig creationParamsConfig = LLLLIILL().getCreationParamsConfig();
        if (creationParamsConfig != null && creationParamsConfig.getNewMention() && !Intrinsics.areEqual(((LiveData) ((EditStickerViewModel) this.M.getValue()).f.getValue()).getValue(), Boolean.TRUE)) {
            return;
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (this.b1 == null) {
            this.b1 = new EditPermissionModule(fragmentActivity, LLLLIILL());
        }
        EditPermissionModule editPermissionModule = this.b1;
        if (editPermissionModule != null) {
            editPermissionModule.LIZLLL(new C0TAY() { // from class: X.0S84
                @Override // X.C0TAY
                public final void LIZ() {
                }

                @Override // X.C0TAY
                public final void LIZIZ() {
                }
            }, null, new ALambdaS848S0100000_17(this, 871));
        }
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS893S0100000_9(this, 1038));
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        C1G59.LIZJ(C1776250wDM.LIZIZ, "VEVideoPublishEditActivity onResume EditRootScene");
        C0S8G.LIZ = false;
        C2317371Fga.LJJIII.LJJIIZ();
        if (!DraftServiceOld.LIZ.LJIIJJI(null)) {
            LLLZIIL();
        }
        if (!VideoPublishEditModelExt.LJJIJIL(LLLLIILL())) {
            C2268221DjV.LIZ().LJJJJJ().saveCheckPoint(null, LLLLIILL().getEditContextModel().getCreationId(), 1, false);
        }
        CanvasVideoData canvasVideoData = LLLLIILL().canvasVideoData;
        if (canvasVideoData != null) {
            canvasVideoData.setNeedExpandVideoSize(false);
            canvasVideoData.setContainsDynamicInteractSticker(false);
        }
        LLLLIILL().setDisableCovertCoordinate(false);
        CanvasVideoData canvasVideoData2 = LLLLIILL().canvasVideoData;
        if (canvasVideoData2 != null) {
            canvasVideoData2.setNeedExpandVideoSize(false);
        }
    }

    public final void LLJLIL() {
        boolean z;
        boolean z2;
        ACListenerS544S0100000_17 aCListenerS544S0100000_17 = new ACListenerS544S0100000_17(this, 37);
        if (LLLLIILL().mTimeEffect != null && Intrinsics.areEqual(LLLLIILL().mTimeEffect.getKey(), ProfileManager.VERSION)) {
            z = true;
        } else {
            z = false;
        }
        AudioEffectParam audioEffectParam = LLLLIILL().veAudioEffectParam;
        if (audioEffectParam != null && audioEffectParam.m970isVoiceConversion()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            C0S1H c0s1hLLLJIL = LLLJIL();
            if (c0s1hLLLJIL != null) {
                C715310Ruw.LIZLLL("EditRootScene#showAdvancedEditorPage", c0s1hLLLJIL, new ALambdaS901S0100000_17(this, 781));
                return;
            }
            return;
        }
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            String string = activity.getString(R.string.__res_0x7f11213e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
        }
        if (z2) {
            String string2 = activity.getString(R.string.__res_0x7f11213f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(string2);
        }
        String string3 = activity.getString(R.string.__res_0x7f11213c);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, string3, null, null, 0, null, null, 62, null);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = activity.getString(R.string.__res_0x7f112141, strJoinToString$default);
        c1drd.LIZ(activity.getString(R.string.__res_0x7f110cca), null);
        c1drd.LIZIZ(activity.getString(R.string.__res_0x7f111e60), new ACListenerS1S0220000_17(z, this, z2, aCListenerS544S0100000_17, 0));
        CreativeStyleDialogFactory.LIZ(activity, 1211, c1drd).show();
    }

    public final void LLLIIIIL() {
        boolean z;
        CanvasVideoData canvasVideoData;
        List<CanvasFilterParam> transformInfo;
        C0SFV c0sfv = this.U;
        if (c0sfv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSizeProvider");
            c0sfv = null;
        }
        boolean zM60 = false;
        boolean z2 = true;
        c0sfv.updateCompiledSize(LLLLLLZZ(LLLLIILL(), false), true);
        CanvasVideoData canvasVideoData2 = LLLLIILL().canvasVideoData;
        if (canvasVideoData2 != null) {
            CanvasVideoData canvasVideoData3 = LLLLIILL().canvasVideoData;
            if (canvasVideoData3 == null || (transformInfo = canvasVideoData3.getTransformInfo()) == null || ((transformInfo instanceof Collection) && transformInfo.isEmpty())) {
                z = false;
            } else {
                for (CanvasFilterParam canvasFilterParam : transformInfo) {
                    if (canvasFilterParam.getDegree() != 0.0f || Math.abs(canvasFilterParam.getScaleFactor() - 1.0f) >= 0.1f) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            if (!LLLLLLZZ(LLLLIILL(), true) && !z && ((canvasVideoData = LLLLIILL().canvasVideoData) == null || C542920LAx.LIZ(canvasVideoData))) {
                z2 = false;
            }
            canvasVideoData2.setNeedExpandVideoSize(z2);
            EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
            if (editStickerAdaptApiBg1 != null) {
                zM60 = editStickerAdaptApiBg1.M60();
            }
            canvasVideoData2.setContainsDynamicInteractSticker(zM60);
        }
    }

    public final boolean LLLLJ() {
        boolean zHasLyricSticker;
        boolean z;
        boolean zUr;
        ArrayList arrayList;
        EditStickerAdaptApi editStickerAdaptApiBg1;
        if (LLLLIILL().infoStickerModel == null) {
            zHasLyricSticker = false;
        } else {
            zHasLyricSticker = LLLLIILL().infoStickerModel.hasLyricSticker();
        }
        if (LLLLIILL().mTimeEffect != null && !Intrinsics.areEqual(LLLLIILL().mTimeEffect.getKey(), "0")) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC718520S0h interfaceC718520S0h = (InterfaceC718520S0h) this.o.getValue();
        if (interfaceC718520S0h != null) {
            zUr = interfaceC718520S0h.Ur();
        } else {
            zUr = false;
        }
        if (!z) {
            ArrayList<EffectPointModel> arrayList2 = LLLLIILL().mEffectList;
            if (arrayList2 != null) {
                arrayList = new ArrayList();
                Iterator<EffectPointModel> it = arrayList2.iterator();
                while (it.hasNext()) {
                    EffectPointModel next = it.next();
                    if (!Intrinsics.areEqual(next.getKey(), "0")) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = null;
            }
            if (!Lists.notEmpty(arrayList) && !LLLLIILL().hasInfoStickers() && !ne() && !zHasLyricSticker && LLLLIILL().getFilterModel().getFilter() == 0 && LLLLIILL().veAudioEffectParam == null && !LLLLIILL().autoEnhanceOn && !LLLLIILL().hasSubtitle() && (((editStickerAdaptApiBg1 = Bg1()) == null || !editStickerAdaptApiBg1.IT()) && !zUr && !LLLLIILL().isSimpleRedPacketHasPaid())) {
                return false;
            }
        }
        return true;
    }

    public final void LLLZIIL() {
        if (!VideoPublishEditModelExtKt.LJLLJ(LLLLIILL())) {
            Activity activity = getActivity();
            if (activity == null || !C2268221DjV.LIZ().LJLJLLL().LJJJLL()) {
                return;
            }
            C2268221DjV.LIZ().LJLJLLL().LJIJ(false);
            if (LLLLIILL().getAdvanceEditorModel().isAdvancedEditDraft()) {
                C2268221DjV.LIZ().LJLJLLL().LJJIIZ(activity, false, new ALambdaS848S0100000_17(this, 883));
                return;
            } else {
                C2268221DjV.LIZ().LJLJLLL().LJJIIZ(activity, VideoPublishEditModelExtKt.LJII(LLLLIILL()), new ALambdaS848S0100000_17(this, 884));
                return;
            }
        }
        if (C2268221DjV.LIZ().LJLJLLL().LJIL()) {
            C2268221DjV.LIZ().LJLJLLL().LJJIIZI(false);
            LLJJJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054 A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:3:0x0011, B:5:0x002f, B:7:0x0035, B:10:0x004d, B:13:0x0054), top: B:18:0x0011 }] */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r5 = this;
            super.onDestroy()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJIJIIJI()
            com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService r0 = com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService.LIZ
            r0.LIZLLL()
            java.lang.String r2 = "getOriginVideoResourceId(...)"
            kotlin.Lazy<com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper> r0 = com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper.LJ     // Catch: java.lang.Exception -> L67
            com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper r1 = X.C530480KkV.LIZ()     // Catch: java.lang.Exception -> L67
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r5.LLLLIILL()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r0.getOriginVideoResourceId()     // Catch: java.lang.Exception -> L67
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Exception -> L67
            r1.LIZIZ(r0)     // Catch: java.lang.Exception -> L67
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r5.LLLLIILL()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r0.getOriginVideoResourceId()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L54
            int r0 = r0.length()     // Catch: java.lang.Exception -> L67
            if (r0 <= 0) goto L54
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Exception -> L67
            X.0S2O r1 = r0.getPublishService()     // Catch: java.lang.Exception -> L67
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r5.LLLLIILL()     // Catch: java.lang.Exception -> L67
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r0.getCreationId()     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L4d
            java.lang.String r0 = ""
        L4d:
            boolean r0 = r1.LJIIJJI(r0)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L54
            goto L73
        L54:
            com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper r1 = X.C530480KkV.LIZ()     // Catch: java.lang.Exception -> L67
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r5.LLLLIILL()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r0.getOriginVideoResourceId()     // Catch: java.lang.Exception -> L67
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Exception -> L67
            r1.LIZ(r0)     // Catch: java.lang.Exception -> L67
            goto L73
        L67:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.ga.ed.edi3"
            java.lang.String r0 = "can1cou8com24"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L73:
            X.C757550Tgs.LIZ()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0T2c r1 = r0.LJIIZILJ()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r5.LLLLIILL()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            r1.LJJIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.EditRootScene.onDestroy():void");
    }

    public final void LLJJJ() {
        boolean z;
        List<String> listEmptyList;
        C2268221DjV.LIZ().getPublishService().LJJ(LLLJIL());
        boolean z2 = false;
        if (VideoPublishEditModelExt.LJIIIZ() && (!C715650RvU.LIZ() || VideoPublishEditModelExt.LJJIIZI(LLLLIILL()))) {
            if (LLLLIILL().isStickPointMode()) {
                if (!LLLLIILL().fromDraft()) {
                    CreativeStyleToastFactory.LIZJ(getActivity(), getResources().getString(R.string.__res_0x7f118629));
                    return;
                }
                return;
            }
            LLLILZLLLI().Ay0(1);
            SocialData socialData = LLLLIILL().getSocialData();
            if (socialData != null && socialData.getExtraSocialExpressType() == 5) {
                ((InterfaceC720390S7m) this.f13809m.getValue()).O2(false, true);
            } else {
                InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) this.D.getValue();
                if (interfaceC716750RxG != null) {
                    interfaceC716750RxG.LIZ(true);
                }
            }
            LLLIILIL().tc(false, false, false);
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                if (!aVMusic.isMvThemeMusic()) {
                    if (LLLLIILL().isMvThemeVideoType()) {
                        MvCreateVideoData mvCreateVideoData = LLLLIILL().mvCreateVideoData;
                        if (mvCreateVideoData == null || (listEmptyList = mvCreateVideoData.musicIds) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (listEmptyList.contains(aVMusic.getMusicId())) {
                        }
                    }
                    z = false;
                }
                z = true;
            } else {
                z = false;
            }
            InterfaceC716890RxU interfaceC716890RxULLLLIILLL = LLLLIILLL();
            if (VideoPublishEditModelExt.LJIIJJI(LLLLIILL()) && !z) {
                z2 = true;
            }
            interfaceC716890RxULLLLIILLL.Z5(z2);
            return;
        }
        if (LLLLIILL().isStickPointMode()) {
            if (LLLLIILL().fromDraft()) {
                return;
            }
            CreativeStyleToastFactory.LIZJ(getActivity(), getResources().getString(R.string.__res_0x7f118629));
            return;
        }
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 != null) {
            editStickerAdaptApiBg1.LJJIJLIJ();
        }
        LLLILZLLLI().d10();
        SocialData socialData2 = LLLLIILL().getSocialData();
        if (socialData2 != null && socialData2.getExtraSocialExpressType() == 5) {
            ((InterfaceC720390S7m) this.f13809m.getValue()).O2(false, true);
        } else {
            LLLIILIL().Z31().setValue(C715290Ruu.LIZJ());
            LLLLIILLL().e6(false, 0, null);
        }
        VideoEditPageMobHelper.LJJIJIIJIL(LLLLIILL());
    }

    public final void LLLII() {
        int i;
        LLLIILIL().tc(false, false, false);
        ((C0R7N) this.p.getValue()).e9(true);
        VEApiComponentProxy.a.LLZLLLL();
        if (LLLLIILL().autoEnhanceOn) {
            InterfaceC719860S5l interfaceC719860S5lLLLILZLLLI = LLLILZLLLI();
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Drawable drawable = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f080609);
            Intrinsics.checkNotNull(drawable);
            interfaceC719860S5lLLLILZLLLI.L80(drawable);
            ((InterfaceC718560S0l) this.l.getValue()).Rd(false);
            InterfaceC719860S5l interfaceC719860S5lLLLILZLLLI2 = LLLILZLLLI();
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            String string = activity2.getString(R.string.__res_0x7f110764);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC719860S5lLLLILZLLLI2.Zz(string);
        }
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((LiveData) ((EditEffectVideoModel) ViewModelProviders.of((FragmentActivity) activity3).get(EditEffectVideoModel.class)).l.getValue()).setValue(null);
        SubtitleExtentionsKt.LIZIZ.clear();
        LLJJIJIL(true);
        LLLLIILL().veAudioEffectParam = null;
        LLLLIILL().autoEnhanceOn = false;
        LLLLIILL().setFilterModel(null);
        LLLLIILL().mTimeEffect = null;
        InterfaceC718520S0h interfaceC718520S0h = (InterfaceC718520S0h) this.o.getValue();
        if (interfaceC718520S0h != null) {
            interfaceC718520S0h.g71();
        }
        if (LLLLIILL().commentVideoModel != null) {
            CommentVideoModel commentVideoModel = LLLLIILL().commentVideoModel;
            if (commentVideoModel != null) {
                commentVideoModel.setStartTime(0);
            }
            CommentVideoModel commentVideoModel2 = LLLLIILL().commentVideoModel;
            if (commentVideoModel2 != null) {
                commentVideoModel2.setEndTime(0);
            }
        }
        MultiEditVideoRecordData curMultiEditVideoRecordData = LLLLIILL().getCurMultiEditVideoRecordData();
        Intrinsics.checkNotNull(curMultiEditVideoRecordData);
        C0S1H c0s1hLLLJIL = LLLJIL();
        Intrinsics.checkNotNull(c0s1hLLLJIL);
        curMultiEditVideoRecordData.preVideoDuration = c0s1hLLLJIL.getDuration();
        int iG61 = LLLIILIL().G61();
        int iRF = LLLIILIL().RF();
        if (LLLJIL() != null) {
            C0S1H c0s1hLLLJIL2 = LLLJIL();
            Intrinsics.checkNotNull(c0s1hLLLJIL2);
            VESize vESizeLJJJJLL = c0s1hLLLJIL2.LJJJJLL(iG61, iRF);
            int i2 = vESizeLJJJJLL.width;
            if (i2 > 0 && (i = vESizeLJJJJLL.height) > 0) {
                C718540S0j.LJI = iG61;
                C718540S0j.LJII = iRF;
                C718540S0j.LJIIIIZZ = i2;
                C718540S0j.LJIIIZ = i;
            }
        }
    }

    public final void LLLLLL() {
        AVMusic aVMusic;
        C1G59.LIZJ(C1776250wDM.LIZIZ, "VEVideoPublishEditActivity initAllStickerModules");
        C0S5B c0s5bLLLILZ = LLLILZ();
        if (c0s5bLLLILZ != null) {
            c0s5bLLLILZ.fc();
        }
        InterfaceC1375510ln0 interfaceC1375510ln0 = new InterfaceC1375510ln0() { // from class: X.0S9y
            @Override // X.InterfaceC1375510ln0
            public final void LLZILL() {
                EditStickerAdaptApi editStickerAdaptApiBg1 = this.a.Bg1();
                if (editStickerAdaptApiBg1 != null) {
                    editStickerAdaptApiBg1.LLZILL();
                }
            }

            @Override // X.InterfaceC1375510ln0
            public final void a2() {
                EditStickerAdaptApi editStickerAdaptApiBg1 = this.a.Bg1();
                if (editStickerAdaptApiBg1 != null) {
                    editStickerAdaptApiBg1.a2();
                }
            }

            @Override // X.InterfaceC1375510ln0
            public final void b2(Effect effect, String str, StickerMobParams stickerMobParams) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                EditStickerAdaptApi editStickerAdaptApiBg1 = this.a.Bg1();
                if (editStickerAdaptApiBg1 != null) {
                    editStickerAdaptApiBg1.At(effect, str, stickerMobParams, "");
                }
            }

            @Override // X.InterfaceC1375510ln0
            public final void l2(Context context, CustomSticker sticker, String filePath, StickerMobParams stickerMobParams) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                EditStickerAdaptApi editStickerAdaptApiBg1 = this.a.Bg1();
                if (editStickerAdaptApiBg1 != null) {
                    editStickerAdaptApiBg1.i90(context, sticker, filePath, stickerMobParams, "");
                }
            }
        };
        C0S5B c0s5bLLLILZ2 = LLLILZ();
        if (c0s5bLLLILZ2 != null) {
            c0s5bLLLILZ2.Nb(interfaceC1375510ln0);
        }
        InterfaceC719000S2d interfaceC719000S2d = (InterfaceC719000S2d) this.B.getValue();
        if (interfaceC719000S2d != null) {
            interfaceC719000S2d.Nb(interfaceC1375510ln0);
        }
        ((C0S80) this.H.getValue()).ii0();
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 != null) {
            editStickerAdaptApiBg1.init();
        }
        EditStickerAdaptApi editStickerAdaptApiBg12 = Bg1();
        if (editStickerAdaptApiBg12 != null) {
            editStickerAdaptApiBg12.aW0();
        }
        EditStickerAdaptApi editStickerAdaptApiBg13 = Bg1();
        if (editStickerAdaptApiBg13 != null) {
            editStickerAdaptApiBg13.nK();
        }
        StickerRefactorMobUtils.LIZIZ();
        LLLILZLLLI().hX(4, true);
        LLLILZLLLI().hX(3, true);
        LLLILZLLLI().hX(11, !LLLLIILL().isMultiSegmentProp());
        VideoPublishEditModel videoPublishEditModelLLLLIILL = LLLLIILL();
        Intrinsics.checkNotNullParameter(videoPublishEditModelLLLLIILL, "<this>");
        if (videoPublishEditModelLLLLIILL.isMultiVideoEdit() && LLLLIILL().isRetakeVideo()) {
            LLJLIL();
        }
        ((C1377880lqp) this.f13806O.getValue()).h = true;
        if (VideoPublishEditModelExtKt.LJLJL(LLLLIILL()) && !LLLLIILL().fromDraft()) {
            C427620Giz.LIZIZ(LLLIILIL().Si0());
            LLJJJIL(false);
        }
        Observable.just(LLLLIILL()).observeOn(Schedulers.io()).map(new AFunctionS450S0100000_17(AFLambdaS373S0000000_17.get$arr$(278), 6)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS893S0100000_9(this, 1039), 27), new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(279), 27));
        if (!LLLLIILL().fromDraft() && !LLLLIILL().isDuet() && !LLLLIILL().isReaction() && !LLLLIILL().isStickPointMode() && (aVMusic = C701690RXo.LJ().LIZ) != null && aVMusic.getMusicType() == MusicBuzModel.MusicType.ONLINE.ordinal() && aVMusic.getLrcUrl() != null) {
            InterfaceC716890RxU interfaceC716890RxULLLLIILLL = LLLLIILLL();
            String musicId = aVMusic.getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
            interfaceC716890RxULLLLIILLL.h6(musicId);
        }
        LLLLLLLLL();
    }

    public final boolean LLLLZI(String str) {
        Activity activity = getActivity();
        if (activity != null && ((IAVCameraService) this.v1.getValue()).canAddCameraWidgetPop(activity, "video_edit_page", str, "local")) {
            ((IAVCameraService) this.v1.getValue()).openAddCameraWidgetPop(activity, "video_edit_page", str, "local");
            return true;
        }
        return false;
    }

    public final void HQ(String str) {
        C0SA7 c0sa7 = new C0SA7("multi_photo", 68, LLLLIILL(), null, 24);
        LLLLIILL().getSaveLocalModel().setSaveLocalCreationType("single_image");
        if (LLLLLJLJLL()) {
            LLLLIILL().getSaveLocalModel().setHasEdit(C0S82.LIZ);
            EditSaveLocalHelper editSaveLocalHelper = (EditSaveLocalHelper) this.I.getValue();
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity");
            VideoPublishEditModel videoPublishEditModel = ((VEVideoPublishEditActivity) activity).x;
            Intrinsics.checkNotNullExpressionValue(videoPublishEditModel, "getOriginModel(...)");
            editSaveLocalHelper.LIZ(videoPublishEditModel, LLLLLIL());
        } else {
            LLLLIILL().getSaveLocalModel().setHasEdit(C0S82.LIZIZ);
        }
        LLLLIILL().getSaveLocalModel().setNeedMockSuccess(true);
        SaveSettingsDialogKt.LIZ(SceneExtensionsKt.LJ(this), c0sa7, new ALambdaS193S1100000_17(this, str, 3));
    }

    public final void LLJLLL(boolean z) {
        String str;
        ((InterfaceC711470Rok) this.e.getValue()).mB0(false);
        if (LLLLIILL().infoStickerModel != null && LLLLIILL().infoStickerModel.hasSubtitle()) {
            str = "main_reclick";
        } else {
            if (!NetUtils.LIZJ(getActivity())) {
                CreativeStyleToastFactory.LIZJ(getApplicationContext(), getString(R.string.__res_0x7f11075f));
                return;
            }
            str = "main_first";
        }
        InterfaceC711480Rol interfaceC711480RolLLLILZJ = LLLILZJ();
        if (interfaceC711480RolLLLILZJ != null) {
            interfaceC711480RolLLLILZJ.LIZ(false);
        }
        LLLILZLLLI().d10();
        if (!z) {
            str = "menu";
        }
        VideoEditPageMobHelper.LJJJJJL(LLLLIILL(), str, false);
    }

    public final boolean LLJJIJIL(boolean z) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC722080SDz interactCompileApi;
        if (LLLLIILL().mTimeEffect == null && Lists.isEmpty(LLLLIILL().mEffectList) && !LLLLIILL().hasInfoStickers() && !ne()) {
            return false;
        }
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 != null) {
            editStickerAdaptApiBg1.QK();
        }
        EditStickerAdaptApi editStickerAdaptApiBg12 = Bg1();
        if (editStickerAdaptApiBg12 != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiBg12.hf0()) != null && (interactCompileApi = interfaceC737140Sp3Hf0.getInteractCompileApi()) != null) {
            interactCompileApi.compile();
        }
        EditStickerAdaptApi editStickerAdaptApiBg13 = Bg1();
        if (editStickerAdaptApiBg13 != null) {
            editStickerAdaptApiBg13.Gl0(z);
        }
        ArrayList<EffectPointModel> arrayListCi = LLLIILIL().ci();
        C908020Zcz<C713310Rri> c908020ZczS20 = LLLIILIL().s20();
        if (!Lists.isEmpty(arrayListCi)) {
            int size = arrayListCi.size();
            int[] iArr = new int[size];
            String[] strArr = new String[arrayListCi.size()];
            for (int i = 0; i < size; i++) {
                iArr[i] = arrayListCi.get(i).getIndex();
                strArr[i] = arrayListCi.get(i).getUuid();
            }
            C713310Rri c713310Rri = new C713310Rri();
            c713310Rri.LJI = 3;
            c713310Rri.LIZ = iArr;
            c713310Rri.LIZIZ = strArr;
            c908020ZczS20.setValue(c713310Rri);
        }
        if (!Lists.isEmpty(LLLLIILL().mEffectList)) {
            LLLLIILL().mEffectList.clear();
            return true;
        }
        return true;
    }

    public final void Ap0(String str) {
        List<BaseSticker> listEmptyList;
        Integer numValueOf;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        String strLJIL = VideoPublishEditModelExtKt.LJIL(LLLLIILL());
        int iLJIIZILJ = VideoPublishEditModelExtKt.LJIIZILJ(LLLLIILL());
        VideoPublishEditModel videoPublishEditModelLLLLIILL = LLLLIILL();
        EditStickerAdaptApi editStickerAdaptApiBg1 = Bg1();
        if (editStickerAdaptApiBg1 == null || (liveDataCe = editStickerAdaptApiBg1.ce()) == null || (value = liveDataCe.getValue()) == null || (interfaceC733950SjuInvoke = value.invoke()) == null || (listEmptyList = interfaceC733950SjuInvoke.LJLLI()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C0SA7 c0sa7 = new C0SA7(strLJIL, iLJIIZILJ, videoPublishEditModelLLLLIILL, listEmptyList, 8);
        SaveLocalModel saveLocalModel = LLLLIILL().getSaveLocalModel();
        C0S1H c0s1hLLLJIL = LLLJIL();
        Integer numValueOf2 = null;
        if (c0s1hLLLJIL != null) {
            numValueOf = Integer.valueOf(c0s1hLLLJIL.getDuration());
        } else {
            numValueOf = null;
        }
        saveLocalModel.setCreationDuration(String.valueOf(numValueOf));
        LLLLIILL().getSaveLocalModel().setSaveLocalCreationType(UGCMonitor.TYPE_VIDEO);
        if (LLLLLJLJLL()) {
            LLLLIILL().getSaveLocalModel().setHasEdit(C0S82.LIZ);
            EditSaveLocalHelper editSaveLocalHelper = (EditSaveLocalHelper) this.I.getValue();
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity");
            VideoPublishEditModel videoPublishEditModel = ((VEVideoPublishEditActivity) activity).x;
            Intrinsics.checkNotNullExpressionValue(videoPublishEditModel, "getOriginModel(...)");
            editSaveLocalHelper.LIZ(videoPublishEditModel, LLLLLIL());
        } else {
            LLLLIILL().getSaveLocalModel().setHasEdit(C0S82.LIZIZ);
        }
        C0S1H c0s1h = (C0S1H) LLLIILIL().Ll().getValue();
        if (c0s1h != null) {
            numValueOf2 = Integer.valueOf(Intrinsics.compare(c0s1h.getDuration(), 20000));
        }
        SaveLocalModel saveLocalModel2 = LLLLIILL().getSaveLocalModel();
        boolean z = true;
        if (ABManager.getInstance().getBooleanValue(true, "save_local_time_consuming_content_dont_mock_success", 31744, false) && numValueOf2 != null && numValueOf2.intValue() > 0 && LLLLLILLIL()) {
            z = false;
        }
        saveLocalModel2.setNeedMockSuccess(z);
        SaveSettingsDialogKt.LIZ(SceneExtensionsKt.LJ(this), c0sa7, new ALambdaS193S1100000_17(this, str, 4));
    }

    public final void LLJJJIL(boolean z) {
        Object objCreateFailure;
        if (!((C1377880lqp) this.f13806O.getValue()).h) {
            return;
        }
        C0S1H c0s1h = (C0S1H) LLLIILIL().Ll().getValue();
        if (c0s1h != null && c0s1h.getSurfaceView() != null) {
            int smartVideoType = LLLLIILL().getSmartVideoType();
            ArrayList<EpTemplate> arrayList = (ArrayList) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), LLLLIILL().getSmartVideoModel().getSvRecommendTemplateList(), new TypeToken<ArrayList<EpTemplate>>() { // from class: X.0S7y
            }.getType());
            LLLL().n = arrayList;
            if (smartVideoType != -1) {
                try {
                    objCreateFailure = (EpTemplate) C2325508x8.LIZIZ().fromJson(LLLLIILL().getSmartVideoModel().getSvSelectedTemplate(), EpTemplate.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.edi3", "clcutsam", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    EpTemplate epTemplate = (EpTemplate) objCreateFailure;
                    LLLL().fl1(new EpTemplateWrapper(epTemplate, "", false, 0, false, null));
                    if (z) {
                        CreativeMonitorExperiment.LJII("click_edit_mv_entrance", new ALambdaS11S0101100_16(this, epTemplate.getMergedTemplateItem().getTemplateId(), smartVideoType, 3));
                    }
                    CutSameMaterialViewModel cutSameMaterialViewModelLLLJL = LLLJL();
                    List<SVMediaItem> svSelectedTemplateMediaItemList = LLLLIILL().getSmartVideoModel().getSvSelectedTemplateMediaItemList();
                    Intrinsics.checkNotNullExpressionValue(svSelectedTemplateMediaItemList, "getSvSelectedTemplateMediaItemList(...)");
                    ArrayList<MediaItem> arrayListLIZ = C1097490eYa.LIZ(svSelectedTemplateMediaItemList);
                    cutSameMaterialViewModelLLLJL.getClass();
                    Intrinsics.checkNotNullParameter(arrayListLIZ, "<set-?>");
                    cutSameMaterialViewModelLLLJL.c = arrayListLIZ;
                    try {
                        CutSameMaterialViewModel cutSameMaterialViewModelLLLJL2 = LLLJL();
                        Object objFromJson = C2325508x8.LIZIZ().fromJson(LLLLIILL().getSmartVideoModel().getSvSelectedTemplateTextItemList(), new TypeToken<List<TextItem>>() { // from class: X.0S7z
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        List<TextItem> list = (List) objFromJson;
                        cutSameMaterialViewModelLLLJL2.getClass();
                        Intrinsics.checkNotNullParameter(list, "<set-?>");
                        cutSameMaterialViewModelLLLJL2.d = list;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.ed.edi3", "clcutsam", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (getActivity() == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(epTemplate);
                    final List<MediaItem> listAl1 = LLLJL().al1();
                    final List<TextItem> listBl1 = LLLJL().bl1();
                    TemplateResponseItem cutSameInfo = epTemplate.getMergedTemplateItem().getCutSameInfo();
                    if (cutSameInfo != null) {
                        Context contextRequireSceneContext = requireSceneContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                        C765450Ttc.LIZ(contextRequireSceneContext, LLLL().Yk1(), cutSameInfo, new C1112660ex3() { // from class: X.0lqq
                            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
                            public final void onPreSuccess(TemplateModel templateModel) {
                                TemplateSource templateSource = this.LIZ;
                                if (templateSource != null) {
                                    List<MediaItem> list2 = listAl1;
                                    List<TextItem> list3 = listBl1;
                                    List<VideoSegment> listLLJJIJIIJIL = templateSource.LLJJIJIIJIL();
                                    Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
                                    templateSource.LLJJLIIIJLLLLLLLZ(C1113650eye.LIZ(listLLJJIJIIJIL, list2));
                                    templateSource.LLJJL(C1113650eye.LIZIZ(list3));
                                }
                            }

                            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
                            public final void onSuccess(TemplateModel templateModel) {
                                this.LJ.getClass();
                                this.LJ.LLLL().j = templateModel;
                                this.LJ.LLLL().p = templateModel;
                            }

                            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                            public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
                                if (nLETemplateModel != null) {
                                    Context contextRequireSceneContext2 = this.LJ.requireSceneContext();
                                    Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
                                    C1095240eUx.LIZJ(nLETemplateModel, contextRequireSceneContext2, C567970M9g.LIZ(listAl1));
                                    C1095240eUx.LIZLLL(nLETemplateModel, C567970M9g.LIZ(listBl1));
                                }
                            }

                            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                            public final void onSuccess(NLETemplateModel nLETemplateModel) {
                                this.LJ.LLLL().k = nLETemplateModel;
                                this.LJ.LLLL().q = nLETemplateModel;
                                this.LJ.getClass();
                            }

                            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                            public final void onError(int i, String str) {
                                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("prepare fail,code =");
                                sb.append(i);
                                sb.append(",msg = ");
                                sb.append(str);
                                C1G59.LJII(c1776250wDM, "CutSameAccess", StringBuilderCache.release(sb));
                            }
                        }, null, false, 3);
                    }
                    LLJJL(c0s1h, smartVideoType, arrayList, epTemplate);
                }
                Result.m1865boximpl(objCreateFailure);
                return;
            }
            if (z) {
                CreativeMonitorExperiment.LJII("click_edit_mv_entrance", new ALambdaS11S0101100_16(this, -1L, smartVideoType, 3));
            }
            LLJJL(c0s1h, smartVideoType, arrayList, null);
            return;
        }
        C1G59.LIZLLL(C1776250wDM.LIZIZ, "CutSameAccess", "editor or surfaceView is null !!!");
    }

    public final void LLJLLIL(String str) {
        EditStickerAdaptApi editStickerAdaptApiBg1;
        Activity activity;
        String string;
        String string2;
        if (C751360TSp.LJIIIIZZ(LLLLIILL(), true) && (editStickerAdaptApiBg1 = Bg1()) != null && editStickerAdaptApiBg1.mx()) {
            VideoEditPageMobHelper.LJJIJLIJ(LLLLIILL(), true);
            if (C701690RXo.LJ().LIZ != null && ((!LLLLIILL().isIMForceConvertToImage || !LLLLIILL().isCanvasPhoto()) && !VideoPublishEditModelExt.LJJIZ(LLLLIILL()))) {
                if (this.w == null && (activity = getActivity()) != null) {
                    Context contextRequireSceneContext = requireSceneContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                    Resources resources = activity.getResources();
                    String str2 = "";
                    if (resources == null || (string = resources.getString(R.string.__res_0x7f117752)) == null) {
                        string = "";
                    }
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C756090TeW(string, R.drawable.__res_0x7f080647, null, null, 26));
                    Resources resources2 = activity.getResources();
                    if (resources2 != null && (string2 = resources2.getString(R.string.__res_0x7f117753)) != null) {
                        str2 = string2;
                    }
                    C756090TeW c756090TeW = new C756090TeW(str2, R.drawable.__res_0x7f08064b, null, null, 26);
                    String string3 = activity.getString(R.string.__res_0x7f11775e);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    this.w = new DMTBottomListDialog(contextRequireSceneContext, listListOf, c756090TeW, new C05WL(string3), new ALambdaS490S0200000_17(this, activity, 388), new ALambdaS848S0100000_17(this, 870), AFLambdaS315S0000000_17.get$arr$(355));
                }
                DMTBottomListDialog dMTBottomListDialog = this.w;
                if ((dMTBottomListDialog instanceof DMTBottomListDialog) && dMTBottomListDialog != null) {
                    dMTBottomListDialog.setClickDownloadSource(str);
                }
                DMTBottomListDialog dMTBottomListDialog2 = this.w;
                if (dMTBottomListDialog2 != null) {
                    dMTBottomListDialog2.showSheet();
                    return;
                }
                return;
            }
            HQ(str);
            return;
        }
        VideoEditPageMobHelper.LJJIJLIJ(LLLLIILL(), false);
        if (LLLLIILL().getPreviewInfo().getVideoList().size() == 1) {
            LLLLIILL().isCommonVideo = true;
        }
        LLLLIILL().setHasOriginModelEditWhenSaveLocal(LLLLLILLIL());
        Ap0(str);
    }

    public final void LLLLLZ(final C709700Rlt config) {
        boolean z;
        boolean z2;
        Continuation aContinuationS303S0200000_17;
        EditContextModel editContextModel;
        InfoStickerModel infoStickerModel;
        List<StickerItemModel> list;
        ArrayList<TimeSpeedModelExtension> finalVideoList;
        Boolean bool;
        String str;
        String mParentStickerId;
        Intrinsics.checkNotNullParameter(config, "config");
        EnterFrom enterFrom = config.LIZIZ;
        if (enterFrom == EnterFrom.FROM_SYS_SHARE) {
            z = true;
        } else {
            z = false;
        }
        if (enterFrom == EnterFrom.FROM_OTHER_PLATFORM) {
            z2 = true;
        } else {
            z2 = false;
        }
        Runnable runnable = new Runnable() { // from class: X.0Rlx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                config.LJFF.LIZJ();
            }
        };
        NextStepType nextStepType = config.LIZJ;
        boolean z3 = config.LIZLLL;
        Task<Void> taskLIZ = config.LJFF.LIZ();
        ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(config, this, 389);
        AVPerformance.a.step("tool_performance_click_to_publish", "goPublish");
        if (nextStepType == NextStepType.SHORT_CUT_PUBLISH) {
            LLLLIILL().getPublishSafeModel().setClickStoryPublishBtnTime(Long.valueOf(System.currentTimeMillis()));
        } else if (nextStepType == NextStepType.SAVE_DRAFT) {
            LLLLIILL().getPublishSafeModel().setClickSaveDraftBtnTime(Long.valueOf(System.currentTimeMillis()));
        }
        VideoPublishEditModel editModel = LLLLIILL();
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (editModel.getEditContextModel().getOriginal() == 1 && (finalVideoList = editModel.getFinalVideoList()) != null && finalVideoList.size() != 0) {
            ArrayList<TimeSpeedModelExtension> finalVideoList2 = editModel.getFinalVideoList();
            Intrinsics.checkNotNullExpressionValue(finalVideoList2, "getFinalVideoList(...)");
            if (!Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "prop_card") && !Intrinsics.areEqual(editModel.getEditReportModel().getTemplateType(), "prop_card")) {
                Iterator<TimeSpeedModelExtension> it = finalVideoList2.iterator();
                bool = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TimeSpeedModelExtension next = it.next();
                    String stickerId = next.getStickerId();
                    StickerInfo stickerInfo = next.getStickerInfo();
                    if (stickerInfo != null) {
                        mParentStickerId = stickerInfo.getMParentStickerId();
                    } else {
                        mParentStickerId = null;
                    }
                    Boolean boolLIZLLL = C0RXB.LIZLLL(stickerId, mParentStickerId, editModel.fromPropEffectId, editModel.fromPropEffectParentId, next.getCustomizedPropId(), null);
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(boolLIZLLL, bool2)) {
                        bool = bool2;
                        break;
                    } else {
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(boolLIZLLL, bool3)) {
                            bool = bool3;
                        }
                    }
                }
            } else {
                bool = Boolean.FALSE;
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            editModel.isDefaultProp = str;
        }
        VideoPublishEditModel editModel2 = LLLLIILL();
        Intrinsics.checkNotNullParameter(editModel2, "editModel");
        if (editModel2.isTimeEffectApply() && editModel2.getCoverPublishModel().isAiRecommendCover() && editModel2.getCoverPublishModel().getAiCoverStartTime() != 0.0f && editModel2.getVideoCoverStartTimeInSeconds() != 0.0f) {
            editModel2.setVideoCoverStartTimeInSeconds(0);
            CoverPublishModel coverPublishModel = editModel2.getCoverPublishModel();
            coverPublishModel.setAiCoverStartTime(0.0f);
            coverPublishModel.setAiRecommendCover(false);
        }
        VideoPublishEditModel editModel3 = LLLLIILL();
        Intrinsics.checkNotNullParameter(editModel3, "editModel");
        InfoStickerModel infoStickerModel2 = editModel3.infoStickerModel;
        if (infoStickerModel2 != null && infoStickerModel2.hasAnimTimestampSticker() && (infoStickerModel = editModel3.infoStickerModel) != null && (list = infoStickerModel.stickers) != null) {
            Iterator<StickerItemModel> it2 = list.iterator();
            while (it2.hasNext()) {
                StickerItemModel next2 = it2.next();
                if (next2.isAnimTimestampSticker() && (!FileUtils.LIZJ(next2.path) || !FileUtils.LIZJ(next2.inPath))) {
                    it2.remove();
                }
            }
        }
        VideoPublishEditModel editModel4 = LLLLIILL();
        Intrinsics.checkNotNullParameter(nextStepType, "nextStepType");
        Intrinsics.checkNotNullParameter(editModel4, "editModel");
        if (!z3 || ((editContextModel = editModel4.getEditContextModel()) != null && editContextModel.isNavi2PublishPage() && nextStepType == NextStepType.NORMAL_PUBLISH)) {
            aContinuationS303S0200000_17 = new Continuation() { // from class: X.0JdX
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    return Task.forResult(null);
                }
            };
        } else {
            aContinuationS303S0200000_17 = new AContinuationS303S0200000_17(this, nextStepType, 4);
        }
        LLL(false, z, z2, runnable, nextStepType, taskLIZ, aLambdaS490S0200000_17, aContinuationS303S0200000_17);
    }

    /* JADX WARN: Type inference failed for: r0v94, types: [X.0S7r] */
    public EditRootScene(ObjectContainer activityIOCContainer) {
        Intrinsics.checkNotNullParameter(activityIOCContainer, "activityIOCContainer");
        this.a = activityIOCContainer;
        this.b = true;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(359));
        this.e = LLJJIJIIJIL(this, InterfaceC711470Rok.class);
        this.f = LLJJIJIIJIL(this, InterfaceC716300RwX.class);
        this.g = LLJJIJIIJIL(this, C0S83.class);
        this.h = LLLLLZIL(this, EditStickerAdaptApi.class);
        this.i = LLLLLZIL(this, C0S8M.class);
        this.j = LLJJIJIIJIL(this, InterfaceC720500S7x.class);
        this.k = LLJJIJIIJIL(this, InterfaceC709170Rl2.class);
        this.l = LLJJIJIIJIL(this, InterfaceC718560S0l.class);
        this.f13809m = LLJJIJIIJIL(this, InterfaceC720390S7m.class);
        this.n = LLJJIJIIJIL(this, InterfaceC716050Rw8.class);
        this.o = LLLLLZIL(this, InterfaceC718520S0h.class);
        this.p = LLJJIJIIJIL(this, C0R7N.class);
        this.q = LLJJIJIIJIL(this, InterfaceC719860S5l.class);
        this.r = LLJJIJIIJIL(this, InterfaceC709100Rkv.class);
        this.s = LLJJIJIIJIL(this, InterfaceC678630Qcs.class);
        this.f13810t = LLJJIJIIJIL(this, InterfaceC720490S7w.class);
        this.u = LLLLLZIL(this, C0S3S.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditToolbarViewModel.class);
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 35));
        this.x = LLLLLZIL(this, InterfaceC1378630ls2.class);
        this.y = LLLLLZIL(this, InterfaceC717520RyV.class);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 873));
        this.A = LLLLLZIL(this, C0S5B.class);
        this.B = LLLLLZIL(this, InterfaceC719000S2d.class);
        this.C = LLLLLZIL(this, InterfaceC711480Rol.class);
        this.D = LLLLLZIL(this, InterfaceC716750RxG.class);
        this.E = LLLLLZIL(this, C0S81.class);
        this.F = LLLLLZIL(this, C0S8E.class);
        this.G = LLLLLZIL(this, EditRedPacketApi.class);
        this.H = LLJJIJIIJIL(this, C0S80.class);
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 874));
        this.f13805J = LLLLLZIL(this, InterfaceC717540RyX.class);
        this.K = LLLLLZIL(this, EditSlideSlipBottomStickerApi.class);
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 876));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 878));
        this.f13806O = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1129));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1130));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1128));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1131));
        this.f13807X = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 877));
        this.f13808Y = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(357));
        this.Z = true;
        this.H0 = new CompositeDisposable();
        this.L0 = new C0S9C();
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 501));
        this.g1 = new C0GR3() { // from class: X.0S7r
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                C05CX c05cx = this.a.V0;
                if (c05cx != null && c05cx.getVisibility() == 0) {
                    return true;
                }
                return false;
            }
        };
        this.p1 = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(356));
        this.u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 881));
        this.v1 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(545));
        this.H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 872));
    }

    public final void LLLLLZL(C709730Rlw c709730Rlw) {
        NextStepType nextStepType;
        Creation creation;
        EditUiConfigSessionReference editUiConfigSessionReference;
        EditNextBtnConfig nextBtnConfig;
        EditActionHook actionHook;
        Function2<Object, Object, Unit> hook;
        EditComposerCompat editor;
        EditUiConfig uiConfig;
        EditNextBtnConfig nextBtnConfig2;
        EditActionHook actionHook2;
        VideoComposer oldEditor;
        UiConfig uiConfig2;
        NextBtnConfig nextBtnConfig3;
        ActionHook actionHook3;
        boolean zIsLogin;
        QuickPublishBtnConfig quickPublishBtnConfig;
        EditActionHook actionHook4;
        Function2<Object, Object, Unit> hook2;
        Activity activity;
        InterfaceC497690JWy accountService;
        InterfaceC497690JWy accountService2;
        if (VideoPublishEditModelExt.LJJIJIL(LLLLIILL())) {
            LLLIILIL().finish();
        } else if ((VideoPublishEditModelExt.LJJIL(LLLLIILL()) || LLLLIILL().isEditPageIMShare()) && (nextStepType = c709730Rlw.LIZLLL) != NextStepType.JUST_SAVE_IMAGE_TO_LOCAL && nextStepType != NextStepType.JUST_SAVE_VIDEO_TO_LOCAL) {
            C1G59.LJIILIIL(C1776250wDM.LIZIZ, "EditRootScene >>> im realGoNext");
            VideoPublishEditModel videoPublishEditModelLLLLIILL = LLLLIILL();
            Intrinsics.checkNotNullParameter(videoPublishEditModelLLLLIILL, "<this>");
            if (Intrinsics.areEqual("im_ecommerce_story", videoPublishEditModelLLLLIILL.getEditReportModel().getShootWay())) {
                C0S8H c0s8h = C0S8H.LIZ;
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C720470S7u c720470S7u = new C720470S7u((FragmentActivity) activityRequireActivity, LLLLIILL());
                c0s8h.getClass();
                C0S8H.LIZ(c720470S7u);
            } else if (LLLLIILL().isSendToMultiUser) {
                C0S8H c0s8h2 = C0S8H.LIZ;
                Activity activityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C0S8A c0s8a = new C0S8A((FragmentActivity) activityRequireActivity2, LLLLIILL(), Boolean.valueOf(c709730Rlw.LIZLLL.isPublish()), c709730Rlw.LIZJ);
                c0s8h2.getClass();
                C0S8H.LIZ(c0s8a);
            } else {
                C0S8H c0s8h3 = C0S8H.LIZ;
                Activity activityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C0S8A c0s8a2 = new C0S8A((FragmentActivity) activityRequireActivity3, LLLLIILL(), null, null);
                c0s8h3.getClass();
                C0S8H.LIZ(c0s8a2);
            }
        } else {
            NextStepType nextStepType2 = c709730Rlw.LIZLLL;
            if (nextStepType2 == NextStepType.JUST_SAVE_VIDEO_TO_LOCAL) {
                C0S8H c0s8h4 = C0S8H.LIZ;
                Activity activityRequireActivity4 = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C0S87 c0s87 = new C0S87((FragmentActivity) activityRequireActivity4, c709730Rlw.LIZJ, this.V0, this.W);
                c0s8h4.getClass();
                C0S8H.LIZ(c0s87);
                LLLLZIL();
            } else if (nextStepType2 == NextStepType.JUST_SAVE_IMAGE_TO_LOCAL) {
                C0S8H c0s8h5 = C0S8H.LIZ;
                Activity activityRequireActivity5 = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C720480S7v c720480S7v = new C720480S7v((FragmentActivity) activityRequireActivity5, c709730Rlw.LIZJ, this.V0, this.W);
                c0s8h5.getClass();
                C0S8H.LIZ(c720480S7v);
                LLLLZIL();
            } else if (nextStepType2 == NextStepType.SHORT_CUT_PUBLISH) {
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                boolean zIsLogin2 = false;
                if (interfaceC765020TsvLIZ != null && (accountService2 = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService2.isLogin();
                } else {
                    zIsLogin = false;
                }
                new C420420GTt(zIsLogin);
                if (!zIsLogin && (activity = getActivity()) != null) {
                    String string = activity.getString(R.string.__res_0x7f116b69);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Bundle bundle = new Bundle();
                    bundle.putString("login_title", string);
                    InterfaceC765020Tsv interfaceC765020TsvLIZ2 = C2268221DjV.LIZ();
                    if (interfaceC765020TsvLIZ2 != null && (accountService = interfaceC765020TsvLIZ2.getAccountService()) != null) {
                        zIsLogin2 = accountService.isLogin();
                    }
                    C420420GTt c420420GTt = new C420420GTt(zIsLogin2);
                    CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity, "video_edit_page", "click_shoot", bundle));
                    c420420GTt.LIZ();
                }
                if (zIsLogin) {
                    EditUiConfigSessionReference editUiConfigSessionReference2 = LLLLIILL().editUiConfig;
                    if (editUiConfigSessionReference2 != null && (quickPublishBtnConfig = editUiConfigSessionReference2.getQuickPublishBtnConfig()) != null && (actionHook4 = quickPublishBtnConfig.getActionHook()) != null && (hook2 = actionHook4.getHook()) != null) {
                        Activity activityRequireActivity6 = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(activityRequireActivity6, "requireActivity(...)");
                        hook2.invoke(activityRequireActivity6, c709730Rlw.LIZJ);
                    } else {
                        C0S8H c0s8h6 = C0S8H.LIZ;
                        Activity activityRequireActivity7 = requireActivity();
                        Intrinsics.checkNotNull(activityRequireActivity7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        C0S8D c0s8d = new C0S8D((FragmentActivity) activityRequireActivity7, c709730Rlw.LIZJ, LLLLIILL());
                        c0s8h6.getClass();
                        C0S8H.LIZ(c0s8d);
                        ((EditPerfMobHelper) this.u1.getValue()).LIZIZ("video_story_publish");
                    }
                }
            } else if (nextStepType2 == NextStepType.NORMAL_PUBLISH) {
                Creation creation2 = LLLLIILL().getCreation();
                if ((creation2 != null && (oldEditor = creation2.getOldEditor()) != null && (uiConfig2 = oldEditor.getUiConfig()) != null && (nextBtnConfig3 = uiConfig2.getNextBtnConfig()) != null && (actionHook3 = nextBtnConfig3.getActionHook()) != null && (hook = actionHook3.getHook()) != null) || (((creation = LLLLIILL().getCreation()) != null && (editor = creation.getEditor()) != null && (uiConfig = editor.getUiConfig()) != null && (nextBtnConfig2 = uiConfig.getNextBtnConfig()) != null && (actionHook2 = nextBtnConfig2.getActionHook()) != null && (hook = actionHook2.getHook()) != null) || ((editUiConfigSessionReference = LLLLIILL().editUiConfig) != null && (nextBtnConfig = editUiConfigSessionReference.getNextBtnConfig()) != null && (actionHook = nextBtnConfig.getActionHook()) != null && (hook = actionHook.getHook()) != null))) {
                    Activity activityRequireActivity8 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity8, "requireActivity(...)");
                    hook.invoke(activityRequireActivity8, c709730Rlw.LIZJ);
                } else {
                    c709730Rlw.LIZJ.putExtra("extra_perf_pre_page", "video_edit");
                    C0S8H c0s8h7 = C0S8H.LIZ;
                    boolean z = c709730Rlw.LIZ;
                    boolean z2 = c709730Rlw.LIZIZ;
                    Activity activityRequireActivity9 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity9, "requireActivity(...)");
                    C0S88 c0s88 = new C0S88(z, z2, activityRequireActivity9, c709730Rlw.LIZJ);
                    c0s8h7.getClass();
                    C0S8H.LIZ(c0s88);
                    ((EditPerfMobHelper) this.u1.getValue()).LIZIZ("video_publish");
                }
                VideoEditPageMobHelper.LJLJJL(LLLLIILL());
            }
        }
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(LLLLIILL().getEditContextModel().getCreationId(), LLLLIILL().getEditReportModel().getEnterFrom(), LLLLIILL().getEditReportModel().getShootWay(), LLLLIILL().getCommerceModel(), LLLLIILL().microAppModel, LLLLIILL().getPOIModel(), LLLLIILL().getEditReportModel().getNonCommerceAnchor(), "exit_edit");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0512  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 1346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.EditRootScene.onActivityCreated(android.os.Bundle):void");
    }

    public static Lazy LLJJIJIIJIL(EditRootScene editRootScene, Class clazz) {
        Intrinsics.checkNotNullParameter(editRootScene, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS542S0200000_17(editRootScene, (EditRootScene) clazz, (Class<Object>) 101));
    }

    public static Lazy LLLLLZIL(EditRootScene editRootScene, Class clazz) {
        Intrinsics.checkNotNullParameter(editRootScene, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS542S0200000_17(editRootScene, (EditRootScene) clazz, (Class<Object>) 102));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final boolean LLLLLLZZ(VideoPublishEditModel videoPublishEditModel, boolean z) {
        if (videoPublishEditModel != null && videoPublishEditModel.isEnableOptimizedRatioMask()) {
            return false;
        }
        C0SFV c0sfv = null;
        Object objLJII = getDiContainer().LJII(null, C0S7L.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        C0S7L c0s7l = (C0S7L) objLJII;
        C0SFV c0sfv2 = this.U;
        if (c0sfv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSizeProvider");
        } else {
            c0sfv = c0sfv2;
        }
        return c0s7l.Fj0(z, c0sfv);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AVPerformance.a.step("av_video_edit_first_frame", "EditRootScene#onViewCreatedStart");
        C1774640wAl.LIZ(view, new ALambdaS847S0100000_16(this, 1132));
        InterfaceC726790SWc interfaceC726790SWc = this.S;
        if (interfaceC726790SWc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureService");
            interfaceC726790SWc = null;
        }
        interfaceC726790SWc.LJ(new C2312821FYf(0, new AbstractC707590RiU() { // from class: X.0S7q
            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                EditStickerAdaptApi editStickerAdaptApiBg1 = this.a.Bg1();
                if (editStickerAdaptApiBg1 != null) {
                    editStickerAdaptApiBg1.LJJIJLIJ();
                    return true;
                }
                return true;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onUp(MotionEvent motionEvent) {
                C0SH6 c0sh6 = (C0SH6) this.a.L.getValue();
                if (c0sh6 != null && c0sh6.jj1()) {
                    return true;
                }
                return this instanceof C731880SgZ;
            }
        }));
    }

    public final boolean LLLLLLLLLL(IPluginService iPluginService, String str) {
        try {
            boolean zLoadLibrary = iPluginService.loadLibrary(str, "bytevc1enc10b");
            boolean zLoadLibrary2 = iPluginService.loadLibrary(str, "vebytevc1enc10bwrapper");
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, "bytevc1enc10b plugin load success pluginName:" + str + ", loadLibraryResult:" + zLoadLibrary + ", loadLibraryWrapperResult:" + zLoadLibrary2);
            if (!zLoadLibrary || !zLoadLibrary2) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.edi3", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, th);
            return false;
        }
    }

    public final boolean LLLLLLZ(IPluginService iPluginService, String str) {
        try {
            boolean zCheckPluginLoaded = iPluginService.checkPluginLoaded(str);
            ToolsLogBusiness.HDRSupport hDRSupport = ToolsLogBusiness.HDRSupport.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bytevc1enc10b plugin isLoadPlugin:");
            sb.append(zCheckPluginLoaded);
            ToolsLogUtil.e(hDRSupport, StringBuilderCache.release(sb));
            if (!zCheckPluginLoaded) {
                ThreadExtensionKt.LIZIZ(new ALambdaS146S1200000_17(iPluginService, str, this, 13));
                return true;
            }
            L1 = LLLLLLLLLL(iPluginService, str);
            return L1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.edi3", "lopluandlib", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, th);
            return false;
        }
    }

    public final void LLLZ(int i, Integer num) {
        Pair pair;
        List<StickerItemModel> list;
        int i2;
        int iLJJIJL;
        C0S1H c0s1h = (C0S1H) LLLIILIL().Ll().getValue();
        InfoStickerModel infoStickerModel = LLLLIILL().infoStickerModel;
        if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
            for (StickerItemModel stickerItemModel : list) {
                if (stickerItemModel.uiStartTime == 0 && ((i2 = stickerItemModel.uiEndTime) == 0 || (num != null && i2 == num.intValue()))) {
                    if (c0s1h != null) {
                        C715310Ruw.LIZLLL("EditRootScene#resetInfoStickerTimeRange", c0s1h, new ALambdaS121S0101000_17(stickerItemModel, i, 24));
                    }
                    stickerItemModel.uiEndTime = i;
                    if (c0s1h != null) {
                        iLJJIJL = c0s1h.LJJIJL(i);
                    } else {
                        iLJJIJL = 0;
                    }
                    stickerItemModel.endTime = iLJJIJL;
                }
            }
        }
        ArrayList<EffectPointModel> arrayList = LLLLIILL().mEffectList;
        if (arrayList != null) {
            Iterator<EffectPointModel> it = arrayList.iterator();
            while (it.hasNext()) {
                EffectPointModel next = it.next();
                int uiStartPoint = next.getUiStartPoint();
                int uiEndPoint = next.getUiEndPoint();
                if (uiStartPoint >= i) {
                    pair = new Pair(0, 0);
                } else {
                    pair = new Pair(Integer.valueOf(uiStartPoint), Integer.valueOf(Math.min(uiEndPoint, i)));
                }
                Object first = pair.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                next.setUiStartPoint(((Number) first).intValue());
                Object second = pair.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                next.setUiEndPoint(((Number) second).intValue());
                Object first2 = pair.first;
                Intrinsics.checkNotNullExpressionValue(first2, "first");
                next.setStartPoint(((Number) first2).intValue());
                Object second2 = pair.second;
                Intrinsics.checkNotNullExpressionValue(second2, "second");
                next.setEndPoint(((Number) second2).intValue());
            }
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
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

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        C0GX3 c0gx3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (StoryOptimizeSwitch.LIZLLL() && getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            View viewLIZ = C1FJO.LIZ(activity, R.layout.__res_0x7f0d2dcf, container);
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dcf, container, false);
            }
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dcf, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hf7);
        ComponentCallbacks2 activity2 = getActivity();
        if ((activity2 instanceof C0GX3) && (c0gx3 = (C0GX3) activity2) != null) {
            c0gx3.LJJLIL(this.g1);
        }
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C732490ShY c732490ShYLIZ = C0S5Y.LIZ(context, viewGroup2);
        Intrinsics.checkNotNullParameter(c732490ShYLIZ, "<set-?>");
        this.S = c732490ShYLIZ;
        return viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onActivityResult(int i, int i2, Intent intent) {
        String originImgPath;
        String strFirstPath;
        String string;
        C1112560ewt c1112560ewtLIZIZ;
        ArrayList<MediaItem> arrayList;
        Object objFirstOrNull;
        EpTemplate epTemplate;
        MergedTemplateItem mergedTemplateItem;
        if (i != 10001) {
            String mvTab = null;
            if (i != 12347) {
                if (i == 20012) {
                    LLLJL().A.setValue(new Triple<>(Integer.valueOf(i), Integer.valueOf(i2), intent));
                    boolean zYk1 = LLLL().Yk1();
                    EpTemplateWrapper epTemplateWrapper = LLLL().i;
                    if (epTemplateWrapper != null && (epTemplate = epTemplateWrapper.getEpTemplate()) != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null) {
                        string = Long.valueOf(mergedTemplateItem.getTemplateId()).toString();
                    } else {
                        string = null;
                    }
                    if (i2 == -1 && intent != null && (c1112560ewtLIZIZ = CutProcessInterface.LIZIZ(intent)) != null && (arrayList = c1112560ewtLIZIZ.LIZ) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList)) != null && C708720RkJ.LIZ != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - C708720RkJ.LIZ;
                        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(objFirstOrNull);
                        MvMobData mvMobData = LLLLIILL().mvMobData;
                        if (mvMobData != null) {
                            mvTab = mvMobData.getMvTab();
                        }
                        C432860GrR.LIZ(jCurrentTimeMillis, arrayListArrayListOf, string, mvTab, zYk1);
                        C708720RkJ.LIZ = 0L;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i2 != -1 || intent == null) {
                return;
            }
            C2268221DjV.LIZ().LJJIJIIJI();
            ImageTemplateActivityResult imageTemplateActivityResultLJIIIZ = CreativeImageTemplateService.LIZ.LJIIIZ(intent);
            if (imageTemplateActivityResultLJIIIZ == null) {
                return;
            }
            if (imageTemplateActivityResultLJIIIZ instanceof ImageTemplateActivityResult.ChangeTemplate) {
                ImageTemplateActivityResult.ChangeTemplate changeTemplate = (ImageTemplateActivityResult.ChangeTemplate) imageTemplateActivityResultLJIIIZ;
                if (changeTemplate.getOutputImgPath().length() == 0) {
                    return;
                }
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                VideoPublishEditModel videoPublishEditModelLLLLIILL = LLLLIILL();
                Intrinsics.checkNotNullParameter(videoPublishEditModelLLLLIILL, "<this>");
                videoPublishEditModelLLLLIILL.setImageTemplateModel(new ImageTemplateModel(changeTemplate.getImageTemplateId(), changeTemplate.getMediaId(), changeTemplate.getOriginImgPath(), string2, changeTemplate.getEditDataPath(), null));
                CanvasVideoData canvasVideoData = LLLLIILL().canvasVideoData;
                if (canvasVideoData != null) {
                    canvasVideoData.updateSourcePath(changeTemplate.getOutputImgPath());
                }
                CanvasVideoData canvasVideoData2 = LLLLIILL().canvasVideoData;
                if (canvasVideoData2 != null) {
                    canvasVideoData2.setUniqueImageTemplateId(string2);
                }
                LLLLIILL().singleImageCoverBitmapData = VideoPublishEditModelExt.LJ(LLLLIILL(), changeTemplate.getOutputImgPath());
                String outputImgPath = changeTemplate.getOutputImgPath();
                VEVideoEditor vEVideoEditorSA = LLLIILIL().sA();
                if (vEVideoEditorSA == null) {
                    return;
                }
                C715310Ruw.LIZLLL("replaceImage", vEVideoEditorSA.LJJ(), new ALambdaS68S1000000_17(outputImgPath, 13));
                return;
            }
            if (!(imageTemplateActivityResultLJIIIZ instanceof ImageTemplateActivityResult.ClearTemplate) || (originImgPath = ((ImageTemplateActivityResult.ClearTemplate) imageTemplateActivityResultLJIIIZ).getOriginImgPath()) == null) {
                return;
            }
            VideoPublishEditModel videoPublishEditModelLLLLIILL2 = LLLLIILL();
            Intrinsics.checkNotNullParameter(videoPublishEditModelLLLLIILL2, "<this>");
            videoPublishEditModelLLLLIILL2.setImageTemplateModel(null);
            CanvasVideoData canvasVideoData3 = LLLLIILL().canvasVideoData;
            if (canvasVideoData3 != null) {
                strFirstPath = canvasVideoData3.firstPath();
            } else {
                strFirstPath = null;
            }
            if (originImgPath.length() <= 0 || Intrinsics.areEqual(originImgPath, strFirstPath)) {
                return;
            }
            CanvasVideoData canvasVideoData4 = LLLLIILL().canvasVideoData;
            if (canvasVideoData4 != null) {
                canvasVideoData4.updateSourcePath(originImgPath);
            }
            LLLLIILL().singleImageCoverBitmapData = VideoPublishEditModelExt.LJ(LLLLIILL(), originImgPath);
            CanvasVideoData canvasVideoData5 = LLLLIILL().canvasVideoData;
            if (canvasVideoData5 != null) {
                canvasVideoData5.setUniqueImageTemplateId(null);
            }
            VEVideoEditor vEVideoEditorSA2 = LLLIILIL().sA();
            if (vEVideoEditorSA2 == null) {
                return;
            }
            C715310Ruw.LIZLLL("replaceImage", vEVideoEditorSA2.LJJ(), new ALambdaS68S1000000_17(originImgPath, 13));
            return;
        }
        ToolsLogUtil.d(C0RK6.LIZIZ, "Scan-Route", "return edit from search result");
        LLLIILIL().tc(true, false, true);
        if (getActivity() instanceof VEVideoPublishEditActivity) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AppCompatActivity) activity).findViewById(android.R.id.content).getRootView(), R.id.hhk).setVisibility(0);
        }
        CreativeMonitorExperiment.LJII("close_edit_reality_page", new ALambdaS491S0200000_18(intent, this, 281));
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

    public final void LLJZIJLIL(boolean z, boolean z2, ARunnableS353S0100000_17 successCallback, NextStepType nextStepType) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(nextStepType, "nextStepType");
        LLL(true, z, z2, successCallback, nextStepType, null, new EditRootScene$compileStickers$1(this), new AContinuationS303S0200000_17(this, NextStepType.NORMAL_PUBLISH, 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL(X.C0S1H r25, int r26, java.util.ArrayList<cn.everphoto.model.EpTemplate> r27, cn.everphoto.model.EpTemplate r28) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.EditRootScene.LLJJL(X.0S1H, int, java.util.ArrayList, cn.everphoto.model.EpTemplate):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // X.InterfaceC715670RvW
    public final void LLILZ(final String path, final int i, final int i2, final AVMusic aVMusic, final boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        LLLZI();
        Task.callInBackground(new Callable<Pair<Integer, AVMusicWaveBean>>() { // from class: X.0S7n
            @Override // java.util.concurrent.Callable
            public final Pair<Integer, AVMusicWaveBean> call() {
                C0S1H c0s1hLLLJIL = this.a.LLLJIL();
                if (c0s1hLLLJIL == null) {
                    return null;
                }
                Ref.IntRef intRef = new Ref.IntRef();
                C715310Ruw.LIZLLL("EditRootScene#onMvMusicChanged", c0s1hLLLJIL, new ALambdaS5S1102000_17(intRef, path, i, i2, 2));
                c0s1hLLLJIL.play();
                if (intRef.element >= 0 && z) {
                    return new Pair<>(Integer.valueOf(intRef.element), C0SH1.LIZ(path, true, null));
                }
                return new Pair<>(Integer.valueOf(intRef.element), null);
            }
        }).continueWith(new Continuation<Pair<Integer, AVMusicWaveBean>, Void>() { // from class: X.0S7l
            @Override // bolts.Continuation
            public final Void then(Task<Pair<Integer, AVMusicWaveBean>> task) {
                Object obj;
                EditRootScene editRootScene = this.a;
                InterfaceC679930Qey interfaceC679930Qey = editRootScene.V;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                editRootScene.V = null;
                if (task != null) {
                    Pair<Integer, AVMusicWaveBean> result = task.getResult();
                    if (!task.isFaulted() && !task.isCancelled() && result != null && (obj = result.first) != null && ((Number) obj).intValue() >= 0) {
                        if (this.a.LLJJIJIL(false)) {
                            CreativeStyleToastFactory.LIZJ(this.a.getApplicationContext(), this.a.getString(R.string.__res_0x7f116105));
                        }
                        AVMusicWaveBean aVMusicWaveBean = (AVMusicWaveBean) result.second;
                        C0S1H c0s1hLLLJIL = this.a.LLLJIL();
                        if (c0s1hLLLJIL != null) {
                            VideoPublishEditModel videoPublishEditModelLLLLIILL = this.a.LLLLIILL();
                            T value = this.a.LLLIILIL().Ll().getValue();
                            Intrinsics.checkNotNull(value);
                            videoPublishEditModelLLLLIILL.setVideoLength(((C0S1H) value).getDuration());
                            int duration = c0s1hLLLJIL.getDuration();
                            if (z) {
                                ((InterfaceC720390S7m) this.a.f13809m.getValue()).oA0(new C720990S9u(aVMusicWaveBean, aVMusic, 0, duration, this.a.LLLLIILL().getEditMusicModel().getEnableMusicLoop(), false, null, null, 224));
                            }
                            Activity activity = this.a.getActivity();
                            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            ((LiveData) ((EditEffectVideoModel) ViewModelProviders.of((FragmentActivity) activity).get(EditEffectVideoModel.class)).f.getValue()).setValue(Integer.valueOf(duration));
                            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                                MutableLiveData<C715290Ruu> mutableLiveDataZ31 = this.a.LLLIILIL().Z31();
                                mutableLiveDataZ31.setValue(C715290Ruu.LIZLLL(i));
                                mutableLiveDataZ31.setValue(C715290Ruu.LIZ());
                            }
                            this.a.LLLLIILLL().Z5(VideoPublishEditModelExt.LIZ(this.a.LLLLIILL(), path, aVMusic));
                        }
                    } else {
                        CreativeStyleToastFactory.LIZJ(this.a.getApplicationContext(), this.a.getString(R.string.__res_0x7f116104));
                        return null;
                    }
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLIL(boolean z, boolean z2, Runnable runnable, NextStepType nextStepType, Function1<? super C709730Rlw, Unit> function1) {
        float fLJL;
        ArrayList<AVChallenge> arrayList;
        Intent intent;
        AVChallenge aVChallenge;
        ChallengeCenter challengeCenter;
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("tool_performance_click_to_publish", "goNext");
        if (getActivity() == null) {
            return;
        }
        boolean booleanExtra = false;
        if (nextStepType.isPublish() && C0S8G.LIZ) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            C1G59.LJI(c1776250wDM, "DoubleGoPublishActivity VEVideoPublishEditActivity");
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "DoubleGoPublishActivity VEVideoPublishEditActivity");
            if (SettingsManager.getInstance().getBooleanValue("is_block_error_go_publish", false)) {
                C1G59.LJI(c1776250wDM, "BlockErrorGoPublish");
                return;
            }
        }
        if (nextStepType.isPublish()) {
            C0S8G.LIZ = true;
        }
        VideoPublishEditModel videoPublishEditModelLLLLIILL = LLLLIILL();
        InterfaceC716300RwX interfaceC716300RwXLLLIILIL = LLLIILIL();
        C0S1H c0s1hLLLJIL = LLLJIL();
        if (c0s1hLLLJIL != null) {
            fLJL = c0s1hLLLJIL.LJL();
        } else {
            fLJL = -1.0f;
        }
        VideoEditPageMobHelper.LJJLIIIJJI(videoPublishEditModelLLLLIILL, interfaceC716300RwXLLLIILIL, fLJL, "go_publish");
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        VideoPublishEditModel mModel = LLLLIILL();
        StickerChallengeManager stickerChallengeManager = this.T;
        if (stickerChallengeManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerChallengeManager");
            stickerChallengeManager = null;
        }
        StickerChallenge stickerChallenge = stickerChallengeManager.LIZIZ();
        AVNationalTask aVNationalTask = (AVNationalTask) ((C0S80) this.H.getValue()).Yk0().getValue();
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(stickerChallenge, "stickerChallenge");
        Intent intent2 = new Intent();
        intent2.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        Bundle extras = activityRequireActivity.getIntent().getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
        mModel.setMultiEditChallenges(mModel.getRecordChallenge());
        mModel.setMultiEditStickIds();
        mModel.setMultiEditStickerMention();
        mModel.setMultiEditBeautyMetadatas();
        mModel.setMultiEditCameraLensInfo();
        mModel.setMultiEditStickersInfo();
        mModel.getEditChallengeModel().setStickerChallenge(stickerChallenge);
        ChallengeCenter challengeCenter2 = mModel.getChallengeCenter();
        if (challengeCenter2 == null || (arrayList = challengeCenter2.getNonRedundantChallenges()) == null) {
            arrayList = new ArrayList<>();
        }
        mModel.getEditChallengeModel().setChallengeList(arrayList);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        mModel.music = aVMusic;
        if (aVMusic != null && (aVChallenge = aVMusic.challenge) != null && !arrayList.contains(aVChallenge) && (challengeCenter = mModel.getChallengeCenter()) != null) {
            challengeCenter.offerChallenge(IChallengeCenter.Type.MUSIC, IChallengeCenter.Status.SHOOT, aVChallenge);
        }
        if (aVNationalTask != null) {
            C754890Tca.LIZ(mModel, aVNationalTask);
        }
        C0TKI.LIZIZ(mModel, AnchorStage.ON_EDIT, "mix", null);
        VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(mModel);
        C702490RaG.LIZJ(C701730RXs.LIZJ(videoPublishEditModelMakeCopy), new C0TL4(videoPublishEditModelMakeCopy), Scene.EDIT, Scene.PUBLISH);
        Intrinsics.checkNotNull(videoPublishEditModelMakeCopy, "null cannot be cast to non-null type java.io.Serializable");
        intent2.putExtra("args", (Serializable) videoPublishEditModelMakeCopy);
        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoPublishActivity from new edit page  newOne = ");
        sb.append(videoPublishEditModelMakeCopy);
        C1G59.LIZJ(c1776250wDM2, StringBuilderCache.release(sb));
        intent2.putExtra("is_from_sys_share", z);
        intent2.putExtra("enter_record_from_other_platform", z2);
        intent2.putExtra("extra_enter_from_live", activityRequireActivity.getIntent().getBooleanExtra("extra_enter_from_live", false));
        intent2.putExtra("edit_publish_session_end_together", activityRequireActivity.getIntent().getBooleanExtra("edit_publish_session_end_together", false));
        if (nextStepType == NextStepType.SHORT_CUT_PUBLISH) {
            intent2.putExtra("new_comer_publish_story", nextStepType.getAsStory());
        }
        runnable.run();
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            booleanExtra = intent.getBooleanExtra("extra_enter_from_live", false);
        }
        C709730Rlw c709730Rlw = new C709730Rlw(z2, booleanExtra, intent2, nextStepType);
        if (nextStepType != NextStepType.JUST_SAVE_VIDEO_TO_LOCAL && nextStepType != NextStepType.JUST_SAVE_IMAGE_TO_LOCAL) {
            C2268221DjV.LIZ().getPublishService().LJ(LLLLIILL(), LLLJIL());
        }
        aVPerformance.step("tool_performance_click_to_publish", "goNextAction2");
        function1.invoke(c709730Rlw);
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

    public final void LLL(final boolean z, final boolean z2, final boolean z3, final Runnable successCallback, final NextStepType nextStepType, final Task task, final Function1 goNextAction, Continuation continuation) {
        boolean z4;
        boolean z5;
        Object obj;
        C05CX c05cx;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(nextStepType, "nextStepType");
        Intrinsics.checkNotNullParameter(goNextAction, "goNextAction");
        C1G59.LIZJ(C1776250wDM.LIZIZ, "VEVideoPublishEditActivity compileStickers");
        LLLIIIIL();
        Task taskCall = Task.call(new ACallableS404S0100000_17(this, 17));
        Intrinsics.checkNotNullExpressionValue(taskCall, "call(...)");
        NextStepType nextStepType2 = NextStepType.JUST_SAVE_VIDEO_TO_LOCAL;
        if (nextStepType != nextStepType2 && nextStepType != NextStepType.JUST_SAVE_IMAGE_TO_LOCAL) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (taskCall.isCompleted() && task == null) {
            z5 = false;
        } else {
            z5 = true;
        }
        Object obj2 = null;
        if (z4) {
            LLLLIILL().getSaveLocalModel().setStartLoadingTime(Long.valueOf(System.currentTimeMillis()));
            if (VideoPublishEditModelExtKt.LJJLIIIJLJLI(LLLLIILL()) && nextStepType == nextStepType2) {
                if (this.V0 != null) {
                    View view = getView();
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, this.V0);
                }
                Context sceneContext = getSceneContext();
                if (sceneContext != null) {
                    c05cx = new C05CX(sceneContext);
                } else {
                    c05cx = null;
                }
                this.V0 = c05cx;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                C05CX c05cx2 = this.V0;
                if (c05cx2 != null) {
                    c05cx2.setClickable(true);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05cx2, R.id._1s3_res_0x7f0ab4c0);
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c05cx2.getContext().getResources(), R.color.__res_0x7f061b74));
                    }
                    c05cx2.setBottomText(c05cx2.getContext().getString(R.string.__res_0x7f11737b));
                }
                View view2 = getView();
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view2).addView(this.V0, layoutParams);
                C05CX c05cx3 = this.V0;
                if (c05cx3 != null) {
                    c05cx3.setVisibility(0);
                }
            } else {
                LLLIILIL().Cp0(LLLLIILL().getQuickSaveType(), true);
                if (LLLLIILL().getSaveLocalModel().getNeedMockSuccess()) {
                    ((EditSaveLocalHelper) this.I.getValue()).LIZJ(LLLLIILL().getQuickSaveType(), this.W);
                }
            }
        } else if (z5 && !VideoPublishEditModelExt.LJJIL(LLLLIILL()) && nextStepType != NextStepType.SAVE_DRAFT_IN_BEGGING_FOR_STAY_EDIT) {
            LLLZI();
        }
        Map<String, Object> map = LLLLIILL().mutiData;
        if (map != null) {
            obj = map.get("from_long_press_panel");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            obj2 = obj;
        }
        if ((VideoPublishEditModelExt.LJJIL(LLLLIILL()) || LLLLIILL().isEditPageIMShare()) && !Intrinsics.areEqual(obj2, Boolean.TRUE) && !z4) {
            ((C0S6X) ServiceManager.get().getService(C0S6X.class)).LJI(getActivity(), LLLLIILL(), LLLLIILL().isSendToMultiUser);
        }
        if (task != null) {
            taskCall = taskCall.continueWithTask(new Continuation() { // from class: X.02fr
                @Override // bolts.Continuation
                public final Object then(Task task2) {
                    return task;
                }
            });
        }
        LLLZIL();
        if (continuation != null) {
            taskCall = taskCall.continueWithTask(continuation);
        }
        taskCall.continueWith(new Continuation() { // from class: X.0GpR
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                ArrayList<AVChallenge> arrayList;
                ChallengeModel challenge;
                List<AVChallenge> challengeList;
                AVChallenge aVChallenge;
                ChallengeCenter challengeCenter;
                EditRootScene editRootScene = this.a;
                InterfaceC679930Qey interfaceC679930Qey = editRootScene.V;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                IDraftSaveCallback iDraftSaveCallback = null;
                editRootScene.V = null;
                if (z) {
                    VideoPublishEditModel videoPublishEditModelLLLLIILL = this.a.LLLLIILL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[saveDraft]: save draft creation id = ");
                    sb.append(videoPublishEditModelLLLLIILL.getEditContextModel().getCreationId());
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    ChallengeCenter challengeCenter2 = videoPublishEditModelLLLLIILL.getChallengeCenter();
                    if (challengeCenter2 == null || (arrayList = challengeCenter2.getNonRedundantChallenges()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    AVMusic aVMusic = C701690RXo.LJ().LIZ;
                    if (aVMusic != null && (aVChallenge = aVMusic.challenge) != null && !arrayList.contains(aVChallenge) && (challengeCenter = videoPublishEditModelLLLLIILL.getChallengeCenter()) != null) {
                        challengeCenter.offerChallenge(IChallengeCenter.Type.MUSIC, IChallengeCenter.Status.SHOOT, aVChallenge);
                    }
                    if (C416000GCt.LIZ()) {
                        GlobalScope globalScope = GlobalScope.INSTANCE;
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                        BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new EditRootScene$saveDraft$2(videoPublishEditModelLLLLIILL, arrayList, null), 2, null);
                    } else {
                        AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(videoPublishEditModelLLLLIILL);
                        awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
                        if (awemeDraftLIZLLL.LJJIJ().getChallenge() == null) {
                            iDraftSaveCallback = null;
                            awemeDraftLIZLLL.LJJIJ().setChallenge(new ChallengeModel(null, null, null, new ArrayList(), new ArrayList()));
                            DraftMonitorLog.LIZIZ(" [saveDraft]:  draft.draftModel.challenge ");
                        }
                        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraftLIZLLL.LJJIJ();
                        if (awemeDraftModelLJJIJ != null && (challenge = awemeDraftModelLJJIJ.getChallenge()) != null && (challengeList = challenge.getChallengeList()) != null) {
                            challengeList.addAll(arrayList);
                        }
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                        DraftSaveFrom draftSaveFrom = DraftSaveFrom.EDIT_ROOT_SCENE;
                        Intrinsics.checkNotNull(awemeDraftLIZLLL);
                        draftServiceOld2.LIZ(draftSaveFrom, awemeDraftLIZLLL, true, iDraftSaveCallback);
                    }
                    if (this.a.getActivity() instanceof VEVideoPublishEditActivity) {
                        Activity activity = this.a.getActivity();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity");
                        ((VEVideoPublishEditActivity) activity).H4(true, false);
                    }
                    return iDraftSaveCallback;
                }
                try {
                    this.a.LLLLIL(z2, z3, successCallback, nextStepType, goNextAction);
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.EditRootScene$compileStickers$2", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                    throw th;
                }
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
