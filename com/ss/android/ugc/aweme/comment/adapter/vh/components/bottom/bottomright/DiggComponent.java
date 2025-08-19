package com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright;

import X.AbstractC1038310d18;
import X.AbstractC1040350d4Q;
import X.C08EC;
import X.C0VSS;
import X.C1038060d0j;
import X.C1038120d0p;
import X.C1038130d0q;
import X.C1038150d0s;
import X.C1038180d0v;
import X.C1038190d0w;
import X.C1038240d11;
import X.C1038390d1G;
import X.C1040310d4M;
import X.C1046610dEW;
import X.C1047160dFP;
import X.C1052020dNF;
import X.C1064340dh7;
import X.C1064360dh9;
import X.C1068710doA;
import X.C14R0;
import X.C16EO;
import X.C2255111D8g;
import X.C566060M1x;
import X.InterfaceC1038010d0e;
import X.InterfaceC1038070d0k;
import X.InterfaceC1038100d0n;
import X.InterfaceC961310b0w;
import Y.ACListenerS61S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.base.ElementComponentType;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView2;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.PartSeeScene;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DiggComponent extends AbstractC1038310d18<C1038130d0q> implements InterfaceC1038100d0n {
    public static final /* synthetic */ int LJIILL = 0;
    public DiggNewView2 LJI;
    public Comment LJII;
    public VideoCommentPageParam LJIIIIZZ;
    public CommentRoot<?> LJIIIZ;
    public boolean LJIIJJI;
    public InterfaceC1038010d0e LJIIL;
    public long LJIIJ = -1;
    public boolean LJIILIIL = true;
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 236));

    @Override // X.AbstractC1038310d18
    public final ElementComponentType LJJI() {
        return ElementComponentType.DIGG;
    }

    public final String LJJIFFI() {
        String str;
        CommentRoot<?> commentRoot = this.LJIIIZ;
        if (commentRoot == null || (str = commentRoot.LIZ) == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJIIIIZZ;
            if (videoCommentPageParam != null) {
                return videoCommentPageParam.getGroupId();
            }
            return null;
        }
        return str;
    }

    @Override // X.InterfaceC1038100d0n
    public final void LIZJ() {
        DiggNewView2 diggNewView2 = this.LJI;
        DiggNewView2 diggNewView22 = null;
        if (diggNewView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView2 = null;
        }
        if (diggNewView2.d) {
            this.LJIIJ--;
            DiggNewView2 diggNewView23 = this.LJI;
            if (diggNewView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            } else {
                diggNewView22 = diggNewView23;
            }
            diggNewView22.LIZJ(this.LJIIJ, false, false);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJI(Object obj) {
        C1038060d0j c1038060d0j;
        if (!(obj instanceof C1038060d0j) || (c1038060d0j = (C1038060d0j) obj) == null) {
            return null;
        }
        return new C1038130d0q(c1038060d0j.LIZ, c1038060d0j.LIZJ, c1038060d0j.LIZIZ, c1038060d0j.LIZLLL, c1038060d0j.LJ, c1038060d0j.LJFF);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        long diggCount;
        C1038060d0j state = (C1038060d0j) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJIILIIL = true;
        this.LJIIIZ = state.LIZIZ;
        this.LJIIIIZZ = state.LIZJ;
        CommentItemViewState commentItemViewState = state.LIZ;
        DiggNewView2 diggNewView2 = null;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        this.LJII = comment;
        this.LJIIJJI = state.LIZLLL;
        if (comment != null) {
            diggCount = comment.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.LJIIJ = diggCount;
        DiggNewView2 diggNewView22 = this.LJI;
        if (diggNewView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView22 = null;
        }
        boolean z = state.LIZLLL;
        boolean z2 = state.LJ;
        diggNewView22.c = z;
        diggNewView22.e = z2;
        Comment comment2 = this.LJII;
        if (comment2 != null) {
            DiggNewView2 diggNewView23 = this.LJI;
            if (diggNewView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                diggNewView23 = null;
            }
            diggNewView23.setAccessibilityDelegate(new C566060M1x(LJIIIZ(), comment2));
            DiggNewView2 diggNewView24 = this.LJI;
            if (diggNewView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            } else {
                diggNewView2 = diggNewView24;
            }
            boolean zIsUserDigged = comment2.isUserDigged();
            long j = this.LJIIJ;
            CommentItemViewState commentItemViewState2 = state.LIZ;
            if (diggNewView2 != null) {
                AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ = LJIIIIZZ(C1038240d11.class);
                if (abstractC1040350d4QLJIIIIZZ != null) {
                    abstractC1040350d4QLJIIIIZZ.LJIILLIIL(new C1038180d0v(commentItemViewState2));
                }
                diggNewView2.LIZJ(j, zIsUserDigged, false);
            }
        }
    }

    public final void LJJII(C1040310d4M c1040310d4M) {
        String enterFrom;
        String cid;
        String str;
        User user;
        Aweme awemeLIZIZ;
        User user2;
        String eventType;
        Comment comment;
        C1046610dEW c1046610dEW = new C1046610dEW("DiggBuryViewDelegate onDiggViewClick", LJJIFFI());
        Map<String, String> map = c1046610dEW.LIZ;
        VideoCommentPageParam videoCommentPageParam = this.LJIIIIZZ;
        String str2 = "";
        if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        map.put("enter_from", enterFrom);
        Map<String, String> map2 = c1046610dEW.LIZ;
        VideoCommentPageParam videoCommentPageParam2 = this.LJIIIIZZ;
        if (videoCommentPageParam2 == null || (cid = videoCommentPageParam2.getCid()) == null) {
            cid = "";
        }
        map2.put("comment_id", cid);
        Map<String, String> map3 = c1046610dEW.LIZ;
        CommentRoot<?> commentRoot = this.LJIIIZ;
        if (commentRoot == null || (str = commentRoot.LIZIZ) == null) {
            str = "";
        }
        map3.put("serviceId", str);
        String uid = null;
        if (!this.LJIIJJI) {
            if (C1068710doA.LIZ(this.LJIIIZ, this.LJIIIIZZ, 5)) {
                c1046610dEW.LIZ.put("checkExternalAppGuide", "true");
                C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_action_digg"), c1046610dEW);
                return;
            } else if (C1047160dFP.LIZ.isDuringPosting(this.LJII) || (comment = this.LJII) == null || comment.getCid() == null) {
                c1046610dEW.LIZ.put("isDuringPosting", "true");
                C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_action_digg"), c1046610dEW);
                return;
            }
        }
        if (DiggNotCheckLoginExperiment.LJ() && !AccountProxyService.userService().isLogin() && C08EC.LIZIZ()) {
            String string = LJIIIZ().getString(R.string.__res_0x7f115099);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            VideoCommentPageParam videoCommentPageParam3 = this.LJIIIIZZ;
            if (videoCommentPageParam3 != null && (eventType = videoCommentPageParam3.getEventType()) != null) {
                str2 = eventType;
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            c0vss.LIZ.putString("group_id", LJJIFFI());
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(LJJIFFI()));
            AccountProxyService.showLogin(currentActivity, str2, "like_comment", c0vss.LIZ);
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(LJIIIZ())) {
            DmtToast.makeNeutralToast(LJIIIZ(), R.string.network_unavailable).show();
            return;
        }
        ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(this, c1040310d4M, c1046610dEW, 7);
        C1038190d0w c1038190d0w = new C1038190d0w(PartSeeScene.DIGG);
        User[] userArr = new User[1];
        Comment comment2 = this.LJII;
        if (comment2 != null) {
            user = comment2.getUser();
        } else {
            user = null;
        }
        userArr[0] = user;
        c1038190d0w.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(userArr);
        CommentRoot<?> commentRoot2 = this.LJIIIZ;
        if (commentRoot2 != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
        } else {
            awemeLIZIZ = null;
        }
        C14R0 c14r0 = new C14R0(awemeLIZIZ, c1038190d0w, new ALambdaS908S0100000_24(this, 151), aLambdaS298S0300000_24);
        if (C1038150d0s.LIZ(this.LJII)) {
            DiggNewView2 diggNewView2 = this.LJI;
            if (diggNewView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                diggNewView2 = null;
            }
            if (!diggNewView2.d) {
                Comment comment3 = this.LJII;
                if (comment3 != null && (user2 = comment3.getUser()) != null) {
                    uid = user2.getUid();
                }
                if (!TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
                    C2255111D8g.LIZIZ.LIZLLL(c14r0);
                    return;
                }
            }
        }
        aLambdaS298S0300000_24.invoke();
    }

    @Override // X.AbstractC1038310d18
    public final View LJJ(View itemView, RecyclerView.ViewHolder holder) {
        C1038120d0p c1038120d0pB9;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Context context = LJIIIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        DiggNewView2 diggNewView2 = new DiggNewView2(context, null);
        this.LJI = diggNewView2;
        diggNewView2.setClipChildren(false);
        DiggNewView2 diggNewView22 = this.LJI;
        if (diggNewView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView22 = null;
        }
        double d = 4;
        diggNewView22.setPadding(UnitUtils.dp2px(d), 0, UnitUtils.dp2px(d), 0);
        DiggNewView2 diggNewView23 = this.LJI;
        if (diggNewView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView23 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(diggNewView23, new ViewGroup.LayoutParams(-2, UnitUtils.dp2px(32)));
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ != null) {
            DiggNewView2 diggNewView24 = this.LJI;
            if (diggNewView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                diggNewView24 = null;
            }
            diggNewView24.setColorMode(commentColorModeLIZ);
        }
        InterfaceC1038070d0k interfaceC1038070d0k = (InterfaceC1038070d0k) LJIILIIL(InterfaceC1038070d0k.class);
        if (interfaceC1038070d0k != null) {
            c1038120d0pB9 = interfaceC1038070d0k.b9();
        } else {
            c1038120d0pB9 = null;
        }
        this.LJIIL = c1038120d0pB9;
        DiggNewView2 diggNewView25 = this.LJI;
        if (diggNewView25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView25 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(diggNewView25, new ACListenerS61S0100000_24(this, 28));
        DiggNewView2 diggNewView26 = this.LJI;
        if (diggNewView26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            return null;
        }
        return diggNewView26;
    }
}
