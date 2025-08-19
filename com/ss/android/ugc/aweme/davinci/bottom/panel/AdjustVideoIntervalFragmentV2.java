package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.C0BQW;
import X.C0SMR;
import X.C1F89;
import X.C1F8C;
import X.C1HDK;
import X.C1HDO;
import X.C1I6Y;
import X.C2399431Ipe;
import X.C677640QbH;
import X.C697820RIr;
import X.C722920SHf;
import X.C723940SLd;
import X.C724930SOy;
import X.InterfaceC2381931I6a;
import X.InterfaceC721220SAr;
import X.InterfaceC744940T3x;
import Y.AObjectS287S0100000_17;
import Y.AObjectS294S0100000_53;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AdjustVideoIntervalFragmentV2;
import com.ss.android.ugc.aweme.davinci.bottom.panel.NleClipTimeAdjustData;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.davinci.views.AdvancedVideoRangeViewV2;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes50.dex */
public final class AdjustVideoIntervalFragmentV2 extends DouyinResourcePanelFragment<AdjustVideoIntervalViewModel> {
    public long A;
    public InterfaceC721220SAr D;
    public AdvancedVideoRangeViewV2 q;
    public RecyclerView r;
    public NLETrack w;
    public int x;
    public boolean y;
    public int z;
    public final C1F89 s = new C1F89(new C697820RIr());

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<C1HDO> f9296t = new ArrayList<>();
    public final List<NLETrackSlot> u = new ArrayList();
    public final List<NleClipTimeAdjustData> v = new ArrayList();
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 40));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 39));
    public final C2399431Ipe E = new INLEListenerCommon() { // from class: X.1Ipe
        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
        public final void LLIIIL(int i, long j, float f, String str) {
            int i2 = (int) j;
            if (i == 4133) {
                if (i2 == 0) {
                    long j2 = (long) (f * 1000);
                    AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV2 = this.a;
                    if (j2 >= ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV2.v).get(adjustVideoIntervalFragmentV2.x)).getEndTime()) {
                        this.a.HV().getNleEditorContext().getPlayer().pause();
                        InterfaceC723030SHq player = this.a.HV().getNleEditorContext().getPlayer();
                        AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV22 = this.a;
                        long startTime = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV22.v).get(adjustVideoIntervalFragmentV22.x)).getStartTime() / 1000;
                        final AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV23 = this.a;
                        player.LIZ(startTime, new INLEListenerSeek() { // from class: X.1Ipi
                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                            public final void LIZ(int i3) {
                                AdvancedVideoRangeViewV2 advancedVideoRangeViewV2VV = adjustVideoIntervalFragmentV23.VV();
                                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV24 = adjustVideoIntervalFragmentV23;
                                advancedVideoRangeViewV2VV.D1(((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV24.v).get(adjustVideoIntervalFragmentV24.x)).getStartTime() / 1000);
                            }
                        });
                        return;
                    }
                    AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV24 = this.a;
                    if (j2 < ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV24.v).get(adjustVideoIntervalFragmentV24.x)).getStartTime()) {
                        this.a.HV().getNleEditorContext().getPlayer().pause();
                        InterfaceC723030SHq player2 = this.a.HV().getNleEditorContext().getPlayer();
                        AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV25 = this.a;
                        long startTime2 = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV25.v).get(adjustVideoIntervalFragmentV25.x)).getStartTime() / 1000;
                        final AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV26 = this.a;
                        player2.LIZ(startTime2, new INLEListenerSeek() { // from class: X.1Ipj
                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                            public final void LIZ(int i3) {
                                AdvancedVideoRangeViewV2 advancedVideoRangeViewV2VV = adjustVideoIntervalFragmentV26.VV();
                                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV27 = adjustVideoIntervalFragmentV26;
                                advancedVideoRangeViewV2VV.D1(((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV27.v).get(adjustVideoIntervalFragmentV27.x)).getStartTime() / 1000);
                            }
                        });
                        return;
                    }
                    this.a.VV().D1(j2);
                    return;
                }
                return;
            }
            if (i == 4098) {
                InterfaceC723030SHq player3 = this.a.HV().getNleEditorContext().getPlayer();
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV27 = this.a;
                long startTime3 = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV27.v).get(adjustVideoIntervalFragmentV27.x)).getStartTime() / 1000;
                final AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV28 = this.a;
                player3.LIZ(startTime3, new INLEListenerSeek() { // from class: X.1Ipk
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                    public final void LIZ(int i3) {
                        AdvancedVideoRangeViewV2 advancedVideoRangeViewV2VV = adjustVideoIntervalFragmentV28.VV();
                        AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV29 = adjustVideoIntervalFragmentV28;
                        advancedVideoRangeViewV2VV.D1(((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV29.v).get(adjustVideoIntervalFragmentV29.x)).getStartTime() / 1000);
                    }
                });
            }
        }
    };
    public final C1I6Y F = new C1I6Y(this, new InterfaceC2381931I6a() { // from class: X.1Ipc
        @Override // X.InterfaceC2381931I6a
        public final void onSelect(int i) {
            AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV2 = this.LIZ;
            if (adjustVideoIntervalFragmentV2.x != i) {
                adjustVideoIntervalFragmentV2.x = i;
                AdvancedVideoRangeViewV2 advancedVideoRangeViewV2VV = adjustVideoIntervalFragmentV2.VV();
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV22 = this.LIZ;
                C1HDO c1hdo = adjustVideoIntervalFragmentV22.f9296t.get(adjustVideoIntervalFragmentV22.x);
                Intrinsics.checkNotNullExpressionValue(c1hdo, "get(...)");
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV23 = this.LIZ;
                long startTime = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV23.v).get(adjustVideoIntervalFragmentV23.x)).getStartTime();
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV24 = this.LIZ;
                ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV24.v).get(adjustVideoIntervalFragmentV24.x)).getEndTime();
                advancedVideoRangeViewV2VV.E1(c1hdo, startTime);
                NLETrack nLETrack = this.LIZ.w;
                if (nLETrack != null) {
                    nLETrack.LJJJJL();
                }
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV25 = this.LIZ;
                NLETrack nLETrack2 = adjustVideoIntervalFragmentV25.w;
                if (nLETrack2 != null) {
                    nLETrack2.LJJJJ((NLETrackSlot) ((ArrayList) adjustVideoIntervalFragmentV25.u).get(adjustVideoIntervalFragmentV25.x));
                }
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV26 = this.LIZ;
                NLETrack nLETrack3 = adjustVideoIntervalFragmentV26.w;
                if (nLETrack3 != null) {
                    nLETrack3.LJJII(((NLETimeSpaceNode) ((ArrayList) adjustVideoIntervalFragmentV26.u).get(adjustVideoIntervalFragmentV26.x)).getDuration());
                }
                this.LIZ.HV().getNleEditorContext().getEditor().LJJIIJZLJL().LJJJI(this.LIZ.w);
                C723940SLd.LIZ(this.LIZ.HV().getNleEditorContext().getEditor().LJJIIZI(), false, null, 4);
                InterfaceC723030SHq player = this.LIZ.HV().getNleEditorContext().getPlayer();
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV27 = this.LIZ;
                long startTime2 = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV27.v).get(adjustVideoIntervalFragmentV27.x)).getStartTime() / 1000;
                final AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV28 = this.LIZ;
                player.LIZ(startTime2, new INLEListenerSeek() { // from class: X.0Sdi
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                    public final void LIZ(int i2) {
                        adjustVideoIntervalFragmentV28.HV().getNleEditorContext().getPlayer().play();
                    }
                });
                RecyclerView.Adapter adapter = this.LIZ.getRecyclerView().getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }

        @Override // X.InterfaceC2381931I6a
        public final Bitmap LIZ(long j, String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return C1F89.LIZ(this.LIZ.s, path, j);
        }

        @Override // X.InterfaceC2381931I6a
        public final void LIZIZ(String path, long j, int i, int i2, Function3<? super String, ? super Long, ? super Boolean, Unit> block) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(block, "block");
            int i3 = C697830RIs.LJ;
            Pair<Integer, Integer> pairLIZJ = C677640QbH.LIZJ(i, i2, i3, i3);
            if (pairLIZJ != null) {
                C1F89.LIZIZ(this.LIZ.s, path, j, pairLIZJ.getFirst().intValue(), 0, block);
            }
        }
    });

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String CV() {
        return "adjust_range_panel";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean EV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean FV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int GV() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void OV() {
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void PV() {
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int getContentViewLayoutId() {
        return R.layout.__res_0x7f0d01e5;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/AdjustVideoIntervalFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AdjustVideoIntervalFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String BV() {
        return GsonUtil.LIZIZ(new C0SMR(ActionType.ADJUST_INTERVAL.getNameId()));
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final BaseEditorViewModel RV() {
        return (BaseEditorViewModel) C724930SOy.LIZ(this).get(AdjustVideoIntervalViewModel.class);
    }

    public final AdvancedVideoRangeViewV2 VV() {
        AdvancedVideoRangeViewV2 advancedVideoRangeViewV2 = this.q;
        if (advancedVideoRangeViewV2 != null) {
            return advancedVideoRangeViewV2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rangeView");
        return null;
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.r;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int AV() {
        InterfaceC721220SAr interfaceC721220SAr = this.D;
        if (interfaceC721220SAr != null) {
            return (interfaceC721220SAr.LIZ() - ((int) C677640QbH.LIZIZ(274))) - ((int) C677640QbH.LIZIZ(48));
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void NV() {
        getRecyclerView().stopScroll();
        AdvancedVideoRangeViewV2 advancedVideoRangeViewV2VV = VV();
        advancedVideoRangeViewV2VV.j = false;
        advancedVideoRangeViewV2VV.f.LIZ();
        this.y = true;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.B.getValue();
        if (interfaceC744940T3x != null) {
            AdvancedEditMobHelperKt.LJJJ(interfaceC744940T3x);
        }
        this.A = HV().getNleEditorContext().getPlayer().LJ() * 1000;
        HV().getNleEditorContext().getPlayer().pause();
        HV().getNleEditorContext().getNleSession().LJIIIIZZ().L0(this.E);
        XV();
        WV();
        zV();
    }

    public final void WV() {
        long endTime = 0;
        try {
            int size = this.v.size();
            for (int i = 0; i < size; i++) {
                int i2 = this.x;
                if (i > i2) {
                    break;
                }
                if (i == i2) {
                    endTime += this.A - ((NleClipTimeAdjustData) ((ArrayList) this.v).get(i2)).getStartTime();
                } else {
                    endTime += ((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getEndTime() - ((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getStartTime();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dav.bot.pa.adj4", "repl", "java/lang/Exception", ProfileManager.VERSION);
        }
        HV().getNleEditorContext().getPlayer().LIZ((long) (endTime / 1000.0f), new INLEListenerSeek() { // from class: X.0Sdm
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
            public final void LIZ(int i3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rePlay onCallback code = ");
                sb.append(i3);
                StringBuilderCache.release(sb);
                this.LIZ.HV().getNleEditorContext().getPlayer().play();
            }
        });
    }

    public final void XV() {
        C722920SHf.LJIJI(HV().getNleEditorContext(), "IS_ACTIVE_TRACKPANEL", Boolean.TRUE);
        HV().getNleEditorContext().getEditor().LJJIIZI().LJIIL();
        ArrayList<NLETrack> arrayListLJJLIIIJL = HV().getNleEditorContext().getEditor().LJJIIZI().LJIIIZ().LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLIIIJ()) {
                    HV().getNleEditorContext().updateSelectedTrackSlot(next, next.LJJLIIJ().get(0), false, 0);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.C.getValue(), null);
        C1F89 c1f89 = this.s;
        if (!c1f89.LIZLLL.isShutdown()) {
            c1f89.LIZLLL.shutdownNow();
        }
        QmiHandler.removeMessages2(c1f89.LJ, 0);
        C1F8C c1f8c = c1f89.LIZ;
        if (c1f8c != null) {
            c1f8c.onCleared();
        }
        ((ArrayList) this.u).clear();
        this.f9296t.clear();
        if (!this.y) {
            this.A = HV().getNleEditorContext().getPlayer().LJ() * 1000;
            HV().getNleEditorContext().getNleSession().LJIIIIZZ().L0(this.E);
            XV();
            WV();
        }
        this.y = false;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void onConfirmClick() {
        getRecyclerView().stopScroll();
        AdvancedVideoRangeViewV2 advancedVideoRangeViewV2VV = VV();
        advancedVideoRangeViewV2VV.j = false;
        advancedVideoRangeViewV2VV.f.LIZ();
        this.A = HV().getNleEditorContext().getPlayer().LJ() * 1000;
        HV().getNleEditorContext().getPlayer().pause();
        HV().getNleEditorContext().getNleSession().LJIIIIZZ().L0(this.E);
        HV().getNleEditorContext().getEditor().LJJIIZI().LJIIL();
        NLETrack mainTrack = HV().getNleEditorContext().getMainTrack();
        if (mainTrack.LJJLIIIJ()) {
            if (mainTrack.LJJLIIJ().size() == ((ArrayList) this.v).size()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = mainTrack.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                int i = 0;
                while (it.hasNext()) {
                    NLETrackSlot next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                    if (nLESegmentVideoDynamicCast.getTimeClipStart() != ((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getStartTime()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tempClipTimeData index startTime=");
                        sb.append(i);
                        sb.append("  ");
                        sb.append(((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getStartTime());
                        StringBuilderCache.release(sb);
                        nLESegmentVideoDynamicCast.setTimeClipStart(((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getStartTime());
                    }
                    if (nLESegmentVideoDynamicCast.getTimeClipEnd() != ((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getEndTime()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tempClipTimeData index endTime=");
                        sb2.append(i);
                        sb2.append("  ");
                        sb2.append(((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getEndTime());
                        StringBuilderCache.release(sb2);
                        nLESegmentVideoDynamicCast.setTimeClipEnd(((NleClipTimeAdjustData) ((ArrayList) this.v).get(i)).getEndTime());
                    }
                    i = i2;
                }
                if (!mainTrack.hasExtra("track_extra_is_adjust_range")) {
                    mainTrack.setExtra("track_extra_is_adjust_range", "true");
                }
            }
            HV().getNleEditorContext().updateSelectedTrackSlot(mainTrack, mainTrack.LJJLIIJ().get(0), false, 0);
        }
        C722920SHf.LJIJI(HV().getNleEditorContext(), "IS_ACTIVE_TRACKPANEL", Boolean.TRUE);
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.B.getValue();
        if (interfaceC744940T3x != null) {
            AdvancedEditMobHelperKt.LJJJJIZL(interfaceC744940T3x, this.z);
        }
        WV();
        HV().getNleEditorContext().getPlayer().LJIILJJIL();
        HV().getNleEditorContext().getEditor().LJIILL(BV());
        this.y = true;
        zV();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final void vV(LayoutInflater inflater, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.vV(inflater, view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._82_res_0x7f0a05cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AdvancedVideoRangeViewV2 advancedVideoRangeViewV2 = (AdvancedVideoRangeViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(advancedVideoRangeViewV2, "<set-?>");
        this.q = advancedVideoRangeViewV2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.r = recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String uuid;
        boolean z;
        NLEResourceAV aVFile;
        float f;
        NLEResourceAV aVFile2;
        float fFloatValue;
        float f2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IV();
        String string = getString(R.string.__res_0x7f112104);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SV(string);
        NLETrackSlot selectedTrackSlot = HV().getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot != null) {
            uuid = selectedTrackSlot.getUUID();
        } else {
            uuid = null;
        }
        this.f9296t.clear();
        ((ArrayList) this.v).clear();
        ((ArrayList) this.u).clear();
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = HV().getNleEditorContext().getMainTrack().LJJLIIJ();
        if (arrayListLJJLIIJ != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            int i = 0;
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLETrackSlot nLETrackSlot = next;
                if (Intrinsics.areEqual(nLETrackSlot.getUUID(), uuid)) {
                    this.x = i;
                }
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                String stringId = nLETrackSlot.getStringId();
                Intrinsics.checkNotNullExpressionValue(stringId, "getStringId(...)");
                String strLJ = nLESegmentVideoDynamicCast.getPlayResource().LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                long timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart();
                long timeClipEnd = nLESegmentVideoDynamicCast.getTimeClipEnd();
                if (nLETrackSlot.getRewind()) {
                    aVFile = nLESegmentVideoDynamicCast.getReversedAVFile();
                } else {
                    aVFile = nLESegmentVideoDynamicCast.getAVFile();
                }
                long duration = aVFile.getDuration();
                if (nLETrackSlot.getRewind()) {
                    f = -1.0f;
                } else {
                    f = 1.0f;
                }
                this.f9296t.add(new C1HDO(stringId, strLJ, timeClipStart, timeClipEnd, duration, f, (int) nLESegmentVideoDynamicCast.getResource().LJIIIZ(), (int) nLESegmentVideoDynamicCast.getResource().LIZJ()));
                String stringId2 = nLETrackSlot.getStringId();
                Intrinsics.checkNotNullExpressionValue(stringId2, "getStringId(...)");
                ((ArrayList) this.v).add(new NleClipTimeAdjustData(stringId2, nLESegmentVideoDynamicCast.getTimeClipStart(), nLESegmentVideoDynamicCast.getTimeClipEnd(), 1.0f, nLESegmentVideoDynamicCast.getTimeClipEnd() - nLESegmentVideoDynamicCast.getTimeClipStart()));
                List<NLETrackSlot> list = this.u;
                NLETrackSlot nLETrackSlotLJJJJL = NLETrackSlot.LJJJJL(nLETrackSlot.deepClone(true));
                NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast(nLETrackSlotLJJJJL.LJJLIIIJILLIZJL().deepClone(true));
                nLETrackSlotLJJJJL.LJJIJLIJ(0L);
                if (nLESegmentVideoDynamicCast2.getRewind()) {
                    aVFile2 = nLESegmentVideoDynamicCast.getReversedAVFile();
                } else {
                    aVFile2 = nLESegmentVideoDynamicCast2.getAVFile();
                }
                long duration2 = aVFile2.getDuration();
                String extra = nLETrackSlotLJJJJL.getExtra("slot_mute_volume");
                Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra);
                if (floatOrNull != null) {
                    fFloatValue = floatOrNull.floatValue();
                    if (fFloatValue == 0.0f) {
                        fFloatValue = 1.0f;
                    }
                } else {
                    fFloatValue = 1.0f;
                }
                nLESegmentVideoDynamicCast2.setVolume(fFloatValue);
                nLESegmentVideoDynamicCast2.setEnableAudio(true);
                nLETrackSlotLJJJJL.LJJIII(nLETrackSlotLJJJJL.LJIIJJI() + duration2);
                nLESegmentVideoDynamicCast2.setTimeClipStart(0L);
                if (nLESegmentVideoDynamicCast2.getRewind()) {
                    f2 = -1.0f;
                } else {
                    f2 = 1.0f;
                }
                nLESegmentVideoDynamicCast2.setSpeed(f2);
                nLESegmentVideoDynamicCast2.setTimeClipEnd(nLESegmentVideoDynamicCast2.getTimeClipStart() + duration2);
                nLETrackSlotLJJJJL.LJLIIL(nLESegmentVideoDynamicCast2);
                ((ArrayList) list).add(nLETrackSlotLJJJJL);
                i = i2;
            }
        }
        AdvancedVideoRangeViewV2 advancedVideoRangeViewV2VV = VV();
        C1HDO c1hdo = this.f9296t.get(this.x);
        Intrinsics.checkNotNullExpressionValue(c1hdo, "get(...)");
        long startTime = ((NleClipTimeAdjustData) ((ArrayList) this.v).get(this.x)).getStartTime();
        ((NleClipTimeAdjustData) ((ArrayList) this.v).get(this.x)).getEndTime();
        advancedVideoRangeViewV2VV.E1(c1hdo, startTime);
        ArrayList arrayList = new ArrayList();
        Iterator<C1HDO> it2 = this.f9296t.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            int i4 = i3 + 1;
            C1HDO next2 = it2.next();
            String str = next2.LIZ;
            String str2 = next2.LIZIZ;
            long j = next2.LIZJ;
            long j2 = next2.LIZLLL;
            long j3 = next2.LJ;
            float f3 = next2.LJFF;
            int i5 = next2.LJI;
            int i6 = next2.LJII;
            if (i3 == this.x) {
                z = true;
            } else {
                z = false;
            }
            arrayList.add(new SelectSegmentInfo(str, str2, j, j2, j3, f3, i5, i6, z, i3));
            i3 = i4;
        }
        C722920SHf.LJIJI(HV().getNleEditorContext(), "IS_ACTIVE_TRACKPANEL", Boolean.FALSE);
        C1I6Y c1i6y = this.F;
        c1i6y.getClass();
        ((ArrayList) c1i6y.c).clear();
        ((ArrayList) c1i6y.c).addAll(arrayList);
        c1i6y.notifyDataSetChanged();
        getRecyclerView().setLayoutManager(new LinearLayoutManager(requireActivity(), 0, false));
        getRecyclerView().addItemDecoration(new C0BQW((int) C677640QbH.LIZIZ(5)));
        getRecyclerView().setAdapter(this.F);
        HV().getNleEditorContext().getEditor().LJJIIJZLJL().LJJJIL();
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(true);
        this.w = nLETrack;
        nLETrack.LJJJJ((NLETrackSlot) ((ArrayList) this.u).get(this.x));
        NLETrack nLETrack2 = this.w;
        if (nLETrack2 != null) {
            nLETrack2.LJJII(((NLETimeSpaceNode) ((ArrayList) this.u).get(this.x)).getDuration());
        }
        HV().getNleEditorContext().getEditor().LJJIIJZLJL().LJJJI(this.w);
        C723940SLd.LIZ(HV().getNleEditorContext().getEditor().LJJIIZI(), false, null, 4);
        ((Handler) this.C.getValue()).sendEmptyMessage(1);
        HV().getNleEditorContext().getPlayer().LIZ(((NleClipTimeAdjustData) ((ArrayList) this.v).get(this.x)).getStartTime() / 1000, new INLEListenerSeek() { // from class: X.0Sdk
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
            public final void LIZ(int i7) {
                this.LIZ.HV().getNleEditorContext().getPlayer().play();
            }
        });
        VV().getCurStartTimeEvent().observe(this, new AObjectS294S0100000_53(this, 2));
        VV().getRangeSeekEvent().observe(this, new AObjectS287S0100000_17(this, 4));
        VV().getOnScrollTouchUp().observe(this, new AObjectS294S0100000_53(this, 3));
        HV().getNleEditorContext().getNleSession().LJIIIIZZ().P0(this.E);
        VV().setCursorTouchListener(new C1HDK() { // from class: X.1Ipm
            @Override // X.C1HDK
            public final void LIZ() {
            }

            @Override // X.C1HDK
            public final void LIZIZ() {
                this.LIZ.HV().getNleEditorContext().getPlayer().pause();
            }
        });
    }
}
