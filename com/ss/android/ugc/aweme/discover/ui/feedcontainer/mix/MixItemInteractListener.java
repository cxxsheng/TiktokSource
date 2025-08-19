package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC1023460cdB;
import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.C03B7;
import X.C0LNP;
import X.C0VSS;
import X.C0YR2;
import X.C0YSV;
import X.C0Z1W;
import X.C1007470cDO;
import X.C1027220cjF;
import X.C1041440d6B;
import X.C1044620dBJ;
import X.C1050350dKY;
import X.C1053950dQM;
import X.C1059430dZC;
import X.C1059920dZz;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1067930dmu;
import X.C1068580dnx;
import X.C1068920doV;
import X.C1073220dvR;
import X.C1074280dx9;
import X.C1090860eNt;
import X.C1093580eSH;
import X.C1093670eSQ;
import X.C1093680eSR;
import X.C1167420gNN;
import X.C1176270gbe;
import X.C1184410gom;
import X.C1213540hZl;
import X.C1215520hcx;
import X.C1690690tzM;
import X.C16EO;
import X.C1B0H;
import X.C1IUN;
import X.C21629419e5;
import X.C2249061Cth;
import X.C2359731HIq;
import X.C2401111IsM;
import X.C819590Vyk;
import X.C843103Ba;
import X.C863910Xo2;
import X.C876050YIe;
import X.C877410YNk;
import X.C886210Yiu;
import X.C889680YoV;
import X.InterfaceC1049990dJy;
import X.InterfaceC1050370dKa;
import X.InterfaceC1052130dNQ;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1059440dZD;
import X.InterfaceC1067380dm1;
import X.InterfaceC1067450dm8;
import X.InterfaceC1068720doB;
import X.InterfaceC1073240dvT;
import X.InterfaceC1073290dvY;
import X.InterfaceC1969707gq;
import X.InterfaceC2238708j8;
import X.InterfaceC867630Xu2;
import X.InterfaceC868600Xvb;
import X.InterfaceC887950Yli;
import X.InterfaceC889160Ynf;
import X.InterfaceC897950Z4k;
import Y.ACListenerS104S0300000_21;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.account.service.ITwiceVerifyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.controller.CommerceController;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService;
import com.ss.android.ugc.aweme.flowfeed.utils.FlowFeedInteractUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.e0;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.mob.EnterMusicDetailFailedMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS92S1300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class MixItemInteractListener implements InterfaceC868600Xvb, InterfaceC2238708j8<C21629419e5>, InterfaceC1969707gq, InterfaceC1050370dKa, InterfaceC1049990dJy, InterfaceC889160Ynf, InterfaceC867630Xu2, InterfaceC1073240dvT, InterfaceC1068720doB, InterfaceC1052840dOZ {
    public final InterfaceC1073290dvY a;
    public C1093670eSQ b;
    public ICommentInputManager c;
    public final int d;
    public final Lazy e;
    public boolean f;
    public Aweme g;
    public InterfaceC1052130dNQ h;
    public CommerceController i;
    public boolean j;
    public String k;
    public InterfaceC887950Yli l;

    /* renamed from: m, reason: collision with root package name */
    public C21629419e5 f9506m;
    public ItemDeletePresenter n;

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void FD() {
    }

    @Override // X.InterfaceC1049990dJy
    public final void J61(Map<Pair<String, String>, Boolean> map) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJIILJJIL() {
    }

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void RN0() {
    }

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void Sl0(Map map, String str, CommentDeleteData commentDeleteData, Boolean bool) {
    }

    @Override // X.InterfaceC1052840dOZ
    public final void h() {
    }

    @Override // X.InterfaceC1049990dJy
    public final void p90(Exception exc) {
    }

    @Override // X.InterfaceC1052840dOZ
    public final void seek(float f) {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:32|(1:34)|35|(1:37)|38|(1:40)(1:55)|41|(1:43)(1:54)|44|(1:46)(1:53)|47|(1:51)|52|58|59|360|60|356|61|(1:63)|(2:364|64)|75|(1:77)|78|362|79|82|(1:84)|85|(1:87)|(1:89)|(1:91)|92|(1:94)|95|(1:97)|98|99) */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0271, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0272, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.s.a.u.aw.d.mix.sea58", "tliv", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r2 = kotlin.ResultKt.createFailure(r7);
        kotlin.Result.m1866constructorimpl(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:377:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c5  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // X.InterfaceC867630Xu2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r44, com.ss.android.ugc.aweme.feed.model.Aweme r45, com.ss.android.ugc.aweme.profile.model.User r46, X.C867640Xu3 r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener.LIZ(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User, X.0Xu3):void");
    }

    public final String LJJ() {
        return this.a.getKeyword();
    }

    public final String LJJI() {
        return this.a.o2();
    }

    @Override // X.InterfaceC868510XvS
    public final AbstractC1023460cdB LJJIJIIJIL() {
        return getModel();
    }

    public final Fragment getFragment() {
        return this.a.getFragment();
    }

    @Override // X.InterfaceC868510XvS
    public final AbstractC1023460cdB<?, ?> getModel() {
        return this.a.getModel();
    }

    public final FragmentActivity LJIJJ() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final C1213540hZl LJJIIZ() {
        return (C1213540hZl) this.e.getValue();
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLIL() {
        return Intrinsics.areEqual(this.a.isPlaying(), Boolean.TRUE);
    }

    public final Context getContext() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            return fragment.getContext();
        }
        return null;
    }

    public final SearchResultParam LJJIII() {
        InterfaceC897950Z4k interfaceC897950Z4k;
        ActivityResultCaller fragment = getFragment();
        if (!(fragment instanceof InterfaceC897950Z4k) || (interfaceC897950Z4k = (InterfaceC897950Z4k) fragment) == null) {
            return null;
        }
        return interfaceC897950Z4k.UT();
    }

    public final void LJJJ() {
        if (this.c == null) {
            CommentService.LIZ.getClass();
            CommentInputManager commentInputManagerLLJLLIL = CommentServiceImpl.LLLL().LLJLLIL(getFragment(), new AbstractC1055390dSg() { // from class: X.0dvc
                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return this.LIZ;
                }

                @Override // X.AbstractC1055390dSg
                public final Aweme LIZIZ() {
                    return this.LIZ.g;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    int i;
                    if (this.LIZ.j) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    return Integer.valueOf(i);
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return this.LIZ.a.getEventType();
                }
            }, CommentPublishScene.SEARCH, null);
            this.c = commentInputManagerLLJLLIL;
            Intrinsics.checkNotNull(commentInputManagerLLJLLIL);
            commentInputManagerLLJLLIL.LJIILJJIL();
            commentInputManagerLLJLLIL.build();
            commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0dvX
                @Override // X.AbstractC1054300dQv
                public final Comment LIZ() {
                    this.LIZ.getClass();
                    return null;
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    String str;
                    Intrinsics.checkNotNullParameter(param, "param");
                    MixItemInteractListener mixItemInteractListener = this.LIZ;
                    mixItemInteractListener.getClass();
                    FollowStatisticsServiceImpl.LJJI().LJIIL(mixItemInteractListener.g, mixItemInteractListener.LJIL(true), "");
                    param.LJ = mixItemInteractListener.g;
                    param.LJI = null;
                    param.LJIIJJI = mixItemInteractListener.LJIL(true);
                    if (param.LJIIIZ != 3) {
                        str = "click_comment_box";
                    } else {
                        str = "repost_comment";
                    }
                    param.LJJLIIIJ = str;
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    MixItemInteractListener mixItemInteractListener = this.LIZ;
                    ICommentInputManager iCommentInputManager = mixItemInteractListener.c;
                    String awemeId = null;
                    if (iCommentInputManager != null) {
                        Intrinsics.checkNotNull(iCommentInputManager);
                        iCommentInputManager.LJ();
                        ICommentInputManager iCommentInputManager2 = mixItemInteractListener.c;
                        Intrinsics.checkNotNull(iCommentInputManager2);
                        iCommentInputManager2.K7(null);
                    }
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    Context context = mixItemInteractListener.getContext();
                    Intrinsics.checkNotNull(context);
                    Intrinsics.checkNotNull(commentResponse);
                    commentServiceLLLL.LJJIIZ(context, commentResponse);
                    Comment comment = commentResponse.comment;
                    InterfaceC1073290dvY interfaceC1073290dvY = mixItemInteractListener.a;
                    Aweme aweme = mixItemInteractListener.g;
                    Intrinsics.checkNotNull(aweme);
                    interfaceC1073290dvY.LLLIZZ(comment, aweme.getAid());
                    mixItemInteractListener.f = true;
                    Aweme aweme2 = mixItemInteractListener.g;
                    Intrinsics.checkNotNull(aweme2);
                    String aid = aweme2.getAid();
                    if (comment != null) {
                        awemeId = comment.getAwemeId();
                    }
                    if (TextUtils.equals(aid, awemeId) && C1975207hj.LIZ(mixItemInteractListener.g)) {
                        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                        c19810812WhLIZ.LJ(mixItemInteractListener.g);
                        c19810812WhLIZ.LIZ = "result_ad";
                        c19810812WhLIZ.LIZIZ = UGCMonitor.EVENT_COMMENT;
                        c19810812WhLIZ.LJIIJ(mixItemInteractListener.LJIJJ());
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) {
                    int i2;
                    boolean z;
                    String str;
                    MixItemInteractListener mixItemInteractListener = this.LIZ;
                    mixItemInteractListener.getClass();
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    Context context = mixItemInteractListener.getContext();
                    if (i == 3) {
                        i2 = R.string.__res_0x7f113306;
                    } else {
                        i2 = R.string.__res_0x7f111649;
                    }
                    commentServiceLLLL.LJIIZILJ(context, exc, i2, false);
                    if (comment != null && !TextUtils.isEmpty(comment.getText())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (i == 3) {
                        InterfaceC1067380dm1 interfaceC1067380dm1LJFF = C1093580eSH.LIZIZ.LJFF();
                        String strLJIL = mixItemInteractListener.LJIL(true);
                        Aweme aweme = mixItemInteractListener.g;
                        if (mixItemInteractListener.j) {
                            str = "click_repost_button";
                        } else {
                            str = "click_comment";
                        }
                        interfaceC1067380dm1LJFF.LJIIIZ(strLJIL, aweme, "list", str, false, z);
                    }
                }
            });
            commentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0dva
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZJ(String str) {
                    String aid;
                    MixItemInteractListener mixItemInteractListener = this.LIZ;
                    Aweme aweme = mixItemInteractListener.g;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    String strLJIL = mixItemInteractListener.LJIL(true);
                    String authorUid = "";
                    if (aweme == null) {
                        aid = "";
                    } else {
                        aid = aweme.getAid();
                        authorUid = aweme.getAuthorUid();
                    }
                    commentServiceLLLL.LJJJLIIL(str, strLJIL, aid, authorUid);
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
                    MixItemInteractListener mixItemInteractListener = this.LIZ;
                    if (bool != null && bool.booleanValue()) {
                        mixItemInteractListener.j = false;
                        mixItemInteractListener.LJJIL(null, false);
                    } else {
                        mixItemInteractListener.getClass();
                    }
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZIZ(int i, String str) {
                    String aid;
                    MixItemInteractListener mixItemInteractListener = this.LIZ;
                    Aweme aweme = mixItemInteractListener.g;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    String strLJIL = mixItemInteractListener.LJIL(true);
                    String authorUid = "";
                    if (aweme == null) {
                        aid = "";
                    } else {
                        aid = aweme.getAid();
                        authorUid = aweme.getAuthorUid();
                    }
                    commentServiceLLLL.LJJIZ(i, str, strLJIL, aid, authorUid);
                }
            });
        }
        ICommentInputManager iCommentInputManager = this.c;
        Intrinsics.checkNotNull(iCommentInputManager);
        iCommentInputManager.LJII(null, null, null);
    }

    public final int LJIJJLI(String str) {
        return this.a.getAwemePosition(str);
    }

    public final String LJIL(boolean z) {
        return this.a.getEnterFrom(true);
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
        this.a.resumeVideo();
        return true;
    }

    @Override // X.InterfaceC1073240dvT
    public final void Nx(Exception exc) {
        if (exc != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
        }
    }

    public MixItemInteractListener(InterfaceC1073290dvY ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.a = ability;
        this.d = 9;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 582));
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean B(C1053950dQM c1053950dQM) {
        if (Intrinsics.areEqual(this.a.isPlaying(), Boolean.TRUE)) {
            this.a.pauseVideo();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1050370dKa
    public final void yz(CommentDiggResponse commentDiggResponse) {
        InterfaceC1073290dvY interfaceC1073290dvY = this.a;
        Aweme aweme = this.g;
        Intrinsics.checkNotNull(aweme);
        interfaceC1073290dvY.e0(-1, aweme.getAid(), null, commentDiggResponse.getCid());
        LJJIJLIJ(commentDiggResponse.getCid(), true);
    }

    public final void LJIILLIIL(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("event_params");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("search_params")) != null) {
                jSONObjectOptJSONObject.put("pipeline_version", 1);
                jSONObjectOptJSONObject.put("enter_from", this.a.getEventType());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.mix2", "apipve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final JSONObject LJIIZILJ(Aweme aweme) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", C1IUN.LIZJ.getSearchId("general_search"));
            jSONObject.put("search_result_id", aweme.getAid());
            jSONObject.put("search_method", "video_anchor");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.mix2", "con6seapar", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(org.json.JSONObject r15) throws org.json.JSONException {
        /*
            r14 = this;
            r2 = 0
            if (r15 == 0) goto L4
            goto L6
        L4:
            r3 = r2
            goto L23
        L6:
            java.lang.String r0 = "event_params"
            org.json.JSONObject r1 = r15.optJSONObject(r0)     // Catch: java.lang.Exception -> L3d
            if (r1 == 0) goto L4
            java.lang.String r0 = "search_params"
            org.json.JSONObject r3 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L3d
            if (r3 == 0) goto L23
            java.lang.String r1 = "previous_page"
            java.lang.String r0 = "general_search"
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L3d
            java.lang.String r1 = "search_jump"
            r0 = 1
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L3d
        L23:
            androidx.fragment.app.Fragment r0 = r14.getFragment()     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L2d
            android.view.View r2 = r0.getView()     // Catch: java.lang.Exception -> L3d
        L2d:
            r4 = 0
            java.lang.String r10 = "c0.d0"
            java.lang.String r11 = ""
            r13 = 1
            r5 = r4
            r6 = r4
            r7 = r4
            r8 = r4
            r9 = r4
            r12 = r4
            X.C615610NyW.LIZIZ(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L3d
            return
        L3d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.ui.fee1.mix1.mix2"
            java.lang.String r0 = "cbtmid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener.LJIJ(org.json.JSONObject):void");
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIFFI(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNull(aweme);
        if (!AccountProxyService.userService().isLogin()) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = "";
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String eventType = this.a.getEventType();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aid);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(currentActivity, eventType, "click_repost_button", c0vss.LIZ);
            return;
        }
        this.g = aweme;
        this.j = true;
        LJJJ();
        LJJIL(aweme, true);
        C1093580eSH.LIZIZ.LJFF().LJIIJJI(this.g, LJIL(true));
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIZI(Aweme aweme) {
        String string;
        String aid;
        if (!AccountProxyService.userService().isLogin()) {
            FragmentActivity fragmentActivityLJIJJ = LJIJJ();
            if (fragmentActivityLJIJJ != null) {
                string = fragmentActivityLJIJJ.getString(R.string.__res_0x7f111618);
            } else {
                string = null;
            }
            FragmentActivity fragmentActivityLJIJJ2 = LJIJJ();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = "";
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(fragmentActivityLJIJJ2, "homepage_hot", "click_comment_emotion", c0vss.LIZ);
            return;
        }
        this.g = aweme;
        LJJJ();
        LJJIL(aweme, true);
    }

    @Override // X.InterfaceC1073240dvT
    public void onEvent(C1073220dvR c1073220dvR) {
        String str;
        if (c1073220dvR == null) {
            return;
        }
        int i = c1073220dvR.LIZIZ;
        if (i == 1) {
            if (hashCode() == 0 && getFragment().isVisible() && getFragment().isResumed()) {
                InterfaceC1067380dm1 interfaceC1067380dm1LJFF = C1093580eSH.LIZIZ.LJFF();
                String strLJIL = LJIL(true);
                if (this.j) {
                    str = "click_repost_button";
                } else {
                    str = "click_comment";
                }
                interfaceC1067380dm1LJFF.LJIIIZ(strLJIL, null, "list", str, true, false);
            }
            ICommentInputManager iCommentInputManager = this.c;
            if (iCommentInputManager != null) {
                Intrinsics.checkNotNull(iCommentInputManager);
                iCommentInputManager.K7(null);
            }
            this.a.LLLLJI(c1073220dvR.LIZ);
        } else if (i == 2) {
            this.a.LLILZIL(c1073220dvR.LIZ);
        }
        this.f = true;
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Aweme awemeLIZJ;
        InterfaceC887950Yli interfaceC887950Yli;
        if (!this.a.isViewValid() || c21629419e5 == null) {
            return;
        }
        int i = c21629419e5.LIZ;
        if (i != 1) {
            C0LNP c0lnpLIZLLL = null;
            if (i != 2) {
                if (i == 28) {
                    this.a.LLJJIII(null, false);
                    return;
                }
                return;
            }
            if (!NetworkStateManager.getInstance().LIZ()) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            Object obj = c21629419e5.LIZIZ;
            if (obj instanceof DeleteItemParam) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.DeleteItemParam");
                DeleteItemParam deleteItemParam = (DeleteItemParam) obj;
                awemeLIZJ = deleteItemParam.LIZJ();
                c0lnpLIZLLL = deleteItemParam.LIZLLL();
                if (TextUtils.isEmpty(awemeLIZJ.getAid())) {
                    return;
                }
            } else if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                awemeLIZJ = (Aweme) obj;
                if (TextUtils.isEmpty(awemeLIZJ.getAid())) {
                    return;
                }
            } else {
                return;
            }
            if (awemeLIZJ.getAwemeType() == 13) {
                if (this.l == null) {
                    this.l = C1093580eSH.LIZIZ.LJI(this);
                }
                String aid = awemeLIZJ.getAid();
                if (aid == null || (interfaceC887950Yli = this.l) == null) {
                    return;
                }
                interfaceC887950Yli.deleteForward(aid);
                return;
            }
            if (this.n == null) {
                ItemDeletePresenter itemDeletePresenter = new ItemDeletePresenter();
                this.n = itemDeletePresenter;
                itemDeletePresenter.bindModel(new C1068580dnx());
                ItemDeletePresenter itemDeletePresenter2 = this.n;
                if (itemDeletePresenter2 != null) {
                    itemDeletePresenter2.LJJ(this);
                }
            }
            this.f9506m = c21629419e5;
            ItemDeletePresenter itemDeletePresenter3 = this.n;
            if (itemDeletePresenter3 == null) {
                return;
            }
            itemDeletePresenter3.sendRequest(awemeLIZJ.getAid(), c0lnpLIZLLL);
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            if (getContext() != null) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            return;
        }
        Object obj2 = c21629419e5.LIZIZ;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
        Aweme aweme = (Aweme) obj2;
        if (aweme.getAuthor() == null || this.b == null) {
            return;
        }
        FlowFeedCommonService flowFeedCommonServiceLIZ = C0Z1W.LIZ();
        FragmentActivity fragmentActivityLJIJJ = LJIJJ();
        Intrinsics.checkNotNull(fragmentActivityLJIJJ);
        C1093670eSQ c1093670eSQ = this.b;
        Intrinsics.checkNotNull(c1093670eSQ);
        String str = c1093670eSQ.c;
        Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
        flowFeedCommonServiceLIZ.showReportDialog(aweme, fragmentActivityLJIJJ, str);
    }

    public final void LJJIL(Aweme aweme, boolean z) {
        this.a.LLJJIII(aweme, z);
    }

    public static boolean LJJIJIL(Aweme aweme, String str) {
        if (aweme.getAuthor() != null) {
            User author = aweme.getAuthor();
            Intrinsics.checkNotNull(author);
            if (author.getFollowStatus() == 0 && Intrinsics.areEqual("homepage_follow", str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteFailed(Exception exc, C0LNP c0lnp) {
        ITwiceVerifyService iTwiceVerifyServiceLIZIZ = TwiceVerifyManager.LIZIZ();
        FragmentActivity fragmentActivityLJIJJ = LJIJJ();
        if (exc == null) {
            Intrinsics.checkNotNull(exc, "null cannot be cast to non-null type java.lang.Exception");
            exc = new Exception(exc);
        }
        iTwiceVerifyServiceLIZIZ.LIZ(fragmentActivityLJIJJ, exc, new SingleObserver<String>() { // from class: X.0dvb
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.LJIJJ() != null) {
                    DmtToast.makeNeutralToast(this.a.LJIJJ(), R.string.__res_0x7f11232c).show();
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String s) {
                Intrinsics.checkNotNullParameter(s, "s");
                MixItemInteractListener mixItemInteractListener = this.a;
                C21629419e5 c21629419e5 = mixItemInteractListener.f9506m;
                if (c21629419e5 != null) {
                    mixItemInteractListener.onInternalEvent(c21629419e5);
                }
                this.a.f9506m = null;
            }
        });
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteSuccess(String str, C0LNP c0lnp) {
        if (c0lnp != null) {
            c0lnp.LIZ(LJIJJ());
        }
        EventBusWrapper.post(new C21629419e5(2, str));
        this.a.LLILZIL(str);
    }

    @Override // X.InterfaceC1049990dJy
    public final void GI(String str, CommentGuideInfo commentGuideInfo) throws JSONException {
        this.f = true;
        InterfaceC1073290dvY interfaceC1073290dvY = this.a;
        Aweme aweme = this.g;
        Intrinsics.checkNotNull(aweme);
        interfaceC1073290dvY.LJJLIIIJJI(aweme.getAid(), str);
        if (this.g != null) {
            new HashMap().put("cid", str);
            Aweme aweme2 = this.g;
            Intrinsics.checkNotNull(aweme2);
            String aid = aweme2.getAid();
            String strLJIL = LJIL(true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", str);
            EventBusWrapper.post(new C889680YoV(aid, "comment_delete", strLJIL, jSONObject));
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZIZ(Aweme aweme, List<String> list) {
        if (aweme != null && list != null && !CollectionUtils.isEmpty(list)) {
            AlertDialogHelper alertDialogHelper = new AlertDialogHelper(LJIJJ());
            alertDialogHelper.setItems((CharSequence[]) list.toArray(new String[0]), new ACListenerS104S0300000_21(this, aweme, list, 0));
            alertDialogHelper.show();
            C843103Ba.LIZ(aweme, LJIL(true));
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJJJI(String str, String str2) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", LJIL(true));
        smartRouteBuildRoute.withParam("uid", str);
        smartRouteBuildRoute.withParam("sec_userid", str2);
        smartRouteBuildRoute.open();
    }

    public static void LJIIIZ(AwemeRawAd awemeRawAd, JSONObject jSONObject) throws JSONException {
        if (awemeRawAd == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_params");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("log_extra", awemeRawAd.getLogExtra()));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            jSONObjectOptJSONObject.putOpt("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("event_params").optJSONObject("search_params");
            String str = C1176270gbe.LJIILL;
            String creativeIdStr = awemeRawAd.getCreativeIdStr();
            awemeRawAd.getLogExtra();
            C876050YIe.LJII(jSONObjectOptJSONObject2, str, creativeIdStr, C877410YNk.LJIILJJIL(awemeRawAd));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jSONObject.optString("event_list"));
            sb.append(",order_submit_success");
            jSONObject.put("event_list", StringBuilderCache.release(sb));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.mix2", "aemaj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC889160Ynf
    public final void LJFF(JSONObject jSONObject, Aweme aweme) {
        Context context;
        String strOptString;
        String strOptString2;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || (context = getContext()) == null) {
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(context);
            return;
        }
        LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean(0);
        String str = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("impr_id")) == null) {
            strOptString = "";
        }
        longPressDialogMobBean.LJII(strOptString);
        if (jSONObject != null && (strOptString2 = jSONObject.optString("enter_from")) != null) {
            str = strOptString2;
        }
        C1090860eNt c1090860eNt = new C1090860eNt(context, aweme, getFragment(), str, "long_press", 0, null, new Bundle());
        Bundle bundle = c1090860eNt.LJII;
        if (bundle != null) {
            bundle.putString("action_page", "search_result_all_cover");
        }
        ShareProxyService.shareService().showSocialActionsPanel(c1090860eNt);
    }

    @Override // X.InterfaceC889160Ynf
    public final void LJII(JSONObject jSONObject, Aweme aweme) {
        if (getFragment() != null && getFragment().isVisible() && this.b != null) {
            this.g = aweme;
            C1068920doV c1068920doV = new C1068920doV();
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("rank");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                c1068920doV.LIZ.LIZIZ = strOptString;
            }
            C1093680eSR c1093680eSR = c1068920doV.LIZ;
            c1093680eSR.LJIIIIZZ = "time_line";
            C1093670eSQ c1093670eSQ = this.b;
            if (c1093670eSQ != null) {
                c1093670eSQ.LJIIJ(LJIJJ(), aweme, c1093680eSR);
            }
            this.a.LLJJIII(aweme, false);
        }
    }

    public final void LJJIJLIJ(String str, boolean z) {
        String str2;
        int i;
        if (this.g != null) {
            boolean zEquals = TextUtils.equals(ProfileManager.VERSION, this.k);
            if (zEquals) {
                str2 = "comment_digg";
            } else {
                str2 = "comment_digg_cancel";
            }
            if (zEquals == z) {
                i = 1;
            } else {
                i = 0;
            }
            HashMap map = new HashMap();
            map.put("cid", str);
            map.put("is_digged", Integer.valueOf(i));
            Aweme aweme = this.g;
            Intrinsics.checkNotNull(aweme);
            EventBusWrapper.post(new C889680YoV(aweme.getAid(), str2, LJIL(true), new JSONObject(map)));
        }
    }

    @Override // X.InterfaceC1050370dKa
    public final void p6(Exception exc, String str) {
        Context context;
        Aweme aweme;
        int i;
        LJJIJLIJ(str, false);
        if (!SearchIterationCodeSettings.LIZIZ("fix_like_comment_when_block") && (context = getContext()) != null && (aweme = this.g) != null) {
            if (Intrinsics.areEqual(this.k, ProfileManager.VERSION)) {
                i = R.string.__res_0x7f112497;
            } else {
                i = R.string.__res_0x7f11b4dc;
            }
            C819590Vyk.LJFF(context, exc, i);
            this.a.e0(-1, aweme.getAid(), Boolean.valueOf(!TextUtils.equals(ProfileManager.VERSION, this.k)), str);
            this.k = ProfileManager.VERSION;
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIJ(Aweme aweme, View view) throws JSONException {
        if (aweme != null && aweme.getPromotion() != null && aweme.getAuthor() != null) {
            LJJIL(aweme, true);
            if (this.i != null) {
                new C21629419e5(24, aweme);
                String strLJIL = LJIL(true);
                JSONObject jSONObject = new JSONObject();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (TextUtils.equals(strLJIL, "general_search")) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObjectLJIIZILJ = LJIIZILJ(aweme);
                        jSONObject2.put("carrier_source", "general_search");
                        jSONObject2.put("source_method", "video_cart_tag");
                        jSONObject2.put("product_activity_type", "nonactivity");
                        jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        jSONObject2.put("search_method", "video_anchor");
                        jSONObject2.put("search_id", C1IUN.LIZJ.getSearchId("general_search"));
                        strLJIL = "search_ecommerce";
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        jSONObject.put("search_params", jSONObjectLJIIZILJ);
                        e0.LIZ(view, jSONObjectLJIIZILJ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.mix2", "osho9iccl", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                FragmentActivity fragmentActivityLJIJJ = LJIJJ();
                Intrinsics.checkNotNull(fragmentActivityLJIJJ);
                SimplePromotion promotion = aweme.getPromotion();
                Intrinsics.checkNotNull(strLJIL);
                iCommerceServiceLIZIZ.onFeedAnchorClick(fragmentActivityLJIJJ, aweme, promotion, true, strLJIL, "click_shopping_cart", "video_cart_tag", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "feed_tag", jSONObject, null, null, null, null, -1, null, null, Boolean.FALSE, null, null);
                FollowStatisticsServiceImpl.LJJI().LJIJ(aweme, LJIL(true));
            }
        }
    }

    public final String LJJII(Aweme aweme, Map<String, String> map, Function1<? super HashMap<String, String>, Unit> function1) {
        HashMap map2 = new HashMap();
        C1IUN c1iun = C1IUN.LIZJ;
        map2.put("search_id", c1iun.getSearchId("general_search"));
        map2.put("search_keyword", c1iun.E());
        map2.put("enter_from", "general_search");
        map2.put("token_type", SearchCardMobHelper.LIZLLL(aweme));
        map2.put("pipeline_version", ProfileManager.VERSION);
        C1074280dx9.LIZIZ(map2, getContext(), LJJIII());
        if (map != null) {
            map2.putAll(map);
        }
        if (aweme != null) {
            map2.put("list_item_id", aweme.getAid());
            map2.put("search_result_id", aweme.getAid());
            if (function1 != null) {
                function1.invoke(map2);
            }
            String strMergeSearchParamsFromDcm = EventTrackingUtils.mergeSearchParamsFromDcm(GsonUtil.toJson(map2), aweme.getDcmInfo());
            Intrinsics.checkNotNullExpressionValue(strMergeSearchParamsFromDcm, "mergeSearchParamsFromDcm(...)");
            return strMergeSearchParamsFromDcm;
        }
        if (function1 != null) {
            function1.invoke(map2);
        }
        String json = GsonUtil.toJson(map2);
        Intrinsics.checkNotNull(json);
        return json;
    }

    @Override // X.InterfaceC868600Xvb
    public final void LJJIZ(Aweme aweme, View view, View view2) {
        Aweme forwardItem;
        Context context;
        Aweme forwardItem2;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (aweme != null) {
            if (aweme.getAwemeType() == 13) {
                forwardItem = aweme.getForwardItem();
            } else {
                forwardItem = aweme;
            }
            if (view != null && (context = view.getContext()) != null && forwardItem != null && forwardItem.getMusic() != null) {
                Music music = forwardItem.getMusic();
                Intrinsics.checkNotNull(music);
                if (music.isOriginMusic()) {
                    SmartRouter.buildRoute(context, "aweme://music/category/").open();
                    Intrinsics.checkNotNull(aweme);
                    if (aweme.getAwemeType() == 13) {
                        forwardItem2 = aweme.getForwardItem();
                    } else {
                        forwardItem2 = aweme;
                    }
                    int iLJIJJLI = LJIJJLI(aweme.getAid());
                    String strLJJ = LJJ();
                    Intrinsics.checkNotNull(forwardItem2);
                    C0YSV.LJIIIZ(view2, iLJIJJLI, strLJJ, forwardItem2.getMusic(), aweme, string);
                }
            }
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIIL(Aweme aweme, View view, View view2) {
        if (this.a.isViewValid() && this.b != null && aweme != null) {
            String strLJIL = LJIL(true);
            ClickMoreButtonEvent clickMoreButtonEvent = new ClickMoreButtonEvent();
            clickMoreButtonEvent.LJJJJZ = aweme.getAuthorUid();
            clickMoreButtonEvent.LIZJ = LJIL(true);
            clickMoreButtonEvent.LJJLIIIJILLIZJL = strLJIL;
            clickMoreButtonEvent.LJJJJIZL(aweme);
            clickMoreButtonEvent.LJJJJZI = "list";
            clickMoreButtonEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "click_more_button", strLJIL));
            if (aweme.isPureText()) {
                Intrinsics.checkNotNull(view2);
                clickMoreButtonEvent.LIZLLL("token_type", C1184410gom.LIZ(view2).LJJIIZI);
            }
            Intrinsics.checkNotNull(clickMoreButtonEvent);
            C1074280dx9.LIZ(clickMoreButtonEvent, getContext(), LJJIII());
            EventTrackingUtils.mergeBtmReportParams(clickMoreButtonEvent, SearchBtmProvider.INSTANCE.getCardMoreButtonBtm(aweme), view);
            EventTrackingUtils.mergeSearchParamsFromDcm(clickMoreButtonEvent, aweme.getDcmInfo(), Boolean.FALSE);
            clickMoreButtonEvent.post();
            C1068920doV c1068920doV = new C1068920doV();
            Map<? extends String, ? extends String> map = MapsKt__MapsJVMKt.mapOf(new Pair("tag", "result_ad"));
            Intrinsics.checkNotNullParameter(map, "map");
            c1068920doV.LIZ.LJIILIIL.putAll(map);
            LJJII(aweme, null, null);
            c1068920doV.LIZ.getClass();
            InterfaceC1067450dm8 interfaceC1067450dm8 = new InterfaceC1067450dm8() { // from class: X.0dvZ
                @Override // X.InterfaceC1067450dm8
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 parentTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                public final void w9(C03B7 params) {
                    String fromGroupId;
                    JSONObject jSONObject;
                    String str;
                    SearchEnterParam searchEnterParam;
                    Intrinsics.checkNotNullParameter(params, "params");
                    SearchResultParam searchResultParamLJJIII = this.a.LJJIII();
                    if (searchResultParamLJJIII != null && (searchEnterParam = searchResultParamLJJIII.getSearchEnterParam()) != null) {
                        fromGroupId = searchEnterParam.getFromGroupId();
                    } else {
                        fromGroupId = null;
                    }
                    params.LIZJ(fromGroupId, "hashtag_from_group_id", false, "default");
                    Object objLIZ = C03B7.LIZ(params, "search_params", null, 6);
                    if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null || (jSONObject = StringExt_androidKt.toJSONObjectOrNull(str)) == null) {
                        jSONObject = new JSONObject();
                    }
                    C1074280dx9.LIZIZ(jSONObject, this.a.getContext(), searchResultParamLJJIII);
                    params.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "search_params", true, "default");
                }
            };
            C1093680eSR c1093680eSR = c1068920doV.LIZ;
            c1093680eSR.LJI = interfaceC1067450dm8;
            c1093680eSR.LJIIIIZZ = "time_line";
            C1093670eSQ c1093670eSQ = this.b;
            if (c1093670eSQ != null) {
                c1093670eSQ.LJIIJ(LJIJJ(), aweme, c1093680eSR);
            }
            LJJIL(aweme, false);
        }
    }

    @Override // X.InterfaceC868600Xvb
    public final void LJIIJ(Aweme aweme, View view, View view2) {
        Aweme forwardItem;
        Aweme forwardItem2;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intrinsics.checkNotNull(view);
        if (aweme != null) {
            if (aweme.getAwemeType() == 13) {
                forwardItem = aweme.getForwardItem();
                if (forwardItem == null) {
                    return;
                }
            } else {
                forwardItem = aweme;
            }
            if (forwardItem.getMusic() != null) {
                IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(IMusicService.class));
                Music music = forwardItem.getMusic();
                Intrinsics.checkNotNull(music);
                String aid = "";
                if (!iMusicService.LIZ(music.convertToMusicModel(), view.getContext(), true)) {
                    EnterMusicDetailFailedMobEvent enterMusicDetailFailedMobEvent = new EnterMusicDetailFailedMobEvent();
                    enterMusicDetailFailedMobEvent.LJJIJIL("");
                    enterMusicDetailFailedMobEvent.LJJIFFI("");
                    Music music2 = forwardItem.getMusic();
                    Intrinsics.checkNotNull(music2);
                    enterMusicDetailFailedMobEvent.LJJIL(music2.getMid());
                    enterMusicDetailFailedMobEvent.LJJIJIIJI("video_at");
                    enterMusicDetailFailedMobEvent.post();
                    return;
                }
                Context context = view.getContext();
                JSONObject jSONObject = new JSONObject();
                SearchJson searchJson = SearchJson.LIZ;
                String strLIZLLL = C1176270gbe.LIZLLL();
                searchJson.getClass();
                SearchJson.LJFF(jSONObject, "search_id", strLIZLLL);
                SearchJson.LJFF(jSONObject, "search_result_id", aweme.getAid());
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                Activity activity = (Activity) context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://music/detail/");
                Music music3 = forwardItem.getMusic();
                Intrinsics.checkNotNull(music3);
                sb.append(music3.getMid());
                C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                c1b0h.LIZIZ("process_id", string);
                c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (!TextUtils.isEmpty(forwardItem.getAid())) {
                    aid = forwardItem.getAid();
                }
                c1b0h.LIZIZ("aweme_id", aid);
                c2249061Cth.LJI(activity, c1b0h.LIZJ());
                Intrinsics.checkNotNull(aweme);
                if (aweme.getAwemeType() == 13) {
                    forwardItem2 = aweme.getForwardItem();
                } else {
                    forwardItem2 = aweme;
                }
                int iLJIJJLI = LJIJJLI(aweme.getAid());
                String strLJJ = LJJ();
                Intrinsics.checkNotNull(forwardItem2);
                C0YSV.LJIIIZ(view2, iLJIJJLI, strLJJ, forwardItem2.getMusic(), aweme, string);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJZLJL(Aweme aweme, Comment comment, int i) {
        boolean z;
        boolean z2;
        Comment comment2;
        String cid;
        List<Comment> commentList;
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        if (aweme != null && comment != null) {
            this.g = aweme;
            if (comment.getUserDigged() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.k = ProfileManager.VERSION;
            } else {
                this.k = "2";
            }
            if (comment.getUser() != null) {
                User user = comment.getUser();
                Intrinsics.checkNotNull(user);
                user.getUid();
            }
            if (this.h == null) {
                CommentService.LIZ.getClass();
                CommentDiggPresenter commentDiggPresenterLLLILZLLLI = CommentServiceImpl.LLLL().LLLILZLLLI();
                this.h = commentDiggPresenterLLLILZLLLI;
                if (commentDiggPresenterLLLILZLLLI != null) {
                    commentDiggPresenterLLLILZLLLI.LJJ(this);
                }
            }
            InterfaceC1052130dNQ interfaceC1052130dNQ = this.h;
            String str = "";
            if (interfaceC1052130dNQ != null) {
                C1041440d6B c1041440d6B = new C1041440d6B();
                c1041440d6B.LIZIZ = comment.getCid();
                c1041440d6B.LIZLLL = comment.getAwemeId();
                c1041440d6B.LJFF = this.k;
                c1041440d6B.LIZ = this.a.getEventType();
                c1041440d6B.LJII = aweme.isAwemeFromXiGua() ? 1 : 0;
                c1041440d6B.LJIIIIZZ = C1044620dBJ.LJIIJJI(comment);
                c1041440d6B.LJIIIZ = "";
                interfaceC1052130dNQ.LJIJ(new C1050350dKY(c1041440d6B));
            }
            if (LJIJJ() != null) {
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                FragmentActivity fragmentActivityLJIJJ = LJIJJ();
                Intrinsics.checkNotNull(fragmentActivityLJIJJ);
                commentServiceLLLL.LJZL(fragmentActivityLJIJJ, comment, z);
            }
            HashMap<String, Object> map = new HashMap<>();
            SearchMixFeed searchMixFeedX = this.a.x(aweme.getAid());
            if (searchMixFeedX != null && (commentList = searchMixFeedX.getCommentList()) != null && (!commentList.isEmpty())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                map.put("has_out_comment", ProfileManager.VERSION);
                List<Comment> commentList2 = searchMixFeedX.getCommentList();
                if (commentList2 != null && (comment2 = commentList2.get(0)) != null && (cid = comment2.getCid()) != null) {
                    str = cid;
                }
                map.put("out_comment_id", str);
            } else {
                map.put("has_out_comment", "0");
            }
            if (TextUtils.equals(ProfileManager.VERSION, this.k)) {
                map.put("search_id", C1IUN.LIZJ.getSearchId("general_search"));
                map.put("search_result_id", aweme.getAid());
                map.put("search_keyword", LJJ());
                C1074280dx9.LIZIZ(map, getContext(), LJJIII());
                FollowStatisticsServiceImpl.LJJI().LIZ(this.g, comment, LJIL(true), i, map);
                return;
            }
            CommentServiceImpl.LLLL().LLILZ(LJIL(true), aweme, comment, null, map);
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJI(View view, View view2, Aweme aweme, User user) throws JSONException {
        LIZ(view2, aweme, user, null);
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIILIIL(View view, View view2, Aweme aweme, User user) {
        Intrinsics.checkNotNull(aweme);
        Intrinsics.checkNotNull(user);
        LJ(view2, aweme, user, null);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIJIIJI(Aweme aweme, User user, Comment comment, Map map) {
        Intrinsics.checkNotNull(aweme);
        if (aweme.isAwemeFromXiGua()) {
            EventBusWrapper.post(new C863910Xo2(aweme, user, 0));
            return;
        }
        FlowFeedInteractUtils flowFeedInteractUtils = FlowFeedInteractUtils.LIZ;
        Intrinsics.checkNotNull(user);
        String uid = user.getUid();
        Intrinsics.checkNotNull(uid);
        flowFeedInteractUtils.onCommentAvatarClick(aweme, uid, user.getSecUid(), LJIJJ(), LJIL(true), "list", user.getFollowStatus(), comment, map);
    }

    @Override // X.InterfaceC889160Ynf
    public final void LJIIIIZZ(Aweme aweme, Comment comment, int i, boolean z) {
        boolean z2;
        String str;
        if (aweme != null) {
            this.g = aweme;
            if (comment.getUserDigged() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            this.k = str;
            if (this.h == null) {
                CommentService.LIZ.getClass();
                CommentDiggPresenter commentDiggPresenterLLLILZLLLI = CommentServiceImpl.LLLL().LLLILZLLLI();
                this.h = commentDiggPresenterLLLILZLLLI;
                Intrinsics.checkNotNull(commentDiggPresenterLLLILZLLLI);
                commentDiggPresenterLLLILZLLLI.LJJ(this);
            }
            InterfaceC1052130dNQ interfaceC1052130dNQ = this.h;
            Intrinsics.checkNotNull(interfaceC1052130dNQ);
            C1041440d6B c1041440d6B = new C1041440d6B();
            c1041440d6B.LIZIZ = comment.getCid();
            c1041440d6B.LIZLLL = comment.getAwemeId();
            c1041440d6B.LJFF = this.k;
            c1041440d6B.LIZ = this.a.getEventType();
            c1041440d6B.LJII = aweme.isAwemeFromXiGua() ? 1 : 0;
            c1041440d6B.LJIIIIZZ = C1044620dBJ.LJIIJJI(comment);
            c1041440d6B.LJIIIZ = "";
            interfaceC1052130dNQ.LJIJ(new C1050350dKY(c1041440d6B));
            if (LJIJJ() != null) {
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                FragmentActivity fragmentActivityLJIJJ = LJIJJ();
                Intrinsics.checkNotNull(fragmentActivityLJIJJ);
                commentServiceLLLL.LJZL(fragmentActivityLJIJJ, comment, z2);
            }
            if (!z && TextUtils.equals(ProfileManager.VERSION, this.k)) {
                FollowStatisticsServiceImpl.LJJI().LIZLLL(this.g, comment, LJIL(true), i);
            }
        }
    }

    public final void LJIJI(C03B7 c03b7, Aweme aweme, String eventName, String str) {
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS92S1300000_24(this, aweme, str, c03b7, 1));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_LIKE_COMMENT, SupportedCmtTrackChainEvents.DISLIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_DISLIKE_COMMENT, SupportedCmtTrackChainEvents.CLOSE_COMMENT, SupportedCmtTrackChainEvents.CLICK_COMMENT_BUTTON, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.COMMENT_DURATION, SupportedCmtTrackChainEvents.TAP_COMMENT, SupportedCmtTrackChainEvents.DELETE_COMMENT, SupportedCmtTrackChainEvents.REPORT_COMMENT, SupportedCmtTrackChainEvents.COPY_COMMENT, SupportedCmtTrackChainEvents.SEARCH_COMMENT, SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.CMT_EMOJI_BUTTON_CLICK, SupportedCmtTrackChainEvents.CHANGE_COMMENT_PANEL, SupportedCmtTrackChainEvents.SHARE_COMMENT, SupportedCmtTrackChainEvents.VIDEO_REPLY, SupportedCmtTrackChainEvents.GENERAL_EMOJI_CLICK, SupportedCmtTrackChainEvents.CLICK_PIC_COMMENT, SupportedCmtTrackChainEvents.COMMENT_ACTION, SupportedCmtTrackChainEvents.SHOW_MORE_REPLY, SupportedCmtTrackChainEvents.CLOSE_TEXT, SupportedCmtTrackChainEvents.TRENDING_SHOW);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01da  */
    @Override // X.InterfaceC867630Xu2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.view.View r25, com.ss.android.ugc.aweme.feed.model.Aweme r26, com.ss.android.ugc.aweme.profile.model.User r27, X.C867650Xu4 r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener.LJ(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User, X.0Xu4):void");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LIZLLL(Aweme aweme, List<User> list, Comment comment, String str, Map<String, Object> map) {
        LJJIJL(aweme, comment, str, map, null);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJ(final View view, final Aweme aweme, final boolean z, final String str, final Map map) {
        C1213540hZl c1213540hZlLJJIIZ;
        CommentService.LIZ.getClass();
        C1059430dZC c1059430dZCLLJJIII = CommentServiceImpl.LLLL().LLJJIII(getFragment().getActivity(), aweme, this.a.getEventType(), CommentListScene.SEARCH);
        if (c1059430dZCLLJJIII == null) {
            return;
        }
        c1059430dZCLLJJIII.LIZLLL(new InterfaceC1059440dZD() { // from class: X.0dhH
            @Override // X.InterfaceC1059440dZD
            public final void LIZ(VideoCommentPageParam param) {
                boolean z2;
                Intrinsics.checkNotNullParameter(param, "param");
                MixItemInteractListener mixItemInteractListener = this.LIZ;
                Aweme aweme2 = aweme;
                String str2 = str;
                if (Intrinsics.areEqual("general_search", mixItemInteractListener.a.getEventType())) {
                    C1054560dRL.LIZ(param, new C1064450dhI(mixItemInteractListener, aweme2, str2));
                }
                if (!z && !this.LIZ.f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                param.forceRefresh(z2);
                param.setEnterMethod(str);
                this.LIZ.getClass();
                param.setPreviousPage("");
                param.setEnterFullScreen(false);
                param.setOpenFromType(2);
                Aweme aweme3 = aweme;
                Intrinsics.checkNotNull(aweme3);
                if (aweme3.isAwemeFromXiGua()) {
                    param.setForceHideKeyboard(true);
                    param.setForceOpenReply(false);
                    CommentListPanelConfig.Companion.getClass();
                    C1052170dNU c1052170dNU = new C1052170dNU();
                    c1052170dNU.LIZLLL = false;
                    c1052170dNU.LJ = false;
                    param.setCommentListPanelConfig(c1052170dNU.LIZ());
                }
                if (TextUtils.equals(this.LIZ.a.getEventType(), "general_search")) {
                    param.setSearchId(C1IUN.LIZJ.getSearchId("general_search"));
                    param.setSearchResultId(aweme.getAid());
                    param.setSearchParams(this.LIZ.LJJII(aweme, null, null));
                }
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    param.setExtra(map2);
                    Object obj = map.get("search_show_comment_style");
                    if ((obj instanceof Integer) && Intrinsics.areEqual(obj, (Object) 1)) {
                        param.setEventType("click_video_abstract");
                    }
                }
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLILLJJLI(param, aweme);
                param.setCommentHostAwemePlayerDelegate(this.LIZ);
                EventTrackingUtils.mergeBtmReportParams(param.getMobExtra(), SearchBtmProvider.INSTANCE.getCardCommentButtonBtm(aweme), view);
                EventTrackingUtils.mergeSearchParamsFromDcm(param.getMobExtra(), aweme.getDcmInfo(), Boolean.TRUE);
            }
        });
        c1059430dZCLLJJIII.LIZJ();
        LJJIL(aweme, false);
        FollowStatisticsServiceImpl.LJJI().LJIIIZ(aweme, LJIL(true));
        this.f = false;
        if (LJJIIZ() != null && (c1213540hZlLJJIIZ = LJJIIZ()) != null) {
            c1213540hZlLJJIIZ.Yk1();
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIILL(View view, View view2, Aweme aweme, TextExtraStruct textExtraStruct, Map map) {
        Object obj;
        String str;
        String usageScene;
        String str2;
        boolean z;
        if (map != null) {
            obj = map.get("click_scene");
            str = (String) map.get("previous_page");
        } else {
            obj = null;
            str = null;
        }
        Intrinsics.checkNotNull(aweme);
        String strLJJI = LJJI();
        String str3 = "video_at";
        if (view != null && view2 != null && textExtraStruct != null) {
            if (textExtraStruct.getType() == 1) {
                CommerceChallengeServiceImpl.LJJ().LJIJI(textExtraStruct);
                if (C1059920dZz.LIZ && !textExtraStruct.isCommerce()) {
                    Context context = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (context instanceof FragmentActivity) {
                        String aid = aweme.getAid();
                        String str4 = "";
                        if (TextUtils.isEmpty(aid)) {
                            aid = "";
                        }
                        String authorUid = aweme.getAuthorUid();
                        if (!TextUtils.isEmpty(authorUid)) {
                            str4 = authorUid;
                        }
                        C1167420gNN c1167420gNN = (C1167420gNN) ViewModelProviders.of((FragmentActivity) context).get(C1167420gNN.class);
                        Intrinsics.checkNotNull(aid);
                        long jYk1 = c1167420gNN.Yk1(aid);
                        long jCurrentTimeMillis = 0;
                        if (jYk1 > 0) {
                            jCurrentTimeMillis = System.currentTimeMillis() - jYk1;
                        }
                        if (TextUtils.equals(strLJJI, "homepage_fresh")) {
                            strLJJI = C2401111IsM.LIZIZ.LJJIIJZLJL();
                        }
                        HashMap map2 = new HashMap();
                        map2.put("search_enter_from", strLJJI);
                        map2.put("search_enter_method", "video_title_challenge");
                        map2.put("search_group_id", aid);
                        map2.put("search_author_id", str4);
                        String json = GsonUtil.toJson(map2);
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//search");
                        C2359731HIq c2359731HIq = C2359731HIq.LIZIZ;
                        smartRouteBuildRoute.withParam("keyword", c2359731HIq.LIZJ(textExtraStruct));
                        smartRouteBuildRoute.withParam("enter_from", strLJJI);
                        smartRouteBuildRoute.withParam("search_from", "video_title_challenge");
                        smartRouteBuildRoute.withParam("tab_status", 1);
                        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                        smartRouteBuildRoute.withParam("group_id", aid);
                        smartRouteBuildRoute.withParam("author_id", str4);
                        smartRouteBuildRoute.withParam("feed_play_duration", jCurrentTimeMillis);
                        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                        smartRouteBuildRoute.withParam("entrance_log", json);
                        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
                        smartRouteBuildRoute.withParam("general_search_span_count", C886210Yiu.LIZLLL(context));
                        if (textExtraStruct.getType() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        smartRouteBuildRoute.withParam("is_challenge_hashtag", z);
                        smartRouteBuildRoute.withParam("challenge_hashtag_id", textExtraStruct.getCid());
                        smartRouteBuildRoute.withParam("initial_tab_status", ObjectExtKt.toInt(!C1067930dmu.LIZIZ(textExtraStruct)));
                        smartRouteBuildRoute.withParam("from_group_id", aweme.getAid());
                        String strLJIIIIZZ = c2359731HIq.LJIIIIZZ(aweme, textExtraStruct, null);
                        if (strLJIIIIZZ != null) {
                            smartRouteBuildRoute.withParam("client_server_extra", strLJIIIIZZ);
                        }
                        smartRouteBuildRoute.open();
                    }
                    usageScene = null;
                } else {
                    usageScene = null;
                    if (C1215520hcx.LIZ(null, textExtraStruct)) {
                        str2 = "aweme://topic/detail";
                    } else {
                        str2 = "aweme://challenge/detail/";
                    }
                    SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(view2.getContext(), str2);
                    smartRouteBuildRoute2.withParam("id", textExtraStruct.getHashTagName());
                    smartRouteBuildRoute2.withParam("aweme_id", aweme.getAid());
                    smartRouteBuildRoute2.withParam("extra_challenge_from", strLJJI);
                    smartRouteBuildRoute2.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                    smartRouteBuildRoute2.withParam("extra_challenge_is_hashtag", true);
                    smartRouteBuildRoute2.open();
                }
                if (!Intrinsics.areEqual(obj, "paragraph_mention_comment") && !Intrinsics.areEqual(obj, "paragraph_mention_text") && aweme != null) {
                    C1007470cDO c1007470cDO = new C1007470cDO();
                    c1007470cDO.LJFF("enter_from", "general_search");
                    c1007470cDO.LJFF("hashtag", textExtraStruct.getHashTagName());
                    c1007470cDO.LJFF("tag_id", textExtraStruct.getCid());
                    c1007470cDO.LJFF("group_id", aweme.getAid());
                    c1007470cDO.LIZ(ObjectExtKt.toInt(C1067930dmu.LIZ(textExtraStruct)), "is_ugc_hashtag");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_click", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener", "mocChallengeTitleClickEvent", "(Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                }
            } else {
                usageScene = null;
                if (textExtraStruct.getType() == 0 && Intrinsics.areEqual(obj, "paragraph_mention_comment")) {
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    if (appMonitor.getCurrentActivity() != null) {
                        SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), "aweme://user/profile/");
                        smartRouteBuildRoute3.withParam("uid", textExtraStruct.getUserId());
                        smartRouteBuildRoute3.withParam("sec_uid", textExtraStruct.getSecUid());
                        smartRouteBuildRoute3.withParam("enter_from", UGCMonitor.EVENT_COMMENT);
                        smartRouteBuildRoute3.withParam("extra_previous_page", str);
                        smartRouteBuildRoute3.withParam("last_previous_page", str);
                        smartRouteBuildRoute3.withParam("source_aid", aweme.getAid());
                        smartRouteBuildRoute3.open();
                    }
                    Feed0VVManagerUtils.LIZLLL(PAGE.PROFILE);
                } else {
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    Context context2 = view2.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://user/profile/");
                    sb.append(textExtraStruct.getUserId());
                    C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                    c1b0h.LIZIZ("sec_user_id", textExtraStruct.getSecUid());
                    c1b0h.LIZIZ("profile_from", "video_at");
                    c1b0h.LIZIZ("video_id", aweme.getAid());
                    c1b0h.LIZ(aweme.getEnterpriseType(), "profile_enterprise_type");
                    c2249061Cth.LJI((Activity) context2, c1b0h.LIZJ());
                }
            }
            Intrinsics.checkNotNull(textExtraStruct);
            if (textExtraStruct.getType() == 1) {
                int iLJIJJLI = LJIJJLI(aweme.getAid());
                String strLJJ = LJJ();
                String cid = textExtraStruct.getCid();
                C1176270gbe.LIZ(iLJIJJLI, cid, view2);
                EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
                enterTagDetailEvent.LJJJJJ();
                enterTagDetailEvent.LJJL = cid;
                enterTagDetailEvent.LIZJ = C0YSV.LIZ(3);
                enterTagDetailEvent.LJJJJJL();
                enterTagDetailEvent.LJJJJLL(aweme);
                Map<String, String> mapLJ = C0YR2.LJ(aweme, "enter_tag_detail", C0YSV.LIZ(3), C1184410gom.LIZ(view2));
                ((HashMap) mapLJ).put("search_trace_button_type", "tag");
                enterTagDetailEvent.appendExtraParams(mapLJ);
                C0YSV.LIZLLL(iLJIJJLI, strLJJ, aweme.getRequestId(), enterTagDetailEvent, 3, "click_search_result_video");
                C0YSV.LJIILJJIL(3, cid, strLJJ);
                return;
            }
            if (Intrinsics.areEqual(obj, "paragraph_mention_comment")) {
                str3 = "click_comment_name";
            }
            int iLJIJJLI2 = LJIJJLI(aweme.getAid());
            String strLJJ2 = LJJ();
            String userId = textExtraStruct.getUserId();
            if (Intrinsics.areEqual(obj, "paragraph_mention_comment")) {
                usageScene = ParagraphTextScene.COMMENT.getUsageScene();
            } else if (Intrinsics.areEqual(obj, "paragraph_mention_text")) {
                usageScene = ParagraphTextScene.TEXT.getUsageScene();
            }
            C0YSV.LJIIL(view2, null, iLJIJJLI2, strLJJ2, 3, userId, str3, aweme, "tag", usageScene);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f9 A[PHI: r20
      0x02f9: PHI (r20v1 boolean) = (r20v0 boolean), (r20v6 boolean) binds: [B:65:0x02f7, B:44:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(final com.ss.android.ugc.aweme.feed.model.Aweme r73, com.ss.android.ugc.aweme.comment.model.Comment r74, final java.lang.String r75, java.util.Map r76, android.view.View r77) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener.LJJIJL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.comment.model.Comment, java.lang.String, java.util.Map, android.view.View):void");
    }
}
