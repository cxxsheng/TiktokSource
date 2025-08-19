package com.ss.android.ugc.aweme.davinci;

import X.AbstractActivityC706820RhF;
import X.C014Z;
import X.C05EZ;
import X.C098S;
import X.C0S7W;
import X.C0S7X;
import X.C0SB0;
import X.C0SLQ;
import X.C0SLS;
import X.C0SLZ;
import X.C0SN3;
import X.C0SN4;
import X.C0SN5;
import X.C0SNR;
import X.C0SO6;
import X.C0SOF;
import X.C0SU2;
import X.C0SU7;
import X.C0TM2;
import X.C0XNL;
import X.C1115770f24;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1879590yu2;
import X.C1DRD;
import X.C2268221DjV;
import X.C2311121FRr;
import X.C542480L9f;
import X.C706770RhA;
import X.C709860Rm9;
import X.C711600Rox;
import X.C712140Rpp;
import X.C715230Ruo;
import X.C721130SAi;
import X.C721150SAk;
import X.C721230SAs;
import X.C721290SAy;
import X.C722910SHe;
import X.C722920SHf;
import X.C723210SIi;
import X.C723220SIj;
import X.C723230SIk;
import X.C723250SIm;
import X.C723950SLe;
import X.C723970SLg;
import X.C724080SLr;
import X.C724390SMw;
import X.C724400SMx;
import X.C724550SNm;
import X.C726150STq;
import X.C730180Sdp;
import X.C730230Sdu;
import X.InterfaceC1898360zOJ;
import X.InterfaceC674110QPm;
import X.InterfaceC724060SLp;
import X.InterfaceC724110SLu;
import X.InterfaceC724120SLv;
import X.InterfaceC744940T3x;
import Y.ACListenerS30S0200000_17;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS544S0100000_17;
import Y.ACListenerS54S0100000_17;
import Y.ACListenerS7S0101000_2;
import Y.AObjectS155S0100000_17;
import Y.AObjectS74S0200000_17;
import android.animation.Animator;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentSubtitleSticker;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.davinci.accessibility.AccessibilityManager;
import com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider;
import com.ss.android.ugc.aweme.davinci.fullscreen.MaskFullScreenDialog;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedMobEventService;
import com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointNLEHandler;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editframe.btc.EditByteBenchHelper;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.bottom.DefaultBottomPanel;
import com.ss.ugc.android.editor.components.base.EditorPlayground;
import com.ss.ugc.android.editor.components.base.console.ConsoleItemType;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciTransitionController;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.widget.FrameScroller;
import com.ss.ugc.android.editor.track.widget.HorizontalScrollContainer;
import com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class AdvancedEditorActivity extends AbstractActivityC706820RhF implements InterfaceC724110SLu {
    public long A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String G;
    public String H;
    public volatile boolean K;
    public View L;
    public View M;
    public boolean P;
    public AdvancedStickPointNLEHandler U;
    public String V;
    public float W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f9291X;

    /* renamed from: Y, reason: collision with root package name */
    public TextView f9292Y;
    public boolean Z;
    public NLEEditorContext k;
    public InterfaceC744940T3x l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f9293m;
    public Boolean n;
    public C730180Sdp p;
    public TrackPanel q;
    public DefaultBottomPanel r;
    public C0SN4 s;

    /* renamed from: t, reason: collision with root package name */
    public MaskFullScreenDialog f9294t;
    public EditorPlayground v;
    public int w;
    public boolean x;
    public String y;
    public Map<Integer, View> j = new LinkedHashMap();
    public final ArrayList<AVMusic> o = new ArrayList<>();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 23));
    public boolean z = true;
    public final C709860Rm9 E = new C709860Rm9();
    public final ArrayList<InterfaceC724060SLp> F = new ArrayList<>();
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 21));

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9289J = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 20));
    public final C724390SMw N = new C0SNR() { // from class: X.0SMw
        @Override // X.C0SNR
        public final void LIZ() {
            AdvancedEditorActivity advancedEditorActivity = this.LIZ;
            InterfaceC744940T3x interfaceC744940T3x = advancedEditorActivity.l;
            if (interfaceC744940T3x != null) {
                NLEEditorContext nLEEditorContext = advancedEditorActivity.k;
                if (nLEEditorContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext = null;
                }
                Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContext);
                mapLIZ.put("to_status", "off");
                AdvancedEditMobHelperKt.LJJJIL(interfaceC744940T3x, mapLIZ);
            }
        }

        @Override // X.C0SNR
        public final void LIZIZ(boolean z) {
            String str;
            AdvancedEditorActivity advancedEditorActivity = this.LIZ;
            InterfaceC744940T3x interfaceC744940T3x = advancedEditorActivity.l;
            if (interfaceC744940T3x != null) {
                NLEEditorContext nLEEditorContext = advancedEditorActivity.k;
                if (nLEEditorContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext = null;
                }
                Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContext);
                if (z) {
                    str = "play";
                } else {
                    str = "stop";
                }
                mapLIZ.put("click_type", str);
                mapLIZ.put("is_full_screen", ProfileManager.VERSION);
                mapLIZ.put("enter_from", "full_screen");
                AdvancedEditMobHelperKt.LJJJJ(interfaceC744940T3x, mapLIZ);
            }
        }
    };

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9290O = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 27));
    public final C724400SMx Q = new InterfaceC674110QPm() { // from class: X.0SMx
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v34, types: [T, android.view.View, androidx.constraintlayout.widget.ConstraintLayout] */
        @Override // X.InterfaceC674110QPm
        public final void LIZ(View view, ConsoleItemType type) {
            HorizontalScrollContainer horizontalScrollContainer;
            TextView textView;
            TextView textView2;
            LinearLayout linearLayout;
            FrameScroller frameScroller;
            MultiCustomTrackLayout multiCustomTrackLayout;
            ImageView imageView;
            ImageView imageView2;
            ViewGroup viewGroup;
            RoundedCornerMaskView roundedCornerMaskView;
            ImageView imageView3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            CommonGestureLayout commonGestureLayout;
            Object parent;
            View viewFindViewById;
            DefaultBottomPanel defaultBottomPanel;
            C724460SNd c724460SNdLIZ;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(type, "type");
            ViewGroup viewGroup2 = null;
            NLEEditorContext nLEEditorContext = null;
            NLEEditorContext nLEEditorContext2 = null;
            NLEEditorContext nLEEditorContext3 = null;
            if (type == ConsoleItemType.UNDO) {
                NLEEditorContext nLEEditorContext4 = this.LIZ.k;
                if (nLEEditorContext4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext4 = null;
                }
                NLETrackSlot selectedTrackSlot = nLEEditorContext4.getSelectedTrackSlot();
                if (selectedTrackSlot != null && selectedTrackSlot.getRewind() && (defaultBottomPanel = this.LIZ.r) != null && (c724460SNdLIZ = defaultBottomPanel.LIZ()) != null) {
                    c724460SNdLIZ.LIZJ("type_cut_volume");
                }
                AdvancedEditorActivity advancedEditorActivity = this.LIZ;
                if (advancedEditorActivity.G != null && advancedEditorActivity.H != null) {
                    NLEEditorContext nLEEditorContext5 = advancedEditorActivity.k;
                    if (nLEEditorContext5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext5 = null;
                    }
                    String uuid = C722920SHf.LJIIIZ(nLEEditorContext5).LJII().LIZLLL().getUUID();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exec UNDO::currentCommitId = ");
                    sb.append(uuid);
                    C721270SAw.LIZIZ("Reshoot", StringBuilderCache.release(sb));
                    if (TextUtils.equals(advancedEditorActivity.G, uuid)) {
                        NLEEditorContext nLEEditorContext6 = advancedEditorActivity.k;
                        if (nLEEditorContext6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        } else {
                            nLEEditorContext = nLEEditorContext6;
                        }
                        C722920SHf.LJIIIZ(nLEEditorContext).LJIJI(advancedEditorActivity.H, advancedEditorActivity.G);
                        return;
                    }
                    return;
                }
                return;
            }
            if (type == ConsoleItemType.PLAY) {
                AdvancedEditorActivity advancedEditorActivity2 = this.LIZ;
                NLEEditorContext nLEEditorContext7 = advancedEditorActivity2.k;
                if (nLEEditorContext7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext7 = null;
                }
                nLEEditorContext7.getEnvVariables().LIZIZ(Boolean.TRUE, "is_playing_in_full_screen", false);
                NLEEditorContext nLEEditorContext8 = advancedEditorActivity2.k;
                if (nLEEditorContext8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext8 = null;
                }
                nLEEditorContext8.getPlayer().play();
                NLEEditorContext nLEEditorContext9 = advancedEditorActivity2.k;
                if (nLEEditorContext9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext9 = null;
                }
                nLEEditorContext9.getPlayer().LJIIZILJ(null);
                AdvancedEditorActivity advancedEditorActivity3 = this.LIZ;
                InterfaceC744940T3x interfaceC744940T3x = advancedEditorActivity3.l;
                if (interfaceC744940T3x != null) {
                    NLEEditorContext nLEEditorContext10 = advancedEditorActivity3.k;
                    if (nLEEditorContext10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    } else {
                        nLEEditorContext2 = nLEEditorContext10;
                    }
                    Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContext2);
                    mapLIZ.put("click_type", "play");
                    mapLIZ.put("is_full_screen", "0");
                    mapLIZ.put("enter_from", C712140Rpp.LIZJ(AdvancedEditMobHelperKt.LIZIZ));
                    AdvancedEditMobHelperKt.LJJJJ(interfaceC744940T3x, mapLIZ);
                }
                view.setContentDescription(this.LIZ.getString(R.string.__res_0x7f11036d));
                return;
            }
            if (type == ConsoleItemType.PAUSE) {
                AdvancedEditorActivity advancedEditorActivity4 = this.LIZ;
                NLEEditorContext nLEEditorContext11 = advancedEditorActivity4.k;
                if (nLEEditorContext11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext11 = null;
                }
                nLEEditorContext11.getEnvVariables().LIZIZ(Boolean.FALSE, "is_playing_in_full_screen", false);
                NLEEditorContext nLEEditorContext12 = advancedEditorActivity4.k;
                if (nLEEditorContext12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext12 = null;
                }
                nLEEditorContext12.getPlayer().pause();
                NLEEditorContext nLEEditorContext13 = advancedEditorActivity4.k;
                if (nLEEditorContext13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext13 = null;
                }
                nLEEditorContext13.getPlayer().LJIIZILJ(null);
                AdvancedEditorActivity advancedEditorActivity5 = this.LIZ;
                InterfaceC744940T3x interfaceC744940T3x2 = advancedEditorActivity5.l;
                if (interfaceC744940T3x2 != null) {
                    NLEEditorContext nLEEditorContext14 = advancedEditorActivity5.k;
                    if (nLEEditorContext14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    } else {
                        nLEEditorContext3 = nLEEditorContext14;
                    }
                    Map<String, String> mapLIZ2 = C711600Rox.LIZ(nLEEditorContext3);
                    mapLIZ2.put("click_type", "stop");
                    mapLIZ2.put("is_full_screen", "0");
                    mapLIZ2.put("enter_from", C712140Rpp.LIZJ(AdvancedEditMobHelperKt.LIZIZ));
                    AdvancedEditMobHelperKt.LJJJJ(interfaceC744940T3x2, mapLIZ2);
                }
                view.setContentDescription(this.LIZ.getString(R.string.__res_0x7f11036e));
                return;
            }
            if (type != ConsoleItemType.FULL_SCREEN) {
                return;
            }
            MaskFullScreenDialog maskFullScreenDialog = this.LIZ.f9294t;
            if (maskFullScreenDialog != null) {
                maskFullScreenDialog.setOnFullScreenDialogAnimationListener(null);
                MaskFullScreenDialog maskFullScreenDialog2 = this.LIZ.f9294t;
                if (maskFullScreenDialog2 != null) {
                    maskFullScreenDialog2.setOnFullScreenDialogControlBarActionListener(null);
                }
                this.LIZ.f9294t = null;
            }
            AdvancedEditorActivity advancedEditorActivity6 = this.LIZ;
            InterfaceC744940T3x interfaceC744940T3x3 = advancedEditorActivity6.l;
            if (interfaceC744940T3x3 != null) {
                NLEEditorContext nLEEditorContext15 = advancedEditorActivity6.k;
                if (nLEEditorContext15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext15 = null;
                }
                Map<String, String> mapLIZ3 = C711600Rox.LIZ(nLEEditorContext15);
                mapLIZ3.put("to_status", "on");
                AdvancedEditMobHelperKt.LJJJIL(interfaceC744940T3x3, mapLIZ3);
            }
            AdvancedEditorActivity advancedEditorActivity7 = this.LIZ;
            NLEEditorContext nLEEditorContext16 = advancedEditorActivity7.k;
            if (nLEEditorContext16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext16 = null;
            }
            advancedEditorActivity7.P = nLEEditorContext16.getPlayer().isPlaying();
            AdvancedEditorActivity context = this.LIZ;
            C724410SMy c724410SMy = new C724410SMy();
            Intrinsics.checkNotNullParameter(context, "context");
            c724410SMy.LIZIZ = context;
            C730180Sdp c730180Sdp = this.LIZ.p;
            Intrinsics.checkNotNull(c730180Sdp);
            c724410SMy.LIZ = c730180Sdp.LJIIIZ;
            NLEEditorContext nLEEditorContext17 = this.LIZ.k;
            if (nLEEditorContext17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext17 = null;
            }
            c724410SMy.LIZJ = nLEEditorContext17.getNleSession();
            NLEEditorContext nLEEditorContext18 = this.LIZ.k;
            if (nLEEditorContext18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext18 = null;
            }
            NLEModel nleModel = C722920SHf.LJIIJ(nLEEditorContext18);
            Intrinsics.checkNotNullParameter(nleModel, "nleModel");
            c724410SMy.LIZLLL = nleModel;
            InterfaceC744940T3x interfaceC744940T3x4 = this.LIZ.l;
            if (interfaceC744940T3x4 != null && interfaceC744940T3x4.Hr()) {
                c724410SMy.LJ = 0.75f;
                c724410SMy.LJFF = 0.09f;
            }
            Context context2 = c724410SMy.LIZIZ;
            Intrinsics.checkNotNull(context2);
            MaskFullScreenDialog maskFullScreenDialog3 = new MaskFullScreenDialog(context2, R.style.__res_0x7f12048d);
            Context context3 = c724410SMy.LIZIZ;
            Intrinsics.checkNotNull(context3);
            Object systemService = context3.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d0b8e, (ViewGroup) null);
            maskFullScreenDialog3.root = viewInflate;
            maskFullScreenDialog3.surfaceView = c724410SMy.LIZ;
            maskFullScreenDialog3.stickerView = null;
            maskFullScreenDialog3.displayView = null;
            maskFullScreenDialog3.mediaSession = c724410SMy.LIZJ;
            maskFullScreenDialog3.nleModel = c724410SMy.LIZLLL;
            maskFullScreenDialog3.maskDisplayRatio = c724410SMy.LJ;
            maskFullScreenDialog3.maskCornerRadius = c724410SMy.LJFF;
            Intrinsics.checkNotNull(viewInflate);
            maskFullScreenDialog3.setContentView(viewInflate);
            Window window = maskFullScreenDialog3.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, R.color.__res_0x7f0603d9);
            }
            Window window2 = maskFullScreenDialog3.getWindow();
            if (window2 != null) {
                window2.setStatusBarColor(0);
            }
            Window window3 = maskFullScreenDialog3.getWindow();
            if (window3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
            }
            View view2 = maskFullScreenDialog3.root;
            if (view2 != null) {
                horizontalScrollContainer = (HorizontalScrollContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kvv);
            } else {
                horizontalScrollContainer = null;
            }
            maskFullScreenDialog3.horizontalScrollContainer = horizontalScrollContainer;
            View view3 = maskFullScreenDialog3.root;
            if (view3 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ygy);
            } else {
                textView = null;
            }
            maskFullScreenDialog3.tvTotalTime = textView;
            View view4 = maskFullScreenDialog3.root;
            if (view4 != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.w6h);
            } else {
                textView2 = null;
            }
            maskFullScreenDialog3.tvCurTime = textView2;
            View view5 = maskFullScreenDialog3.root;
            if (view5 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ppb);
            } else {
                linearLayout = null;
            }
            maskFullScreenDialog3.llProgressContainer = linearLayout;
            View view6 = maskFullScreenDialog3.root;
            if (view6 != null) {
                frameScroller = (FrameScroller) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.jjz);
            } else {
                frameScroller = null;
            }
            maskFullScreenDialog3.frameScroller = frameScroller;
            View view7 = maskFullScreenDialog3.root;
            if (view7 != null) {
                multiCustomTrackLayout = (MultiCustomTrackLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.rnb);
            } else {
                multiCustomTrackLayout = null;
            }
            maskFullScreenDialog3.multiTrackLayout = multiCustomTrackLayout;
            if (multiCustomTrackLayout != null) {
                multiCustomTrackLayout.setLongClickEnable(false);
            }
            MultiCustomTrackLayout multiCustomTrackLayout2 = maskFullScreenDialog3.multiTrackLayout;
            if (multiCustomTrackLayout2 != null) {
                multiCustomTrackLayout2.setSlotClickEnable(false);
            }
            View view8 = maskFullScreenDialog3.root;
            if (view8 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.m2__res_0x7f0a57c9);
            } else {
                imageView = null;
            }
            maskFullScreenDialog3.ivFullScreen = imageView;
            View view9 = maskFullScreenDialog3.root;
            if (view9 != null) {
                imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.z4q);
            } else {
                imageView2 = null;
            }
            maskFullScreenDialog3.ivCover = imageView2;
            View view10 = maskFullScreenDialog3.root;
            if (view10 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._47h_res_0x7f0ac9f4);
            } else {
                viewGroup = null;
            }
            maskFullScreenDialog3.coverContainer = viewGroup;
            View view11 = maskFullScreenDialog3.root;
            if (view11 != null) {
                roundedCornerMaskView = (RoundedCornerMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._47j_res_0x7f0ac9f6);
            } else {
                roundedCornerMaskView = null;
            }
            maskFullScreenDialog3.coverMask = roundedCornerMaskView;
            float f = maskFullScreenDialog3.maskDisplayRatio;
            if (f > 0.0f && roundedCornerMaskView != null) {
                float f2 = maskFullScreenDialog3.maskCornerRadius;
                roundedCornerMaskView.h = true;
                roundedCornerMaskView.f = f;
                roundedCornerMaskView.g = f2;
                roundedCornerMaskView.setVisibility(0);
            }
            View view12 = maskFullScreenDialog3.root;
            if (view12 != null) {
                imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.iv_play);
            } else {
                imageView3 = null;
            }
            maskFullScreenDialog3.ivPlay = imageView3;
            View view13 = maskFullScreenDialog3.root;
            if (view13 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.npr);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            maskFullScreenDialog3.ivTime = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            ImageView imageView4 = maskFullScreenDialog3.ivFullScreen;
            if (imageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS42S0100000_4(maskFullScreenDialog3, 217));
            }
            View view14 = maskFullScreenDialog3.root;
            if (view14 != null) {
                commonGestureLayout = (CommonGestureLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.c_t_res_0x7f0a19a7);
            } else {
                commonGestureLayout = null;
            }
            maskFullScreenDialog3.gestureLayout = commonGestureLayout;
            if (commonGestureLayout != null) {
                commonGestureLayout.setScene(GestureScene.ADV_FULL);
            }
            ImageView imageView5 = maskFullScreenDialog3.ivPlay;
            if (imageView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS30S0200000_17(c724410SMy, maskFullScreenDialog3, 1));
            }
            HashMap<String, Object> map = C0SO6.LIZ;
            if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
                ImageView imageView6 = maskFullScreenDialog3.ivPlay;
                if (imageView6 != null) {
                    Context context4 = imageView6.getContext();
                    Intrinsics.checkNotNull(context4);
                    imageView6.setContentDescription(context4.getString(R.string.__res_0x7f113429));
                }
                ImageView imageView7 = maskFullScreenDialog3.ivFullScreen;
                if (imageView7 != null) {
                    Context context5 = imageView7.getContext();
                    Intrinsics.checkNotNull(context5);
                    imageView7.setContentDescription(context5.getString(R.string.__res_0x7f112c6c));
                }
            }
            C0SM2 c0sm2 = new C0SM2();
            ViewGroup animView = maskFullScreenDialog3.coverContainer;
            Intrinsics.checkNotNull(animView);
            Intrinsics.checkNotNullParameter(animView, "animView");
            c0sm2.LIZ = animView;
            View targetView = maskFullScreenDialog3.findViewById(R.id.i41);
            Intrinsics.checkNotNull(targetView);
            NLEModel nLEModel = c724410SMy.LIZLLL;
            Intrinsics.checkNotNull(nLEModel);
            nLEModel.LJJJJLI();
            Intrinsics.checkNotNullParameter(targetView, "targetView");
            c0sm2.LIZIZ = targetView;
            c0sm2.LIZJ = 500L;
            c0sm2.LIZLLL = new InterpolatorC729360ScV();
            maskFullScreenDialog3.davinciTransitionController = c0sm2.LIZ();
            maskFullScreenDialog3.initFramePanel();
            maskFullScreenDialog3.setPopUp();
            maskFullScreenDialog3.initListener();
            context.f9294t = maskFullScreenDialog3;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InterfaceC744940T3x interfaceC744940T3x5 = this.LIZ.l;
            if (interfaceC744940T3x5 != null && interfaceC744940T3x5.Hr()) {
                MaskFullScreenDialog maskFullScreenDialog4 = this.LIZ.f9294t;
                if (maskFullScreenDialog4 != null && (viewFindViewById = maskFullScreenDialog4.findViewById(R.id.i41)) != null) {
                    parent = viewFindViewById.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent;
                }
                ?? W4 = this.LIZ.w4();
                objectRef.element = W4;
                W4.setVisibility(4);
                if (viewGroup2 != null) {
                    viewGroup2.addView((View) objectRef.element, 2);
                }
            }
            AdvancedEditorActivity advancedEditorActivity8 = this.LIZ;
            MaskFullScreenDialog maskFullScreenDialog5 = advancedEditorActivity8.f9294t;
            if (maskFullScreenDialog5 != null) {
                maskFullScreenDialog5.setOnFullScreenDialogControlBarActionListener(advancedEditorActivity8.N);
            }
            final AdvancedEditorActivity advancedEditorActivity9 = this.LIZ;
            MaskFullScreenDialog maskFullScreenDialog6 = advancedEditorActivity9.f9294t;
            if (maskFullScreenDialog6 != null) {
                maskFullScreenDialog6.setOnFullScreenDialogAnimationListener(new InterfaceC729300ScP() { // from class: X.0SLW
                    @Override // X.InterfaceC729300ScP
                    public final void LIZ() {
                        NLEEditorContext nLEEditorContext19 = advancedEditorActivity9.k;
                        if (nLEEditorContext19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                            nLEEditorContext19 = null;
                        }
                        nLEEditorContext19.getNleSession().LJI().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(advancedEditorActivity9.getResources(), R.color.__res_0x7f0603d9));
                    }

                    @Override // X.InterfaceC729300ScP
                    public final void LIZIZ() {
                        NLEEditorContext nLEEditorContext19 = advancedEditorActivity9.k;
                        if (nLEEditorContext19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                            nLEEditorContext19 = null;
                        }
                        nLEEditorContext19.getNleSession().LJI().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(advancedEditorActivity9.getResources(), R.color.__res_0x7f06015b));
                        ((Handler) advancedEditorActivity9.I.getValue()).sendEmptyMessageDelayed(4, 50L);
                    }

                    @Override // X.InterfaceC729300ScP
                    public final void LIZJ() {
                        View viewFindViewById2 = advancedEditorActivity9.findViewById(R.id.gp7);
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                        View view15 = objectRef.element;
                        if (view15 != null) {
                            view15.setVisibility(0);
                        }
                        AdvancedEditorActivity advancedEditorActivity10 = advancedEditorActivity9;
                        if (advancedEditorActivity10.P) {
                            NLEEditorContext nLEEditorContext19 = advancedEditorActivity10.k;
                            if (nLEEditorContext19 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                nLEEditorContext19 = null;
                            }
                            nLEEditorContext19.getPlayer().play();
                        }
                    }

                    @Override // X.InterfaceC729300ScP
                    public final void LIZLLL() {
                        View viewFindViewById2 = advancedEditorActivity9.findViewById(R.id.gp7);
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                        View view15 = objectRef.element;
                        if (view15 != null) {
                            view15.setVisibility(4);
                        }
                        advancedEditorActivity9.E4().LJFF = 80.0f;
                        advancedEditorActivity9.E4().LJI = 80.0f;
                        advancedEditorActivity9.E4().LIZ();
                    }
                });
            }
            AdvancedEditorActivity advancedEditorActivity10 = this.LIZ;
            MaskFullScreenDialog maskFullScreenDialog7 = advancedEditorActivity10.f9294t;
            if (maskFullScreenDialog7 == null) {
                return;
            }
            if (DeviceUtils.hasNavBar(advancedEditorActivity10)) {
                maskFullScreenDialog7.setBottomMargin(C0SOF.LIZIZ(28.0f));
            }
            maskFullScreenDialog7.setSystemBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(advancedEditorActivity10.getResources(), R.color.__res_0x7f06015b));
            advancedEditorActivity10.E4().LJFF = 80.0f;
            advancedEditorActivity10.E4().LJI = 80.0f;
            advancedEditorActivity10.E4().LIZIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(maskFullScreenDialog7);
        }
    };
    public final C0SLQ R = new InterfaceC724120SLv() { // from class: X.0SLQ
        @Override // X.InterfaceC724120SLv
        public final void onDone() {
            C0SN5 c0sn5;
            C0SN5 c0sn52;
            AdvancedEditorActivity advancedEditorActivity = this.LIZ;
            C0SN4 c0sn4 = advancedEditorActivity.s;
            NLEEditorContext nLEEditorContext = null;
            if (c0sn4 != null && (c0sn52 = c0sn4.p) != null) {
                NLEEditorContext nLEEditorContext2 = advancedEditorActivity.k;
                if (nLEEditorContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext2 = null;
                }
                boolean zLIZLLL = C722920SHf.LIZLLL(nLEEditorContext2);
                ImageView imageView = c0sn52.LIZ.d;
                Intrinsics.checkNotNull(imageView);
                C0SN4.LIZIZ(imageView, zLIZLLL);
            }
            AdvancedEditorActivity advancedEditorActivity2 = this.LIZ;
            C0SN4 c0sn42 = advancedEditorActivity2.s;
            if (c0sn42 != null && (c0sn5 = c0sn42.p) != null) {
                NLEEditorContext nLEEditorContext3 = advancedEditorActivity2.k;
                if (nLEEditorContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                } else {
                    nLEEditorContext = nLEEditorContext3;
                }
                boolean zLIZJ = C722920SHf.LIZJ(nLEEditorContext);
                ImageView imageView2 = c0sn5.LIZ.e;
                Intrinsics.checkNotNull(imageView2);
                C0SN4.LIZIZ(imageView2, zLIZJ);
            }
        }
    };
    public C721130SAi S = new NLEEditorListener() { // from class: X.0SAi
        @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
        public final void onChanged() {
            NLETrackSlot nLETrackSlot;
            AVMusic music;
            Float fValueOf;
            NLESegment nLESegmentLJJLIIIJILLIZJL;
            NLEResType nLEResTypeLJIIIIZZ;
            NLESegment nLESegmentLJJLIIIJILLIZJL2;
            NLEResType nLEResTypeLJIIIIZZ2;
            NLEResourceNode nLEResourceNodeLJIIJJI;
            NLEResourceNode nLEResourceNodeLJIIJJI2;
            InterfaceC744940T3x interfaceC744940T3x;
            AVMusic music2;
            ArrayList<NLETrackSlot> arrayListLJJLIIJ;
            ArrayList<NLETrackSlot> arrayListLJJLIIJ2;
            NLETrackSlot nLETrackSlot2;
            NLESegmentAudio nLESegmentAudioDynamicCast;
            EditContextModel editContextModel;
            C724460SNd c724460SNdLIZ;
            C724460SNd c724460SNdLIZ2;
            C724460SNd c724460SNdLIZ3;
            InterfaceC744940T3x interfaceC744940T3x2;
            C724460SNd c724460SNdLIZ4;
            NLETrack next;
            ArrayList<NLETrackSlot> arrayListLJJLIIJ3;
            NLENode nLENode;
            InterfaceC744940T3x interfaceC744940T3x3;
            AdvancedEditorActivity advancedEditorActivity = this.LIZ;
            if (advancedEditorActivity.z) {
                InterfaceC744940T3x interfaceC744940T3x4 = advancedEditorActivity.l;
                NLEEditorContext nLEEditorContext = null;
                if (interfaceC744940T3x4 != null) {
                    NLEEditorContext nLEEditorContext2 = advancedEditorActivity.k;
                    if (nLEEditorContext2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext2 = null;
                    }
                    C0S7W.LIZJ(nLEEditorContext2, interfaceC744940T3x4);
                }
                NLEEditorContext nLEEditorContext3 = this.LIZ.k;
                if (nLEEditorContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext3 = null;
                }
                NLEModel nleModel = C722920SHf.LJIIJ(nLEEditorContext3);
                AdvancedEditorActivity advancedEditorActivity2 = this.LIZ;
                NLEEditorContext nLEEditorContext4 = advancedEditorActivity2.k;
                if (nLEEditorContext4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext4 = null;
                }
                NLEEditor nleEditor = C722920SHf.LJIIIZ(nLEEditorContext4);
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLETrack nLETrackLJJJLIIL = nleEditor.LJIIIZ().LJJJLIIL();
                if (nLETrackLJJJLIIL != null) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJLIIL.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it.hasNext()) {
                        NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast2 != null && (interfaceC744940T3x3 = advancedEditorActivity2.l) != null && Intrinsics.areEqual(interfaceC744940T3x3.isMuted(), Boolean.TRUE)) {
                            nLESegmentAudioDynamicCast2.setVolume(0.0f);
                        }
                    }
                }
                NLEEditorContext nLEEditorContext5 = this.LIZ.k;
                if (nLEEditorContext5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext5 = null;
                }
                C0SE4.LIZJ(C722920SHf.LJIIIZ(nLEEditorContext5));
                AdvancedEditorActivity advancedEditorActivity3 = this.LIZ;
                boolean z = true;
                if (advancedEditorActivity3.w == 1) {
                    nleModel.setExtra("stick_point_on_off_key", String.valueOf(advancedEditorActivity3.x));
                    if (this.LIZ.x) {
                        C721120SAh.LJ(true, nleModel);
                        InterfaceC744940T3x interfaceC744940T3x5 = this.LIZ.l;
                        if ((interfaceC744940T3x5 != null && interfaceC744940T3x5.Vr()) || ((interfaceC744940T3x2 = this.LIZ.l) != null && interfaceC744940T3x2.isFromCrash())) {
                            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                            if (arrayListLJJLIIIJL != null) {
                                Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        NLETrack nLETrack = next;
                                        Intrinsics.checkNotNull(nLETrack);
                                        if (C721520SBv.LJIIL(nLETrack)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                NLETrack nLETrack2 = next;
                                if (nLETrack2 != null && (arrayListLJJLIIJ3 = nLETrack2.LJJLIIJ()) != null && (nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ3)) != null) {
                                    AdvancedEditorActivity advancedEditorActivity4 = this.LIZ;
                                    if (!nLENode.hasExtra("audio_stick_points")) {
                                        NLEEditorContext nLEEditorContext6 = advancedEditorActivity4.k;
                                        if (nLEEditorContext6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                            nLEEditorContext6 = null;
                                        }
                                        C721120SAh.LJIIJ(C722920SHf.LJIIJ(nLEEditorContext6));
                                    }
                                }
                            }
                        } else {
                            NLEEditorContext nLEEditorContext7 = this.LIZ.k;
                            if (nLEEditorContext7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                nLEEditorContext7 = null;
                            }
                            C721120SAh.LJIIJ(C722920SHf.LJIIJ(nLEEditorContext7));
                        }
                        DefaultBottomPanel defaultBottomPanel = this.LIZ.r;
                        if (defaultBottomPanel != null && (c724460SNdLIZ4 = defaultBottomPanel.LIZ()) != null) {
                            String string = this.LIZ.getString(R.string.__res_0x7f110369);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            c724460SNdLIZ4.LJFF("music_sync", string);
                        }
                    } else {
                        C721120SAh.LJ(false, nleModel);
                        DefaultBottomPanel defaultBottomPanel2 = this.LIZ.r;
                        if (defaultBottomPanel2 != null && (c724460SNdLIZ3 = defaultBottomPanel2.LIZ()) != null) {
                            c724460SNdLIZ3.LJI(Integer.valueOf(R.drawable.__res_0x7f080339), "music_sync");
                        }
                        DefaultBottomPanel defaultBottomPanel3 = this.LIZ.r;
                        if (defaultBottomPanel3 != null && (c724460SNdLIZ2 = defaultBottomPanel3.LIZ()) != null) {
                            String string2 = this.LIZ.getString(R.string.__res_0x7f110368);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            c724460SNdLIZ2.LJFF("music_sync", string2);
                        }
                        DefaultBottomPanel defaultBottomPanel4 = this.LIZ.r;
                        if (defaultBottomPanel4 != null && (c724460SNdLIZ = defaultBottomPanel4.LIZ()) != null) {
                            c724460SNdLIZ.LIZ("video_range");
                        }
                    }
                }
                InterfaceC744940T3x interfaceC744940T3x6 = this.LIZ.l;
                if (interfaceC744940T3x6 != null && (editContextModel = interfaceC744940T3x6.getEditContextModel()) != null && editContextModel.getOrigin() == 0) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                    while (it3.hasNext()) {
                        it3.next().setExtra("slot_extra_is_import_from_album", "true");
                    }
                }
                NLEEditorContext nLEEditorContext8 = this.LIZ.k;
                if (nLEEditorContext8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext8 = null;
                }
                MutableLiveData mutableLiveDataLIZIZ = C722920SHf.LIZIZ(nLEEditorContext8, "is_music_sync_click_event");
                AdvancedEditorActivity advancedEditorActivity5 = this.LIZ;
                mutableLiveDataLIZIZ.observe(advancedEditorActivity5, new AObjectS155S0100000_17(advancedEditorActivity5, 1));
                AdvancedEditorActivity advancedEditorActivity6 = this.LIZ;
                if (advancedEditorActivity6.w == 1 && advancedEditorActivity6.x) {
                    NLEEditorContext nLEEditorContext9 = advancedEditorActivity6.k;
                    if (nLEEditorContext9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext9 = null;
                    }
                    NLETrack nLETrackLJJJJI = C722920SHf.LJIIJ(nLEEditorContext9).LJJJJI("AudioTrackType", "BGM");
                    if (nLETrackLJJJJI != null && (arrayListLJJLIIJ2 = nLETrackLJJJJI.LJJLIIJ()) != null && (nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ2)) != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL())) != null && nLESegmentAudioDynamicCast.getResource().getDuration() < nLESegmentAudioDynamicCast.getTimeClipEnd()) {
                        nLESegmentAudioDynamicCast.getResource().LJIIJJI(nLESegmentAudioDynamicCast.getTimeClipEnd());
                    }
                }
                NLEEditorContext nLEEditorContext10 = this.LIZ.k;
                if (nLEEditorContext10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext10 = null;
                }
                C721120SAh.LJIIIZ(C722920SHf.LJIIJ(nLEEditorContext10));
                AdvancedEditorActivity advancedEditorActivity7 = this.LIZ;
                NLEEditorContext nLEEditorContext11 = advancedEditorActivity7.k;
                if (nLEEditorContext11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext11 = null;
                }
                NLETrack nLETrackLJJJJI2 = C722920SHf.LJIIJ(nLEEditorContext11).LJJJJI("AudioTrackType", "BGM");
                if (nLETrackLJJJJI2 != null && (arrayListLJJLIIJ = nLETrackLJJJJI2.LJJLIIJ()) != null) {
                    nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ);
                } else {
                    nLETrackSlot = null;
                }
                if (nLETrackSlot != null) {
                    String strLJI = nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJI();
                    if ((strLJI == null || strLJI.length() == 0) && (interfaceC744940T3x = advancedEditorActivity7.l) != null && (music2 = interfaceC744940T3x.getMusic()) != null) {
                        nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIILLIIL(music2.musicName);
                        String musicId = music2.getMusicId();
                        if (musicId == null) {
                            musicId = "";
                        }
                        nLETrackSlot.setExtra("slot_extra_music_id", musicId);
                    }
                    NLESegmentAudio nLESegmentAudioDynamicCast3 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast3 != null && nLESegmentAudioDynamicCast3.getRepeatCount() == NLESegmentAudio.getREPEAT_INFINITE()) {
                        NLESegmentAudio nLESegmentAudioDynamicCast4 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast4 != null) {
                            nLESegmentAudioDynamicCast4.setRepeatCount(NLESegmentAudio.getREPEAT_NORMAL());
                        }
                        NLEEditorContext nLEEditorContext12 = advancedEditorActivity7.k;
                        if (nLEEditorContext12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                            nLEEditorContext12 = null;
                        }
                        long jLJJLIIIJILLIZJL = C722920SHf.LJIIJ(nLEEditorContext12).LJJJLL().LJJLIIIJILLIZJL();
                        if ((nLETrackSlot.LIZIZ() != -2 || nLETrackSlot.LJJLIIIJILLIZJL().getResource().getDuration() < jLJJLIIIJILLIZJL) && (nLETrackSlot.LIZIZ() == -2 || nLETrackSlot.LIZIZ() > jLJJLIIIJILLIZJL || advancedEditorActivity7.w != 1 || advancedEditorActivity7.x)) {
                            nLETrackSlot.LJJIII(nLETrackSlot.LJJLIIIJILLIZJL().getResource().getDuration());
                            while (true) {
                                ArrayList<NLETrackSlot> arrayListLJJLIIJ4 = nLETrackLJJJJI2.LJJLIIJ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ4, "getSortedSlots(...)");
                                long jLIZIZ = ((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ4)).LIZIZ();
                                NLEEditorContext nLEEditorContext13 = advancedEditorActivity7.k;
                                if (nLEEditorContext13 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                    nLEEditorContext13 = null;
                                }
                                if (jLIZIZ >= C722920SHf.LJIIJ(nLEEditorContext13).LJJJLL().LJJLIIIJILLIZJL()) {
                                    break;
                                }
                                NLENode nLENodeDeepClone = nLETrackSlot.deepClone(true);
                                ArrayList<NLETrackSlot> arrayListLJJLIIJ5 = nLETrackLJJJJI2.LJJLIIJ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ5, "getSortedSlots(...)");
                                nLETrackSlot.LJJIJLIJ(((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ5)).LIZIZ());
                                nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + nLETrackSlot.LJJLIIIJILLIZJL().getResource().getDuration());
                                nLETrackLJJJJI2.LJJJJ(NLETrackSlot.LJJJJL(nLENodeDeepClone));
                            }
                            ArrayList<NLETrackSlot> arrayListLJJLIIJ6 = nLETrackLJJJJI2.LJJLIIJ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ6, "getSortedSlots(...)");
                            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.lastOrNull((List) arrayListLJJLIIJ6);
                            if (nLETimeSpaceNode != null) {
                                NLEEditorContext nLEEditorContext14 = advancedEditorActivity7.k;
                                if (nLEEditorContext14 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                    nLEEditorContext14 = null;
                                }
                                nLETimeSpaceNode.LJJIII(C722920SHf.LJIIJ(nLEEditorContext14).LJJJLL().LJJLIIIJILLIZJL());
                            }
                        }
                    }
                }
                NLEEditorContext nLEEditorContext15 = this.LIZ.k;
                if (nLEEditorContext15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext15 = null;
                }
                C721120SAh.LJFF(C722920SHf.LJIIJ(nLEEditorContext15));
                NLEEditorContext nLEEditorContext16 = this.LIZ.k;
                if (nLEEditorContext16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext16 = null;
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL2 = C722920SHf.LJIIJ(nLEEditorContext16).LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
                while (it4.hasNext()) {
                    NLETrack next2 = it4.next();
                    NLETrack nLETrack3 = next2;
                    Intrinsics.checkNotNull(nLETrack3);
                    if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack3), "TEXT_SPEAK")) {
                        arrayList.add(next2);
                    }
                }
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((NLENode) it5.next()).setEnable(false);
                }
                NLEEditorContext nLEEditorContext17 = this.LIZ.k;
                if (nLEEditorContext17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext17 = null;
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL3 = C722920SHf.LJIIJ(nLEEditorContext17).LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
                ArrayList arrayList2 = new ArrayList();
                Iterator<NLETrack> it6 = arrayListLJJLIIIJL3.iterator();
                while (it6.hasNext()) {
                    NLETrack next3 = it6.next();
                    NLETrack nLETrack4 = next3;
                    Intrinsics.checkNotNull(nLETrack4);
                    if (C722920SHf.LJIILJJIL(nLETrack4) == NLETrackType.STICKER) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ7 = nLETrack4.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ7, "getSortedSlots(...)");
                        NLETrackSlot nLETrackSlot3 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ7);
                        if (nLETrackSlot3 != null) {
                            nLESegmentLJJLIIIJILLIZJL = nLETrackSlot3.LJJLIIIJILLIZJL();
                        } else {
                            nLESegmentLJJLIIIJILLIZJL = null;
                        }
                        NLESegmentSubtitleSticker nLESegmentSubtitleStickerLJIIIZ = NLESegmentSubtitleSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL);
                        if (nLESegmentSubtitleStickerLJIIIZ != null && (nLEResourceNodeLJIIJJI2 = nLESegmentSubtitleStickerLJIIIZ.LJIIJJI()) != null) {
                            nLEResTypeLJIIIIZZ = nLEResourceNodeLJIIJJI2.LJIIIIZZ();
                        } else {
                            nLEResTypeLJIIIIZZ = null;
                        }
                        if (nLEResTypeLJIIIIZZ != NLEResType.SUBTITLE_STICKER) {
                            ArrayList<NLETrackSlot> arrayListLJJLIIJ8 = nLETrack4.LJJLIIJ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ8, "getSortedSlots(...)");
                            NLETrackSlot nLETrackSlot4 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ8);
                            if (nLETrackSlot4 != null) {
                                nLESegmentLJJLIIIJILLIZJL2 = nLETrackSlot4.LJJLIIIJILLIZJL();
                            } else {
                                nLESegmentLJJLIIIJILLIZJL2 = null;
                            }
                            NLESegmentSubtitleSticker nLESegmentSubtitleStickerLJIIIZ2 = NLESegmentSubtitleSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL2);
                            if (nLESegmentSubtitleStickerLJIIIZ2 != null && (nLEResourceNodeLJIIJJI = nLESegmentSubtitleStickerLJIIIZ2.LJIIJJI()) != null) {
                                nLEResTypeLJIIIIZZ2 = nLEResourceNodeLJIIJJI.LJIIIIZZ();
                            } else {
                                nLEResTypeLJIIIIZZ2 = null;
                            }
                            if (nLEResTypeLJIIIIZZ2 == NLEResType.AUTOSUBTITLE_STICKER) {
                            }
                        }
                        arrayList2.add(next3);
                    }
                }
                Iterator it7 = arrayList2.iterator();
                while (it7.hasNext()) {
                    ((NLENode) it7.next()).setEnable(false);
                }
                this.LIZ.B4(false);
                AdvancedEditorActivity advancedEditorActivity8 = this.LIZ;
                NLEEditorContext nLEEditorContext18 = advancedEditorActivity8.k;
                if (nLEEditorContext18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext18 = null;
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL4 = C722920SHf.LJIIJ(nLEEditorContext18).LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL4, "getTracks(...)");
                Iterator<NLETrack> it8 = arrayListLJJLIIIJL4.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        break;
                    }
                    NLETrack next4 = it8.next();
                    NLETrack nLETrack5 = next4;
                    Intrinsics.checkNotNull(nLETrack5);
                    if (C722920SHf.LJIILJJIL(nLETrack5) == NLETrackType.STICKER) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ9 = nLETrack5.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ9, "getSortedSlots(...)");
                        NLETrackSlot nLETrackSlot5 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ9);
                        if (nLETrackSlot5 != null && nLETrackSlot5.LJJLIIIJJIZ() != null) {
                            if (next4 != null) {
                                NLEEditorContext nLEEditorContext19 = advancedEditorActivity8.k;
                                if (nLEEditorContext19 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                    nLEEditorContext19 = null;
                                }
                                nLEEditorContext19.getNleSession().LIZJ().LJJII(1);
                            }
                        }
                    }
                }
                this.LIZ.E.getClass();
                Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
                Iterator<NLETrackSlot> it9 = arrayListLJJLIIIJLLLLLLLZ3.iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        break;
                    }
                    NLESegmentAudio nLESegmentAudioDynamicCast5 = NLESegmentAudio.dynamicCast((NLENode) it9.next().LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast5 != null) {
                        fValueOf = Float.valueOf(nLESegmentAudioDynamicCast5.getVolume());
                    } else {
                        fValueOf = null;
                    }
                    if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                        z = false;
                        break;
                    }
                }
                nleModel.LJJJLL().setExtra("is_maintrack_mute", String.valueOf(z));
                InterfaceC744940T3x interfaceC744940T3x7 = this.LIZ.l;
                if (interfaceC744940T3x7 != null && (music = interfaceC744940T3x7.getMusic()) != null) {
                    C722850SGy.LIZIZ(music);
                }
                AdvancedEditorActivity advancedEditorActivity9 = this.LIZ;
                advancedEditorActivity9.z = false;
                if (!advancedEditorActivity9.B) {
                    NLEEditorContext nLEEditorContext20 = advancedEditorActivity9.k;
                    if (nLEEditorContext20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext20 = null;
                    }
                    C722920SHf.LJFF(nLEEditorContext20);
                    NLEEditorContext nLEEditorContext21 = this.LIZ.k;
                    if (nLEEditorContext21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    } else {
                        nLEEditorContext = nLEEditorContext21;
                    }
                    C722920SHf.LJIIIZ(nLEEditorContext).LJIJ(0L, 0L);
                    return;
                }
                NLEEditorContext nLEEditorContext22 = advancedEditorActivity9.k;
                if (nLEEditorContext22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                } else {
                    nLEEditorContext = nLEEditorContext22;
                }
                advancedEditorActivity9.G = C722920SHf.LJIIIZ(nLEEditorContext).LJII().LIZLLL().getUUID();
            }
        }
    };
    public final C721150SAk T = new C722910SHe() { // from class: X.0SAk
        @Override // X.C0SM5
        public final void LIZIZ(Operation op, boolean z) {
            C724460SNd c724460SNdLIZ;
            C724460SNd c724460SNdLIZ2;
            C724460SNd c724460SNdLIZ3;
            C724460SNd c724460SNdLIZ4;
            C724460SNd c724460SNdLIZ5;
            C724460SNd c724460SNdLIZ6;
            Intrinsics.checkNotNullParameter(op, "op");
            AdvancedEditorActivity advancedEditorActivity = this.LIZ;
            NLEEditorContext nLEEditorContext = advancedEditorActivity.k;
            if (nLEEditorContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext = null;
            }
            advancedEditorActivity.x = Boolean.parseBoolean(C722920SHf.LJIIJ(nLEEditorContext).getExtra("stick_point_on_off_key"));
            AdvancedEditorActivity advancedEditorActivity2 = this.LIZ;
            if (advancedEditorActivity2.x) {
                DefaultBottomPanel defaultBottomPanel = advancedEditorActivity2.r;
                if (defaultBottomPanel != null && (c724460SNdLIZ6 = defaultBottomPanel.LIZ()) != null) {
                    c724460SNdLIZ6.LJI(Integer.valueOf(R.drawable.__res_0x7f08033a), "music_sync");
                }
                DefaultBottomPanel defaultBottomPanel2 = this.LIZ.r;
                if (defaultBottomPanel2 != null && (c724460SNdLIZ5 = defaultBottomPanel2.LIZ()) != null) {
                    c724460SNdLIZ5.LIZJ("video_range");
                }
                DefaultBottomPanel defaultBottomPanel3 = this.LIZ.r;
                if (defaultBottomPanel3 != null && (c724460SNdLIZ4 = defaultBottomPanel3.LIZ()) != null) {
                    String string = this.LIZ.getString(R.string.__res_0x7f110369);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    c724460SNdLIZ4.LJFF("music_sync", string);
                    return;
                }
                return;
            }
            DefaultBottomPanel defaultBottomPanel4 = advancedEditorActivity2.r;
            if (defaultBottomPanel4 != null && (c724460SNdLIZ3 = defaultBottomPanel4.LIZ()) != null) {
                c724460SNdLIZ3.LJI(Integer.valueOf(R.drawable.__res_0x7f080339), "music_sync");
            }
            DefaultBottomPanel defaultBottomPanel5 = this.LIZ.r;
            if (defaultBottomPanel5 != null && (c724460SNdLIZ2 = defaultBottomPanel5.LIZ()) != null) {
                c724460SNdLIZ2.LIZ("video_range");
            }
            DefaultBottomPanel defaultBottomPanel6 = this.LIZ.r;
            if (defaultBottomPanel6 == null || (c724460SNdLIZ = defaultBottomPanel6.LIZ()) == null) {
                return;
            }
            String string2 = this.LIZ.getString(R.string.__res_0x7f110368);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c724460SNdLIZ.LJFF("music_sync", string2);
        }
    };

    @Override // X.AbstractActivityC706820RhF
    public final int getBgColor() {
        return 0;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    public final C0SLZ E4() {
        return (C0SLZ) this.f9289J.getValue();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06015b);
    }

    static {
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJ(new C1115770f24());
        NLE.LJFF(C715230Ruo.LIZ);
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void H4() {
        C0SN5 c0sn5;
        NLEEditorContext nLEEditorContext = this.k;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        long currentPosition = nLEEditorContext.getNleSession().LJIIIIZZ().getCurrentPosition();
        C0SN4 c0sn4 = this.s;
        if (c0sn4 != null && (c0sn5 = c0sn4.p) != null) {
            c0sn5.LIZ(Long.valueOf(currentPosition / 1000), null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        Object data;
        super.onPause();
        InterfaceC744940T3x interfaceC744940T3x = this.l;
        Object data2 = null;
        if (interfaceC744940T3x != null) {
            data = interfaceC744940T3x.getData();
        } else {
            data = null;
        }
        if (data instanceof CreationData) {
            C2311121FRr.LIZIZ((CreationData) data, "on_pause");
            AVPerformanceMonitor.LJIL("tool_advance_clip");
        }
        InterfaceC744940T3x interfaceC744940T3x2 = this.l;
        if (interfaceC744940T3x2 != null) {
            data2 = interfaceC744940T3x2.getData();
        }
        if (data2 instanceof VideoPublishEditModel) {
            C2311121FRr.LIZ((VideoPublishEditModel) data2, "tool_advance_clip", "on_pause");
            AVPerformanceMonitor.LJIL("tool_advance_clip");
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dav.adv5", "com_ss_android_ugc_aweme_davinci_AdvancedEditorActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dav.adv5", "com_ss_android_ugc_aweme_davinci_AdvancedEditorActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final ConstraintLayout w4() {
        ConstraintLayout constraintLayout = new ConstraintLayout(this);
        RoundedCornerMaskView roundedCornerMaskView = new RoundedCornerMaskView(this, null, 6);
        roundedCornerMaskView.h = true;
        roundedCornerMaskView.f = 0.75f;
        roundedCornerMaskView.g = 0.09f;
        roundedCornerMaskView.setMaxDisplayWidth(C706770RhA.LJIIIZ(this));
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -1);
        layoutParams.dimensionRatio = "W,9:16";
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        constraintLayout.addView(roundedCornerMaskView, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ViewGroup.LayoutParams(-1, -1));
        return constraintLayout;
    }

    public final void F4() {
        boolean z;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn;
        MultiEditVideoRecordData multiEditVideoRecordData = C0S7W.LIZ;
        if (multiEditVideoRecordData != null) {
            z = multiEditVideoRecordData.hasRetake;
        } else {
            z = false;
        }
        String str = C0S7X.LIZ;
        MultiEditVideoRecordData multiEditVideoRecordDataLIZIZ = C0S7X.LIZIZ(C0S7W.LIZLLL, C0S7W.LIZ);
        C0S7W.LIZ = multiEditVideoRecordDataLIZIZ;
        if (multiEditVideoRecordDataLIZIZ != null) {
            multiEditVideoRecordDataLIZIZ.hasRetake = z;
        }
        InterfaceC744940T3x interfaceC744940T3x = C0S7W.LIZJ;
        if (interfaceC744940T3x != null && (multiEditVideoStatusRecordDataJn = interfaceC744940T3x.Jn()) != null) {
            multiEditVideoStatusRecordDataJn.setMultiEditRetake(false);
        }
        Intent intent = new Intent();
        intent.putExtra("cur_multi_edit_data", (Parcelable) C0S7W.LIZ);
        intent.putExtra("is_multi_edit_retake", false);
        intent.putExtra("extra_publish_edit_model_index", this.f9293m);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJII(this, 0, intent);
        } else {
            setResult(0, intent);
        }
        v4(false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        NLEEditorContext nLEEditorContext = this.k;
        NLEEditorContext nLEEditorContext2 = null;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        if (Intrinsics.areEqual(C722920SHf.LJIILIIL(nLEEditorContext, "is_bottom_panel_showing"), Boolean.TRUE)) {
            NLEEditorContext nLEEditorContext3 = this.k;
            if (nLEEditorContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            } else {
                nLEEditorContext2 = nLEEditorContext3;
            }
            C722920SHf.LJIJI(nLEEditorContext2, "common_close_panel_event", new C723970SLg(false));
            return;
        }
        NLEEditorContext nLEEditorContext4 = this.k;
        if (nLEEditorContext4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
        } else {
            nLEEditorContext2 = nLEEditorContext4;
        }
        if (nLEEditorContext2.getUndoRedoManager().LIZIZ()) {
            J4(new ALambdaS848S0100000_17(this, 24));
        } else {
            F4();
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EditByteBenchHelper.LJFF();
        AdvancedStickPointNLEHandler advancedStickPointNLEHandler = null;
        C724080SLr.LIZ = null;
        C0SN4 c0sn4 = this.s;
        if (c0sn4 != null) {
            getLifecycle().removeObserver(c0sn4);
        }
        NLEEditorContext nLEEditorContext = this.k;
        if (nLEEditorContext != null) {
            if (nLEEditorContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext = null;
            }
            getLifecycle().removeObserver(nLEEditorContext);
            NLEEditorContext nLEEditorContext2 = this.k;
            if (nLEEditorContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext2 = null;
            }
            C722920SHf.LJIIIZ(nLEEditorContext2).removeConsumer(this.S);
            NLEEditorContext nLEEditorContext3 = this.k;
            if (nLEEditorContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext3 = null;
            }
            C722920SHf.LJIILLIIL(nLEEditorContext3, this.T);
        }
        this.S = null;
        DefaultBottomPanel defaultBottomPanel = this.r;
        if (defaultBottomPanel != null) {
            getLifecycle().removeObserver(defaultBottomPanel);
        }
        DavinciTransitionController davinciTransitionController = (DavinciTransitionController) this.f9290O.getValue();
        if (davinciTransitionController != null) {
            davinciTransitionController.LIZLLL();
        }
        MaskFullScreenDialog maskFullScreenDialog = this.f9294t;
        if (maskFullScreenDialog != null) {
            maskFullScreenDialog.setOnFullScreenDialogAnimationListener(null);
            MaskFullScreenDialog maskFullScreenDialog2 = this.f9294t;
            if (maskFullScreenDialog2 != null) {
                maskFullScreenDialog2.setOnFullScreenDialogControlBarActionListener(null);
            }
            this.f9294t = null;
        }
        EditorPlayground editorPlayground = this.v;
        if (editorPlayground != null) {
            editorPlayground.onDestroy();
        }
        this.v = null;
        C724550SNm.LIZ = null;
        if (!C721230SAs.LJIIL) {
            C0S7W.LIZIZ = null;
            C0S7W.LIZ = null;
            C0S7W.LIZJ = null;
            C0S7W.LIZLLL = null;
            C0S7W.LJ = null;
            C0S7W.LJIIJJI = false;
            C0S7W.LJII = null;
        } else {
            C0S7W.LIZIZ = null;
        }
        if (this.U == null) {
            Intrinsics.throwUninitializedPropertyAccessException("advancedStickPointNLEHandler");
        } else {
            AdvancedStickPointNLEHandler advancedStickPointNLEHandler2 = this.U;
            if (advancedStickPointNLEHandler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("advancedStickPointNLEHandler");
            } else {
                advancedStickPointNLEHandler = advancedStickPointNLEHandler2;
            }
            advancedStickPointNLEHandler.getClass();
            CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
            C1879590yu2.LJI(advancedStickPointNLEHandler.LIZ);
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("tool_advance_clip");
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Object data;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        NLEEditorContext nLEEditorContext = this.k;
        Object data2 = null;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        C722920SHf.LJIJI(nLEEditorContext, "is_showing_album_page", Boolean.FALSE);
        C723950SLe.LIZ(this);
        InterfaceC744940T3x interfaceC744940T3x = this.l;
        if (interfaceC744940T3x != null) {
            data = interfaceC744940T3x.getData();
        } else {
            data = null;
        }
        if (data instanceof CreationData) {
            CreationData creationData = (CreationData) data;
            C2311121FRr.LIZIZ(creationData, "on_resume");
            C2311121FRr.LJ(creationData);
            InterfaceC744940T3x interfaceC744940T3x2 = this.l;
            if (interfaceC744940T3x2 != null && interfaceC744940T3x2.getEditReportModel() != null) {
                InterfaceC744940T3x interfaceC744940T3x3 = this.l;
                Intrinsics.checkNotNull(interfaceC744940T3x3);
                if (interfaceC744940T3x3.getEditReportModel().getDraftId() > 0) {
                    InterfaceC744940T3x interfaceC744940T3x4 = this.l;
                    Intrinsics.checkNotNull(interfaceC744940T3x4);
                    DraftMonitorLog.LJIILL(interfaceC744940T3x4.getEditContextModel().getCreationId(), "EP");
                }
            }
        }
        InterfaceC744940T3x interfaceC744940T3x5 = this.l;
        if (interfaceC744940T3x5 != null) {
            data2 = interfaceC744940T3x5.getData();
        }
        if (data2 instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) data2;
            C2311121FRr.LIZ(videoPublishEditModel, "tool_advance_clip", "on_resume");
            C2311121FRr.LIZLLL(videoPublishEditModel, "tool_advance_clip");
            InterfaceC744940T3x interfaceC744940T3x6 = this.l;
            if (interfaceC744940T3x6 != null && interfaceC744940T3x6.getEditReportModel() != null) {
                InterfaceC744940T3x interfaceC744940T3x7 = this.l;
                Intrinsics.checkNotNull(interfaceC744940T3x7);
                if (interfaceC744940T3x7.getEditReportModel().getDraftId() > 0) {
                    InterfaceC744940T3x interfaceC744940T3x8 = this.l;
                    Intrinsics.checkNotNull(interfaceC744940T3x8);
                    DraftMonitorLog.LJIILL(interfaceC744940T3x8.getEditContextModel().getCreationId(), "EP");
                }
            }
        }
    }

    @Override // X.InterfaceC724110SLu
    public final void Q0(InterfaceC724060SLp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.F.contains(listener)) {
            this.F.add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        NLEEditorContext nLEEditorContext = this.k;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        C722920SHf.LJIIIZ(nLEEditorContext).LJIIZILJ();
    }

    @Override // X.InterfaceC724110SLu
    public final void p3(InterfaceC724060SLp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.F.contains(listener)) {
            this.F.remove(listener);
        }
    }

    public final void J4(Function0<Unit> function0) {
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = getString(R.string.__res_0x7f112124);
        c1drd.LIZ(getString(R.string.__res_0x7f110cca), new ACListenerS544S0100000_17(this, 0));
        c1drd.LIZIZ(getString(R.string.__res_0x7f111e60), new ACListenerS544S0100000_17(function0, 1));
        CreativeStyleDialogFactory.LIZ(this, 1202, c1drd).show();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewFindViewById = this.j.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.j.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void v4(final boolean z) {
        NLEEditorContext nLEEditorContext = this.k;
        NLEEditorContext nLEEditorContext2 = null;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        nLEEditorContext.getNleSession().LJIIIIZZ().pause();
        NLEEditorContext nLEEditorContext3 = this.k;
        if (nLEEditorContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
        } else {
            nLEEditorContext2 = nLEEditorContext3;
        }
        nLEEditorContext2.getPlayer().LIZ(0L, new INLEListenerSeek() { // from class: X.0SLc
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
            public final void LIZ(int i) {
                final AdvancedEditorActivity advancedEditorActivity = this.LIZ;
                final boolean z2 = z;
                TimonTransmit.android_app_Activity_runOnUiThread(advancedEditorActivity, new Runnable() { // from class: X.0SLX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmapLJJI;
                        ImageView imageView;
                        NLEEditorContext nLEEditorContext4 = null;
                        if (z2) {
                            NLEEditorContext nLEEditorContext5 = advancedEditorActivity.k;
                            if (nLEEditorContext5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                            } else {
                                nLEEditorContext4 = nLEEditorContext5;
                            }
                            bitmapLJJI = nLEEditorContext4.getNleSession().LJI().LJJI();
                        } else {
                            bitmapLJJI = C721230SAs.LIZ;
                            if (bitmapLJJI == null || bitmapLJJI.isRecycled()) {
                                AdvancedEditorActivity advancedEditorActivity2 = advancedEditorActivity;
                                if (advancedEditorActivity2.V != null) {
                                    NLEEditorContext nLEEditorContext6 = advancedEditorActivity2.k;
                                    if (nLEEditorContext6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                        nLEEditorContext6 = null;
                                    }
                                    nLEEditorContext6.getEditor().LJJIIZI().LJIIJ(advancedEditorActivity.V);
                                    NLEEditorContext nLEEditorContext7 = advancedEditorActivity.k;
                                    if (nLEEditorContext7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                    } else {
                                        nLEEditorContext4 = nLEEditorContext7;
                                    }
                                    bitmapLJJI = nLEEditorContext4.getNleSession().LJI().LJJI();
                                } else {
                                    NLEEditorContext nLEEditorContext8 = advancedEditorActivity2.k;
                                    if (nLEEditorContext8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                    } else {
                                        nLEEditorContext4 = nLEEditorContext8;
                                    }
                                    bitmapLJJI = nLEEditorContext4.getNleSession().LJI().LJJI();
                                }
                            }
                        }
                        View viewFindViewById = advancedEditorActivity.findViewById(R.id._4mp_res_0x7f0ac6a8);
                        if (viewFindViewById != null) {
                            viewFindViewById.setVisibility(8);
                        }
                        if (bitmapLJJI != null && (imageView = (ImageView) advancedEditorActivity.findViewById(R.id.gqa)) != null) {
                            imageView.setImageBitmap(bitmapLJJI);
                        }
                        View viewFindViewById2 = advancedEditorActivity.findViewById(R.id.gpy);
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                        View viewFindViewById3 = advancedEditorActivity.findViewById(R.id.gp7);
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(0);
                        }
                        DavinciTransitionController davinciTransitionController = (DavinciTransitionController) advancedEditorActivity.f9290O.getValue();
                        if (davinciTransitionController != null) {
                            final AdvancedEditorActivity advancedEditorActivity3 = advancedEditorActivity;
                            final boolean z3 = z2;
                            davinciTransitionController.LIZJ(new InterfaceC1898360zOJ() { // from class: X.0SLV
                                @Override // X.InterfaceC1898360zOJ
                                public final void LIZIZ(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // X.InterfaceC1898360zOJ
                                public final void LIZLLL(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
                                @Override // X.InterfaceC1898360zOJ
                                public final void LIZ() {
                                    View viewFindViewById4 = advancedEditorActivity3.findViewById(R.id.gp7);
                                    if (viewFindViewById4 != null) {
                                        viewFindViewById4.setVisibility(4);
                                    }
                                    View viewFindViewById5 = advancedEditorActivity3.findViewById(R.id._4mj_res_0x7f0ac6a2);
                                    if (viewFindViewById5 != null) {
                                        viewFindViewById5.setVisibility(8);
                                    }
                                    View viewFindViewById6 = advancedEditorActivity3.findViewById(R.id.gpy);
                                    if (viewFindViewById6 != null) {
                                        viewFindViewById6.setVisibility(4);
                                    }
                                    View viewFindViewById7 = advancedEditorActivity3.findViewById(R.id.gp8);
                                    if (viewFindViewById7 != null) {
                                        viewFindViewById7.setVisibility(4);
                                    }
                                    AdvancedEditorActivity advancedEditorActivity4 = advancedEditorActivity3;
                                    CallScope callScope = new CallScope();
                                    if (!callScope.getHasMatched()) {
                                        CallResult callResult = callScope.getCallResult();
                                        if (advancedEditorActivity4 != null) {
                                            advancedEditorActivity4.overridePendingTransition(R.anim.fade_in, R.anim.__res_0x7f01048f);
                                        }
                                        callResult.value = Unit.INSTANCE;
                                    }
                                    callScope.getCallResult();
                                    AdvancedEditorActivity advancedEditorActivity5 = advancedEditorActivity3;
                                    StatusBarUtils.setColor(advancedEditorActivity5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(advancedEditorActivity5.getResources(), R.color.transparent));
                                    C721230SAs.LIZ = null;
                                    advancedEditorActivity3.finish();
                                }

                                @Override // X.InterfaceC1898360zOJ
                                public final void LIZJ() {
                                    float height;
                                    advancedEditorActivity3.findViewById(R.id.gp6).setVisibility(4);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) advancedEditorActivity3.findViewById(R.id.gp6));
                                    EventBus.getDefault().post(new C0SMT(true));
                                    C0SLZ c0slzE4 = advancedEditorActivity3.E4();
                                    TrackPanel trackPanel = advancedEditorActivity3.q;
                                    float height2 = 150.0f;
                                    if (trackPanel != null) {
                                        height = trackPanel.getHeight();
                                    } else {
                                        height = 150.0f;
                                    }
                                    c0slzE4.LJFF = height;
                                    C0SLZ c0slzE42 = advancedEditorActivity3.E4();
                                    TrackPanel trackPanel2 = advancedEditorActivity3.q;
                                    if (trackPanel2 != null) {
                                        height2 = trackPanel2.getHeight();
                                    }
                                    c0slzE42.LJI = height2;
                                    advancedEditorActivity3.E4().LIZIZ();
                                    if (z3) {
                                        NLEEditorContext editContext = advancedEditorActivity3.k;
                                        Object data = null;
                                        if (editContext == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                            editContext = null;
                                        }
                                        Intrinsics.checkNotNullParameter(editContext, "editContext");
                                        if (((Number) C722920SHf.LJIIL(editContext, "current_rotate_degree", 0)).intValue() == 0) {
                                            NLEEditorContext editContext2 = advancedEditorActivity3.k;
                                            if (editContext2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                                editContext2 = null;
                                            }
                                            Intrinsics.checkNotNullParameter(editContext2, "editContext");
                                            if (!((Boolean) C722920SHf.LJIIL(editContext2, "has_trans", Boolean.FALSE)).booleanValue()) {
                                                return;
                                            }
                                        }
                                        EventBus eventBus = EventBus.getDefault();
                                        NLEEditorContext nLEEditorContext9 = advancedEditorActivity3.k;
                                        if (nLEEditorContext9 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                                            nLEEditorContext9 = null;
                                        }
                                        String strLJIIZILJ = C722920SHf.LJIIIZ(nLEEditorContext9).LJIIZILJ();
                                        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
                                        AdvancedEditorActivity advancedEditorActivity4 = advancedEditorActivity3;
                                        Integer num = advancedEditorActivity4.f9293m;
                                        InterfaceC744940T3x interfaceC744940T3x = advancedEditorActivity4.l;
                                        if (interfaceC744940T3x != null) {
                                            data = interfaceC744940T3x.getData();
                                        }
                                        eventBus.post(new C0CY2(num, strLJIIZILJ, data));
                                    }
                                }
                            });
                        }
                    }
                });
            }
        });
    }

    public final void B4(boolean z) {
        NLEEditorContext nLEEditorContext = this.k;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = C722920SHf.LJIIJ(nLEEditorContext).LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJJZ() == NLETrackType.EFFECT) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((NLENode) it2.next()).setEnable(z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v272, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v279, types: [T, kotlin.Unit] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Parcelable parcelableExtra;
        InterfaceC744940T3x interfaceC744940T3xLJJJI;
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        NLEEditorContext nLEEditorContext;
        SurfaceView surfaceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        ViewGroup viewGroup;
        ConstraintLayout.LayoutParams layoutParams;
        String stringExtra;
        CanvasExtra extra;
        int editMode;
        Serializable serializableExtra;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (ABManager.getInstance().getBooleanValue(true, "infini_advance_editor_opt_sdk_init_timing", 31744, false)) {
            Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
            if (!C723210SIi.LIZ().LIZJ) {
                C726150STq.LIZ(this);
            }
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0F0F0F"));
        if (!ABManager.getInstance().getBooleanValue(true, "infini_advance_editor_opt_sdk_init_timing", 31744, false)) {
            Lazy<EditorSDK> lazy2 = EditorSDK.LIZLLL;
            if (!C723210SIi.LIZ().LIZJ) {
                C726150STq.LIZ(this);
            }
        }
        LargeTransaction.LIZ.LJ(this, getIntent(), bundle);
        CallScope callScope2 = new CallScope();
        if (!callScope2.getHasMatched()) {
            CallResult callResult = callScope2.getCallResult();
            overridePendingTransition(R.anim.fade_in, R.anim.__res_0x7f01048f);
            callResult.value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d01e1);
        Intent intent = getIntent();
        Boolean boolValueOf2 = null;
        if (intent != null) {
            parcelableExtra = intent.getParcelableExtra("extra_publish_edit_model");
        } else {
            parcelableExtra = null;
        }
        if (parcelableExtra instanceof CreationData) {
            this.f9293m = Integer.valueOf(intent.getIntExtra("extra_publish_edit_model_index", 0));
            Integer num = this.f9293m;
            Intrinsics.checkNotNull(num);
            interfaceC744940T3xLJJJI = C2268221DjV.LIZ().LJJIIJ().LJJIJ((CreationData) parcelableExtra, num.intValue());
        } else if (parcelableExtra instanceof VideoPublishEditModel) {
            interfaceC744940T3xLJJJI = C2268221DjV.LIZ().LJJIIJ().LJJJI((VideoPublishEditModel) parcelableExtra, null);
        } else {
            interfaceC744940T3xLJJJI = null;
        }
        this.l = interfaceC744940T3xLJJJI;
        if (intent != null) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("extra_is_infini_slides", false));
        } else {
            boolValueOf = null;
        }
        this.n = boolValueOf;
        if (intent != null && (serializableExtra = intent.getSerializableExtra("extra_stickpoint_music_list")) != null) {
            this.o.clear();
            this.o.addAll((List) serializableExtra);
        }
        InterfaceC744940T3x interfaceC744940T3x = this.l;
        if (interfaceC744940T3x != null) {
            EditModelProvider.Companion.getClass();
            EditModelProvider editModelProviderLIZ = C0SB0.LIZ(this);
            editModelProviderLIZ.setEditModel(interfaceC744940T3x);
            editModelProviderLIZ.setEditModelIndex(this.f9293m);
            this.y = interfaceC744940T3x.getNleData();
            this.x = interfaceC744940T3x.fs();
            if (interfaceC744940T3x.Vr()) {
                if (interfaceC744940T3x.Vq().isAdvancedEditDraft()) {
                    editMode = interfaceC744940T3x.Vq().getEditMode();
                } else if (!interfaceC744940T3x.Sq() && !this.x) {
                    editMode = 0;
                } else {
                    editMode = 1;
                }
                this.w = editMode;
            } else if (interfaceC744940T3x.isFromCrash()) {
                this.w = editModelProviderLIZ.isMultiUpload() ? 1 : 0;
            } else {
                this.w = interfaceC744940T3x.Sq() ? 1 : 0;
            }
            AdvancedEditMobHelperKt.LIZ = this.w;
            this.B = interfaceC744940T3x.tf();
            CanvasVideoData canvasVideoDataLJIILIIL = interfaceC744940T3x.LJIILIIL();
            if (canvasVideoDataLJIILIIL != null && (extra = canvasVideoDataLJIILIIL.getExtra()) != null && extra.getStreamEdit()) {
                CanvasVideoData canvasVideoDataLJIILIIL2 = interfaceC744940T3x.LJIILIIL();
                Intrinsics.checkNotNull(canvasVideoDataLJIILIIL2);
                VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = C542480L9f.LIZ.get(canvasVideoDataLJIILIIL2.firstPath());
                if (vEFileDownloadListenerWrapper != null && !vEFileDownloadListenerWrapper.LJ) {
                    this.K = true;
                    vEFileDownloadListenerWrapper.LIZ(new VEFileDownloadListener() { // from class: X.0SLf
                        @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                        public final void onConnected(String str) {
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                        public final void onOpenResult(String str, boolean z5) {
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                        public final void onProgress(String str, float f) {
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                        public final void onFinished(String str) {
                            this.LIZ.K = false;
                            final AdvancedEditorActivity advancedEditorActivity = this.LIZ;
                            View view = advancedEditorActivity.L;
                            if (view != null) {
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0SLj
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        View view2 = advancedEditorActivity.M;
                                        if (view2 != null) {
                                            view2.setVisibility(8);
                                        }
                                    }
                                });
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                        public final void onError(String str, int i, int i2, String str2) {
                            final AdvancedEditorActivity advancedEditorActivity = this.LIZ;
                            View view = advancedEditorActivity.L;
                            if (view != null) {
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0SLi
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        View view2 = advancedEditorActivity.M;
                                        if (view2 != null) {
                                            view2.setVisibility(8);
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            }
            if (interfaceC744940T3x.tf()) {
                if (intent != null) {
                    stringExtra = intent.getStringExtra("extra_key_retake_commit_id");
                } else {
                    stringExtra = null;
                }
                this.H = stringExtra;
            }
        }
        InterfaceC744940T3x interfaceC744940T3x2 = this.l;
        if (interfaceC744940T3x2 != null && interfaceC744940T3x2.pn()) {
            z = true;
        } else {
            z = false;
        }
        this.C = z;
        InterfaceC744940T3x interfaceC744940T3x3 = this.l;
        if (interfaceC744940T3x3 != null && interfaceC744940T3x3.LJIILLIIL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.D = z2;
        try {
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.gps);
            int iLJIILIIL = C706770RhA.LJIILIIL(this);
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iLJIILIIL + ((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 2.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
                constraintLayout.requestLayout();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dav.adv5", "seactbarmar2", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C706770RhA.LJFF(this) == 0 || (Build.MANUFACTURER.equals("Xiaomi") && Settings.Global.getInt(getContentResolver(), "force_fsg_nav_bar", 0) != 0)) {
            ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.ko7).getLayoutParams();
            layoutParams3.height = C0SOF.LIZIZ(12.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.ko7), layoutParams3);
        } else {
            ViewGroup.LayoutParams layoutParams4 = _$_findCachedViewById(R.id.ko7).getLayoutParams();
            layoutParams4.height = C0SOF.LIZIZ(1.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.ko7), layoutParams4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._8t_res_0x7f0a05c4), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AdvancedEditorActivity$initView$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AdvancedEditorActivity$initView$1 advancedEditorActivity$initView$1, View view) {
                advancedEditorActivity$initView$1.a.getClass();
                NLEEditorContext nLEEditorContext2 = advancedEditorActivity$initView$1.a.k;
                String simpleName = null;
                if (nLEEditorContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext2 = null;
                }
                if (!((Boolean) C722920SHf.LJIIL(nLEEditorContext2, "is_showing_album_page", Boolean.FALSE)).booleanValue()) {
                    NLEEditorContext nLEEditorContext3 = advancedEditorActivity$initView$1.a.k;
                    if (nLEEditorContext3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext3 = null;
                    }
                    C722920SHf.LJIJI(nLEEditorContext3, "about_to_exit_edit_page", Boolean.TRUE);
                    AdvancedEditorActivity advancedEditorActivity = advancedEditorActivity$initView$1.a;
                    InterfaceC744940T3x interfaceC744940T3x4 = advancedEditorActivity.l;
                    if (interfaceC744940T3x4 != null) {
                        NLEEditorContext nLEEditorContext4 = advancedEditorActivity.k;
                        if (nLEEditorContext4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                            nLEEditorContext4 = null;
                        }
                        Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContext4);
                        NLEEditorContext nLEEditorContext5 = advancedEditorActivity.k;
                        if (nLEEditorContext5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                            nLEEditorContext5 = null;
                        }
                        mapLIZ.putAll(C712140Rpp.LIZIZ(C722920SHf.LJIIJ(nLEEditorContext5)));
                        AdvancedEditMobHelperKt.LJJIJ(interfaceC744940T3x4, mapLIZ);
                    }
                    NLEEditorContext nLEEditorContext6 = advancedEditorActivity$initView$1.a.k;
                    if (nLEEditorContext6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext6 = null;
                    }
                    if (nLEEditorContext6.getUndoRedoManager().LIZIZ()) {
                        AdvancedEditorActivity advancedEditorActivity2 = advancedEditorActivity$initView$1.a;
                        advancedEditorActivity2.J4(new ALambdaS848S0100000_17(advancedEditorActivity2, 22));
                    } else {
                        advancedEditorActivity$initView$1.a.F4();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(advancedEditorActivity$initView$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dav.AdvancedEditorActivity$initView$1", "com_ss_android_ugc_aweme_davinci_AdvancedEditorActivity$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._8u_res_0x7f0a05c5), new ACListenerS54S0100000_17(this, 5));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id._4os_res_0x7f0ac6fb), new View.OnTouchListener() { // from class: X.0SLn
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id._4or_res_0x7f0ac6fa), new View.OnTouchListener() { // from class: X.0SLo
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        if (this.K) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.y_s);
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.05XG
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub2, View view) {
                    if (view != null) {
                        AdvancedEditorActivity advancedEditorActivity = this.LIZ;
                        advancedEditorActivity.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv0);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv1);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        advancedEditorActivity.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv5);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_u);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5393B44"));
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(com.ss.android.ugc.tools.utils.UIUtils.dip2Px(12.0f));
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(gradientDrawable);
                        View view2 = advancedEditorActivity.L;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04gX
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                ViewEventTracker.onViewClick(view3);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view3);
                                } else {
                                    OperateMonitor.onClick(view3, ViewOnClickListenerC1203404gX.class.getName());
                                    LIZ(this, view3);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1203404gX viewOnClickListenerC1203404gX, View view3) {
                                String simpleName;
                                viewOnClickListenerC1203404gX.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1203404gX.toString());
                                        sb.append(',');
                                        if (view3 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view3.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dav.AdvancedEditorActivity$initStreamEditLoadingView$1$1$1", "com_ss_android_ugc_aweme_davinci_AdvancedEditorActivity$initStreamEditLoadingView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
            });
            viewStub.inflate();
        }
        EditByteBenchHelper.LIZJ();
        this.k = C721290SAy.LIZ(this);
        this.U = new AdvancedStickPointNLEHandler(this);
        C730230Sdu c730230Sdu = new C730230Sdu();
        C0SU2 c0su2 = new C0SU2();
        c0su2.LJIIIZ = !this.C;
        c730230Sdu.LIZIZ("video_material", c0su2);
        NLEEditorContext nLEEditorContext2 = this.k;
        if (nLEEditorContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext2 = null;
        }
        NLEEditor nleEditor = C722920SHf.LJIIIZ(nLEEditorContext2);
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        c730230Sdu.LJ = nleEditor;
        c730230Sdu.LIZJ = this;
        C730180Sdp c730180SdpLIZ = c730230Sdu.LIZ();
        this.p = c730180SdpLIZ;
        c730180SdpLIZ.LJ((ViewGroup) _$_findCachedViewById(R.id.gp6));
        InterfaceC744940T3x interfaceC744940T3x4 = this.l;
        if (interfaceC744940T3x4 != null && interfaceC744940T3x4.Hr()) {
            RoundedCornerMaskView roundedCornerMaskView = (RoundedCornerMaskView) findViewById(R.id.gpz);
            roundedCornerMaskView.h = true;
            roundedCornerMaskView.f = 0.75f;
            roundedCornerMaskView.g = 0.09f;
            roundedCornerMaskView.setVisibility(0);
            ViewParent parent = findViewById(R.id.zkd).getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.addView(w4(), 1);
            }
        }
        PreviewRenderInfo previewRenderInfo = C721230SAs.LJIILL;
        if (previewRenderInfo != null) {
            Intrinsics.checkNotNull(previewRenderInfo);
            if (previewRenderInfo.getCanvasWidthOnSurface() > C721230SAs.LIZLLL && (imageView = (ImageView) findViewById(R.id.gqa)) != null) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        int iIntValue = ((Number) C0SO6.LIZ(SettingsKey.MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS, Integer.valueOf(UserPublishActiveness.INVALID_VALUE))).intValue();
        C0SN4 c0sn4 = new C0SN4(this);
        c0sn4.k = new C0SN3(R.drawable.__res_0x7f081bd2, iIntValue, 12);
        getLifecycle().addObserver(c0sn4);
        c0sn4.l = this.Q;
        c0sn4.LIZJ(R.id.gpx);
        View view = c0sn4.j;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mg5)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS7S0101000_2(iIntValue, this, 21));
        }
        this.s = c0sn4;
        TrackPanel trackPanel = (TrackPanel) findViewById(R.id.gp9);
        this.q = trackPanel;
        if (trackPanel != null) {
            boolean booleanExtra = getIntent().getBooleanExtra("extra_hide_add_media_button", false);
            trackPanel.setOnClickNullAudioTrack(new ALambdaS901S0100000_17(this, 36));
            trackPanel.setOnAudioSlotDragBegin(new ALambdaS848S0100000_17(this, 25));
            trackPanel.setOnAudioSlotDragEnd(new ALambdaS848S0100000_17(this, 26));
            InterfaceC744940T3x interfaceC744940T3x5 = this.l;
            if (interfaceC744940T3x5 != null && C0TM2.LIZLLL(interfaceC744940T3x5)) {
                trackPanel.setAddMediaBtnVisibility(false);
                trackPanel.LJJII(false);
            } else {
                Boolean bool = this.n;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    NLEEditorContext nLEEditorContext3 = this.k;
                    if (nLEEditorContext3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext3 = null;
                    }
                    C722920SHf.LJIJI(nLEEditorContext3, "disable_apply_all", bool2);
                    trackPanel.setAddMediaBtnVisibility(false);
                    trackPanel.LJJII(false);
                    trackPanel.B = true;
                    trackPanel.LJI(R.id._1j1_res_0x7f0ab351).setVisibility(8);
                } else {
                    trackPanel.setAddMediaBtnVisibility(true);
                    trackPanel.LJJII(true);
                }
            }
            if (booleanExtra) {
                trackPanel.setAddMediaBtnVisibility(false);
            }
            trackPanel.setOnFingerScrollStopAccessibility(new ALambdaS490S0200000_17(this, trackPanel, 7));
        }
        DefaultBottomPanel defaultBottomPanel = new DefaultBottomPanel(this, null, new ALambdaS901S0100000_17(this, 37));
        EditModelProvider.Companion.getClass();
        EditModelProvider editModelProviderLIZ2 = C0SB0.LIZ(this);
        C723230SIk c723230SIk = new C723230SIk();
        c723230SIk.LIZIZ = true;
        int i = this.w;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        if (editModelProviderLIZ2.isMultiRecord() && !editModelProviderLIZ2.containsAddClipsPath() && !this.D) {
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC744940T3x interfaceC744940T3x6 = this.l;
        if (interfaceC744940T3x6 != null && C0TM2.LIZLLL(interfaceC744940T3x6)) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.n, Boolean.TRUE);
        InterfaceC744940T3x editModel = editModelProviderLIZ2.getEditModel();
        if (editModel != null) {
            boolValueOf2 = Boolean.valueOf(editModel.Bm());
        }
        c723230SIk.LIZ = new C723250SIm(i, application, z3, z4, zAreEqual, C098S.LIZIZ(boolValueOf2), null);
        defaultBottomPanel.LJFF(new C723220SIj(c723230SIk));
        getLifecycle().addObserver(defaultBottomPanel);
        defaultBottomPanel.LJI();
        this.r = defaultBottomPanel;
        Lazy<EditorSDK> lazy3 = EditorSDK.LIZLLL;
        C723210SIi.LIZ().LIZ().getClass();
        C0SLS c0sls = new C0SLS(this);
        c0sls.LIZIZ = this.p;
        c0sls.LIZJ = this.q;
        c0sls.LIZLLL = this.r;
        c0sls.LJFF = this.s;
        EditorPlayground editorPlayground = new EditorPlayground(c0sls);
        editorPlayground.LIZLLL();
        AdvancedMobEventService advancedMobEventService = (AdvancedMobEventService) this.u.getValue();
        C0SN4 c0sn42 = editorPlayground.f;
        if (c0sn42 != null) {
            c0sn42.o = advancedMobEventService;
        }
        editorPlayground.j = advancedMobEventService;
        this.v = editorPlayground;
        new AccessibilityManager(this, this.s, this.q, (FrameLayout) _$_findCachedViewById(R.id.gp6)).LIZ();
        AdvancedEditMobHelperKt.LIZLLL = System.currentTimeMillis();
        NLEEditorContext nLEEditorContext4 = this.k;
        if (nLEEditorContext4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext4 = null;
        }
        C722920SHf.LJIIIZ(nLEEditorContext4).addConsumer(this.S);
        C730180Sdp c730180Sdp = this.p;
        if (c730180Sdp != null && (surfaceView = c730180Sdp.LJIIIZ) != null) {
            String strLJFF = C2268221DjV.LIZ().LIZ().getFileProvider().LJFF("advanced_edit");
            HashMap map2 = new HashMap();
            map2.put("ve_hot_update", Boolean.valueOf(C014Z.LIZ()));
            NLEEditorContext nLEEditorContext5 = this.k;
            if (nLEEditorContext5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext5 = null;
            }
            nLEEditorContext5.init(strLJFF, surfaceView, map2);
            NLEEditorContext nLEEditorContext6 = this.k;
            if (nLEEditorContext6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext6 = null;
            }
            nLEEditorContext6.getNleSession().LJI().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06015b));
            C724080SLr.LIZ = this.R;
            Lifecycle lifecycle = getLifecycle();
            NLEEditorContext nLEEditorContext7 = this.k;
            if (nLEEditorContext7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext7 = null;
            }
            lifecycle.addObserver(nLEEditorContext7);
        }
        String str = this.y;
        if (str != null) {
            NLEEditorContext nLEEditorContext8 = this.k;
            if (nLEEditorContext8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext8 = null;
            }
            NLEError nLEErrorLJIILIIL = C722920SHf.LJIIIZ(nLEEditorContext8).LJIILIIL(str);
            NLEEditorContext nLEEditorContext9 = this.k;
            if (nLEEditorContext9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext9 = null;
            }
            this.V = nLEEditorContext9.getEditor().LJJIIZI().LJII().LIZLLL().getUUID();
            NLEEditorContext nLEEditorContext10 = this.k;
            if (nLEEditorContext10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext10 = null;
            }
            nLEEditorContext10.getPlayer().prepare();
            NLEEditorContext nLEEditorContext11 = this.k;
            if (nLEEditorContext11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext11 = null;
            }
            nLEEditorContext11.getNleSession().LJIIIIZZ().X0(new INLEListenerFirstFrame() { // from class: X.0SLl
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
                public final void LJIILLIIL() {
                    AdvancedEditMobHelperKt.LJJIZ(null);
                }
            });
            if (nLEErrorLJIILIIL.swigValue() != NLEError.SUCCESS.swigValue()) {
                String string = getString(R.string.__res_0x7f110372, Integer.valueOf(nLEErrorLJIILIIL.swigValue()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[0], 0));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                C0SU7.LIZJ(str2);
            } else {
                NLEEditorContext nLEEditorContext12 = this.k;
                if (nLEEditorContext12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                    nLEEditorContext12 = null;
                }
                nLEEditorContext12.getPlayer().seek(0L);
                EditorPlayground editorPlayground2 = this.v;
                if (editorPlayground2 != null) {
                    nLEEditorContext = null;
                    editorPlayground2.LJFF(0L, 0L);
                }
            }
            nLEEditorContext = null;
        } else {
            nLEEditorContext = null;
        }
        String[] strArr = {"audio_volume", "audio_desalination", "audio_spilt", "audio_speed", "audio_delete"};
        NLEEditorContext nLEEditorContext13 = this.k;
        if (nLEEditorContext13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext13 = null;
        }
        C722920SHf.LIZIZ(nLEEditorContext13, "is_bottom_panel_showing").observe(this, new C05EZ(new ALambdaS901S0100000_17(this, 32)));
        NLEEditorContext nLEEditorContext14 = this.k;
        if (nLEEditorContext14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext14 = null;
        }
        C722920SHf.LIZIZ(nLEEditorContext14, "selected_track_slot_event").observe(this, new AObjectS74S0200000_17(this, strArr, 0));
        NLEEditorContext nLEEditorContext15 = this.k;
        if (nLEEditorContext15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext15 = null;
        }
        C722920SHf.LIZIZ(nLEEditorContext15, "delete_slot_event").observe(this, new AObjectS74S0200000_17(this, strArr, 1));
        NLEEditorContext nLEEditorContext16 = this.k;
        if (nLEEditorContext16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext16 = null;
        }
        C722920SHf.LIZIZ(nLEEditorContext16, "video_position_event").observe(this, new C05EZ(new ALambdaS901S0100000_17(this, 33)));
        NLEEditorContext nLEEditorContext17 = this.k;
        if (nLEEditorContext17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext17 = null;
        }
        C722920SHf.LIZIZ(nLEEditorContext17, "panel_bounce_event").observe(this, new C05EZ(new ALambdaS901S0100000_17(this, 34)));
        NLEEditorContext nLEEditorContext18 = this.k;
        if (nLEEditorContext18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext18 = null;
        }
        C722920SHf.LIZIZ(nLEEditorContext18, "update_rotate_degree").observe(this, new C05EZ(new ALambdaS901S0100000_17(this, 35)));
        NLEEditorContext nLEEditorContext19 = this.k;
        if (nLEEditorContext19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
        } else {
            nLEEditorContext = nLEEditorContext19;
        }
        C722920SHf.LIZ(nLEEditorContext, this.T);
        Bitmap bitmap = C721230SAs.LIZ;
        if (bitmap != null && !bitmap.isRecycled()) {
            ImageView imageView2 = (ImageView) findViewById(R.id.gqa);
            if (imageView2 != null) {
                imageView2.setImageBitmap(bitmap);
            }
            View viewFindViewById = findViewById(R.id.gpy);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            DavinciTransitionController davinciTransitionController = (DavinciTransitionController) this.f9290O.getValue();
            if (davinciTransitionController != null) {
                davinciTransitionController.LJFF = false;
                davinciTransitionController.LIZIZ(new InterfaceC1898360zOJ() { // from class: X.0SLY
                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZIZ(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZLLL(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZ() {
                        this.LIZ.findViewById(R.id.gp6).setVisibility(0);
                        View viewFindViewById2 = this.LIZ.findViewById(R.id.gp7);
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(4);
                        }
                        View viewFindViewById3 = this.LIZ.findViewById(R.id.gpy);
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(4);
                        }
                        View viewFindViewById4 = this.LIZ.findViewById(R.id._4mp_res_0x7f0ac6a8);
                        if (viewFindViewById4 != null) {
                            viewFindViewById4.setVisibility(0);
                        }
                    }

                    @Override // X.InterfaceC1898360zOJ
                    public final void LIZJ() {
                        float height;
                        EventBus.getDefault().post(new C0SMT(false));
                        C0SLZ c0slzE4 = this.LIZ.E4();
                        TrackPanel trackPanel2 = this.LIZ.q;
                        float height2 = 150.0f;
                        if (trackPanel2 != null) {
                            height = trackPanel2.getHeight();
                        } else {
                            height = 150.0f;
                        }
                        c0slzE4.LJFF = height;
                        C0SLZ c0slzE42 = this.LIZ.E4();
                        TrackPanel trackPanel3 = this.LIZ.q;
                        if (trackPanel3 != null) {
                            height2 = trackPanel3.getHeight();
                        }
                        c0slzE42.LJI = height2;
                        this.LIZ.E4().LIZ();
                    }
                });
            }
        } else {
            findViewById(R.id.gp6).setVisibility(0);
            View viewFindViewById2 = findViewById(R.id.gp7);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(4);
            }
            View viewFindViewById3 = findViewById(R.id.gpy);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(4);
            }
            View viewFindViewById4 = findViewById(R.id._4mp_res_0x7f0ac6a8);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
        }
        AVPerformanceMonitor.a.LJFF("tool_advance_clip");
        EffectPlatformExtension.LJ("advance_edit");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        NLEEditorContext nLEEditorContext = this.k;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        C722920SHf.LJIJI(nLEEditorContext, "activity_result_flag", Boolean.TRUE);
        Iterator<InterfaceC724060SLp> it = this.F.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().LLLLZIL(i, intent)) {
                    break;
                }
            } else {
                super.onActivityResult(i, i2, intent);
                break;
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
