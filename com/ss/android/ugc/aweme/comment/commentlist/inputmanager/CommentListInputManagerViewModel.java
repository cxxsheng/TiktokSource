package com.ss.android.ugc.aweme.comment.commentlist.inputmanager;

import O.O;
import X.AbstractC1047660dGD;
import X.AbstractC1051160dLr;
import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC1055540dSv;
import X.AbstractC1055640dT5;
import X.C08TW;
import X.C0HUT;
import X.C0W1N;
import X.C1006140cBF;
import X.C1038350d1C;
import X.C1038870d22;
import X.C1041120d5f;
import X.C1042140d7J;
import X.C1042830d8Q;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044570dBE;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1045850dDI;
import X.C1045880dDL;
import X.C1046000dDX;
import X.C1046390dEA;
import X.C1047100dFJ;
import X.C1047160dFP;
import X.C1047380dFl;
import X.C1047690dGG;
import X.C1051040dLf;
import X.C1051050dLg;
import X.C1051070dLi;
import X.C1051100dLl;
import X.C1051140dLp;
import X.C1051150dLq;
import X.C1051190dLu;
import X.C1051200dLv;
import X.C1052020dNF;
import X.C1053310dPK;
import X.C1053370dPQ;
import X.C1054540dRJ;
import X.C1055130dSG;
import X.C1055180dSL;
import X.C1055220dSP;
import X.C1055260dST;
import X.C1055300dSX;
import X.C1056400dUJ;
import X.C1057430dVy;
import X.C1530330poi;
import X.C1994307ko;
import X.C562730LvQ;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044810dBc;
import X.InterfaceC1047300dFd;
import X.InterfaceC1047440dFr;
import X.InterfaceC1048230dH8;
import X.InterfaceC1048310dHG;
import X.InterfaceC1051110dLm;
import X.InterfaceC1051180dLt;
import X.InterfaceC1054380dR3;
import X.InterfaceC1055120dSF;
import X.InterfaceC1055490dSq;
import X.InterfaceC1055630dT4;
import X.InterfaceC1055710dTC;
import X.InterfaceC234500oe;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.commentlist.inputmanager.CommentListInputManagerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.lottery.LotteryEventType;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentSurprise;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.ReportFeedAdAction;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS65S0301000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentListInputManagerViewModel extends C1038350d1C<C1038870d22> implements InterfaceC1047300dFd {
    public final C1047690dGG g;
    public final Lazy h;
    public C1055180dSL i;
    public boolean j;
    public C1051040dLf k;
    public C1051070dLi l;

    /* renamed from: m, reason: collision with root package name */
    public final List<AbstractC1051160dLr> f8970m;
    public final CommentInputManager n;
    public long o;
    public String p;

    public final String getEventType() {
        VideoCommentPageParam videoCommentPageParam = this.g.h;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam.getEventType();
        }
        return null;
    }

    public final Comment ml1() {
        C1043750d9u c1043750d9u = this.g.i;
        if (c1043750d9u != null) {
            return c1043750d9u.K;
        }
        return null;
    }

    public final int nl1() {
        if (C1047100dFJ.LJI(this.g.d)) {
            return 14;
        }
        if (this.j) {
            return 20;
        }
        C1043750d9u c1043750d9u = this.g.i;
        if (c1043750d9u != null && c1043750d9u.K != null) {
            return 3;
        }
        return 2;
    }

    @Override // X.InterfaceC1047300dFd
    public final void kR() {
        BravoInputConfig bravoInputConfig;
        CommentInputParam commentInputParam;
        CommentInputManager commentInputManager = this.n;
        VideoCommentPageParam videoCommentPageParam = this.g.h;
        if (videoCommentPageParam != null && (bravoInputConfig = videoCommentPageParam.getBravoInputConfig()) != null) {
            commentInputManager.LJIILL(new C1055260dST(bravoInputConfig));
            C1055130dSG c1055130dSG = commentInputManager.LIZIZ;
            if (c1055130dSG != null && (commentInputParam = c1055130dSG.h) != null) {
                commentInputParam.LJIIJJI = 9;
            }
        }
        commentInputManager.LJIILL(new ICmtInputManagerParam() { // from class: X.0dIc
            @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
            public final void updateParam(CommentInputParam commentInputParam2) throws Resources.NotFoundException {
                HintConfig hintConfig;
                String enterFrom;
                String previousPage = null;
                if (commentInputParam2 != null) {
                    C1054510dRG c1054510dRG = commentInputParam2.LJFF;
                    if (c1054510dRG != null) {
                        VideoCommentPageParam videoCommentPageParam2 = this.LIZ.g.h;
                        if (videoCommentPageParam2 != null) {
                            enterFrom = videoCommentPageParam2.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        c1054510dRG.LIZ = enterFrom;
                    }
                    C1054510dRG c1054510dRG2 = commentInputParam2.LJFF;
                    if (c1054510dRG2 != null) {
                        VideoCommentPageParam videoCommentPageParam3 = this.LIZ.g.h;
                        if (videoCommentPageParam3 != null) {
                            previousPage = videoCommentPageParam3.getPreviousPage();
                        }
                        c1054510dRG2.LIZIZ = previousPage;
                    }
                    VideoCommentPageParam videoCommentPageParam4 = this.LIZ.g.h;
                    boolean z = false;
                    if (videoCommentPageParam4 != null && videoCommentPageParam4.getCanShowTimeComment()) {
                        z = true;
                    }
                    commentInputParam2.LJIIL = z;
                }
                if (this.LIZ.nl1() == 20 && commentInputParam2 != null && (hintConfig = commentInputParam2.LJI) != null) {
                    String string = this.LIZ.g.b.getResources().getString(R.string.__res_0x7f1109df);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    hintConfig.customAllHint(string);
                }
                VideoCommentPageParam videoCommentPageParam5 = this.LIZ.g.h;
                if (videoCommentPageParam5 != null && videoCommentPageParam5.getDefaultInputContent() != null && commentInputParam2 != null) {
                    commentInputParam2.setDefaultInputContent(videoCommentPageParam5.getDefaultInputContent());
                }
            }
        });
        commentInputManager.build();
        this.n.LIZJ(new AbstractC1055540dSv() { // from class: X.0dLj
            @Override // X.AbstractC1055540dSv
            public final void LIZJ(InputContent inputContent) {
                InterfaceC1039100d2P interfaceC1039100d2P;
                Fragment fragment = this.LIZ.g.e;
                if (fragment != null && (interfaceC1039100d2P = (InterfaceC1039100d2P) C1056400dUJ.LIZ(InterfaceC1039100d2P.class, fragment)) != null) {
                    interfaceC1039100d2P.Q21();
                }
            }
        });
        this.n.LIZJ(new AbstractC1055640dT5() { // from class: X.0dEc
            @Override // X.AbstractC1055640dT5
            public final boolean LIZIZ() {
                CommentViewDelegate commentViewDelegate;
                InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
                C1046630dEY c1046630dEYGI;
                InterfaceC1046640dEZ<InterfaceC1045840dDH> interfaceC1046640dEZ;
                String enterFrom;
                String str;
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                commentListInputManagerViewModel.getClass();
                String str2 = null;
                if (!AccountProxyService.userService().isLogin()) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111618);
                    C1047690dGG c1047690dGG = commentListInputManagerViewModel.g;
                    FragmentActivity fragmentActivity = c1047690dGG.b;
                    VideoCommentPageParam videoCommentPageParam2 = c1047690dGG.h;
                    if (videoCommentPageParam2 == null || (enterFrom = videoCommentPageParam2.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putString("login_title", strLJFF);
                    CommentRoot<?> commentRoot = commentListInputManagerViewModel.g.d;
                    if (commentRoot != null) {
                        str = commentRoot.LIZ;
                    } else {
                        str = null;
                    }
                    c0vss.LIZ.putString("group_id", str);
                    CommentRoot<?> commentRoot2 = commentListInputManagerViewModel.g.d;
                    if (commentRoot2 != null) {
                        str2 = commentRoot2.LIZ;
                    }
                    c0vss.LIZ.putString("log_pb", C16EO.LJIJ(str2));
                    AccountProxyService.showLogin(fragmentActivity, enterFrom, "click_video_reply", c0vss.LIZ);
                    return false;
                }
                boolean z = C1044770dBY.LIZ;
                C1047690dGG c1047690dGG2 = commentListInputManagerViewModel.g;
                Fragment fragment = c1047690dGG2.e;
                C1043750d9u c1043750d9u = c1047690dGG2.i;
                if (c1043750d9u != null) {
                    commentViewDelegate = c1043750d9u.F;
                } else {
                    commentViewDelegate = null;
                }
                InterfaceC1043310d9C interfaceC1043310d9CLIZLLL = C1044770dBY.LIZLLL(fragment, commentViewDelegate);
                if (interfaceC1043310d9CLIZLLL != null && (c1046630dEYGI = interfaceC1043310d9CLIZLLL.gI()) != null && (interfaceC1046640dEZ = c1046630dEYGI.c.get(1)) != null && interfaceC1046640dEZ.LIZ(null, c1046630dEYGI.h)) {
                    interfaceC1046640dEZ.LJ();
                    return false;
                }
                C1043750d9u c1043750d9u2 = commentListInputManagerViewModel.g.i;
                if (c1043750d9u2 != null && (interfaceC2238708j8 = c1043750d9u2.I) != null) {
                    interfaceC2238708j8.onInternalEvent(new C21629419e5(20));
                    return true;
                }
                return true;
            }

            @Override // X.AbstractC1055640dT5
            public final void LIZ(String awemeId) {
                String groupId;
                Fragment fragment;
                InterfaceC1048230dH8 interfaceC1048230dH8;
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                commentListInputManagerViewModel.getClass();
                if (!TextUtils.isEmpty(awemeId)) {
                    VideoCommentPageParam videoCommentPageParam2 = commentListInputManagerViewModel.g.h;
                    if (videoCommentPageParam2 != null) {
                        groupId = videoCommentPageParam2.getGroupId();
                    } else {
                        groupId = null;
                    }
                    if (TextUtils.equals(awemeId, groupId) && (fragment = commentListInputManagerViewModel.g.e) != null && (interfaceC1048230dH8 = (InterfaceC1048230dH8) C1056400dUJ.LIZ(InterfaceC1048230dH8.class, fragment)) != null) {
                        interfaceC1048230dH8.hide();
                    }
                }
            }
        });
        this.n.LIZJ(new OnKeyBoardService() { // from class: X.0dLs
            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void onKeyboardFullscreenChange(boolean z) {
                InterfaceC1051180dLt externalAbility;
                Function1<Boolean, Unit> function1LJJJJL;
                VideoCommentPageParam videoCommentPageParam2 = this.LIZ.g.h;
                if (videoCommentPageParam2 != null && (externalAbility = videoCommentPageParam2.getExternalAbility()) != null && (function1LJJJJL = externalAbility.LJJJJL()) != null) {
                    function1LJJJJL.invoke(Boolean.valueOf(z));
                }
            }

            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void onKeyboardDialogPreShow(boolean z) {
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                Iterator it = ((ArrayList) commentListInputManagerViewModel.f8970m).iterator();
                while (it.hasNext()) {
                    ((AbstractC1051160dLr) it.next()).LIZIZ();
                }
                CommentService.LIZ.getClass();
                InterfaceC1051210dLw interfaceC1051210dLw = (InterfaceC1051210dLw) C1056400dUJ.LIZ(InterfaceC1051210dLw.class, CommentServiceImpl.LLLL().LJLLL(commentListInputManagerViewModel.g.b));
                if (interfaceC1051210dLw != null) {
                    interfaceC1051210dLw.cancel();
                }
            }

            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void LIZJ(String str) {
                String enterFrom;
                String str2;
                String authorUid;
                String str3;
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                VideoCommentPageParam videoCommentPageParam2 = commentListInputManagerViewModel.g.h;
                String enterFrom2 = null;
                if (videoCommentPageParam2 != null) {
                    enterFrom = videoCommentPageParam2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                C1047690dGG c1047690dGG = commentListInputManagerViewModel.g;
                CommentRoot<?> commentRoot = c1047690dGG.d;
                if (commentRoot != null) {
                    str2 = commentRoot.LIZ;
                } else {
                    str2 = null;
                }
                VideoCommentPageParam videoCommentPageParam3 = c1047690dGG.h;
                if (videoCommentPageParam3 != null) {
                    authorUid = videoCommentPageParam3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                CommentStatisticsPart2.LJFF(str, enterFrom, str2, authorUid);
                C1053310dPK c1053310dPK = new C1053310dPK();
                if (Intrinsics.areEqual(str, "box")) {
                    str3 = "click_text_bar_above_emoji_board";
                } else if (Intrinsics.areEqual(str, "icon")) {
                    str3 = "click_keyboard_icon";
                } else {
                    str3 = "";
                }
                c1053310dPK.LIZ = str3;
                commentListInputManagerViewModel.p = str3;
                VideoCommentPageParam videoCommentPageParam4 = commentListInputManagerViewModel.g.h;
                if (videoCommentPageParam4 != null) {
                    enterFrom2 = videoCommentPageParam4.getEnterFrom();
                }
                C1048920dIF.LJIIL(enterFrom2, commentListInputManagerViewModel.g.d, C1062810dee.LIZIZ(commentListInputManagerViewModel.ml1()), "list", null, new CommentMobParameters(c1053310dPK));
            }

            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void LIZIZ(int i, String str) {
                String enterFrom;
                String str2;
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                VideoCommentPageParam videoCommentPageParam2 = commentListInputManagerViewModel.g.h;
                String authorUid = null;
                if (videoCommentPageParam2 != null) {
                    enterFrom = videoCommentPageParam2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                C1047690dGG c1047690dGG = commentListInputManagerViewModel.g;
                CommentRoot<?> commentRoot = c1047690dGG.d;
                if (commentRoot != null) {
                    str2 = commentRoot.LIZ;
                } else {
                    str2 = null;
                }
                VideoCommentPageParam videoCommentPageParam3 = c1047690dGG.h;
                if (videoCommentPageParam3 != null) {
                    authorUid = videoCommentPageParam3.getAuthorUid();
                }
                CommentStatisticsPart2.LJ(i, enterFrom, str2, authorUid);
            }

            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                InterfaceC1051180dLt externalAbility;
                Function0<Unit> function0LLZL;
                String enterFrom;
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                commentListInputManagerViewModel.getClass();
                commentListInputManagerViewModel.o = System.currentTimeMillis();
                if (commentMobParameters != null && !TextUtils.equals(commentMobParameters.getClickType(), "click_emoji_icon")) {
                    VideoCommentPageParam videoCommentPageParam2 = commentListInputManagerViewModel.g.h;
                    FeedLiveShareParams feedLiveShareParams = null;
                    if (videoCommentPageParam2 != null) {
                        enterFrom = videoCommentPageParam2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    CommentRoot<?> commentRoot = commentListInputManagerViewModel.g.d;
                    String strLIZIZ = C1062810dee.LIZIZ(commentListInputManagerViewModel.ml1());
                    VideoCommentPageParam videoCommentPageParam3 = commentListInputManagerViewModel.g.h;
                    if (videoCommentPageParam3 != null) {
                        feedLiveShareParams = videoCommentPageParam3.getFeedLiveShareParams();
                    }
                    C1048920dIF.LJIIL(enterFrom, commentRoot, strLIZIZ, "list", feedLiveShareParams, commentMobParameters);
                    commentListInputManagerViewModel.p = commentMobParameters.getClickType();
                }
                Iterator it = ((ArrayList) commentListInputManagerViewModel.f8970m).iterator();
                while (it.hasNext()) {
                    ((AbstractC1051160dLr) it.next()).LIZJ();
                }
                VideoCommentPageParam videoCommentPageParam4 = commentListInputManagerViewModel.g.h;
                if (videoCommentPageParam4 != null && (externalAbility = videoCommentPageParam4.getExternalAbility()) != null && (function0LLZL = externalAbility.LLZL()) != null) {
                    function0LLZL.invoke();
                }
            }

            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
                String enterFrom;
                InterfaceC1051180dLt externalAbility;
                Function0<Unit> function0LLIIZ;
                if (bool != null) {
                    CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                    if (((CommentOrientationViewModel) commentListInputManagerViewModel.h.getValue()).dl1()) {
                        try {
                            Fragment fragment = commentListInputManagerViewModel.g.e;
                            if (fragment != null) {
                                ImmersionBar immersionBarWith = ImmersionBar.with(fragment);
                                immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
                                immersionBarWith.init();
                            }
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.inp7.com132", "ocom1inpkeydis", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            C1053000dOp.LJI(O.C(" some exception happen ", e.getMessage()));
                        }
                    }
                    Iterator it = ((ArrayList) commentListInputManagerViewModel.f8970m).iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    VideoCommentPageParam videoCommentPageParam2 = commentListInputManagerViewModel.g.h;
                    if (videoCommentPageParam2 != null && (externalAbility = videoCommentPageParam2.getExternalAbility()) != null && (function0LLIIZ = externalAbility.LLIIZ()) != null) {
                        function0LLIIZ.invoke();
                    }
                    CommentListInputManagerViewModel commentListInputManagerViewModel2 = this.LIZ;
                    boolean zBooleanValue = bool.booleanValue();
                    FeedLiveShareParams feedLiveShareParams = null;
                    if (zBooleanValue) {
                        commentListInputManagerViewModel2.ol1(null);
                    }
                    Iterator it2 = ((ArrayList) commentListInputManagerViewModel2.f8970m).iterator();
                    while (it2.hasNext()) {
                        ((AbstractC1051160dLr) it2.next()).LIZ(zBooleanValue, commentMobParameters);
                    }
                    if (commentListInputManagerViewModel2.o > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - commentListInputManagerViewModel2.o;
                        commentListInputManagerViewModel2.o = 0L;
                        if (commentMobParameters != null && TextUtils.equals(commentMobParameters.getClickType(), "click_emoji_icon") && commentMobParameters.getEmojiToKeyboardMethod() == null) {
                            return;
                        }
                        VideoCommentPageParam videoCommentPageParam3 = commentListInputManagerViewModel2.g.h;
                        if (videoCommentPageParam3 != null) {
                            enterFrom = videoCommentPageParam3.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        CommentRoot<?> commentRoot = commentListInputManagerViewModel2.g.d;
                        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                        VideoCommentPageParam videoCommentPageParam4 = commentListInputManagerViewModel2.g.h;
                        if (videoCommentPageParam4 != null) {
                            feedLiveShareParams = videoCommentPageParam4.getFeedLiveShareParams();
                        }
                        CommentStatisticsPart2.LIZJ(enterFrom, commentRoot, lValueOf, feedLiveShareParams, commentMobParameters);
                    }
                }
            }
        });
        this.n.LIZJ(new AbstractC1054300dQv() { // from class: com.ss.android.ugc.aweme.comment.commentlist.inputmanager.CommentListInputManagerViewModel$registerOnPublishService$1
            @Override // X.AbstractC1054300dQv
            public final Comment LIZ() {
                return this.LIZ.ml1();
            }

            @Override // X.AbstractC1054300dQv
            public final void LIZIZ(PublishMobParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                commentListInputManagerViewModel.da(commentListInputManagerViewModel.ml1(), param, false);
            }

            @Override // X.AbstractC1054300dQv
            public final void LJ(Comment comment) {
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                if (comment == null) {
                    commentListInputManagerViewModel.getClass();
                    return;
                }
                commentListInputManagerViewModel.p5(true);
                Iterator it = ((ArrayList) commentListInputManagerViewModel.f8970m).iterator();
                while (it.hasNext()) {
                    ((AbstractC1051160dLr) it.next()).LJ(comment);
                }
            }

            @Override // X.AbstractC1054300dQv
            public final void LJII(CommentSurprise commentSurprise) {
                CommentRoot<?> commentRoot;
                if (commentSurprise != null) {
                    CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                    if (!commentListInputManagerViewModel.g.b.isFinishing() && !((CommentOrientationViewModel) commentListInputManagerViewModel.h.getValue()).dl1() && (commentRoot = commentListInputManagerViewModel.g.d) != null && !C1047100dFJ.LIZ(commentRoot)) {
                        C1046000dDX.LIZ(commentListInputManagerViewModel.g.b).a.setValue(commentSurprise);
                    }
                }
            }

            @Override // X.AbstractC1054300dQv
            public final void LJI(CommentEffectEgg commentEffectEgg) throws JSONException {
                CommentRoot<?> commentRoot;
                JSONObject jSONObject;
                if (commentEffectEgg != null) {
                    CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                    if (!commentListInputManagerViewModel.g.b.isFinishing() && !((CommentOrientationViewModel) commentListInputManagerViewModel.h.getValue()).dl1() && (commentRoot = commentListInputManagerViewModel.g.d) != null && !C1047100dFJ.LIZ(commentRoot)) {
                        String schema = commentEffectEgg.getSchema();
                        String rawData = commentEffectEgg.getRawData();
                        if (rawData != null) {
                            jSONObject = FormatExtensionKtKt.toJSONObject(rawData);
                        } else {
                            jSONObject = null;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("schema", schema);
                        jSONObject2.put("raw_data", jSONObject);
                        C1530330poi.LIZJ(schema, jSONObject2);
                        MutableLiveData<CommentEffectEgg> mutableLiveData = C1046000dDX.LIZ(commentListInputManagerViewModel.g.b).b;
                        commentEffectEgg.setFromSender(Boolean.TRUE);
                        commentEffectEgg.setFromReceiver(Boolean.FALSE);
                        mutableLiveData.setValue(commentEffectEgg);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v6 */
            /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.CharSequence] */
            @Override // X.AbstractC1054300dQv
            public final void LJFF(CommentResponse commentResponse) {
                Comment commentM814clone;
                Object obj;
                VideoCommentPageParam videoCommentPageParam2;
                InterfaceC1051180dLt externalAbility;
                Function1<C1051150dLq, Unit> function1LLFZ;
                InterfaceC1048310dHG interfaceC1048310dHG;
                Aweme awemeLIZIZ;
                ?? city;
                Aweme awemeLIZIZ2;
                Aweme awemeLIZIZ3;
                String enterFrom;
                Context context;
                Aweme awemeLIZIZ4;
                String str;
                VideoCommentPageParam videoCommentPageParam3;
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                if (C1047100dFJ.LIZ(commentListInputManagerViewModel.g.d)) {
                    if (CommonAdDataBaseUtils.LJJJJJL(commentListInputManagerViewModel.getEventType())) {
                        CommentDependService.Companion.getClass();
                        CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
                        Fragment fragment = commentListInputManagerViewModel.g.e;
                        if (fragment != null) {
                            context = fragment.getContext();
                        } else {
                            context = null;
                        }
                        CommentRoot<?> commentRoot = commentListInputManagerViewModel.g.d;
                        if (commentRoot != null) {
                            awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot);
                        } else {
                            awemeLIZIZ4 = null;
                        }
                        if (C1047100dFJ.LIZ(commentListInputManagerViewModel.g.d) && (videoCommentPageParam3 = commentListInputManagerViewModel.g.h) != null && videoCommentPageParam3.isEnterFullScreen()) {
                            str = "draw_ad";
                        } else {
                            str = "result_ad";
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("module", "right_comment_sign");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.com33.inp7.com132", "ocom1inppubsu", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        commentDependServiceCreateCommentDependServicebyMonsterPlugin.sendAdLog(context, awemeLIZIZ4, str, UGCMonitor.EVENT_COMMENT, null, jSONObject);
                        commentM814clone = null;
                    } else {
                        CommentDependService.Companion.getClass();
                        CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin2 = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
                        C1047690dGG c1047690dGG = commentListInputManagerViewModel.g;
                        FragmentActivity fragmentActivity = c1047690dGG.b;
                        CommentRoot<?> commentRoot2 = c1047690dGG.d;
                        if (commentRoot2 != null) {
                            awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot2);
                        } else {
                            awemeLIZIZ3 = null;
                        }
                        commentM814clone = null;
                        commentDependServiceCreateCommentDependServicebyMonsterPlugin2.logFeedRawAdComment(fragmentActivity, awemeLIZIZ3, null, null);
                        ReportFeedAdAction.RetrofitApi retrofitApi = ReportFeedAdAction.LIZ;
                        Aweme awemeLIZIZ5 = C1052020dNF.LIZIZ(commentListInputManagerViewModel.g.d);
                        VideoCommentPageParam videoCommentPageParam4 = commentListInputManagerViewModel.g.h;
                        if (videoCommentPageParam4 != null) {
                            enterFrom = videoCommentPageParam4.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        ReportFeedAdAction.LIZIZ(enterFrom, awemeLIZIZ5, 1);
                    }
                } else {
                    commentM814clone = null;
                }
                CommentRoot<?> commentRoot3 = commentListInputManagerViewModel.g.d;
                if (commentRoot3 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot3)) != null && awemeLIZIZ.getCity() != null) {
                    CommentRoot<?> commentRoot4 = commentListInputManagerViewModel.g.d;
                    if (commentRoot4 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot4)) != null) {
                        city = awemeLIZIZ2.getCity();
                    } else {
                        city = commentM814clone;
                    }
                    if (TextUtils.equals(city, C1006140cBF.LIZJ()) && TextUtils.equals(commentListInputManagerViewModel.getEventType(), "homepage_hot") && C0W1N.LIZIZ.LIZIZ().booleanValue() && C0HUT.LIZJ.LIZ(AccountProxyService.userService().getCurUser().getUid()).booleanValue()) {
                        DmtToast.makeNeutralToast(commentListInputManagerViewModel.g.b, R.string.__res_0x7f1183aa, 1).show();
                    }
                }
                Comment comment = commentResponse.comment;
                Fragment fragment2 = commentListInputManagerViewModel.g.e;
                if (fragment2 != null && (interfaceC1048310dHG = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment2)) != null) {
                    interfaceC1048310dHG.xf(commentResponse);
                }
                CommentRoot<?> commentRoot5 = commentListInputManagerViewModel.g.d;
                if (commentRoot5 != null) {
                    C1051190dLu c1051190dLu = C1051200dLv.LIZ;
                    String str2 = commentRoot5.LIZ;
                    c1051190dLu.getClass();
                    if (InterfaceC234500oe.LIZ) {
                        c1051190dLu.LIZ.LIZ(str2);
                    }
                }
                Iterator it = ((ArrayList) commentListInputManagerViewModel.f8970m).iterator();
                while (it.hasNext()) {
                    ((AbstractC1051160dLr) it.next()).LJFF(commentResponse);
                }
                C1047690dGG c1047690dGG2 = commentListInputManagerViewModel.g;
                if (c1047690dGG2 != null && (videoCommentPageParam2 = c1047690dGG2.h) != null && (externalAbility = videoCommentPageParam2.getExternalAbility()) != null && (function1LLFZ = externalAbility.LLFZ()) != null) {
                    function1LLFZ.invoke(new C1051150dLq(comment));
                }
                Object[] objArr = new Object[2];
                CommentRoot<?> commentRoot6 = commentListInputManagerViewModel.g.d;
                if (commentRoot6 != null) {
                    obj = commentRoot6.LIZ;
                } else {
                    obj = commentM814clone;
                }
                objArr[0] = obj;
                if (comment != null) {
                    commentM814clone = comment.m814clone();
                }
                objArr[1] = commentM814clone;
                EventBusWrapper.post(new C1051100dLl(3, objArr));
            }

            @Override // X.AbstractC1054300dQv
            public final void LJIIIIZZ(int i, String str) {
                if (str != null) {
                    Iterator it = ((ArrayList) this.LIZ.f8970m).iterator();
                    while (it.hasNext()) {
                        ((AbstractC1051160dLr) it.next()).LJI(i, str);
                    }
                }
            }

            @Override // X.AbstractC1054300dQv
            public final void LJIIIZ(Comment comment, boolean z) {
                if (z) {
                    C1043750d9u c1043750d9u = this.LIZ.g.i;
                    if (c1043750d9u != null) {
                        c1043750d9u.M = comment;
                        return;
                    }
                    return;
                }
                this.LIZ.ol1(comment);
            }

            @Override // X.AbstractC1054300dQv
            public final void LIZLLL(Exception exc, int i, Comment comment) {
                MapModeKtxKt.runOnUiThread(this, C1047160dFP.LIZ.publishFailDelayTime(comment, exc), new ALambdaS65S0301000_24(this.LIZ, exc, i, comment, 2));
            }
        });
    }

    @Override // X.InterfaceC1047300dFd
    public final void OC(AbstractC1051160dLr absCmtInputCommentListener) {
        Intrinsics.checkNotNullParameter(absCmtInputCommentListener, "absCmtInputCommentListener");
        ((ArrayList) this.f8970m).add(absCmtInputCommentListener);
    }

    @Subscribe
    public final void onSlidesInputBarClickEvent(C1051140dLp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.g.e == null) {
        } else {
            throw null;
        }
    }

    public final void ol1(Comment comment) {
        C1047690dGG c1047690dGG = this.g;
        C1043750d9u c1043750d9u = c1047690dGG.i;
        if (c1043750d9u != null) {
            c1043750d9u.K = comment;
        }
        if (this.i == null) {
            this.i = C1047380dFl.LIZ(c1047690dGG.b);
        }
        C1055180dSL c1055180dSL = this.i;
        Intrinsics.checkNotNull(c1055180dSL);
        c1055180dSL.c = comment;
    }

    @Override // X.InterfaceC1047300dFd
    public final void u9(Emoji emoji) {
        CommentInputManager commentInputManager = this.n;
        C1055220dSP c1055220dSP = new C1055220dSP();
        c1055220dSP.LJ = true;
        c1055220dSP.LJII = true;
        C1055300dSX c1055300dSXLIZ = c1055220dSP.LIZ();
        InputContent inputContent = new InputContent();
        inputContent.LIZLLL(emoji);
        commentInputManager.Bd(c1055300dSXLIZ, inputContent);
    }

    @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        CommentRoot<?> commentRoot;
        CommentRoot<?> commentRoot2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1057430dVy) {
            if (this.k != null && (commentRoot2 = this.g.d) != null && commentRoot2.LJ()) {
                C1051040dLf c1051040dLf = this.k;
                Intrinsics.checkNotNull(c1051040dLf);
                EventCenter.unregisterJsEventSubscriber("relation_lottery_created_comment", c1051040dLf);
            }
            if (this.l != null && (commentRoot = this.g.d) != null && (!commentRoot.LJ())) {
                C1051070dLi c1051070dLi = this.l;
                Intrinsics.checkNotNull(c1051070dLi);
                EventCenter.unregisterJsEventSubscriber("relation_lottery_condition_comment", c1051070dLi);
            }
            ((ArrayList) this.f8970m).clear();
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.InterfaceC1047300dFd
    public final void p5(boolean z) {
        C1045850dDI c1045850dDILIZIZ;
        C1043750d9u c1043750d9u = this.g.i;
        if (c1043750d9u != null) {
            c1043750d9u.L = "";
        }
        Comment comment = null;
        this.p = null;
        C1045850dDI c1045850dDILIZIZ2 = C1042830d8Q.LIZIZ(this.g.b);
        if (c1045850dDILIZIZ2 != null && c1045850dDILIZIZ2.f && (c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.g.b)) != null) {
            comment = c1045850dDILIZIZ.j;
        }
        ol1(comment);
        if (z) {
            CommentInputManager commentInputManager = this.n;
            commentInputManager.p5(true);
            InputContent inputContentNa = commentInputManager.Na();
            if (inputContentNa != null) {
                inputContentNa.LIZ();
                return;
            }
            return;
        }
        this.n.p5(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0dLi, com.bytedance.ies.xbridge.event.JsEventSubscriber, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0dLf, com.bytedance.ies.xbridge.event.JsEventSubscriber, java.lang.Object] */
    public CommentListInputManagerViewModel(C1047690dGG cmtContext) {
        CommentRoot<?> commentRoot;
        CommentRoot<?> commentRoot2;
        InterfaceC1047440dFr interfaceC1047440dFr;
        super(C1038870d22.LIZ);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.g = cmtContext;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 280));
        this.f8970m = new ArrayList();
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1047300dFd.class, this, fragment);
        }
        new C1053370dPQ(cmtContext.b, cmtContext.e);
        Fragment fragment2 = cmtContext.e;
        if (fragment2 != null && (interfaceC1047440dFr = (InterfaceC1047440dFr) C1056400dUJ.LIZ(InterfaceC1047440dFr.class, fragment2)) != null) {
            interfaceC1047440dFr.pg0(new AbstractC1047660dGD() { // from class: X.0dLe
                /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
                @Override // X.AbstractC1047660dGD
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ() {
                    /*
                        r7 = this;
                        com.ss.android.ugc.aweme.comment.commentlist.inputmanager.CommentListInputManagerViewModel r3 = r7.LIZ
                        com.ss.android.ugc.aweme.comment.model.Comment r0 = r3.ml1()
                        if (r0 == 0) goto L71
                        X.0dGG r1 = r3.g
                        com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r1.d
                        java.lang.String r5 = ""
                        if (r0 == 0) goto L14
                        java.lang.String r6 = r0.LIZ
                        if (r6 != 0) goto L15
                    L14:
                        r6 = r5
                    L15:
                        X.0dSL r0 = r3.i
                        if (r0 != 0) goto L21
                        androidx.fragment.app.FragmentActivity r0 = r1.b
                        X.0dSL r0 = X.C1047380dFl.LIZ(r0)
                        r3.i = r0
                    L21:
                        X.0dSL r1 = r3.i
                        r4 = 1
                        r2 = 0
                        if (r1 == 0) goto L78
                        com.ss.android.ugc.aweme.comment.model.Comment r0 = r3.ml1()
                        if (r0 == 0) goto L76
                        java.lang.String r0 = r0.getCid()
                    L31:
                        com.ss.android.ugc.aweme.comment.input.InputContent r0 = r1.ZN(r6, r0, r4)
                        if (r0 == 0) goto L78
                        android.text.Editable r0 = r0.LIZ
                    L39:
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 == 0) goto L71
                        X.0dGG r1 = r3.g
                        com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r1.d
                        if (r0 == 0) goto L4a
                        java.lang.String r0 = r0.LIZ
                        if (r0 == 0) goto L4a
                        r5 = r0
                    L4a:
                        X.0dSL r0 = r3.i
                        if (r0 != 0) goto L56
                        androidx.fragment.app.FragmentActivity r0 = r1.b
                        X.0dSL r0 = X.C1047380dFl.LIZ(r0)
                        r3.i = r0
                    L56:
                        X.0dSL r1 = r3.i
                        if (r1 == 0) goto L74
                        com.ss.android.ugc.aweme.comment.model.Comment r0 = r3.ml1()
                        if (r0 == 0) goto L72
                        java.lang.String r0 = r0.getCid()
                    L64:
                        com.ss.android.ugc.aweme.comment.input.InputContent r0 = r1.ZN(r5, r0, r4)
                    L68:
                        r1 = 0
                        if (r0 == 0) goto L7a
                        boolean r0 = r0.LIZIZ()
                        if (r0 != r4) goto L7a
                    L71:
                        return
                    L72:
                        r0 = r2
                        goto L64
                    L74:
                        r0 = r2
                        goto L68
                    L76:
                        r0 = r2
                        goto L31
                    L78:
                        r0 = r2
                        goto L39
                    L7a:
                        r3.ol1(r2)
                        com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager r0 = r3.n
                        r0.Gb(r1)
                        com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager r0 = r3.n
                        r0.p5(r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1051030dLe.LIZ():void");
                }
            });
        }
        EventBusWrapper.register(this);
        if (this.k == null && cmtContext.h != null && (commentRoot2 = cmtContext.d) != null && commentRoot2.LJ()) {
            ?? r2 = new JsEventSubscriber() { // from class: X.0dLf
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    XReadableMap params;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    if (TextUtils.equals(jsEvent.getEventName(), "relation_lottery_created_comment") && (params = jsEvent.getParams()) != null && params.hasKey(UGCMonitor.EVENT_COMMENT)) {
                        Comment comment = (Comment) GsonProtectorUtils.fromJson(new Gson(), params.getString(UGCMonitor.EVENT_COMMENT), Comment.class);
                        if (comment != null) {
                            comment.setCommentType(1);
                            comment.setUser(AccountProxyService.userService().getCurUser());
                        }
                        EventBusWrapper.post(new C1051050dLg(LotteryEventType.LOTTERY_CREATE, comment, 28));
                    }
                }
            };
            this.k = r2;
            Intrinsics.checkNotNull(r2);
            EventCenter.registerJsEventSubscriber("relation_lottery_created_comment", (JsEventSubscriber) r2, "LotteryCreateEventSubscriber");
        }
        if (this.l == null && cmtContext.h != null && (commentRoot = cmtContext.d) != null && !commentRoot.LJ()) {
            ?? r22 = new JsEventSubscriber() { // from class: X.0dLi
                public String a;
                public String b;

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    XReadableArray array;
                    String str;
                    String string;
                    String string2;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    if (TextUtils.equals(jsEvent.getEventName(), "relation_lottery_condition_comment")) {
                        XReadableMap params = jsEvent.getParams();
                        String string3 = null;
                        if (params != null) {
                            array = params.getArray("quick_comment");
                        } else {
                            array = null;
                        }
                        XReadableMap params2 = jsEvent.getParams();
                        if (params2 != null && params2.hasKey("lottery_id")) {
                            XReadableMap params3 = jsEvent.getParams();
                            if (params3 != null) {
                                string2 = params3.getString("lottery_id");
                            } else {
                                string2 = null;
                            }
                            this.a = string2;
                        }
                        XReadableMap params4 = jsEvent.getParams();
                        if (params4 != null && params4.hasKey("comment_id")) {
                            XReadableMap params5 = jsEvent.getParams();
                            if (params5 != null) {
                                string3 = params5.getString("comment_id");
                            }
                            this.b = string3;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (array != null) {
                            int size = array.size();
                            for (int i = 0; i < size; i++) {
                                if (array != null && (string = array.getString(i)) != null) {
                                    arrayList.add(string);
                                }
                            }
                        }
                        String str2 = this.a;
                        if (str2 != null && (str = this.b) != null) {
                            EventBusWrapper.post(new C1051050dLg(LotteryEventType.LOTTERY_JOIN, null, arrayList, str2, str));
                        }
                    }
                }
            };
            this.l = r22;
            Intrinsics.checkNotNull(r22);
            EventCenter.registerJsEventSubscriber("relation_lottery_condition_comment", (JsEventSubscriber) r22, "LotteryCommentEventSubscriber");
        }
        CommentInputManager commentInputManagerLIZ = C1054540dRJ.LIZ(cmtContext.b, cmtContext.e, new AbstractC1055390dSg() { // from class: X.0dLh
            @Override // X.AbstractC1055390dSg
            public final InterfaceC1052840dOZ LIZ() {
                return this.LIZ.g.c;
            }

            @Override // X.AbstractC1055390dSg
            public final CommentRoot<?> LIZLLL() {
                return this.LIZ.g.d;
            }

            @Override // X.AbstractC1055390dSg
            public final String LJ() {
                return this.LIZ.getEventType();
            }

            @Override // X.AbstractC1055390dSg
            public final Aweme LIZIZ() {
                CommentRoot<?> commentRoot3 = this.LIZ.g.d;
                if (commentRoot3 != null) {
                    return C1052020dNF.LIZIZ(commentRoot3);
                }
                return null;
            }

            @Override // X.AbstractC1055390dSg
            public final Integer LIZJ() {
                return Integer.valueOf(this.LIZ.nl1());
            }

            @Override // X.AbstractC1055390dSg
            public final FeedLiveShareParams LJFF() {
                CommentListInputManagerViewModel commentListInputManagerViewModel = this.LIZ;
                VideoCommentPageParam videoCommentPageParam = commentListInputManagerViewModel.g.h;
                if (videoCommentPageParam != null && videoCommentPageParam.getFeedLiveShareParams() != null) {
                    VideoCommentPageParam videoCommentPageParam2 = commentListInputManagerViewModel.g.h;
                    if (videoCommentPageParam2 == null) {
                        return null;
                    }
                    return videoCommentPageParam2.getFeedLiveShareParams();
                }
                return new FeedLiveShareParams();
            }
        }, CommentPublishScene.COMMENT_LIST, cmtContext.h);
        this.n = commentInputManagerLIZ;
        C1043750d9u c1043750d9u = cmtContext.i;
        if (c1043750d9u != null) {
            c1043750d9u.G = commentInputManagerLIZ;
        }
    }

    @Subscribe
    public final void onLotteryEvent(C1051050dLg event) {
        Fragment fragment;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        C1047690dGG c1047690dGG = this.g;
        if (c1047690dGG != null && (fragment = c1047690dGG.e) != null) {
            InterfaceC1048230dH8 interfaceC1048230dH8 = (InterfaceC1048230dH8) C1056400dUJ.LIZ(InterfaceC1048230dH8.class, fragment);
            if (interfaceC1048230dH8 != null) {
                boolValueOf = Boolean.valueOf(interfaceC1048230dH8.isShowing());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                LotteryEventType lotteryEventType = event.LIZ;
                if (lotteryEventType == LotteryEventType.LOTTERY_CREATE) {
                    this.n.K7(null);
                    return;
                }
                if (lotteryEventType == LotteryEventType.LOTTERY_JOIN) {
                    this.j = true;
                    List<String> list = event.LIZJ;
                    if (list != null && (true ^ list.isEmpty())) {
                        C1046390dEA.LIZJ = event.LIZJ;
                    }
                    String str = LotteryManager.LIZ;
                    LotteryManager.LIZ = event.LIZLLL;
                    LotteryManager.LIZIZ = event.LJ;
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CommentListInputManagerViewModel_onLotteryEvent");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0dLk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.n.LJII(null, null, null);
                        }
                    }, 500L);
                    return;
                }
                if (lotteryEventType != LotteryEventType.LOTTERY_CLOSE || !this.j) {
                    return;
                }
                this.j = false;
                this.n.wd();
            }
        }
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        Object orNull;
        Comment comment;
        String str;
        CommentViewDelegate commentViewDelegate;
        CommentViewDelegate commentViewDelegate2;
        Aweme aliasAweme;
        Object[] objArr;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.g.e instanceof ReplyTreeListFragment) {
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        boolean z = false;
        if (currentActivity != null) {
            C1994307ko.b.getClass();
            String eventType = C562730LvQ.LIZ(currentActivity).getEventType();
            if (eventType == null || !eventType.equals("comment_board")) {
                return;
            }
        }
        if (event.LIZ == 3) {
            Object obj = event.LIZIZ;
            FragmentActivity activity = null;
            if ((obj instanceof Object[]) && (objArr = (Object[]) obj) != null) {
                orNull = ArraysKt___ArraysKt.getOrNull(objArr, 1);
            } else {
                orNull = null;
            }
            if ((orNull instanceof Comment) && (comment = (Comment) orNull) != null) {
                comment.setCommentType(2);
                String awemeId = comment.getAwemeId();
                if (awemeId != null) {
                    CommentRoot<?> commentRoot = this.g.d;
                    if (commentRoot != null) {
                        str = commentRoot.LIZ;
                    } else {
                        str = null;
                    }
                    if (awemeId.equals(str)) {
                        boolean z2 = C1044770dBY.LIZ;
                        if (z2) {
                            C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
                            Fragment fragment = this.g.e;
                            c1041120d5f.getClass();
                            InterfaceC1044810dBc interfaceC1044810dBcLIZ = C1041120d5f.LIZ(fragment);
                            if (interfaceC1044810dBcLIZ != null) {
                                interfaceC1044810dBcLIZ.eB(comment);
                            }
                        } else {
                            C1043750d9u c1043750d9u = this.g.i;
                            if (c1043750d9u != null && (commentViewDelegate = c1043750d9u.F) != null) {
                                commentViewDelegate.LJFF(comment);
                            }
                        }
                        if (C1044620dBJ.LJJJJIZL(comment) || C1044620dBJ.LJJIIJ(comment) || (!C1044620dBJ.LJJIIJ(comment) && comment != null && (aliasAweme = comment.getAliasAweme()) != null && aliasAweme.getVideoReplyStruct() != null)) {
                            C1047160dFP.LIZ.remove(comment);
                            if (z2) {
                                C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
                                Fragment fragment2 = this.g.e;
                                c1043210d92.getClass();
                                InterfaceC1043310d9C interfaceC1043310d9CLIZ = C1043210d92.LIZ(fragment2);
                                if (interfaceC1043310d9CLIZ != null) {
                                    boolean zLIZ = C1045880dDL.LIZ();
                                    Fragment fragment3 = this.g.e;
                                    if (fragment3 != null) {
                                        activity = fragment3.getActivity();
                                    }
                                    C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(activity);
                                    if (c1045850dDILIZIZ != null) {
                                        z = c1045850dDILIZIZ.f;
                                    }
                                    interfaceC1043310d9CLIZ.v6(new C1044570dBE(comment, zLIZ, z));
                                    return;
                                }
                                return;
                            }
                            C1043750d9u c1043750d9u2 = this.g.i;
                            if (c1043750d9u2 == null || (commentViewDelegate2 = c1043750d9u2.F) == null) {
                                return;
                            }
                            Intrinsics.checkNotNullParameter(comment, "comment");
                            CommentListRecyclerViewModel commentListRecyclerViewModel = commentViewDelegate2.d;
                            C1044570dBE c1044570dBE = new C1044570dBE(comment, C1045880dDL.LIZ(), commentViewDelegate2.LJI());
                            commentListRecyclerViewModel.getClass();
                            commentListRecyclerViewModel.cl1(c1044570dBE);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1047300dFd
    public final void Vw(long j, VideoCommentPageParam videoCommentPageParam) {
        String eventType;
        String eventType2;
        String eventType3;
        String eventType4;
        String eventType5;
        String eventType6;
        VideoCommentPageParam videoCommentPageParam2;
        CommentListPanelConfig commentListPanelConfig;
        InterfaceC1055630dT4 interfaceC1055630dT4;
        InterfaceC1055710dTC interfaceC1055710dTC;
        InterfaceC1051110dLm interfaceC1051110dLm;
        InterfaceC1055120dSF interfaceC1055120dSF;
        VideoCommentPageParam videoCommentPageParam3 = this.g.h;
        CharSequence charSequenceCS = null;
        if (videoCommentPageParam3 != null) {
            eventType = videoCommentPageParam3.getEventType();
        } else {
            eventType = null;
        }
        if (!TextUtils.equals("click_comment_chain", eventType)) {
            VideoCommentPageParam videoCommentPageParam4 = this.g.h;
            if (videoCommentPageParam4 != null) {
                eventType2 = videoCommentPageParam4.getEventType();
            } else {
                eventType2 = null;
            }
            if (!Intrinsics.areEqual("comment_reply", eventType2)) {
                VideoCommentPageParam videoCommentPageParam5 = this.g.h;
                if (videoCommentPageParam5 != null) {
                    eventType3 = videoCommentPageParam5.getEventType();
                } else {
                    eventType3 = null;
                }
                if (!Intrinsics.areEqual("video_reply", eventType3)) {
                    VideoCommentPageParam videoCommentPageParam6 = this.g.h;
                    if (videoCommentPageParam6 != null) {
                        eventType4 = videoCommentPageParam6.getEventType();
                    } else {
                        eventType4 = null;
                    }
                    if (!TextUtils.equals("click_comment_bubble", eventType4)) {
                        VideoCommentPageParam videoCommentPageParam7 = this.g.h;
                        if (videoCommentPageParam7 != null) {
                            eventType5 = videoCommentPageParam7.getEventType();
                        } else {
                            eventType5 = null;
                        }
                        if (!Intrinsics.areEqual(eventType5, "hotspot_discussion")) {
                            VideoCommentPageParam videoCommentPageParam8 = this.g.h;
                            if (videoCommentPageParam8 != null) {
                                eventType6 = videoCommentPageParam8.getEventType();
                            } else {
                                eventType6 = null;
                            }
                            if (!Intrinsics.areEqual(eventType6, "discussion_forum")) {
                                boolean zIsShowEmojiPanel = false;
                                if (j == 0) {
                                    CommentRoot<?> commentRoot = this.g.d;
                                    if ((commentRoot != null && !C1042140d7J.LIZ(commentRoot)) || (videoCommentPageParam2 = this.g.h) == null || (commentListPanelConfig = videoCommentPageParam2.getCommentListPanelConfig()) == null || !commentListPanelConfig.isHasBottomInputBar()) {
                                        return;
                                    }
                                    CommentControlUtil commentControlUtil = CommentControlUtil.LIZ;
                                    CommentRoot<?> commentRoot2 = this.g.d;
                                    commentControlUtil.getClass();
                                    Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
                                    if (awemeLIZIZ == null) {
                                        if (commentRoot2 == null || C1052020dNF.LJIILJJIL(commentRoot2)) {
                                            return;
                                        }
                                    } else if (awemeLIZIZ.isCmtSwt() || CommonAdDataBaseUtils.LJJIL(awemeLIZIZ)) {
                                        return;
                                    }
                                    C1055130dSG c1055130dSG = this.n.LIZIZ;
                                    if (c1055130dSG != null && (interfaceC1055120dSF = c1055130dSG.B) != null && interfaceC1055120dSF.RT()) {
                                        return;
                                    }
                                    this.n.wd();
                                    C1053310dPK c1053310dPK = new C1053310dPK();
                                    c1053310dPK.LIZ = "zero_enter_comment_board";
                                    if (videoCommentPageParam != null) {
                                        if (videoCommentPageParam.isShowMentionPanel()) {
                                            C1055130dSG c1055130dSG2 = this.n.LIZIZ;
                                            if (c1055130dSG2 == null || (interfaceC1051110dLm = c1055130dSG2.w) == null) {
                                                return;
                                            }
                                            interfaceC1051110dLm.mn0();
                                            return;
                                        }
                                        if (videoCommentPageParam.isShowImagePanel()) {
                                            C1055130dSG c1055130dSG3 = this.n.LIZIZ;
                                            if (c1055130dSG3 == null || (interfaceC1055710dTC = c1055130dSG3.z) == null) {
                                                return;
                                            }
                                            interfaceC1055710dTC.XD();
                                            return;
                                        }
                                    }
                                    CommentInputManager commentInputManager = this.n;
                                    Fragment fragment = this.g.e;
                                    if (fragment != null && (interfaceC1055630dT4 = (InterfaceC1055630dT4) C1056400dUJ.LIZ(InterfaceC1055630dT4.class, fragment)) != null) {
                                        charSequenceCS = interfaceC1055630dT4.CS();
                                    }
                                    if (videoCommentPageParam != null) {
                                        zIsShowEmojiPanel = videoCommentPageParam.isShowEmojiPanel();
                                    }
                                    commentInputManager.ud(charSequenceCS, zIsShowEmojiPanel, new CommentMobParameters(c1053310dPK));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1047300dFd
    public final void Rk(CharSequence charSequence, List list, InputContent inputContent) {
        InterfaceC1054380dR3 interfaceC1054380dR3;
        CommentInputManager commentInputManager = this.n;
        PublishMobParam publishMobParam = new PublishMobParam();
        publishMobParam.LJIL = this.p;
        ClickPublishParams clickPublishParams = new ClickPublishParams(charSequence, list, inputContent, "send_icon", publishMobParam);
        commentInputManager.getClass();
        C1055130dSG c1055130dSG = commentInputManager.LIZIZ;
        if (c1055130dSG != null && (interfaceC1054380dR3 = c1055130dSG.E) != null) {
            interfaceC1054380dR3.X31(clickPublishParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ca  */
    @Override // X.InterfaceC1047300dFd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void da(com.ss.android.ugc.aweme.comment.model.Comment r11, com.ss.android.ugc.aweme.comment.param.PublishMobParam r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.inputmanager.CommentListInputManagerViewModel.da(com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.comment.param.PublishMobParam, boolean):void");
    }

    @Override // X.InterfaceC1047300dFd
    public final void CB0(Comment comment, CommentMobParameters commentMobParameters, boolean z, boolean z2, boolean z3, boolean z4) {
        InterfaceC1055710dTC interfaceC1055710dTC;
        InterfaceC1051110dLm interfaceC1051110dLm;
        Editable editable;
        String clickType;
        InterfaceC1055490dSq interfaceC1055490dSq;
        InterfaceC1055710dTC interfaceC1055710dTC2;
        InterfaceC1051110dLm interfaceC1051110dLm2;
        InputContent inputContent;
        User user = null;
        if (ml1() != null && Intrinsics.areEqual(ml1(), comment)) {
            C1055130dSG c1055130dSG = this.n.LIZIZ;
            if (c1055130dSG != null && (inputContent = c1055130dSG.u) != null) {
                editable = inputContent.LIZ;
            } else {
                editable = null;
            }
            if (!TextUtils.isEmpty(String.valueOf(editable))) {
                ol1(comment);
                if (z) {
                    this.n.rd();
                    return;
                }
                if (z2) {
                    C1055130dSG c1055130dSG2 = this.n.LIZIZ;
                    if (c1055130dSG2 == null || (interfaceC1051110dLm2 = c1055130dSG2.w) == null) {
                        return;
                    }
                    interfaceC1051110dLm2.mn0();
                    return;
                }
                if (z3) {
                    C1055130dSG c1055130dSG3 = this.n.LIZIZ;
                    if (c1055130dSG3 == null || (interfaceC1055710dTC2 = c1055130dSG3.z) == null) {
                        return;
                    }
                    interfaceC1055710dTC2.XD();
                    return;
                }
                CommentInputManager commentInputManager = this.n;
                if (commentMobParameters == null || (clickType = commentMobParameters.getClickType()) == null) {
                    clickType = "click_text_bar";
                }
                commentInputManager.getClass();
                C1055130dSG c1055130dSG4 = commentInputManager.LIZIZ;
                if (c1055130dSG4 == null || (interfaceC1055490dSq = c1055130dSG4.x) == null) {
                    return;
                }
                interfaceC1055490dSq.xp0(clickType);
                return;
            }
        }
        ol1(comment);
        C1055220dSP c1055220dSP = new C1055220dSP();
        c1055220dSP.LJ = z;
        c1055220dSP.LJIILJJIL = z4;
        if (z2) {
            C1055130dSG c1055130dSG5 = this.n.LIZIZ;
            if (c1055130dSG5 == null || (interfaceC1051110dLm = c1055130dSG5.w) == null) {
                return;
            }
            interfaceC1051110dLm.mn0();
            return;
        }
        if (z3) {
            C1055130dSG c1055130dSG6 = this.n.LIZIZ;
            if (c1055130dSG6 == null || (interfaceC1055710dTC = c1055130dSG6.z) == null) {
                return;
            }
            interfaceC1055710dTC.XD();
            return;
        }
        CommentInputManager commentInputManager2 = this.n;
        if (comment != null) {
            user = comment.getUser();
        }
        commentInputManager2.LJIJJ(user, commentMobParameters, c1055220dSP);
    }
}
