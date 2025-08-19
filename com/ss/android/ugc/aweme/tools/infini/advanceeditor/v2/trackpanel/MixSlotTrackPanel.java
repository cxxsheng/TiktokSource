package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel;

import X.C0SKQ;
import X.C0SKR;
import X.C0SQD;
import X.C0SQO;
import X.C0SSA;
import X.C0SSF;
import X.C0SSQ;
import X.C0SSU;
import X.C0SSX;
import X.C0ST4;
import X.C0XNL;
import X.C501510Jes;
import X.C719500S4b;
import X.C721270SAw;
import X.C724450SNc;
import X.C726000STb;
import X.InterfaceC725790SSg;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.ugc.android.editor.track.TrackItemDisplayStyle;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.TrackState;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import com.ss.ugc.android.editor.track.widget.TimePlayHead;
import com.ss.ugc.android.editor.track.widget.TrackFlexibleRuler;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MixSlotTrackPanel extends TrackPanel {
    public MergeSubTrackAdapter N;

    /* renamed from: O, reason: collision with root package name */
    public MergeSubTrackAdapter f13152O;
    public Function0<? extends C0SSF> P;
    public TrackItemDisplayStyle Q;

    @Override // com.ss.ugc.android.editor.track.TrackPanel
    public final void LJJIII(TrackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel
    public int getLayoutId() {
        return R.layout.__res_0x7f0d25be;
    }

    public final void LJJIJIL() {
        super.LJFF();
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel
    public TrackItemDisplayStyle getCurrentTrackItemDisplayStyle() {
        return this.Q;
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public final void LJFF() {
        C0SSF c0ssfInvoke;
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.LJFF();
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0SSP] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0SSN] */
    @Override // com.ss.ugc.android.editor.track.TrackPanel
    public final C0SSX LJIIL() {
        ?? r5 = new InterfaceC725790SSg() { // from class: X.0SSP
            @Override // X.InterfaceC725790SSg
            public final void pause() {
            }
        };
        ?? r6 = new C0SSQ() { // from class: X.0SSN
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zb__res_0x7f0aa571);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C0SSU(this, (TrackGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (C0SSA) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wyt), r5, r6);
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel
    public final void LJIJI() {
        super.LJIJI();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qsn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.N = new MergeSubTrackAdapter((MergeSubTrackContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qsm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f13152O = new MergeSubTrackAdapter((MergeSubTrackContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    public final void setOnLegacyLogicCallListener(Function0<? extends C0SSF> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.P = listener;
    }

    public final void LJJIJIIJI(TrackStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        super.LIZIZ(style);
    }

    public final void setActionListenerV2(C0SQD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.setActionListener(listener);
    }

    public final void setMainTrackClipCallbackClipCallback(C0ST4 mainTrackClipCallback) {
        Intrinsics.checkNotNullParameter(mainTrackClipCallback, "mainTrackClipCallback");
        VideoTrackHolder videoTrackHolder = getVideoTrackHolder();
        if (videoTrackHolder != null) {
            videoTrackHolder.f = mainTrackClipCallback;
        }
    }

    public final void setSelectTrackStyleV2(TrackStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        super.setSelectTrackStyle(style);
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public final void LIZIZ(TrackStyle style) {
        C0SSF c0ssfInvoke;
        Intrinsics.checkNotNullParameter(style, "style");
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.LIZIZ(style);
        }
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public void setActionListener(C0SQD listener) {
        C0SSF c0ssfInvoke;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.setActionListener(listener);
        }
    }

    public final void setCompressedTrackListVisibility(boolean z) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qsn);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qsm);
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel
    public void setCurrentSelectSlotValue(NLETrackSlot nLETrackSlot) {
        C0SSF c0ssfInvoke;
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.setCurrentSelectSlot(nLETrackSlot);
        }
        super.setCurrentSelectSlotValue(nLETrackSlot);
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public void setSelectTrackStyle(TrackStyle style) {
        C0SSF c0ssfInvoke;
        Intrinsics.checkNotNullParameter(style, "style");
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.setSelectTrackStyle(style);
        }
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.mix21", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_MixSlotTrackPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final long LJJIJ(TrackItemDisplayStyle trackItemDisplayStyle) throws Resources.NotFoundException {
        int iLIZ;
        int i = C0SQO.LIZ[trackItemDisplayStyle.ordinal()];
        if (i != 1) {
            if (i == 2) {
                NLEModel nleModel = getNleModel();
                Intrinsics.checkNotNull(nleModel);
                return nleModel.LJJJLZIJ() / 1000;
            }
            throw new NoWhenBranchMatchedException();
        }
        try {
            iLIZ = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ada);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.mix21", "gtotdu", "java/lang/Exception", ProfileManager.VERSION);
            iLIZ = C719500S4b.LIZ(2);
        }
        int i2 = C726000STb.LIZIZ + (iLIZ * 2);
        Intrinsics.checkNotNull(getVideoTrackHolder());
        return (long) (((i2 * r0.b.getItemSize()) - r1) / C726000STb.LIZIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    @Override // com.ss.ugc.android.editor.track.TrackPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final double LJJ(int r21) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel.MixSlotTrackPanel.LJJ(int):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    @Override // com.ss.ugc.android.editor.track.TrackPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJJI(long r21) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel.MixSlotTrackPanel.LJJI(long):float");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixSlotTrackPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.Q = TrackItemDisplayStyle.DURATION_DEPENDENT_WIDTH;
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public final void LJ(int i, boolean z) {
        C0SSF c0ssfInvoke;
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.LJ(i, z);
        }
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public final void LIZJ(boolean z, NLEModel nleModel) {
        C0SSF c0ssfInvoke;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.LIZJ(z, nleModel);
        }
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public final void LIZLLL(NLETrackSlot nleTrackSlot, TrackStyle style) {
        C0SSF c0ssfInvoke;
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        Intrinsics.checkNotNullParameter(style, "style");
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.LIZLLL(nleTrackSlot, style);
        }
    }

    public final void LJJIJIIJIL(NLETrackSlot nleTrackSlot, TrackStyle style) {
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        Intrinsics.checkNotNullParameter(style, "style");
        if (!get_isActive()) {
            return;
        }
        C501510Jes.LIZIZ(0L, new ALambdaS291S0300000_17(nleTrackSlot, this, style, 15));
    }

    public final void LJJIJLIJ(C724450SNc playState, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        super.K3(playState, z, z2);
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel, X.C0SSE
    public final void K3(C724450SNc playState, boolean z, boolean z2) {
        C0SSF c0ssfInvoke;
        Intrinsics.checkNotNullParameter(playState, "playState");
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.K3(playState, z, z2);
        }
    }

    @Override // com.ss.ugc.android.editor.track.TrackPanel
    public final void LIZ(NLEModel nleModel, boolean z, boolean z2) {
        C0SSF c0ssfInvoke;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Function0<? extends C0SSF> function0 = this.P;
        if (function0 != null && (c0ssfInvoke = function0.invoke()) != null) {
            c0ssfInvoke.LIZ(nleModel, z, z2);
        }
    }

    public final void LJJIJL(final boolean z, final List<C0SKR> topMergeSubTrackList, final List<C0SKR> bottomMergeSubTrackList, final List<C0SKR> displaySubTrackList, final boolean z2, final NLEModel nleModel, final boolean z3) {
        Intrinsics.checkNotNullParameter(topMergeSubTrackList, "topMergeSubTrackList");
        Intrinsics.checkNotNullParameter(bottomMergeSubTrackList, "bottomMergeSubTrackList");
        Intrinsics.checkNotNullParameter(displaySubTrackList, "displaySubTrackList");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (!get_isActive()) {
            return;
        }
        setNleModel(nleModel);
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLIIIJ()) {
                arrayList.add(next);
            }
        }
        NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
        if (nLETrack == null) {
            return;
        }
        setNleMainTrack(nLETrack);
        final NLETrack nleMainTrack = getNleMainTrack();
        if (nleMainTrack != null) {
            C501510Jes.LIZIZ(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel.MixSlotTrackPanel$updateNLEModelV2$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0SSU c0ssu;
                    C0SSA c0ssa;
                    RefreshFrom refreshFrom;
                    try {
                        this.this$0.LJJIIZ();
                        VideoTrackHolder videoTrackHolder = this.this$0.getVideoTrackHolder();
                        if (videoTrackHolder != null) {
                            NLETrack nLETrack2 = nleMainTrack;
                            boolean z4 = z3;
                            if (z) {
                                refreshFrom = RefreshFrom.INIT;
                            } else {
                                refreshFrom = RefreshFrom.UNKNOWN;
                            }
                            videoTrackHolder.LIZIZ(nLETrack2, z4, refreshFrom);
                        }
                        long j = 1000;
                        ((TrackFlexibleRuler) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id._0iu_res_0x7f0aacca)).setDurationTime(nleModel.LJJJLZIJ() / j);
                        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.wyt);
                        MergeSubTrackAdapter mergeSubTrackAdapter = null;
                        if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof C0SSA) && (c0ssa = (C0SSA) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                            MixSlotTrackPanel mixSlotTrackPanel = this.this$0;
                            c0ssa.LJJJLIIL(mixSlotTrackPanel.LJJIJ(mixSlotTrackPanel.Q));
                        }
                        ((TrackGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.zb__res_0x7f0aa571)).setMainVideoDuration(nleMainTrack.LJJLIIIJILLIZJL() / j);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((TimePlayHead) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.npr), ((TimePlayHead) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.npr)).getLayoutParams());
                        C0SSX subTrackAdapter = this.this$0.getSubTrackAdapter();
                        if (subTrackAdapter instanceof C0SSU) {
                            c0ssu = (C0SSU) subTrackAdapter;
                        } else {
                            c0ssu = null;
                        }
                        if (c0ssu != null) {
                            boolean z5 = z2;
                            List<C0SKR> list = displaySubTrackList;
                            NLEModel nLEModel = nleModel;
                            if (c0ssu.LJ) {
                                c0ssu.LJ = false;
                                c0ssu.LIZ.setAdapter(c0ssu);
                            }
                            if (ADVEditorSupportSoundEffect.LIZ() && z5) {
                                Intrinsics.checkNotNullParameter(list, "trackList");
                                if (list.size() > 1) {
                                    list = C0SKQ.LIZIZ(nLEModel, list);
                                }
                            }
                            Intrinsics.checkNotNullParameter(list, "list");
                            ((ArrayList) c0ssu.LJIIIZ).clear();
                            ((ArrayList) c0ssu.LJIIIZ).addAll(list);
                            c0ssu.LJIILLIIL(list);
                        }
                        MergeSubTrackAdapter mergeSubTrackAdapter2 = this.this$0.N;
                        if (mergeSubTrackAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topMergeTrackAdapter");
                            mergeSubTrackAdapter2 = null;
                        }
                        mergeSubTrackAdapter2.LIZLLL(topMergeSubTrackList);
                        MergeSubTrackAdapter mergeSubTrackAdapter3 = this.this$0.f13152O;
                        if (mergeSubTrackAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomMergeTrackAdapter");
                        } else {
                            mergeSubTrackAdapter = mergeSubTrackAdapter3;
                        }
                        mergeSubTrackAdapter.LIZLLL(bottomMergeSubTrackList);
                        if (this.this$0.getTimestamp() > nleModel.LJJJLZIJ() / j) {
                            this.this$0.LJJIIZI(new C724450SNc(nleModel.LJJJLZIJ(), false, false));
                        }
                        MixSlotTrackPanel mixSlotTrackPanel2 = this.this$0;
                        if (mixSlotTrackPanel2.v) {
                            mixSlotTrackPanel2.setFirst(false);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.MixSlotTrackPanel$updateNLEModelV2$2$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("update model failed catch exception ");
                        sb.append(e);
                        C721270SAw.LIZLLL("MixSlotTrackPanel", StringBuilderCache.release(sb));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
