package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.AbstractC693120R0p;
import X.C0R1K;
import X.C0S1H;
import X.C0TXL;
import X.C1108450eqG;
import X.C1346730l2a;
import X.C1346910l2s;
import X.C1776250wDM;
import X.C1900810zSG;
import X.C1AL9;
import X.C1ALG;
import X.C1ALH;
import X.C1ALJ;
import X.C1AM1;
import X.C1AM3;
import X.C1AM8;
import X.C1AMJ;
import X.C1AML;
import X.C1ANJ;
import X.C1AO0;
import X.C1DRD;
import X.C1FTD;
import X.C1G59;
import X.C2181751AKc;
import X.C2181861AKn;
import X.C2268221DjV;
import X.C416000GCt;
import X.C420420GTt;
import X.C430240GnD;
import X.C693630R2o;
import X.C701690RXo;
import X.C702560RaN;
import X.C702680RaZ;
import X.C739390Ssg;
import X.C747830TFa;
import X.C748290TGu;
import X.C748930TJg;
import X.C750130TNw;
import X.C756580TfJ;
import X.InterfaceC2181971AKy;
import X.InterfaceC497690JWy;
import X.InterfaceC546680LPj;
import X.InterfaceC679930Qey;
import X.InterfaceC693040R0h;
import X.InterfaceC756550TfG;
import X.InterfaceC765020Tsv;
import Y.ACListenerS565S0100000_46;
import Y.ACallableS403S0100000_16;
import Y.AObjectS182S0100000_46;
import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.ss.com.vboost.Status;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEAIMatting;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEMattingBlendMode;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAIMatting;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.story.IAVStoryProxyService;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.DraftToCutModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel$startMusicStickPoint$1;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.LiveResponseModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.types.DiyCutModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageImportSceneBackgroundVideoCutProcessor;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageImportSceneNormalVideoCutProcessor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.InterceptEnterOldEditPage;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS0S1202001_46;
import kotlin.jvm.internal.ALambdaS12S0002000_46;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS33S0000100_35;
import kotlin.jvm.internal.ALambdaS33S0100001_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes42.dex */
public final class CutVideoRootScene extends AbstractC693120R0p implements BaseJediView, C1AL9, C1ALH, InterfaceC693040R0h {
    public static long u = -1;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 975));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 447));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 445));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 973));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 446));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 974));
    public CutVideoViewModel g;
    public VideoEditViewModel h;
    public CutVideoTitleBarViewModel i;
    public CutVideoBottomBarViewModel j;
    public CutVideoListViewModel k;
    public CutVideoEditViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public CutVideoPreviewViewModel f12385m;
    public long n;
    public final int o;
    public final ArrayList<ImportVideoInfo> p;
    public boolean q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public AVNationalTask f12386t;

    @Override // X.C1ALH
    public final LifecycleOwner LLIZLLLIL() {
        return this;
    }

    @Override // X.C1ALH
    public final void LLJILJILJ() {
        LLLII();
    }

    /* JADX WARN: Removed duplicated region for block: B:258:0x0549  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent LLJJL(android.content.Intent r84, boolean r85, X.C1AM8 r86) {
        /*
            Method dump skipped, instructions count: 2415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene.LLJJL(android.content.Intent, boolean, X.1AM8):android.content.Intent");
    }

    @Override // X.C1ALH
    public final void LJJLJ() {
        LLIFFJFJJ().LJJIL();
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

    @Override // X.C1ALH
    public final SurfaceView LJJI() {
        return ((C1AM1) this.a.getValue()).LLJJIJIL();
    }

    @Override // X.C1ALH
    public final long LJJJJIZL() {
        return LLIFFJFJJ().getMaxCutDuration();
    }

    @Override // X.C1ALH
    public final Pair<Long, Long> LJZ() {
        Pair<Long, Long> playBoundary = LLIFFJFJJ().getPlayBoundary();
        Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
        return playBoundary;
    }

    @Override // X.C1ALH
    public final int LLIIIZ() {
        CutVideoEditViewModel cutVideoEditViewModel = this.l;
        if (cutVideoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel = null;
        }
        return cutVideoEditViewModel.a;
    }

    @Override // X.InterfaceC693040R0h
    public final float LLJILJIL() {
        return LLIFFJFJJ().getSelectedTime();
    }

    @Override // X.C1ALH
    public final Context LLJJIJI() {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return activity;
    }

    public final CutVideoMultiBottomScene LLJLLIL() {
        return (CutVideoMultiBottomScene) this.d.getValue();
    }

    public final VECutVideoPresenter LLJLLL() {
        return (VECutVideoPresenter) this.f.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // X.C1AL9
    public final int LJJIZ() {
        return ((C1AM1) this.a.getValue()).LLJJIJIL().getMeasuredWidth();
    }

    @Override // X.C1AL9
    public final int LJJJJ() {
        return ((C1AM1) this.a.getValue()).LLJJIJIL().getMeasuredHeight();
    }

    public final boolean LLL() {
        CutVideoViewModel cutVideoViewModel = this.g;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1() && LLJLLIL().LLJLIL()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onAttach() {
        super.onAttach();
        VECutVideoPresenter vECutVideoPresenterLLJLLL = LLJLLL();
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        vECutVideoPresenterLLJLLL.LIZIZ((FragmentActivity) activityRequireActivity);
    }

    @Override // X.C1ALH
    public final void LJI() {
        CutVideoViewModel cutVideoViewModel = this.g;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            LLJLLIL().LLJJJIL().getClass();
        } else {
            ((CutVideoSingleBottomScene) this.c.getValue()).LLJJIJIIJIL().getClass();
        }
        CreativeMonitorExperiment.LJII("tool_performance_video_clip_first_frame", new ALambdaS930S0100000_46(this, 751));
    }

    @Override // X.C1AL9
    public final InterfaceC2181971AKy LLIFFJFJJ() {
        CutVideoViewModel cutVideoViewModel = this.g;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            return LLJLLIL().LLJJJIL().LLJJIJIL();
        }
        return ((CutVideoSingleBottomScene) this.c.getValue()).LLJJIJIIJIL().LLJJIJIL();
    }

    @Override // X.C1ALH
    public final void LLIIZ() {
        C1AM3 c1am3;
        CutVideoViewModel cutVideoViewModel = this.g;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1() && (c1am3 = LLJLLIL().a) != null) {
            StickPointVideoPresenter stickPointVideoPresenter = c1am3.LIZJ;
            stickPointVideoPresenter.LJ = -1;
            stickPointVideoPresenter.LJFF = -1;
            C1ALJ c1alj = c1am3.LIZIZ;
            if (c1alj != null) {
                c1alj.LIZ(false);
            }
        }
    }

    public final AVMusic LLJLIL() {
        C1AM3 c1am3;
        CutVideoViewModel cutVideoViewModel = this.g;
        C1AML c1aml = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (!cutVideoViewModel.fl1()) {
            return null;
        }
        CutVideoMultiBottomScene cutVideoMultiBottomSceneLLJLLIL = LLJLLIL();
        if (!cutVideoMultiBottomSceneLLJLLIL.LLJLIL() || (c1am3 = cutVideoMultiBottomSceneLLJLLIL.a) == null) {
            return null;
        }
        C1AML c1aml2 = c1am3.LIZ;
        if (c1aml2 != null) {
            c1aml = c1aml2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
        }
        return c1aml.getCurSelectMusic();
    }

    public final boolean LLJZIJLIL() {
        CutVideoViewModel cutVideoViewModel = this.g;
        String filePath = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.dl1().LJIIZILJ) {
            CutVideoViewModel cutVideoViewModel2 = this.g;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel2 = null;
            }
            LiveModel liveModel = cutVideoViewModel2.dl1().LJIILJJIL;
            if (liveModel != null) {
                filePath = liveModel.getFilePath();
            }
            if (FileUtils.LIZJ(filePath)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public CutVideoRootScene() {
        String str = ShortVideoConfig.LJJIIZI;
        this.o = 3600000;
        this.p = new ArrayList<>();
    }

    public final void LLLII() {
        CutVideoViewModel cutVideoViewModel = this.g;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.dl1().LJIILJJIL != null) {
            LiveModel liveModel = cutVideoViewModel.dl1().LJIILJJIL;
            Intrinsics.checkNotNull(liveModel);
            if (C748290TGu.LIZJ(liveModel)) {
                LiveResponseModel liveResponseModel = new LiveResponseModel();
                liveResponseModel.setCode(1);
                liveResponseModel.setType("highlight");
                liveResponseModel.setStatus("back");
                Intent intent = new Intent();
                intent.putExtra("live_highlight_responce", liveResponseModel);
                Activity activity = getActivity();
                if (activity != null) {
                    activity.setResult(9, intent);
                }
            }
        }
        Activity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final void LLJJJIL() {
        CutVideoViewModel cutVideoViewModel = this.g;
        VideoEditViewModel videoEditViewModel = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            CutVideoMultiBottomScene cutVideoMultiBottomSceneLLJLLIL = LLJLLIL();
            C2181861AKn c2181861AKn = cutVideoMultiBottomSceneLLJLLIL.LLJJL().a;
            if (c2181861AKn != null && c2181861AKn.LLLLLJIL().size() == 0) {
                Activity activity = cutVideoMultiBottomSceneLLJLLIL.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                C1AM3 c1am3 = cutVideoMultiBottomSceneLLJLLIL.a;
                if (c1am3 != null) {
                    C701690RXo.LJ().LJI(c1am3.LJII, false);
                    return;
                }
                return;
            }
            Activity activity2 = cutVideoMultiBottomSceneLLJLLIL.getActivity();
            if (activity2 == null) {
                return;
            }
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = activity2.getString(R.string.__res_0x7f117320);
            c1drd.LIZ(activity2.getString(R.string.__res_0x7f115eb8), new ACListenerS565S0100000_46(cutVideoMultiBottomSceneLLJLLIL, 10));
            c1drd.LIZIZ(activity2.getString(R.string.__res_0x7f113616), new ACListenerS565S0100000_46(cutVideoMultiBottomSceneLLJLLIL, 11));
            CreativeStyleDialogFactory.LIZ(activity2, 1202, c1drd).show();
            VideoEditViewModel videoEditViewModel2 = cutVideoMultiBottomSceneLLJLLIL.e;
            if (videoEditViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            } else {
                videoEditViewModel = videoEditViewModel2;
            }
            StickPointMobEventHelper.LJIIIIZZ("exit_clip_popup_show", videoEditViewModel.bl1(), cutVideoMultiBottomSceneLLJLLIL.LLJLIL());
            return;
        }
        LLLII();
    }

    public final void LLLFF() {
        CutVideoViewModel cutVideoViewModel = this.g;
        CutVideoPreviewViewModel cutVideoPreviewViewModel = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (!cutVideoViewModel.fl1()) {
            VideoEditViewModel videoEditViewModel = this.h;
            if (videoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel = null;
            }
            int i = videoEditViewModel.bl1().get(0).g;
            VideoEditViewModel videoEditViewModel2 = this.h;
            if (videoEditViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel2 = null;
            }
            int iMin = Math.min(i, videoEditViewModel2.bl1().get(0).h);
            VideoEditViewModel videoEditViewModel3 = this.h;
            if (videoEditViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel3 = null;
            }
            int i2 = videoEditViewModel3.bl1().get(0).g;
            VideoEditViewModel videoEditViewModel4 = this.h;
            if (videoEditViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel4 = null;
            }
            int iMax = Math.max(i2, videoEditViewModel4.bl1().get(0).h);
            CutVideoPreviewViewModel cutVideoPreviewViewModel2 = this.f12385m;
            if (cutVideoPreviewViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            } else {
                cutVideoPreviewViewModel = cutVideoPreviewViewModel2;
            }
            cutVideoPreviewViewModel.getClass();
            cutVideoPreviewViewModel.setState(new ALambdaS12S0002000_46(iMin, iMax, 2));
        }
    }

    @Override // X.C1AL9
    public final void LJLLLLLL(C1AM3 controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        ((C1AM1) this.a.getValue()).a = controller;
    }

    @Override // X.C1ALH
    public final void LJJLIIIJILLIZJL(C0S1H c0s1h) {
        CutVideoViewModel cutVideoViewModel = this.g;
        CutVideoPreviewViewModel cutVideoPreviewViewModel = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            CutVideoMultiBottomScene cutVideoMultiBottomSceneLLJLLIL = LLJLLIL();
            final C1AM3 c1am3 = cutVideoMultiBottomSceneLLJLLIL.a;
            if (c1am3 != null) {
                c1am3.LIZJ.LIZ = c0s1h;
                c1am3.LJFF.LIZ = c0s1h;
                c1am3.LJIIIIZZ();
                String str = C1900810zSG.LIZ;
                C1ALJ c1alj = c1am3.LIZIZ;
                if (c1alj != null) {
                    c1alj.LIZ(c1am3.LJIIJ());
                }
                C1AMJ c1amj = c1am3.LJ;
                if (c1amj != null) {
                    c1amj.LJJ(c1am3.LJIIJ(), false);
                }
                c1am3.LIZJ.LJIIL(new InterfaceC546680LPj() { // from class: X.1AMB
                    @Override // X.InterfaceC546680LPj
                    public final void onFailed() {
                    }

                    @Override // X.InterfaceC546680LPj
                    public final void LIZ(int i) {
                        if (c1am3.LJIIJ()) {
                            C1AM3 c1am32 = c1am3;
                            if (c1am32.LIZLLL != null) {
                                CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = c1am32.LJIJI;
                                CutVideoViewModel cutVideoViewModel2 = null;
                                if (cutVideoStickerPointMusicViewModel == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                                    cutVideoStickerPointMusicViewModel = null;
                                }
                                CutVideoViewModel cutVideoViewModel3 = c1am3.LJJ;
                                if (cutVideoViewModel3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                                    cutVideoViewModel3 = null;
                                }
                                int i2 = cutVideoViewModel3.dl1().LJIL;
                                CutVideoViewModel cutVideoViewModel4 = c1am3.LJJ;
                                if (cutVideoViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                                } else {
                                    cutVideoViewModel2 = cutVideoViewModel4;
                                }
                                boolean z = cutVideoViewModel2.dl1().LJJ;
                                cutVideoStickerPointMusicViewModel.getClass();
                                cutVideoStickerPointMusicViewModel.setState(new CutVideoStickerPointMusicViewModel$startMusicStickPoint$1(false, i2, z));
                                return;
                            }
                        }
                        c1am3.LIZJ.LJII();
                        if (c1am3.LJIIJ()) {
                            c1am3.LIZJ.LJIIIIZZ(0L);
                        } else {
                            c1am3.LIZJ.LJIIIIZZ(r0.LJIILL);
                        }
                    }
                }, false);
                StickPointMobEventHelper.LJII(c1am3.LJII());
            }
            CutVideoPreviewViewModel cutVideoPreviewViewModel2 = cutVideoMultiBottomSceneLLJLLIL.i;
            if (cutVideoPreviewViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            } else {
                cutVideoPreviewViewModel = cutVideoPreviewViewModel2;
            }
            cutVideoPreviewViewModel.getClass();
            cutVideoPreviewViewModel.setState(AFLambdaS405S0000000_46.get$arr$(270));
        }
    }

    public final void LLJJIJIL(Bundle bundle) {
        if (bundle != null && !Intrinsics.areEqual(bundle.getString("uid"), C2268221DjV.LIZ().getAccountService().getCurUser().getUid())) {
            Context contextLLJJIJI = LLJJIJI();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = LLJJIJI().getString(R.string.__res_0x7f110823);
            c1drd.LIZIZ(LLJJIJI().getString(R.string.__res_0x7f110824), null);
            CreativeStyleDialogFactory.LIZ(contextLLJJIJI, 1205, c1drd).show();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.h = (VideoEditViewModel) ViewModelProviders.of((FragmentActivity) activity).get(VideoEditViewModel.class);
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ViewModelProviders.of((FragmentActivity) activity2).get(CutMultiVideoViewModel.class);
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity3).LIZ(CutVideoTitleBarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.i = (CutVideoTitleBarViewModel) jediViewModelLIZ;
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity4).LIZ(CutVideoBottomBarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.j = (CutVideoBottomBarViewModel) jediViewModelLIZ2;
        Activity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ3 = C1AO0.LIZ((FragmentActivity) activity5).LIZ(CutVideoListViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
        this.k = (CutVideoListViewModel) jediViewModelLIZ3;
        Activity activity6 = getActivity();
        Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ4 = C1AO0.LIZ((FragmentActivity) activity6).LIZ(CutVideoEditViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ4, "get(...)");
        this.l = (CutVideoEditViewModel) jediViewModelLIZ4;
        Activity activity7 = getActivity();
        Intrinsics.checkNotNull(activity7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ5 = C1AO0.LIZ((FragmentActivity) activity7).LIZ(CutVideoPreviewViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ5, "get(...)");
        this.f12385m = (CutVideoPreviewViewModel) jediViewModelLIZ5;
        CutVideoViewModel cutVideoViewModel = this.g;
        CutVideoEditViewModel cutVideoEditViewModel = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        subscribeEvent(cutVideoViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoState) obj).getQuitEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS955S0100000_18(this, 2));
        CutVideoViewModel cutVideoViewModel2 = this.g;
        if (cutVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel2 = null;
        }
        subscribeEvent(cutVideoViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoState) obj).getNextEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, NitaOptAB.OPEN_ALL));
        VideoEditViewModel videoEditViewModel = this.h;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        videoEditViewModel.r.observe(this, new AObjectS182S0100000_46(this, 218));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel = this.j;
        if (cutVideoBottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene$initObserver$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getSelectTime();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 128));
        CutVideoEditViewModel cutVideoEditViewModel2 = this.l;
        if (cutVideoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
        } else {
            cutVideoEditViewModel = cutVideoEditViewModel2;
        }
        selectNonNullSubscribe(cutVideoEditViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene$initObserver$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoEditState) obj).isEditVideoLength();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 129));
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene$compile$1] */
    public final void LLJJJ(final boolean z) {
        long j;
        boolean zLIZLLL;
        boolean z2;
        boolean z3;
        VideoSegment videoSegment;
        Activity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            return;
        }
        long jLIZ = 0;
        if (LLJLLL().LJ() + 5 < 0) {
            CreativeStyleToastFactory.LIZJ(getActivity(), getString(R.string.__res_0x7f11b725, Long.valueOf(0 / 1000)));
            CutVideoTitleBarViewModel cutVideoTitleBarViewModel = this.i;
            if (cutVideoTitleBarViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
                cutVideoTitleBarViewModel = null;
            }
            cutVideoTitleBarViewModel.cl1(true);
            return;
        }
        if (LLJLLL().LJ() > this.o) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("compile failed,duration=");
            sb.append(LLJLLL().LJ());
            sb.append(",maxEncodeDuration=");
            sb.append(this.o);
            C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
            CreativeStyleToastFactory.LIZJ(getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f115eab));
            CutVideoTitleBarViewModel cutVideoTitleBarViewModel2 = this.i;
            if (cutVideoTitleBarViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
                cutVideoTitleBarViewModel2 = null;
            }
            cutVideoTitleBarViewModel2.cl1(true);
            return;
        }
        CreativeMonitorExperiment.LJ("import_transcoding_start");
        final Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        CutVideoEditViewModel cutVideoEditViewModel = this.l;
        if (cutVideoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel = null;
        }
        if (cutVideoEditViewModel.a != 1) {
            CutVideoListViewModel cutVideoListViewModel = this.k;
            if (cutVideoListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                cutVideoListViewModel = null;
            }
            int i = cutVideoListViewModel.b;
            VECutVideoPresenter vECutVideoPresenterLLJLLL = LLJLLL();
            VideoEditViewModel videoEditViewModel = this.h;
            if (videoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel = null;
            }
            VECutVideoPresenter.LJIIJJI(vECutVideoPresenterLLJLLL, i, videoEditViewModel.fl1().get(i).k, 0.0f, 0.0f, 0, 0, 120);
        }
        final VECutVideoPresenter vECutVideoPresenterLLJLLL2 = LLJLLL();
        CutVideoViewModel cutVideoViewModel = this.g;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        final ?? r8 = new InterfaceC756550TfG() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene$compile$1
            public InterfaceC679930Qey LIZ;

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileDone() {
                String creationId;
                String creationId2;
                String path;
                String path2;
                File fileKP;
                File fileVJ;
                String path3;
                String path4;
                File fileJH;
                File fileWG;
                CutVideoTitleBarViewModel cutVideoTitleBarViewModel3 = this.LIZIZ.i;
                CutVideoListViewModel cutVideoListViewModel2 = null;
                if (cutVideoTitleBarViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
                    cutVideoTitleBarViewModel3 = null;
                }
                cutVideoTitleBarViewModel3.cl1(true);
                InterfaceC679930Qey interfaceC679930Qey = this.LIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                CutVideoRootScene cutVideoRootScene = this.LIZIZ;
                boolean z4 = cutVideoRootScene.q;
                boolean z5 = z;
                CutVideoViewModel cutVideoViewModel2 = cutVideoRootScene.g;
                if (cutVideoViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                    cutVideoViewModel2 = null;
                }
                C1AM8 c1am8Dl1 = cutVideoViewModel2.dl1();
                if (c1am8Dl1.LJIIJ) {
                    Activity activity2 = cutVideoRootScene.getActivity();
                    if (activity2 != null) {
                        CutVideoViewModel cutVideoViewModel3 = cutVideoRootScene.g;
                        if (cutVideoViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                            cutVideoViewModel3 = null;
                        }
                        Workspace workspace = cutVideoViewModel3.dl1().LJII;
                        Intent intent = new Intent();
                        if (workspace != null && (fileWG = workspace.a.wG()) != null) {
                            path3 = fileWG.getPath();
                        } else {
                            path3 = null;
                        }
                        intent.putExtra("videoPath", path3);
                        if (workspace != null && (fileJH = workspace.a.JH()) != null) {
                            path4 = fileJH.getPath();
                        } else {
                            path4 = null;
                        }
                        intent.putExtra("audioPath", path4);
                        VideoEditViewModel videoEditViewModel2 = cutVideoRootScene.h;
                        if (videoEditViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel2 = null;
                        }
                        List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
                        CutVideoListViewModel cutVideoListViewModel3 = cutVideoRootScene.k;
                        if (cutVideoListViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                        } else {
                            cutVideoListViewModel2 = cutVideoListViewModel3;
                        }
                        intent.putExtra("videoOriginPath", listBl1.get(cutVideoListViewModel2.b).LJI(false));
                        activity2.setResult(-1, intent);
                        activity2.finish();
                    }
                } else if (c1am8Dl1.LJIIJJI != null) {
                    Activity activity3 = cutVideoRootScene.getActivity();
                    if (activity3 != null) {
                        CutVideoViewModel cutVideoViewModel4 = cutVideoRootScene.g;
                        if (cutVideoViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                            cutVideoViewModel4 = null;
                        }
                        Workspace workspace2 = cutVideoViewModel4.dl1().LJII;
                        Intent intent2 = new Intent();
                        if (workspace2 != null && (fileVJ = workspace2.a.vJ()) != null) {
                            path = fileVJ.getPath();
                        } else {
                            path = null;
                        }
                        intent2.putExtra("videoPath", path);
                        if (workspace2 != null && (fileKP = workspace2.a.KP()) != null) {
                            path2 = fileKP.getPath();
                        } else {
                            path2 = null;
                        }
                        intent2.putExtra("audioPath", path2);
                        VideoEditViewModel videoEditViewModel3 = cutVideoRootScene.h;
                        if (videoEditViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel3 = null;
                        }
                        List<VideoSegment> listBl12 = videoEditViewModel3.bl1();
                        CutVideoListViewModel cutVideoListViewModel4 = cutVideoRootScene.k;
                        if (cutVideoListViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                        } else {
                            cutVideoListViewModel2 = cutVideoListViewModel4;
                        }
                        VideoSegment videoSegment2 = listBl12.get(cutVideoListViewModel2.b);
                        intent2.putExtra("videoOriginPath", videoSegment2.LJI(false));
                        intent2.putExtra("startTime", videoSegment2.LJIIIIZZ());
                        activity3.setResult(-1, intent2);
                        activity3.finish();
                    }
                } else {
                    Intent intent3 = cutVideoRootScene.requireActivity().getIntent();
                    Intent intentLLJJL = cutVideoRootScene.LLJJL(intent3, z4, c1am8Dl1);
                    if (!z5 && cutVideoRootScene.LLJZIJLIL()) {
                        Serializable serializableExtra = intent3.getSerializableExtra("draft_to_cut_model");
                        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.cut.DraftToCutModel");
                        DraftToCutModel draftToCutModel = (DraftToCutModel) serializableExtra;
                        POIModel poiModel = draftToCutModel.getPoiModel();
                        if (!(poiModel instanceof Parcelable)) {
                            poiModel = null;
                        }
                        intentLLJJL.putExtra("poi_struct_in_tools_line", (Parcelable) poiModel);
                        intentLLJJL.putExtra("default_select_sticker_poi", draftToCutModel.getDefaultSelectStickerPoi());
                        intentLLJJL.putExtra("videoCoverStartTm", 0);
                        C702680RaZ.LJII(intentLLJJL, draftToCutModel.getCommerceModel());
                        EditPermissionModel editPermissionModel = new EditPermissionModel();
                        editPermissionModel.setCommentSetting(draftToCutModel.getCommentSetting());
                        editPermissionModel.setAllowDownloadSetting(draftToCutModel.getAllowDownloadSetting());
                        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.DRAFT_CUT_RESULT_NEED_REPORT;
                        CutVideoViewModel cutVideoViewModel5 = cutVideoRootScene.g;
                        if (cutVideoViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                            cutVideoViewModel5 = null;
                        }
                        EditContextModel editContextModel = cutVideoViewModel5.dl1().LJJIII;
                        if (editContextModel == null || (creationId = editContextModel.getCreationId()) == null) {
                            creationId = "";
                        }
                        C748930TJg.LJIIJ(draftToCutModel.isPrivate(), new C1FTD(awemePermissionModifierTag, creationId, null), editPermissionModel);
                        C747830TFa.LIZ(draftToCutModel.isPrivate());
                        C702560RaN.LJJIII(intentLLJJL, editPermissionModel);
                        EditChallengeModel editChallengeModel = new EditChallengeModel();
                        List<AVChallenge> challenges = draftToCutModel.getChallenges();
                        if (challenges == null) {
                            challenges = new ArrayList<>();
                        }
                        editChallengeModel.setChallengeList(challenges);
                        editChallengeModel.setStickerChallenge(draftToCutModel.getStickerChallenge());
                        C702560RaN.LJIJJ(intentLLJJL, editChallengeModel);
                        VideoPublishEditModel videoPublishEditModelLJIIIIZZ = C750130TNw.LJIIIIZZ(intentLLJJL);
                        videoPublishEditModelLJIIIIZZ.setNewVersion(3);
                        EditPreviewInfo editPreviewInfo = (EditPreviewInfo) intentLLJJL.getParcelableExtra("extra_edit_preview_info");
                        if (editPreviewInfo != null) {
                            videoPublishEditModelLJIIIIZZ.getTranscodingModel().setOutputHeight(editPreviewInfo.getVideoList().get(0).getVideoFileInfo().getHeight());
                            videoPublishEditModelLJIIIIZZ.getTranscodingModel().setOutputWidth(editPreviewInfo.getVideoList().get(0).getVideoFileInfo().getWidth());
                            videoPublishEditModelLJIIIIZZ.mVideoCanvasHeight = videoPublishEditModelLJIIIIZZ.getTranscodingModel().getOutputHeight();
                            videoPublishEditModelLJIIIIZZ.mVideoCanvasWidth = videoPublishEditModelLJIIIIZZ.getTranscodingModel().getOutputWidth();
                            if (editPreviewInfo.getVideoList().get(0).getVideoCutInfo() != null) {
                                VideoCutInfo videoCutInfo = editPreviewInfo.getVideoList().get(0).getVideoCutInfo();
                                Intrinsics.checkNotNull(videoCutInfo);
                                long end = videoCutInfo.getEnd();
                                VideoCutInfo videoCutInfo2 = editPreviewInfo.getVideoList().get(0).getVideoCutInfo();
                                Intrinsics.checkNotNull(videoCutInfo2);
                                float start = end - videoCutInfo2.getStart();
                                VideoCutInfo videoCutInfo3 = editPreviewInfo.getVideoList().get(0).getVideoCutInfo();
                                Intrinsics.checkNotNull(videoCutInfo3);
                                videoPublishEditModelLJIIIIZZ.setVideoLength((int) (start / videoCutInfo3.getSpeed()));
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onResultFinish]: save draft creation id = ");
                        EditContextModel editContextModel2 = c1am8Dl1.LJJIII;
                        if (editContextModel2 != null) {
                            creationId2 = editContextModel2.getCreationId();
                        } else {
                            creationId2 = null;
                        }
                        sb2.append(creationId2);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                        if (C416000GCt.LIZ()) {
                            GlobalScope globalScope = GlobalScope.INSTANCE;
                            C2268221DjV.LIZ().LJJIIZ();
                            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                            BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new CutVideoRootScene$onResultFinish$1(videoPublishEditModelLJIIIIZZ, null), 2, null);
                        } else {
                            AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(videoPublishEditModelLJIIIIZZ);
                            awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
                            C2268221DjV.LIZ().LJJIIZ();
                            DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                            DraftSaveFrom draftSaveFrom = DraftSaveFrom.LIVE;
                            Intrinsics.checkNotNull(awemeDraftLIZLLL);
                            draftServiceOld2.LIZ(draftSaveFrom, awemeDraftLIZLLL, true, null);
                        }
                        CutVideoRootScene.u = -1L;
                        cutVideoRootScene.LLJJJIL();
                    } else {
                        Intrinsics.checkNotNull(intent3);
                        String enterFrom = C702680RaZ.LIZIZ(intent3).getEnterFrom();
                        CutVideoViewModel cutVideoViewModel6 = cutVideoRootScene.g;
                        if (cutVideoViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                            cutVideoViewModel6 = null;
                        }
                        if (!cutVideoViewModel6.el1() && !TextUtils.equals(enterFrom, "from_chat")) {
                            CutVideoViewModel cutVideoViewModel7 = cutVideoRootScene.g;
                            if (cutVideoViewModel7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                                cutVideoViewModel7 = null;
                            }
                            if (cutVideoViewModel7.dl1().LJIILLIIL) {
                                intentLLJJL.putExtra("extra_request_code", 8);
                                if (InterceptEnterOldEditPage.LIZ("CutVideoRootScene#onResultFinish")) {
                                    VEVideoPublishEditActivity.g5(cutVideoRootScene.requireActivity(), intentLLJJL);
                                    Lazy lazy = EnterOldEditPageMarker.LIZ;
                                    EnterOldEditPageMarker.LIZLLL(new ALambdaS902S0100000_18(cutVideoRootScene, 93), "CutVideoRootScene#onResultFinish", new IllegalAccessException("startVideoEditActivityForResult"));
                                }
                            } else {
                                int intExtra = intentLLJJL.getIntExtra("shoot_mode", -1);
                                if (intExtra != 4 && intExtra != 6 && intExtra != 7) {
                                    if (InterceptEnterOldEditPage.LIZ("CutVideoRootScene#onResultFinish")) {
                                        VEVideoPublishEditActivity.f5(cutVideoRootScene.requireActivity(), intentLLJJL);
                                        Lazy lazy2 = EnterOldEditPageMarker.LIZ;
                                        EnterOldEditPageMarker.LIZJ("CutVideoRootScene#onResultFinish", new IllegalAccessException("startVideoEditActivity"));
                                    }
                                } else if (ServiceManager.get().getService(IAVStoryProxyService.class) != null) {
                                    ((IAVStoryProxyService) ServiceManager.get().getService(IAVStoryProxyService.class)).startStoryEditActivity(cutVideoRootScene.requireActivity(), intentLLJJL);
                                }
                            }
                        } else {
                            if (TextUtils.equals(enterFrom, "from_chat")) {
                                intentLLJJL.putExtra("extra_request_code", 4);
                            }
                            int intExtra2 = intentLLJJL.getIntExtra("shoot_mode", -1);
                            if (intExtra2 != 4 && intExtra2 != 6 && intExtra2 != 7) {
                                if (InterceptEnterOldEditPage.LIZ("CutVideoRootScene#onResultFinish")) {
                                    VEVideoPublishEditActivity.g5(cutVideoRootScene.requireActivity(), intentLLJJL);
                                    Lazy lazy3 = EnterOldEditPageMarker.LIZ;
                                    EnterOldEditPageMarker.LIZLLL(new ALambdaS143S1100000_18(cutVideoRootScene, enterFrom, 11), "CutVideoRootScene#onResultFinish", new IllegalAccessException("startVideoEditActivityForResult"));
                                }
                            } else if (ServiceManager.get().getService(IAVStoryProxyService.class) != null) {
                                ((IAVStoryProxyService) ServiceManager.get().getService(IAVStoryProxyService.class)).startStoryEditActivity(cutVideoRootScene.requireActivity(), intentLLJJL);
                            }
                        }
                    }
                }
                if (stopwatchCreateStarted.isRunning()) {
                    stopwatchCreateStarted.stop();
                    final String str = String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{Long.valueOf(stopwatchCreateStarted.elapsed(TimeUnit.MILLISECONDS))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    CreativeMonitorExperiment.LJII("import_transcoding_end", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene$compile$1$onCompileDone$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("status", 1);
                            creativeMobEvent.appendParam("duration", str);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileProgress(float f) {
                InterfaceC679930Qey interfaceC679930Qey = this.LIZ;
                if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
                    interfaceC679930Qey.T1((int) (f * 100));
                }
            }

            public final void LIZ(boolean z4) {
                Activity activity2;
                CutVideoRootScene cutVideoRootScene = this.LIZIZ;
                cutVideoRootScene.q = z4;
                if (!z4 && (activity2 = cutVideoRootScene.getActivity()) != null) {
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                    creativeStyleProgressBuilder.LIZ.LIZIZ = true;
                    InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity2, 1506, creativeStyleProgressBuilder);
                    interfaceC679930QeyLIZ.show();
                    this.LIZ = interfaceC679930QeyLIZ;
                }
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileError(int i2, int i3, float f, String str) {
                CutVideoTitleBarViewModel cutVideoTitleBarViewModel3 = this.LIZIZ.i;
                if (cutVideoTitleBarViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
                    cutVideoTitleBarViewModel3 = null;
                }
                cutVideoTitleBarViewModel3.cl1(true);
                InterfaceC679930Qey interfaceC679930Qey = this.LIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                CreativeStyleToastFactory.LIZJ(this.LIZIZ.getActivity(), this.LIZIZ.getString(R.string.__res_0x7f111e5d, Integer.valueOf(i2)));
                if (!z && this.LIZIZ.LLJZIJLIL()) {
                    CutVideoRootScene.u = -1L;
                    this.LIZIZ.LLJJJIL();
                }
                CreativeMonitorExperiment.LJII("import_transcoding_end", AFLambdaS371S0000000_16.get$arr$(186));
            }
        };
        vECutVideoPresenterLLJLLL2.getClass();
        Intrinsics.checkNotNullParameter(cutVideoViewModel, "cutVideoViewModel");
        if (!vECutVideoPresenterLLJLLL2.l) {
            C1G59.LIZJ(C1776250wDM.LIZIZ, "VECutVideo,return compile because of editor not init");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        VideoEditViewModel videoEditViewModel2 = vECutVideoPresenterLLJLLL2.r;
        if (videoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel2 = null;
        }
        List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
        if (listBl1 != null && (videoSegment = (VideoSegment) CollectionsKt___CollectionsKt.getOrNull(listBl1, 0)) != null) {
            j = videoSegment.c;
        } else {
            j = -1;
        }
        CutMultiVideoViewModel cutMultiVideoViewModel = vECutVideoPresenterLLJLLL2.p;
        if (cutMultiVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
            cutMultiVideoViewModel = null;
        }
        if (j > cutMultiVideoViewModel.n) {
            ASVEEditor aSVEEditor = vECutVideoPresenterLLJLLL2.n;
            VideoEditViewModel videoEditViewModel3 = vECutVideoPresenterLLJLLL2.r;
            if (videoEditViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel3 = null;
            }
            List<VideoSegment> listBl12 = videoEditViewModel3.bl1();
            Intrinsics.checkNotNullExpressionValue(listBl12, "getOriginVideoList(...)");
            C0TXL.LIZ(aSVEEditor, listBl12);
        }
        C1ALG c1alg = vECutVideoPresenterLLJLLL2.f12379m;
        if (c1alg != null) {
            zLIZLLL = c1alg.LIZLLL();
        } else {
            zLIZLLL = false;
        }
        vECutVideoPresenterLLJLLL2.i = zLIZLLL;
        VEVideoCutterViewModel vEVideoCutterViewModel = vECutVideoPresenterLLJLLL2.q;
        if (vEVideoCutterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
            vEVideoCutterViewModel = null;
        }
        vEVideoCutterViewModel.Yk1(new C2181751AKc(2, true));
        C1ALG c1alg2 = vECutVideoPresenterLLJLLL2.f12379m;
        if (c1alg2 != null) {
            jLIZ = c1alg2.LIZ();
        }
        vECutVideoPresenterLLJLLL2.g = jLIZ;
        final DiyCutModel diyCutModel = cutVideoViewModel.dl1().LJIIJJI;
        if (cutVideoViewModel.dl1().LJFF == null && TextUtils.isEmpty(cutVideoViewModel.dl1().LJ)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!cutVideoViewModel.dl1().LJIIJ && diyCutModel == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z2) {
            vECutVideoPresenterLLJLLL2.e = -11008;
        } else if (!z3) {
            VideoEditViewModel videoEditViewModel4 = vECutVideoPresenterLLJLLL2.r;
            if (videoEditViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel4 = null;
            }
            List<VideoSegment> listBl13 = videoEditViewModel4.bl1();
            Intrinsics.checkNotNullExpressionValue(listBl13, "getOriginVideoList(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listBl13) {
                if (!((VideoSegment) obj).j) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                VideoSegment videoSegment2 = (VideoSegment) arrayList.get(i2);
                try {
                    kotlin.Pair pairLIZ = C1108450eqG.LIZ(Math.min(videoSegment2.g, videoSegment2.h), Math.max(videoSegment2.g, videoSegment2.h), (int) (videoSegment2.LJFF() * videoSegment2.LJII()), 0);
                    vECutVideoPresenterLLJLLL2.e = ((Number) pairLIZ.getFirst()).intValue();
                    videoSegment2.E = ((Boolean) pairLIZ.getSecond()).booleanValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.vec3", "isfas1imp1ena4vival", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJI(C1776250wDM.LIZIZ, e.getMessage());
                }
                if (vECutVideoPresenterLLJLLL2.e == 0) {
                }
            }
            StickPointMobEventHelper.LJIILL(vECutVideoPresenterLLJLLL2.LIZLLL(), String.valueOf(vECutVideoPresenterLLJLLL2.e), true);
            r8.LIZ(true);
            C1G59.LIZJ(C1776250wDM.LIZIZ, "VECutVideo,using fastImport strategy");
            r8.onCompileDone();
            if (vECutVideoPresenterLLJLLL2.LJI()) {
                ASVEEditor aSVEEditor2 = vECutVideoPresenterLLJLLL2.n;
                if (aSVEEditor2 != null) {
                    aSVEEditor2.stop();
                }
                ASVEEditor aSVEEditor3 = vECutVideoPresenterLLJLLL2.n;
                if (aSVEEditor3 != null) {
                    aSVEEditor3.LLJJIII().releaseResource();
                }
                vECutVideoPresenterLLJLLL2.l = false;
                return;
            }
            vECutVideoPresenterLLJLLL2.destroy();
            return;
        }
        r8.LIZ(false);
        C1G59.LIZJ(C1776250wDM.LIZIZ, "VECutVideo,using normalImport strategy");
        VideoEditViewModel videoEditViewModel5 = vECutVideoPresenterLLJLLL2.r;
        if (videoEditViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel5 = null;
        }
        Task taskCallInBackground = Task.callInBackground(new ACallableS403S0100000_16(videoEditViewModel5.bl1(), 4));
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        final CutVideoViewModel cutVideoViewModel2 = cutVideoViewModel;
        taskCallInBackground.continueWith(new Continuation() { // from class: X.1ANH
            /* JADX WARN: Type inference failed for: r13v2, types: [com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$compile$1$setting$1] */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                int iIntValue;
                final C1ANJ settings;
                String creationId;
                ROTATE_DEGREE rotate_degree;
                float fIntValue;
                int iIntValue2;
                CompileConfigResolution compileConfigResolution;
                kotlin.Pair pair;
                int i3;
                String creationId2;
                ROTATE_DEGREE rotate_degree2;
                Integer num;
                final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (task != null && (num = (Integer) task.getResult()) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 30;
                }
                String externalSettings = C705080ReR.LIZ();
                VideoEditViewModel videoEditViewModel6 = null;
                VideoEditViewModel videoEditViewModel7 = null;
                NLEStyClip nLEStyClip = null;
                if (cutVideoViewModel2.dl1().LJIIJ) {
                    EditContextModel editContextModel = cutVideoViewModel2.dl1().LJJIII;
                    if (editContextModel != null) {
                        creationId2 = editContextModel.getCreationId();
                    } else {
                        creationId2 = null;
                    }
                    VideoEditViewModel videoEditViewModel8 = vECutVideoPresenterLLJLLL2.r;
                    if (videoEditViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                    } else {
                        videoEditViewModel7 = videoEditViewModel8;
                    }
                    List<VideoSegment> listBl14 = videoEditViewModel7.bl1();
                    Intrinsics.checkNotNullExpressionValue(listBl14, "getOriginVideoList(...)");
                    Workspace workspace = cutVideoViewModel2.dl1().LJII;
                    Intrinsics.checkNotNull(workspace);
                    float f = vECutVideoPresenterLLJLLL2.j;
                    Intrinsics.checkNotNullParameter(workspace, "workspace");
                    int i4 = listBl14.get(0).g;
                    int i5 = listBl14.get(0).h;
                    int i6 = (int) f;
                    if (i6 != 90) {
                        if (i6 != 180) {
                            if (i6 != 270) {
                                rotate_degree2 = ROTATE_DEGREE.ROTATE_NONE;
                            } else {
                                rotate_degree2 = ROTATE_DEGREE.ROTATE_270;
                            }
                        } else {
                            rotate_degree2 = ROTATE_DEGREE.ROTATE_180;
                        }
                    } else {
                        rotate_degree2 = ROTATE_DEGREE.ROTATE_90;
                    }
                    if (rotate_degree2 != ROTATE_DEGREE.ROTATE_90 && rotate_degree2 != ROTATE_DEGREE.ROTATE_270) {
                        i4 = i5;
                        i5 = i4;
                    }
                    String path = workspace.a.oK(creationId2).getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    settings = new SourceStageImportSceneBackgroundVideoCutProcessor(new C1ANV(listBl14, path, workspace.a.WT(creationId2).getPath(), new CompileConfigResolution(480, (i4 * 480) / i5), iIntValue, false, null, null, 960)).LIZ();
                } else {
                    if (diyCutModel != null) {
                        EditContextModel editContextModel2 = cutVideoViewModel2.dl1().LJJIII;
                        if (editContextModel2 != null) {
                            creationId = editContextModel2.getCreationId();
                        } else {
                            creationId = null;
                        }
                        VideoEditViewModel videoEditViewModel9 = vECutVideoPresenterLLJLLL2.r;
                        if (videoEditViewModel9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel9 = null;
                        }
                        List<VideoSegment> listBl15 = videoEditViewModel9.bl1();
                        Intrinsics.checkNotNullExpressionValue(listBl15, "getOriginVideoList(...)");
                        Workspace workspace2 = cutVideoViewModel2.dl1().LJII;
                        Intrinsics.checkNotNull(workspace2);
                        float f2 = vECutVideoPresenterLLJLLL2.j;
                        Integer numValueOf = Integer.valueOf(cutVideoViewModel2.dl1().LJIJJ);
                        if (numValueOf.intValue() <= 0) {
                            numValueOf = null;
                        }
                        Integer numValueOf2 = Integer.valueOf(cutVideoViewModel2.dl1().LJIJJLI);
                        if (numValueOf2.intValue() <= 0) {
                            numValueOf2 = null;
                        }
                        DiyCutModel diyCutModel2 = diyCutModel;
                        Integer num2 = diyCutModel2.d;
                        Integer num3 = diyCutModel2.e;
                        Intrinsics.checkNotNullParameter(workspace2, "workspace");
                        if (numValueOf != null && numValueOf2 != null) {
                            compileConfigResolution = new CompileConfigResolution(numValueOf.intValue(), numValueOf2.intValue());
                        } else {
                            int i7 = listBl15.get(0).g;
                            int i8 = listBl15.get(0).h;
                            int i9 = (int) f2;
                            if (i9 != 90) {
                                if (i9 != 180) {
                                    if (i9 != 270) {
                                        rotate_degree = ROTATE_DEGREE.ROTATE_NONE;
                                    } else {
                                        rotate_degree = ROTATE_DEGREE.ROTATE_270;
                                    }
                                } else {
                                    rotate_degree = ROTATE_DEGREE.ROTATE_180;
                                }
                            } else {
                                rotate_degree = ROTATE_DEGREE.ROTATE_90;
                            }
                            if (rotate_degree == ROTATE_DEGREE.ROTATE_90 || rotate_degree == ROTATE_DEGREE.ROTATE_270) {
                                i8 = i7;
                                i7 = i8;
                            }
                            if (num2 != null) {
                                fIntValue = num2.intValue() / i7;
                            } else {
                                fIntValue = 1.0f;
                            }
                            if (num3 != null) {
                                iIntValue2 = num3.intValue();
                            } else {
                                iIntValue2 = 1080;
                            }
                            float f3 = i8;
                            float fMin = Math.min(fIntValue, iIntValue2 / f3);
                            compileConfigResolution = new CompileConfigResolution(MathKt__MathJVMKt.roundToInt(i7 * fMin), MathKt__MathJVMKt.roundToInt(f3 * fMin));
                        }
                        String path2 = workspace2.a.MO(creationId).getPath();
                        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                        settings = new SourceStageImportSceneNormalVideoCutProcessor(new C1ANV(listBl15, path2, workspace2.a.BR(creationId).getPath(), compileConfigResolution, iIntValue, false, null, null, 960)).LIZ();
                        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("VECutVideo, diyVideoSetting ");
                        sb2.append(settings);
                        C1G59.LIZJ(c1776250wDM2, StringBuilderCache.release(sb2));
                        DiyCutModel diyCutModel3 = diyCutModel;
                        String str = diyCutModel3.a;
                        Integer num4 = diyCutModel3.b;
                        Integer num5 = diyCutModel3.c;
                        if (str != null && num4 != null && num5 != null) {
                            vECutVideoPresenterLLJLLL2.destroy();
                            VECutVideoPresenter vECutVideoPresenter = vECutVideoPresenterLLJLLL2;
                            Status status = Status.BEGIN;
                            vECutVideoPresenter.getClass();
                            VECutVideoPresenter.LJIIJ(status);
                            final C1115040f0t c1115040f0t = new C1115040f0t(vECutVideoPresenterLLJLLL2.a, diyCutModel);
                            final VECutVideoPresenter vECutVideoPresenter2 = vECutVideoPresenterLLJLLL2;
                            final long j2 = jCurrentTimeMillis;
                            final InterfaceC756550TfG interfaceC756550TfG = r8;
                            final ?? r13 = new VEListener.VEEditorCompileListener() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$compile$1$setting$1
                                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                public final void onCompileDone() {
                                    StickPointMobEventHelper.LJIILL(vECutVideoPresenter2.LIZLLL(), "", false);
                                    VECutVideoPresenter vECutVideoPresenter3 = vECutVideoPresenter2;
                                    Status status2 = Status.END;
                                    vECutVideoPresenter3.getClass();
                                    VECutVideoPresenter.LJIIJ(status2);
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j2;
                                    VECutVideoPresenter vECutVideoPresenter4 = vECutVideoPresenter2;
                                    long j3 = jCurrentTimeMillis2;
                                    C1ANJ c1anj = settings;
                                    vECutVideoPresenter4.getClass();
                                    VECutVideoPresenter.LJIIIIZZ(0, j3, jCurrentTimeMillis3, c1anj, 0, "", -1, -1.0f);
                                    CreativeMonitorExperiment.LJII("tool_performance_import_compile", new ALambdaS33S0000100_35(jCurrentTimeMillis3, 4));
                                    VECutVideoPresenter vECutVideoPresenter5 = vECutVideoPresenter2;
                                    ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(interfaceC756550TfG, 963);
                                    vECutVideoPresenter5.getClass();
                                    VECutVideoPresenter.LIZJ(aLambdaS877S0100000_46);
                                }

                                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                public final void onCompileProgress(float f4) {
                                    VECutVideoPresenter vECutVideoPresenter3 = vECutVideoPresenter2;
                                    ALambdaS33S0100001_46 aLambdaS33S0100001_46 = new ALambdaS33S0100001_46(interfaceC756550TfG, f4, 5);
                                    vECutVideoPresenter3.getClass();
                                    VECutVideoPresenter.LIZJ(aLambdaS33S0100001_46);
                                }

                                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                public final void onCompileError(int i10, int i11, float f4, String str2) {
                                    String str3;
                                    VECutVideoPresenter vECutVideoPresenter3 = vECutVideoPresenter2;
                                    Status status2 = Status.END;
                                    vECutVideoPresenter3.getClass();
                                    VECutVideoPresenter.LJIIJ(status2);
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j2;
                                    VECutVideoPresenter vECutVideoPresenter4 = vECutVideoPresenter2;
                                    long j3 = jCurrentTimeMillis2;
                                    C1ANJ c1anj = settings;
                                    if (str2 == null) {
                                        str3 = "";
                                    } else {
                                        str3 = str2;
                                    }
                                    vECutVideoPresenter4.getClass();
                                    VECutVideoPresenter.LJIIIIZZ(1, j3, jCurrentTimeMillis3, c1anj, i10, str3, i11, f4);
                                    VECutVideoPresenter vECutVideoPresenter5 = vECutVideoPresenter2;
                                    ALambdaS0S1202001_46 aLambdaS0S1202001_46 = new ALambdaS0S1202001_46(interfaceC756550TfG, i10, i11, f4, str2, vECutVideoPresenter5, 1);
                                    vECutVideoPresenter5.getClass();
                                    VECutVideoPresenter.LIZJ(aLambdaS0S1202001_46);
                                }
                            };
                            Intrinsics.checkNotNullParameter(settings, "settings");
                            NLEModel nLEModelLLJJIII = c1115040f0t.LIZIZ.LLJJIII();
                            NLETrack nLETrack = new NLETrack();
                            nLETrack.LJLIL(true);
                            NLETrackSlot nLETrackSlot = new NLETrackSlot();
                            NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                            VideoSegment videoSegment3 = (VideoSegment) CollectionsKt___CollectionsKt.first((List) settings.LIZ);
                            long jLJIIIIZZ = videoSegment3.LJIIIIZZ();
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            nLESegmentVideo.setTimeClipStart(timeUnit.toMicros(jLJIIIIZZ));
                            nLESegmentVideo.setTimeClipEnd(timeUnit.toMicros(videoSegment3.LJ()));
                            NLEResourceAV nLEResourceAV = new NLEResourceAV();
                            nLEResourceAV.LJIJ(NLEResType.VIDEO);
                            nLEResourceAV.LJIILJJIL(videoSegment3.LJI(false));
                            nLESegmentVideo.setAVFile(nLEResourceAV);
                            nLETrackSlot.LJJIJIL(-videoSegment3.k);
                            VideoSegment videoSegment4 = (VideoSegment) CollectionsKt___CollectionsKt.first((List) settings.LIZ);
                            int i10 = videoSegment4.k;
                            if (i10 != 90 && i10 != 270) {
                                pair = TuplesKt.to(Integer.valueOf(videoSegment4.g), Integer.valueOf(videoSegment4.h));
                            } else {
                                pair = TuplesKt.to(Integer.valueOf(videoSegment4.h), Integer.valueOf(videoSegment4.g));
                            }
                            float fIntValue2 = (settings.LJ * ((Number) pair.getFirst()).intValue()) / (((Number) pair.getSecond()).intValue() * settings.LIZLLL);
                            if (fIntValue2 < 1.0f) {
                                nLEStyClip = new NLEStyClip();
                                NLEPoint nLEPoint = new NLEPoint();
                                nLEPoint.LIZLLL(-1.0f);
                                nLEPoint.LJ(fIntValue2);
                                nLEStyClip.LJI(nLEPoint);
                                NLEPoint nLEPoint2 = new NLEPoint();
                                nLEPoint2.LIZLLL(1.0f);
                                nLEPoint2.LJ(fIntValue2);
                                nLEStyClip.LJIIIIZZ(nLEPoint2);
                                NLEPoint nLEPoint3 = new NLEPoint();
                                nLEPoint3.LIZLLL(-1.0f);
                                float f4 = -fIntValue2;
                                nLEPoint3.LJ(f4);
                                nLEStyClip.LJFF(nLEPoint3);
                                NLEPoint nLEPoint4 = new NLEPoint();
                                nLEPoint4.LIZLLL(1.0f);
                                nLEPoint4.LJ(f4);
                                nLEStyClip.LJII(nLEPoint4);
                            } else if (fIntValue2 > 1.0f) {
                                nLEStyClip = new NLEStyClip();
                                NLEPoint nLEPoint5 = new NLEPoint();
                                float f5 = (-1) / fIntValue2;
                                nLEPoint5.LIZLLL(f5);
                                nLEPoint5.LJ(1.0f);
                                nLEStyClip.LJI(nLEPoint5);
                                NLEPoint nLEPoint6 = new NLEPoint();
                                float f6 = 1 / fIntValue2;
                                nLEPoint6.LIZLLL(f6);
                                nLEPoint6.LJ(1.0f);
                                nLEStyClip.LJIIIIZZ(nLEPoint6);
                                NLEPoint nLEPoint7 = new NLEPoint();
                                nLEPoint7.LIZLLL(f5);
                                nLEPoint7.LJ(-1.0f);
                                nLEStyClip.LJFF(nLEPoint7);
                                NLEPoint nLEPoint8 = new NLEPoint();
                                nLEPoint8.LIZLLL(f6);
                                nLEPoint8.LJ(-1.0f);
                                nLEStyClip.LJII(nLEPoint8);
                            }
                            nLESegmentVideo.setClip(nLEStyClip);
                            NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
                            nLEStyCanvas.LJIJJ(NLECanvasType.COLOR);
                            Intrinsics.checkNotNull(c1115040f0t.LIZ.c);
                            nLEStyCanvas.LJIILLIIL(r0.intValue());
                            nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
                            nLETrackSlot.LJLIIL(nLESegmentVideo);
                            NLEAIMatting nLEAIMatting = new NLEAIMatting();
                            NLESegmentAIMatting nLESegmentAIMatting = new NLESegmentAIMatting();
                            nLESegmentAIMatting.LJIIJ(c1115040f0t.LIZIZ.LIZ);
                            NLEResourceNode nLEResourceNode = new NLEResourceNode();
                            nLEResourceNode.LJIILJJIL(c1115040f0t.LIZ.a);
                            nLESegmentAIMatting.LJIIIZ(nLEResourceNode);
                            Integer num6 = c1115040f0t.LIZ.b;
                            Intrinsics.checkNotNull(num6);
                            nLESegmentAIMatting.LJIIIIZZ(num6.intValue());
                            nLESegmentAIMatting.LJFF(NLEMattingBlendMode.NLEMattingBlendModeNormalWithBackgroud);
                            Integer num7 = c1115040f0t.LIZ.c;
                            Intrinsics.checkNotNull(num7);
                            nLESegmentAIMatting.LJ(num7.intValue());
                            nLESegmentAIMatting.LJI();
                            nLESegmentAIMatting.LJII();
                            nLEAIMatting.LJJJJ(nLESegmentAIMatting);
                            nLETrackSlot.LJJZ(nLEAIMatting);
                            nLETrack.LJJJJ(nLETrackSlot);
                            nLEModelLLJJIII.LJJJI(nLETrack);
                            c1115040f0t.LIZIZ.LJLJI();
                            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
                            builder.setSupportHwEnc(settings.LJI);
                            builder.setEncodeStandard(settings.LJII);
                            builder.setEncodeProfile(settings.LJIIIIZZ);
                            builder.setVideoRes(settings.LIZLLL, settings.LJ);
                            builder.setSWCRF(settings.LJIIJ);
                            builder.setResizeMode(settings.LJIIJJI);
                            builder.setVideoBitrateMode(settings.LJIIIZ);
                            builder.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_MP4);
                            builder.setFps(settings.LJFF);
                            builder.setRotate(settings.LJIIL);
                            builder.enableReEncodeOpt(settings.LJIILIIL);
                            builder.setEnableAvInterLeave(false);
                            if (settings.LJIILJJIL.length() > 0) {
                                builder.setExternalSettings(settings.LJIILJJIL);
                            }
                            VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
                            Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
                            c1115040f0t.LIZIZ.LJLLILLLL(settings.LIZIZ, settings.LIZJ, vEVideoEncodeSettingsBuild, new VEListener.VEEditorCompileListener() { // from class: X.1ALF
                                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                public final void onCompileDone() {
                                    r13.onCompileDone();
                                    c1115040f0t.LIZIZ.destroy();
                                }

                                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                public final void onCompileProgress(float f7) {
                                    r13.onCompileProgress(f7);
                                }

                                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                                public final void onCompileError(int i11, int i12, float f7, String str2) {
                                    r13.onCompileError(i11, i12, f7, str2);
                                    c1115040f0t.LIZIZ.destroy();
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                    VideoEditViewModel videoEditViewModel10 = vECutVideoPresenterLLJLLL2.r;
                    if (videoEditViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                    } else {
                        videoEditViewModel6 = videoEditViewModel10;
                    }
                    List<VideoSegment> listBl16 = videoEditViewModel6.bl1();
                    Intrinsics.checkNotNullExpressionValue(listBl16, "getOriginVideoList(...)");
                    Workspace workspace3 = cutVideoViewModel2.dl1().LJII;
                    Intrinsics.checkNotNull(workspace3);
                    Intrinsics.checkNotNullParameter(workspace3, "workspace");
                    Intrinsics.checkNotNullParameter(externalSettings, "externalSettings");
                    String path3 = workspace3.sv().getPath();
                    Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
                    settings = new SourceStageImportSceneNormalVideoCutProcessor(new C1ANV(listBl16, path3, workspace3.M4().getPath(), new CompileConfigResolution(-1, -1), iIntValue, C704590Rde.LIZLLL(), VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264, externalSettings, 544)).LIZ();
                }
                ASVEEditor aSVEEditor4 = vECutVideoPresenterLLJLLL2.n;
                if (aSVEEditor4 != null) {
                    i3 = 1;
                    aSVEEditor4.LLJJIII().setSurfaceReDraw(true);
                } else {
                    i3 = 1;
                }
                ASVEEditor aSVEEditor5 = vECutVideoPresenterLLJLLL2.n;
                if (aSVEEditor5 != null) {
                    aSVEEditor5.LJIJJLI(i3);
                }
                VECutVideoPresenter vECutVideoPresenter3 = vECutVideoPresenterLLJLLL2;
                Status status2 = Status.BEGIN;
                vECutVideoPresenter3.getClass();
                VECutVideoPresenter.LJIIJ(status2);
                final VECutVideoPresenter vECutVideoPresenter4 = vECutVideoPresenterLLJLLL2;
                C2181961AKx c2181961AKx = vECutVideoPresenter4.s;
                final long j3 = jCurrentTimeMillis;
                final InterfaceC756550TfG interfaceC756550TfG2 = r8;
                final C1ANJ c1anj = settings;
                VEListener.VEEditorCompileListener vEEditorCompileListener = new VEListener.VEEditorCompileListener() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$compile$1$1
                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileDone() {
                        StickPointMobEventHelper.LJIILL(vECutVideoPresenter4.LIZLLL(), "", false);
                        VECutVideoPresenter vECutVideoPresenter5 = vECutVideoPresenter4;
                        Status status3 = Status.END;
                        vECutVideoPresenter5.getClass();
                        VECutVideoPresenter.LJIIJ(status3);
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - j3;
                        VECutVideoPresenter vECutVideoPresenter6 = vECutVideoPresenter4;
                        long j4 = jCurrentTimeMillis2;
                        C1ANJ c1anj2 = c1anj;
                        vECutVideoPresenter6.getClass();
                        VECutVideoPresenter.LJIIIIZZ(0, j4, jCurrentTimeMillis3, c1anj2, 0, "", -1, -1.0f);
                        CreativeMonitorExperiment.LJII("tool_performance_import_compile", new ALambdaS33S0000100_35(jCurrentTimeMillis3, 4));
                        VECutVideoPresenter vECutVideoPresenter7 = vECutVideoPresenter4;
                        ALambdaS571S0200000_46 aLambdaS571S0200000_46 = new ALambdaS571S0200000_46(interfaceC756550TfG2, vECutVideoPresenter7, 90);
                        vECutVideoPresenter7.getClass();
                        VECutVideoPresenter.LIZJ(aLambdaS571S0200000_46);
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileProgress(float f7) {
                        VECutVideoPresenter vECutVideoPresenter5 = vECutVideoPresenter4;
                        ALambdaS33S0100001_46 aLambdaS33S0100001_46 = new ALambdaS33S0100001_46(interfaceC756550TfG2, f7, 4);
                        vECutVideoPresenter5.getClass();
                        VECutVideoPresenter.LIZJ(aLambdaS33S0100001_46);
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileError(int i11, int i12, float f7, String str2) {
                        String str3;
                        VECutVideoPresenter vECutVideoPresenter5 = vECutVideoPresenter4;
                        Status status3 = Status.END;
                        vECutVideoPresenter5.getClass();
                        VECutVideoPresenter.LJIIJ(status3);
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - j3;
                        VECutVideoPresenter vECutVideoPresenter6 = vECutVideoPresenter4;
                        long j4 = jCurrentTimeMillis2;
                        C1ANJ c1anj2 = c1anj;
                        if (str2 == null) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                        vECutVideoPresenter6.getClass();
                        VECutVideoPresenter.LJIIIIZZ(1, j4, jCurrentTimeMillis3, c1anj2, i11, str3, i12, f7);
                        VECutVideoPresenter vECutVideoPresenter7 = vECutVideoPresenter4;
                        ALambdaS0S1202001_46 aLambdaS0S1202001_46 = new ALambdaS0S1202001_46(interfaceC756550TfG2, i11, i12, f7, str2, vECutVideoPresenter7, 0);
                        vECutVideoPresenter7.getClass();
                        VECutVideoPresenter.LIZJ(aLambdaS0S1202001_46);
                    }
                };
                c2181961AKx.getClass();
                Intrinsics.checkNotNullParameter(settings, "settings");
                C1ALD c1ald = c2181961AKx.LIZ;
                if (c1ald != null) {
                    c1ald.LIZJ(settings, vEEditorCompileListener);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final EditReportModel LLJJIJIIJIL(Intent intent, C1AM8 c1am8) {
        String originalFromMvId;
        if (intent == null) {
            intent = new Intent();
        }
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        editReportModelLIZIZ.setContentType(StickPointMobEventHelper.LIZIZ(LLL()));
        editReportModelLIZIZ.setContentSource("upload");
        EditReportModel editReportModel = c1am8.LJJIIJ;
        String originalFromMusicId = null;
        if (editReportModel != null) {
            originalFromMvId = editReportModel.getOriginalFromMvId();
        } else {
            originalFromMvId = null;
        }
        editReportModelLIZIZ.setOriginalFromMvId(originalFromMvId);
        EditReportModel editReportModel2 = c1am8.LJJIIJ;
        if (editReportModel2 != null) {
            originalFromMusicId = editReportModel2.getOriginalFromMusicId();
        }
        editReportModelLIZIZ.setOriginalFromMusicId(originalFromMusicId);
        return editReportModelLIZIZ;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        boolean zIsLogin;
        T t2;
        T t3;
        TaskAnchorInfo anchor;
        int iIntValue;
        String id;
        Integer rewardType;
        InterfaceC497690JWy accountService;
        Bundle shareRequestBundle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.g = (CutVideoViewModel) jediViewModelLIZ;
        show((Scene) this.a.getValue());
        show((Scene) this.b.getValue());
        CutVideoViewModel cutVideoViewModel = this.g;
        TaskAnchorInfo anchor2 = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            show(LLJLLIL());
            show((Scene) this.e.getValue());
            LLJLLL().k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(requireActivity().getResources(), R.color.__res_0x7f061bc6);
        } else {
            show((Scene) this.c.getValue());
            show((Scene) this.e.getValue());
        }
        CutVideoViewModel cutVideoViewModel2 = this.g;
        if (cutVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel2 = null;
        }
        ShareContext shareContext = cutVideoViewModel2.dl1().LJIIIZ;
        if (shareContext != null && (shareRequestBundle = shareContext.getShareRequestBundle()) != null) {
            bundle2 = shareRequestBundle.getBundle("_bytedance_params_extra");
        } else {
            bundle2 = null;
        }
        if (bundle2 != null && bundle2.containsKey("task_id")) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                String str = "";
                CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LLJJIJI(), str, str, 8)), new ALambdaS571S0200000_46(this, bundle2, 92));
                t2 = Unit.INSTANCE;
            } else {
                t2 = 0;
            }
            c420420GTt.LIZJ = t2;
            if (zIsLogin) {
                LLJJIJIL(bundle2);
                t3 = Unit.INSTANCE;
            } else {
                t3 = 0;
            }
            c420420GTt.LIZIZ = t3;
            String string = bundle2.getString("task_id");
            if (string != null) {
                try {
                    this.f12386t = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getNationalTaskService().LIZ(string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sce.cut12", "trsecom7nat2tai", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeStyleToastFactory.LIZJ(LLJJIJI(), C739390Ssg.LIZJ(R.string.__res_0x7f110810));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AVNationalTask aVNationalTask = this.f12386t;
                if (aVNationalTask != null && (anchor = aVNationalTask.getAnchor()) != null && anchor.getType() == 3) {
                    try {
                        CommerceShoppingCartDetail commerceShoppingCartDetailLIZJ = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getNationalTaskService().LIZJ();
                        Context contextLLJJIJI = LLJJIJI();
                        Intrinsics.checkNotNull(commerceShoppingCartDetailLIZJ);
                        AVNationalTask aVNationalTask2 = this.f12386t;
                        if (aVNationalTask2 != null && (rewardType = aVNationalTask2.getRewardType()) != null) {
                            iIntValue = rewardType.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        AVNationalTask aVNationalTask3 = this.f12386t;
                        if (aVNationalTask3 != null) {
                            id = aVNationalTask3.getId();
                        } else {
                            id = null;
                        }
                        AVNationalTask aVNationalTask4 = this.f12386t;
                        if (aVNationalTask4 != null) {
                            anchor2 = aVNationalTask4.getAnchor();
                        }
                        ARunnableS364S0100000_28 aRunnableS364S0100000_28LIZLLL = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getNationalTaskService().LIZLLL(new C1346910l2s(contextLLJJIJI, commerceShoppingCartDetailLIZJ, iIntValue, id, C1346730l2a.LIZIZ(anchor2), new Runnable() { // from class: X.0Tr4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AVNationalTask aVNationalTask5 = this.a.f12386t;
                                if (aVNationalTask5 != null) {
                                    aVNationalTask5.setHasShoppingCartAuthority(ProfileManager.VERSION);
                                }
                                AVNationalTask aVNationalTask6 = this.a.f12386t;
                                if (aVNationalTask6 != null) {
                                    aVNationalTask6.setLimited("0");
                                }
                            }
                        }, new Runnable() { // from class: X.0Tr3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AVNationalTask aVNationalTask5 = this.a.f12386t;
                                if (aVNationalTask5 != null) {
                                    aVNationalTask5.setAnchor(null);
                                }
                                AVNationalTask aVNationalTask6 = this.a.f12386t;
                                if (aVNationalTask6 != null) {
                                    aVNationalTask6.setHasShoppingCartAuthority("0");
                                }
                                AVNationalTask aVNationalTask7 = this.a.f12386t;
                                if (aVNationalTask7 != null) {
                                    aVNationalTask7.setLimited(ProfileManager.VERSION);
                                }
                            }
                        }));
                        if (aRunnableS364S0100000_28LIZLLL != null) {
                            aRunnableS364S0100000_28LIZLLL.run();
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.cut2.sce.cut12", "trsecom7nat2tai", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeStyleToastFactory.LIZJ(LLJJIJI(), C739390Ssg.LIZJ(R.string.__res_0x7f110811));
                    }
                }
                AVNationalTask aVNationalTask5 = this.f12386t;
                if (aVNationalTask5 != null) {
                    C701690RXo.LJ().LIZLLL = aVNationalTask5;
                    C701690RXo.LJ().LJFF = C1346730l2a.LIZJ(aVNationalTask5);
                }
            }
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2da1, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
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
