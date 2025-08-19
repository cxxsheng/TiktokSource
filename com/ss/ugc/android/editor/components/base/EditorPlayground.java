package com.ss.ugc.android.editor.components.base;

import X.C0MCY;
import X.C0SB1;
import X.C0SLE;
import X.C0SLF;
import X.C0SLN;
import X.C0SLS;
import X.C0SM5;
import X.C0SMQ;
import X.C0SMR;
import X.C0SN3;
import X.C0SN4;
import X.C0SN5;
import X.C0SN8;
import X.C0SN9;
import X.C0SNA;
import X.C0SNB;
import X.C0SNC;
import X.C0SND;
import X.C0SNE;
import X.C0SNI;
import X.C0SNJ;
import X.C0SNO;
import X.C0SO6;
import X.C0SQD;
import X.C0SU7;
import X.C501510Jes;
import X.C513740Jyb;
import X.C568550MBm;
import X.C721270SAw;
import X.C721290SAy;
import X.C721520SBv;
import X.C722910SHe;
import X.C722920SHf;
import X.C722970SHk;
import X.C723970SLg;
import X.C724440SNb;
import X.C724470SNe;
import X.C724590SNq;
import X.C730180Sdp;
import X.InterfaceC723030SHq;
import X.InterfaceC724060SLp;
import X.InterfaceC724110SLu;
import X.InterfaceC724630SNu;
import X.InterfaceC730330Se4;
import Y.AObjectS155S0100000_17;
import Y.AObjectS282S0000000_17;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoFrameModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.android.editor.base.utils.MediaUtil;
import com.ss.ugc.android.editor.bottom.viewmodel.CutViewModel;
import com.ss.ugc.android.editor.components.base.api.AlbumPickType;
import com.ss.ugc.android.editor.components.base.api.IAlbumService;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.material.gesture.GestureDispatcher;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.TrackState;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS109S0201000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes10.dex */
public final class EditorPlayground implements CoroutineScope, InterfaceC724060SLp {
    public final C0SLS a;
    public final FragmentActivity b;
    public final C730180Sdp c;
    public final TrackPanel d;
    public final C0SNI e;
    public final C0SN4 f;
    public final C0SNO g;
    public final LifecycleOwner h;
    public final boolean i;
    public C0SN8 j;
    public final WeakHandler.IHandler k;
    public final C0SND l;

