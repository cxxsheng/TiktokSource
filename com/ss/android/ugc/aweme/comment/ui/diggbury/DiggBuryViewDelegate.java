package com.ss.android.ugc.aweme.comment.ui.diggbury;

import X.C08EC;
import X.C0VSS;
import X.C0XNL;
import X.C1037100czB;
import X.C1038150d0s;
import X.C1038190d0w;
import X.C1038260d13;
import X.C1039850d3c;
import X.C1040310d4M;
import X.C1041290d5w;
import X.C1044620dBJ;
import X.C1046610dEW;
import X.C1047100dFJ;
import X.C1047160dFP;
import X.C1048340dHJ;
import X.C1052020dNF;
import X.C1054590dRO;
import X.C1064340dh7;
import X.C1064360dh9;
import X.C1068710doA;
import X.C14R0;
import X.C16EO;
import X.C2255111D8g;
import X.C566060M1x;
import X.InterfaceC1038220d0z;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentDualAlignmentLoginActionExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggOldView;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.PartSeeScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "仅18年老视频在用，后续新增功能迭代，见DiggComponent/BuryComponent")
/* loaded from: classes18.dex */
public final class DiggBuryViewDelegate implements View.OnClickListener {
    public static final /* synthetic */ int n = 0;
    public final Context a;
    public ViewGroup b;
    public DiggOldView c;
    public DiggNewView d;
    public BuryView e;
    public TextView f;
    public Comment g;
    public CommentItemViewState h;
    public long i;
    public InterfaceC1038220d0z j;
    public CommentColorMode k;
    public CommentRoot<?> l;

    /* renamed from: m, reason: collision with root package name */
    public VideoCommentPageParam f9018m;

