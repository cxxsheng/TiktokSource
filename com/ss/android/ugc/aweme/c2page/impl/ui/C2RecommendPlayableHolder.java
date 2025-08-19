package com.ss.android.ugc.aweme.c2page.impl.ui;

import X.C09DR;
import X.C0MEN;
import X.C1351780lAj;
import X.C1689490txQ;
import X.C1B93;
import X.C1B9A;
import X.C1BCM;
import X.C20106213ez;
import X.C20286414Jf;
import X.C2204931BBg;
import X.C872460Y4j;
import X.C945360abD;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC20176913qO;
import X.InterfaceC2205021BBp;
import Y.AObjectS177S0100000_40;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class C2RecommendPlayableHolder extends C2RecommendHolder implements C1B93 {
    public final Lazy A;
    public C20106213ez B;
    public Aweme C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS177S0100000_40 f8825J;
    public boolean K;
    public final AObjectS177S0100000_40 L;
    public final AObjectS177S0100000_40 M;
    public final AObjectS177S0100000_40 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS182S0100000_46 f8826O;
    public final C20286414Jf P;
    public boolean Q;
    public C1351780lAj R;
    public final String w;
    public final View x;
    public final RadiusLayout y;
    public final QUIManager z;

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        return this.w;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        RadiusLayout radiusLayout = this.y;
        if (radiusLayout == null) {
            return C945360abD.LIZ(this);
        }
        return radiusLayout;
    }

    public final C09DR w2() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.z);
        if (interfaceC1684230towLIZIZ != null) {
            return interfaceC1684230towLIZIZ.getPlayer();
        }
        return null;
    }

    public final void x2() {
        if (this.I) {
            C1351780lAj c1351780lAj = this.R;
            if (c1351780lAj != null) {
                c1351780lAj.LIZ();
            }
            this.I = false;
        }
    }

    @Override // X.C1B93
    public final boolean LJJIII() {
        if (this.F) {
            this.D = false;
            this.K = true;
            this.F = false;
        }
        if (this.D && !this.E) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    public final void r2() {
        Float fValueOf;
        View view = this.x;
        Integer numValueOf = null;
        if (view != null) {
            fValueOf = Float.valueOf(view.getAlpha());
        } else {
            fValueOf = null;
        }
        View view2 = this.x;
        if (view2 != null) {
            numValueOf = Integer.valueOf(view2.getVisibility());
        }
        this.R = new C1351780lAj(view, fValueOf, numValueOf);
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() throws JSONException {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Lifecycle.Event> nextLiveData3;
        NextLiveData<Lifecycle.Event> nextLiveData4;
        this.C = getAweme();
        super.i2();
        C0MEN c0menM2 = m2();
        if (c0menM2 != null && (nextLiveData4 = c0menM2.a) != null) {
            nextLiveData4.removeObserver(this.L);
        }
        C0MEN c0menM22 = m2();
        if (c0menM22 != null && (nextLiveData3 = c0menM22.b) != null) {
            nextLiveData3.removeObserver(this.M);
        }
        C0MEN c0menM23 = m2();
        if (c0menM23 != null && (nextLiveData2 = c0menM23.c) != null) {
            nextLiveData2.removeObserver(this.N);
        }
        C0MEN c0menM24 = m2();
        if (c0menM24 != null && (nextLiveData = c0menM24.d) != null) {
            nextLiveData.removeObserver(this.f8826O);
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.z);
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJJIJIIJI(this.P);
        }
        z2("unbind");
        this.z.unbind(DVideoContainerModule.class);
        this.B = null;
        this.G = false;
        x2();
    }

    public final void play() {
        boolean zAreEqual;
        NextLiveData<Boolean> nextLiveData;
        C0MEN c0menM2 = m2();
        if (c0menM2 != null && (nextLiveData = c0menM2.d) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            this.G = true;
            return;
        }
        C20106213ez c20106213ez = this.B;
        if (c20106213ez != null) {
            c20106213ez.setMute(true);
            if (this.H) {
                Aweme aweme = getAweme();
                if (aweme != null) {
                    Integer numValueOf = Integer.valueOf(C1BCM.LJIIIZ(aweme));
                    if (numValueOf.intValue() >= 0) {
                        c20106213ez.LJJJJL(numValueOf.intValue());
                    }
                }
                c20106213ez.LJI = true;
                C09DR c09drW2 = w2();
                if (c09drW2 != null) {
                    c09drW2.LJJLJ(c20106213ez);
                }
                if (!this.I) {
                    View view = this.x;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                    this.I = true;
                    return;
                }
                return;
            }
            c20106213ez.LJFF = true;
            C09DR c09drW22 = w2();
            if (c09drW22 == null) {
                return;
            }
            c09drW22.LJJLJ(c20106213ez);
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        C1689490txQ playInfo;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.Q) {
            this.Q = false;
            C09DR c09drW2 = w2();
            if (c09drW2 != null) {
                c09drW2.pause();
            }
            C09DR c09drW22 = w2();
            if (c09drW22 != null && (playInfo = c09drW22.getPlayInfo()) != null) {
                long currentPosition = playInfo.getCurrentPosition();
                C20106213ez c20106213ez = this.B;
                if (c20106213ez != null) {
                    c20106213ez.LJJJJL((int) currentPosition);
                }
            }
        }
    }

    public final void z2(String str) {
        String nickname;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop by ");
        sb.append(str);
        sb.append(", author: ");
        Aweme aweme = getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        C09DR c09drW2 = w2();
        if (c09drW2 != null) {
            c09drW2.stop();
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    public final void o2(boolean z) {
        OScrollStateHelper oScrollStateHelper;
        OScrollStateHelper oScrollStateHelper2;
        super.o2(z);
        this.E = z;
        if (z) {
            if (this.Q) {
                z2("dislike");
                C2Feed c2FeedLIZIZ = this.i.LIZIZ();
                if (c2FeedLIZIZ != null && (oScrollStateHelper2 = c2FeedLIZIZ.o) != null) {
                    oScrollStateHelper2.LJ(CardContextState.TriggerReason.DATA_CHANGE);
                }
            }
            this.D = false;
            x2();
            Aweme aweme = getAweme();
            if (aweme != null) {
                C1BCM.LJJ(aweme, false);
                return;
            }
            return;
        }
        C2Feed c2FeedLIZIZ2 = this.i.LIZIZ();
        if (c2FeedLIZIZ2 == null || (oScrollStateHelper = c2FeedLIZIZ2.o) == null) {
            return;
        }
        oScrollStateHelper.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendPlayableHolder.p2(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        OScrollStateHelper oScrollStateHelper;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        if (this.Q) {
            return;
        }
        this.Q = true;
        if (LJJIII()) {
            play();
            return;
        }
        C2Feed c2FeedLIZIZ = this.i.LIZIZ();
        if (c2FeedLIZIZ == null || (oScrollStateHelper = c2FeedLIZIZ.o) == null) {
            return;
        }
        oScrollStateHelper.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.14Jf] */
    public C2RecommendPlayableHolder(View itemView, IC2DisplayListener mDisplayListener, C2204931BBg c2CardConfiguration, InterfaceC2205021BBp c2Context) {
        super(itemView, mDisplayListener, c2CardConfiguration, c2Context);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.w = String.valueOf(hashCode());
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv_);
        RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cz6);
        this.y = radiusLayout;
        QUIManager qUIManager = new QUIManager();
        this.z = qUIManager;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(c2Context, 159));
        this.A = lazy;
        this.D = true;
        QUIModule qUIModule = (QUIModule) lazy.getValue();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(qUIModule, context);
        if (radiusLayout != null) {
            radiusLayout.addView(qUIManager.rootView());
        }
        this.f8825J = new AObjectS177S0100000_40(this, 34);
        this.L = new AObjectS177S0100000_40(this, 35);
        this.M = new AObjectS177S0100000_40(this, 32);
        this.N = new AObjectS177S0100000_40(this, 33);
        this.f8826O = new AObjectS182S0100000_46(this, 27);
        this.P = new InterfaceC20176913qO() { // from class: X.14Jf
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                this.a.x2();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }
        };
    }
}
