package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.video;

import X.AbstractC2204171B8i;
import X.C09DR;
import X.C0ME3;
import X.C0MEN;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1231890i3M;
import X.C14IJ;
import X.C14IM;
import X.C14IN;
import X.C1689490txQ;
import X.C1BBM;
import X.C1BCM;
import X.C1BFT;
import X.C20106213ez;
import X.C2204521B9r;
import X.C2205881BEx;
import X.C872460Y4j;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC20176913qO;
import X.InterfaceC2204151B8g;
import Y.AObjectS177S0100000_40;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.TypedValue;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterReplaceExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.VideoRouter;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.ab.StopPlayerWhenPageStop;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class VideoPlayerPresenter extends AbstractC2204171B8i implements InterfaceC2204151B8g {
    public boolean A;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final QUIManager h;
    public final Lazy i;
    public C20106213ez j;
    public Aweme k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8804m;
    public boolean n;
    public boolean o;
    public boolean p;
    public C2205881BEx q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS177S0100000_40 f8805t;
    public boolean u;
    public final AObjectS177S0100000_40 v;
    public final AObjectS177S0100000_40 w;
    public final AObjectS177S0100000_40 x;
    public final AObjectS182S0100000_46 y;
    public final C14IM z;

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return LJ();
    }

    public final C0MEN LIZ() {
        return (C0MEN) this.e.getValue();
    }

    public final C09DR LIZIZ() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.h);
        if (interfaceC1684230towLIZIZ != null) {
            return interfaceC1684230towLIZIZ.getPlayer();
        }
        return null;
    }

    public final OScrollStateHelper LIZLLL() {
        return (OScrollStateHelper) this.g.getValue();
    }

    public final RadiusLayout LJ() {
        return (RadiusLayout) this.a.getValue();
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        if (this.n) {
            this.l = false;
            this.u = true;
            this.n = false;
        }
        if (this.l && !this.f8804m) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        if (!this.s) {
            if (C2RecommendFeedNewEntryExp.LJII()) {
                this.h.rootView().setVisibility(0);
            } else {
                View view = (View) this.c.getValue();
                if (view != null) {
                    view.setVisibility(4);
                }
            }
            this.s = true;
        }
    }

    public final void LJII() {
        View view;
        Float f;
        if (this.s) {
            if (C2RecommendFeedNewEntryExp.LJII()) {
                this.h.rootView().setVisibility(4);
            } else {
                C2205881BEx c2205881BEx = this.q;
                if (c2205881BEx != null && (view = c2205881BEx.LIZ) != null && (f = c2205881BEx.LIZIZ) != null && c2205881BEx.LIZJ != null) {
                    view.setAlpha(f.floatValue());
                    c2205881BEx.LIZ.setVisibility(c2205881BEx.LIZJ.intValue());
                }
            }
            this.s = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.14IM] */
    public VideoPlayerPresenter() {
        String.valueOf(hashCode());
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 205));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 203));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, CameraPositionSearchWaitTime.DEFAULT));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 201));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 202));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 199));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 204));
        this.h = new QUIManager();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 157));
        this.l = true;
        this.f8805t = new AObjectS177S0100000_40(this, 30);
        this.v = new AObjectS177S0100000_40(this, 31);
        this.w = new AObjectS177S0100000_40(this, 28);
        this.x = new AObjectS177S0100000_40(this, 29);
        this.y = new AObjectS182S0100000_46(this, 15);
        this.z = new InterfaceC20176913qO() { // from class: X.14IM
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
                this.a.LJII();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }
        };
    }

    public final void LJI() {
        boolean zAreEqual;
        Integer numValueOf;
        NextLiveData<Boolean> nextLiveData;
        C0MEN c0menLIZ = LIZ();
        if (c0menLIZ != null && (nextLiveData = c0menLIZ.d) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            this.o = true;
            return;
        }
        C20106213ez c20106213ez = this.j;
        if (c20106213ez != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playData, init position: ");
            C20106213ez c20106213ez2 = this.j;
            Long lValueOf = null;
            if (c20106213ez2 != null) {
                numValueOf = Integer.valueOf(c20106213ez2.LJIIIZ());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", cur pos: ");
            C09DR c09drLIZIZ = LIZIZ();
            if (c09drLIZIZ != null) {
                lValueOf = Long.valueOf(c09drLIZIZ.getCurrentPosition());
            }
            sb.append(lValueOf);
            StringBuilderCache.release(sb);
            c20106213ez.setMute(true);
            if (this.p) {
                Aweme aweme = getAweme();
                if (aweme != null) {
                    Integer numValueOf2 = Integer.valueOf(C1BCM.LJIIIZ(aweme));
                    if (numValueOf2.intValue() >= 0) {
                        c20106213ez.LJJJJL(numValueOf2.intValue());
                    }
                }
                c20106213ez.LJI = true;
                C09DR c09drLIZIZ2 = LIZIZ();
                if (c09drLIZIZ2 != null) {
                    c09drLIZIZ2.LJJLJ(c20106213ez);
                }
                if (!C2RecommendFeedNewEntryExp.LJII()) {
                    LJFF();
                    return;
                }
                return;
            }
            if (StopPlayerWhenPageStop.LIZ()) {
                c20106213ez.LJFF = false;
                C09DR c09drLIZIZ3 = LIZIZ();
                if (c09drLIZIZ3 != null) {
                    c09drLIZIZ3.LJJLJ(c20106213ez);
                }
                LJFF();
                return;
            }
            c20106213ez.LJFF = true;
            C09DR c09drLIZIZ4 = LIZIZ();
            if (c09drLIZIZ4 == null) {
                return;
            }
            c09drLIZIZ4.LJJLJ(c20106213ez);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        C1689490txQ playInfo;
        FragmentActivity fragmentActivity;
        C1689490txQ playInfo2;
        Aweme aweme;
        if (C2204521B9r.LJI(getCardContext()) || C2204521B9r.LJFF(getCardContext())) {
            return;
        }
        long currentPosition = 0;
        if (!C2RouterReplaceExp.LIZ()) {
            Context context = getPageContext().getContext();
            if (context == null) {
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
                return;
            }
            if (getAweme() != null && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                View viewFindViewById = findViewById(R.id.cw__res_0x7f0a1738);
                View view = getCardContext().k;
                if (C2AnimCardReplaceCoverExp.LIZ()) {
                    viewFindViewById = view;
                }
                if (C1231890i3M.LIZ(getAweme()) != null && (aweme = getAweme()) != null) {
                    aweme.appendMobParam("current_position", String.valueOf(getCardContext().LIZ() + 1));
                }
                Aweme aweme2 = getAweme();
                if (this.l) {
                    C09DR c09drLIZIZ = LIZIZ();
                    if (c09drLIZIZ != null && (playInfo2 = c09drLIZIZ.getPlayInfo()) != null) {
                        currentPosition = playInfo2.getCurrentPosition();
                    }
                } else {
                    currentPosition = 1;
                }
                RouterUtils.LIZLLL(fragmentActivity, aweme2, viewFindViewById, Long.valueOf(currentPosition));
                return;
            }
            return;
        }
        if (this.l) {
            C09DR c09drLIZIZ2 = LIZIZ();
            if (c09drLIZIZ2 != null && (playInfo = c09drLIZIZ2.getPlayInfo()) != null) {
                currentPosition = playInfo.getCurrentPosition();
            }
        } else {
            currentPosition = 1;
        }
        getCardContext().LJIIJ(Long.valueOf(currentPosition), "video_position");
        VideoRouter videoRouter = VideoRouter.LIZ;
        C2CardContext cardContext = getCardContext();
        videoRouter.getClass();
        VideoRouter.LIZ(cardContext);
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() throws JSONException {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Lifecycle.Event> nextLiveData3;
        NextLiveData<Lifecycle.Event> nextLiveData4;
        Aweme aweme;
        int currentPosition;
        this.k = getAweme();
        if (StopPlayerWhenPageStop.LIZ() && (aweme = getAweme()) != null) {
            C09DR c09drLIZIZ = LIZIZ();
            if (c09drLIZIZ != null) {
                currentPosition = (int) c09drLIZIZ.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            C1BCM.LJJI(currentPosition, aweme);
        }
        C0MEN c0menLIZ = LIZ();
        if (c0menLIZ != null && (nextLiveData4 = c0menLIZ.a) != null) {
            nextLiveData4.removeObserver(this.v);
        }
        C0MEN c0menLIZ2 = LIZ();
        if (c0menLIZ2 != null && (nextLiveData3 = c0menLIZ2.b) != null) {
            nextLiveData3.removeObserver(this.w);
        }
        C0MEN c0menLIZ3 = LIZ();
        if (c0menLIZ3 != null && (nextLiveData2 = c0menLIZ3.c) != null) {
            nextLiveData2.removeObserver(this.x);
        }
        C0MEN c0menLIZ4 = LIZ();
        if (c0menLIZ4 != null && (nextLiveData = c0menLIZ4.d) != null) {
            nextLiveData.removeObserver(this.y);
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.h);
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJJIJIIJI(this.z);
        }
        LJIIIIZZ("unbind");
        this.h.unbind(DVideoContainerModule.class);
        this.j = null;
        this.o = false;
        LJII();
    }

    public final void LJIIIIZZ(String str) {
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
        C09DR c09drLIZIZ = LIZIZ();
        if (c09drLIZIZ != null) {
            c09drLIZIZ.stop();
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        C1689490txQ playInfo;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.A) {
            this.A = false;
            C09DR c09drLIZIZ = LIZIZ();
            if (c09drLIZIZ != null) {
                c09drLIZIZ.pause();
            }
            C09DR c09drLIZIZ2 = LIZIZ();
            if (c09drLIZIZ2 != null && (playInfo = c09drLIZIZ2.getPlayInfo()) != null) {
                long currentPosition = playInfo.getCurrentPosition();
                C20106213ez c20106213ez = this.j;
                if (c20106213ez != null) {
                    c20106213ez.LJJJJL((int) currentPosition);
                }
            }
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.A) {
            return;
        }
        this.A = true;
        if (LJJIII()) {
            LJI();
            return;
        }
        OScrollStateHelper oScrollStateHelperLIZLLL = LIZLLL();
        if (oScrollStateHelperLIZLLL == null) {
            return;
        }
        oScrollStateHelperLIZLLL.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        RadiusLayout radiusLayoutLJ = LJ();
        float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        radiusLayoutLJ.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
        QUIManager qUIManager = this.h;
        QUIModule qUIModule = (QUIModule) this.i.getValue();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(qUIModule, context);
        if (C2RecommendFeedNewEntryExp.LJII()) {
            C0ME3 pageContext = getPageContext();
            pageContext.WE0(Reflection.getOrCreateKotlinClass(C1229680hzn.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 86));
            C0ME3 pageContext2 = getPageContext();
            pageContext2.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), pageContext2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 87));
        } else {
            LJ().addView(this.h.rootView());
        }
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1BBM.class), new ALambdaS930S0100000_46(this, 88));
        C0ME3 pageContext3 = getPageContext();
        pageContext3.WE0(Reflection.getOrCreateKotlinClass(C14IJ.class), pageContext3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 32));
        C0ME3 pageContext4 = getPageContext();
        pageContext4.WE0(Reflection.getOrCreateKotlinClass(C14IN.class), pageContext4.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 33));
        C0ME3 pageContext5 = getPageContext();
        pageContext5.WE0(Reflection.getOrCreateKotlinClass(C1BFT.class), pageContext5.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 89));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0179  */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.video.VideoPlayerPresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
