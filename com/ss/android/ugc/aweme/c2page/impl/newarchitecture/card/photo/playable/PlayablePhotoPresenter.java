package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.photo.playable;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C0MEN;
import X.C1351780lAj;
import X.C14IN;
import X.C1B63;
import X.C1BBM;
import X.C1BCM;
import X.C1BF4;
import X.C1BFT;
import X.C552020Le9;
import X.InterfaceC2204151B8g;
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
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class PlayablePhotoPresenter extends AbstractC2204171B8i implements InterfaceC2204151B8g {
    public static final /* synthetic */ int v = 0;
    public CommonHorizonView d;
    public RadiusLayout e;
    public CommonHorizonConfig f;
    public boolean h;
    public boolean i;
    public boolean j;
    public Aweme k;
    public boolean l;
    public boolean n;
    public boolean p;
    public boolean r;

    /* renamed from: t, reason: collision with root package name */
    public C1351780lAj f8807t;
    public boolean u;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 221));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 223));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 219));
    public boolean g = true;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS182S0100000_46 f8806m = new AObjectS182S0100000_46(this, 16);
    public final AObjectS182S0100000_46 o = new AObjectS182S0100000_46(this, 18);
    public final AObjectS182S0100000_46 q = new AObjectS182S0100000_46(this, 17);
    public final Lazy s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 220));

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return this.e;
    }

    public final void LIZIZ() {
        if (this.u) {
            C1351780lAj c1351780lAj = this.f8807t;
            if (c1351780lAj != null) {
                c1351780lAj.LIZ();
            }
            this.u = false;
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        if (this.j) {
            this.g = false;
            this.n = true;
            this.j = false;
        }
        if (!this.h && this.g) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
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
        CommonHorizonView commonHorizonView = this.d;
        if (commonHorizonView != null) {
            commonHorizonView.pauseLoop();
        }
    }

    public final void LIZLLL() {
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
        sb.append(this.g);
        StringBuilderCache.release(sb);
        if (this.g) {
            C0MEN c0men = (C0MEN) this.b.getValue();
            if (c0men != null && (nextLiveData = c0men.d) != null) {
                zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                this.p = true;
                return;
            }
            if (!this.l && (commonHorizonView = this.d) != null) {
                commonHorizonView.startLoop(false);
            }
            if (!this.u) {
                View view = (View) this.s.getValue();
                if (view != null) {
                    view.setVisibility(4);
                }
                this.u = true;
            }
        }
    }

    public final void LJ() {
        Integer numValueOf;
        int iLJIIIZ;
        CommonHorizonView commonHorizonView = this.d;
        Integer numValueOf2 = null;
        if (commonHorizonView != null) {
            numValueOf = Integer.valueOf(commonHorizonView.getCurrentPosition());
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayPosition   currentPos: ");
        sb.append(numValueOf);
        sb.append(", targetPos: ");
        Aweme aweme = getAweme();
        if (aweme != null) {
            numValueOf2 = Integer.valueOf(C1BCM.LJIIIZ(aweme));
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (iLJIIIZ = C1BCM.LJIIIZ(aweme2)) >= 0) {
            if (numValueOf == null || iLJIIIZ != numValueOf.intValue()) {
                CommonHorizonConfig commonHorizonConfig = this.f;
                if (commonHorizonConfig != null) {
                    commonHorizonConfig.LJIILL = iLJIIIZ;
                }
                CommonHorizonView commonHorizonView2 = this.d;
                if (commonHorizonView2 != null) {
                    commonHorizonView2.setCurrentPosition(iLJIIIZ, false, 0L);
                }
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        String nickname;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Lifecycle.Event> nextLiveData2;
        User author;
        this.k = getAweme();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind aweme: ");
        Aweme aweme = this.k;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        C0MEN c0men = (C0MEN) this.b.getValue();
        if (c0men != null && (nextLiveData2 = c0men.a) != null) {
            nextLiveData2.removeObserver(this.o);
        }
        C0MEN c0men2 = (C0MEN) this.b.getValue();
        if (c0men2 != null && (nextLiveData = c0men2.d) != null) {
            nextLiveData.removeObserver(this.q);
        }
        CommonHorizonView commonHorizonView = this.d;
        if (commonHorizonView != null) {
            commonHorizonView.unbind();
        }
        LIZIZ();
    }

    @Override // X.InterfaceC2204151B8g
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
        if (this.i) {
            this.i = false;
            LIZ();
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        String nickname;
        C1B63 c1b63;
        OScrollStateHelper oScrollStateHelperLJIIJJI;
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
        sb.append(" gain focus");
        StringBuilderCache.release(sb);
        if (this.i) {
            return;
        }
        this.i = true;
        if (LJJIII()) {
            LIZLLL();
            return;
        }
        C552020Le9 viewContext = getPageContext().getViewContext();
        if (viewContext == null || (c1b63 = viewContext.LIZ) == null || (oScrollStateHelperLJIIJJI = c1b63.LJIIJJI()) == null) {
            return;
        }
        oScrollStateHelperLJIIJJI.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.photo.playable.PlayablePhotoPresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cw__res_0x7f0a1739);
        int i = 0;
        if (viewGroup != null) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RadiusLayout radiusLayout = new RadiusLayout(context, null, 6, i);
            radiusLayout.setId(R.id.czs);
            SceneContextHookUtil.setViewInvokePoint(radiusLayout, "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.photo.playable.PlayablePhotoPresenter.initSlidesPhotosContainer()");
            float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            radiusLayout.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
            this.e = radiusLayout;
            viewGroup.addView(this.e, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.e != null) {
            CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
            commonHorizonParams.setFragment(getPageContext().getFragment());
            commonHorizonParams.setLifecycleOwner(getPageContext().getFragment());
            commonHorizonParams.LIZIZ = getPageContext().getFragment().getActivity();
            if (this.f == null) {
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
                commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(58));
                this.f = commonHorizonConfigBuild;
            }
            CommonHorizonConfig commonHorizonConfig = this.f;
            Intrinsics.checkNotNull(commonHorizonConfig);
            commonHorizonParams.setConfig(commonHorizonConfig);
            RadiusLayout radiusLayout2 = this.e;
            Intrinsics.checkNotNull(radiusLayout2);
            CommonHorizonView commonHorizonView = new CommonHorizonView(radiusLayout2, commonHorizonParams);
            this.d = commonHorizonView;
            commonHorizonView.setIsSelected(true);
        }
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1BBM.class), new ALambdaS930S0100000_46(this, 94));
        C0ME3 pageContext = getPageContext();
        pageContext.WE0(Reflection.getOrCreateKotlinClass(C1BF4.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 95));
        C0ME3 pageContext2 = getPageContext();
        pageContext2.WE0(Reflection.getOrCreateKotlinClass(C14IN.class), pageContext2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 96));
        C0ME3 pageContext3 = getPageContext();
        pageContext3.WE0(Reflection.getOrCreateKotlinClass(C1BFT.class), pageContext3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 97));
    }
}
