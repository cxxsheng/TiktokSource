package com.ss.ugc.android.editor.bottom;

import X.C0SIX;
import X.C0SL6;
import X.C0SNF;
import X.C0SNI;
import X.C0SO0;
import X.C0SO6;
import X.C513730Jya;
import X.C721270SAw;
import X.C721520SBv;
import X.C722920SHf;
import X.C723220SIj;
import X.C724460SNd;
import X.C724470SNe;
import X.C724480SNf;
import X.C724500SNh;
import X.C724520SNj;
import X.C724530SNk;
import X.C724600SNr;
import X.C724930SOy;
import X.InterfaceC724620SNt;
import X.InterfaceC724630SNu;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.functions.ShowPanelFragmentEvent;
import com.ss.ugc.android.editor.base.viewmodel.adapter.StickerUIViewModel;
import com.ss.ugc.android.editor.bottom.event.BackClickEvent;
import com.ss.ugc.android.editor.bottom.event.CanvasModeEvent;
import com.ss.ugc.android.editor.bottom.event.CheckRootStateEvent;
import com.ss.ugc.android.editor.bottom.event.EditModeEvent;
import com.ss.ugc.android.editor.bottom.event.FuncItemClickEvent;
import com.ss.ugc.android.editor.bottom.event.HideChildrenEvent;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DefaultBottomPanel implements C0SNI, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final int b;
    public final LifecycleOwner c;
    public final Function1<? super C0SIX, Unit> d;
    public InterfaceC724630SNu e;
    public final C724530SNk f;
    public C724460SNd g;
    public C724470SNe h;
    public C724480SNf i;
    public boolean j;
    public String k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C0SIX f14137m;
    public final C0SO0 n;
    public final C724520SNj o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final NLEEditorContext LJ() {
        return (NLEEditorContext) this.l.getValue();
    }

    @Override // X.C0SNI
    public final C724460SNd LIZ() {
        if (this.j) {
            C724460SNd c724460SNd = this.g;
            Intrinsics.checkNotNull(c724460SNd);
            return c724460SNd;
        }
        throw new IllegalStateException("You haven not init BottomPanel yet.");
    }

    @Override // X.C0SNI
    public final C724470SNe LIZLLL() {
        if (this.j) {
            C724470SNe c724470SNe = this.h;
            Intrinsics.checkNotNull(c724470SNe);
            return c724470SNe;
        }
        throw new IllegalStateException("You haven not init BottomPanel yet.");
    }

    public final void LJI() {
        if (this.j) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.a.getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            if (this.f.isAdded() && this.f.isHidden()) {
                fragmentTransactionBeginTransaction.show(this.f);
            } else {
                fragmentTransactionBeginTransaction.add(this.b, this.f);
            }
            fragmentTransactionBeginTransaction.commit();
            return;
        }
        throw new IllegalStateException("You haven not init BottomPanel yet.");
    }

    @Override // X.C0SNI
    public final void LIZJ(C0SNF c0snf) {
        this.e = c0snf;
    }

    @Override // X.C0SNI
    public final void setVisible(boolean z) {
        int i;
        View viewFindViewById = this.a.findViewById(this.b);
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        viewFindViewById.setVisibility(i);
    }

    public final void LJFF(C723220SIj c723220SIj) {
        if (!this.j) {
            InterfaceC724620SNt interfaceC724620SNt = c723220SIj.LIZ;
            if (interfaceC724620SNt != null) {
                InterfaceC724620SNt interfaceC724620SNt2 = C724600SNr.LIZ;
                C724600SNr.LIZ = interfaceC724620SNt;
                C724600SNr.LIZIZ = interfaceC724620SNt.LIZJ();
            }
            if (c723220SIj.LIZIZ) {
                this.f.n = true;
            }
            C724480SNf c724480SNf = new C724480SNf(C724600SNr.LIZIZ);
            this.i = c724480SNf;
            Intrinsics.checkNotNull(c724480SNf);
            this.g = new C724460SNd(c724480SNf, this.n, this.o);
            C724480SNf c724480SNf2 = this.i;
            Intrinsics.checkNotNull(c724480SNf2);
            this.h = new C724470SNe(c724480SNf2, this.n, this.f, new ALambdaS901S0100000_17(this, 974), new ALambdaS848S0100000_17(this, 1353));
            this.d.invoke(this.f14137m);
            LifecycleOwner lifecycleOwner = this.c;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            ((FuncItemClickEvent) C724930SOy.LIZIZ(this.a).get(FuncItemClickEvent.class)).getClickedLeafItem().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 965)));
            ((FuncItemClickEvent) C724930SOy.LIZIZ(this.a).get(FuncItemClickEvent.class)).getClickedItem().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 966)));
            ((HideChildrenEvent) C724930SOy.LIZIZ(this.a).get(HideChildrenEvent.class)).getHideChildrenEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 967)));
            ((EditModeEvent) C724930SOy.LIZIZ(this.a).get(EditModeEvent.class)).getEditModeChangeEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 968)));
            ((CanvasModeEvent) C724930SOy.LIZIZ(this.a).get(CanvasModeEvent.class)).getCanvasModeChangeEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 969)));
            ((CheckRootStateEvent) C724930SOy.LIZIZ(this.a).get(CheckRootStateEvent.class)).getCheckStateEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 970)));
            ((BackClickEvent) C724930SOy.LIZIZ(this.a).get(BackClickEvent.class)).getBackClickedEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 971)));
            C0SL6 c0sl6 = StickerUIViewModel.Companion;
            FragmentActivity fragmentActivity = this.a;
            c0sl6.getClass();
            C0SL6.LIZ(fragmentActivity).getShowTextPanelEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 972)));
            C0SL6.LIZ(this.a).getTextTemplatePanelTab().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 973)));
            C0SL6.LIZ(this.a).getShowStickerAnimPanelEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 963)));
            ((ShowPanelFragmentEvent) C724930SOy.LIZIZ(this.a).get(ShowPanelFragmentEvent.class)).getShowPanelFragmentEvent().observe(lifecycleOwner, new C513730Jya(new ALambdaS901S0100000_17(this, 964)));
            this.j = true;
            return;
        }
        throw new IllegalStateException("Duplicate initialization.");
    }

    @Override // X.C0SNI
    public final void LIZIZ(NLETrack nLETrack, NLETrackSlot nLETrackSlot) {
        boolean zBooleanValue;
        InterfaceC724620SNt interfaceC724620SNt;
        C724500SNh c724500SNhLIZ;
        InterfaceC724620SNt interfaceC724620SNt2;
        C724500SNh c724500SNhLIZ2;
        InterfaceC724620SNt interfaceC724620SNt3;
        C724500SNh c724500SNhLIZ3;
        InterfaceC724620SNt interfaceC724620SNt4;
        C724500SNh c724500SNhLIZ4;
        InterfaceC724620SNt interfaceC724620SNt5;
        C724500SNh c724500SNhLIZ5;
        NLEResourceNode resource;
        boolean rewind;
        NLEResType type;
        InterfaceC724620SNt interfaceC724620SNt6;
        C724500SNh c724500SNhLIZ6;
        Boolean bool = (Boolean) C722920SHf.LJIILIIL(LJ(), "is_canvas_edit_mode");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (nLETrackSlot != null) {
            Object objLJIIIIZZ = null;
            if (C721520SBv.LJIJJ(nLETrack)) {
                if (C721520SBv.LJIILJJIL(nLETrackSlot)) {
                    C721270SAw.LIZ("onSegmentSelect 选中特效轨");
                    C722920SHf.LJIJI(LJ(), "is_pre_selected_track_effect", Boolean.TRUE);
                    C724470SNe c724470SNeLIZLLL = LIZLLL();
                    if (!Intrinsics.areEqual(c724470SNeLIZLLL.LIZIZ.l, "type_video_effect_select") && (interfaceC724620SNt6 = C724600SNr.LIZ) != null && (c724500SNhLIZ6 = interfaceC724620SNt6.LIZ("type_video_effect_select")) != null) {
                        c724470SNeLIZLLL.LIZIZ.uV(c724500SNhLIZ6, true);
                        return;
                    }
                    return;
                }
                C721270SAw.LIZ("onSegmentSelect 选中视频轨");
                C722920SHf.LJIJI(LJ(), "is_video_track_selected", Boolean.TRUE);
                NLEEditorContext nLEEditorContextLJ = LJ();
                Intrinsics.checkNotNull(nLETrack);
                C722920SHf.LJIJI(nLEEditorContextLJ, "is_pre_selected_track_pip", Boolean.valueOf(!nLETrack.LJJLIIIJ()));
                if (zBooleanValue) {
                    return;
                }
                if (nLETrack.LJJLIIIJ()) {
                    LIZ().LIZ("type_cut_blendmode");
                } else {
                    LIZ().LIZJ("type_cut_blendmode");
                }
                NLETrackSlot selectedTrackSlot = LJ().getSelectedTrackSlot();
                if (selectedTrackSlot != null) {
                    rewind = selectedTrackSlot.getRewind();
                } else {
                    rewind = false;
                }
                if (!rewind) {
                    LIZ().LIZJ("type_cut_volume");
                } else {
                    LIZ().LIZ("type_cut_volume");
                }
                NLESegment nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL != null && (type = nLESegmentLJJLIIIJILLIZJL.getType()) != null) {
                    objLJIIIIZZ = type.name();
                }
                if (Intrinsics.areEqual(objLJIIIIZZ, "VIDEO")) {
                    LIZ().LIZJ("type_cut_freeze");
                    LIZ().LIZJ("type_cut_volume");
                    LIZ().LIZJ("type_cut_change_voice");
                } else {
                    LIZ().LIZ("type_cut_freeze");
                    LIZ().LIZ("type_cut_volume");
                    LIZ().LIZ("type_cut_change_voice");
                }
                C724470SNe c724470SNeLIZLLL2 = LIZLLL();
                boolean zLJJLIIIJ = nLETrack.LJJLIIIJ();
                C724500SNh c724500SNhLIZ7 = c724470SNeLIZLLL2.LIZ.LIZ("cut");
                if (c724500SNhLIZ7 == null) {
                    return;
                }
                c724470SNeLIZLLL2.LIZIZ.uV(c724500SNhLIZ7, false);
                if (Intrinsics.areEqual(c724470SNeLIZLLL2.LIZIZ.l, "cut") || !zLJJLIIIJ) {
                    return;
                }
                ((EditModeEvent) C724930SOy.LIZ(c724470SNeLIZLLL2.LIZIZ).get(EditModeEvent.class)).setChangeEditMode(true);
                return;
            }
            if (C721520SBv.LJIIJJI(nLETrack)) {
                C722920SHf.LJIJI(LJ(), "is_audio_track_selected", Boolean.TRUE);
                C721270SAw.LIZ("onSegmentSelect 选中音频轨");
                LIZLLL().LIZIZ();
                HashMap<String, Object> map = C0SO6.LIZ;
                if (!((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_RECORDING_CHANGE_VOICE, Boolean.FALSE)).booleanValue()) {
                    return;
                }
                NLESegment nLESegmentLJJLIIIJILLIZJL2 = nLETrackSlot.LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL2 != null && (resource = nLESegmentLJJLIIIJILLIZJL2.getResource()) != null) {
                    objLJIIIIZZ = resource.LJIIIIZZ();
                }
                if (objLJIIIIZZ == NLEResType.RECORD) {
                    LIZ().LIZJ("type_recording_change_voice");
                    return;
                } else {
                    LIZ().LIZ("type_recording_change_voice");
                    return;
                }
            }
            if (nLETrack == null) {
                return;
            }
            NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
            NLETrackType nLETrackType = NLETrackType.STICKER;
            if (nLETrackTypeLJJLJ != nLETrackType && nLETrack.LJJJZ() != nLETrackType) {
                NLETrackType nLETrackTypeLJJLJ2 = nLETrack.LJJLJ();
                NLETrackType nLETrackType2 = NLETrackType.FILTER;
                if (nLETrackTypeLJJLJ2 != nLETrackType2 && nLETrack.LJJJZ() != nLETrackType2) {
                    return;
                }
                if (nLETrackSlot.LJJJLZIJ().get(0).LJJJJ().LIZJ().LJIIIIZZ() == NLEResType.ADJUST) {
                    C722920SHf.LJIJI(LJ(), "is_pre_selected_track_adjust", Boolean.TRUE);
                    C721270SAw.LIZ("onSegmentSelect 选中调节轨");
                    C724470SNe c724470SNeLIZLLL3 = LIZLLL();
                    if (Intrinsics.areEqual(c724470SNeLIZLLL3.LIZIZ.l, "type_adjust_select") || (interfaceC724620SNt5 = C724600SNr.LIZ) == null || (c724500SNhLIZ5 = interfaceC724620SNt5.LIZ("type_adjust_select")) == null) {
                        return;
                    }
                    c724470SNeLIZLLL3.LIZIZ.uV(c724500SNhLIZ5, true);
                    return;
                }
                C722920SHf.LJIJI(LJ(), "is_pre_selected_track_filter", Boolean.TRUE);
                C721270SAw.LIZ("onSegmentSelect 选中滤镜轨");
                C724470SNe c724470SNeLIZLLL4 = LIZLLL();
                if (Intrinsics.areEqual(c724470SNeLIZLLL4.LIZIZ.l, "type_filter_select") || (interfaceC724620SNt4 = C724600SNr.LIZ) == null || (c724500SNhLIZ4 = interfaceC724620SNt4.LIZ("type_filter_select")) == null) {
                    return;
                }
                c724470SNeLIZLLL4.LIZIZ.uV(c724500SNhLIZ4, true);
                return;
            }
            NLEEditorContext nLEEditorContextLJ2 = LJ();
            Boolean bool2 = Boolean.TRUE;
            C722920SHf.LJIJI(nLEEditorContextLJ2, "is_sticker_track_selected", bool2);
            if (NLESegmentTextSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
                C721270SAw.LIZ("onSegmentSelect 选中Text轨道");
                C722920SHf.LJIJI(LJ(), "is_pre_selected_track_text", bool2);
                C724470SNe c724470SNeLIZLLL5 = LIZLLL();
                if (Intrinsics.areEqual(c724470SNeLIZLLL5.LIZIZ.l, "text_sticker_selected") || (interfaceC724620SNt3 = C724600SNr.LIZ) == null || (c724500SNhLIZ3 = interfaceC724620SNt3.LIZ("text_sticker_selected")) == null) {
                    return;
                }
                c724470SNeLIZLLL5.LIZIZ.uV(c724500SNhLIZ3, true);
                return;
            }
            if (NLESegmentInfoSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
                C721270SAw.LIZ("onSegmentSelect 选中贴纸轨道");
                C722920SHf.LJIJI(LJ(), "is_pre_selected_track_sticker", bool2);
                C724470SNe c724470SNeLIZLLL6 = LIZLLL();
                if (Intrinsics.areEqual(c724470SNeLIZLLL6.LIZIZ.l, "sticker_selected") || (interfaceC724620SNt2 = C724600SNr.LIZ) == null || (c724500SNhLIZ2 = interfaceC724620SNt2.LIZ("sticker_selected")) == null) {
                    return;
                }
                c724470SNeLIZLLL6.LIZIZ.uV(c724500SNhLIZ2, true);
                return;
            }
            if (NLESegmentTextTemplate.LIZJ(nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
                return;
            }
            C721270SAw.LIZ("onSegmentSelect 选中文字模板轨道");
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_text_template", bool2);
            C724470SNe c724470SNeLIZLLL7 = LIZLLL();
            if (Intrinsics.areEqual(c724470SNeLIZLLL7.LIZIZ.l, "text_template_selected") || (interfaceC724620SNt = C724600SNr.LIZ) == null || (c724500SNhLIZ = interfaceC724620SNt.LIZ("text_template_selected")) == null) {
                return;
            }
            c724470SNeLIZLLL7.LIZIZ.uV(c724500SNhLIZ, true);
            return;
        }
        NLEEditorContext nLEEditorContextLJ3 = LJ();
        Boolean bool3 = Boolean.FALSE;
        C722920SHf.LJIJI(nLEEditorContextLJ3, "is_video_track_selected", bool3);
        C722920SHf.LJIJI(LJ(), "is_audio_track_selected", bool3);
        C722920SHf.LJIJI(LJ(), "is_sticker_track_selected", bool3);
        C721270SAw.LIZ("取消选中轨道....");
        if (((Boolean) C722920SHf.LJIIL(LJ(), "is_pre_selected_track_effect", bool3)).booleanValue()) {
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_effect", bool3);
            LIZLLL().LIZJ("video_effect");
            return;
        }
        if (((Boolean) C722920SHf.LJIIL(LJ(), "is_pre_selected_track_adjust", bool3)).booleanValue()) {
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_adjust", bool3);
            LIZLLL().LIZJ("global_adjust");
            return;
        }
        if (((Boolean) C722920SHf.LJIIL(LJ(), "is_pre_selected_track_filter", bool3)).booleanValue()) {
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_filter", bool3);
            LIZLLL().LIZJ("filter_state");
            return;
        }
        if (((Boolean) C722920SHf.LJIIL(LJ(), "is_pre_selected_track_text", bool3)).booleanValue()) {
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_text", bool3);
            LIZLLL().LIZJ("text_sticker");
            return;
        }
        if (((Boolean) C722920SHf.LJIIL(LJ(), "is_pre_selected_track_pip", bool3)).booleanValue()) {
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_pip", bool3);
            LIZLLL().LIZJ("pip");
        } else if (((Boolean) C722920SHf.LJIIL(LJ(), "is_pre_selected_track_sticker", bool3)).booleanValue()) {
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_sticker", bool3);
            LIZLLL().LIZJ("sticker");
        } else if (((Boolean) C722920SHf.LJIIL(LJ(), "is_pre_selected_track_text_template", bool3)).booleanValue()) {
            C722920SHf.LJIJI(LJ(), "is_pre_selected_track_text_template", bool3);
            LIZLLL().LIZJ("text_sticker");
        } else {
            LIZLLL().LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0SO0] */
    public DefaultBottomPanel(FragmentActivity hostActivity, LifecycleOwner lifecycleOwner, Function1 dispatchRegister) {
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(dispatchRegister, "dispatchRegister");
        this.a = hostActivity;
        this.b = R.id.gp2;
        this.c = lifecycleOwner;
        this.d = dispatchRegister;
        this.f = new C724530SNk();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1354));
        this.f14137m = new C0SIX();
        this.n = new Object() { // from class: X.0SO0
        };
        this.o = new C724520SNj(this);
    }
}
