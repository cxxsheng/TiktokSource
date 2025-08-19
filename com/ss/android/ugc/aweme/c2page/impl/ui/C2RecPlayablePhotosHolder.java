package com.ss.android.ugc.aweme.c2page.impl.ui;

import X.C0MEN;
import X.C1351780lAj;
import X.C1B93;
import X.C1B9A;
import X.C1BCM;
import X.C2204931BBg;
import X.C945360abD;
import X.InterfaceC2205021BBp;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecPlayablePhotosHolder extends C2RecommendHolder implements C1B93 {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f8819O = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public Aweme E;
    public boolean F;
    public final AObjectS182S0100000_46 G;
    public boolean H;
    public final AObjectS182S0100000_46 I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8820J;
    public final AObjectS182S0100000_46 K;
    public final View L;
    public C1351780lAj M;
    public boolean N;
    public final String w;
    public CommonHorizonView x;
    public RadiusLayout y;
    public CommonHorizonConfig z;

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

    public final void w2() {
        if (this.N) {
            C1351780lAj c1351780lAj = this.M;
            if (c1351780lAj != null) {
                c1351780lAj.LIZ();
            }
            this.N = false;
        }
    }

    @Override // X.C1B93
    public final boolean LJJIII() {
        if (this.D) {
            this.A = false;
            this.H = true;
            this.D = false;
        }
        if (!this.B && this.A) {
            return true;
        }
        return false;
    }

    public final void pause() {
        String nickname;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" pause loop");
        StringBuilderCache.release(sb);
        CommonHorizonView commonHorizonView = this.x;
        if (commonHorizonView != null) {
            commonHorizonView.pauseLoop();
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    public final void r2() {
        Float fValueOf;
        View view = this.L;
        Integer numValueOf = null;
        if (view != null) {
            fValueOf = Float.valueOf(view.getAlpha());
        } else {
            fValueOf = null;
        }
        View view2 = this.L;
        if (view2 != null) {
            numValueOf = Integer.valueOf(view2.getVisibility());
        }
        this.M = new C1351780lAj(view, fValueOf, numValueOf);
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        String nickname;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Lifecycle.Event> nextLiveData2;
        User author;
        this.E = getAweme();
        super.i2();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind aweme: ");
        Aweme aweme = this.E;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        C0MEN c0menM2 = m2();
        if (c0menM2 != null && (nextLiveData2 = c0menM2.a) != null) {
            nextLiveData2.removeObserver(this.I);
        }
        C0MEN c0menM22 = m2();
        if (c0menM22 != null && (nextLiveData = c0menM22.d) != null) {
            nextLiveData.removeObserver(this.K);
        }
        CommonHorizonView commonHorizonView = this.x;
        if (commonHorizonView != null) {
            commonHorizonView.unbind();
        }
        w2();
    }

    public final void x2() {
        String nickname;
        boolean zAreEqual;
        CommonHorizonView commonHorizonView;
        NextLiveData<Boolean> nextLiveData;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" start loop, cardPlayable = ");
        sb.append(this.A);
        StringBuilderCache.release(sb);
        if (this.A) {
            C0MEN c0menM2 = m2();
            if (c0menM2 != null && (nextLiveData = c0menM2.d) != null) {
                zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                this.f8820J = true;
                return;
            }
            if (!this.F && (commonHorizonView = this.x) != null) {
                commonHorizonView.startLoop(false);
            }
            if (!this.N) {
                View view = this.L;
                if (view != null) {
                    view.setVisibility(4);
                }
                this.N = true;
            }
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        String nickname;
        User author;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" lost focus");
        StringBuilderCache.release(sb);
        if (this.C) {
            this.C = false;
            pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    public final void o2(boolean z) {
        String nickname;
        OScrollStateHelper oScrollStateHelper;
        OScrollStateHelper oScrollStateHelper2;
        User author;
        User author2;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = getAweme();
        String nickname2 = null;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" dislike, ");
        sb.append(z);
        StringBuilderCache.release(sb);
        super.o2(z);
        this.B = z;
        if (z) {
            if (this.C) {
                StringBuilder sb2 = StringBuilderCache.get();
                Aweme aweme2 = getAweme();
                if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                    nickname2 = author.getNickname();
                }
                sb2.append(nickname2);
                sb2.append(" stop loop");
                StringBuilderCache.release(sb2);
                CommonHorizonView commonHorizonView = this.x;
                if (commonHorizonView != null) {
                    commonHorizonView.stopLoop();
                }
                C2Feed c2FeedLIZIZ = this.i.LIZIZ();
                if (c2FeedLIZIZ != null && (oScrollStateHelper2 = c2FeedLIZIZ.o) != null) {
                    oScrollStateHelper2.LJ(CardContextState.TriggerReason.DATA_CHANGE);
                }
            }
            this.A = false;
            w2();
            Aweme aweme3 = getAweme();
            if (aweme3 != null) {
                C1BCM.LJJ(aweme3, false);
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

    /* JADX WARN: Removed duplicated region for block: B:95:0x0194  */
    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecPlayablePhotosHolder.p2(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        String nickname;
        OScrollStateHelper oScrollStateHelper;
        User author;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" gain focus");
        StringBuilderCache.release(sb);
        if (this.C) {
            return;
        }
        this.C = true;
        if (LJJIII()) {
            x2();
            return;
        }
        C2Feed c2FeedLIZIZ = this.i.LIZIZ();
        if (c2FeedLIZIZ == null || (oScrollStateHelper = c2FeedLIZIZ.o) == null) {
            return;
        }
        oScrollStateHelper.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecPlayablePhotosHolder(View itemView, IC2DisplayListener mDisplayListener, C2204931BBg c2CardConfiguration, InterfaceC2205021BBp c2Context) {
        super(itemView, mDisplayListener, c2CardConfiguration, c2Context);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.w = String.valueOf(hashCode());
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cw__res_0x7f0a1739);
        if (viewGroup != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RadiusLayout radiusLayout = new RadiusLayout(context, null, 6, 0);
            radiusLayout.setId(R.id.czs);
            SceneContextHookUtil.setViewInvokePoint(radiusLayout, "com.ss.android.ugc.aweme.c2page.impl.ui.C2RecPlayablePhotosHolder.initSlidesPhotosContainer()");
            float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            radiusLayout.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
            this.y = radiusLayout;
            viewGroup.addView(this.y, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.y != null) {
            CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
            commonHorizonParams.setFragment(this.i.getFragment());
            commonHorizonParams.setLifecycleOwner(this.i.getFragment());
            commonHorizonParams.LIZIZ = this.i.getActivity();
            if (this.z == null) {
                CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
                builder.muteVideo(true);
                builder.autoPlay(true);
                builder.enableLoopPlay(true);
                builder.dragEnabled(false);
                builder.outDragEnabled(false);
                builder.scaleType(HorizonScaleType.CENTER_CROP);
                builder.showInnerProgressBar(false);
                builder.disableTouch(true);
                CommonHorizonConfig commonHorizonConfigBuild = builder.build();
                commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(59));
                this.z = commonHorizonConfigBuild;
            }
            CommonHorizonConfig commonHorizonConfig = this.z;
            Intrinsics.checkNotNull(commonHorizonConfig);
            commonHorizonParams.setConfig(commonHorizonConfig);
            RadiusLayout radiusLayout2 = this.y;
            Intrinsics.checkNotNull(radiusLayout2);
            CommonHorizonView commonHorizonView = new CommonHorizonView(radiusLayout2, commonHorizonParams);
            this.x = commonHorizonView;
            commonHorizonView.setIsSelected(true);
        }
        this.A = true;
        this.G = new AObjectS182S0100000_46(this, 23);
        this.I = new AObjectS182S0100000_46(this, 25);
        this.K = new AObjectS182S0100000_46(this, 24);
        this.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv_);
    }
}