    /* renamed from: m, reason: collision with root package name */
    public final CoroutineContext f14138m;
    public final Lazy n;
    public final TransmitHandler o;
    public final Lazy p;
    public NLEModel q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayDeque<TrackStyle> f14139t;
    public final EditorPlayground$nleEditorListener$1 u;
    public final EditorPlayground$undoRedoListener$1 v;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f14138m;
    }

    public final NLEEditorContext LIZ() {
        return (NLEEditorContext) this.n.getValue();
    }

    public final void LJIIIZ() {
        InterfaceC723030SHq player = LIZ().getPlayer();
        if (player == null) {
            return;
        }
        player.LJFF(false);
    }

    public final int LIZIZ() {
        TrackPanel trackPanel = this.d;
        if (trackPanel == null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = LIZ().getMainTrack().LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ == null) {
                return 0;
            }
            return arrayListLJJLIIIJLLLLLLLZ.size();
        }
        C0SNC currentSlotInfo = trackPanel.getCurrentSlotInfo();
        int i = currentSlotInfo.LIZ;
        NLETrackSlot nLETrackSlot = currentSlotInfo.LIZIZ;
        long j = currentSlotInfo.LIZJ;
        if (nLETrackSlot == null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = LIZ().getMainTrack().LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ2 == null) {
                return 0;
            }
            return arrayListLJJLIIIJLLLLLLLZ2.size();
        }
        if (nLETrackSlot.LIZLLL() - j <= nLETrackSlot.getDuration() / 2) {
            return i + 1;
        }
        return i;
    }

    public final void LIZJ() {
        NLEModel nLEModel = this.q;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        LIZ().getNleSession().LJIIIZ(nLEModel);
        if (!this.r) {
            C722920SHf.LJIJI(LIZ(), "change_ratio_event", Float.valueOf(nLEModel.LJJJJLI()));
            NLEModel nLEModelLJIIJ = C722920SHf.LJIIJ(LIZ());
            NLEVideoFrameModel nLEVideoFrameModel = new NLEVideoFrameModel();
            NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
            nLEStyCanvas.LJIJJ(NLECanvasType.VIDEO_FRAME);
            NLEResourceNode nLEResourceNode = new NLEResourceNode();
            nLEResourceNode.LJIILJJIL("");
            nLEResourceNode.LJIJ(NLEResType.IMAGE);
            nLEStyCanvas.LJIJ(nLEResourceNode);
            nLEVideoFrameModel.LJJJJJ(nLEStyCanvas);
            nLEVideoFrameModel.LJJJJJL();
            nLEVideoFrameModel.LJJJJIZL(0.5625f);
            nLEVideoFrameModel.setEnable(false);
            nLEModelLJIIJ.LJJLIL(nLEVideoFrameModel);
        }
        this.r = true;
    }

    public final void onDestroy() {
        InterfaceC724110SLu interfaceC724110SLu;
        C0SB1.LIZ = false;
        C0SNI c0sni = this.e;
        if (c0sni != null) {
            c0sni.LIZJ(null);
        }
        TrackPanel trackPanel = this.d;
        if (trackPanel != null) {
            trackPanel.LJIJJLI();
        }
        C722920SHf.LJIIIZ(LIZ()).removeConsumer(this.u);
        LIZ().getUndoRedoManager().LIZJ(this.v);
        QmiHandler.removeCallbacksAndMessages2(this.o, null);
        KeyEventDispatcher.Component component = this.b;
        if ((component instanceof InterfaceC724110SLu) && (interfaceC724110SLu = (InterfaceC724110SLu) component) != null) {
            interfaceC724110SLu.p3(this);
        }
        QmiHandler.removeMessages2(this.l.LIZ, 100);
        LIZ().getUndoRedoManager().LIZJ(this.v);
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.0SNF] */
    public final void LIZLLL() {
        InterfaceC724110SLu interfaceC724110SLu;
        KeyEventDispatcher.Component component = this.b;
        if ((component instanceof InterfaceC724110SLu) && (interfaceC724110SLu = (InterfaceC724110SLu) component) != null) {
            interfaceC724110SLu.Q0(this);
        }
        LIZ().getPlayer().LJIIIIZZ().observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 979)));
        C722920SHf.LJIIIZ(LIZ()).addConsumer(this.u);
        C722920SHf.LIZIZ(LIZ(), "update_control_bar_time").observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 980)));
        C722920SHf.LIZIZ(LIZ(), "slot_select_change_event").observe(this.h, new AObjectS155S0100000_17(this, 209));
        C722920SHf.LIZIZ(LIZ(), "selected_audio_track_slot").observe(this.h, new AObjectS155S0100000_17(this, 210));
        C722920SHf.LIZIZ(LIZ(), "IS_ACTIVE_TRACKPANEL").observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 981)));
        C722920SHf.LIZIZ(LIZ(), "rotate_changed_event").observe(this.h, new C513740Jyb(AFLambdaS373S0000000_17.get$arr$(364)));
        C722920SHf.LIZIZ(LIZ(), "is_bottom_panel_showing").observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 982)));
        C722920SHf.LIZIZ(LIZ(), "switch_track_style").observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 983)));
        C724590SNq c724590SNq = C724590SNq.LIZIZ;
        c724590SNq.LIZ("key_mainViewModel").observe(this.h, new AObjectS155S0100000_17(this, 211));
        c724590SNq.LIZ("key_add_audio").observe(this.h, new AObjectS155S0100000_17(this, 204));
        c724590SNq.LIZ("key_add_filter").observe(this.h, new AObjectS155S0100000_17(this, 205));
        C722920SHf.LIZIZ(LIZ(), "animation_changed_event").observe(this.h, new AObjectS155S0100000_17(this, 206));
        C722920SHf.LIZIZ(LIZ(), "select_slot_event").observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 976)));
        C722920SHf.LIZIZ(LIZ(), "select_slot_and_seek_to_start").observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 977)));
        C722920SHf.LIZIZ(LIZ(), "move_track_to_position").observe(this.h, new C513740Jyb(new ALambdaS901S0100000_17(this, 978)));
        C722920SHf.LIZIZ(LIZ(), "main_track_slot_clip_event").observe(this.h, new AObjectS155S0100000_17(this, 207));
        C722920SHf.LIZIZ(LIZ(), "main_track_slot_move_event").observe(this.h, new AObjectS155S0100000_17(this, 208));
        C722920SHf.LIZIZ(LIZ(), "panel_operation_event").observe(this.h, new AObjectS282S0000000_17(this, 2));
        LIZ().getUndoRedoManager().LIZLLL(this.v);
        TrackPanel trackPanel = this.d;
        if (trackPanel != null) {
            trackPanel.setActionListener(new C0SQD() { // from class: com.ss.ugc.android.editor.components.base.EditorPlayground$handleTrackPanelEvent$1
                @Override // X.C0SQD
                public final void LIZ(NLETrackSlot slot) {
                    Intrinsics.checkNotNullParameter(slot, "slot");
                }

                @Override // X.C0SQD
                public final boolean LJ(NLETrackSlot nLETrackSlot) {
                    return false;
                }

                @Override // X.C0SQD
                public final void LJJJJZ(NLETrackSlot nLETrackSlot) {
                }

                @Override // X.C0SQD
                public final void LIZJ() {
                    C721270SAw.LIZIZ("EditorPlayground", "onScaleEnd ");
                }

                @Override // X.C0SQD
                public final void LIZIZ() {
                    C721270SAw.LIZIZ("EditorPlayground", "onScaleBegin ");
                    this.LIZ.LIZ().getPlayer().pause();
                }

                @Override // X.C0SQD
                public final void LJJLI() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.a.LIZ, "封面暂时不可用", 0));
                }

                @Override // X.C0SQD
                public final void LJJJLIIL() {
                    Lazy lazy = ActivityResultLauncher.LIZ;
                    FragmentActivity activity = this.LIZ.b;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C722920SHf.LJIJI(C721290SAy.LIZ(activity), "is_showing_album_page", Boolean.TRUE);
                    IAlbumService iAlbumService = (IAlbumService) ActivityResultLauncher.LIZ.getValue();
                    if (iAlbumService != null) {
                        iAlbumService.LIZIZ(activity, 3001, new C724440SNb(40, null, AlbumPickType.ADD, 20));
                    }
                }

                @Override // X.C0SQD
                public final void LJJLIIIIJ() {
                    if (Intrinsics.areEqual(C722920SHf.LJIILIIL(this.LIZ.LIZ(), "is_bottom_panel_showing"), Boolean.TRUE)) {
                        C722920SHf.LJIJI(this.LIZ.LIZ(), "common_close_panel_event", new C723970SLg(true));
                    }
                }

                @Override // X.C0SQD
                public final void LJJLIIIJILLIZJL() {
                    this.LIZ.LIZ().getPlayer().pause();
                    C0SNI c0sni = this.LIZ.e;
                    if (c0sni != null) {
                        c0sni.setVisible(false);
                    }
                    C0SNO c0sno = this.LIZ.g;
                    if (c0sno != null) {
                        c0sno.setVisible(false);
                    }
                    C0SN4 c0sn4 = this.LIZ.f;
                    if (c0sn4 != null) {
                        c0sn4.LIZ(false);
                    }
                }

                @Override // X.C0SQD
                public final void LJJLIIIJJIZ(String str) {
                }

                @Override // X.C0SQD
                public final void onScale(float f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScale ");
                    sb.append(f);
                    C721270SAw.LIZIZ("EditorPlayground", StringBuilderCache.release(sb));
                }

                @Override // X.C0SQD
                public final void LJJJLZIJ(C0SN9 seek) {
                    MutableLiveData<Long> mutableLiveData;
                    Intrinsics.checkNotNullParameter(seek, "seek");
                    if (seek.LJFF) {
                        if (this.LIZ.LIZ().getPlayer().isPlaying()) {
                            this.LIZ.LJIIIZ();
                            this.LIZ.LIZ().getPlayer().pause();
                        }
                        long jLJIIJJI = C722920SHf.LJIIJJI(this.LIZ.LIZ());
                        if (seek.LJI) {
                            this.LIZ.LIZ().getPlayer().K0(TimeUnit.MICROSECONDS.toMillis(seek.LIZ), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, seek.LJ, seek.LIZLLL);
                            this.LIZ.LJFF(Long.valueOf(jLJIIJJI), 0L);
                        } else {
                            this.LIZ.LIZ().getPlayer().K0(TimeUnit.MICROSECONDS.toMillis(seek.LIZ), NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing, seek.LJ, seek.LIZLLL);
                        }
                        long j = 1000;
                        long j2 = seek.LIZ / j;
                        if (jLJIIJJI <= j2) {
                            this.LIZ.LJFF(Long.valueOf(j2), Long.valueOf(seek.LIZ / j));
                        }
                    }
                    C722920SHf.LJIJI(this.LIZ.LIZ(), "video_position_event", Long.valueOf(seek.LIZ));
                    C730180Sdp c730180Sdp = this.LIZ.c;
                    if (c730180Sdp != null) {
                        long j3 = seek.LIZ;
                        PreviewPanelViewModel previewPanelViewModel = c730180Sdp.LJFF;
                        if (previewPanelViewModel != null && (mutableLiveData = previewPanelViewModel.b) != null) {
                            mutableLiveData.setValue(Long.valueOf(j3));
                        }
                    }
                }

                @Override // X.C0SQD
                public final void LJJLIIIJL(int i, int i2) {
                    C0SNI c0sni = this.LIZ.e;
                    if (c0sni != null) {
                        c0sni.setVisible(true);
                    }
                    C0SNO c0sno = this.LIZ.g;
                    if (c0sno != null) {
                        c0sno.setVisible(true);
                    }
                    C0SN4 c0sn4 = this.LIZ.f;
                    if (c0sn4 != null) {
                        c0sn4.LIZ(true);
                    }
                    C0SN8 c0sn8 = this.LIZ.j;
                    if (c0sn8 != null) {
                        c0sn8.LJFF(i - i2);
                    }
                }

                @Override // X.C0SQD
                public final void LJJJJLL(NLETrackSlot segment, NLETrackSlot nextSegment) {
                    C0SNC currentSlotInfo;
                    C724470SNe c724470SNeLIZLLL;
                    Intrinsics.checkNotNullParameter(segment, "segment");
                    Intrinsics.checkNotNullParameter(nextSegment, "nextSegment");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get current slot info  ");
                    TrackPanel trackPanel2 = this.LIZ.d;
                    if (trackPanel2 != null) {
                        currentSlotInfo = trackPanel2.getCurrentSlotInfo();
                    } else {
                        currentSlotInfo = null;
                    }
                    sb.append(currentSlotInfo);
                    C721270SAw.LIZIZ("EditorPlayground", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onTransitionClick segment: ");
                    sb2.append(segment);
                    sb2.append("  nextSegment: ");
                    sb2.append(nextSegment);
                    C721270SAw.LIZ(StringBuilderCache.release(sb2));
                    C722920SHf.LJIJI(this.LIZ.LIZ(), "transition_track_slot_click_event", new C722970SHk(segment, nextSegment));
                    C0SNI c0sni = this.LIZ.e;
                    if (c0sni != null && (c724470SNeLIZLLL = c0sni.LIZLLL()) != null) {
                        c724470SNeLIZLLL.LIZLLL();
                    }
                    C0SNO c0sno = this.LIZ.g;
                    if (c0sno != null) {
                        c0sno.LLLLZLLIL();
                    }
                    C0SN8 c0sn8 = this.LIZ.j;
                    if (c0sn8 != null) {
                        c0sn8.LJIILIIL();
                    }
                }

                @Override // X.C0SQD
                public final void LJJL(boolean z, boolean z2) {
                    int i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("关闭原声被点击----isAllMute: ");
                    sb.append(z);
                    sb.append("  needUpdate: ");
                    sb.append(z2);
                    C721270SAw.LIZ(StringBuilderCache.release(sb));
                    EditorPlayground editorPlayground = this.LIZ;
                    editorPlayground.s = z;
                    if (z2) {
                        FragmentActivity fragmentActivity = editorPlayground.b;
                        if (z) {
                            i = R.string.__res_0x7f1114cd;
                        } else {
                            i = R.string.open_volume;
                        }
                        String string = fragmentActivity.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C0SU7.LIZJ(string);
                        C722920SHf.LJIJI(this.LIZ.LIZ(), "ori_audio_mute_event", Boolean.valueOf(z));
                        C722920SHf.LJIJI(this.LIZ.LIZ(), "click_audio_mute_by_user_event", Boolean.TRUE);
                        C0SN8 c0sn8 = this.LIZ.j;
                        if (c0sn8 != null) {
                            c0sn8.LJIIIIZZ(z);
                        }
                    }
                    ((CutViewModel) this.LIZ.p.getValue()).refreshVolume();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0SQD
                public final void LJJLIIIJ(NLETrack nLETrack, boolean z) {
                    PreviewPanelViewModel previewPanelViewModel;
                    MutableLiveData mutableLiveData;
                    Triple triple;
                    if (nLETrack != null && z) {
                        C730180Sdp c730180Sdp = this.LIZ.c;
                        if (c730180Sdp != null && (previewPanelViewModel = c730180Sdp.LJFF) != null && (mutableLiveData = previewPanelViewModel.j) != null && (triple = (Triple) mutableLiveData.getValue()) != null) {
                            Triple<? extends NLETrack, ? extends NLETrackSlot, Integer> triple2 = new Triple<>(triple.getFirst(), triple.getSecond(), Integer.valueOf(!z ? 1 : 0));
                            PreviewPanelViewModel previewPanelViewModel2 = c730180Sdp.LJFF;
                            if (previewPanelViewModel2 != null) {
                                previewPanelViewModel2.el1(triple2);
                            }
                        }
                        if (C0SNA.LIZ[C722920SHf.LJIILJJIL(nLETrack).ordinal()] == 1) {
                            C730180Sdp c730180Sdp2 = this.LIZ.c;
                            if (c730180Sdp2 != null) {
                                c730180Sdp2.LIZIZ("video_material");
                                return;
                            }
                            return;
                        }
                        C730180Sdp c730180Sdp3 = this.LIZ.c;
                        if (c730180Sdp3 == null) {
                            return;
                        }
                        c730180Sdp3.LIZJ();
                        return;
                    }
                    C730180Sdp c730180Sdp4 = this.LIZ.c;
                    if (c730180Sdp4 != null) {
                        c730180Sdp4.LIZJ();
                    }
                }

                @Override // X.C0SQD
                public final void LJJJZ(HorizontallyState state, NLETrackSlot slot, int i) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    C0SN8 c0sn8 = this.LIZ.j;
                    if (c0sn8 != null) {
                        if (state == HorizontallyState.LEFT) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c0sn8.LIZIZ(i, z);
                    }
                }

                @Override // X.C0SQD
                public final void LJJJJZI(NLETrackSlot nleTrackSlot, int i, int i2) {
                    Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMainTrackMoveSlot  fromIndex:");
                    sb.append(i);
                    sb.append(" toIndex:");
                    sb.append(i2);
                    sb.append('\n');
                    sb.append(nleTrackSlot);
                    C721270SAw.LIZIZ("EditorPlayground", StringBuilderCache.release(sb));
                    C722920SHf.LJIJJ(this.LIZ.LIZ(), "main_track_slot_move_event", new C0SNE(nleTrackSlot, i, i2));
                }

                @Override // X.C0SQD
                public final void LJJLIIIJJI(NLETrack nLETrack, NLETrackSlot nLETrackSlot, boolean z) {
                    boolean zBooleanValue;
                    int i;
                    long j;
                    C0SNC currentSlotInfo;
                    C0SN8 c0sn8;
                    TrackStyle trackStyleLJIILLIIL = this.LIZ.d.LJIILLIIL(nLETrack);
                    Boolean bool = (Boolean) C722920SHf.LJIILIIL(this.LIZ.LIZ(), "is_canvas_edit_mode");
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    NLETrackSlot selectedTrackSlot = this.LIZ.LIZ().getSelectedTrackSlot();
                    if (selectedTrackSlot != null) {
                        EditorPlayground editorPlayground = this.LIZ;
                        if (NLESegmentSticker.LIZ(selectedTrackSlot.LJJLIIIJILLIZJL()) != null || NLESegmentTextTemplate.LIZJ(selectedTrackSlot.LJJLIIIJILLIZJL()) != null || NLESegmentNewTextTemplate.LIZ(selectedTrackSlot.LJJLIIIJILLIZJL()) != null) {
                            editorPlayground.LIZ().getPlayer().LJIIL(selectedTrackSlot);
                        }
                    }
                    NLEEditorContext nLEEditorContextLIZ = this.LIZ.LIZ();
                    NLETrackSlot selectedTrackSlot2 = this.LIZ.LIZ().getSelectedTrackSlot();
                    TrackStyle trackStyle = TrackStyle.CLIP;
                    if (trackStyleLJIILLIIL == trackStyle) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    C722920SHf.LJIJI(nLEEditorContextLIZ, "selected_track_slot_event", new C0SLF(nLETrack, nLETrackSlot, selectedTrackSlot2, z, i));
                    if (z && nLETrack != null && nLETrackSlot != null && trackStyleLJIILLIIL == trackStyle && (c0sn8 = this.LIZ.j) != null) {
                        c0sn8.LIZLLL(MapsKt__MapsKt.emptyMap());
                    }
                    if (trackStyleLJIILLIIL == trackStyle) {
                        LJJLIIIJ(nLETrack, true);
                    }
                    if (nLETrackSlot == null) {
                        if (zBooleanValue) {
                            TrackPanel trackPanel2 = this.LIZ.d;
                            if (trackPanel2 != null) {
                                trackPanel2.LJJIII(TrackState.NORMAL);
                            }
                            C730180Sdp c730180Sdp = this.LIZ.c;
                            if (c730180Sdp != null) {
                                c730180Sdp.LIZJ();
                            }
                            this.LIZ.getClass();
                        }
                    } else if (!zBooleanValue) {
                        this.LIZ.LIZ().getPlayer().pause();
                    }
                    C0SNI c0sni = this.LIZ.e;
                    if (c0sni != null) {
                        c0sni.LIZIZ(nLETrack, nLETrackSlot);
                    }
                    if (nLETrackSlot != null) {
                        EditorPlayground editorPlayground2 = this.LIZ;
                        TrackPanel trackPanel3 = editorPlayground2.d;
                        if (trackPanel3 != null && (currentSlotInfo = trackPanel3.getCurrentSlotInfo()) != null) {
                            j = currentSlotInfo.LIZJ;
                        } else {
                            j = 0;
                        }
                        long[] jArr = new long[2];
                        editorPlayground2.LIZ().getSelectedSlotTimeRange(jArr, null);
                        long j2 = jArr[0];
                        long j3 = jArr[1];
                        int i2 = C0SNA.LIZIZ[editorPlayground2.d.getCurrentTrackItemDisplayStyle().ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                if (j2 > j) {
                                    editorPlayground2.LIZ().getPlayer().LJIIIZ(j2 + 1000);
                                    return;
                                } else if (j > j3) {
                                    editorPlayground2.LIZ().getPlayer().LJIIIZ(j3 - 1000);
                                    return;
                                } else {
                                    if (zBooleanValue) {
                                        return;
                                    }
                                    editorPlayground2.LIZ().getPlayer().LJIIIZ(j);
                                    return;
                                }
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (j2 <= j && j <= j3) {
                            if (zBooleanValue) {
                                return;
                            }
                            editorPlayground2.LIZ().getPlayer().LJIIIZ(j);
                            return;
                        }
                        editorPlayground2.LIZ().getPlayer().LJIIIZ(j2 + 1000);
                    }
                }

                @Override // X.C0SQD
                public final void LJJIIJ(NLETrackSlot slot, int i, int i2, int i3) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    C722920SHf.LJIJJ(this.LIZ.LIZ(), "main_track_slot_clip_event", new C0SNB(slot, i, i2, i3));
                    C501510Jes.LIZ(50L, new ALambdaS109S0201000_17(i3, slot, this.LIZ, 3));
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
                    if (nLESegmentVideoDynamicCast == null) {
                        return;
                    }
                    int iLIZ = (int) ((i2 / C721520SBv.LIZ(nLESegmentVideoDynamicCast)) - (slot.getDuration() / 1000));
                    C0SN8 c0sn8 = this.LIZ.j;
                    if (c0sn8 != null) {
                        if (i3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c0sn8.LIZIZ(iLIZ, z);
                    }
                }

                @Override // X.C0SQD
                public final void LJJLIIIJLJLI(NLETrack nLETrack, NLETrackSlot nLETrackSlot, TrackStyle style, boolean z) {
                    int i;
                    C0SN8 c0sn8;
                    Intrinsics.checkNotNullParameter(style, "style");
                    if (z) {
                        if (style == TrackStyle.CLIP && nLETrack != null && nLETrackSlot != null && (c0sn8 = this.LIZ.j) != null) {
                            c0sn8.LIZLLL(MapsKt__MapsKt.emptyMap());
                        }
                        if (style == TrackStyle.CLIP) {
                            this.LIZ.LIZ().getPlayer().pause();
                        }
                    }
                    NLEEditorContext nLEEditorContextLIZ = this.LIZ.LIZ();
                    NLETrackSlot selectedTrackSlot = this.LIZ.LIZ().getSelectedTrackSlot();
                    TrackStyle trackStyle = TrackStyle.CLIP;
                    if (style == trackStyle) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    C722920SHf.LJIJI(nLEEditorContextLIZ, "selected_track_slot_event", new C0SLF(nLETrack, nLETrackSlot, selectedTrackSlot, z, i));
                    if (style == trackStyle) {
                        LJJLIIIJ(nLETrack, true);
                    } else {
                        LJJLIIIJ(nLETrack, false);
                    }
                }

                @Override // X.C0SQD
                public final void LJJJLL(NLETrackSlot slot, long j, long j2, boolean z, HorizontallyState side) {
                    boolean zHasExtra;
                    NLETrack selectedTrack;
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    Intrinsics.checkNotNullParameter(side, "side");
                    if (z) {
                        boolean zHasExtra2 = slot.hasExtra("audio_stick_points");
                        NLETrackSlot selectedTrackSlot = this.LIZ.LIZ().getSelectedTrackSlot();
                        if (selectedTrackSlot != null) {
                            zHasExtra = selectedTrackSlot.hasExtra("audio_stick_points");
                        } else {
                            zHasExtra = false;
                        }
                        if (zHasExtra2 && zHasExtra && (selectedTrack = this.LIZ.LIZ().getSelectedTrack()) != null) {
                            selectedTrack.setExtra("track_extra_is_user_edit_video", "true");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("--onClip ");
                        sb.append(slot);
                        sb.append(" \nstartDiff: ");
                        sb.append(j);
                        sb.append("\nduration: ");
                        sb.append(j2);
                        C721270SAw.LIZIZ("EditorPlayground", StringBuilderCache.release(sb));
                        C722920SHf.LJIJJ(this.LIZ.LIZ(), "track_slot_clip_event", new C0SLE(j, slot, j2));
                    }
                }

                @Override // X.C0SQD
                public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
                    boolean z2;
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("--onMove fromTrackIndex：");
                    sb.append(i);
                    sb.append(" toTrackIndex：");
                    sb.append(i2);
                    sb.append(" newStart：");
                    sb.append(j);
                    sb.append(" curPosition：");
                    sb.append(j2);
                    sb.append('\n');
                    sb.append(slot);
                    C721270SAw.LIZIZ("EditorPlayground", StringBuilderCache.release(sb));
                    C0SN8 c0sn8 = this.LIZ.j;
                    if (c0sn8 != null) {
                        if (i == i2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        long j4 = 1000;
                        c0sn8.LJIIL(slot, slot.getDuration() / j4, j3 / j4, z2);
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C722920SHf.LJIJI(this.LIZ.LIZ(), "track_slot_move_event", new C0SLN(i, i2, j, j2, j3, slot, z));
                    C0SN8 c0sn82 = this.LIZ.j;
                    if (c0sn82 != null) {
                        c0sn82.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            });
        }
        C722920SHf.LIZ(LIZ(), new C722910SHe() { // from class: X.0SMS
            @Override // X.C0SM5
            public final void LIZIZ(Operation op, boolean z) {
                int i;
                Intrinsics.checkNotNullParameter(op, "op");
                TrackPanel trackPanel2 = this.LIZ.d;
                if (trackPanel2 != null) {
                    if (op == Operation.UNDO) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    trackPanel2.LJ(i, z);
                }
            }
        });
        C0SNI c0sni = this.e;
        if (c0sni != 0) {
            c0sni.LIZJ(new InterfaceC724630SNu() { // from class: X.0SNF
                @Override // X.InterfaceC724630SNu
                public final void LIZJ() {
                }

                @Override // X.InterfaceC724630SNu
                public final void LIZLLL() {
                    NLEEditorContext nLEEditorContextLIZ = this.LIZ.LIZ();
                    Boolean bool = Boolean.FALSE;
                    boolean zBooleanValue = ((Boolean) C722920SHf.LJIIL(nLEEditorContextLIZ, "is_pre_selected_track_effect", bool)).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) C722920SHf.LJIIL(this.LIZ.LIZ(), "is_pre_selected_track_text", bool)).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) C722920SHf.LJIIL(this.LIZ.LIZ(), "is_pre_selected_track_sticker", bool)).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) C722920SHf.LJIIL(this.LIZ.LIZ(), "is_pre_selected_track_text_template", bool)).booleanValue();
                    boolean zBooleanValue5 = ((Boolean) C722920SHf.LJIIL(this.LIZ.LIZ(), "is_pre_selected_track_adjust", bool)).booleanValue();
                    boolean zBooleanValue6 = ((Boolean) C722920SHf.LJIIL(this.LIZ.LIZ(), "is_pre_selected_track_filter", bool)).booleanValue();
                    if (!zBooleanValue && !zBooleanValue2 && !zBooleanValue3 && !zBooleanValue4 && !zBooleanValue5 && !zBooleanValue6) {
                        TrackPanel trackPanel2 = this.LIZ.d;
                        if (trackPanel2 != null) {
                            trackPanel2.LJJIII(TrackState.NORMAL);
                        }
                        C730180Sdp c730180Sdp = this.LIZ.c;
                        if (c730180Sdp != null) {
                            c730180Sdp.LIZIZ("video_material");
                        }
                    }
                    TrackPanel trackPanel3 = this.LIZ.d;
                    if (trackPanel3 != null) {
                        trackPanel3.LJFF();
                    }
                }

                @Override // X.InterfaceC724630SNu
                public final void LIZ(C724500SNh funcItem) {
                    Intrinsics.checkNotNullParameter(funcItem, "funcItem");
                    if (TextUtils.equals(funcItem.LIZLLL, "sticker")) {
                        C724590SNq.LIZIZ.LIZ("key_sticker_enable").postValue(Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC724630SNu
                public final void LJ(C724500SNh funcItem) {
                    Intrinsics.checkNotNullParameter(funcItem, "funcItem");
                    if (TextUtils.equals(funcItem.LIZLLL, "sticker")) {
                        C724590SNq.LIZIZ.LIZ("key_sticker_enable").postValue(Boolean.FALSE);
                    }
                }

                @Override // X.InterfaceC724630SNu
                public final void LIZIZ(boolean z) {
                    if (z) {
                        TrackPanel trackPanel2 = this.LIZ.d;
                        if (trackPanel2 != null) {
                            trackPanel2.LIZIZ(TrackStyle.LINE);
                        }
                        C730180Sdp c730180Sdp = this.LIZ.c;
                        if (c730180Sdp != null) {
                            c730180Sdp.LIZIZ("video_material");
                        }
                        TrackPanel trackPanel3 = this.LIZ.d;
                        if (trackPanel3 != null) {
                            trackPanel3.LJJIII(TrackState.NORMAL);
                            return;
                        }
                        return;
                    }
                    TrackPanel trackPanel4 = this.LIZ.d;
                    if (trackPanel4 == null) {
                        return;
                    }
                    trackPanel4.LJFF();
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // X.InterfaceC724630SNu
                public final void LJFF(C724500SNh funcItem) {
                    TrackPanel trackPanel2;
                    TrackPanel trackPanel3;
                    TrackPanel trackPanel4;
                    Intrinsics.checkNotNullParameter(funcItem, "funcItem");
                    String str = funcItem.LIZLLL;
                    Objects.requireNonNull(str);
                    switch (str.hashCode()) {
                        case -1818789622:
                            if (str.equals("filter_state") && (trackPanel4 = this.LIZ.d) != null) {
                                trackPanel4.LJJIII(TrackState.FILTER);
                                break;
                            }
                            break;
                        case -1769577557:
                            if (str.equals("global_adjust") && (trackPanel3 = this.LIZ.d) != null) {
                                trackPanel3.LJJIII(TrackState.ADJUST);
                                break;
                            }
                            break;
                        case -409423403:
                            if (str.equals("video_effect") && (trackPanel2 = this.LIZ.d) != null) {
                                trackPanel2.LJJIII(TrackState.VIDEOEFFECT);
                                break;
                            }
                            break;
                        case 93166550:
                            if (str.equals("audio")) {
                                C730180Sdp c730180Sdp = this.LIZ.c;
                                if (c730180Sdp != null) {
                                    c730180Sdp.LIZJ();
                                }
                                TrackPanel trackPanel5 = this.LIZ.d;
                                if (trackPanel5 != null) {
                                    trackPanel5.LJJIII(TrackState.AUDIO);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        C722920SHf.LIZIZ(LIZ(), "selected_track_slot_event").observe(this.h, new AObjectS155S0100000_17(this, 212));
        C730180Sdp c730180Sdp = this.c;
        if (c730180Sdp != null) {
            InterfaceC730330Se4 interfaceC730330Se4 = new InterfaceC730330Se4() { // from class: X.0SMY
                public double LIZ;
                public double LIZIZ;

                @Override // X.InterfaceC730330Se4
                public final void LIZJ() {
                }

                @Override // X.InterfaceC730330Se4
                public final void LJI() {
                }

                @Override // X.InterfaceC730330Se4
                public final void LJII() {
                }

                @Override // X.InterfaceC730330Se4
                public final void LJIIIIZZ() {
                }

                @Override // X.InterfaceC730330Se4
                public final void LIZ(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC730330Se4
                public final void LJIIIZ(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC730330Se4
                public final void LJ(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.getAction() == 0) {
                        this.LIZJ.LIZ().getPlayer().pause();
                    }
                }

                @Override // X.InterfaceC730330Se4
                public final void LIZLLL(InterfaceC730200Sdr material, NLETrack track, NLETrackSlot slot) {
                    Intrinsics.checkNotNullParameter(material, "material");
                    Intrinsics.checkNotNullParameter(track, "track");
                    Intrinsics.checkNotNullParameter(slot, "slot");
                }

                @Override // X.InterfaceC730330Se4
                public final void LJFF(InterfaceC730200Sdr material, NLETrack track, NLETrackSlot slot) {
                    Intrinsics.checkNotNullParameter(material, "material");
                    Intrinsics.checkNotNullParameter(track, "track");
                    Intrinsics.checkNotNullParameter(slot, "slot");
                }

                @Override // X.InterfaceC730330Se4
                public final void LJIIJJI(InterfaceC730200Sdr material, NLETrack track, NLETrackSlot slot) {
                    Intrinsics.checkNotNullParameter(material, "material");
                    Intrinsics.checkNotNullParameter(track, "track");
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    if (this.LIZ == 0.0d) {
                        this.LIZ = slot.LJIIJ();
                    }
                    this.LIZIZ = slot.LJIIJ();
                }

                @Override // X.InterfaceC730330Se4
                public final void LIZIZ(InterfaceC730200Sdr material, NLETrack track, NLETrackSlot slot, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(material, "material");
                    Intrinsics.checkNotNullParameter(track, "track");
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    Intrinsics.checkNotNullParameter(e, "e");
                    C722920SHf.LJIJI(this.LIZJ.LIZ(), "select_slot_event", new C0SNK(slot, 0, null, 14));
                }

                @Override // X.InterfaceC730330Se4
                public final void LJIIJ(InterfaceC730200Sdr material, NLETrack track, NLETrackSlot slot, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(material, "material");
                    Intrinsics.checkNotNullParameter(track, "track");
                    Intrinsics.checkNotNullParameter(slot, "slot");
                    Intrinsics.checkNotNullParameter(e, "e");
                    C722920SHf.LJIJI(this.LIZJ.LIZ(), "select_slot_event", new C0SNK(slot, 0, null, 14));
                }

                /* JADX WARN: Code restructure failed: missing block: B:5:0x0009, code lost:
                
                    if (r7 != false) goto L6;
                 */
                /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
                /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
                @Override // X.InterfaceC730330Se4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJIIL(X.InterfaceC730200Sdr r6, boolean r7, boolean r8, boolean r9) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "material"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        if (r9 != 0) goto L5f
                        if (r8 != 0) goto L5f
                        if (r7 == 0) goto L27
                    Lb:
                        com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.MOVE_CANVAS
                        java.lang.String r2 = r0.getNameId()
                    L11:
                        com.ss.ugc.android.editor.components.base.EditorPlayground r0 = r5.LIZJ
                        com.ss.ugc.android.editor.core.NLEEditorContext r0 = r0.LIZ()
                        X.0SHv r1 = r0.getEditor()
                        X.0SMR r0 = new X.0SMR
                        r0.<init>(r2)
                        java.lang.String r0 = com.ss.ugc.android.editor.core.utils.GsonUtil.LIZIZ(r0)
                        r1.LJIILL(r0)
                    L27:
                        double r2 = r5.LIZ
                        double r0 = r5.LIZIZ
                        double r2 = r2 - r0
                        double r3 = java.lang.Math.abs(r2)
                        r1 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L5d
                        double r3 = r5.LIZ
                        double r1 = r5.LIZIZ
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L57
                        r1 = 1
                    L42:
                        com.ss.ugc.android.editor.components.base.EditorPlayground r0 = r5.LIZJ
                        X.0SN8 r0 = r0.j
                        if (r0 == 0) goto L50
                        if (r1 != 0) goto L4c
                        if (r9 == 0) goto L4d
                    L4c:
                        r7 = 0
                    L4d:
                        r0.LIZ(r1, r7, r9)
                    L50:
                        r0 = 0
                        r5.LIZ = r0
                        r5.LIZIZ = r0
                        return
                    L57:
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 >= 0) goto L5d
                        r1 = -1
                        goto L42
                    L5d:
                        r1 = 0
                        goto L42
                    L5f:
                        if (r7 != 0) goto Lb
                        if (r8 == 0) goto L6a
                        com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.ZOOM_CANVAS
                        java.lang.String r2 = r0.getNameId()
                        goto L11
                    L6a:
                        if (r9 == 0) goto L73
                        com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.ROTATE_CANVAS
                        java.lang.String r2 = r0.getNameId()
                        goto L11
                    L73:
                        java.lang.String r2 = ""
                        goto L11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0SMY.LJIIL(X.0Sdr, boolean, boolean, boolean):void");
                }
            };
            GestureDispatcher gestureDispatcher = c730180Sdp.LJIIL;
            if (gestureDispatcher != null) {
                gestureDispatcher.LIZLLL = interfaceC730330Se4;
            }
        }
    }

    public static TrackStyle LJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return TrackStyle.CLIP;
            }
            if (num.intValue() == 1) {
                return TrackStyle.LINE;
            }
            return null;
        }
        return null;
    }

    public final void LJII(boolean z) {
        C0SN5 c0sn5;
        C0SN4 c0sn4 = this.f;
        if (c0sn4 != null && (c0sn5 = c0sn4.p) != null) {
            ImageView imageView = c0sn5.LIZ.b;
            if (imageView != null) {
                imageView.setActivated(z);
            }
            HashMap<String, Object> map = C0SO6.LIZ;
            if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
                if (z) {
                    C0SN4 c0sn42 = c0sn5.LIZ;
                    ImageView imageView2 = c0sn42.b;
                    if (imageView2 != null) {
                        imageView2.setContentDescription(c0sn42.a.getString(R.string.__res_0x7f113428));
                        return;
                    }
                    return;
                }
                C0SN4 c0sn43 = c0sn5.LIZ;
                ImageView imageView3 = c0sn43.b;
                if (imageView3 == null) {
                    return;
                }
                imageView3.setContentDescription(c0sn43.a.getString(R.string.__res_0x7f113429));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.ss.ugc.android.editor.components.base.EditorPlayground$nleEditorListener$1] */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.ss.ugc.android.editor.components.base.EditorPlayground$undoRedoListener$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.lifecycle.LifecycleOwner] */
    public EditorPlayground(C0SLS c0sls) {
        this.a = c0sls;
        FragmentActivity fragmentActivity = c0sls.LIZ;
        this.b = fragmentActivity;
        this.c = c0sls.LIZIZ;
        this.d = c0sls.LIZJ;
        this.e = c0sls.LIZLLL;
        this.f = c0sls.LJFF;
        this.g = c0sls.LJ;
        ?? r0 = c0sls.LJI;
        this.h = r0 != 0 ? r0 : fragmentActivity;
        this.i = c0sls.LJII;
        this.k = new WeakHandler.IHandler() { // from class: X.0SNH
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                TrackPanel trackPanel = this.a.d;
                if (trackPanel != null) {
                    trackPanel.LJJIIZI(new C724450SNc(TimeUnit.MILLISECONDS.toMicros(message.arg1), false, false));
                }
            }
        };
        this.l = new C0SND(this.k);
        this.f14138m = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1357));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EditorPlayground_<init>_mHandler");
        this.o = transmitHandler;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1356));
        this.f14139t = new ArrayDeque<>();
        this.u = new NLEEditorListener() { // from class: com.ss.ugc.android.editor.components.base.EditorPlayground$nleEditorListener$1
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                this.LIZ.LIZ().getEditor().reload();
                EditorPlayground editorPlayground = this.LIZ;
                editorPlayground.q = C722920SHf.LJIIJ(editorPlayground.LIZ());
                NLEEditor nLEEditorLJIIIZ = C722920SHf.LJIIIZ(this.LIZ.LIZ());
                Intrinsics.checkNotNullParameter(nLEEditorLJIIIZ, "<this>");
                if (Intrinsics.areEqual(nLEEditorLJIIIZ.LJIIIIZZ("only_update_preview_panel"), "TRUE")) {
                    C501510Jes.LIZIZ(0L, new ALambdaS848S0100000_17(this.LIZ, 1358));
                    return;
                }
                NLEModel nLEModel = this.LIZ.q;
                if (nLEModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleModel");
                    nLEModel = null;
                }
                C0SB1.LIZLLL(nLEModel, this.LIZ.b);
                C501510Jes.LIZIZ(0L, new ALambdaS848S0100000_17(this.LIZ, 1359));
                EditorPlayground editorPlayground2 = this.LIZ;
                if (!editorPlayground2.i) {
                    editorPlayground2.LIZJ();
                }
            }
        };
        this.v = new C0SM5() { // from class: com.ss.ugc.android.editor.components.base.EditorPlayground$undoRedoListener$1
            public String LIZ;
            public String LIZIZ;
            public final Lazy LIZJ;

            {
                TrackStyle trackStyle = TrackStyle.NONE;
                this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(442));
            }

            @Override // X.C0SM5
            public final void LIZ(Operation op) {
                TrackStyle trackStyleLJIILLIIL;
                String strLIZIZ;
                C0SMR c0smr;
                Intrinsics.checkNotNullParameter(op, "op");
                TrackPanel trackPanel = this.LIZLLL.d;
                if (trackPanel == null || (trackStyleLJIILLIIL = trackPanel.LJIILLIIL(null)) == null) {
                    trackStyleLJIILLIIL = TrackStyle.LINE;
                }
                if (trackStyleLJIILLIIL == TrackStyle.NONE) {
                    TrackStyle trackStyle = TrackStyle.NONE;
                }
                Operation operation = Operation.UNDO;
                if (op == operation && (strLIZIZ = C722920SHf.LJIIIZ(this.LIZLLL.LIZ()).LJII().LIZLLL().LIZIZ()) != null && strLIZIZ.length() != 0 && (c0smr = (C0SMR) GsonUtil.LIZ(strLIZIZ, C0SMR.class)) != null) {
                    EditorPlayground editorPlayground = this.LIZLLL;
                    this.LIZIZ = c0smr.LIZ;
                    this.LIZ = C0SMQ.LIZ(c0smr, operation, editorPlayground.b, (Map) this.LIZJ.getValue());
                }
            }

            @Override // X.C0SM5
            public final void LIZIZ(Operation op, boolean z) {
                C0SMR c0smr;
                Intrinsics.checkNotNullParameter(op, "op");
                Operation operation = Operation.REDO;
                if (op == operation) {
                    String strLIZIZ = C722920SHf.LJIIIZ(this.LIZLLL.LIZ()).LJII().LIZLLL().LIZIZ();
                    if (!TextUtils.isEmpty(strLIZIZ) && (c0smr = (C0SMR) GsonUtil.LIZ(strLIZIZ, C0SMR.class)) != null) {
                        EditorPlayground editorPlayground = this.LIZLLL;
                        this.LIZIZ = c0smr.LIZ;
                        this.LIZ = C0SMQ.LIZ(c0smr, operation, editorPlayground.b, (Map) this.LIZJ.getValue());
                    }
                }
                String str = this.LIZ;
                if (str != null && str.length() > 0) {
                    C0SU7.LIZJ(str);
                }
                String str2 = "none";
                if (op == Operation.UNDO) {
                    C0SN8 c0sn8 = this.LIZLLL.j;
                    if (c0sn8 != null) {
                        String str3 = this.LIZIZ;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        c0sn8.LJIIJJI(str2);
                        return;
                    }
                    return;
                }
                C0SN8 c0sn82 = this.LIZLLL.j;
                if (c0sn82 == null) {
                    return;
                }
                String str4 = this.LIZIZ;
                if (str4 != null) {
                    str2 = str4;
                }
                c0sn82.LJ(str2);
            }
        };
    }

    public final void LJIIIIZZ(List<EditMedia> list, boolean z) {
        String str;
        String string;
        if (z) {
            str = "pip";
        } else {
            str = "main";
        }
        int i = C0SNJ.LIZ;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("video_cnt", String.valueOf(list.size()));
        MediaUtil mediaUtil = MediaUtil.LIZ;
        FragmentActivity context = this.b;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            EditMedia editMedia = (EditMedia) obj;
            if (editMedia.isVideo()) {
                sb.append(C0MCY.LIZ.LIZLLL(context, editMedia.getPath()).LJ / 1000);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append("0,");
            }
            i2 = i3;
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = "0";
        }
        pairArr[1] = TuplesKt.to("video_cnt_duration", string);
        pairArr[2] = TuplesKt.to("type", str);
        MapsKt__MapsKt.mutableMapOf(pairArr);
        C721270SAw.LIZIZ("ReportUtils", "monitorReporter is null.");
    }

    public final void LJFF(Long l, Long l2) {
        long jLongValue;
        long jLongValue2;
        C0SN5 c0sn5;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        long j = 0;
        if (l != null && l.longValue() == 0) {
            jLongValue = C722920SHf.LJIIIIZZ(LIZ());
        } else {
            Intrinsics.checkNotNull(l);
            jLongValue = l.longValue();
        }
        if (l2 != null && l2.longValue() == 0) {
            NLEModel nLEModel = this.q;
            if (nLEModel != null) {
                jLongValue2 = TimeUnit.MICROSECONDS.toMillis(nLEModel.LJJJLZIJ());
            } else {
                jLongValue2 = C722920SHf.LJIIJJI(LIZ());
            }
        } else {
            Intrinsics.checkNotNull(l2);
            jLongValue2 = l2.longValue();
        }
        C0SN4 c0sn4 = this.f;
        if (c0sn4 != null && (c0sn5 = c0sn4.p) != null) {
            C0SN4 c0sn42 = c0sn5.LIZ;
            C0SN3 c0sn3 = c0sn42.k;
            if (c0sn3 != null) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0sn42.a, R.color.__res_0x7f060924);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0sn42.a, R.color.white);
                long j2 = c0sn3.LIZIZ;
                if (jLongValue2 >= j2) {
                    if (!c0sn42.n && jLongValue2 > j2) {
                        C0SU7.LIZJ("视频超出时长限制，末尾将被剪裁");
                        C0SN8 c0sn8 = c0sn42.o;
                        if (c0sn8 != null) {
                            c0sn8.LJI();
                        }
                        c0sn42.n = true;
                    }
                    View view2 = c0sn42.i;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    TextView textView = c0sn42.h;
                    if (textView != null) {
                        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    TextView textView2 = c0sn42.h;
                    if (textView2 != null) {
                        textView2.setAlpha(1.0f);
                    }
                } else {
                    View view3 = c0sn42.i;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    TextView textView3 = c0sn42.h;
                    if (textView3 != null) {
                        textView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    TextView textView4 = c0sn42.h;
                    if (textView4 != null) {
                        textView4.setAlpha(0.34f);
                    }
                }
                if (Math.floor(Math.max(jLongValue, 0L) / 1000.0d) >= c0sn3.LIZIZ / 1000) {
                    TextView textView5 = c0sn42.f;
                    if (textView5 != null) {
                        textView5.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    TextView textView6 = c0sn42.g;
                    if (textView6 != null) {
                        textView6.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    TextView textView7 = c0sn42.g;
                    if (textView7 != null) {
                        textView7.setAlpha(1.0f);
                    }
                    TextView textView8 = c0sn42.f;
                    if (textView8 != null) {
                        textView8.setAlpha(1.0f);
                    }
                } else {
                    TextView textView9 = c0sn42.f;
                    if (textView9 != null) {
                        textView9.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    TextView textView10 = c0sn42.g;
                    if (textView10 != null) {
                        textView10.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    TextView textView11 = c0sn42.f;
                    if (textView11 != null) {
                        textView11.setAlpha(0.34f);
                    }
                    TextView textView12 = c0sn42.g;
                    if (textView12 != null) {
                        textView12.setAlpha(0.34f);
                    }
                }
                j = 0;
            }
            String strLIZJ = C568550MBm.LIZJ((int) Math.max(jLongValue, j));
            int i = (int) jLongValue2;
            String strLIZJ2 = C568550MBm.LIZJ(i);
            TextView textView13 = c0sn5.LIZ.f;
            if (textView13 != null) {
                textView13.setText(strLIZJ);
            }
            TextView textView14 = c0sn5.LIZ.h;
            if (textView14 != null) {
                textView14.setText(strLIZJ2);
            }
            HashMap<String, Object> map = C0SO6.LIZ;
            if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue() && (view = c0sn5.LIZ.j) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0i8_res_0x7f0aacd8)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(c0sn5.LIZ.a.getString(R.string.__res_0x7f118b5a, C568550MBm.LIZIZ((int) Math.max(jLongValue, 0L)), C568550MBm.LIZIZ(i)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01b0  */
    @Override // X.InterfaceC724060SLp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLLZIL(int r22, android.content.Intent r23) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.components.base.EditorPlayground.LLLLZIL(int, android.content.Intent):boolean");
    }
}
