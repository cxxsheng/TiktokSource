package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter;

import X.C1034490cuy;
import X.C1067840dml;
import X.C1067860dmn;
import X.C1259590im2;
import X.C1397920mN9;
import X.C2050007tn;
import X.C21643219gJ;
import X.C21643319gK;
import X.InterfaceC1659530tB6;
import Y.ACallableS411S0100000_24;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTokenType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedActivityButtonResourcePresenter extends FeedKtAsyncPresenter {
    public static final Lazy<IRetrofit> P = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(436));
    public boolean A;
    public RelativeLayout B;
    public DuxTextView C;
    public RemoteImageView D;
    public LinearLayout E;
    public DuxTextView F;
    public DuxTextView G;
    public View L;
    public int M;

    /* renamed from: t, reason: collision with root package name */
    public C21643319gK f9937t;
    public C1067860dmn u;
    public C1034490cuy v;
    public C1034490cuy w;
    public boolean y;
    public boolean z;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(536));
    public String r = "";
    public String s = "";
    public boolean x = true;
    public ButtonLayoutType H = ButtonLayoutType.NONE;
    public int I = UserPublishActiveness.INVALID_VALUE;

    /* renamed from: J, reason: collision with root package name */
    public int f9935J = 214748;
    public int K = 214748;
    public final Lazy N = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(437));

    /* renamed from: O, reason: collision with root package name */
    public final C1397920mN9 f9936O = new FeedPlayContextObserver() { // from class: X.0mN9
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.D0 | FeedPlayContextObserver.G0;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam feedPausePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam feedResumePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam feedPlayingParam) {
            FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void wm(FeedResumeParam feedResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yF(boolean z) {
            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void I1(FeedTryPreRenderParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void In(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ks(FeedSeekStartParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void OG(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void PJ(FeedSeekEndParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void SL(FeedSubtitleInfoParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void a4(FeedPlayStopParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yD(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void pz(FeedPlayCompletedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
            FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter = this.a;
            String id = param.getId();
            if (id == null) {
                id = "";
            }
            feedActivityButtonResourcePresenter.LJJJLL(param.LJFF(), id, true, true, true);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void VC(FeedPlayProgressParam param, String str) {
            String aid;
            String aid2;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
            FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter = this.a;
            if (!feedActivityButtonResourcePresenter.x && !feedActivityButtonResourcePresenter.z && !feedActivityButtonResourcePresenter.A) {
                ALog.d("ActivityButton", "onPlayProgressChanged: !(shouldShow || leftShouldChange || rightShouldChange): 移除监听");
                this.a.LJJLIIIJJIZ();
                return;
            }
            if (feedActivityButtonResourcePresenter.f9937t != null) {
                C21643219gJ c21643219gJLJJJJZ = feedActivityButtonResourcePresenter.LJJJJZ();
                FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter2 = this.a;
                if (c21643219gJLJJJJZ.shouldShowActivityButton(feedActivityButtonResourcePresenter2.r, feedActivityButtonResourcePresenter2.s)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sourceId = ");
                    sb.append(str);
                    sb.append(", videoItemParams.aweme?.aid = ");
                    Aweme aweme = this.a.LJJIZ().getAweme();
                    String aid3 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    ALog.d("ActivityButton", StringBuilderCache.release(sb));
                    Aweme aweme2 = this.a.LJJIZ().getAweme();
                    String str2 = "";
                    if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    if (!Intrinsics.areEqual(str, aid2)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("aid不等，不执行回调：sourceId = ");
                        sb2.append(str);
                        sb2.append(", videoItemParams.aweme?.aid = ");
                        Aweme aweme3 = this.a.LJJIZ().getAweme();
                        if (aweme3 != null) {
                            aid3 = aweme3.getAid();
                        }
                        sb2.append(aid3);
                        ALog.d("ActivityButton", StringBuilderCache.release(sb2));
                        return;
                    }
                    FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter3 = this.a;
                    if (str != null) {
                        str2 = str;
                    }
                    long jLJ = param.LJ();
                    FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter4 = this.a;
                    long jLJ2 = param.LJ();
                    int i = this.a.I;
                    feedActivityButtonResourcePresenter4.getClass();
                    boolean zLJJJZ = FeedActivityButtonResourcePresenter.LJJJZ(i, jLJ2);
                    FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter5 = this.a;
                    long jLJ3 = param.LJ();
                    int i2 = this.a.f9935J;
                    feedActivityButtonResourcePresenter5.getClass();
                    boolean zLJJJZ2 = FeedActivityButtonResourcePresenter.LJJJZ(i2, jLJ3);
                    FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter6 = this.a;
                    long jLJ4 = param.LJ();
                    int i3 = this.a.K;
                    feedActivityButtonResourcePresenter6.getClass();
                    feedActivityButtonResourcePresenter3.LJJJLL(jLJ, str2, zLJJJZ, zLJJJZ2, FeedActivityButtonResourcePresenter.LJJJZ(i3, jLJ4));
                    if (this.a.LJJLIIIJJI()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onPlayProgressChanged: param.position=");
                        sb3.append(param.LJ());
                        sb3.append(", shouldShow=");
                        sb3.append(this.a.x);
                        sb3.append(", showCondition=");
                        FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter7 = this.a;
                        long jLJ5 = param.LJ();
                        int i4 = this.a.I;
                        feedActivityButtonResourcePresenter7.getClass();
                        sb3.append(FeedActivityButtonResourcePresenter.LJJJZ(i4, jLJ5));
                        sb3.append(",firstCondition=");
                        FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter8 = this.a;
                        long jLJ6 = param.LJ();
                        int i5 = this.a.f9935J;
                        feedActivityButtonResourcePresenter8.getClass();
                        sb3.append(FeedActivityButtonResourcePresenter.LJJJZ(i5, jLJ6));
                        sb3.append(", secondCondition=");
                        FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter9 = this.a;
                        long jLJ7 = param.LJ();
                        int i6 = this.a.K;
                        feedActivityButtonResourcePresenter9.getClass();
                        sb3.append(FeedActivityButtonResourcePresenter.LJJJZ(i6, jLJ7));
                        ALog.d("ActivityButton", StringBuilderCache.release(sb3));
                        return;
                    }
                    return;
                }
            }
            ALog.d("ActivityButton", "onPlayProgressChanged: (activityButtonResource == null || !activityButtonManager.shouldShowActivityButton(activityId, activityName): 移除监听");
            this.a.LJJLIIIJJIZ();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };

    public static boolean LJJJZ(int i, long j) {
        return j > ((long) i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ButtonLayoutType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ButtonLayoutType[] $VALUES;
        public static final ButtonLayoutType BUTTON_TYPE_DOUBLE;
        public static final ButtonLayoutType BUTTON_TYPE_SINGLE;
        public static final ButtonLayoutType NONE;
        public final String mobName;
        public final int type;

        public static EnumEntries<ButtonLayoutType> getEntries() {
            return $ENTRIES;
        }

        public final String getMobName() {
            return this.mobName;
        }

        public final int getType() {
            return this.type;
        }

        public static ButtonLayoutType[] values() {
            return (ButtonLayoutType[]) $VALUES.clone();
        }

        static {
            ButtonLayoutType buttonLayoutType = new ButtonLayoutType("NONE", 0, 0, "none");
            NONE = buttonLayoutType;
            ButtonLayoutType buttonLayoutType2 = new ButtonLayoutType("BUTTON_TYPE_SINGLE", 1, 1, "single");
            BUTTON_TYPE_SINGLE = buttonLayoutType2;
            ButtonLayoutType buttonLayoutType3 = new ButtonLayoutType("BUTTON_TYPE_DOUBLE", 2, 2, "double");
            BUTTON_TYPE_DOUBLE = buttonLayoutType3;
            ButtonLayoutType[] buttonLayoutTypeArr = {buttonLayoutType, buttonLayoutType2, buttonLayoutType3};
            $VALUES = buttonLayoutTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(buttonLayoutTypeArr);
        }

        public static ButtonLayoutType valueOf(String str) {
            return (ButtonLayoutType) Enum.valueOf(ButtonLayoutType.class, str);
        }

        public ButtonLayoutType(String str, int i, int i2, String str2) {
            this.type = i2;
            this.mobName = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        LJJLIIIJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        LJJL(150);
        this.x = false;
        this.z = false;
        this.A = false;
    }

    public final C21643219gJ LJJJJZ() {
        return (C21643219gJ) this.q.getValue();
    }

    public final boolean LJJLIIIJJI() {
        if (!this.x && !this.z && !this.A) {
            return false;
        }
        return true;
    }

    public final void LJJJLIIL() {
        ALog.i("ActivityButton", "hideButtonLayout()");
        View view = this.L;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        RelativeLayout relativeLayout = this.B;
        if (relativeLayout != null) {
            ViewExtensionsKt.makeGone(relativeLayout);
        }
        LinearLayout linearLayout = this.E;
        if (linearLayout != null) {
            ViewExtensionsKt.makeGone(linearLayout);
        }
    }

    public final void LJJLIIIJJIZ() {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.f9936O);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        FeedPlayerContext feedPlayerContext;
        if (this.y) {
            Task.call(new ACallableS411S0100000_24(this, 16), MobClickHelper.getExecutorService());
            this.y = false;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(this.f9936O);
        }
    }

    public static boolean LJJLIIIJILLIZJL(int i) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 4}).contains(Integer.valueOf(i));
    }

    public final void LJJL(int i) {
        long jLIZJ;
        C1067860dmn shouldShowButtonData;
        try {
            if (LJJJJZ() != null && LJJJJZ().shouldShowActivityButton(this.r, this.s)) {
                Unit unit = null;
                String strLJ = null;
                if (this.u == null) {
                    C21643219gJ c21643219gJLJJJJZ = LJJJJZ();
                    if (c21643219gJLJJJJZ != null) {
                        shouldShowButtonData = c21643219gJLJJJJZ.getShouldShowButtonData(this.r, this.s);
                    } else {
                        shouldShowButtonData = null;
                    }
                    this.u = shouldShowButtonData;
                }
                if (this.u != null) {
                    C21643319gK c21643319gK = this.f9937t;
                    if (c21643319gK != null) {
                        strLJ = c21643319gK.LJ();
                    }
                    JsonObject jsonObject = new JsonObject();
                    C1067860dmn c1067860dmn = this.u;
                    if (c1067860dmn != null) {
                        jLIZJ = c1067860dmn.LIZJ();
                    } else {
                        jLIZJ = 0;
                    }
                    jsonObject.add("activityTime", new JsonPrimitive((Number) Long.valueOf(jLIZJ * 1000)));
                    C1259590im2.LIZJ(strLJ, BusinessTokenType.SPEC_BUTTON, i, jsonObject);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.fee52", "rslatok", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(boolean r13) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter.LJJJJLI(boolean):void");
    }

    public static void LJJLI(int i, View view) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(view.getContext(), 4.0f));
        view.setBackground(gradientDrawable);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|23|3|(8:5|(1:7)|24|12|15|(1:17)|18|(1:27)(2:21|22))(1:8)|11|24|12|15|(0)|18|(1:27)(1:26)) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.fee52", "docolcha", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r2 = kotlin.ResultKt.createFailure(r1);
        kotlin.Result.m1866constructorimpl(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL(android.view.View r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r8 = "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.fee52"
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doColorChange: targetColorStr="
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "ActivityButton"
            com.ss.android.agilelogger.ALog.d(r4, r0)
            r5 = -1
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L45
            r0 = 24
            if (r1 < r0) goto L3f
            android.graphics.drawable.Drawable r1 = r10.getBackground()     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L45
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1     // Catch: java.lang.Throwable -> L45
            android.content.res.ColorStateList r2 = r1.getColor()     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L52
            int[] r1 = r1.getState()     // Catch: java.lang.Throwable -> L45
            r0 = 2131099768(0x7f060078, float:1.7811899E38)
            int r3 = r2.getColorForState(r1, r0)     // Catch: java.lang.Throwable -> L45
            goto L53
        L3f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L45
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L45
            goto L52
        L45:
            r1 = move-exception
            java.lang.String r0 = "gedra1col"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r8, r0, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r0)
        L52:
            r3 = -1
        L53:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r11)     // Catch: java.lang.Throwable -> L5f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L5f
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L5f
            goto L6c
        L5f:
            r1 = move-exception
            java.lang.String r0 = "docolcha"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r8, r0, r6, r7)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r2)
        L6c:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L77
            r2 = r1
        L77:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 == r3) goto Lcc
            if (r3 == r5) goto Lcc
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doColorChange: sourceColor="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", targetColor="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.d(r4, r0)
            r0 = 2
            int[] r1 = new int[r0]
            r0 = 0
            r1[r0] = r3
            r3 = 1
            r1[r3] = r2
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofInt(r1)
            Y.AUListenerS221S0200000_24 r1 = new Y.AUListenerS221S0200000_24
            r0 = 2
            r1.<init>(r9, r10, r0)
            r2.addUpdateListener(r1)
            android.view.animation.AccelerateDecelerateInterpolator r0 = new android.view.animation.AccelerateDecelerateInterpolator
            r0.<init>()
            r2.setInterpolator(r0)
            android.animation.ArgbEvaluator r0 = new android.animation.ArgbEvaluator
            r0.<init>()
            r2.setEvaluator(r0)
            r0 = 300(0x12c, double:1.48E-321)
            r2.setDuration(r0)
            r2.start()
            r9.M = r3
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter.LJJJJLL(android.view.View, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String activityTag;
        Integer numLIZLLL;
        AwemeActivity awemeActivity;
        String activityType;
        AwemeActivity awemeActivity2;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str = "";
        if (awemeLJJIJLIJ == null || (awemeActivity2 = awemeLJJIJLIJ.getAwemeActivity()) == null || (activityTag = awemeActivity2.getActivityTag()) == null) {
            activityTag = "";
        }
        this.r = activityTag;
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (awemeActivity = awemeLJJIJLIJ2.getAwemeActivity()) != null && (activityType = awemeActivity.getActivityType()) != null) {
            str = activityType;
        }
        this.s = str;
        this.f9937t = LJJJJZ().getCurActivityButtonSettings(this.r, this.s);
        LJJL(50);
        this.I = UserPublishActiveness.INVALID_VALUE;
        this.f9935J = 214748;
        this.K = 214748;
        this.H = ButtonLayoutType.NONE;
        this.x = true;
        int iIntValue = 0;
        this.z = false;
        this.A = false;
        this.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ic__res_0x7f0a3a0a);
        this.B = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tx_);
        this.C = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ydh);
        this.D = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ni_);
        this.E = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gbg);
        this.F = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lm__res_0x7f0a4ee3);
        this.G = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.r56);
        getQuery().LJJ(new ALambdaS855S0100000_24(new ALambdaS855S0100000_24(this, 517), 518));
        if (this.f9937t != null && LJJJJZ().shouldShowActivityButton(this.r, this.s)) {
            C21643319gK c21643319gK = this.f9937t;
            if (c21643319gK != null && (numLIZLLL = c21643319gK.LIZLLL()) != null) {
                iIntValue = numLIZLLL.intValue();
            }
            this.I = iIntValue;
            if (iIntValue == 0 && this.x) {
                getQuery().LJJ(new ALambdaS855S0100000_24(new ALambdaS549S0200000_24(this, view, 70), 518));
            }
        }
    }

    public static void LJJLIIIJ(DuxTextView duxTextView, String str, int i) {
        Object objCreateFailure;
        try {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.fee52", "sevte", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            duxTextView.setTextColor(i);
        }
    }

    public static void LJJLIIIIJ(int i, String str, View view) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.fee52", "seba", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALog.d("ActivityButton", "setBackground: crash");
            objCreateFailure = Integer.valueOf(i);
        }
        int iIntValue = ((Number) objCreateFailure).intValue();
        ALog.d("ActivityButton", "setBackground: color=" + iIntValue);
        LJJLI(iIntValue, view);
    }

    public final void LJJJLL(long j, String str, boolean z, boolean z2, boolean z3) {
        String aid;
        RelativeLayout relativeLayout;
        C1034490cuy c1034490cuy;
        RelativeLayout relativeLayout2;
        String strLIZIZ;
        LinearLayout linearLayout;
        DuxTextView duxTextView;
        C2050007tn c2050007tnLIZJ;
        String strLIZIZ2;
        DuxTextView duxTextView2;
        String strLIZIZ3;
        C2050007tn c2050007tnLIZJ2;
        Aweme aweme = LJJIZ().getAweme();
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (!Intrinsics.areEqual(str, aid)) {
            return;
        }
        if (this.x && z) {
            LJJJJLI(false);
        }
        int i = C1067840dml.LIZ[this.H.ordinal()];
        if (i != 1) {
            if (i == 2 && (linearLayout = this.E) != null && linearLayout.getVisibility() == 0) {
                if (this.z && this.v != null && z2 && (duxTextView2 = this.F) != null) {
                    if (LJJLIIIJJI()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onInnerPlayerProgressChanged: doColorChange: leftShouldChange=");
                        sb.append(this.z);
                        sb.append(", postion=");
                        sb.append(j);
                        sb.append(", leftChangeTime=");
                        sb.append(this.f9935J);
                        ALog.d("ActivityButton", StringBuilderCache.release(sb));
                    }
                    C1034490cuy c1034490cuy2 = this.v;
                    if (c1034490cuy2 == null || (c2050007tnLIZJ2 = c1034490cuy2.LIZJ()) == null || (strLIZIZ3 = c2050007tnLIZJ2.LIZIZ()) == null) {
                        strLIZIZ3 = "";
                    }
                    LJJJJLL(duxTextView2, strLIZIZ3);
                    this.z = false;
                }
                if (this.A && this.w != null && z3 && (duxTextView = this.G) != null) {
                    if (LJJLIIIJJI()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onInnerPlayerProgressChanged: rightShouldChange=");
                        sb2.append(this.A);
                        sb2.append(",doColorChange: postion=");
                        sb2.append(j);
                        sb2.append(", rightChangeTime=");
                        sb2.append(this.K);
                        ALog.d("ActivityButton", StringBuilderCache.release(sb2));
                    }
                    C1034490cuy c1034490cuy3 = this.w;
                    if (c1034490cuy3 != null && (c2050007tnLIZJ = c1034490cuy3.LIZJ()) != null && (strLIZIZ2 = c2050007tnLIZJ.LIZIZ()) != null) {
                        str2 = strLIZIZ2;
                    }
                    LJJJJLL(duxTextView, str2);
                    this.A = false;
                    return;
                }
                return;
            }
            return;
        }
        if (!this.z || (relativeLayout = this.B) == null || relativeLayout.getVisibility() != 0 || (c1034490cuy = this.v) == null || !z2 || (relativeLayout2 = this.B) == null) {
            return;
        }
        C2050007tn c2050007tnLIZJ3 = c1034490cuy.LIZJ();
        if (c2050007tnLIZJ3 != null && (strLIZIZ = c2050007tnLIZJ3.LIZIZ()) != null) {
            str2 = strLIZIZ;
        }
        LJJJJLL(relativeLayout2, str2);
        this.z = false;
    }
}
