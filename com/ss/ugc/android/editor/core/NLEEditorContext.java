package com.ss.ugc.android.editor.core;

import X.C03AC;
import X.C0SHZ;
import X.C0SKX;
import X.C0SLH;
import X.C0SLI;
import X.C0SLJ;
import X.C0SLM;
import X.C0SNK;
import X.C408490FtE;
import X.C721520SBv;
import X.C722920SHf;
import X.C724330SMq;
import X.C756850Tfk;
import X.InterfaceC722930SHg;
import X.InterfaceC722940SHh;
import X.InterfaceC723030SHq;
import X.InterfaceC723080SHv;
import X.InterfaceC723800SKp;
import Y.AObjectS155S0100000_17;
import android.view.SurfaceView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEMediaABConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoFrameModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.core.api.impl.DefaultEditor;
import com.ss.ugc.android.editor.core.draft.DraftManager;
import com.ss.ugc.android.editor.core.handler.real.KeyframeEditor;
import com.ss.ugc.android.editor.core.manager.UndoRedoManager;
import com.ss.ugc.android.editor.core.vm.BaseViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEEditorContext extends BaseViewModel implements C0SHZ {
    public static final C0SLI Companion = new Object() { // from class: X.0SLI
    };
    public C0SLJ draftManager;
    public InterfaceC723080SHv editor;
    public InterfaceC722930SHg envVariables;
    public InterfaceC723800SKp exporter;
    public boolean hasInitialized;
    public C0SKX keyframeEditor;
    public LifecycleOwner lifecycleOwner;
    public final MutableLiveData<Object> mMutableKeyframeUpdateEvent;
    public INLEMediaSession nleSession;
    public InterfaceC723030SHq player;
    public InterfaceC722940SHh undoRedoManager;

    @Override // com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C0SLJ getDraftManager() {
        return this.draftManager;
    }

    @Override // X.C0SHZ
    public InterfaceC723080SHv getEditor() {
        return this.editor;
    }

    @Override // X.C0SHZ
    public InterfaceC722930SHg getEnvVariables() {
        return this.envVariables;
    }

    public InterfaceC723800SKp getExporter() {
        return this.exporter;
    }

    @Override // X.C0SHZ
    public boolean getHasInitialized() {
        return this.hasInitialized;
    }

    public C0SKX getKeyframeEditor() {
        return this.keyframeEditor;
    }

    public LiveData<Object> getKeyframeUpdateEvent() {
        return this.mMutableKeyframeUpdateEvent;
    }

    @Override // X.C0SHZ
    public LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @Override // X.C0SHZ
    public InterfaceC723030SHq getPlayer() {
        return this.player;
    }

    @Override // X.C0SHZ
    public InterfaceC722940SHh getUndoRedoManager() {
        return this.undoRedoManager;
    }

    @Override // X.C1566770qlU
    public void onPause() {
        getPlayer().pause();
    }

    @Override // X.C0SHZ
    public INLEMediaSession getNleSession() {
        INLEMediaSession iNLEMediaSession = this.nleSession;
        if (iNLEMediaSession != null) {
            return iNLEMediaSession;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nleSession");
        return null;
    }

    @Override // X.C0SHZ
    public NLETrack getSelectedTrack() {
        return (NLETrack) C722920SHf.LJIILIIL(this, "selected_nle_track");
    }

    @Override // X.C0SHZ
    public NLETrackSlot getSelectedTrackSlot() {
        return (NLETrackSlot) C722920SHf.LJIILIIL(this, "selected_nle_track_slot");
    }

    @Override // X.C1566770qlU
    public void onDestroy() {
        getPlayer().destroy();
        setHasInitialized(false);
    }

    public final boolean isCoverMode() {
        NLEVideoFrameModel nLEVideoFrameModelLJJJJLL = C722920SHf.LJIIJ(this).LJJJJLL();
        if (nLEVideoFrameModelLJJJJLL != null) {
            return nLEVideoFrameModelLJJJJLL.getEnable();
        }
        return false;
    }

    @Override // X.C0SHZ
    public NLETrack getMainTrack() {
        if (getEditor().LJJIIJZLJL().LJJJLL() == null) {
            NLETrack nLETrack = new NLETrack();
            nLETrack.LJLIL(true);
            return nLETrack;
        }
        NLETrack nLETrackLJJJLL = getEditor().LJJIIJZLJL().LJJJLL();
        Intrinsics.checkNotNull(nLETrackLJJJLL);
        return nLETrackLJJJLL;
    }

    public final void registerEvent() {
        LifecycleOwner lifecycleOwner = getLifecycleOwner();
        if (lifecycleOwner == null) {
            lifecycleOwner = getActivity();
        }
        C722920SHf.LIZIZ(this, "track_slot_move_event").observe(lifecycleOwner, new AObjectS155S0100000_17(this, 213));
        C722920SHf.LIZIZ(this, "track_slot_clip_event").observe(lifecycleOwner, new AObjectS155S0100000_17(this, 214));
        C722920SHf.LIZIZ(this, "selected_track_slot_event").observe(lifecycleOwner, new AObjectS155S0100000_17(this, 215));
        C722920SHf.LIZIZ(this, "ori_audio_mute_event").observe(lifecycleOwner, new AObjectS155S0100000_17(this, 216));
    }

    public void setHasInitialized(boolean z) {
        this.hasInitialized = z;
    }

    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }

    public void setDraftManager(C0SLJ c0slj) {
        Intrinsics.checkNotNullParameter(c0slj, "<set-?>");
        this.draftManager = c0slj;
    }

    public void setEditor(InterfaceC723080SHv interfaceC723080SHv) {
        Intrinsics.checkNotNullParameter(interfaceC723080SHv, "<set-?>");
        this.editor = interfaceC723080SHv;
    }

    public void setEnvVariables(InterfaceC722930SHg interfaceC722930SHg) {
        Intrinsics.checkNotNullParameter(interfaceC722930SHg, "<set-?>");
        this.envVariables = interfaceC722930SHg;
    }

    public void setExporter(InterfaceC723800SKp interfaceC723800SKp) {
        Intrinsics.checkNotNullParameter(interfaceC723800SKp, "<set-?>");
        this.exporter = interfaceC723800SKp;
    }

    public void setKeyframeEditor(C0SKX c0skx) {
        Intrinsics.checkNotNullParameter(c0skx, "<set-?>");
        this.keyframeEditor = c0skx;
    }

    public void setNleSession(INLEMediaSession iNLEMediaSession) {
        Intrinsics.checkNotNullParameter(iNLEMediaSession, "<set-?>");
        this.nleSession = iNLEMediaSession;
    }

    public void setPlayer(InterfaceC723030SHq interfaceC723030SHq) {
        Intrinsics.checkNotNullParameter(interfaceC723030SHq, "<set-?>");
        this.player = interfaceC723030SHq;
    }

    public void setUndoRedoManager(InterfaceC722940SHh interfaceC722940SHh) {
        Intrinsics.checkNotNullParameter(interfaceC722940SHh, "<set-?>");
        this.undoRedoManager = interfaceC722940SHh;
    }

    public C0SLM getKeyframeInfo(int i) {
        getKeyframeEditor().LJJIJIIJI();
        return null;
    }

    public void initByOutsideSession(INLEMediaSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (!getHasInitialized()) {
            setNleSession(session);
            getDraftManager().LIZ();
            getPlayer().LIZJ(getNleSession().LJIIIIZZ(), true);
            registerEvent();
            setHasInitialized(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEEditorContext(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.envVariables = new InterfaceC722930SHg() { // from class: X.0LWA
            public final Map<String, MutableLiveData<Object>> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC722930SHg
            public final <T> MutableLiveData<T> LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!this.LIZ.containsKey(key)) {
                    this.LIZ.put(key, new MutableLiveData<>());
                }
                Object obj = ((LinkedHashMap) this.LIZ).get(key);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.ss.ugc.android.editor.core.env.LiveDataEnvVariables.asLiveData>");
                return (MutableLiveData) obj;
            }

            @Override // X.InterfaceC722930SHg
            public final <T> T get(String key, T t2) {
                T value;
                Intrinsics.checkNotNullParameter(key, "key");
                if (this.LIZ.containsKey(key)) {
                    try {
                        MutableLiveData mutableLiveData = (MutableLiveData) ((LinkedHashMap) this.LIZ).get(key);
                        if (mutableLiveData != null) {
                            value = mutableLiveData.getValue();
                        } else {
                            value = null;
                        }
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of com.ss.ugc.android.editor.core.env.LiveDataEnvVariables.get");
                        C721270SAw.LIZIZ("LiveDataEnvProperties", "getProperty::key=" + key + ", value = " + value);
                        return value;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.env.liv614", "g", "java/lang/Exception", ProfileManager.VERSION);
                        C721270SAw.LIZLLL("LiveDataEnvProperties", "get::key=" + key + ", error cause = " + e.getMessage());
                    }
                }
                return t2;
            }

            @Override // X.InterfaceC722930SHg
            public final void LIZIZ(Object obj, String key, boolean z) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!this.LIZ.containsKey(key)) {
                    MutableLiveData<Object> mutableLiveData = new MutableLiveData<>();
                    this.LIZ.put(key, mutableLiveData);
                    if (z) {
                        mutableLiveData.postValue(obj);
                    } else {
                        mutableLiveData.setValue(obj);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setProperty::set->key=");
                    sb.append(key);
                    sb.append(", value = ");
                    sb.append(obj);
                    C721270SAw.LIZIZ("LiveDataEnvProperties", StringBuilderCache.release(sb));
                    return;
                }
                LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZ).get(key);
                if (z) {
                    if (liveData != null) {
                        liveData.postValue(obj);
                    }
                } else if (liveData != null) {
                    liveData.setValue(obj);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setProperty::update->key=");
                sb2.append(key);
                sb2.append(", value = ");
                sb2.append(obj);
                C721270SAw.LIZIZ("LiveDataEnvProperties", StringBuilderCache.release(sb2));
            }
        };
        this.player = new C724330SMq(this);
        this.editor = new DefaultEditor(this);
        this.exporter = new InterfaceC723800SKp(this) { // from class: X.0SKr
            {
                Intrinsics.checkNotNullParameter(this, "editorContext");
                new InterfaceC723800SKp(new C723760SKl(this)) { // from class: X.0SKq
                    {
                        Intrinsics.checkNotNullParameter(realHandler, "realHandler");
                    }
                };
            }
        };
        this.undoRedoManager = new UndoRedoManager(this);
        this.draftManager = new DraftManager(this);
        this.keyframeEditor = new KeyframeEditor(this);
        this.mMutableKeyframeUpdateEvent = new MutableLiveData<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("NLEEditorJni");
    }

    @Override // X.C0SHZ
    public void getSelectedSlotTimeRange(long[] range, Integer num) {
        NLETrackSlot selectedTrackSlot;
        long jLIZLLL;
        int iLJJLIIIJLJLI;
        long jLIZLLL2;
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        Intrinsics.checkNotNullParameter(range, "range");
        NLETrack selectedTrack = getSelectedTrack();
        if (selectedTrack != null && (selectedTrackSlot = getSelectedTrackSlot()) != null) {
            long jLJIIJJI = selectedTrackSlot.LJIIJJI();
            if (selectedTrack.LJJLIIIJ()) {
                jLIZLLL = selectedTrackSlot.LIZIZ();
            } else {
                jLIZLLL = selectedTrackSlot.LIZLLL();
            }
            if (selectedTrack.LJJLIIIJ()) {
                if (num != null) {
                    iLJJLIIIJLJLI = num.intValue();
                } else {
                    iLJJLIIIJLJLI = selectedTrack.LJJLIIIJLJLI(selectedTrackSlot);
                }
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = selectedTrack.LJJLIIJ();
                long jLIZLLL3 = 0;
                if (iLJJLIIIJLJLI > 0 && iLJJLIIIJLJLI < arrayListLJJLIIJ.size() && (nLESegmentTransitionLJJJLL = arrayListLJJLIIJ.get(iLJJLIIIJLJLI - 1).LJJJLL()) != null && nLESegmentTransitionLJJJLL.LIZJ()) {
                    jLIZLLL2 = nLESegmentTransitionLJJJLL.LIZLLL();
                } else {
                    jLIZLLL2 = 0;
                }
                NLESegmentTransition nLESegmentTransitionLJJJLL2 = selectedTrackSlot.LJJJLL();
                if (nLESegmentTransitionLJJJLL2 != null && nLESegmentTransitionLJJJLL2.LIZJ()) {
                    jLIZLLL3 = nLESegmentTransitionLJJJLL2.LIZLLL();
                }
                long j = 2;
                jLJIIJJI += jLIZLLL2 / j;
                jLIZLLL -= jLIZLLL3 / j;
            }
            range[0] = jLJIIJJI;
            range[1] = jLIZLLL;
        }
    }

    public void init(String workSpace, SurfaceView surfaceView, Map<String, Boolean> switchParam) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(switchParam, "switchParam");
        if (!getHasInitialized()) {
            NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
            NLEMediaABConfig nLEMediaABConfigLJFF = nLEMediaConfig.LJFF();
            Boolean bool = switchParam.get("ve_hot_update");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            nLEMediaABConfigLJFF.LIZ(zBooleanValue);
            nLEMediaConfig.LJFF().LIZIZ();
            nLEMediaConfig.LJIIZILJ(workSpace);
            nLEMediaConfig.LJFF().LJ();
            setNleSession(C756850Tfk.LIZ(nLEMediaConfig, surfaceView, C722920SHf.LJIIIZ(this)));
            getNleSession().LJFF().LJIIL(false);
            getDraftManager().LIZ();
            getPlayer().LIZJ(getNleSession().LJIIIIZZ(), false);
            registerEvent();
            setHasInitialized(true);
        }
    }

    public final void updateSelectedTrackSlot(NLETrack nLETrack, NLETrackSlot nLETrackSlot, boolean z, int i) {
        Float fValueOf;
        Float fValueOf2;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        float absSpeed;
        NLESegment nLESegmentLJJLIIIJILLIZJL2;
        if (!Intrinsics.areEqual(nLETrack, getSelectedTrack())) {
            C722920SHf.LJIJI(this, "track_select_change_event", new C0SLH(z, nLETrack));
        }
        C722920SHf.LJIJI(this, "selected_nle_track_slot", nLETrackSlot);
        C722920SHf.LJIJI(this, "selected_nle_track", nLETrack);
        if (nLETrackSlot != null && (nLESegmentLJJLIIIJILLIZJL2 = nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
            fValueOf = Float.valueOf(C721520SBv.LJIIJ(nLESegmentLJJLIIIJILLIZJL2));
        } else {
            fValueOf = null;
        }
        C722920SHf.LJIJI(this, "volume_changed_event", new C03AC(fValueOf));
        if (nLETrackSlot != null && (nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
            if (nLESegmentVideoDynamicCast != null) {
                absSpeed = nLESegmentVideoDynamicCast.getAbsSpeed();
            } else {
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
                if (nLESegmentAudioDynamicCast != null) {
                    absSpeed = nLESegmentAudioDynamicCast.getAbsSpeed();
                } else {
                    absSpeed = 1.0f;
                }
            }
            fValueOf2 = Float.valueOf(absSpeed);
        } else {
            fValueOf2 = null;
        }
        C722920SHf.LJIJI(this, "speed_changed_event", new C408490FtE(fValueOf2));
        C722920SHf.LJIJI(this, "slot_select_change_event", new C0SNK(nLETrackSlot, i, null, 10));
    }
}
