package com.ss.android.ugc.aweme.interaction.barrage.quick;

import X.C09BC;
import X.C1025120cfr;
import X.C1318760kJT;
import X.C1348190l4w;
import X.C1384320m1D;
import X.C1384410m1M;
import X.C1654600t39;
import X.C19452010wl;
import X.InterfaceC1384300m1B;
import X.InterfaceC1384310m1C;
import X.InterfaceC1384330m1E;
import X.InterfaceC1659530tB6;
import Y.AObserverS259S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.util.BarrageCleanModeManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class BarrageViewHolderExtend extends C1384410m1M implements Observer<C09BC> {
    public final VideoViewHolderProducerParams a;
    public VideoItemParams b;
    public InterfaceC1384330m1E c;
    public ViewGroup d;
    public PenetrateTouchRelativeLayout e;
    public View f;
    public final InterfaceC1384300m1B g;
    public boolean h;
    public final BarrageCleanModeManager i;
    public JSONObject j;
    public final Lazy k;

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onDestroy() {
        InterfaceC1384300m1B interfaceC1384300m1B = this.g;
        if (interfaceC1384300m1B != null) {
            interfaceC1384300m1B.onDestroyView();
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LIZJ() {
        InterfaceC1384300m1B interfaceC1384300m1B = this.g;
        if (interfaceC1384300m1B != null) {
            interfaceC1384300m1B.unBind();
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            this.i.LIZ(viewGroup);
        }
    }

    public final boolean LJIL() {
        InterfaceC1384300m1B interfaceC1384300m1B;
        if (C19452010wl.LIZIZ.LIZLLL().LJ() || (interfaceC1384300m1B = this.g) == null || !interfaceC1384300m1B.LIZLLL()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (r4.LJII(r2, r1, r0, null) != false) goto L6;
     */
    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r7 = this;
            X.0m1B r0 = r7.g
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L24
            boolean r0 = r0.LIZLLL()
            if (r0 != r5) goto L24
        Lc:
            X.0m1B r0 = r7.g
            if (r0 == 0) goto L13
            r0.init()
        L13:
            X.0m1B r0 = r7.g
            if (r0 == 0) goto L1a
            r0.LIZ()
        L1a:
            X.10wl r0 = X.C19452010wl.LIZIZ
            X.0m1C r0 = r0.LIZLLL()
            r0.LJ()
            return r5
        L24:
            X.10wl r1 = X.C19452010wl.LIZIZ
            X.0m1C r0 = r1.LIZLLL()
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L5e
            X.0m1C r4 = r1.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.b
            r3 = 0
            if (r0 == 0) goto L5c
            int r0 = r0.LJI()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L41:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.b
            if (r0 == 0) goto L5a
            java.lang.String r1 = r0.getEventType()
        L49:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.b
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L51:
            boolean r0 = r4.LJII(r2, r1, r0, r3)
            if (r0 == 0) goto L5e
            goto Lc
        L58:
            r0 = r3
            goto L51
        L5a:
            r1 = r3
            goto L49
        L5c:
            r2 = r3
            goto L41
        L5e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageViewHolderExtend.LIZ():boolean");
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIIZILJ(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIIIIZZ(boolean z) {
        InterfaceC1384300m1B interfaceC1384300m1B = this.g;
        if (interfaceC1384300m1B != null) {
            interfaceC1384300m1B.enterDislikeMode(z);
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onViewHolderSelected(int i) {
        InterfaceC1384300m1B interfaceC1384300m1B = this.g;
        if (interfaceC1384300m1B != null) {
            interfaceC1384300m1B.onViewHolderSelected(i);
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIIJJI(C1318760kJT dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        dataCenter.al1("key_last_read_view_dismiss", this, false);
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIILIIL(Aweme aweme) {
        C1025120cfr c1025120cfr;
        InterfaceC1384300m1B interfaceC1384300m1B;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1384300m1B = this.g) != null) {
            interfaceC1384300m1B.LIZJ(c1025120cfr);
        }
    }

    public BarrageViewHolderExtend(VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.i = new BarrageCleanModeManager();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 432));
        this.k = lazy;
        C1654600t39 c1654600t39 = C1654600t39.LIZ;
        C1384320m1D c1384320m1D = (C1384320m1D) lazy.getValue();
        c1654600t39.getClass();
        this.g = C19452010wl.LIZIZ.LIZLLL().LIZJ(param, c1384320m1D);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig r3) {
        /*
            r2 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0m1B r0 = r2.g
            if (r0 == 0) goto L1f
            boolean r1 = r0.LIZLLL()
            r0 = 1
            if (r1 != r0) goto L1f
        L10:
            r3.LIZJ = r0
            boolean r0 = r2.LJIL()
            r3.LJJI = r0
            boolean r0 = r2.LJIL()
            r3.LJJII = r0
            return
        L1f:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageViewHolderExtend.LJIILLIIL(com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig):void");
    }

    public final void LJJ(boolean z) {
        Aweme aweme;
        String eventType;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.id.b37));
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            if (z) {
                BarrageCleanModeManager barrageCleanModeManager = this.i;
                VideoItemParams videoItemParams = this.b;
                IFeedViewHolder currentViewHolderP = null;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                VideoItemParams videoItemParams2 = this.b;
                if (videoItemParams2 != null) {
                    eventType = videoItemParams2.getEventType();
                } else {
                    eventType = null;
                }
                VideoItemParams videoItemParams3 = this.b;
                if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null) {
                    currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                }
                barrageCleanModeManager.LIZJ(viewGroup, arrayList, aweme, eventType, currentViewHolderP);
                return;
            }
            this.i.LIZIZ(arrayList, viewGroup);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            str = c09bc.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "key_last_read_view_dismiss")) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.e;
            if (penetrateTouchRelativeLayout != null) {
                penetrateTouchRelativeLayout.LJIILIIL(0, "dismissFamiliarLastRead");
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(penetrateTouchRelativeLayout, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03gg
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        InterfaceC1659530tB6 interfaceC1659530tB6;
                        IFeedViewHolder currentViewHolderP;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        VideoItemParams videoItemParams = this.a.b;
                        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                            currentViewHolderP.openCleanMode(false);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        InterfaceC1659530tB6 interfaceC1659530tB6;
                        IFeedViewHolder currentViewHolderP;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        VideoItemParams videoItemParams = this.a.b;
                        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                            currentViewHolderP.openCleanMode(false);
                        }
                    }
                });
            }
            InterfaceC1384300m1B interfaceC1384300m1B = this.g;
            if (interfaceC1384300m1B != null) {
                interfaceC1384300m1B.LJ();
            }
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJII(String str, boolean z) {
        InterfaceC1384300m1B interfaceC1384300m1B = this.g;
        if (interfaceC1384300m1B != null) {
            interfaceC1384300m1B.openCleanMode(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0m18] */
    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final boolean LJIIIZ(int i, Aweme aweme) {
        int pageType;
        VideoItemParams videoItemParams;
        Fragment fragment;
        String eventType;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null) {
            pageType = videoItemParams2.getPageType();
        } else {
            pageType = 0;
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (c19452010wl.LIZLLL().LJ()) {
            InterfaceC1384310m1C interfaceC1384310m1CLIZLLL = c19452010wl.LIZLLL();
            Integer numValueOf = Integer.valueOf(this.a.LJI.LIZ());
            VideoItemParams videoItemParams3 = this.b;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            boolean zLJI = interfaceC1384310m1CLIZLLL.LJI(numValueOf, eventType, aweme, Integer.valueOf(pageType));
            if (c19452010wl.LIZLLL().LJ()) {
                this.a.LJIIJJI.LIZ = zLJI;
                VideoItemParams videoItemParams4 = this.b;
                if (videoItemParams4 != null) {
                    videoItemParams4.LJJLIIIJLJLI(zLJI);
                }
            }
        }
        InterfaceC1384300m1B interfaceC1384300m1B = this.g;
        if (interfaceC1384300m1B != null) {
            interfaceC1384300m1B.bind(aweme);
        }
        InterfaceC1384300m1B interfaceC1384300m1B2 = this.g;
        if (interfaceC1384300m1B2 != null) {
            interfaceC1384300m1B2.LIZIZ(this.b);
        }
        if (!this.h) {
            this.h = true;
            if (c19452010wl.LIZLLL().LJ() && (videoItemParams = this.b) != null && (fragment = videoItemParams.fragment) != null) {
                ((C1348190l4w) ViewModelProviders.of(fragment).get(C1348190l4w.class)).a.observe(fragment, new AObserverS259S0100000_29(this, 102));
            }
            InterfaceC1384330m1E interfaceC1384330m1E = this.c;
            if (interfaceC1384330m1E != 0) {
                interfaceC1384330m1E.LIZIZ(new QIManagerBindListener() { // from class: X.0m18
                    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onBindInnerFinish() {
                        /*
                            r3 = this;
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.interaction.barrage.exps.FixBarrageModeCleanMode.LIZ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 == 0) goto L2b
                            X.10wl r0 = X.C19452010wl.LIZIZ
                            X.0m1C r0 = r0.LIZLLL()
                            boolean r0 = r0.LJ()
                            if (r0 == 0) goto L2b
                            com.ss.android.ugc.aweme.kiwi.util.QExecutor r0 = com.ss.android.ugc.aweme.kiwi.util.QExecutor.INSTANCE
                            android.os.Handler r2 = r0.LIZIZ()
                            X.0m19 r1 = new X.0m19
                            com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageViewHolderExtend r0 = r3.LIZ
                            r1.<init>()
                            r2.post(r1)
                            return
                        L2b:
                            com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageViewHolderExtend r2 = r3.LIZ
                            X.0m1B r0 = r2.g
                            if (r0 == 0) goto L3c
                            boolean r1 = r0.LIZLLL()
                            r0 = 1
                            if (r1 != r0) goto L3c
                        L38:
                            r2.LJJ(r0)
                            return
                        L3c:
                            r0 = 0
                            goto L38
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1384270m18.onBindInnerFinish():void");
                    }
                });
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0052  */
    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C1025120cfr r3, com.ss.android.ugc.aweme.feed.model.VideoItemParams r4, X.InterfaceC1384330m1E r5, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r6) {
        /*
            r2 = this;
            java.lang.String r0 = "itemFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "ability"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r2.b = r4
            r2.c = r5
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r2.a
            android.view.View r1 = r0.LIZ
            r0 = 2131365410(0x7f0a0e22, float:1.8350685E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r2.d = r0
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r2.a
            android.view.View r1 = r0.LIZ
            r0 = 2131362267(0x7f0a01db, float:1.834431E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout r0 = (com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout) r0
            r2.e = r0
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r2.a
            android.view.View r1 = r0.LIZ
            r0 = 2131385587(0x7f0a5cf3, float:1.8391608E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r2.f = r0
            X.0m1B r0 = r2.g
            if (r0 == 0) goto L52
            boolean r1 = r0.LIZLLL()
            r0 = 1
            if (r1 != r0) goto L52
        L4e:
            r4.LJJLIIIJLJLI(r0)
            return
        L52:
            r0 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageViewHolderExtend.LJIILL(X.0cfr, com.ss.android.ugc.aweme.feed.model.VideoItemParams, X.0m1E, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
