package com.ss.android.ugc.aweme.tools.draftui.draftbox;

import X.C0B8U;
import X.C0B8V;
import X.C0B8W;
import X.C0GFI;
import X.C0GFS;
import X.C0GHC;
import X.C0GHD;
import X.C0RZT;
import X.C0T35;
import X.C0TQ4;
import X.C19781212Kx;
import X.C1DRD;
import X.C1G59;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C318930CVk;
import X.C425840Gg7;
import X.C425850Gg8;
import X.C426070GgU;
import X.C426080GgV;
import X.C426110GgY;
import X.C426180Ggf;
import X.C426190Ggg;
import X.C426210Ggi;
import X.C426220Ggj;
import X.C426640GhP;
import X.C426770Ghc;
import X.C426860Ghl;
import X.C428370GkC;
import X.C445820HTl;
import X.C756580TfJ;
import X.C948403gV;
import X.InterfaceC415830GCc;
import X.InterfaceC415940GCn;
import X.InterfaceC428000Gjb;
import X.InterfaceC817150Vuo;
import X.RunnableC425820Gg5;
import Y.ACListenerS101S0300000_9;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS244S0200000_9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS63S0400000_9;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationQueryTaskEnterDraftSwitch;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.port.in.common.AigcQuerySource;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.settings.DraftBoxChooseAllFlashAndManagerFlash;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$normalDraftTotalSize$2;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$refreshDraftList$1;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.SaveLocalProgressDialog;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxPrompt;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.ButtonSubTitleBar;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.widgetcompat.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.clientreport.data.Config;
import defpackage.v2;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS4S0111000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class DraftBoxFragment extends C426210Ggi implements CoroutineScope, InterfaceC415940GCn<BriefAwemeDraft> {
    public C425840Gg7 A;
    public final Set<BriefAwemeDraft> B;
    public boolean C;
    public boolean D;
    public final Map<ImageView, CloseableReference<CloseableImage>> E;
    public long F;
    public boolean G;
    public boolean H;
    public final TransmitHandler I;

    /* renamed from: J, reason: collision with root package name */
    public final RunnableC425820Gg5 f13095J;
    public View K;
    public View L;
    public View M;
    public final C426070GgU N;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC428000Gjb f13096O;
    public final Lazy P;
    public DraftBoxSaveLocalViewModel Q;
    public PowerManager R;
    public PowerManager.WakeLock S;
    public int T;
    public SaveLocalProgressDialog U;
    public final C0GHC V;
    public final CompletableJob d = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
    public final String e;
    public View f;
    public ButtonSubTitleBar g;
    public DmtStatusView h;
    public RecyclerView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f13097m;
    public FrameLayout n;
    public ViewGroup o;
    public CheckBox p;
    public TextView q;
    public ViewGroup r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f13098t;
    public boolean u;
    public boolean v;
    public boolean w;
    public String x;
    public String y;
    public String z;

    @Override // X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/draftui/draftbox/DraftBoxFragment";
    }

    @Override // X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DraftBoxFragment";
    }

    @Override // X.InterfaceC415940GCn
    public final void Lw() {
        EV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.d);
    }

    public final void BV() {
        PowerManager.WakeLock wakeLock;
        int i = this.T - 1;
        this.T = i;
        if (i == 0 && (wakeLock = this.S) != null) {
            Intrinsics.checkNotNull(wakeLock);
            if (wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.S;
                Intrinsics.checkNotNull(wakeLock2);
                wakeLock2.release();
            }
        }
    }

    public final String getEnterFrom() {
        if (this.u) {
            return "storage_management";
        }
        if (!TextUtils.isEmpty(this.x)) {
            return this.x;
        }
        return "personal_homepage";
    }

    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        DraftServiceOld.LIZ.getDataWatcher().unregisterListener(this.V);
        C19781212Kx.LIZIZ = false;
        QmiHandler.removeCallbacks2(this.I, this.f13095J);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        List list;
        super.onResume();
        if ((!((List) DraftBoxPrompt.LIZIZ.getValue()).isEmpty()) && !this.C) {
            C426070GgU c426070GgU = this.N;
            FragmentActivity activity = getActivity();
            C425840Gg7 c425840Gg7 = this.A;
            if (c425840Gg7 != null) {
                list = c425840Gg7.f3277m;
            } else {
                list = null;
            }
            c426070GgU.LIZIZ(activity, list);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS840S0100000_9(this, 291));
        InterfaceC428000Gjb interfaceC428000Gjb = this.f13096O;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        this.f13096O = null;
    }

    public final boolean xV() {
        FragmentActivity activity;
        FragmentActivity activity2;
        if (getActivity() == null || (((activity = getActivity()) != null && !activity.isFinishing()) || (((activity2 = getActivity()) != null && !activity2.isDestroyed()) || !isAdded()))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0GHC] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Gg5] */
    public DraftBoxFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.e = string;
        this.B = new HashSet();
        this.E = new WeakHashMap();
        this.G = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DraftBoxFragment_<init>_mHandler");
        this.I = transmitHandler;
        this.f13095J = new Runnable() { // from class: X.0Gg5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView = this.a.h;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
            }
        };
        this.N = new C426070GgU();
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 292));
        this.V = new IDraftDataWatcher.DraftDataCallbackAdapter() { // from class: X.0GHC
            @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallbackAdapter, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
            public final void onDraftUpdate(AwemeDraft draft) {
                C425840Gg7 c425840Gg7;
                Intrinsics.checkNotNullParameter(draft, "draft");
                DraftBoxFragment draftBoxFragment = this.LIZ;
                if (draftBoxFragment.c && (c425840Gg7 = draftBoxFragment.A) != null && c425840Gg7.getItemCount() != 0) {
                    int size = c425840Gg7.w.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        if (StringUtils.equal(draft.LIZIZ(), c425840Gg7.w.get(i).LIZIZ())) {
                            c425840Gg7.w.set(i, draft);
                            break;
                        }
                        i++;
                    }
                    c425840Gg7.LLLLLLLLL();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
            @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallbackAdapter, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onDraftDelete(java.util.List<? extends com.ss.android.ugc.aweme.draft.model.AwemeDraft> r10, boolean r11) {
                /*
                    Method dump skipped, instructions count: 511
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0GHC.onDraftDelete(java.util.List, boolean):void");
            }
        };
    }

    public final void EV() {
        List list = null;
        if (this.C) {
            if (!this.u) {
                C426070GgU c426070GgU = this.N;
                c426070GgU.getClass();
                C1G59.LJIILIIL(C0GFS.LIZIZ, "DraftPromptPublishProcessor enterSelection");
                DuxPopupNotice duxPopupNotice = c426070GgU.LIZIZ;
                if (duxPopupNotice != null) {
                    duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                }
                c426070GgU.LIZIZ = null;
                return;
            }
            return;
        }
        if (!((List) DraftBoxPrompt.LIZIZ.getValue()).isEmpty()) {
            C426070GgU c426070GgU2 = this.N;
            FragmentActivity activity = getActivity();
            C425840Gg7 c425840Gg7 = this.A;
            if (c425840Gg7 != null) {
                list = c425840Gg7.f3277m;
            }
            c426070GgU2.LIZIZ(activity, list);
            return;
        }
        if (this.u) {
            return;
        }
        C425840Gg7 c425840Gg72 = this.A;
        if (!(c425840Gg72 instanceof C426640GhP)) {
            return;
        }
        Intrinsics.checkNotNull(c425840Gg72, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.AwemeDraftAdapter");
        c425840Gg72.getClass();
        this.N.LIZ(getActivity(), this.v, null);
    }

    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.LJII(false);
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        Iterator it = ((WeakHashMap) this.E).values().iterator();
        while (it.hasNext()) {
            ((CloseableReference) it.next()).close();
        }
        ((WeakHashMap) this.E).clear();
        BV();
        super.onDestroy();
        C428370GkC.LIZJ(this);
        if (!this.u) {
            C426070GgU c426070GgU = this.N;
            DuxPopupNotice duxPopupNotice = c426070GgU.LIZIZ;
            if (duxPopupNotice != null) {
                duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
            }
            C426070GgU.LJFF.clear();
            C1G59.LJIILIIL(C0GFS.LIZIZ, "DraftPromptPublishProcessor destroy");
            CoroutineScopeKt.cancel$default(c426070GgU.LIZ, null, 1, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        List<T> list;
        C425840Gg7 c425840Gg7;
        super.onStart();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS840S0100000_9(this, 290));
        this.Q = (DraftBoxSaveLocalViewModel) ((ViewModelProvider) this.P.getValue()).get(DraftBoxSaveLocalViewModel.class);
        wV(false);
        if (C0TQ4.LIZIZ) {
            C0TQ4.LIZIZ = false;
            C425840Gg7 c425840Gg72 = this.A;
            if (c425840Gg72 != null && c425840Gg72.getItemCount() != 0) {
                if (C0TQ4.LIZLLL) {
                    C0TQ4.LIZLLL = false;
                } else {
                    return;
                }
            }
        }
        if (!C0TQ4.LIZJ && (c425840Gg7 = this.A) != null && c425840Gg7.getItemCount() > 0) {
            C0TQ4.LIZJ = true;
            return;
        }
        C425840Gg7 c425840Gg73 = this.A;
        if (c425840Gg73 != null && (list = c425840Gg73.f3277m) != 0) {
            list.clear();
            c425840Gg73.notifyDataSetChanged();
        }
        this.I.postDelayed(this.f13095J, 500L);
        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GYZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Collection collectionLIZJ;
                DraftBoxFragment draftBoxFragment = this.a;
                draftBoxFragment.getClass();
                C0GFS c0gfs = C0GFS.LIZIZ;
                C1G59.LIZJ(c0gfs, "Before DraftDataProvider.getDraftDataV2()");
                if (!draftBoxFragment.u) {
                    collectionLIZJ = C0GGK.LIZJ.queryVisibleDrafts(BriefAwemeDraft.class, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(461)));
                } else {
                    collectionLIZJ = C426890Gho.LIZJ(true);
                    Intrinsics.checkNotNull(collectionLIZJ);
                }
                List<BriefAwemeDraft> mutableList = CollectionsKt___CollectionsKt.toMutableList(collectionLIZJ);
                if (draftBoxFragment.v) {
                    String str = draftBoxFragment.x;
                    if (str == null) {
                        str = "error_draft_fragment";
                    }
                    DraftMobUtils.LJI(str, mutableList);
                }
                C1G59.LIZJ(c0gfs, "After DraftDataProvider.getDraftDataV2()");
                if (!draftBoxFragment.u) {
                    draftBoxFragment.N.LIZ(draftBoxFragment.getActivity(), draftBoxFragment.v, mutableList);
                    ((Keva) DraftMonitorLog.LJFF.getValue()).clear();
                }
                if (AICreationQueryTaskEnterDraftSwitch.INSTANCE.getEnable()) {
                    AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL = C2268221DjV.LIZ().LJJLIL();
                    aICreationQueueServiceImplLJJLIL.getClass();
                    AIGCSubmitTaskManager aIGCSubmitTaskManager = AIGCSubmitTaskManager.LIZ;
                    AigcQuerySource aigcQuerySource = AigcQuerySource.DRAFT_PAGE;
                    aIGCSubmitTaskManager.LJ(aigcQuerySource.getValue());
                    aICreationQueueServiceImplLJJLIL.queryTask(aigcQuerySource.getValue(), 2, null, null, null);
                }
                BuildersKt__Builders_commonKt.launch$default(draftBoxFragment, Dispatchers.getMain(), null, new DraftBoxFragment$refreshDraftList$1(draftBoxFragment, CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList), null), 2, null);
                long jLIZJ = 0;
                if (mutableList != null) {
                    for (BriefAwemeDraft briefAwemeDraft : mutableList) {
                        C426890Gho.LIZ(briefAwemeDraft);
                        jLIZJ += briefAwemeDraft.LIZJ();
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(draftBoxFragment, Dispatchers.getMain(), null, new DraftBoxFragment$normalDraftTotalSize$2(draftBoxFragment, null), 2, null);
                draftBoxFragment.GV(jLIZJ);
                C426070GgU c426070GgU = draftBoxFragment.N;
                String enterFrom = draftBoxFragment.getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = "error_queryDraftDataV2";
                }
                c426070GgU.getClass();
                c426070GgU.LIZLLL = enterFrom;
                draftBoxFragment.N.LJ = new ALambdaS840S0100000_9(draftBoxFragment, 293);
                if (!draftBoxFragment.C) {
                    if (!((List) DraftBoxPrompt.LIZIZ.getValue()).isEmpty()) {
                        draftBoxFragment.N.LIZIZ(draftBoxFragment.getActivity(), mutableList);
                    } else {
                        draftBoxFragment.N.LIZ(draftBoxFragment.getActivity(), draftBoxFragment.v, mutableList);
                    }
                }
            }
        });
    }

    public final void CV() {
        long jLLLLLLJ;
        int iLLLLLL;
        CheckBox startCheckBox;
        ImageView startBtn;
        DmtTextView endBtn;
        DmtTextView endBtn2;
        if (!isAdded()) {
            return;
        }
        if (this.C) {
            ButtonSubTitleBar buttonSubTitleBar = this.g;
            if (buttonSubTitleBar != null) {
                DmtTextView endBtn3 = buttonSubTitleBar.getEndBtn();
                if (endBtn3 != null) {
                    endBtn3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(buttonSubTitleBar.getResources(), R.color.TextPrimary));
                }
                DmtTextView endBtn4 = buttonSubTitleBar.getEndBtn();
                if (endBtn4 != null) {
                    endBtn4.setText(getText(R.string.__res_0x7f11079f));
                }
                HV(((HashSet) this.B).size());
                DmtTextView subTitleView = buttonSubTitleBar.getSubTitleView();
                if (subTitleView != null) {
                    subTitleView.setVisibility(8);
                }
                ImageView startBtn2 = buttonSubTitleBar.getStartBtn();
                if (startBtn2 != null) {
                    startBtn2.setVisibility(4);
                }
                CheckBox startCheckBox2 = buttonSubTitleBar.getStartCheckBox();
                if (startCheckBox2 != null) {
                    startCheckBox2.setVisibility(0);
                }
            }
            if (!this.u) {
                ViewGroup viewGroup = this.o;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                View view = this.f13097m;
                if (view != null) {
                    C948403gV.LIZ(view);
                }
            }
        } else {
            C425840Gg7 c425840Gg7 = this.A;
            if (c425840Gg7 != null) {
                jLLLLLLJ = c425840Gg7.LLLLLLJ();
            } else {
                jLLLLLLJ = 0;
            }
            GV(jLLLLLLJ);
            C425840Gg7 c425840Gg72 = this.A;
            if (c425840Gg72 != null) {
                iLLLLLL = c425840Gg72.LLLLLL();
            } else {
                iLLLLLL = 0;
            }
            IV(iLLLLLL);
            ButtonSubTitleBar buttonSubTitleBar2 = this.g;
            if (buttonSubTitleBar2 != null && (endBtn2 = buttonSubTitleBar2.getEndBtn()) != null) {
                endBtn2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
            }
            ButtonSubTitleBar buttonSubTitleBar3 = this.g;
            if (buttonSubTitleBar3 != null && (endBtn = buttonSubTitleBar3.getEndBtn()) != null) {
                endBtn.setText(getText(R.string.__res_0x7f1107a2));
            }
            ButtonSubTitleBar buttonSubTitleBar4 = this.g;
            if (buttonSubTitleBar4 != null && (startBtn = buttonSubTitleBar4.getStartBtn()) != null) {
                startBtn.setVisibility(0);
            }
            ButtonSubTitleBar buttonSubTitleBar5 = this.g;
            if (buttonSubTitleBar5 != null && (startCheckBox = buttonSubTitleBar5.getStartCheckBox()) != null) {
                startCheckBox.setVisibility(8);
            }
            wV(true);
        }
        C425840Gg7 c425840Gg73 = this.A;
        if (c425840Gg73 != null) {
            c425840Gg73.u = this.C;
            c425840Gg73.LLLLLLLLL();
        }
    }

    public final void zV(C0B8V c0b8v) {
        CreativeMonitorExperiment.LJII("cancel_delete_drafts", new ALambdaS479S0200000_6(this, c0b8v, 88));
    }

    @Override // X.InterfaceC415940GCn
    public final void Y2(int i) {
        if (!this.C) {
            CreativeMonitorExperiment.LJII("click_draft_management_entrance", new ALambdaS893S0100000_9(this, 741));
            this.C = !this.C;
            CV();
            EV();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C318930CVk c318930CVk) {
        if (c318930CVk != null) {
            Fresco.getImagePipeline().evictFromCache(Uri.fromFile(new File(c318930CVk.LIZ)));
            C445820HTl.LIZIZ(c318930CVk.LIZ);
        }
    }

    public final void FV(boolean z) {
        float f;
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            viewGroup.setAlpha(f);
        }
        ViewGroup viewGroup2 = this.r;
        if (viewGroup2 != null) {
            viewGroup2.setEnabled(z);
        }
        View view = this.s;
        if (view != null) {
            view.setEnabled(z);
        }
        TextView textView = this.q;
        if (textView != null) {
            textView.setEnabled(z);
        }
        TextView textView2 = this.f13098t;
        if (textView2 != null) {
            textView2.setEnabled(z);
        }
    }

    public final void GV(long j) {
        Context context;
        if (this.C || (context = getContext()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new DraftBoxFragment$setSubTitle$1(this, context, C19781212Kx.LIZ(j), null), 2, null);
    }

    public final void HV(int i) {
        ButtonSubTitleBar buttonSubTitleBar;
        DmtTextView titleView;
        if (this.C && (buttonSubTitleBar = this.g) != null && (titleView = buttonSubTitleBar.getTitleView()) != null) {
            titleView.setText(getString(R.string.__res_0x7f1107a1, Integer.valueOf(i)));
        }
    }

    public final void wV(boolean z) {
        View view;
        if (!this.u) {
            ((HashSet) this.B).clear();
            FV(false);
            CheckBox checkBox = this.p;
            if (checkBox != null) {
                checkBox.setChecked(false);
            }
            if (z && (view = this.f13097m) != null) {
                C948403gV.LIZJ(view, new ALambdaS840S0100000_9(this, 289));
                return;
            }
            return;
        }
        ((HashSet) this.B).clear();
        View view2 = this.f13097m;
        if (view2 != null) {
            C948403gV.LIZJ(view2, new ALambdaS840S0100000_9(this, 288));
        }
    }

    public final void IV(int i) {
        if (this.C) {
            HV(((HashSet) this.B).size());
        } else {
            ButtonSubTitleBar buttonSubTitleBar = this.g;
            if (buttonSubTitleBar != null) {
                String str = String.format(getText(R.string.__res_0x7f11265d).toString(), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                buttonSubTitleBar.setTitle(str);
            }
        }
        ButtonSubTitleBar buttonSubTitleBar2 = this.g;
        if (buttonSubTitleBar2 != null) {
            buttonSubTitleBar2.setTitleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.R == null) {
            Object systemService = requireActivity().getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            this.R = (PowerManager) systemService;
        }
        PowerManager powerManager = this.R;
        if (powerManager != null) {
            this.S = powerManager.newWakeLock(26, "guestmode:wakelog");
        }
        C0T35.LIZIZ().LIZLLL(getActivity());
        C2268221DjV.LIZ().LJIIZILJ().ce().LJIILIIL(getActivity());
        if (bundle != null) {
            C0TQ4.LIZLLL = true;
        }
    }

    public final Map<String, String> uV(C0B8V c0b8v) {
        String str;
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (Intrinsics.areEqual(c0b8v, C0B8U.LIZ)) {
            str = "direct_delete";
        } else {
            str = "download_delete";
        }
        eventMapBuilderNewBuilder.appendParam("delete_method", str);
        eventMapBuilderNewBuilder.appendParam("draft_cnt", ((HashSet) this.B).size());
        C425840Gg7 c425840Gg7 = this.A;
        int i2 = 0;
        if (c425840Gg7 != null && c425840Gg7.LLLLLILLIL() == ((HashSet) this.B).size()) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_select_all", i);
        eventMapBuilderNewBuilder.appendParam("is_manual_select", this.H ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("enter_method", "batch_select");
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        Set<BriefAwemeDraft> set = this.B;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof AwemeDraft) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((AwemeDraft) it2.next()).LLJJJJ()) {
                i2++;
            }
        }
        eventMapBuilderNewBuilder.appendParam("redpacket_video_cnt", i2);
        return eventMapBuilderNewBuilder.builder();
    }

    public final void vV(C0B8V c0b8v) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AICreationQueueInfo aiCreationQueueInfo;
        Integer numValueOf;
        C425840Gg7 c425840Gg7 = this.A;
        if (c425840Gg7 != null && c425840Gg7.LLLLLILLIL() == ((HashSet) this.B).size()) {
            C426860Ghl.LIZIZ(null, CurdTrackNode.DELETE, "user_delete_all", DraftTrackEvent.NodeStatus.START, null, null);
        }
        CreativeMonitorExperiment.LJII("delete_drafts", new ALambdaS479S0200000_6(this, c0b8v, 87));
        Set<BriefAwemeDraft> selectedDraft = this.B;
        Intrinsics.checkNotNullParameter(selectedDraft, "selectedDraft");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((HashSet) selectedDraft).iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                BriefAwemeDraft briefAwemeDraft = (BriefAwemeDraft) it.next();
                AwemeDraft awemeDraft = null;
                if (briefAwemeDraft instanceof AwemeDraft) {
                    awemeDraft = (AwemeDraft) briefAwemeDraft;
                }
                AICreationEditModel aICreationModel = iAICreationQueueServiceAiCreationQueueService.getAICreationModel(awemeDraft);
                if (aICreationModel != null && (aiCreationQueueInfo = aICreationModel.getAiCreationQueueInfo()) != null && (numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus())) != null) {
                    if (numValueOf.intValue() == 1) {
                        i++;
                    } else if (numValueOf.intValue() == -1) {
                        i2++;
                    }
                }
                AICreationTaskInfo aICreationTaskInfoByDraftId = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfoByDraftId(briefAwemeDraft.LIZIZ());
                if (aICreationTaskInfoByDraftId != null) {
                    arrayList.add(Integer.valueOf(IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(aICreationTaskInfoByDraftId.getAigcType()))));
                    arrayList2.add(aICreationTaskInfoByDraftId.getEffectId());
                }
            }
            iAICreationQueueServiceAiCreationQueueService.mobDeleteTask(i, i2, arrayList, arrayList2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delete Draft, draft_cnt = ");
        sb.append(((HashSet) this.B).size());
        sb.append(", is_select_all = false");
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        C425840Gg7 c425840Gg72 = this.A;
        if (c425840Gg72 != null) {
            c425840Gg72.LLLLLJIL();
        }
        wV(false);
        this.C = false;
        CV();
    }

    public final void AV(final C0B8V from) {
        String string;
        String string2;
        String strRelease;
        InterfaceC428000Gjb interfaceC428000Gjb;
        TextView textViewLIZ;
        AigcInfoModel aigcInfoModel;
        AigcLivePhotoInfo aigcLivePhotoInfo;
        String taskId;
        String taskId2;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        RedPacketInfo redPacketInfoLJLLILLLL;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!isAdded()) {
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Set<BriefAwemeDraft> set = this.B;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof AwemeDraft) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it2.hasNext()) {
            AwemeDraft awemeDraft = (AwemeDraft) it2.next();
            if (awemeDraft.LLJJJJ() && (redPacketInfoLJLLILLLL = awemeDraft.LJLLILLLL()) != null && redPacketInfoLJLLILLLL.c2cHasPaid()) {
                z2 = true;
            }
            if (awemeDraft.LLILLL()) {
                z = true;
            }
            AICreationQueueInfo aICreationQueueInfoLIZIZ = C426180Ggf.LIZIZ(awemeDraft);
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
            String taskId3 = null;
            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
                aigcInfoModel = editPageEffectData.getAigcInfoModel();
            } else {
                aigcInfoModel = null;
            }
            if (aICreationQueueInfoLIZIZ != null && aICreationQueueInfoLIZIZ.isInProgress()) {
                linkedHashMap2.put(awemeDraft.LJJIII(), aICreationQueueInfoLIZIZ.getTaskId());
                linkedHashMap.put(aICreationQueueInfoLIZIZ.getTaskId(), Integer.valueOf(C426180Ggf.LIZ(awemeDraft)));
            } else if (aigcInfoModel != null && (aigcLivePhotoInfo = aigcInfoModel.getAigcLivePhotoInfo()) != null && aigcLivePhotoInfo.taskIsRunning()) {
                AigcLivePhotoInfo aigcLivePhotoInfo2 = aigcInfoModel.getAigcLivePhotoInfo();
                if (aigcLivePhotoInfo2 != null) {
                    taskId = aigcLivePhotoInfo2.getTaskId();
                } else {
                    taskId = null;
                }
                if (StringExtKt.isNotNullOrEmpty(taskId)) {
                    String strLJJIII = awemeDraft.LJJIII();
                    AigcLivePhotoInfo aigcLivePhotoInfo3 = aigcInfoModel.getAigcLivePhotoInfo();
                    if (aigcLivePhotoInfo3 != null) {
                        taskId2 = aigcLivePhotoInfo3.getTaskId();
                    } else {
                        taskId2 = null;
                    }
                    Intrinsics.checkNotNull(taskId2);
                    linkedHashMap2.put(strLJJIII, taskId2);
                    AigcLivePhotoInfo aigcLivePhotoInfo4 = aigcInfoModel.getAigcLivePhotoInfo();
                    if (aigcLivePhotoInfo4 != null) {
                        taskId3 = aigcLivePhotoInfo4.getTaskId();
                    }
                    Intrinsics.checkNotNull(taskId3);
                    linkedHashMap.put(taskId3, Integer.valueOf(C426180Ggf.LIZ(awemeDraft)));
                }
            }
        }
        CreativeMonitorExperiment.LJII("draft_delete_dialogue_show", new ALambdaS479S0200000_6(this, from, 89));
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (!z && !z2) {
            if (Intrinsics.areEqual(from, C0B8U.LIZ)) {
                if (this.A != null) {
                    int size = ((HashSet) this.B).size();
                    Iterator it3 = ((HashSet) this.B).iterator();
                    long jLIZJ = 0;
                    while (it3.hasNext()) {
                        jLIZJ += ((BriefAwemeDraft) it3.next()).LIZJ();
                    }
                    if (AICreationCancelInProgressTask.LIZIZ() && (!linkedHashMap.isEmpty())) {
                        string2 = context.getString(R.string.__res_0x7f1103ad);
                    } else {
                        string2 = "";
                    }
                    Intrinsics.checkNotNull(string2);
                    if (size > 0 && jLIZJ > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(context.getString(R.string.__res_0x7f112324, Integer.valueOf(size), C19781212Kx.LIZ(jLIZJ)));
                        sb.append(string2);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(context.getString(R.string.__res_0x7f112326, Integer.valueOf(size)));
                        sb2.append(string2);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    String string3 = context.getString(R.string.__res_0x7f112321);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = context.getString(R.string.__res_0x7f112328);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String string5 = context.getString(R.string.__res_0x7f11232b);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    C1DRD c1drd = new C1DRD();
                    C2260271DSc c2260271DSc = c1drd.LIZ;
                    c2260271DSc.LIZ = strRelease;
                    c2260271DSc.LIZIZ = string5;
                    c2260271DSc.LJIILL = false;
                    c2260271DSc.LJIILLIIL = false;
                    c1drd.LIZIZ(string4, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$onDeleteDraft$5

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$onDeleteDraft$5$1", f = "DraftBoxFragment.kt", i = {}, l = {1211}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$onDeleteDraft$5$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public final /* synthetic */ Map<String, Integer> $aiCreationRunningTaskIds;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(Map<String, Integer> map, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$aiCreationRunningTaskIds = map;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$aiCreationRunningTaskIds, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i != 0) {
                                    if (i == 1) {
                                        ResultKt.throwOnFailure(obj);
                                    } else {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    ResultKt.throwOnFailure(obj);
                                    C0GFI c0gfiLIZ = C2268221DjV.LIZ().LJJJI().LIZ();
                                    Map<String, Integer> map = this.$aiCreationRunningTaskIds;
                                    ArrayList arrayList = new ArrayList();
                                    Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
                                    while (it.hasNext()) {
                                        String key = it.next().getKey();
                                        if (key != null) {
                                            arrayList.add(key);
                                        }
                                    }
                                    AITaskDeleteScene aITaskDeleteScene = AITaskDeleteScene.Draft;
                                    this.label = 1;
                                    if (c0gfiLIZ.LIZJ(arrayList, aITaskDeleteScene, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
                            this.a.vV(from);
                            if (!linkedHashMap.isEmpty()) {
                                if (AICreationCancelInProgressTask.LIZIZ()) {
                                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(linkedHashMap, null), 3, null);
                                }
                                IExternalService orNull = IExternalService.Companion.getOrNull();
                                if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                                    iAICreationQueueServiceAiCreationQueueService.cancelRunningTasks(linkedHashMap, linkedHashMap2);
                                }
                            }
                        }
                    });
                    c1drd.LIZ(string3, new ACListenerS244S0200000_9(this, from, 7));
                    c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0Ggb
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            this.a.zV(from);
                        }
                    };
                    this.f13096O = CreativeStyleDialogFactory.LIZ(context, 1502, c1drd);
                    if (string2.length() > 0 && (interfaceC428000Gjb = this.f13096O) != null && (textViewLIZ = interfaceC428000Gjb.LIZ()) != null) {
                        textViewLIZ.setGravity(8388659);
                    }
                    InterfaceC428000Gjb interfaceC428000Gjb2 = this.f13096O;
                    if (interfaceC428000Gjb2 != null) {
                        Resources resources = getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        C426220Ggj.LIZ(interfaceC428000Gjb2, resources);
                    }
                    InterfaceC428000Gjb interfaceC428000Gjb3 = this.f13096O;
                    if (interfaceC428000Gjb3 != null) {
                        interfaceC428000Gjb3.show();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(from, C0B8W.LIZ) || this.A == null || ((HashSet) this.B).size() <= 0) {
                return;
            }
            Iterator it4 = ((HashSet) this.B).iterator();
            long jLIZJ2 = 0;
            while (it4.hasNext()) {
                jLIZJ2 += ((BriefAwemeDraft) it4.next()).LIZJ();
            }
            if (jLIZJ2 > 0) {
                string = context.getString(R.string.__res_0x7f112323, C19781212Kx.LIZ(jLIZJ2));
            } else {
                string = context.getString(R.string.__res_0x7f112325);
            }
            Intrinsics.checkNotNull(string);
            String string6 = context.getString(R.string.__res_0x7f112320);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String string7 = context.getString(R.string.__res_0x7f112327);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            String string8 = context.getString(R.string.__res_0x7f11232a);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            C1DRD c1drd2 = new C1DRD();
            C2260271DSc c2260271DSc2 = c1drd2.LIZ;
            c2260271DSc2.LIZ = string;
            c2260271DSc2.LIZIZ = string8;
            c2260271DSc2.LJIILL = false;
            c2260271DSc2.LJIILLIIL = false;
            c1drd2.LIZIZ(string7, new ACListenerS101S0300000_9(this, from, linkedHashMap, 6));
            c1drd2.LIZ(string6, new ACListenerS244S0200000_9(this, from, 5));
            c1drd2.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0Gga
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.zV(from);
                }
            };
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, 1502, c1drd2);
            this.f13096O = interfaceC428000GjbLIZ;
            if (interfaceC428000GjbLIZ != null) {
                Resources resources2 = getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                C426220Ggj.LIZ(interfaceC428000GjbLIZ, resources2);
            }
            InterfaceC428000Gjb interfaceC428000Gjb4 = this.f13096O;
            if (interfaceC428000Gjb4 != null) {
                interfaceC428000Gjb4.show();
                return;
            }
            return;
        }
        String strLIZ = C426770Ghc.LIZ(R.string.__res_0x7f112336);
        C1DRD c1drd3 = new C1DRD();
        C2260271DSc c2260271DSc3 = c1drd3.LIZ;
        c2260271DSc3.LIZIZ = "是否删除草稿？";
        c2260271DSc3.LIZ = strLIZ;
        c1drd3.LIZIZ("删除", new ACListenerS63S0400000_9(this, from, linkedHashMap, linkedHashMap2, 0));
        c1drd3.LIZ("保留", new ACListenerS244S0200000_9(this, from, 6));
        CreativeStyleDialogFactory.LIZ(context, 1502, c1drd3).show();
    }

    @Override // X.InterfaceC415940GCn
    public final void aQ(View view, AwemeDraft data) {
        int iLLLLLL;
        long jLLLLLLJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.v) {
            String str = this.x;
            if (str == null) {
                str = "error_onDelete";
            }
            DraftMobUtils.LIZLLL(data.LIZJ(), str);
        }
        C426070GgU.LJFF.remove(data.LIZIZ());
        try {
            C425840Gg7 c425840Gg7 = this.A;
            if (c425840Gg7 != null) {
                iLLLLLL = c425840Gg7.LLLLLL();
            } else {
                iLLLLLL = 0;
            }
            IV(iLLLLLL);
            C425840Gg7 c425840Gg72 = this.A;
            if (c425840Gg72 != null) {
                jLLLLLLJ = c425840Gg72.LLLLLLJ();
            } else {
                jLLLLLLJ = 0;
            }
            GV(jLLLLLLJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.dra54", "odel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC415940GCn
    public final void eE(BriefAwemeDraft data, boolean z) {
        TextView textView;
        String string;
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = getContext();
        if (context != null) {
            if (z) {
                ((HashSet) this.B).add(data);
            } else {
                ((HashSet) this.B).remove(data);
            }
            HV(((HashSet) this.B).size());
            TextView textView2 = this.k;
            boolean z2 = false;
            if (textView2 != null) {
                String string2 = context.getString(R.string.__res_0x7f1107a5);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(((HashSet) this.B).size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
            if (this.u && (textView = this.l) != null) {
                Context context2 = getContext();
                if (context2 == null) {
                    string = "";
                } else {
                    Iterator it = ((HashSet) this.B).iterator();
                    long jLIZJ = 0;
                    while (it.hasNext()) {
                        jLIZJ += ((BriefAwemeDraft) it.next()).LIZJ();
                    }
                    DecimalFormat decimalFormat = new DecimalFormat();
                    decimalFormat.setMaximumFractionDigits(1);
                    if (jLIZJ / 1073741824 > 1) {
                        String str2 = decimalFormat.format((jLIZJ * 1.0f) / 1073741824);
                        str2.toString();
                        string = context2.getString(R.string.__res_0x7f117f2c, str2);
                    } else {
                        String str3 = decimalFormat.format((jLIZJ * 1.0f) / Config.DEFAULT_MAX_FILE_LENGTH);
                        str3.toString();
                        string = context2.getString(R.string.__res_0x7f117f2b, str3);
                    }
                }
                textView.setText(string);
            }
            this.G = false;
            if (((HashSet) this.B).size() <= 0) {
                wV(false);
                FV(false);
                CheckBox checkBox = this.p;
                if (checkBox != null) {
                    checkBox.setChecked(false);
                }
            } else {
                FrameLayout frameLayout = this.n;
                if (frameLayout == null || frameLayout.getVisibility() != 0) {
                    if (!this.u) {
                        ViewGroup viewGroup = this.o;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                        }
                        FrameLayout frameLayout2 = this.n;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(8);
                        }
                        View view = this.f13097m;
                        if (view != null) {
                            C948403gV.LIZ(view);
                        }
                    } else {
                        FrameLayout frameLayout3 = this.n;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(0);
                        }
                        ViewGroup viewGroup2 = this.o;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        View view2 = this.f13097m;
                        if (view2 != null) {
                            C948403gV.LIZ(view2);
                        }
                    }
                    FV(true);
                    CheckBox checkBox2 = this.p;
                    if (checkBox2 != null) {
                        C425840Gg7 c425840Gg7 = this.A;
                        if (c425840Gg7 != null && ((HashSet) this.B).size() == c425840Gg7.LLLLLILLIL()) {
                            z2 = true;
                        }
                        checkBox2.setChecked(z2);
                    }
                }
            }
            this.G = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0GYa] */
    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtTextView subTitleView;
        DmtTextView titleView;
        DmtTextView endBtn;
        DmtTextView endBtn2;
        DmtTextView endBtn3;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (view2 = this.f) != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.height = C0RZT.LIZ(activity);
        }
        IV(0);
        final ButtonSubTitleBar buttonSubTitleBar = this.g;
        if (buttonSubTitleBar != null) {
            ImageView startBtn = buttonSubTitleBar.getStartBtn();
            if (startBtn != null) {
                startBtn.setVisibility(0);
            }
            DmtTextView endBtn4 = buttonSubTitleBar.getEndBtn();
            if (endBtn4 != null) {
                endBtn4.setVisibility(0);
            }
            TimonTransmit.android_view_View_post(buttonSubTitleBar, new Runnable() { // from class: X.0Gg6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtTextView endBtn5;
                    if (this.a.isAdded() && (endBtn5 = buttonSubTitleBar.getEndBtn()) != null) {
                        endBtn5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(buttonSubTitleBar.getResources(), R.color.TextPrimary));
                    }
                }
            });
        }
        ButtonSubTitleBar buttonSubTitleBar2 = this.g;
        if (buttonSubTitleBar2 != null && (endBtn3 = buttonSubTitleBar2.getEndBtn()) != null) {
            endBtn3.setText(getText(R.string.__res_0x7f1107a2));
        }
        final ButtonSubTitleBar buttonSubTitleBar3 = this.g;
        if (buttonSubTitleBar3 != null) {
            DmtTextView endBtn5 = buttonSubTitleBar3.getEndBtn();
            if (endBtn5 != null) {
                endBtn5.setFontType(FontName.MEDIUM);
            }
            DmtTextView endBtn6 = buttonSubTitleBar3.getEndBtn();
            if (endBtn6 != null) {
                endBtn6.setBackgroundColor(0);
            }
            TimonTransmit.android_view_View_post(buttonSubTitleBar3, new Runnable() { // from class: X.0GgZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView startBtn2 = buttonSubTitleBar3.getStartBtn();
                    if (startBtn2 != null) {
                        startBtn2.setImageResource(R.drawable.__res_0x7f0806d0);
                    }
                }
            });
        }
        RecyclerView recyclerView = this.j;
        Typeface typeface = null;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            if (!this.u) {
                recyclerView.setLayoutManager(new WrapGridLayoutManager(getActivity(), 3));
                final int iDip2Px = (int) UIUtils.dip2Px(recyclerView.getContext(), 1.0f);
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.0Dwc
                    public final int a;

                    {
                        this.a = iDip2Px;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                        GridLayoutManager gridLayoutManager;
                        GridLayoutManager.LayoutParams layoutParams2;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view3, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                            if ((layoutParams3 instanceof GridLayoutManager.LayoutParams) && (layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams3) != null) {
                                int spanCount = gridLayoutManager.getSpanCount();
                                if (1 == layoutParams2.getSpanSize()) {
                                    int spanIndex = layoutParams2.getSpanIndex();
                                    int i = this.a;
                                    outRect.left = (spanIndex * i) / spanCount;
                                    outRect.right = i - (((spanIndex + 1) * i) / spanCount);
                                    outRect.top = i;
                                }
                            }
                        }
                    }
                });
                recyclerView.setRecycledViewPool(C426190Ggg.LIZ(getActivity()));
                Map<ImageView, CloseableReference<CloseableImage>> map = this.E;
                boolean z = this.v;
                boolean z2 = this.w;
                String enterFrom = getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = "";
                }
                this.A = new C425840Gg7(this, map, this, z, z2, enterFrom);
                recyclerView.setItemAnimator(null);
            }
        }
        C425840Gg7 c425840Gg7 = this.A;
        if (c425840Gg7 != 0) {
            c425840Gg7.setShowFooter(false);
            c425840Gg7.LLLLLLL(new InterfaceC415830GCc() { // from class: X.0GYa
                @Override // X.InterfaceC415830GCc
                public final void LIZ() {
                    DraftBoxFragment draftBoxFragment = this.LIZ;
                    if (draftBoxFragment.v) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1122e2, draftBoxFragment.getContext());
                    }
                    FragmentActivity activity2 = draftBoxFragment.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }
            });
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.A);
            }
        }
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        ButtonSubTitleBar buttonSubTitleBar4 = this.g;
        if (buttonSubTitleBar4 != null && (endBtn = buttonSubTitleBar4.getEndBtn()) != null) {
            endBtn.setTextColor(-1);
            endBtn.setLineSpacing(endBtn.getResources().getDimension(R.dimen.__res_0x7f070508), 1.0f);
            endBtn.setTextSize(0, endBtn.getResources().getDimension(R.dimen.__res_0x7f07050a));
            try {
                ButtonSubTitleBar buttonSubTitleBar5 = this.g;
                if (buttonSubTitleBar5 != null && (endBtn2 = buttonSubTitleBar5.getEndBtn()) != null) {
                    typeface = endBtn2.getTypeface();
                }
                endBtn.setTypeface(Typeface.create(typeface, 0), 0);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra4.dra54", "adjustNewDraftUI", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            endBtn.setTextSize(1, 15.0f);
        }
        ButtonSubTitleBar buttonSubTitleBar6 = this.g;
        if (buttonSubTitleBar6 != null && (titleView = buttonSubTitleBar6.getTitleView()) != null) {
            titleView.setTextSize(1, 16.0f);
        }
        ButtonSubTitleBar buttonSubTitleBar7 = this.g;
        if (buttonSubTitleBar7 != null && (subTitleView = buttonSubTitleBar7.getSubTitleView()) != null) {
            subTitleView.setVisibility(4);
        }
        DraftServiceOld.LIZ.getDataWatcher().registerListener(this.V);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0174  */
    @Override // X.InterfaceC415940GCn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void px(int r18, com.ss.android.ugc.aweme.draft.model.AwemeDraft r19) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment.px(int, com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
    }

    @Override // X.InterfaceC415940GCn
    public final void qp(int i, BriefAwemeDraft data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("select_drafts", new ALambdaS4S0111000_9(this, i, z, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        CheckBox checkBox;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.F = System.currentTimeMillis();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.u = arguments.getBoolean("is_disk_manage_mode", false);
            this.x = arguments.getString("enter_draft_box_from", "");
            this.y = arguments.getString("enter_draft_box_method", "");
            this.z = arguments.getString("enter_draft_box_shoot_way", "");
        }
        String str = this.x;
        CheckBox checkBox2 = null;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "deep_clean", false, 2, (Object) null)) {
            this.v = true;
        }
        if (Intrinsics.areEqual(this.x, "album_panel")) {
            this.w = true;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1281, viewGroup, false);
        this.K = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.g = (ButtonSubTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title_bar);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.status_bar);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ghc);
        if (dmtStatusView != null) {
            this.h = dmtStatusView;
            dmtStatusView.setVisibility(0);
        }
        this.j = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vqv);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2at_res_0x7f0ab82a);
        if (this.u) {
            if (this.l == null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2fc_res_0x7f0ab8e1);
                this.l = textView;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
            TextView textView2 = this.l;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ocn);
        this.n = frameLayout;
        if (this.u && frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS43S0100000_6(this, 600));
        }
        if (this.u) {
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 5.0f);
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setPadding(textView3.getPaddingLeft(), iDip2Px, textView3.getPaddingRight(), textView3.getPaddingBottom());
            }
        } else {
            TextView textView4 = this.k;
            if (textView4 != null) {
                layoutParams = textView4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.gravity = 17;
                layoutParams2.topMargin = 0;
                TextView textView5 = this.k;
                if (textView5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, layoutParams2);
                }
            }
        }
        ButtonSubTitleBar buttonSubTitleBar = this.g;
        if (buttonSubTitleBar != null) {
            buttonSubTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$initView$3
                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }

                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    DraftBoxFragment draftBoxFragment = this.a;
                    if (!draftBoxFragment.C) {
                        CreativeMonitorExperiment.LJII("click_draft_management_entrance", new ALambdaS893S0100000_9(draftBoxFragment, 739));
                        if (((List) DraftBoxPrompt.LIZIZ.getValue()).isEmpty()) {
                            DraftBoxFragment draftBoxFragment2 = this.a;
                            if (!draftBoxFragment2.u) {
                                C426070GgU c426070GgU = draftBoxFragment2.N;
                                c426070GgU.getClass();
                                C1G59.LJIILIIL(C0GFS.LIZIZ, "DraftPromptPublishProcessor enterSelection");
                                DuxPopupNotice duxPopupNotice = c426070GgU.LIZIZ;
                                if (duxPopupNotice != null) {
                                    duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                                }
                                c426070GgU.LIZIZ = null;
                            }
                        }
                    } else if (((List) DraftBoxPrompt.LIZIZ.getValue()).isEmpty()) {
                        DraftBoxFragment draftBoxFragment3 = this.a;
                        if (!draftBoxFragment3.u) {
                            draftBoxFragment3.N.LIZ(draftBoxFragment3.getActivity(), this.a.v, null);
                        }
                    }
                    DraftBoxFragment draftBoxFragment4 = this.a;
                    draftBoxFragment4.C = !draftBoxFragment4.C;
                    draftBoxFragment4.CV();
                    this.a.EV();
                }
            });
        }
        TextView textView6 = this.k;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS43S0100000_6(this, 601));
        }
        if (this.f13097m == null) {
            View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iyc)).inflate();
            this.f13097m = viewInflate;
            if (viewInflate != null) {
                C948403gV.LIZJ(viewInflate, null);
            }
        }
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ghd);
        ButtonSubTitleBar buttonSubTitleBar2 = this.g;
        if (buttonSubTitleBar2 != null && (checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(buttonSubTitleBar2, R.id.c83)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$initView$5$1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    CharSequence text;
                    List<T> list;
                    DraftBoxFragment draftBoxFragment = this.a;
                    boolean z2 = true;
                    if (draftBoxFragment.G) {
                        C425840Gg7 c425840Gg7 = draftBoxFragment.A;
                        if (c425840Gg7 != null && (list = c425840Gg7.f3277m) != 0 && list.size() > 0) {
                            if (!DraftBoxChooseAllFlashAndManagerFlash.LIZ()) {
                                for (T t2 : c425840Gg7.f3277m) {
                                    if (!(t2 instanceof C0GHD)) {
                                        t2.LJI(z);
                                        InterfaceC415940GCn<? extends BriefAwemeDraft> interfaceC415940GCn = c425840Gg7.q;
                                        Intrinsics.checkNotNull(t2);
                                        interfaceC415940GCn.eE(t2, z);
                                    }
                                }
                                c425840Gg7.notifyDataSetChanged();
                            } else {
                                ArrayList arrayList = new ArrayList(c425840Gg7.f3277m);
                                for (T t3 : c425840Gg7.f3277m) {
                                    if (!(t3 instanceof C0GHD) && t3.LJFF() != z) {
                                        t3.LJI(z);
                                        InterfaceC415940GCn<? extends BriefAwemeDraft> interfaceC415940GCn2 = c425840Gg7.q;
                                        Intrinsics.checkNotNull(t3);
                                        interfaceC415940GCn2.eE(t3, z);
                                    }
                                }
                                List<T> mItems = c425840Gg7.f3277m;
                                Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
                                DiffUtil.calculateDiff(new C425850Gg8(mItems, arrayList)).dispatchUpdatesTo(c425840Gg7);
                            }
                        }
                        DraftBoxFragment draftBoxFragment2 = this.a;
                        CheckBox checkBox3 = draftBoxFragment2.p;
                        if (checkBox3 != null) {
                            if (((HashSet) draftBoxFragment2.B).size() == 0) {
                                z2 = false;
                            }
                            checkBox3.setChecked(z2);
                        }
                        this.a.H = false;
                    } else {
                        draftBoxFragment.H = true;
                    }
                    DraftBoxFragment draftBoxFragment3 = this.a;
                    CheckBox checkBox4 = draftBoxFragment3.p;
                    if (checkBox4 != null) {
                        if (z) {
                            text = draftBoxFragment3.getText(R.string.__res_0x7f1107a0);
                        } else {
                            text = draftBoxFragment3.getText(R.string.__res_0x7f1107a4);
                        }
                        checkBox4.setText(text);
                    }
                    CreativeMonitorExperiment.LJII("click_select_all", new ALambdaS80S0110000_9(this.a, z, 30));
                }
            });
            checkBox2 = checkBox;
        }
        this.p = checkBox2;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ph__res_0x7f0a675e);
        if (viewGroup2 != null) {
            this.r = viewGroup2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS40S0100000_2(this, 4212));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._16__res_0x7f0ab6fb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 1129));
        }
        TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._16__res_0x7f0ab6fa);
        if (textView7 != null) {
            this.q = textView7;
            textView7.setText(R.string.__res_0x7f112032);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS40S0100000_2(this, 4213));
        }
        TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._169_res_0x7f0ab6f8);
        if (textView8 != null) {
            this.f13098t = textView8;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS43S0100000_6(this, 602));
        }
        FV(false);
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C426080GgV.LIZIZ());
        sb.append("_has_closed_header_view");
        if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ghj);
            this.M = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04jz
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1224804jz.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1224804jz viewOnClickListenerC1224804jz, View view) {
                        String simpleName;
                        viewOnClickListenerC1224804jz.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC1224804jz.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.DraftBoxFragment$initView$10$1", "com_ss_android_ugc_aweme_tools_draftui_draftbox_DraftBoxFragment$initView$10$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.ghx);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new AccessibilityDelegateCompat() { // from class: X.0hEB
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setRoleDescription(null);
                            info.setClassName(null);
                            info.setText("关闭按钮，关闭后提示不再出现");
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS22S0200000_9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 28));
                }
            }
        }
        CreationGlobalConfig.LIZLLL();
        C428370GkC.LIZIZ(this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
