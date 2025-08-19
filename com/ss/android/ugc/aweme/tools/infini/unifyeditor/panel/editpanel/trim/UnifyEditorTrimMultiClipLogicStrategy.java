package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.C0SM6;
import X.C1EKF;
import X.C1EKL;
import X.C1G59;
import X.C2268221DjV;
import X.C2402151Iu2;
import X.C513170Jxg;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C715450RvA;
import X.C724850SOq;
import X.C764350Trq;
import X.C767990Txi;
import X.C769070TzS;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC768890TzA;
import X.RunnableC768870Tz8;
import Y.AObjectS288S0100000_18;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS23S0000100_18;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.ALambdaS69S0201000_18;
import kotlin.jvm.internal.ALambdaS7S0002000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorTrimMultiClipLogicStrategy implements IUnifyEditorTrimLogicStrategy, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final ObjectContainer a;
    public final FragmentActivity b;
    public final LifecycleOwner c;
    public final MutableStateContainer<C1EKF> d;
    public final boolean e;
    public NLEEditor f;
    public NLETrackSlot g;
    public boolean h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13586m;
    public final C680150QfK n;
    public String o;
    public Function1<? super Integer, Unit> p;
    public final UnifyEditorTrimMultiClipLogicStrategy$onNLEChangeListener$1 q;
    public final RunnableC768870Tz8 r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13587t;
    public final AObjectS288S0100000_18 u;
    public final AObjectS288S0100000_18 v;
    public final UnifyEditorTrimMultiClipLogicStrategy$playerInfoListener$1 w;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIJ(C764350Trq functionSwitch) {
        Intrinsics.checkNotNullParameter(functionSwitch, "functionSwitch");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final MutableStateContainer<C1EKF> LJIIL() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZJ() {
        NLEEditor nLEEditor = this.f;
        if (nLEEditor != null) {
            nLEEditor.removeConsumer(this.q);
        }
    }

    public final CreationData LJIJJ() {
        return (CreationData) this.j.getValue(this, x[1]);
    }

    public final InfiniWindowsPreviewApi LJIJJLI() {
        return (InfiniWindowsPreviewApi) this.i.getValue(this, x[0]);
    }

    public final UnifyEditorApi LJIL() {
        return (UnifyEditorApi) this.l.getValue(this, x[3]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIIIZZ() {
        LJIILIIL();
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, AFLambdaS375S0000000_18.get$arr$(299));
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS902S0100000_18(this, 858));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILL() {
        LIZIZ();
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, AFLambdaS375S0000000_18.get$arr$(298));
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS902S0100000_18(this, 857));
    }

    public final boolean LJIIZILJ() {
        return Intrinsics.areEqual(this.d.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$canShowBack$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZ;
            }
        }).getValue(), "edit_clip");
    }

    public final boolean LJIJ() {
        return Intrinsics.areEqual(this.d.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$canShowEditTip$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZ;
            }
        }).getValue(), "edit_choose");
    }

    public final boolean LJIJI() {
        return !Intrinsics.areEqual(this.d.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$canShowTime$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZ;
            }
        }).getValue(), "edit_clip_duration");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorTrimMultiClipLogicStrategy.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorTrimMultiClipLogicStrategy.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorTrimMultiClipLogicStrategy.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyEditorTrimMultiClipLogicStrategy.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyEditorTrimMultiClipLogicStrategy.class, "adjustRangeApi", "getAdjustRangeApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/panel/UnifyAdjustRangeApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyEditorTrimMultiClipLogicStrategy.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl6);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZIZ() {
        long jFc1 = LJIJJLI().fc1();
        LJIJJLI().J0(0L, -1L);
        LJIJJLI().tt0(jFc1, "trim unlock pack", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        if (this.g == null) {
            return;
        }
        C769070TzS c769070TzS = C769070TzS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unLockCurPlayPack: index ");
        sb.append(this.d.getState().LJIIJJI);
        C1G59.LIZJ(c769070TzS, StringBuilderCache.release(sb));
        this.g = null;
        this.h = false;
        LJIJJLI().HT0(LJIJJLI().r5(), this.w);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJ() {
        InfiniEnterAlbumAction.BuzScene buzScene;
        if (this.e) {
            return;
        }
        LJIL().SN0(null, UnifyEditorApi.PausePreviewReason.ADD_MEDIA);
        LJIJJLI().mj(C2402151Iu2.LIZIZ);
        String strLJ = C2268221DjV.LIZ().LJJLJLI().LJ(this.b, LJIJJ().getEditReportModel().getShootWay());
        FragmentActivity fragmentActivity = this.b;
        CreationData creationDataLJIJJ = LJIJJ();
        Pair pair = new Pair(0, 100);
        Pair pair2 = new Pair(-1, -1);
        Pair pair3 = new Pair(-1, -1);
        if (CreationReviewerExtKt.Z(LJIJJ()) && CreationReviewerExtKt.LLLLLLZ(LJIJJ())) {
            buzScene = InfiniEnterAlbumAction.BuzScene.Photos;
        } else {
            buzScene = InfiniEnterAlbumAction.BuzScene.NoLimit;
        }
        new InfiniEnterAlbumAction(fragmentActivity, null, null, creationDataLJIJJ, pair, pair2, pair3, 10101, buzScene, "edit_clip_page", strLJ, null, IMPicInlineSdkPayload.DEFAULT).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIIZ() {
        long jLJIIJJI;
        InterfaceC732090Sgu interfaceC732090SguLLII = LJIJJLI().r5().getEditor().LJIIJ().LLII(C724850SOq.LIZ(LJIJJLI().fc1()));
        if (LJIJJLI().isPlaying()) {
            UnifyEditorMobHelper.LJIIJ(LJIJJ(), interfaceC732090SguLLII.getResourceInfo().getSecond().intValue(), interfaceC732090SguLLII.getPlayDuration(), false, "general", "button");
            LJIL().SN0(null, UnifyEditorApi.PausePreviewReason.PAUSE_CLICK);
            return;
        }
        UnifyEditorMobHelper.LJIIJ(LJIJJ(), interfaceC732090SguLLII.getResourceInfo().getSecond().intValue(), interfaceC732090SguLLII.getPlayDuration(), true, "general", "button");
        if (this.g != null) {
            long jFc1 = LJIJJLI().fc1();
            NLETrackSlot nLETrackSlot = this.g;
            Intrinsics.checkNotNull(nLETrackSlot);
            long j = 1000;
            if (jFc1 >= nLETrackSlot.LIZIZ() - j) {
                NLETrackSlot nLETrackSlot2 = this.g;
                if (nLETrackSlot2 != null) {
                    jLJIIJJI = nLETrackSlot2.LJIIJJI();
                } else {
                    jLJIIJJI = 0;
                }
                LJIJJLI().tt0(jLJIIJJI + j, "trim play click reset play time", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                this.h = false;
                LJIL().HH0(null, "");
                return;
            }
        }
        LJIL().HH0(null, "");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILIIL() {
        int iIntValue;
        long jLIZIZ;
        C769070TzS c769070TzS = C769070TzS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lockCurPlayPack: index ");
        sb.append(this.d.getState().LJIIJJI);
        C1G59.LIZJ(c769070TzS, StringBuilderCache.release(sb));
        if (this.g != null) {
            LIZIZ();
        }
        LJIL().SN0(Boolean.TRUE, UnifyEditorApi.PausePreviewReason.TRIMMING);
        List<NLETrackSlot> list = this.d.getState().LJIIL;
        Integer num = this.d.getState().LJIIJJI;
        boolean z = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
        this.g = nLETrackSlot;
        if (nLETrackSlot != null) {
            long jFc1 = LJIJJLI().fc1();
            LJIJJLI().J0(nLETrackSlot.LJIIJJI(), nLETrackSlot.LIZIZ() - 1000);
            LJIJJLI().tt0(jFc1, "trim lock pack", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        }
        long jFc12 = LJIJJLI().fc1() + 1000;
        NLETrackSlot nLETrackSlot2 = this.g;
        if (nLETrackSlot2 != null) {
            jLIZIZ = nLETrackSlot2.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        if (jFc12 >= jLIZIZ) {
            z = true;
        }
        this.h = z;
        LJIJJLI().X4(LJIJJLI().r5(), this.w);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIILJJIL() {
        PackEditorRuntime editor;
        NLEEditor nLEEditor;
        NLEModel nLEModelLJIIIZ;
        NLETrack nLETrackLJJJLL;
        LJIJJLI().Ec().observe(this.c, new C513170Jxg(new ALambdaS902S0100000_18(this, 846)));
        LJIJJLI().uX().observe(this.c, new C513170Jxg(new ALambdaS902S0100000_18(this, 848)));
        LJIJJLI().L40().observe(this.c, new C513170Jxg(new ALambdaS902S0100000_18(this, 850)));
        LJIL().bL0().observe(this.c, new C513170Jxg(new ALambdaS902S0100000_18(this, 853)));
        C680150QfK c680150QfK = this.f13586m;
        KProperty<?>[] kPropertyArr = x;
        ((InterfaceC768890TzA) c680150QfK.getValue(this, kPropertyArr[4])).yM0().observe(this.c, new C513170Jxg(new ALambdaS902S0100000_18(this, 855)));
        ((C0SM6) this.k.getValue(this, kPropertyArr[2])).uA0().observe(this.c, new C513170Jxg(new ALambdaS902S0100000_18(this, 856)));
        LJIL().eK().observe(this.c, new AObjectS288S0100000_18(this, 198));
        LJIL().Y6().observe(this.c, new AObjectS288S0100000_18(this, 199));
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(((InterfaceC756950Tfu) this.n.getValue(this, kPropertyArr[5])).LJJIJLIJ(), 0);
        if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (nLEEditor = editor.LIZ) != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null && (nLETrackLJJJLL = nLEModelLJIIIZ.LJJJLL()) != null) {
            IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS122S0101000_18(nLETrackLJJJLL, C724850SOq.LIZ(nLETrackLJJJLL.LJJLIIIJILLIZJL()), 12));
        }
        LJIJJLI().L40().observe(this.c, this.v);
        LJIJJLI().C5().observe(this.c, this.u);
        LJIJJLI().r5().getEditor().LJIJJ.invoke().LJIIJ().U0((UnifyEditorTrimMultiClipLogicStrategy$playStateListener$2$1) this.f13587t.getValue());
        this.s.postDelayed(this.r, 1000L);
        NLEEditor nLEEditor2 = LJIJJLI().r5().getEditor().LIZ;
        this.f = nLEEditor2;
        if (nLEEditor2 != null) {
            nLEEditor2.addConsumer(this.q);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZ(Function1<? super Integer, Unit> onNewIndex) {
        Intrinsics.checkNotNullParameter(onNewIndex, "onNewIndex");
        this.p = onNewIndex;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final C1EKL LJII(final C694510R5y<C767990Txi> c694510R5y) {
        return new C1EKL() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$getClipHandler$1
            @Override // X.C1EKL
            public final void LIZJ() {
                this.LIZ.LJIL().SN0(null, UnifyEditorApi.PausePreviewReason.TRIMMING);
                this.LIZ.LJIL().A11();
                UnifyEditorTrimMultiClipLogicStrategy unifyEditorTrimMultiClipLogicStrategy = this.LIZ;
                NLETrackSlot nLETrackSlot = unifyEditorTrimMultiClipLogicStrategy.g;
                if (nLETrackSlot != null) {
                    unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5().getEditor().LJIJJ.invoke().LJ().LJLILLLLZI(nLETrackSlot.getUUID());
                }
            }

            @Override // X.C1EKL
            public final void LIZIZ(int i) {
                UnifyEditorTrimMultiClipLogicStrategy unifyEditorTrimMultiClipLogicStrategy = this.LIZ;
                ALambdaS33S0001000_18 aLambdaS33S0001000_18 = new ALambdaS33S0001000_18(i, 8);
                unifyEditorTrimMultiClipLogicStrategy.getClass();
                IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(unifyEditorTrimMultiClipLogicStrategy, aLambdaS33S0001000_18);
            }

            @Override // X.C1EKL
            public final void LIZ(int i, int i2, boolean z) {
                long jLIZIZ;
                UnifyEditorTrimMultiClipLogicStrategy unifyEditorTrimMultiClipLogicStrategy = this.LIZ;
                NLETrackSlot nLETrackSlot = unifyEditorTrimMultiClipLogicStrategy.g;
                if (nLETrackSlot != null) {
                    C694510R5y<C767990Txi> c694510R5y2 = c694510R5y;
                    int i3 = i2 + 1;
                    Integer num = unifyEditorTrimMultiClipLogicStrategy.d.getState().LJIIJJI;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (((NLETimeSpaceNode) CollectionsKt___CollectionsKt.getOrNull(unifyEditorTrimMultiClipLogicStrategy.d.getState().LJIIL, iIntValue)) != null) {
                            float speedInTrack = unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5().getEditor().LJIIJ().LLJ().get(iIntValue).LJJIJ().getSpeedInTrack();
                            unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5().getEditor().LJIIJ().LLJ().get(iIntValue).LJIIJJI(speedInTrack, i, i3, C724850SOq.LIZ(r10.LJIIJJI()), (long) ((C724850SOq.LIZ(r10.LJIIJJI()) + (i3 - i)) / speedInTrack), "UnifyTrimMultiClipOnClipTrack");
                            unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5().getEditor().LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipTrimDecoration.class));
                            unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5().getEditor().LIZLLL().LJJZZI();
                            C715450RvA.LIZ(unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5().getEditor());
                        }
                    }
                    long j = 1000;
                    unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().J0(nLETrackSlot.LJIIJJI(), nLETrackSlot.LIZIZ() - j);
                    if (z) {
                        jLIZIZ = nLETrackSlot.LJIIJJI();
                    } else {
                        jLIZIZ = nLETrackSlot.LIZIZ() - j;
                    }
                    unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().tt0(jLIZIZ, "trim onClipFinish", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                    unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5().getEditor().LJIJJ.invoke().LJ().LJJLIIIJ();
                    if (c694510R5y2 != null) {
                        c694510R5y2.LJI(new C767990Txi(unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().r5(), ((int) nLETrackSlot.LJIIJJI()) / 1000, ((int) nLETrackSlot.LIZIZ()) / 1000));
                    }
                    IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(unifyEditorTrimMultiClipLogicStrategy, new ALambdaS23S0000100_18(jLIZIZ, 8));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LIZLLL(Intent intent) {
        Integer albumReselectCode;
        Intrinsics.checkNotNullParameter(intent, "intent");
        InfiniComposer infiniComposer = (InfiniComposer) intent.getSerializableExtra("infini_composer");
        if (infiniComposer != null && (albumReselectCode = infiniComposer.getAlbumReselectCode()) != null && albumReselectCode.intValue() == 10101) {
            InterfaceC741680SwN interfaceC741680SwNR5 = LJIJJLI().r5();
            PackComposer packComposer = new PackComposer();
            Iterator<T> it = infiniComposer.getPacks().iterator();
            while (it.hasNext()) {
                for (ClipComposer clipComposer : ((PackComposer) it.next()).getClips()) {
                    if (clipComposer.getType() == InfiniResourceMode.IMAGE) {
                        clipComposer.setEndTime(5000);
                        clipComposer.setDuration(8000);
                    }
                    packComposer.addClip(clipComposer);
                }
            }
            LJIJJLI().rV("UNIFY_EDITOR_FOCUS", false);
            int size = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().size();
            LJIJJLI().RC(InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_ADD, new ALambdaS69S0201000_18(packComposer, size, interfaceC741680SwNR5, 9));
            LJIJJLI().tt0(C724850SOq.LIZJ(LJIJJLI().r5().getEditor().LJIIJ().LLJ().get(size).LJJIJ().getStartTimeInTrack()) + 1000, "trim after add media", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
            LJIJJLI().rV("UNIFY_EDITOR_FOCUS", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJFF(int i, String from) {
        long jLJIIJJI;
        Intrinsics.checkNotNullParameter(from, "from");
        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(this.d.getState().LJIIL, i);
        if (nLETrackSlot != null) {
            jLJIIJJI = nLETrackSlot.LJIIJJI();
        } else {
            jLJIIJJI = 0;
        }
        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(this, new ALambdaS23S0000100_18(jLJIIJJI, 9));
        if (this.g != null) {
            this.g = nLETrackSlot;
            if (nLETrackSlot != null) {
                LJIJJLI().J0(nLETrackSlot.LJIIJJI(), nLETrackSlot.LIZIZ() - 1000);
            }
        }
        LJIJJLI().tt0(jLJIIJJI, from, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.IUnifyEditorTrimLogicStrategy
    public final void LJIIJJI(int i, int i2) {
        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(this.d.getState().LJIIL, i);
        if (nLETrackSlot == null) {
            return;
        }
        NLEResType nLEResTypeLJIIIIZZ = nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(nLEResTypeLJIIIIZZ, "getResourceType(...)");
        String strLIZ = UnifyEditorMobHelper.LIZ(nLEResTypeLJIIIIZZ);
        UnifyEditorMobHelper.LJIILJJIL(LJIJJ(), String.valueOf(C724850SOq.LIZ(nLETrackSlot.getDuration())), strLIZ);
        LJIJJLI().RC(InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWAP, new ALambdaS7S0002000_18(i, i2, 4));
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$onNLEChangeListener$1] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0Tz8] */
    /* JADX WARN: Type inference failed for: r0v25, types: [com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$playerInfoListener$1] */
    public UnifyEditorTrimMultiClipLogicStrategy(ObjectContainer diContainer, FragmentActivity activity, UnifyEditorTrimPanelComponent lifecycleOwner, MutableStateContainer sceneStatesContainer, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(sceneStatesContainer, "sceneStatesContainer");
        this.a = diContainer;
        this.b = activity;
        this.c = lifecycleOwner;
        this.d = sceneStatesContainer;
        this.e = z;
        this.i = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = C680170QfM.LIZ(diContainer, C0SM6.class);
        this.l = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.f13586m = C680170QfM.LIZ(diContainer, InterfaceC768890TzA.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.o = "edit_clip";
        this.q = new NLEEditorListener() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$onNLEChangeListener$1
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                NLEModel nLEModelLJIIIZ;
                NLEEditor nLEEditor = this.LIZ.f;
                if (nLEEditor != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null) {
                    int iLIZ = C724850SOq.LIZ(nLEModelLJIIIZ.LJJJLL().LJJLIIIJILLIZJL());
                    if (!Intrinsics.areEqual(this.LIZ.d.getState().LIZ, "edit_clip_duration") && iLIZ != this.LIZ.d.getState().LIZIZ) {
                        UnifyEditorTrimMultiClipLogicStrategy unifyEditorTrimMultiClipLogicStrategy = this.LIZ;
                        ALambdaS33S0001000_18 aLambdaS33S0001000_18 = new ALambdaS33S0001000_18(iLIZ, 9);
                        unifyEditorTrimMultiClipLogicStrategy.getClass();
                        IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(unifyEditorTrimMultiClipLogicStrategy, aLambdaS33S0001000_18);
                    }
                }
            }
        };
        this.r = new Runnable() { // from class: X.0Tz8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnifyEditorTrimMultiClipLogicStrategy unifyEditorTrimMultiClipLogicStrategy = this.a;
                unifyEditorTrimMultiClipLogicStrategy.getClass();
                IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(unifyEditorTrimMultiClipLogicStrategy, new ALambdaS902S0100000_18(unifyEditorTrimMultiClipLogicStrategy, 861));
                if (unifyEditorTrimMultiClipLogicStrategy.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    unifyEditorTrimMultiClipLogicStrategy.s.postDelayed(unifyEditorTrimMultiClipLogicStrategy.r, 200L);
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UnifyEditorTrimMultiClipLogicStrategy_<init>_handler");
        this.s = transmitHandler;
        this.f13587t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 839));
        this.u = new AObjectS288S0100000_18(this, 197);
        this.v = new AObjectS288S0100000_18(this, CameraPositionSearchWaitTime.DEFAULT);
        this.w = new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy$playerInfoListener$1
            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZIZ() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LJI() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPrepared() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPlayEnd() {
                UnifyEditorTrimMultiClipLogicStrategy unifyEditorTrimMultiClipLogicStrategy = this.LIZ;
                NLETrackSlot nLETrackSlot = unifyEditorTrimMultiClipLogicStrategy.g;
                if (nLETrackSlot != null) {
                    unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().mj(C2402151Iu2.LIZIZ);
                    unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().tt0(nLETrackSlot.LIZIZ() - 1000, "trim play end", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                    IUnifyEditorTrimLogicStrategy.DefaultImpls.LIZ(unifyEditorTrimMultiClipLogicStrategy, new ALambdaS902S0100000_18(nLETrackSlot, 860));
                }
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZ(int i, long j) {
                UnifyEditorTrimMultiClipLogicStrategy unifyEditorTrimMultiClipLogicStrategy = this.LIZ;
                NLETrackSlot nLETrackSlot = unifyEditorTrimMultiClipLogicStrategy.g;
                if (nLETrackSlot != null) {
                    long jLJIIJJI = nLETrackSlot.LJIIJJI();
                    long j2 = 1000;
                    long jLIZIZ = nLETrackSlot.LIZIZ() - j2;
                    long j3 = 33000 + j;
                    if (jLJIIJJI <= j3 && j3 <= jLIZIZ) {
                        return;
                    }
                    unifyEditorTrimMultiClipLogicStrategy.h = true;
                    unifyEditorTrimMultiClipLogicStrategy.LJIJJLI().mj(C2402151Iu2.LIZIZ);
                    InfiniWindowsPreviewApi infiniWindowsPreviewApiLJIJJLI = unifyEditorTrimMultiClipLogicStrategy.LJIJJLI();
                    long jLIZIZ2 = nLETrackSlot.LIZIZ() - j2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trim play time: ");
                    sb.append(j);
                    infiniWindowsPreviewApiLJIJJLI.tt0(jLIZIZ2, StringBuilderCache.release(sb), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
                }
            }
        };
    }
}
