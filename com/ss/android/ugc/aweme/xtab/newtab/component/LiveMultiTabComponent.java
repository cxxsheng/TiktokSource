package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C0APH;
import X.C1621630sBy;
import X.C1690660tzJ;
import X.C374220Ef3;
import X.C932000aFf;
import X.C932080aFn;
import X.C932210aG0;
import X.C933160aHX;
import X.C933440aHz;
import X.InterfaceC931920aFX;
import X.InterfaceC932060aFl;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperimentEnhanced;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveMultiTabScene;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes16.dex */
public final class LiveMultiTabComponent extends AbstractC933230aHe {
    public final InterfaceC931920aFX c;
    public final String d;
    public FrameLayout e;
    public FrameLayout f;
    public final int g;
    public LiveChannelMultiTabView h;
    public final List<C0APH> i;
    public boolean j;

    @Override // X.AbstractC933230aHe
    public final void onDestroy() {
        C932080aFn c932080aFn;
        LiveChannelMultiTabView liveChannelMultiTabView = this.h;
        if (liveChannelMultiTabView != null && (c932080aFn = liveChannelMultiTabView.g) != null) {
            c932080aFn.dispose();
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onStart() {
        C933440aHz c933440aHzLIZJ;
        if (LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJFF() && (c933440aHzLIZJ = LIZJ()) != null) {
            c933440aHzLIZJ.withState(new ALambdaS906S0100000_22(this, 707));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMultiTabComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        this.d = "LiveMultiTabComponent";
        this.g = C1621630sBy.LIZJ(16.0f);
        this.i = new ArrayList();
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        boolean zBooleanValue;
        C933440aHz c933440aHzLIZJ;
        LiveChannelMultiTabView liveChannelMultiTabView;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (C932210aG0.LIZIZ(zBooleanValue) && (liveChannelMultiTabView = this.h) != null) {
            liveChannelMultiTabView.LIZLLL();
        }
        if (LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJFF() && (c933440aHzLIZJ = LIZJ()) != null) {
            c933440aHzLIZJ.withState(new ALambdaS906S0100000_22(this, 707));
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_n_res_0x7f0a6601);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o9l);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LiveChannelMultiTabView liveChannelMultiTabView = new LiveChannelMultiTabView(context, null, 6);
        liveChannelMultiTabView.LIZIZ(this.c);
        LiveMultiTabScene scene = LiveMultiTabScene.REVISIT_MULTI_TAB;
        Intrinsics.checkNotNullParameter(scene, "scene");
        liveChannelMultiTabView.i = scene;
        C932000aFf c932000aFf = liveChannelMultiTabView.c;
        if (c932000aFf != null) {
            c932000aFf.d = scene;
        }
        liveChannelMultiTabView.h = new InterfaceC932060aFl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent$onViewCreated$1$1
            @Override // X.InterfaceC932060aFl
            public final void onScrollStateChanged(int i) {
            }

            @Override // X.InterfaceC932060aFl
            public final void LIZ() {
                final LiveMultiTabComponent liveMultiTabComponent = this.LIZ;
                MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0aFu
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
                    
                        r2 = 0;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r5 = this;
                            com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent r0 = r1
                            java.util.List<X.0APH> r0 = r0.i
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            java.util.Iterator r4 = r0.iterator()
                            r3 = 0
                            r2 = 0
                        Lc:
                            boolean r0 = r4.hasNext()
                            if (r0 == 0) goto L24
                            java.lang.Object r0 = r4.next()
                            X.0APH r0 = (X.C0APH) r0
                            int r1 = r0.LIZ
                            java.lang.String r0 = X.C932210aG0.LIZ
                            X.0aG1 r0 = X.C932210aG0.LJIIIZ
                            int r0 = r0.LIZ
                            if (r1 != r0) goto L3d
                            if (r2 >= 0) goto L25
                        L24:
                            r2 = 0
                        L25:
                            com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent r0 = r1
                            X.0aHz r1 = r0.LIZJ()
                            if (r1 == 0) goto L3c
                            com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent r0 = r1
                            java.util.List<X.0APH> r0 = r0.i
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            java.lang.Object r0 = r0.get(r2)
                            X.0APH r0 = (X.C0APH) r0
                            r1.cl1(r0, r3)
                        L3c:
                            return
                        L3d:
                            int r2 = r2 + 1
                            goto Lc
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC932150aFu.run():void");
                    }
                });
            }

            @Override // X.InterfaceC932060aFl
            public final void LIZIZ() {
                C933440aHz c933440aHzLIZJ = this.LIZ.LIZJ();
                if (c933440aHzLIZJ != null) {
                    c933440aHzLIZJ.withState(new ALambdaS906S0100000_22(this.LIZ, 708));
                }
            }

            @Override // X.InterfaceC932060aFl
            public final void onDismiss() {
                FrameLayout frameLayout2;
                LiveMultiTabComponent liveMultiTabComponent = this.LIZ;
                FrameLayout frameLayout3 = liveMultiTabComponent.f;
                if ((frameLayout3 != null && IMExtKt.getBottomMargin(frameLayout3) == 0) || (frameLayout2 = liveMultiTabComponent.f) == null) {
                    return;
                }
                IMExtKt.setBottomMargin(frameLayout2, 0);
            }

            @Override // X.InterfaceC932060aFl
            public final void onShow() {
                FrameLayout frameLayout2;
                FrameLayout frameLayout3;
                FrameLayout frameLayout4 = this.LIZ.e;
                if ((frameLayout4 == null || frameLayout4.getVisibility() != 0) && (frameLayout2 = this.LIZ.e) != null) {
                    frameLayout2.setVisibility(0);
                }
                LiveMultiTabComponent liveMultiTabComponent = this.LIZ;
                int i = liveMultiTabComponent.g;
                FrameLayout frameLayout5 = liveMultiTabComponent.f;
                if ((frameLayout5 != null && IMExtKt.getBottomMargin(frameLayout5) == i) || (frameLayout3 = liveMultiTabComponent.f) == null) {
                    return;
                }
                IMExtKt.setBottomMargin(frameLayout3, i);
            }
        };
        this.h = liveChannelMultiTabView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        LiveChannelMultiTabView liveChannelMultiTabView2 = this.h;
        if (liveChannelMultiTabView2 != null && (frameLayout = this.e) != null) {
            frameLayout.addView(liveChannelMultiTabView2, layoutParams);
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent$observeData$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIIZ;
                }
            }, new LiveMultiTabComponent$observeData$2(this, null));
        }
        C933440aHz c933440aHzLIZJ2 = LIZJ();
        if (c933440aHzLIZJ2 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ2, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent$observeData$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJFF;
                }
            }, new LiveMultiTabComponent$observeData$4(this, null));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData.observe(LJ(), new AObjectS160S0100000_22(this, 259));
        }
    }
}
