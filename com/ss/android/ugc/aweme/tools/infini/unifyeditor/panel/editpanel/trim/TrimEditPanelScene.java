package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.C06RD;
import X.C0SW1;
import X.C0SYK;
import X.C1373670lk2;
import X.C1EK0;
import X.C1EK1;
import X.C1EK3;
import X.C1EK5;
import X.C1EK8;
import X.C1EK9;
import X.C1EKA;
import X.C1EKE;
import X.C1EKF;
import X.C2283581EJt;
import X.C680150QfK;
import X.C680170QfM;
import X.C724850SOq;
import X.C768940TzF;
import X.InterfaceC2152408Op;
import X.InterfaceC675170QTo;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrackEditView;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyTrimTrackClipView;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class TrimEditPanelScene extends UIScene<C1EKF, C768940TzF> implements InterfaceC680210QfQ {
    public static final C1EK0 w;
    public static final /* synthetic */ KProperty<Object>[] x;
    public static final int y;
    public static final int z;
    public final ObjectContainer a;
    public final boolean b;
    public RecyclerView c;
    public TrackEditView d;
    public UnifyConsoleBar e;
    public UnifyConsoleBar f;
    public UnifyTrimTimePlayHead g;
    public View h;
    public TextView i;
    public TextView j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13584m;
    public boolean n;
    public ImageView o;
    public View p;
    public final Lazy q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13585t;
    public final Lazy u;
    public final Lazy v;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onShow() {
        super.onShow();
    }

    public final InfiniWindowsPreviewApi LLJJIJIIJIL() {
        return (InfiniWindowsPreviewApi) this.s.getValue(this, x[1]);
    }

    public final UnifyVideoTrackAdapter LLJJIJIL() {
        return (UnifyVideoTrackAdapter) this.q.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        UnifyVideoTrackAdapter unifyVideoTrackAdapterLLJJIJIL = LLJJIJIL();
        VideoFrameCache videoFrameCache = unifyVideoTrackAdapterLLJJIJIL.e;
        if (videoFrameCache != null) {
            videoFrameCache.LJIIIIZZ(unifyVideoTrackAdapterLLJJIJIL);
        }
        unifyVideoTrackAdapterLLJJIJIL.unregisterAdapterDataObserver(unifyVideoTrackAdapterLLJJIJIL.k);
        RecyclerView recyclerView = unifyVideoTrackAdapterLLJJIJIL.b;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(unifyVideoTrackAdapterLLJJIJIL.j);
        }
        unifyVideoTrackAdapterLLJJIJIL.b = null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EK0] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TrimEditPanelScene.class, "videoFrameCache", "getVideoFrameCache()Lcom/ss/ugc/android/editor/track/frame/VideoFrameCache;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TrimEditPanelScene.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TrimEditPanelScene.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        w = new Object() { // from class: X.1EK0
        };
        y = C0SW1.LIZ(56.0f);
        z = C0SW1.LIZ(74.0f);
    }

    public final void LLJJJ() {
        int iIntValue;
        int i;
        long duration;
        int iLIZ;
        NLEResourceNode resource;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        int i3;
        Integer num = getUiStates().getState().LJIIJJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(getUiStates().getState().LJIIL, iIntValue);
        if (nLETrackSlot == null) {
            return;
        }
        boolean z2 = true;
        if ((nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIIIZZ() == NLEResType.IMAGE && !CreationReviewerExtKt.g((CreationData) this.f13585t.getValue(this, x[2]))) || !Intrinsics.areEqual(getUiStates().getState().LIZ, "edit_clip")) {
            z2 = false;
        }
        TrackEditView trackEditView = this.d;
        UnifyConsoleBar unifyConsoleBar = null;
        if (trackEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
            trackEditView = null;
        }
        trackEditView.getClass();
        trackEditView.p = nLETrackSlot;
        trackEditView.u = z2;
        ViewGroup.LayoutParams layoutParams = trackEditView.b.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (z2) {
                i2 = trackEditView.j;
            } else {
                i2 = trackEditView.k;
            }
            marginLayoutParams.leftMargin = -i2;
            if (z2) {
                i3 = trackEditView.j;
            } else {
                i3 = trackEditView.k;
            }
            marginLayoutParams.rightMargin = -i3;
        }
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        trackEditView.LIZJ(i);
        trackEditView.b.setTrimable(z2);
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast != null) {
            NLESegment nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            if (nLESegmentLJJLIIIJILLIZJL != null && (resource = nLESegmentLJJLIIIJILLIZJL.getResource()) != null) {
                duration = resource.getDuration();
            } else {
                duration = 0;
            }
            trackEditView.o = C724850SOq.LIZ(duration);
            trackEditView.f13582m = C724850SOq.LIZ(nLESegmentVideoDynamicCast.getTimeClipStart());
            if (nLESegmentVideoDynamicCast.hasTimeClipEnd()) {
                iLIZ = C724850SOq.LIZ(nLESegmentVideoDynamicCast.getTimeClipEnd());
            } else {
                iLIZ = trackEditView.o;
            }
            trackEditView.n = Math.max(trackEditView.o - iLIZ, 0);
            Intrinsics.checkNotNullExpressionValue(trackEditView.getContext(), "getContext(...)");
            trackEditView.q = ((C0SW1.LIZJ(r1) - (trackEditView.j * 2)) - (trackEditView.l * 2)) / trackEditView.o;
            trackEditView.d.getLayoutParams().width = (int) ((trackEditView.f13582m * trackEditView.q) + trackEditView.r);
            trackEditView.e.getLayoutParams().width = (int) ((trackEditView.n * trackEditView.q) + trackEditView.r);
            trackEditView.b.requestLayout();
        }
        this.l = C724850SOq.LIZ(nLETrackSlot.LJIIJJI());
        this.f13584m = C724850SOq.LIZ(NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL()).getTimeClipStart());
        int i4 = getUiStates().getState().LIZJ;
        int iLIZ2 = C724850SOq.LIZ(nLETrackSlot.LJJLIIIJILLIZJL().getResource().getDuration());
        UnifyConsoleBar unifyConsoleBar2 = this.e;
        if (unifyConsoleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consoleBar");
        } else {
            unifyConsoleBar = unifyConsoleBar2;
        }
        unifyConsoleBar.setTotalTime(iLIZ2);
        LLJJL((i4 - this.l) + this.f13584m);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0118 A[PHI: r8
      0x0118: PHI (r8v6 java.lang.String) = (r8v3 java.lang.String), (r8v7 java.lang.String) binds: [B:56:0x0116, B:54:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014e A[PHI: r8
      0x014e: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v6 java.lang.String) binds: [B:56:0x0116, B:58:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL() {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene.LLJJJIL():void");
    }

    public final void LLJJL(int i) {
        LLJLIL(i);
        TrackEditView trackEditView = this.d;
        View view = null;
        if (trackEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
            trackEditView = null;
        }
        int i2 = (int) ((i * trackEditView.q) + trackEditView.r);
        UnifyTrimTimePlayHead unifyTrimTimePlayHead = this.g;
        if (unifyTrimTimePlayHead == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePlayHead");
            unifyTrimTimePlayHead = null;
        }
        float f = i2;
        UnifyTrimTimePlayHead unifyTrimTimePlayHead2 = this.g;
        if (unifyTrimTimePlayHead2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePlayHead");
            unifyTrimTimePlayHead2 = null;
        }
        unifyTrimTimePlayHead.setX(f - (unifyTrimTimePlayHead2.getWidth() / 2.0f));
        View view2 = this.h;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTipPopView");
            view2 = null;
        }
        View view3 = this.h;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTipPopView");
        } else {
            view = view3;
        }
        view2.setX(f - (view.getWidth() / 2.0f));
    }

    public final void LLJLIL(int i) {
        int i2 = i / 1000;
        String str = String.format(Locale.ENGLISH, "%02d:%02d.%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60), Integer.valueOf((i % 1000) / 10)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView = this.i;
        UnifyConsoleBar unifyConsoleBar = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTipText");
            textView = null;
        }
        textView.setText(str);
        UnifyConsoleBar unifyConsoleBar2 = this.e;
        if (unifyConsoleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consoleBar");
        } else {
            unifyConsoleBar = unifyConsoleBar2;
        }
        unifyConsoleBar.setCurrentTime(i);
    }

    public TrimEditPanelScene(ObjectContainer diContainer, boolean z2) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = z2;
        this.n = true;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 235));
        this.r = C680170QfM.LIZ(diContainer, VideoFrameCache.class);
        this.s = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13585t = C680170QfM.LIZ(diContainer, CreationData.class);
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(892));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(891));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jj_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._03y_res_0x7f0ab02e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TrackEditView trackEditView = (TrackEditView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = trackEditView;
        if (trackEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
            trackEditView = null;
        }
        trackEditView.setImportantForAccessibility(1);
        TrackEditView trackEditView2 = this.d;
        if (trackEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
            trackEditView2 = null;
        }
        try {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            string = activity.getResources().getString(R.string.__res_0x7f11b4f7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.tri6", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
            string = "轨道";
        }
        trackEditView2.setContentDescription(string);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3so_res_0x7f0ac14f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (UnifyConsoleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3sn_res_0x7f0ac14e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (UnifyConsoleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3s__res_0x7f0ac165);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3s9_res_0x7f0ac164);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3sq_res_0x7f0ac151);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3s8_res_0x7f0ac163);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.g = (UnifyTrimTimePlayHead) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3s__res_0x7f0ac166);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.o = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3sm_res_0x7f0ac14d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        TrackEditView trackEditView3 = this.d;
        if (trackEditView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
            trackEditView3 = null;
        }
        UnifyTrimTimePlayHead unifyTrimTimePlayHead = this.g;
        if (unifyTrimTimePlayHead == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePlayHead");
            unifyTrimTimePlayHead = null;
        }
        trackEditView3.setPlayHead(unifyTrimTimePlayHead);
        TrackEditView trackEditView4 = this.d;
        if (trackEditView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
            trackEditView4 = null;
        }
        View view2 = this.h;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTipPopView");
            view2 = null;
        }
        trackEditView4.setPlayHeadTip(view2);
        TrackEditView trackEditView5 = this.d;
        if (trackEditView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
            trackEditView5 = null;
        }
        trackEditView5.setCallBack(new InterfaceC2152408Op() { // from class: X.1EKB
            @Override // X.InterfaceC2152408Op
            public final void LIZJ() {
                this.LIZ.LLJJIJIL().LLLLLJLJLL(1);
            }

            @Override // X.InterfaceC2152408Op
            public final void LIZLLL() {
                this.LIZ.LLJJIJIL().LLLLLJLJLL(-1);
            }

            @Override // X.InterfaceC2152408Op
            public final void LJ() {
                this.LIZ.getUiActions().LJII.LIZJ();
            }

            @Override // X.InterfaceC2152408Op
            public final void LIZIZ(int i) {
                TrimEditPanelScene trimEditPanelScene = this.LIZ;
                trimEditPanelScene.getUiActions().LJII.LIZIZ((i + trimEditPanelScene.l) - trimEditPanelScene.f13584m);
            }

            @Override // X.InterfaceC2152408Op
            public final void LIZ(int i, int i2, boolean z2) {
                TrimEditPanelScene trimEditPanelScene = this.LIZ;
                trimEditPanelScene.f13584m = i;
                trimEditPanelScene.getUiActions().LJII.LIZ(i, i2, z2);
            }
        });
        LLJJIJIL().l = new InterfaceC675170QTo() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$2
            @Override // X.InterfaceC675170QTo
            public final void LIZ(C1EK9 holder, C1EK5 c1ek5) {
                C1EKE c1eke;
                C1EKA c1eka;
                C1EK9 c1ek9;
                C1EK9 c1ek92;
                long j;
                C1EK1 c1ek1;
                C1EK1 c1ek12;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (c1ek5 != null) {
                    c1eke = c1ek5.LIZJ;
                } else {
                    c1eke = null;
                }
                if ((c1eke instanceof C1EKA) && (c1eka = (C1EKA) c1eke) != null) {
                    TrimEditPanelScene trimEditPanelScene = this.LIZ;
                    UnifyVideoTrackAdapter unifyVideoTrackAdapterLLJJIJIL = trimEditPanelScene.LLJJIJIL();
                    RecyclerView recyclerView = trimEditPanelScene.c;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("trackRecyclerView");
                        recyclerView = null;
                    }
                    InterfaceC756950Tfu project = trimEditPanelScene.LLJJIJIIJIL().Ae();
                    boolean z2 = trimEditPanelScene.n;
                    unifyVideoTrackAdapterLLJJIJIL.getClass();
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(project, "project");
                    int adapterPosition = holder.getAdapterPosition();
                    Integer num = unifyVideoTrackAdapterLLJJIJIL.I;
                    int iIntValue = 0;
                    if (num != null && num.intValue() == adapterPosition && (unifyVideoTrackAdapterLLJJIJIL.o || !c1eka.LJ || project.LIZLLL())) {
                        unifyVideoTrackAdapterLLJJIJIL.LLLLLL(recyclerView, true);
                        unifyVideoTrackAdapterLLJJIJIL.w = UnifyVideoTrackAdapter.R;
                        recyclerView.setItemAnimator(null);
                        C1EK8 c1ek8 = unifyVideoTrackAdapterLLJJIJIL.f13591J;
                        if (c1ek8 != null) {
                            c1ek8.LIZLLL(4);
                        }
                        unifyVideoTrackAdapterLLJJIJIL.G.a = null;
                        Integer num2 = unifyVideoTrackAdapterLLJJIJIL.I;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                        unifyVideoTrackAdapterLLJJIJIL.notifyItemChanged(iIntValue, "border");
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(holder.getAdapterPosition() - 1);
                        if (viewHolderFindViewHolderForAdapterPosition instanceof C1EK9) {
                            c1ek9 = (C1EK9) viewHolderFindViewHolderForAdapterPosition;
                        } else {
                            c1ek9 = null;
                        }
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(holder.getAdapterPosition() + 1);
                        if (viewHolderFindViewHolderForAdapterPosition2 instanceof C1EK9) {
                            c1ek92 = (C1EK9) viewHolderFindViewHolderForAdapterPosition2;
                        } else {
                            c1ek92 = null;
                        }
                        if (z2) {
                            j = 240;
                        } else {
                            j = 0;
                        }
                        C1EK5 c1ek52 = holder.c;
                        float x2 = holder.itemView.getX();
                        float f = unifyVideoTrackAdapterLLJJIJIL.f13593t;
                        float f2 = unifyVideoTrackAdapterLLJJIJIL.s;
                        int i = unifyVideoTrackAdapterLLJJIJIL.u;
                        C1EK1 c1ek13 = new C1EK1(c1ek52, x2, f, f2, i, j);
                        float f3 = i + unifyVideoTrackAdapterLLJJIJIL.w;
                        if (c1ek9 != null) {
                            c1ek1 = new C1EK1(c1ek9.c, c1ek9.itemView.getX(), -f3, unifyVideoTrackAdapterLLJJIJIL.s, unifyVideoTrackAdapterLLJJIJIL.u, j);
                        } else {
                            c1ek1 = null;
                        }
                        if (c1ek92 != null) {
                            c1ek12 = new C1EK1(c1ek92.c, c1ek92.itemView.getX(), f3, unifyVideoTrackAdapterLLJJIJIL.s, unifyVideoTrackAdapterLLJJIJIL.u, j);
                        } else {
                            c1ek12 = null;
                        }
                        C1EK3 c1ek3 = unifyVideoTrackAdapterLLJJIJIL.C;
                        if (c1ek3 != null) {
                            c1ek3.LIZ(c1ek1, c1ek13, c1ek12, new AnimatorListenerAdapter(unifyVideoTrackAdapterLLJJIJIL, holder, c1eka, project) { // from class: X.1EK6
                                public DelegateAnimatorListener _d_p;
                                public final /* synthetic */ UnifyVideoTrackAdapter b;
                                public final /* synthetic */ C1EK9 c;
                                public final /* synthetic */ InterfaceC756950Tfu d;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    this.a.setVisibility(4);
                                    this.b.A = true;
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    int marginStart;
                                    LinearLayoutManager linearLayoutManager;
                                    ViewGroup.MarginLayoutParams marginLayoutParams;
                                    LinearLayoutManager linearLayoutManager2;
                                    long duration;
                                    NLEResourceNode resource;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    this.a.setVisibility(0);
                                    UnifyVideoTrackAdapter unifyVideoTrackAdapter = this.b;
                                    if (unifyVideoTrackAdapter.B) {
                                        RecyclerView recyclerView2 = this.a;
                                        C1EK9 c1ek93 = this.c;
                                        List<InterfaceC741680SwN> listLJJIJLIJ = this.d.LJJIJLIJ();
                                        int adapterPosition2 = c1ek93.getAdapterPosition();
                                        ((ArrayList) unifyVideoTrackAdapter.a).clear();
                                        Iterator<T> it = listLJJIJLIJ.iterator();
                                        while (it.hasNext()) {
                                            ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((InterfaceC741680SwN) it.next()).getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIJ();
                                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                                            Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                                            while (it2.hasNext()) {
                                                NLETrackSlot next = it2.next();
                                                NLESegment nLESegmentLJJLIIIJILLIZJL = next.LJJLIIIJILLIZJL();
                                                if (nLESegmentLJJLIIIJILLIZJL != null && (resource = nLESegmentLJJLIIIJILLIZJL.getResource()) != null) {
                                                    duration = resource.getDuration();
                                                } else {
                                                    duration = 0;
                                                }
                                                int iLIZ = C724850SOq.LIZ(duration);
                                                NLETrackSlot nLETrackSlotLJJJJL = NLETrackSlot.LJJJJL(next.deepClone());
                                                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJJJL.LJJLIIIJILLIZJL());
                                                if (nLESegmentVideoDynamicCast != null) {
                                                    nLESegmentVideoDynamicCast.setTimeClipStart(0L);
                                                    nLESegmentVideoDynamicCast.setTimeClipEnd(C724850SOq.LIZIZ(iLIZ));
                                                }
                                                Intrinsics.checkNotNull(nLETrackSlotLJJJJL);
                                                C1EKA c1ekaLLLLJI = NLEVideoTrackAdapter.LLLLJI(nLETrackSlotLJJJJL, new C1EKI(unifyVideoTrackAdapter.v, unifyVideoTrackAdapter.r, iLIZ / 8.0f));
                                                if (c1ekaLLLLJI != null) {
                                                    ((ArrayList) unifyVideoTrackAdapter.a).add(c1ekaLLLLJI);
                                                }
                                            }
                                        }
                                        unifyVideoTrackAdapter.notifyDataSetChanged();
                                        if (adapterPosition2 >= 0) {
                                            Iterator it3 = ((ArrayList) unifyVideoTrackAdapter.a).subList(0, adapterPosition2).iterator();
                                            int size = 0;
                                            while (it3.hasNext()) {
                                                size += ((C1EKA) it3.next()).LJI.size();
                                            }
                                            if (size != 0) {
                                                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                                                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                                                    linearLayoutManager2.scrollToPositionWithOffset(size, unifyVideoTrackAdapter.f13593t);
                                                }
                                            } else {
                                                ViewGroup.LayoutParams layoutParams = c1ek93.itemView.getLayoutParams();
                                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                                    marginStart = marginLayoutParams.getMarginStart();
                                                } else {
                                                    marginStart = 0;
                                                }
                                                int i2 = marginStart - unifyVideoTrackAdapter.f13593t;
                                                RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                                                if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                                                    linearLayoutManager.scrollToPositionWithOffset(size, -i2);
                                                }
                                            }
                                        }
                                        unifyVideoTrackAdapter.LLLLLIL();
                                    }
                                    C1EK3 c1ek32 = this.b.C;
                                    if (c1ek32 != null) {
                                        c1ek32.LIZIZ();
                                    }
                                    this.b.A = false;
                                }

                                {
                                    this.d = project;
                                }
                            });
                        }
                        C1EK8 c1ek82 = unifyVideoTrackAdapterLLJJIJIL.f13591J;
                        if (c1ek82 != null) {
                            c1ek82.LJIIIIZZ(c1ek13);
                        }
                        iIntValue = 1;
                    }
                    if (!trimEditPanelScene.n) {
                        trimEditPanelScene.LLJJIJIL().L = new ALambdaS880S0100000_49(trimEditPanelScene, 232);
                    }
                    boolean z3 = trimEditPanelScene.n;
                    if (iIntValue != 0) {
                        trimEditPanelScene.getUiActions().LJFF.invoke(Boolean.valueOf(z3));
                    } else {
                        trimEditPanelScene.getUiActions().LIZIZ.invoke(Integer.valueOf(holder.getAdapterPosition()), Boolean.valueOf(z3), "trim onItemClick");
                    }
                }
            }
        };
        ImageView imageView = this.o;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addButton");
            imageView = null;
        }
        C1373670lk2.LIZLLL(imageView, new ALambdaS880S0100000_49(this, 234));
        LLJJIJIL().f13591J = new C1EK8() { // from class: X.1EJv
            @Override // X.C1EK8
            public final void onClick() {
                this.LIZ.LLJJJIL();
            }

            @Override // X.C1EK8
            public final void LIZIZ() {
                this.LIZ.getUiActions().LJIIIZ.invoke();
            }

            @Override // X.C1EK8
            public final void LJ() {
                this.LIZ.getUiActions().LJI.invoke();
            }

            @Override // X.C1EK8
            public final void LJII() {
                TrackEditView trackEditView6 = this.LIZ.d;
                if (trackEditView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
                    trackEditView6 = null;
                }
                trackEditView6.f13583t = true;
                Iterator<View> it = ViewGroupKt.getChildren(trackEditView6).iterator();
                while (it.hasNext()) {
                    it.next().setVisibility(4);
                }
                trackEditView6.LIZJ(4);
                trackEditView6.f.setVisibility(0);
            }

            @Override // X.C1EK8
            public final void onScrollFinish() {
                TrackEditView trackEditView6 = this.LIZ.d;
                if (trackEditView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
                    trackEditView6 = null;
                }
                if (trackEditView6.f13583t) {
                    trackEditView6.f13583t = false;
                    for (View view3 : ViewGroupKt.getChildren(trackEditView6)) {
                        view3.setVisibility(0);
                        view3.setAlpha(1.0f);
                    }
                    trackEditView6.LIZJ(0);
                    trackEditView6.f.setVisibility(4);
                    View view4 = trackEditView6.g;
                    if (view4 != null) {
                        view4.setAlpha(0.0f);
                    }
                    trackEditView6.b.setAlpha(0.0f);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(240L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(trackEditView6, 22));
                    valueAnimatorOfFloat.start();
                }
            }

            @Override // X.C1EK8
            public final void LIZ(int i) {
                this.LIZ.getUiActions().LJIIIIZZ.invoke(Integer.valueOf(i));
            }

            @Override // X.C1EK8
            public final void LIZLLL(int i) {
                View view3 = null;
                if (!this.LIZ.getUiStates().getState().LJ) {
                    View view4 = this.LIZ.p;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("addRoot");
                    } else {
                        view3 = view4;
                    }
                    view3.setVisibility(4);
                    return;
                }
                View view5 = this.LIZ.p;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addRoot");
                } else {
                    view3 = view5;
                }
                view3.setVisibility(i);
            }

            @Override // X.C1EK8
            public final void LJIIIIZZ(final C1EK1 centerData) {
                Intrinsics.checkNotNullParameter(centerData, "centerData");
                TrackEditView trackEditView6 = this.LIZ.d;
                if (trackEditView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
                    trackEditView6 = null;
                }
                trackEditView6.getClass();
                trackEditView6.setVisibility(0);
                trackEditView6.f.setVisibility(4);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(centerData.LJFF);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(trackEditView6, 23));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07nx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }
                });
                valueAnimatorOfFloat.start();
                trackEditView6.b.setVisibility(4);
                final C2283581EJt c2283581EJt = trackEditView6.c;
                c2283581EJt.getClass();
                c2283581EJt.LIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1EJu
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(final View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view3.removeOnLayoutChangeListener(this);
                        final float x2 = view3.getX();
                        final int width = view3.getWidth();
                        float f = centerData.LIZIZ;
                        float f2 = c2283581EJt.LIZJ;
                        final float f3 = f - f2;
                        final float f4 = r0.LIZIZ + (2 * f2);
                        final ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        final C2283581EJt c2283581EJt2 = c2283581EJt;
                        final C1EK1 c1ek1 = centerData;
                        C501510Jes.LIZ(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.ClipViewAnimHelper$openClipViewAnim$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                view3.setVisibility(0);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new RelativeLayout.LayoutParams(0, view3.getHeight()));
                                view3.setTranslationX(f3);
                                C2283581EJt c2283581EJt3 = c2283581EJt2;
                                View view4 = view3;
                                float f5 = f4;
                                c2283581EJt3.getClass();
                                C2283581EJt.LIZ(f5, view4);
                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                C1EK1 c1ek12 = c1ek1;
                                final C2283581EJt c2283581EJt4 = c2283581EJt2;
                                final float f6 = f3;
                                final float f7 = x2;
                                final float f8 = f4;
                                final int i9 = width;
                                final ViewGroup.LayoutParams layoutParams2 = layoutParams;
                                valueAnimatorOfFloat2.setDuration(c1ek12.LJFF);
                                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1EJr
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator va) {
                                        Intrinsics.checkNotNullParameter(va, "va");
                                        Object animatedValue = va.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        float fFloatValue = ((Float) animatedValue).floatValue();
                                        c2283581EJt4.LIZ.setHandleAlpha(fFloatValue);
                                        UnifyTrimTrackClipView unifyTrimTrackClipView = c2283581EJt4.LIZ;
                                        float f9 = f6;
                                        unifyTrimTrackClipView.setTranslationX(f9 + ((f7 - f9) * fFloatValue));
                                        UnifyTrimTrackClipView unifyTrimTrackClipView2 = c2283581EJt4.LIZ;
                                        float f10 = f8;
                                        C2283581EJt.LIZ(f10 + ((i9 - f10) * fFloatValue), unifyTrimTrackClipView2);
                                    }
                                });
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.1EJq
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        c2283581EJt4.LIZ.setTouchable(false);
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        c2283581EJt4.LIZ.setTouchable(true);
                                        c2283581EJt4.LIZ.setTranslationX(0.0f);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2283581EJt4.LIZ, layoutParams2);
                                    }
                                });
                                valueAnimatorOfFloat2.start();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
            }

            @Override // X.C1EK8
            public final void LJI(C1EK1 centerData) {
                Intrinsics.checkNotNullParameter(centerData, "centerData");
                final TrackEditView trackEditView6 = this.LIZ.d;
                if (trackEditView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackEditView");
                    trackEditView6 = null;
                }
                trackEditView6.getClass();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(centerData.LJFF);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(trackEditView6, 21));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1EJw
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        trackEditView6.setVisibility(4);
                    }
                });
                valueAnimatorOfFloat.start();
                final C2283581EJt c2283581EJt = trackEditView6.c;
                c2283581EJt.getClass();
                float f = centerData.LIZJ;
                float f2 = c2283581EJt.LIZJ;
                final float f3 = f - f2;
                final float f4 = c2283581EJt.LIZIZ + (2 * f2);
                UnifyTrimTrackClipView unifyTrimTrackClipView = c2283581EJt.LIZ;
                final float x2 = unifyTrimTrackClipView.getX();
                final float width = unifyTrimTrackClipView.getWidth();
                final ViewGroup.LayoutParams layoutParams = unifyTrimTrackClipView.getLayoutParams();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(unifyTrimTrackClipView, new RelativeLayout.LayoutParams(0, unifyTrimTrackClipView.getHeight()));
                unifyTrimTrackClipView.setTranslationX(x2);
                C2283581EJt.LIZ(width, unifyTrimTrackClipView);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(centerData.LJFF);
                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1EJs
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator va) {
                        Intrinsics.checkNotNullParameter(va, "va");
                        Object animatedValue = va.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        c2283581EJt.LIZ.setHandleAlpha(1 - fFloatValue);
                        UnifyTrimTrackClipView unifyTrimTrackClipView2 = c2283581EJt.LIZ;
                        float f5 = x2;
                        unifyTrimTrackClipView2.setTranslationX(f5 + ((f3 - f5) * fFloatValue));
                        UnifyTrimTrackClipView unifyTrimTrackClipView3 = c2283581EJt.LIZ;
                        float f6 = width;
                        C2283581EJt.LIZ(f6 + ((f4 - f6) * fFloatValue), unifyTrimTrackClipView3);
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.1EJp
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c2283581EJt.LIZ.setTouchable(false);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c2283581EJt.LIZ.setTouchable(true);
                        c2283581EJt.LIZ.setTranslationX(0.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2283581EJt.LIZ, layoutParams);
                        c2283581EJt.LIZ.setVisibility(4);
                    }
                });
                valueAnimatorOfFloat2.start();
            }

            @Override // X.C1EK8
            public final void LJFF(int i, C1EKA selectItem) {
                Intrinsics.checkNotNullParameter(selectItem, "selectItem");
                this.LIZ.getUiActions().LIZIZ.invoke(Integer.valueOf(i), Boolean.FALSE, "trim autoScrollTo");
            }

            @Override // X.C1EK8
            public final void LIZJ(int i, int i2, C1EKA slotItemData) {
                Intrinsics.checkNotNullParameter(slotItemData, "slotItemData");
                this.LIZ.getUiActions().LIZJ.invoke(Integer.valueOf(i), Integer.valueOf(i2));
                this.LIZ.getUiActions().LIZIZ.invoke(Integer.valueOf(i2), Boolean.FALSE, "trim onSwapIndex");
            }
        };
        UnifyConsoleBar unifyConsoleBar = this.e;
        if (unifyConsoleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consoleBar");
            unifyConsoleBar = null;
        }
        unifyConsoleBar.setListener(new C06RD() { // from class: X.1EKC
            @Override // X.C06RD
            public final void LIZIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LIZ.LLJJJIL();
            }

            @Override // X.C06RD
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LIZ.getUiActions().LIZLLL.invoke();
            }
        });
        UnifyConsoleBar unifyConsoleBar2 = this.f;
        if (unifyConsoleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adjustConsoleBar");
            unifyConsoleBar2 = null;
        }
        unifyConsoleBar2.setListener(new C06RD() { // from class: X.1EKD
            @Override // X.C06RD
            public final void LIZIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C06RD
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LIZ.getUiActions().LIZLLL.invoke();
            }
        });
        UnifyTrimTimePlayHead unifyTrimTimePlayHead2 = this.g;
        if (unifyTrimTimePlayHead2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePlayHead");
            unifyTrimTimePlayHead2 = null;
        }
        unifyTrimTimePlayHead2.setOnMoveDownListener(new ALambdaS933S0100000_49(this, 278));
        UnifyTrimTimePlayHead unifyTrimTimePlayHead3 = this.g;
        if (unifyTrimTimePlayHead3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePlayHead");
            unifyTrimTimePlayHead3 = null;
        }
        unifyTrimTimePlayHead3.setOnMoveListener(new ALambdaS985S0100000_49(this, 19));
        UnifyTrimTimePlayHead unifyTrimTimePlayHead4 = this.g;
        if (unifyTrimTimePlayHead4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timePlayHead");
            unifyTrimTimePlayHead4 = null;
        }
        unifyTrimTimePlayHead4.setOnMoveUpListener(new ALambdaS933S0100000_49(this, 279));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZLLL;
            }
        }, null, new ALambdaS933S0100000_49(this, 263), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EKF) obj).LIZIZ);
            }
        }, null, new ALambdaS933S0100000_49(this, 264), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LIZ;
            }
        }, null, new ALambdaS933S0100000_49(this, 265), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LJIIJ;
            }
        }, null, new ALambdaS933S0100000_49(this, 266), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LJIILIIL;
            }
        }, null, new ALambdaS933S0100000_49(this, 267), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EKF) obj).LIZJ);
            }
        }, null, new ALambdaS933S0100000_49(this, 268), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LJIIJJI;
            }
        }, null, new ALambdaS933S0100000_49(this, 269), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS933S0100000_49(this, 270), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LJIIIZ;
            }
        }, null, new ALambdaS933S0100000_49(this, 271), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EKF) obj).LJIIZILJ);
            }
        }, null, new ALambdaS933S0100000_49(this, 272), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$30
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EKF) obj).LJIILLIIL);
            }
        }, null, new ALambdaS933S0100000_49(this, 273), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$32
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EKF) obj).LJFF);
            }
        }, null, new ALambdaS933S0100000_49(this, 274), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$34
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EKF) obj).LJI);
            }
        }, null, new ALambdaS933S0100000_49(this, 275), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$36
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EKF) obj).LJII);
            }
        }, null, new ALambdaS933S0100000_49(this, 276), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene$initStateAndAction$38
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EKF) obj).LJIILL;
            }
        }, null, new ALambdaS933S0100000_49(this, 277), 2, null);
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            C0SYK.LIZIZ(applicationContext);
        }
        new LinearLayoutManager(requireSceneContext()).setOrientation(0);
        UnifyVideoTrackAdapter unifyVideoTrackAdapterLLJJIJIL = LLJJIJIL();
        C680150QfK c680150QfK = this.r;
        KProperty<?>[] kPropertyArr = x;
        VideoFrameCache frameCache = (VideoFrameCache) c680150QfK.getValue(this, kPropertyArr[0]);
        unifyVideoTrackAdapterLLJJIJIL.getClass();
        Intrinsics.checkNotNullParameter(frameCache, "frameCache");
        unifyVideoTrackAdapterLLJJIJIL.e = frameCache;
        frameCache.LIZIZ(unifyVideoTrackAdapterLLJJIJIL);
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackRecyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(LLJJIJIL());
        recyclerView.setHasFixedSize(true);
        recyclerView.setBackground(null);
        recyclerView.setItemAnimator(null);
        LLJJIJIL().E = getUiStates().getState().LJ;
        LLJJIJIL().LLLLLLLLLL(LLJJIJIIJIL().Ae().LJJIJLIJ());
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.h6__res_0x7f0a3880);
        UnifyVideoTrackAdapter unifyVideoTrackAdapterLLJJIJIL2 = LLJJIJIL();
        Intrinsics.checkNotNull(viewGroup);
        unifyVideoTrackAdapterLLJJIJIL2.C = new C1EK3(viewGroup, (VideoFrameCache) this.r.getValue(this, kPropertyArr[0]), y, z, LLJJIJIL().v);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eb5, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
