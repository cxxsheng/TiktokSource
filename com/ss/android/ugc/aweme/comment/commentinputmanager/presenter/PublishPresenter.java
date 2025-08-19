package com.ss.android.ugc.aweme.comment.commentinputmanager.presenter;

import X.AbstractC1049810dJg;
import X.AbstractC1054300dQv;
import X.AbstractC1055280dSV;
import X.C1006140cBF;
import X.C1032360crX;
import X.C1039430d2w;
import X.C1040040d3v;
import X.C1042140d7J;
import X.C1042830d8Q;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044540dBB;
import X.C1044770dBY;
import X.C1045260dCL;
import X.C1045480dCh;
import X.C1045510dCk;
import X.C1045850dDI;
import X.C1047160dFP;
import X.C1047170dFQ;
import X.C1047380dFl;
import X.C1048920dIF;
import X.C1049900dJp;
import X.C1050390dKc;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C1052570dO8;
import X.C1052580dO9;
import X.C1052640dOF;
import X.C1053310dPK;
import X.C1054250dQq;
import X.C1054260dQr;
import X.C1054320dQx;
import X.C1054330dQy;
import X.C1054370dR2;
import X.C1054510dRG;
import X.C1055130dSG;
import X.C1055180dSL;
import X.C1055930dTY;
import X.C1066560dkh;
import X.C1289380jY5;
import X.C16EP;
import X.C194868115r;
import X.C2178201A6l;
import X.C2255111D8g;
import X.C2304211F1c;
import X.C421970GZs;
import X.C471110ISs;
import X.C999980c1J;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044930dBo;
import X.InterfaceC1049770dJc;
import X.InterfaceC1054340dQz;
import X.InterfaceC1054380dR3;
import X.InterfaceC1055120dSF;
import X.InterfaceC1055400dSh;
import X.InterfaceC1055610dT2;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.TwiceVerifyApiServerException;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentLivePhotoPublishExp;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentEvaluateData;
import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.MultiReplyComment;
import com.ss.android.ugc.aweme.comment.model.MultiReplyCommentResp;
import com.ss.android.ugc.aweme.comment.model.RiskModel;
import com.ss.android.ugc.aweme.comment.model.ToolTipInfoStruct;
import com.ss.android.ugc.aweme.comment.monitor.CommentPublishSliException;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.PasteEditMethod;
import com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.util.PostCommentMobUtil;
import com.ss.android.ugc.aweme.comment.util.VideoReplyHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.experiment.CommentTextSupportPublishAwemeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.ISchoolService;
import com.ss.android.ugc.aweme.school.api.SchoolParams;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class PublishPresenter extends AbstractC1055280dSV<AbstractC1054300dQv> implements InterfaceC1054380dR3, InterfaceC1049770dJc {
    public CommentPublishPresenter f;
    public boolean g;
    public C1054260dQr h;
    public C1054370dR2 i;
    public final Lazy j;
    public PublishMobParam k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C1045850dDI f8967m;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x078d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.aweme.comment.model.ClickPublishParams r20) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.PublishPresenter.LJIIJ(com.ss.android.ugc.aweme.comment.model.ClickPublishParams):void");
    }

    public final C1045850dDI LJIILL() {
        C1045850dDI c1045850dDI = this.f8967m;
        if (c1045850dDI != null) {
            return c1045850dDI;
        }
        C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.c.b);
        this.f8967m = c1045850dDILIZIZ;
        return c1045850dDILIZIZ;
    }

    @Override // X.InterfaceC1054380dR3
    public final Comment getReplyComment() {
        AbstractC1054300dQv abstractC1054300dQv = (AbstractC1054300dQv) this.d;
        if (abstractC1054300dQv != null) {
            return abstractC1054300dQv.LIZ();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0dR2, com.ss.android.ugc.aweme.comment.services.OnKeyBoardService] */
    @Override // X.AbstractC1055280dSV
    public final void LIZJ() {
        CommentPublishPresenter commentPublishPresenter = new CommentPublishPresenter();
        this.f = commentPublishPresenter;
        commentPublishPresenter.LJJ(this);
        ?? r1 = new OnKeyBoardService() { // from class: X.0dR2
            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void onClickPublishInternal(ClickPublishParams clickPublishParams) {
                Intrinsics.checkNotNullParameter(clickPublishParams, "clickPublishParams");
                this.LIZ.X31(clickPublishParams);
            }
        };
        this.i = r1;
        InterfaceC1055400dSh interfaceC1055400dSh = this.c.C;
        if (interfaceC1055400dSh != 0) {
            interfaceC1055400dSh.PL0(r1);
        }
    }

    @Override // X.AbstractC1055520dSt
    public final void onDestroy() {
        InterfaceC1055400dSh interfaceC1055400dSh;
        C1054370dR2 c1054370dR2 = this.i;
        if (c1054370dR2 != null && (interfaceC1055400dSh = this.c.C) != null) {
            interfaceC1055400dSh.hy(c1054370dR2);
        }
        CommentPublishPresenter commentPublishPresenter = this.f;
        if (commentPublishPresenter != null) {
            commentPublishPresenter.unBindView();
        }
        CommentPublishPresenter commentPublishPresenter2 = this.f;
        if (commentPublishPresenter2 != null) {
            commentPublishPresenter2.unBindModel();
        }
        ((LinkedHashMap) VideoReplyHelper.LIZIZ).clear();
    }

    @Override // X.InterfaceC1054380dR3
    public final void Ea(int i) {
        boolean z;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
    }

    @Override // X.InterfaceC1054380dR3
    public final void V71(Comment comment) {
        AbstractC1054300dQv abstractC1054300dQv = (AbstractC1054300dQv) this.d;
        if (abstractC1054300dQv != null) {
            abstractC1054300dQv.LJIIIZ(comment, true);
        }
    }

    @Override // X.InterfaceC1054380dR3
    public final void ah0(Comment comment) {
        AbstractC1054300dQv abstractC1054300dQv = (AbstractC1054300dQv) this.d;
        if (abstractC1054300dQv != null) {
            abstractC1054300dQv.LJIIIZ(comment, false);
        }
    }

    @Override // X.InterfaceC1049770dJc
    public final void o8(long j) {
        InterfaceC1054340dQz interfaceC1054340dQz = this.c.i;
        if (interfaceC1054340dQz != null) {
            interfaceC1054340dQz.o8(j);
        }
    }

    public static String LJIIL(CommentPublishParameters commentPublishParameters) {
        if (!TextUtils.isEmpty(commentPublishParameters.d) && !Intrinsics.areEqual("0", commentPublishParameters.d)) {
            return "reply_to_reply";
        }
        if (!TextUtils.isEmpty(commentPublishParameters.b)) {
            return "reply";
        }
        return "origin";
    }

    @Override // X.InterfaceC1049770dJc
    public final void JA0(Map<String, ? extends Comment> map) {
        if (map == null) {
            return;
        }
        InputContent inputContent = this.c.u;
        if (inputContent != null) {
            inputContent.LIZ = null;
            inputContent.LIZ();
        }
        InterfaceC1055400dSh interfaceC1055400dSh = this.c.C;
        if (interfaceC1055400dSh != null) {
            C1053310dPK c1053310dPK = new C1053310dPK();
            c1053310dPK.LJIIIIZZ = "post_comment";
            interfaceC1055400dSh.K7(new CommentMobParameters(c1053310dPK));
        }
        InterfaceC1054340dQz interfaceC1054340dQz = this.c.i;
        if (interfaceC1054340dQz != null) {
            interfaceC1054340dQz.Af(map);
        }
    }

    @Override // X.InterfaceC1049770dJc
    public final void tI0(List<MultiReplyComment> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator<MultiReplyComment> it = result.iterator();
        while (it.hasNext()) {
            it.next();
        }
        InterfaceC1054340dQz interfaceC1054340dQz = this.c.i;
        if (interfaceC1054340dQz != null) {
            interfaceC1054340dQz.LJIILL(result);
        }
        InterfaceC1055610dT2 interfaceC1055610dT2LJI = this.c.LJI();
        if (interfaceC1055610dT2LJI != null) {
            ((C1055180dSL) interfaceC1055610dT2LJI).Zk1(this.c.LJII(), "multi_reply");
        }
    }

    public final int LJIILJJIL(Comment comment) {
        CommentViewDelegate commentViewDelegate;
        List<Comment> listFc0;
        if (comment == null) {
            return -1;
        }
        InterfaceC1044930dBo interfaceC1044930dBoLIZIZ = null;
        if (C1044770dBY.LIZ) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            Fragment fragment = this.c.e;
            c1043210d92.getClass();
            interfaceC1044930dBoLIZIZ = C1043210d92.LIZIZ(fragment);
        } else {
            C1043750d9u c1043750d9u = (C1043750d9u) this.j.getValue();
            if (c1043750d9u != null && (commentViewDelegate = c1043750d9u.F) != null) {
                interfaceC1044930dBoLIZIZ = commentViewDelegate.d;
            }
        }
        String strLJIIL = C1042140d7J.LJIIL(comment);
        if (interfaceC1044930dBoLIZIZ == null || (listFc0 = interfaceC1044930dBoLIZIZ.Fc0()) == null) {
            return -1;
        }
        Iterator<Comment> it = listFc0.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getCid(), strLJIIL)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null || !C1066560dkh.LIZ(numValueOf, -1)) {
            return -1;
        }
        return numValueOf.intValue() + 1;
    }

    @Override // X.InterfaceC1049770dJc
    public final void Zd1(CommentEvaluateData commentEvaluateData) {
        Integer numLIZ;
        CommentViewDelegate commentViewDelegate;
        CommentListRecyclerViewModel commentListRecyclerViewModel;
        if ((C1040040d3v.LIZ() || CommentTextSupportPublishAwemeExp.LIZ()) && (numLIZ = commentEvaluateData.LIZ()) != null && numLIZ.intValue() == 1) {
            if (C1044770dBY.LIZ) {
                C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
                Fragment fragment = this.c.e;
                c1043210d92.getClass();
                InterfaceC1043310d9C interfaceC1043310d9CLIZIZ = C1043210d92.LIZIZ(fragment);
                if (interfaceC1043310d9CLIZIZ != null) {
                    interfaceC1043310d9CLIZIZ.v6(new C1044540dBB(commentEvaluateData));
                    return;
                }
                return;
            }
            C1043750d9u c1043750d9u = (C1043750d9u) this.j.getValue();
            if (c1043750d9u == null || (commentViewDelegate = c1043750d9u.F) == null || (commentListRecyclerViewModel = commentViewDelegate.d) == null) {
                return;
            }
            commentListRecyclerViewModel.cl1(new C1044540dBB(commentEvaluateData));
        }
    }

    @Override // X.InterfaceC1049770dJc
    public final void Sg0(Comment comment) throws Resources.NotFoundException {
        Aweme awemeLIZIZ;
        String replyId;
        String text;
        List<TextExtraStruct> textExtra;
        String str;
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        InputContent inputContent = this.c.u;
        String replyId2 = null;
        if (inputContent != null) {
            inputContent.LIZ = null;
            inputContent.LIZ();
        }
        Integer numLJFF = this.c.LJFF();
        if (numLJFF != null && numLJFF.intValue() == 20) {
            String str2 = LotteryManager.LIZ;
            Context context = this.c.getContext();
            String strLJII = this.c.LJII();
            String str3 = LotteryManager.LIZ;
            String str4 = LotteryManager.LIZIZ;
            C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ != null) {
                str = c1054510dRGLJIIIZ.LIZ;
            } else {
                str = null;
            }
            LotteryManager.LIZLLL(context, strLJII, 1, str3, str4, str, this.c.f);
            LotteryManager.LIZJ = true;
        }
        C1055130dSG c1055130dSG = this.c;
        InterfaceC1055400dSh interfaceC1055400dSh = c1055130dSG.C;
        if (interfaceC1055400dSh != null) {
            C1053310dPK c1053310dPK = new C1053310dPK();
            c1053310dPK.LJIIIIZZ = "post_comment";
            Context context2 = c1055130dSG.getContext();
            if (comment != null) {
                text = comment.getText();
                textExtra = comment.getTextExtra();
            } else {
                text = null;
                textExtra = null;
            }
            c1053310dPK.LJIIIZ = CommentHelper.LIZLLL(context2, text, textExtra);
            interfaceC1055400dSh.K7(new CommentMobParameters(c1053310dPK));
        }
        AbstractC1054300dQv abstractC1054300dQv = (AbstractC1054300dQv) this.d;
        if (abstractC1054300dQv != null) {
            abstractC1054300dQv.LJ(comment);
        }
        if (comment != null) {
            if ((comment.getServiceId() == 1201 && ((replyId = comment.getReplyId()) == null || replyId.length() == 0)) || Intrinsics.areEqual("0", comment.getReplyId())) {
                replyId2 = String.valueOf(comment.getGroupId());
            } else if (!TextUtils.isEmpty(comment.getReplyToReplyId()) && !Intrinsics.areEqual("0", comment.getReplyToReplyId())) {
                replyId2 = comment.getReplyToReplyId();
            } else {
                replyId2 = comment.getReplyId();
            }
        }
        InterfaceC1055610dT2 interfaceC1055610dT2LJI = this.c.LJI();
        if (interfaceC1055610dT2LJI != null) {
            ((C1055180dSL) interfaceC1055610dT2LJI).Zk1(this.c.LJII(), replyId2);
        }
        if (commentRootLJIIJJI != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null && awemeLIZIZ.getAwemeType() == 106) {
            return;
        }
        C1289380jY5.LJIIL(UGCMonitor.EVENT_COMMENT, "publish");
    }

    @Override // X.InterfaceC1054380dR3
    public final void t(Comment comment) {
        int commentType;
        String str;
        String strLIZ;
        CommentPublishScene commentPublishScene;
        C1047170dFQ c1047170dFQ;
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if (c1047160dFP.isRetrying(comment)) {
            return;
        }
        C1052230dNa.LIZJ("retryToPublish");
        if (comment != null) {
            Map<String, C1047170dFQ> map = C1047160dFP.LIZJ;
            String fakeId = comment.getFakeId();
            HashMap map2 = (HashMap) map;
            C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
            if (c1047170dFQ2 != null) {
                c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 3, null, 0, null, 0, 0, 126);
            } else {
                c1047170dFQ = new C1047170dFQ(3, (Comment) null, 0, (AbstractC1049810dJg) null, 0, 0, 126);
            }
            map2.put(fakeId, c1047170dFQ);
        }
        AbstractC1049810dJg abstractC1049810dJgLIZLLL = C1047160dFP.LIZLLL(comment);
        if (abstractC1049810dJgLIZLLL != null) {
            String str2 = null;
            if (abstractC1049810dJgLIZLLL instanceof CommentPublishParameters) {
                CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
                C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
                if (c1054510dRGLJIIIZ != null) {
                    str = c1054510dRGLJIIIZ.LIZ;
                } else {
                    str = null;
                }
                CommentInputParam commentInputParam = this.c.h;
                if (commentInputParam != null && (commentPublishScene = commentInputParam.LIZLLL) != null) {
                    strLIZ = C1052570dO8.LIZ(commentPublishScene);
                } else {
                    strLIZ = null;
                }
                String strLJIIL = LJIIL((CommentPublishParameters) abstractC1049810dJgLIZLLL);
                C1054510dRG c1054510dRGLJIIIZ2 = this.c.LJIIIZ();
                if (c1054510dRGLJIIIZ2 != null) {
                    str2 = c1054510dRGLJIIIZ2.LIZJ;
                }
                C1054260dQr c1054260dQr = new C1054260dQr(commentRootLJIIJJI, str, strLIZ, true, strLJIIL, str2);
                this.h = c1054260dQr;
                CommentPublishPresenter commentPublishPresenter = this.f;
                if (commentPublishPresenter != null) {
                    commentPublishPresenter.a = c1054260dQr;
                }
            }
            CommentPublishPresenter commentPublishPresenter2 = this.f;
            if (commentPublishPresenter2 != null) {
                if (comment != null) {
                    commentType = comment.getCommentType();
                } else {
                    commentType = 0;
                }
                commentPublishPresenter2.e = commentType;
            }
            CommentPublishPresenter commentPublishPresenter3 = this.f;
            if (commentPublishPresenter3 != null && Boolean.valueOf(commentPublishPresenter3.sendRequest(abstractC1049810dJgLIZLLL)) != null) {
                return;
            }
        }
        c1047160dFP.setFailed(comment);
    }

    @Override // X.InterfaceC1054380dR3
    public final void X31(ClickPublishParams clickPublishParams) {
        int length;
        int contentMaxCount;
        Integer numValueOf;
        User author;
        InputContent inputContent;
        int i;
        boolean z;
        int i2;
        BravoInputConfig bravoInputConfig;
        InputAreaConfig inputAreaConfig;
        long jLongValue;
        Intrinsics.checkNotNullParameter(clickPublishParams, "clickPublishParams");
        C1052580dO9 c1052580dO9 = new C1052580dO9("processClickPublishInternal", "");
        c1052580dO9.LJFF("sendMethod", clickPublishParams.LJI());
        C1052230dNa.LIZIZ(c1052580dO9);
        InterfaceC1055120dSF interfaceC1055120dSF = this.c.B;
        int pageType = 0;
        if (interfaceC1055120dSF != null && interfaceC1055120dSF.iC0()) {
            InputContent inputContent2 = this.c.u;
            if (inputContent2 != null) {
                int iLIZ = CommentLivePhotoPublishExp.LIZ();
                List<ImageModel> list = inputContent2.LJFF;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Long liveDuration = ((ImageModel) it.next()).getLiveDuration();
                        if (liveDuration != null) {
                            jLongValue = liveDuration.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jLongValue > iLIZ) {
                            C1052230dNa.LIZJ("tryPublishComment: contains limit live photo");
                            CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
                            C1055130dSG c1055130dSG = this.c;
                            ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(this, clickPublishParams, 20);
                            commentDuxComponent.getClass();
                            CommentDuxComponent.LIZLLL(c1055130dSG, aLambdaS549S0200000_24);
                            return;
                        }
                    }
                }
            }
            CharSequence textContent = clickPublishParams.getTextContent();
            if (textContent != null) {
                length = textContent.length();
            } else {
                length = 0;
            }
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            if (commentRootLJIIJJI != null) {
                commentRootLJIIJJI.LIZIZ();
            }
            boolean zIsLongCommentDisabled = this.c.LJIIIIZZ().isLongCommentDisabled();
            CommentInputParam commentInputParam = this.c.h;
            if (commentInputParam != null && (bravoInputConfig = commentInputParam.LJIIJ) != null && (inputAreaConfig = bravoInputConfig.getInputAreaConfig()) != null) {
                contentMaxCount = inputAreaConfig.getContentMaxCount();
            } else {
                contentMaxCount = -1;
            }
            if (length > C1052640dOF.LIZ(zIsLongCommentDisabled, contentMaxCount, getReplyComment())) {
                if (C1039430d2w.LIZ) {
                    i2 = R.string.__res_0x7f111625;
                } else {
                    i2 = R.string.__res_0x7f110d33;
                }
                DmtToast.makeNeutralToast(this.c.getContext(), i2).show();
                return;
            }
            String strValueOf = String.valueOf(clickPublishParams.getTextContent());
            int length2 = strValueOf.length() - 1;
            int i3 = 0;
            boolean z2 = false;
            while (i3 <= length2) {
                if (!z2) {
                    i = i3;
                } else {
                    i = length2;
                }
                if (Intrinsics.compare((int) strValueOf.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i3++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length2--;
                }
            }
            if (!TextUtils.isEmpty(strValueOf.subSequence(i3, length2 + 1).toString()) || ((inputContent = clickPublishParams.getInputContent()) != null && inputContent.LIZIZ())) {
                if (clickPublishParams.LJ()) {
                    return;
                }
                SchoolService schoolService = SchoolService.INSTANCE;
                Context context = this.c.getContext();
                String eventType = this.c.getEventType();
                PublishMobParam publishMobParamLJFF = clickPublishParams.LJFF();
                String str = null;
                numValueOf = null;
                Integer numValueOf2 = null;
                String str2 = null;
                if (publishMobParamLJFF != null) {
                    VideoCommentPageParam videoCommentPageParam = publishMobParamLJFF.LJII;
                    if (videoCommentPageParam != null) {
                        pageType = videoCommentPageParam.getPageType();
                    }
                    numValueOf = Integer.valueOf(pageType);
                } else {
                    numValueOf = null;
                }
                if (schoolService.LJIJ(context, eventType, numValueOf, C1052020dNF.LIZIZ(this.c.LJIIJJI()), ISchoolService.InterceptVerifyType.SEND_COMMENT)) {
                    SchoolParams.Builder builder = new SchoolParams.Builder();
                    builder.enterFrom(this.c.getEventType());
                    builder.enterMethod("post_comment");
                    builder.context(this.c.getContext());
                    builder.LIZLLL = C1052020dNF.LIZIZ(this.c.LJIIJJI());
                    builder.fromBlock(true);
                    builder.needHint(true);
                    Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.c.LJIIJJI());
                    if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
                        numValueOf2 = Integer.valueOf(author.getFollowStatus());
                    }
                    builder.LJII = numValueOf2;
                    builder.onSuccess(new ALambdaS549S0200000_24(this, clickPublishParams, 21));
                    schoolService.openSchoolVerify(builder.build());
                    return;
                }
                C1055130dSG c1055130dSG2 = this.c;
                int i4 = c1055130dSG2.H;
                if (i4 == 1) {
                    DuxToast.showText(c1055130dSG2.getContext(), R.string.__res_0x7f110943);
                    String strLJII = this.c.LJII();
                    C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
                    if (c1054510dRGLJIIIZ != null) {
                        str2 = c1054510dRGLJIIIZ.LIZ;
                    }
                    C1048920dIF.LJIIJJI(strLJII, str2, "loading");
                    return;
                }
                if (i4 == 2) {
                    String strLJII2 = c1055130dSG2.LJII();
                    C1054510dRG c1054510dRGLJIIIZ2 = this.c.LJIIIZ();
                    if (c1054510dRGLJIIIZ2 != null) {
                        str = c1054510dRGLJIIIZ2.LIZ;
                    }
                    C1048920dIF.LJIIJJI(strLJII2, str, "fail");
                }
                LJIIJ(clickPublishParams);
                return;
            }
            DmtToast.makeNeutralToast(this.c.getContext(), R.string.__res_0x7f1115f5).show();
        }
    }

    @Override // X.InterfaceC1049770dJc
    public final void dG(CommentResponse commentResponse) {
        String awemeId;
        String replyId;
        String replyId2;
        String uid;
        CommentRoot<?> commentRootLJIIJJI;
        Aweme awemeLIZIZ;
        User userLIZIZ;
        String str;
        String str2;
        String cid;
        CommentInputParam commentInputParam;
        int iHashCode;
        Aweme awemeLIZIZ2;
        String str3;
        String str4;
        String cid2 = null;
        C1289380jY5.LJI(UGCMonitor.EVENT_COMMENT, "publish", null);
        String str5 = LotteryManager.LIZ;
        if (LotteryManager.LIZJ) {
            LotteryManager.LIZ(1);
            LotteryManager.LIZJ = false;
        }
        final Comment comment = commentResponse.comment;
        if (comment != null) {
            PublishMobParam publishMobParam = this.k;
            if (publishMobParam == null || (str3 = publishMobParam.LJJJJJ) == null) {
                str3 = "";
            }
            comment.setFirstCmtSendMethod(str3);
            C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ != null) {
                str4 = c1054510dRGLJIIIZ.LIZLLL;
            } else {
                str4 = null;
            }
            comment.setImageChallengeEnterMethod(str4);
        }
        AbstractC1054300dQv abstractC1054300dQv = (AbstractC1054300dQv) this.d;
        if (abstractC1054300dQv != null) {
            abstractC1054300dQv.LJFF(commentResponse);
        }
        CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
        if (commentRootLJIIJJI2 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI2)) != null) {
            IHitRankService.LIZ.getClass();
            C194868115r.LIZ();
            C421970GZs.LIZ.LIZ(2, awemeLIZIZ2);
        }
        if (comment != null) {
            comment.getLabelInfo();
            awemeId = comment.getAwemeId();
        } else {
            awemeId = null;
        }
        EventBusWrapper.post(new C999980c1J(awemeId));
        C1055930dTY.LIZ().LIZIZ(this.c.getContext(), comment);
        if (comment == null) {
            replyId = null;
        } else if (comment.getServiceId() == 1201 && ((replyId2 = comment.getReplyId()) == null || replyId2.length() == 0 || Intrinsics.areEqual("0", comment.getReplyId()))) {
            replyId = String.valueOf(comment.getGroupId());
        } else if (!TextUtils.isEmpty(comment.getReplyToReplyId()) && !Intrinsics.areEqual("0", comment.getReplyToReplyId())) {
            replyId = comment.getReplyToReplyId();
        } else {
            replyId = comment.getReplyId();
        }
        InterfaceC1055610dT2 interfaceC1055610dT2LJI = this.c.LJI();
        if (interfaceC1055610dT2LJI != null) {
            ((C1055180dSL) interfaceC1055610dT2LJI).Zk1(this.c.LJII(), replyId);
        }
        C1055130dSG c1055130dSG = this.c;
        if (c1055130dSG.e != null && (commentInputParam = c1055130dSG.h) != null && commentInputParam.LJIILIIL) {
            C1050390dKc c1050390dKc = (C1050390dKc) this.l.getValue();
            Fragment fragment = this.c.e;
            if (fragment != null) {
                iHashCode = fragment.hashCode();
            } else {
                iHashCode = 0;
            }
            c1050390dKc.Zk1(comment, Integer.valueOf(iHashCode));
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0dRN
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "publish_comment";

            @Override // java.lang.Runnable
            public final void run() {
                String str6;
                try {
                    HashMap map = new HashMap();
                    map.put("comment_info", FastJSONObject.anyToJSONObject(GsonUtil.getGson(), comment));
                    map.put("publish_type", this.b);
                    String strLJII = this.c.LJII();
                    C1054510dRG c1054510dRGLJIIIZ2 = this.c.LJIIIZ();
                    if (c1054510dRGLJIIIZ2 != null) {
                        str6 = c1054510dRGLJIIIZ2.LIZ;
                    } else {
                        str6 = null;
                    }
                    EventBusWrapper.post(new C889680YoV(strLJII, UGCMonitor.EVENT_COMMENT, str6, new JSONObject(map)));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com66.pre.PublishPresenter$postPublishCommentEvent$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        PublishMobParam publishMobParam2 = this.k;
        if (publishMobParam2 != null) {
            publishMobParam2.LJJZ.put("btm_page_id", BtmSDK.INSTANCE.getPageId(PageFinder.via(this.c.e)));
            C1055130dSG c1055130dSG2 = this.c;
            FragmentActivity fragmentActivity = c1055130dSG2.b;
            CommentRoot<?> commentRootLJIIJJI3 = c1055130dSG2.LJIIJJI();
            if (commentRootLJIIJJI3 != null) {
                str2 = commentRootLJIIJJI3.LIZ;
            } else {
                str2 = null;
            }
            Comment comment2 = publishMobParam2.LJI;
            if (comment2 != null) {
                cid = comment2.getCid();
            } else {
                cid = null;
            }
            PasteEditMethod pasteEditMethodLIZ = C1054320dQx.LIZ(fragmentActivity, str2, cid);
            Intrinsics.checkNotNullParameter(pasteEditMethodLIZ, "<set-?>");
            publishMobParam2.LJLJL = pasteEditMethodLIZ;
            publishMobParam2.LJLJLJ = LJIILJJIL(publishMobParam2.LJI);
            C1054250dQq.LIZ(this.c.LJIIJJI(), comment, publishMobParam2.LJI, publishMobParam2);
        }
        this.k = null;
        CommentRoot<?> commentRootLJIIJJI4 = this.c.LJIIJJI();
        if (commentRootLJIIJJI4 != null && (str = commentRootLJIIJJI4.LIZ) != null) {
            Lazy lazy = VideoReplyHelper.LIZ;
            VideoReplyHelper.LIZIZ.remove(str);
        }
        C1054260dQr c1054260dQr = this.h;
        if (c1054260dQr != null) {
            c1054260dQr.LJFF = Boolean.TRUE;
            c1054260dQr.LIZ();
            C1054260dQr c1054260dQr2 = this.h;
            if (c1054260dQr2 != null) {
                c1054260dQr2.LJIIJ = false;
            }
            this.h = null;
            CommentPublishPresenter commentPublishPresenter = this.f;
            if (commentPublishPresenter != null) {
                commentPublishPresenter.a = null;
            }
        }
        CommentRoot<?> commentRootLJIIJJI5 = this.c.LJIIJJI();
        if (commentRootLJIIJJI5 != null && (userLIZIZ = commentRootLJIIJJI5.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        TextUtils.equals(uid, AccountProxyService.userService().getCurUserId());
        int i = C471110ISs.LIZ;
        if (commentResponse.isPartSee && (commentRootLJIIJJI = this.c.LJIIJJI()) != null && C1052020dNF.LJIILJJIL(commentRootLJIIJJI)) {
            PrivateUrlModel privateUrlModel = new PrivateUrlModel();
            privateUrlModel.LJJLIIIJLLLLLLLZ(commentResponse.urlModel);
            C2255111D8g c2255111D8g = C2255111D8g.LIZIZ;
            CommentRoot<?> commentRootLJIIJJI6 = this.c.LJIIJJI();
            if (commentRootLJIIJJI6 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI6);
            } else {
                awemeLIZIZ = null;
            }
            c2255111D8g.LJIIIZ(awemeLIZIZ, privateUrlModel);
        }
        RiskModel.Companion companion = RiskModel.Companion;
        FragmentActivity fragmentActivity2 = this.c.b;
        Intrinsics.checkNotNull(fragmentActivity2);
        companion.getClass();
        RiskModel.Companion.LIZ(fragmentActivity2).Zk1();
        C1054330dQy c1054330dQy = C1047380dFl.LIZ(this.c.b).b;
        String strLJII = this.c.LJII();
        Comment replyComment = getReplyComment();
        if (replyComment != null) {
            cid2 = replyComment.getCid();
        }
        c1054330dQy.LIZIZ(strLJII, cid2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0348  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1049900dJp LJIILIIL(com.ss.android.ugc.aweme.comment.model.ClickPublishParams r14) {
        /*
            Method dump skipped, instructions count: 1192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.PublishPresenter.LJIILIIL(com.ss.android.ugc.aweme.comment.model.ClickPublishParams):X.0dJp");
    }

    @Override // X.InterfaceC1049770dJc
    public final void By0(Exception e, Map<String, Comment> map) {
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC1054340dQz interfaceC1054340dQz = this.c.i;
        if (interfaceC1054340dQz != null) {
            interfaceC1054340dQz.LJIILLIIL(map);
        }
    }

    @Override // X.InterfaceC1049770dJc
    public final void LLJJLIIIJLLLLLLLZ(int i, String fakeId) {
        AbstractC1054300dQv abstractC1054300dQv;
        Intrinsics.checkNotNullParameter(fakeId, "fakeId");
        E e = this.d;
        if (e != 0 && (abstractC1054300dQv = (AbstractC1054300dQv) e) != null) {
            abstractC1054300dQv.LJIIIIZZ(i, fakeId);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishPresenter(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.g = true;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(managerContext, 266));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(managerContext, 267));
        LJIIIIZZ(InterfaceC1054380dR3.class, this);
        managerContext.E = this;
    }

    @Override // X.InterfaceC1049770dJc
    public final void qu0(MultiReplyCommentResp multiReplyCommentResp, CommentPublishParameters commentPublishParameters) {
        List<MultiReplyComment> comments = multiReplyCommentResp.getComments();
        if (comments != null) {
            for (MultiReplyComment multiReplyComment : comments) {
                CommentRoot<?> commentRoot = null;
                if (multiReplyComment != null && multiReplyComment.LIZ() != null) {
                    Comment commentLIZ = multiReplyComment.LIZ();
                    if (commentPublishParameters != null) {
                        commentRoot = commentPublishParameters.w;
                    }
                    new C1045480dCh(commentLIZ, commentRoot, 4).LIZIZ();
                }
            }
        }
    }

    @Override // X.InterfaceC1049770dJc
    public final void lf1(CommentResponse commentResponse, CommentPublishParameters commentPublishParameters) {
        Comment comment;
        AbstractC1054300dQv abstractC1054300dQv;
        Comment comment2;
        CommentRoot<?> commentRoot;
        CommentRoot<?> commentRoot2;
        CommentEffectEgg commentEffectEgg = null;
        String cid = null;
        if (commentResponse != null && (comment2 = commentResponse.comment) != null) {
            if (commentPublishParameters != null) {
                commentRoot = commentPublishParameters.w;
            } else {
                commentRoot = null;
            }
            C1045260dCL.LIZ(new C1045480dCh(comment2, commentRoot, 4));
            if (commentPublishParameters != null) {
                commentRoot2 = commentPublishParameters.w;
            } else {
                commentRoot2 = null;
            }
            LJIIIZ(commentResponse, commentRoot2, null);
        }
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        if (this.d != 0 && commentResponse != null && (comment = commentResponse.comment) != null && commentRootLJIIJJI != null && TextUtils.equals(commentRootLJIIJJI.LIZ, comment.getAwemeId())) {
            if (commentResponse.LJJLJLI() != null) {
                AbstractC1054300dQv abstractC1054300dQv2 = (AbstractC1054300dQv) this.d;
                if (abstractC1054300dQv2 != null) {
                    abstractC1054300dQv2.LJII(commentResponse.LJJLJLI());
                    return;
                }
                return;
            }
            if (commentResponse.LJJLIIJ() == null || (abstractC1054300dQv = (AbstractC1054300dQv) this.d) == null) {
                return;
            }
            CommentEffectEgg commentEffectEggLJJLIIJ = commentResponse.LJJLIIJ();
            if (commentEffectEggLJJLIIJ != null) {
                Comment comment3 = commentResponse.comment;
                if (comment3 != null) {
                    cid = comment3.getCid();
                }
                commentEffectEggLJJLIIJ.setCid(cid);
                commentEffectEgg = commentEffectEggLJJLIIJ;
            }
            abstractC1054300dQv.LJI(commentEffectEgg);
            return;
        }
        C1052230dNa.LIZJ("data is null, or aid is not equals");
    }

    @Override // X.InterfaceC1049770dJc
    public final void XZ(Comment comment, Exception exc) {
        int iLIZ;
        String message;
        Object rawResponse;
        CommentResponse commentResponse;
        ApiServerException apiServerException;
        int errorCode;
        C1047170dFQ c1047170dFQ;
        ApiException apiException;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(appContextManager.getApplicationContext(), exc), UGCMonitor.EVENT_COMMENT, "publish", null);
        String str = LotteryManager.LIZ;
        String str2 = "";
        if (LotteryManager.LIZJ) {
            LotteryManager.LIZ(0);
            LotteryManager.LIZJ = false;
            if (exc instanceof ApiServerException) {
                ((ApiServerException) exc).setErrorMsg("");
            }
        }
        if (isViewValid() && (exc instanceof TwiceVerifyApiServerException)) {
            CommentDependService.Companion.getClass();
            CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
            FragmentActivity fragmentActivity = this.c.b;
            String decisionConfig = ((TwiceVerifyApiServerException) exc).getDecisionConfig();
            if (decisionConfig != null) {
                str2 = decisionConfig;
            }
            commentDependServiceCreateCommentDependServicebyMonsterPlugin.openDoubleCheck(fragmentActivity, str2).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24(this, comment, 25), 6), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 165), 6));
        }
        if (CommentFeatureSettingsForPublishTips.LIZ()) {
            if ((exc instanceof ApiServerException) && (apiException = (ApiException) exc) != null) {
                errorCode = apiException.getErrorCode();
            } else {
                errorCode = -1;
            }
            if (comment != null) {
                Map<String, C1047170dFQ> map = C1047160dFP.LIZJ;
                String fakeId = comment.getFakeId();
                HashMap map2 = (HashMap) map;
                C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
                if (c1047170dFQ2 != null) {
                    c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 0, null, 0, null, 0, errorCode, 63);
                } else {
                    c1047170dFQ = new C1047170dFQ(0, (Comment) null, 0, (AbstractC1049810dJg) null, 0, errorCode, 63);
                }
                map2.put(fakeId, c1047170dFQ);
            }
        }
        AbstractC1054300dQv abstractC1054300dQv = (AbstractC1054300dQv) this.d;
        if (abstractC1054300dQv != null) {
            abstractC1054300dQv.LIZLLL(exc, this.c.j, comment);
        }
        if (CommentFeatureSettingsForPublishTips.LIZ()) {
            if ((exc instanceof ApiServerException) && (apiServerException = (ApiServerException) exc) != null) {
                rawResponse = apiServerException.getRawResponse();
            } else {
                rawResponse = null;
            }
            if ((rawResponse instanceof CommentResponse) && (commentResponse = (CommentResponse) rawResponse) != null) {
                LJIIIZ(commentResponse, this.c.LJIIJJI(), comment);
            }
        }
        C1054260dQr c1054260dQr = this.h;
        if (c1054260dQr != null) {
            c1054260dQr.LJFF = Boolean.FALSE;
        }
        if (exc instanceof ApiException) {
            iLIZ = ((ApiException) exc).getErrorCode();
        } else if (exc instanceof CommentPublishSliException) {
            iLIZ = (int) ((CommentPublishSliException) exc).getErrorCode();
        } else {
            iLIZ = C2178201A6l.LIZ(appContextManager.getApplicationContext(), exc);
        }
        C1054260dQr c1054260dQr2 = this.h;
        if (c1054260dQr2 != null) {
            c1054260dQr2.LJI = Integer.valueOf(iLIZ);
        }
        if (exc instanceof ApiServerException) {
            message = ((ApiServerException) exc).getErrorMsg();
        } else if (exc instanceof CommentPublishSliException) {
            message = ((CommentPublishSliException) exc).getErrorMsg();
        } else if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        C1054260dQr c1054260dQr3 = this.h;
        if (c1054260dQr3 != null) {
            c1054260dQr3.LJII = message;
            c1054260dQr3.LIZ();
        }
        C1054260dQr c1054260dQr4 = this.h;
        if (c1054260dQr4 != null) {
            c1054260dQr4.LJIIJ = false;
        }
        this.h = null;
        CommentPublishPresenter commentPublishPresenter = this.f;
        if (commentPublishPresenter != null) {
            commentPublishPresenter.a = null;
        }
    }

    public final void LJIIIZ(CommentResponse commentResponse, CommentRoot<?> commentRoot, Comment comment) {
        Integer numLJLI;
        ToolTipInfoStruct toolTipInfoStructLJLIIL;
        ToolTipInfoStruct toolTipInfoStructLJLIIL2;
        ToolTipInfoStruct toolTipInfoStructLJLIIL3;
        ToolTipInfoStruct toolTipInfoStructLJLIIL4;
        Integer numLJLI2;
        Integer numLJJLL;
        Integer numLJLI3;
        String str;
        Comment comment2;
        int iIntValue;
        int iIntValue2;
        boolean z;
        String str2;
        Comment comment3 = comment;
        String strLJJZZIII = null;
        if (commentResponse != null) {
            numLJLI = commentResponse.LJLI();
        } else {
            numLJLI = null;
        }
        if (numLJLI != null && ((numLJLI3 = commentResponse.LJLI()) == null || numLJLI3.intValue() != 0)) {
            C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ != null) {
                str = c1054510dRGLJIIIZ.LIZ;
            } else {
                str = null;
            }
            if (comment3 == null) {
                comment2 = commentResponse.comment;
            } else {
                comment2 = comment3;
            }
            Integer numLJLI4 = commentResponse.LJLI();
            if (numLJLI4 != null) {
                iIntValue = numLJLI4.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            Integer numLJJLL2 = commentResponse.LJJLL();
            if (numLJJLL2 != null) {
                iIntValue2 = numLJJLL2.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            if (commentResponse.status_code == 0) {
                z = true;
            } else {
                z = false;
            }
            EventMapBuilder eventMapBuilderLIZ = C1032360crX.LIZ(str, commentRoot, comment2, numValueOf, numValueOf2);
            if (z) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            eventMapBuilderLIZ.appendParam("com_status", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_health_toast_publish", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.comment.util.CommentPublishTipsMober", "com.ss.android.ugc.aweme.comment.util.CommentPublishTipsMober", "mobPublishResult", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "0");
        }
        if (comment3 == null) {
            if (commentResponse != null) {
                comment3 = commentResponse.comment;
            } else {
                comment3 = null;
            }
        }
        if (commentResponse != null && CommentFeatureSettingsForPublishTips.LIZ() && commentResponse.LJLIIL() != null && (toolTipInfoStructLJLIIL = commentResponse.LJLIIL()) != null && toolTipInfoStructLJLIIL.LIZIZ() != null && (toolTipInfoStructLJLIIL2 = commentResponse.LJLIIL()) != null && toolTipInfoStructLJLIIL2.LIZ() != null && (toolTipInfoStructLJLIIL3 = commentResponse.LJLIIL()) != null && toolTipInfoStructLJLIIL3.LIZJ() != null) {
            if (commentResponse != null) {
                toolTipInfoStructLJLIIL4 = commentResponse.LJLIIL();
                numLJLI2 = commentResponse.LJLI();
                numLJJLL = commentResponse.LJJLL();
                strLJJZZIII = commentResponse.LJJZZIII();
            } else {
                toolTipInfoStructLJLIIL4 = null;
                numLJLI2 = null;
                numLJJLL = null;
            }
            C1045260dCL.LIZ(new C1045510dCk(commentRoot, new CommentPublishTipsItem(comment3, toolTipInfoStructLJLIIL4, commentRoot, numLJLI2, numLJJLL, strLJJZZIII)));
        }
    }

    @Override // X.InterfaceC1054380dR3
    public final void X9(String commentStr, String str, String str2, String str3) throws Resources.NotFoundException {
        String str4;
        String str5;
        String str6;
        String cid;
        String str7;
        String aid;
        User userLIZIZ;
        User userLIZIZ2;
        Intrinsics.checkNotNullParameter(commentStr, "commentStr");
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        if (commentRootLJIIJJI != null && (userLIZIZ2 = commentRootLJIIJJI.LIZIZ()) != null) {
            userLIZIZ2.getUid();
        }
        CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
        if (commentRootLJIIJJI2 != null && (userLIZIZ = commentRootLJIIJJI2.LIZIZ()) != null) {
            userLIZIZ.getSecUid();
        }
        String eventType = this.c.getEventType();
        String str8 = "";
        if (eventType == null) {
            eventType = "";
        }
        C1049900dJp c1049900dJp = new C1049900dJp();
        c1049900dJp.LIZ = this.c.LJII();
        c1049900dJp.LJIJJLI = this.c.LJIIJJI();
        c1049900dJp.LJFF(commentStr);
        c1049900dJp.LIZIZ(C16EP.LIZ(eventType));
        c1049900dJp.LIZJ(C1006140cBF.LJI());
        C1049900dJp c1049900dJp2 = c1049900dJp;
        c1049900dJp2.LJIIJ = true;
        c1049900dJp2.getClass();
        c1049900dJp2.getClass();
        c1049900dJp2.LIZLLL(str2);
        c1049900dJp2.LJ(str3);
        C1049900dJp c1049900dJp3 = c1049900dJp2;
        C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
        if (c1054510dRGLJIIIZ != null) {
            str4 = c1054510dRGLJIIIZ.LIZ;
        } else {
            str4 = null;
        }
        c1049900dJp3.getClass();
        if (str4 != null) {
            str8 = str4;
        }
        c1049900dJp3.LJIILL = str8;
        C1054510dRG c1054510dRGLJIIIZ2 = this.c.LJIIIZ();
        if (c1054510dRGLJIIIZ2 != null) {
            str5 = c1054510dRGLJIIIZ2.LIZIZ;
        } else {
            str5 = null;
        }
        c1049900dJp3.LJIL = str5;
        c1049900dJp3.LJIILIIL = getReplyComment();
        CommentPublishPresenter commentPublishPresenter = this.f;
        if (commentPublishPresenter != null) {
            commentPublishPresenter.e = 1;
            commentPublishPresenter.LJJJJLL(c1049900dJp3.LJI());
        }
        PublishMobParam publishMobParam = new PublishMobParam();
        publishMobParam.LIZLLL = true;
        publishMobParam.LJIJI = commentStr;
        publishMobParam.LJJJLL = Intrinsics.areEqual(this.c.f2863t, Boolean.TRUE) ? 1 : 0;
        C1055130dSG c1055130dSG = this.c;
        publishMobParam.LJIIJ = c1055130dSG;
        if (str != null) {
            publishMobParam.LJJJJJ = str;
        }
        FragmentActivity fragmentActivity = c1055130dSG.b;
        CommentRoot<?> commentRootLJIIJJI3 = c1055130dSG.LJIIJJI();
        if (commentRootLJIIJJI3 != null) {
            str6 = commentRootLJIIJJI3.LIZ;
        } else {
            str6 = null;
        }
        Comment replyComment = getReplyComment();
        if (replyComment != null) {
            cid = replyComment.getCid();
        } else {
            cid = null;
        }
        PasteEditMethod pasteEditMethodLIZ = C1054320dQx.LIZ(fragmentActivity, str6, cid);
        Intrinsics.checkNotNullParameter(pasteEditMethodLIZ, "<set-?>");
        publishMobParam.LJLJL = pasteEditMethodLIZ;
        publishMobParam.LJLJLJ = LJIILJJIL(getReplyComment());
        E e = this.d;
        if (e != 0) {
            ((AbstractC1054300dQv) e).LIZIZ(publishMobParam);
            CommentRoot<?> commentRoot = publishMobParam.LJFF;
            if (commentRoot == null || (aid = commentRoot.LIZ) == null) {
                Aweme awemeLIZIZ = publishMobParam.LIZIZ();
                if (awemeLIZIZ != null) {
                    aid = awemeLIZIZ.getAid();
                } else {
                    aid = null;
                }
            }
            HashMap map = new HashMap();
            map.put("enter_from", str);
            C2304211F1c.LIZ("MOB_POST_COMMENT", aid, map);
            PostCommentMobUtil.LJ(this.c.LJIIJJI(), null, publishMobParam);
        }
        this.k = publishMobParam;
        CommentRoot<?> commentRootLJIIJJI4 = this.c.LJIIJJI();
        if (commentRootLJIIJJI4 != null && (str7 = commentRootLJIIJJI4.LIZ) != null) {
            Lazy lazy = VideoReplyHelper.LIZ;
            VideoReplyHelper.LIZIZ.put(str7, publishMobParam);
        }
    }
}