    public final String LIZJ() {
        VideoCommentPageParam videoCommentPageParam = this.f9018m;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam.getEventType();
        }
        return null;
    }

    public final String LIZLLL() {
        String str;
        CommentRoot<?> commentRoot = this.l;
        if (commentRoot == null || (str = commentRoot.LIZ) == null) {
            VideoCommentPageParam videoCommentPageParam = this.f9018m;
            if (videoCommentPageParam != null) {
                return videoCommentPageParam.getGroupId();
            }
            return null;
        }
        return str;
    }

    public final void LJ() {
        if (!C1068710doA.LIZ(this.l, this.f9018m, 5) && !C1047160dFP.LIZ.isDuringPosting(this.g)) {
            Comment comment = this.g;
            String strYk1 = null;
            if (comment != null && comment.getCid() != null) {
                if (DiggNotCheckLoginExperiment.LJ() && !AccountProxyService.userService().isLogin()) {
                    String string = this.a.getString(R.string.__res_0x7f110ea8);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = "";
                    if (CommentDualAlignmentLoginActionExp.LIZ()) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        String strLIZJ = LIZJ();
                        if (strLIZJ != null) {
                            str = strLIZJ;
                        }
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("login_title", string);
                        c0vss.LIZ.putString("group_id", LIZLLL());
                        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(LIZLLL()));
                        AccountProxyService.showLogin(currentActivity, str, "like_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0d0y
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                this.a.LJ();
                            }
                        });
                        return;
                    }
                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    String strLIZJ2 = LIZJ();
                    if (strLIZJ2 != null) {
                        str = strLIZJ2;
                    }
                    C0VSS c0vss2 = new C0VSS();
                    c0vss2.LIZ.putString("login_title", string);
                    c0vss2.LIZ.putString("group_id", LIZLLL());
                    c0vss2.LIZ.putString("log_pb", C16EO.LJIJ(LIZLLL()));
                    AccountProxyService.showLogin(currentActivity2, str, "like_comment", c0vss2.LIZ);
                    return;
                }
                if (!NetworkUtils.isNetworkAvailable(this.a)) {
                    DmtToast.makeNeutralToast(this.a, R.string.network_unavailable).show();
                    return;
                }
                BuryView buryView = this.e;
                if (buryView == null) {
                    return;
                }
                Intrinsics.checkNotNull(buryView);
                boolean z = !buryView.d;
                if (z) {
                    long j = this.i - 1;
                    this.i = j;
                    DiggNewView diggNewView = this.d;
                    if (diggNewView != null && diggNewView.d) {
                        diggNewView.I1(j, false, false);
                    }
                    BuryView buryView2 = this.e;
                    if (buryView2 != null) {
                        buryView2.I1(0L, true, true);
                    }
                } else {
                    CommentItemViewState commentItemViewState = this.h;
                    if (commentItemViewState != null) {
                        commentItemViewState.LJJJJI(true);
                    }
                    BuryView buryView3 = this.e;
                    if (buryView3 != null) {
                        buryView3.I1(0L, false, true);
                    }
                }
                C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
                if (c1048340dHJLIZ != null) {
                    strYk1 = c1048340dHJLIZ.Yk1();
                }
                C1054590dRO.LJIIIIZZ(z, LIZJ(), this.l, this.g, this.f9018m, strYk1);
                InterfaceC1038220d0z interfaceC1038220d0z = this.j;
                if (interfaceC1038220d0z != null) {
                    Comment comment2 = this.g;
                    Intrinsics.checkNotNull(comment2);
                    interfaceC1038220d0z.Y1(comment2, z);
                }
            }
        }
    }

    public DiggBuryViewDelegate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.i = -1L;
        this.k = CommentColorMode.MODE_LIGHT;
    }

    public final void LIZ(CommentRoot<?> commentRoot) {
        this.l = commentRoot;
        if (C1047100dFJ.LJII(commentRoot)) {
            BuryView buryView = this.e;
            if (buryView != null) {
                buryView.setVisibility(8);
                return;
            }
            return;
        }
        BuryView buryView2 = this.e;
        if (buryView2 == null) {
            return;
        }
        buryView2.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, DiggBuryViewDelegate.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r4) {
        /*
            r3 = this;
            android.widget.TextView r0 = r3.f
            if (r0 == 0) goto L61
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentAuthorLikeSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            if (r0 != 0) goto L2a
            if (r4 == 0) goto L6c
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r3.f9018m
            if (r0 == 0) goto L6a
            java.lang.String r1 = r0.getAuthorUid()
        L1d:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r3.g
            java.lang.String r0 = X.C1044620dBJ.LJIIIIZZ(r0)
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L6c
            r4 = 1
        L2a:
            android.content.Context r0 = r3.a
            boolean r0 = X.C1045080dC3.LIZ(r0)
            r1 = 8
            if (r4 == 0) goto L62
            if (r0 != 0) goto L62
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = r3.h
            if (r0 == 0) goto L47
            boolean r0 = r0.LJIJJ()
            if (r0 != 0) goto L47
            android.widget.TextView r0 = r3.f
            if (r0 == 0) goto L47
            r0.setVisibility(r2)
        L47:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r3.g
            java.lang.String r1 = X.C1037100czB.LIZIZ(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L5a
            android.widget.TextView r0 = r3.f
            if (r0 == 0) goto L5a
            r0.setText(r1)
        L5a:
            android.widget.TextView r1 = r3.f
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r3.k
            X.C1037100czB.LJ(r1, r0)
        L61:
            return
        L62:
            android.widget.TextView r0 = r3.f
            if (r0 == 0) goto L61
            r0.setVisibility(r1)
            return
        L6a:
            r1 = 0
            goto L1d
        L6c:
            r4 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.diggbury.DiggBuryViewDelegate.LJII(boolean):void");
    }

    public final void LJFF(final C1040310d4M c1040310d4M) {
        String enterFrom;
        String cid;
        String str;
        User user;
        Aweme awemeLIZIZ;
        DiggNewView diggNewView;
        User user2;
        C1046610dEW c1046610dEW = new C1046610dEW("DiggBuryViewDelegate onDiggViewClick", LIZLLL());
        Map<String, String> map = c1046610dEW.LIZ;
        VideoCommentPageParam videoCommentPageParam = this.f9018m;
        String str2 = "";
        if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        map.put("enter_from", enterFrom);
        Map<String, String> map2 = c1046610dEW.LIZ;
        VideoCommentPageParam videoCommentPageParam2 = this.f9018m;
        if (videoCommentPageParam2 == null || (cid = videoCommentPageParam2.getCid()) == null) {
            cid = "";
        }
        map2.put("comment_id", cid);
        Map<String, String> map3 = c1046610dEW.LIZ;
        CommentRoot<?> commentRoot = this.l;
        if (commentRoot == null || (str = commentRoot.LIZIZ) == null) {
            str = "";
        }
        map3.put("serviceId", str);
        if (C1068710doA.LIZ(this.l, this.f9018m, 5)) {
            c1046610dEW.LIZ.put("checkExternalAppGuide", "true");
            C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_action_digg"), c1046610dEW);
            return;
        }
        if (!C1047160dFP.LIZ.isDuringPosting(this.g)) {
            Comment comment = this.g;
            String uid = null;
            if (comment != null && comment.getCid() != null) {
                if (DiggNotCheckLoginExperiment.LJ() && !AccountProxyService.userService().isLogin() && C08EC.LIZIZ()) {
                    String string = this.a.getString(R.string.__res_0x7f115099);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (CommentDualAlignmentLoginActionExp.LIZ()) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        String strLIZJ = LIZJ();
                        if (strLIZJ != null) {
                            str2 = strLIZJ;
                        }
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("login_title", string);
                        c0vss.LIZ.putString("group_id", LIZLLL());
                        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(LIZLLL()));
                        AccountProxyService.showLogin(currentActivity, str2, "like_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0d0x
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                this.a.LJFF(c1040310d4M);
                            }
                        });
                        return;
                    }
                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    String strLIZJ2 = LIZJ();
                    if (strLIZJ2 != null) {
                        str2 = strLIZJ2;
                    }
                    C0VSS c0vss2 = new C0VSS();
                    c0vss2.LIZ.putString("login_title", string);
                    c0vss2.LIZ.putString("group_id", LIZLLL());
                    c0vss2.LIZ.putString("log_pb", C16EO.LJIJ(LIZLLL()));
                    AccountProxyService.showLogin(currentActivity2, str2, "like_comment", c0vss2.LIZ);
                    return;
                }
                if (!NetworkUtils.isNetworkAvailable(this.a)) {
                    DmtToast.makeNeutralToast(this.a, R.string.network_unavailable).show();
                    return;
                }
                ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(this, c1040310d4M, c1046610dEW, 14);
                C1038190d0w c1038190d0w = new C1038190d0w(PartSeeScene.DIGG);
                User[] userArr = new User[1];
                Comment comment2 = this.g;
                if (comment2 != null) {
                    user = comment2.getUser();
                } else {
                    user = null;
                }
                userArr[0] = user;
                c1038190d0w.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(userArr);
                CommentRoot<?> commentRoot2 = this.l;
                if (commentRoot2 != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
                } else {
                    awemeLIZIZ = null;
                }
                C14R0 c14r0 = new C14R0(awemeLIZIZ, c1038190d0w, new ALambdaS908S0100000_24(this, 254), aLambdaS298S0300000_24);
                if (C1038150d0s.LIZ(this.g) && (diggNewView = this.d) != null && (!diggNewView.d)) {
                    Comment comment3 = this.g;
                    if (comment3 != null && (user2 = comment3.getUser()) != null) {
                        uid = user2.getUid();
                    }
                    if (!TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
                        C2255111D8g.LIZIZ.LIZLLL(c14r0);
                        return;
                    }
                }
                aLambdaS298S0300000_24.invoke();
                return;
            }
        }
        c1046610dEW.LIZ.put("isDuringPosting", "true");
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_action_digg"), c1046610dEW);
    }

    public final void LJI(Comment comment, boolean z) {
        CommentRoot<?> commentRoot = this.l;
        if (commentRoot != null) {
            C1052020dNF.LIZIZ(commentRoot);
        }
        if (z) {
            if (comment == null) {
                return;
            }
            this.g = comment;
            this.i = comment.getDiggCount();
            DiggOldView diggOldView = this.c;
            if (diggOldView != null) {
                diggOldView.setAccessibilityDelegate(new C566060M1x(this.a, comment));
            }
            DiggNewView diggNewView = this.d;
            if (diggNewView != null) {
                diggNewView.setAccessibilityDelegate(new C566060M1x(this.a, comment));
            }
            if (C1047160dFP.LIZ.isDuringPosting(comment)) {
                DiggOldView diggOldView2 = this.c;
                if (diggOldView2 != null) {
                    diggOldView2.setVisibility(8);
                }
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            }
            DiggOldView diggOldView3 = this.c;
            if (diggOldView3 != null) {
                diggOldView3.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.b;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            DiggNewView diggNewView2 = this.d;
            boolean zIsUserDigged = comment.isUserDigged();
            long j = this.i;
            boolean zLIZLLL = C1037100czB.LIZLLL(comment);
            if (diggNewView2 != null) {
                LJII(zLIZLLL);
                diggNewView2.I1(j, zIsUserDigged, false);
            }
            BuryView buryView = this.e;
            if (buryView != null) {
                buryView.I1(0L, comment.getUserBuried(), false);
                return;
            }
            return;
        }
        DiggOldView diggOldView4 = this.c;
        if (diggOldView4 != null) {
            diggOldView4.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public static void LIZIZ(DiggBuryViewDelegate diggBuryViewDelegate, View view) {
        BuryView buryView;
        InterfaceC1038220d0z interfaceC1038220d0z;
        int i;
        InterfaceC1038220d0z interfaceC1038220d0z2;
        int i2;
        InterfaceC1038220d0z interfaceC1038220d0z3;
        int i3;
        String simpleName = null;
        if (diggBuryViewDelegate.g != null && !ClickUtils.LIZ.isDoubleClick(view, 500L) && !C1047160dFP.LIZ.isDuringPostingAndRetryOrToast(diggBuryViewDelegate.g, diggBuryViewDelegate.a, new ALambdaS855S0100000_24(diggBuryViewDelegate, 365))) {
            if (Intrinsics.areEqual(view, diggBuryViewDelegate.c)) {
                DiggOldView diggOldView = diggBuryViewDelegate.c;
                if (diggOldView != null) {
                    if (!diggOldView.d) {
                        C1038260d13.LIZ(diggOldView, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110917));
                    } else if (diggOldView.d) {
                        C1038260d13.LIZ(diggOldView, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110912));
                    }
                }
            } else if (Intrinsics.areEqual(view, diggBuryViewDelegate.d)) {
                DiggNewView diggNewView = diggBuryViewDelegate.d;
                if (diggNewView != null) {
                    if (!diggNewView.d) {
                        C1038260d13.LIZ(diggNewView, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110917));
                    } else if (diggNewView.d) {
                        C1038260d13.LIZ(diggNewView, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110912));
                    }
                }
            } else if (Intrinsics.areEqual(view, diggBuryViewDelegate.e) && (buryView = diggBuryViewDelegate.e) != null) {
                if (!buryView.d) {
                    C1038260d13.LIZ(buryView, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110913));
                } else if (buryView.d) {
                    C1038260d13.LIZ(buryView, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110911));
                }
            }
            if (Intrinsics.areEqual(view, diggBuryViewDelegate.c)) {
                if (C1039850d3c.LIZ(diggBuryViewDelegate.g)) {
                    Comment comment = diggBuryViewDelegate.g;
                    if (comment != null && (interfaceC1038220d0z3 = diggBuryViewDelegate.j) != null) {
                        Intrinsics.checkNotNull(comment);
                        DiggOldView diggOldView2 = diggBuryViewDelegate.c;
                        if (diggOldView2 != null && diggOldView2.d) {
                            i3 = 2;
                        } else {
                            i3 = 1;
                        }
                        new C1040310d4M(comment, null, false, i3, false);
                        interfaceC1038220d0z3.LLJI();
                    }
                } else {
                    diggBuryViewDelegate.LJFF(null);
                }
            } else if (Intrinsics.areEqual(view, diggBuryViewDelegate.d)) {
                if (C1039850d3c.LIZ(diggBuryViewDelegate.g)) {
                    Comment comment2 = diggBuryViewDelegate.g;
                    if (comment2 != null && (interfaceC1038220d0z2 = diggBuryViewDelegate.j) != null) {
                        Intrinsics.checkNotNull(comment2);
                        DiggNewView diggNewView2 = diggBuryViewDelegate.d;
                        if (diggNewView2 != null && diggNewView2.d) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                        new C1040310d4M(comment2, null, false, i2, false);
                        interfaceC1038220d0z2.LLJI();
                    }
                } else {
                    diggBuryViewDelegate.LJFF(null);
                }
            } else if (Intrinsics.areEqual(view, diggBuryViewDelegate.e)) {
                if (C1039850d3c.LIZ(diggBuryViewDelegate.g)) {
                    Comment comment3 = diggBuryViewDelegate.g;
                    if (comment3 != null && (interfaceC1038220d0z = diggBuryViewDelegate.j) != null) {
                        Intrinsics.checkNotNull(comment3);
                        BuryView buryView2 = diggBuryViewDelegate.e;
                        if (buryView2 != null && buryView2.d) {
                            i = 4;
                        } else {
                            i = 3;
                        }
                        new C1040310d4M(comment3, null, false, i, false);
                        interfaceC1038220d0z.LLJI();
                    }
                } else {
                    diggBuryViewDelegate.LJ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(diggBuryViewDelegate.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.dig18.dig19", "com_ss_android_ugc_aweme_comment_ui_diggbury_DiggBuryViewDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
