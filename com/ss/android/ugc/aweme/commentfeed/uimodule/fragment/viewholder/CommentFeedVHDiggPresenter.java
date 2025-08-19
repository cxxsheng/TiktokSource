package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C08EC;
import X.C0VSS;
import X.C1035830cx8;
import X.C1038140d0r;
import X.C1038150d0s;
import X.C1038190d0w;
import X.C1038580d1Z;
import X.C1046610dEW;
import X.C1047160dFP;
import X.C1052020dNF;
import X.C1064340dh7;
import X.C1064360dh9;
import X.C14R0;
import X.C16EO;
import X.C2255111D8g;
import Y.ACListenerS16S0400000_24;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.CommentFeedDiggView;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.privacy.PartSeeScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentFeedVHDiggPresenter extends AbstractC1035510cwc {
    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return true;
    }

    @Override // X.AbstractC1035870cxC
    public final boolean Z() {
        return true;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedVHDiggUIModule.class;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHDiggPresenter(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035510cwc, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        CommentRoot<?> commentRoot;
        final Comment comment;
        final CommentFeedDiggView commentFeedDiggView;
        super.onBind(qModel);
        C1035830cx8 c1035830cx8 = this.d;
        if (c1035830cx8 != null && (commentRoot = c1035830cx8.LJI) != null && (comment = this.g) != null && (commentFeedDiggView = (CommentFeedDiggView) getQuery().find(R.id.d_8).viewNullable()) != null) {
            TimonTransmit.android_view_View_post(commentFeedDiggView, new Runnable() { // from class: X.0cyw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    commentFeedDiggView.I1(comment.getDiggCount(), comment.isUserDigged(), false);
                    C1035830cx8 c1035830cx82 = this.d;
                    if (c1035830cx82 != null && c1035830cx82.LJIILLIIL) {
                        return;
                    }
                    commentFeedDiggView.setVisibility(0);
                }
            });
            ImageView imageView = commentFeedDiggView.j;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                float f = 32;
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
            TextView textView = commentFeedDiggView.i;
            if (textView != null) {
                textView.setTextSize(1, 13.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentFeedDiggView, new ACListenerS16S0400000_24(this, commentFeedDiggView, comment, commentRoot, 2));
        }
    }

    public final void e0(final C1038140d0r c1038140d0r) {
        String str;
        String cid;
        String str2;
        String str3;
        CommentRoot<?> commentRoot;
        CommentFeedDiggView commentFeedDiggView = c1038140d0r.LIZ;
        Comment comment = c1038140d0r.LIZIZ;
        CommentRoot<?> commentRoot2 = c1038140d0r.LIZJ;
        C1046610dEW c1046610dEW = new C1046610dEW("CommentFeedDiggUIModule onClick", commentRoot2.LIZ);
        Map<String, String> map = c1046610dEW.LIZ;
        C1035830cx8 c1035830cx8 = this.d;
        String str4 = "";
        if (c1035830cx8 == null || (str = c1035830cx8.LJFF) == null) {
            str = "";
        }
        map.put("enter_from", str);
        Map<String, String> map2 = c1046610dEW.LIZ;
        Comment comment2 = this.g;
        if (comment2 == null || (cid = comment2.getCid()) == null) {
            cid = "";
        }
        map2.put("comment_id", cid);
        c1046610dEW.LIZ.put("serviceId", commentRoot2.LIZIZ);
        if (!C1047160dFP.LIZ.isDuringPosting(comment) && comment.getCid() != null) {
            if (!NetworkUtils.isNetworkAvailable(getView().getContext())) {
                DmtToast.makeNeutralToast(getView().getContext(), R.string.network_unavailable).show();
                return;
            }
            C1035830cx8 c1035830cx82 = this.d;
            String uid = null;
            if (c1035830cx82 != null && (commentRoot = c1035830cx82.LJI) != null) {
                str2 = commentRoot.LIZ;
            } else {
                str2 = null;
            }
            if (c1038140d0r.LIZLLL && ((C1038580d1Z.LIZ() || (DiggNotCheckLoginExperiment.LJ() && C08EC.LIZIZ())) && !AccountProxyService.userService().isLogin())) {
                String string = getView().getContext().getString(R.string.__res_0x7f115099);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                C1035830cx8 c1035830cx83 = this.d;
                if (c1035830cx83 != null && (str3 = c1035830cx83.LJFF) != null) {
                    str4 = str3;
                }
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                c0vss.LIZ.putString("group_id", str2);
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(str2));
                AccountProxyService.showLogin(currentActivity, str4, "like_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0d0t
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.e0(c1038140d0r);
                    }
                });
                return;
            }
            ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(this, c1038140d0r, c1046610dEW, 17);
            C1038190d0w c1038190d0w = new C1038190d0w(PartSeeScene.DIGG);
            c1038190d0w.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(comment.getUser());
            C14R0 c14r0 = new C14R0(C1052020dNF.LIZIZ(commentRoot2), c1038190d0w, new ALambdaS908S0100000_24(this, 331), aLambdaS298S0300000_24);
            if (C1038150d0s.LIZ(comment) && !commentFeedDiggView.d) {
                User user = comment.getUser();
                if (user != null) {
                    uid = user.getUid();
                }
                if (!TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
                    C2255111D8g.LIZIZ.LIZLLL(c14r0);
                    return;
                }
            }
            aLambdaS298S0300000_24.invoke();
            return;
        }
        c1046610dEW.LIZ.put("isDuringPosting", "true");
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_action_digg"), c1046610dEW);
    }
}
