package com.bytedance.locallife.aweme.groupon.guesslike.view.component;

import X.C085A;
import X.C0UPP;
import X.C0XNL;
import X.C1009520cGh;
import X.C1870200yet;
import X.C1910490zhs;
import X.C404360FmZ;
import X.C831750WdG;
import X.C978530bSi;
import X.C991430bnW;
import X.C992170boi;
import X.C995950buo;
import X.C996060buz;
import X.C996070bv0;
import X.C996100bv3;
import X.C996260bvJ;
import X.C996270bvK;
import X.C996570bvo;
import X.InterfaceC1001280c3P;
import X.InterfaceC996420bvZ;
import X.InterfaceC996620bvt;
import X.RunnableC996160bv9;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.TempoViewModel;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class TempoComponentView extends BaseComponentView<TempoViewModel> implements InterfaceC996420bvZ {
    public static boolean M;
    public static final float N;
    public C996570bvo A;
    public GuessLikeLynxCard B;
    public final C1870200yet C;
    public boolean D;
    public boolean E;
    public TempoViewModel F;
    public final FrameLayout G;
    public final FrameLayout H;
    public C996260bvJ I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7963J;
    public final C996270bvK K;
    public int L;

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJJIJIL() {
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIJL() {
        super.LJJIJL();
    }

    public final C1870200yet getEngine() {
        return this.C;
    }

    static {
        float fLIZ;
        if (NearbyLargeFontModeCompat.LIZ()) {
            fLIZ = C831750WdG.LIZ();
        } else {
            fLIZ = 1.0f;
        }
        N = fLIZ;
    }

    @Override // X.InterfaceC996420bvZ
    public final Map<String, String> LIZ() {
        TempoViewModel tempModel = getTempModel();
        return tempModel.LIZ.LIZJ(tempModel);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJIIJJI() {
        if ((this.L & 3) == 3) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJIILIIL() {
        if (this.A == null) {
            return false;
        }
        return !r0.LJII.LIZIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final C404360FmZ LJIILLIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTempModel().LJJIII);
        sb.append('_');
        sb.append(getTempModel().LJJIIJ);
        String strRelease = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("position", String.valueOf(getHolderPosition()));
        return new C404360FmZ(strRelease, linkedHashMap, 0L, 4);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final Map<String, String> LJIIZILJ() {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("tech_type", "tempo");
        String str = getTempModel().LJJIIJ;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("bundle", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void LJJIJLIJ() {
        ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 153);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            aLambdaS854S0100000_23.invoke();
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        ALambdaS854S0100000_23 aLambdaS854S0100000_232 = new ALambdaS854S0100000_23((Function0) aLambdaS854S0100000_23, 152);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aLambdaS854S0100000_232);
    }

    public final void LJJIL() {
        if (LJIIJJI() && getHeightInfo() != null) {
            if (this.s != null) {
                this.s = null;
                if (getContentHeight() != getMeasuredHeight()) {
                    TimonTransmit.android_view_View_post(this, new RunnableC996160bv9(this));
                }
            }
            requestLayout();
        }
    }

    public final void LJJJIL() {
        Runnable runnable = new Runnable() { // from class: X.0bux
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final GuessLikeRecyclerView guessLikeRecyclerView = this.a.getGuessLikeContext().a.getGuessLikeRecyclerView();
                    if (guessLikeRecyclerView != null) {
                        final TempoComponentView tempoComponentView = this.a;
                        if (!guessLikeRecyclerView.isComputingLayout() && guessLikeRecyclerView.getScrollState() == 0) {
                            RecyclerView.Adapter adapter = guessLikeRecyclerView.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemChanged(tempoComponentView.getHolderPosition(), "payload_lynx_card_size_change");
                            }
                            guessLikeRecyclerView.invalidateItemDecorations();
                            return;
                        }
                        TimonTransmit.android_view_View_post(guessLikeRecyclerView, new Runnable() { // from class: X.0bv7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView.Adapter adapter2 = guessLikeRecyclerView.getAdapter();
                                if (adapter2 != null) {
                                    adapter2.notifyItemChanged(tempoComponentView.getHolderPosition(), "payload_lynx_card_size_change");
                                }
                                guessLikeRecyclerView.invalidateItemDecorations();
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.TempoComponentView$refreshRecyclerViewSpan$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
        };
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            runnable.run();
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(runnable, 154);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aLambdaS854S0100000_23);
    }

    public final void LJJJ() {
        if (this.A == null) {
            C996570bvo c996570bvo = new C996570bvo(this.C, getGuessLikeContext().f2771m);
            this.A = c996570bvo;
            c996570bvo.LIZIZ = new ALambdaS960S0100000_23(this, 8);
            C995950buo eventChainMonitorEvent$nearby_release = getEventChainMonitorEvent$nearby_release();
            if (eventChainMonitorEvent$nearby_release != null) {
                eventChainMonitorEvent$nearby_release.LIZJ();
            }
            C996570bvo c996570bvo2 = this.A;
            C996570bvo c996570bvo3 = null;
            if (c996570bvo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tempoCard");
                c996570bvo2 = null;
            }
            c996570bvo2.LIZJ("lifemall_lynx_dispatch_action", new ALambdaS907S0100000_23(this, 170));
            C996570bvo c996570bvo4 = this.A;
            if (c996570bvo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tempoCard");
            } else {
                c996570bvo3 = c996570bvo4;
            }
            c996570bvo3.LIZJ("lifemall_lynx_subscribe_action", new ALambdaS907S0100000_23(this, 171));
        }
    }

    public static C996060buz LJJIZ(TempoViewModel tempoViewModel) {
        int iHashCode;
        float f = N;
        String str = tempoViewModel.LJJII;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C996060buz(f, String.valueOf(iHashCode), 2035);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView, X.C835220Wir, com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.TempoComponentView", "com_bytedance_locallife_aweme_groupon_guesslike_view_component_TempoComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJJIIZ(C992170boi vm) throws JSONException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (!(vm instanceof TempoViewModel)) {
            return false;
        }
        LJJJ();
        TempoViewModel tempoViewModel = (TempoViewModel) vm;
        String str = tempoViewModel.LJJI;
        boolean z3 = true;
        if (str != null) {
            C996570bvo c996570bvo = this.A;
            TempoView tempoView = null;
            if (c996570bvo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tempoCard");
                c996570bvo = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Map<String, ? extends Object> data = tempoViewModel.LJJJJIZL();
            C996060buz c996060buzLJJIZ = LJJIZ(tempoViewModel);
            c996060buzLJJIZ.LJ = true;
            C996270bvK loadListener = this.K;
            c996570bvo.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(loadListener, "loadListener");
            c996570bvo.LIZJ = loadListener;
            c996570bvo.LIZIZ(context);
            TempoView tempoView2 = c996570bvo.LJFF;
            if (tempoView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tempoView");
            } else {
                tempoView = tempoView2;
            }
            C996070bv0 c996070bv0 = new C996070bv0(c996060buzLJJIZ.LIZ, c996060buzLJJIZ.LIZIZ, c996060buzLJJIZ.LIZJ, c996060buzLJJIZ.LIZLLL, c996060buzLJJIZ.LJ, c996060buzLJJIZ.LJFF, c996060buzLJJIZ.LJI, c996060buzLJJIZ.LJII, c996060buzLJJIZ.LJIIIIZZ, c996060buzLJJIZ.LJIIIZ);
            z3 = true;
            if (c996570bvo.LJI.LIZ().LIZIZ() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            tempoView.LJIIJJI(str, data, MapsKt__MapsKt.emptyMap(), c996070bv0, new C996100bv3(null, null, null, null, null, z2, 479));
            z = false;
        } else {
            z = false;
        }
        LJJJJI(tempoViewModel, z, z, z3);
        setPrerender(z3);
        this.F = tempoViewModel;
        LJJIJLIJ();
        return z3;
    }

    public final void LJJJI(int i) {
        float fLIZIZ;
        Integer numLIZLLL;
        Integer numLIZLLL2;
        if (getTempModel().LJJIL != -1) {
            this.s = new C0UPP(getHolderPosition(), BaseComponentView.Type.CACHE, getTempModel().LJJIL, 1);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position:");
        sb.append(getHolderPosition());
        sb.append(" mockHeight,使用服务端预设高度:");
        C1910490zhs style = getStyle();
        int iIntValue = 295;
        if (style != null && (numLIZLLL2 = style.LIZLLL()) != null) {
            fLIZIZ = C085A.LIZIZ(numLIZLLL2.intValue());
        } else {
            fLIZIZ = C085A.LIZIZ(295);
        }
        sb.append((int) fLIZIZ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        int holderPosition = getHolderPosition();
        BaseComponentView.Type type = BaseComponentView.Type.PRESET;
        C1910490zhs style2 = getStyle();
        if (style2 != null && (numLIZLLL = style2.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        }
        this.s = new C0UPP(holderPosition, type, (int) C085A.LIZIZ(iIntValue), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0  */
    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(java.util.List<java.lang.Object> r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.LJJ(java.util.List):void");
    }

    public final void LJJJJ(String eventName, Map<String, ? extends Object> msg) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C996570bvo c996570bvo = this.A;
        if (c996570bvo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tempoCard");
            c996570bvo = null;
        }
        c996570bvo.getClass();
        c996570bvo.LJII.LIZIZ(eventName, msg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0bvK] */
    public TempoComponentView(Context context, final C991430bnW guessLikeContext) {
        super(context, guessLikeContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.C = (C1870200yet) guessLikeContext.j.LIZIZ.getValue();
        this.I = new C996260bvJ();
        this.f7963J = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.G = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(frameLayout);
        linearLayout.addView(frameLayout2);
        addView(linearLayout);
        setOnClickListener(new ALambdaS854S0100000_23(this, 149));
        if (guessLikeContext.LIZLLL()) {
            setOnLongClickListener(new Function4<Float, Float, Float, Float, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
                @Override // kotlin.jvm.functions.Function4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Float r7, java.lang.Float r8, java.lang.Float r9, java.lang.Float r10) {
                    /*
                        r6 = this;
                        java.lang.Number r7 = (java.lang.Number) r7
                        r7.floatValue()
                        java.lang.Number r8 = (java.lang.Number) r8
                        float r3 = r8.floatValue()
                        java.lang.Number r9 = (java.lang.Number) r9
                        r9.floatValue()
                        java.lang.Number r10 = (java.lang.Number) r10
                        r10.floatValue()
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r1 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        X.0bvo r0 = r1.A
                        if (r0 == 0) goto L63
                        android.widget.FrameLayout r2 = r1.G
                        android.widget.FrameLayout r5 = r1.H
                        r4 = 0
                        if (r5 == 0) goto L87
                        int r0 = r5.getHeight()
                        if (r0 <= 0) goto L87
                        int r1 = r5.getHeight()
                        r0 = 5
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(r0)
                        int r1 = r1 + r0
                    L36:
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r0 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        X.0boi r0 = r0.getTempModel()
                        boolean r0 = r0.LJIIIZ
                        if (r0 != 0) goto L78
                        if (r2 == 0) goto L7f
                        int r0 = r2.getHeight()
                    L46:
                        float r1 = (float) r0
                        int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r1 <= 0) goto L66
                        if (r5 == 0) goto L66
                        X.0bnW r0 = r3
                        X.0bn2 r4 = r0.i
                        if (r4 == 0) goto L63
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r0 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        X.0boi r3 = r0.getTempModel()
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r2 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        r1 = 1
                        int r0 = r5.getHeight()
                        r4.LIZJ(r3, r2, r1, r0)
                    L63:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L66:
                        X.0bnW r1 = r3
                        X.0bn2 r3 = r1.i
                        if (r3 == 0) goto L63
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r1 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        X.0boi r2 = r1.getTempModel()
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r1 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        r3.LIZJ(r2, r1, r4, r0)
                        goto L63
                    L78:
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r0 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        int r0 = r0.getHeight()
                        goto L85
                    L7f:
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView r0 = com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.this
                        int r0 = r0.getHeight()
                    L85:
                        int r0 = r0 - r1
                        goto L46
                    L87:
                        r1 = 0
                        goto L36
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView.AnonymousClass3.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
        }
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0bvD
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i8 - i6;
                int i10 = i4 - i2;
                if (this.a.getTempModel().LJJIL != i10) {
                    this.a.getTempModel().LJJIL = i10;
                }
                if (i9 != 0 && i10 != i9) {
                    TempoComponentView tempoComponentView = this.a;
                    if (tempoComponentView.E) {
                        tempoComponentView.E = false;
                        tempoComponentView.LJJJIL();
                    }
                }
            }
        });
        this.K = new InterfaceC996620bvt() { // from class: X.0bvK
            @Override // X.InterfaceC996620bvt
            public final void LIZIZ(C0CVD loadResult) {
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                final TempoComponentView tempoComponentView = this.LIZ;
                TimonTransmit.android_view_View_post(tempoComponentView, new Runnable() { // from class: X.0bvP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TempoComponentView tempoComponentView2 = tempoComponentView;
                        tempoComponentView2.L |= 1;
                        tempoComponentView2.LJJIL();
                    }
                });
            }

            @Override // X.InterfaceC996620bvt
            public final void LIZJ(String str, C0CVD loadResult, JSONObject metricsInfo) {
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
            }

            @Override // X.InterfaceC996620bvt
            public final void LIZ(String str, C0CVD loadResult, JSONObject metricsInfo) {
                boolean z;
                boolean z2;
                C991430bnW c991430bnW;
                InterfaceC985750beM interfaceC985750beM;
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                final TempoComponentView tempoComponentView = this.LIZ;
                TimonTransmit.android_view_View_post(tempoComponentView, new Runnable() { // from class: X.0bvO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TempoComponentView tempoComponentView2 = tempoComponentView;
                        tempoComponentView2.L |= 1;
                        tempoComponentView2.LJJIL();
                    }
                });
                TempoComponentView tempoComponentView2 = this.LIZ;
                boolean z3 = tempoComponentView2.f7963J;
                tempoComponentView2.f7963J = false;
                C977190bQY c977190bQY = guessLikeContext.u;
                if (c977190bQY != null && (c991430bnW = c977190bQY.LIZJ) != null && (interfaceC985750beM = c991430bnW.h) != null && !interfaceC985750beM.no()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C996260bvJ c996260bvJ = this.LIZ.I;
                    if (c996260bvJ != null) {
                        try {
                            c996260bvJ.LIZIZ = metricsInfo.optLong("viewtree_finish_timestamps");
                            c996260bvJ.LIZJ = metricsInfo.optLong("draw_end_timestamps");
                            c996260bvJ.LIZLLL = metricsInfo.optLong("prototree_finish_timestamps") - metricsInfo.optLong("resource_finish_timestamps");
                            c996260bvJ.LJ = metricsInfo.optLong("stretchtree_finish_timestamps") - metricsInfo.optLong("prototree_finish_timestamps");
                            c996260bvJ.LJFF = metricsInfo.optLong("viewtree_finish_timestamps") - metricsInfo.optLong("stretchtree_finish_timestamps");
                            C1001680c43.LIZIZ(c996260bvJ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("expression_cost", String.valueOf(metricsInfo.optLong("expression_cost")))));
                            C1001680c43.LIZIZ(c996260bvJ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("expression_count", String.valueOf(metricsInfo.optLong("expression_count")))));
                            C1001680c43.LIZIZ(c996260bvJ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_first_load", String.valueOf(z3))));
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.tem1.TempoPerfInfo", "fillMetrics", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    C996260bvJ c996260bvJ2 = this.LIZ.I;
                    if (c996260bvJ2 != null) {
                        C1001680c43.LIZ(c996260bvJ2);
                    }
                    this.LIZ.I = null;
                    z2 = true;
                } else {
                    z2 = false;
                }
                TempoComponentView tempoComponentView3 = this.LIZ;
                try {
                    JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(metricsInfo));
                    jSONObject.put("is_fulllink_fmp_finish", z2);
                    if (tempoComponentView3.p != 0) {
                        jSONObject.put("is_cache", tempoComponentView3.getTempModel().LJIIJJI);
                        jSONObject.put("position", tempoComponentView3.getHolderPosition());
                        jSONObject.put("is_first_load", z3);
                    }
                    C1002310c54.LIZLLL("life_feed_tempo2_load_performance_tech", jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.v.com3.TempoComponentView$loadListener$1", "ofirscr", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        };
        this.L = 3;
    }

    public final void LJJJJI(TempoViewModel tempoViewModel, boolean z, boolean z2, final boolean z3) throws JSONException {
        boolean z4;
        String str;
        String racSchema;
        JSONObject jSONObject;
        GuessLikeControlInfo controlInfo;
        String str2;
        this.L |= 2;
        if (tempoViewModel.LJJIJIIJI != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("position:");
            sb.append(getHolderPosition());
            sb.append(" 有点后推数据 ");
            sb.append(z);
            sb.append(' ');
            sb.append(z2);
            sb.append(' ');
            TempoViewModel tempoViewModel2 = this.F;
            String str3 = tempoViewModel.LJJIJIIJI;
            if (tempoViewModel2 != null) {
                str = tempoViewModel2.LJJIJIIJI;
            } else {
                str = null;
            }
            sb.append(!Intrinsics.areEqual(str3, str));
            sb.append(',');
            sb.append(z3);
            sb.append(",view[");
            sb.append(hashCode());
            sb.append(']');
            StringBuilderCache.release(sb);
            if (!z && !z2) {
                TempoViewModel tempoViewModel3 = this.F;
                String str4 = tempoViewModel.LJJIJIIJI;
                if (tempoViewModel3 != null) {
                    str2 = tempoViewModel3.LJJIJIIJI;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str4, str2)) {
                    return;
                }
            }
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            if (this.B == null) {
                this.B = new GuessLikeLynxCard(getGuessLikeContext().f2771m);
            }
            GuessLikeLynxCard guessLikeLynxCard = this.B;
            if (guessLikeLynxCard != null) {
                guessLikeLynxCard.k = new InterfaceC1001280c3P() { // from class: X.0bvF
                    @Override // X.InterfaceC1001280c3P
                    public final void LJJJZ() {
                    }

                    @Override // X.InterfaceC1001280c3P
                    public final void onStartLoad() {
                    }

                    @Override // X.InterfaceC1001280c3P
                    public final void LJJL() {
                        TempoComponentView tempoComponentView = this.a;
                        FrameLayout frameLayout2 = tempoComponentView.H;
                        if (frameLayout2 != null) {
                            TimonTransmit.android_view_View_post(frameLayout2, new RunnableC996210bvE(tempoComponentView, z3));
                        }
                    }

                    @Override // X.InterfaceC1001280c3P
                    public final void onFirstScreen() {
                        TempoComponentView tempoComponentView = this.a;
                        FrameLayout frameLayout2 = tempoComponentView.H;
                        if (frameLayout2 != null) {
                            TimonTransmit.android_view_View_post(frameLayout2, new RunnableC996210bvE(tempoComponentView, z3));
                        }
                    }
                };
            }
            GuessLikeLynxCard guessLikeLynxCard2 = this.B;
            if (guessLikeLynxCard2 != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                GuessLikeCardData guessLikeCardData = (GuessLikeCardData) tempoViewModel.LJJIIZ.getValue();
                if (guessLikeCardData == null || (controlInfo = guessLikeCardData.getControlInfo()) == null || (racSchema = controlInfo.getRacSchema()) == null) {
                    racSchema = "aweme://lynxview/?channel=nearby_dual&bundle=pages/saas_product_card/template.js&dynamic=1&font_scale=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fnearby%2Fclient%2Fdual%2Fnearby_dual%2Fpages%2Fsaas_product_card%2Ftemplate.js";
                }
                Uri uri = Uri.parse(racSchema);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                TemplateData templateDataFromMap = TemplateData.fromMap(tempoViewModel.LJJJJIZL());
                String str5 = tempoViewModel.LJJIJIIJI;
                if (str5 != null && C1009520cGh.LIZ(str5)) {
                    try {
                        jSONObject = new JSONObject(str5);
                        if (tempoViewModel.LJJIJIIJIL) {
                            jSONObject.put("first_show", 1);
                            tempoViewModel.LJJIJIIJIL = false;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel", "grec2afcld", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                    templateDataFromMap.put("click_recommend_param", jSONObject);
                    templateDataFromMap.put("is_attach_tempo", Boolean.TRUE);
                    guessLikeLynxCard2.LJ(context, uri, templateDataFromMap, null);
                } else {
                    jSONObject = new JSONObject();
                    templateDataFromMap.put("click_recommend_param", jSONObject);
                    templateDataFromMap.put("is_attach_tempo", Boolean.TRUE);
                    guessLikeLynxCard2.LJ(context, uri, templateDataFromMap, null);
                }
            }
            ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 151);
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                aLambdaS854S0100000_23.invoke();
            } else {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                ALambdaS854S0100000_23 aLambdaS854S0100000_232 = new ALambdaS854S0100000_23((Function0) aLambdaS854S0100000_23, 150);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aLambdaS854S0100000_232);
            }
            if (!z3) {
                this.L &= 1;
            }
            M = true;
            return;
        }
        GuessLikeLynxCard guessLikeLynxCard3 = this.B;
        if (guessLikeLynxCard3 != null) {
            guessLikeLynxCard3.k = null;
        }
        FrameLayout frameLayout2 = this.H;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
    }
}
