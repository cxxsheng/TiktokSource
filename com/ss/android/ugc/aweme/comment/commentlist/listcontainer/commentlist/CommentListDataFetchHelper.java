package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist;

import X.AbstractC1023460cdB;
import X.AnonymousClass0178;
import X.C012T;
import X.C0G0D;
import X.C0W2B;
import X.C0W2I;
import X.C0XH9;
import X.C1037980d0b;
import X.C1041120d5f;
import X.C1041130d5g;
import X.C1042140d7J;
import X.C1042830d8Q;
import X.C1043210d92;
import X.C1043220d93;
import X.C1043240d95;
import X.C1043250d96;
import X.C1043270d98;
import X.C1043750d9u;
import X.C1043790d9y;
import X.C1043910dAA;
import X.C1043940dAD;
import X.C1044770dBY;
import X.C1044910dBm;
import X.C1045620dCv;
import X.C1045850dDI;
import X.C1045990dDW;
import X.C1046000dDX;
import X.C1046010dDY;
import X.C1046040dDb;
import X.C1046100dDh;
import X.C1046610dEW;
import X.C1047100dFJ;
import X.C1047110dFK;
import X.C1047690dGG;
import X.C1048150dH0;
import X.C1050390dKc;
import X.C1052010dNE;
import X.C1052020dNF;
import X.C1052960dOl;
import X.C1053000dOp;
import X.C1056400dUJ;
import X.C1063240dfL;
import X.C1064340dh7;
import X.C1289380jY5;
import X.C1318760kJT;
import X.C19353610gt;
import X.C21327918Ru;
import X.C2178201A6l;
import X.C2263631Dc6;
import X.C244600qH;
import X.C408470FtC;
import X.C508410Jq0;
import X.C533500KpN;
import X.C782110UfO;
import X.C782150UfS;
import X.InterfaceC1033230csw;
import X.InterfaceC1043230d94;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044810dBc;
import X.InterfaceC1044830dBe;
import X.InterfaceC1046060dDd;
import X.InterfaceC1046370dE8;
import X.InterfaceC1046380dE9;
import X.InterfaceC1046440dEF;
import X.InterfaceC1046730dEi;
import X.InterfaceC1047420dFp;
import X.InterfaceC1049520dJD;
import X.InterfaceC1512505pI;
import X.InterfaceC20123613hn;
import Y.AObjectS162S0100000_24;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.inputbarheader.guidecomment.RiskItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.experiment.CommentFixImageComponentLeakSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentInsertCidLandingFixSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentFunctionNotice;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentSurprise;
import com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.SurveyViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.NetRecoverOptAB;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class CommentListDataFetchHelper implements C0XH9<Comment>, InterfaceC1512505pI, InterfaceC1047420dFp {
    public final CommentListReplyDataFetchHelper A;
    public CommentFetchPresenter B;
    public final C1046040dDb C;
    public final C1045620dCv D;
    public final FragmentActivity a;
    public final Fragment b;
    public final LifecycleOwner c;
    public final C1043750d9u d;
    public final Lazy e;
    public CommentRoot<?> f;
    public VideoCommentPageParam g;
    public final Lazy h;
    public VideoCommentPageParam i;
    public InterfaceC1046060dDd j;
    public Integer k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final C1050390dKc f8971m;
    public boolean n;
    public int o;
    public String p;
    public boolean q;
    public InterfaceC1046730dEi r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Exception f8972t;
    public boolean u;
    public boolean v;
    public boolean w;
    public InterfaceC1043230d94 x;
    public final WeakHandler y;
    public boolean z;

    @Override // X.InterfaceC1047420dFp
    public final void HM() {
        this.j = null;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Comment> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC1047420dFp
    public final CommentFetchPresenter ka1() {
        return LJIIIZ();
    }

    public final String LJIIIIZZ() {
        VideoCommentPageParam videoCommentPageParamLJIIL = LJIIL();
        if (videoCommentPageParamLJIIL != null) {
            return videoCommentPageParamLJIIL.getGroupId();
        }
        return null;
    }

    public final VideoCommentPageParam LJIIL() {
        VideoCommentPageParam videoCommentPageParam = this.g;
        if (videoCommentPageParam == null) {
            return this.d.b.getValue();
        }
        return videoCommentPageParam;
    }

    public final InterfaceC1044830dBe LJIILJJIL() {
        C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.a;
        }
        c1041130d5g.getClass();
        return C1041130d5g.LIZ(lifecycleOwner);
    }

    public final InterfaceC1044810dBc LJIILL() {
        C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.a;
        }
        c1041120d5f.getClass();
        return C1041120d5f.LIZ(lifecycleOwner);
    }

    public final boolean LJIIZILJ() {
        CommentRoot<?> commentRoot = this.f;
        if (commentRoot == null || !commentRoot.LJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIJ() {
        VideoCommentPageParam videoCommentPageParamLJIIL = LJIIL();
        if (videoCommentPageParamLJIIL == null || !videoCommentPageParamLJIIL.isCommentClose()) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJLI() {
        CommentControlUtil commentControlUtil = CommentControlUtil.LIZ;
        VideoCommentPageParam videoCommentPageParamLJIIL = LJIIL();
        CommentRoot<?> commentRoot = this.f;
        commentControlUtil.getClass();
        return CommentControlUtil.LJII(videoCommentPageParamLJIIL, commentRoot);
    }

    public final boolean LIZLLL() {
        Integer num;
        Integer num2 = this.d.Z;
        if ((num2 != null && num2.intValue() == 2) || ((num = this.d.Z) != null && num.intValue() == 1)) {
            return true;
        }
        return false;
    }

    public final int LJ() {
        Aweme awemeLJI;
        CommentRoot<?> commentRoot = this.f;
        if ((commentRoot == null || (awemeLJI = C1052020dNF.LIZIZ(commentRoot)) == null) && (awemeLJI = AwemeService.LJIJI().LJI(LJIIIIZZ())) == null) {
            return 0;
        }
        return awemeLJI.commentAggregation;
    }

    public final InterfaceC1043310d9C LJIILIIL() {
        if (C1044770dBY.LIZ) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1043210d92.getClass();
            return C1043210d92.LIZIZ(lifecycleOwner);
        }
        CommentViewDelegate commentViewDelegate = this.d.F;
        if (commentViewDelegate != null) {
            return commentViewDelegate.d;
        }
        return null;
    }

    public final void LIZIZ() {
        if (this.q && this.o == 0 && !((CommentOrientationViewModel) this.e.getValue()).dl1() && LJIIZILJ()) {
            C0W2B c0w2b = C0W2B.LIZIZ;
            if (!c0w2b.LIZIZ().booleanValue()) {
                c0w2b.getClass();
            }
        }
    }

    public final Long LJIIJ() {
        Aweme awemeLJI;
        CommentRoot<?> commentRoot = this.f;
        if (((commentRoot == null || (awemeLJI = C1052020dNF.LIZIZ(commentRoot)) == null) && (awemeLJI = AwemeService.LJIJI().LJI(LJIIIIZZ())) == null) || AwemeRawAdExtensions.LIZIZ(awemeLJI) == null || CommonAdDataBaseUtils.LJJJJL(awemeLJI)) {
            return null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJI);
        Intrinsics.checkNotNull(awemeRawAdLIZIZ);
        return awemeRawAdLIZIZ.getCreativeId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIL() {
        Boolean boolValueOf;
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) LJIIIZ().getModel();
        if (abstractC1023460cdB != null) {
            boolValueOf = Boolean.valueOf(abstractC1023460cdB.isHasMore());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            loadMore();
            LJJIIJ();
            return false;
        }
        boolean z = C1044770dBY.LIZ;
        C1044770dBY.LJIILIIL(LJIILL(), this.d.F, CollectionsKt__CollectionsKt.emptyList());
        return true;
    }

    public final void LJJII() {
        LJIIIZ().unBindModel();
        LJIIIZ().unBindView();
        LJIIIZ().c = null;
        LJIIIZ().d = null;
        LJIIIZ().e = null;
        this.B = null;
        this.d.C = null;
        CommentListReplyDataFetchHelper commentListReplyDataFetchHelper = this.A;
        if (commentListReplyDataFetchHelper != null) {
            commentListReplyDataFetchHelper.LIZ().unBindView();
            commentListReplyDataFetchHelper.LIZ().unBindModel();
            commentListReplyDataFetchHelper.LJII = null;
        }
    }

    public final void LJJIIJ() {
        CommentListStatus commentListStatus;
        if (!LJIJJLI()) {
            commentListStatus = CommentListStatus.FORBID_COMMENT;
        } else {
            if (LJIJ()) {
                commentListStatus = CommentListStatus.CLOSE_COMMENT;
            }
            boolean z = C1044770dBY.LIZ;
            C1044770dBY.LJIIL(LJIILL(), this.d.F, this.z);
        }
        if (commentListStatus != null) {
            this.d.d.setValue(new C1043270d98(commentListStatus));
        }
        boolean z2 = C1044770dBY.LIZ;
        C1044770dBY.LJIIL(LJIILL(), this.d.F, this.z);
    }

    public final List<ICommentItem> im() {
        if (C1044770dBY.LIZ) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1043210d92.getClass();
            InterfaceC1043310d9C interfaceC1043310d9CLIZ = C1043210d92.LIZ(lifecycleOwner);
            if (interfaceC1043310d9CLIZ != null) {
                return interfaceC1043310d9CLIZ.im();
            }
            return null;
        }
        CommentViewDelegate commentViewDelegate = this.d.F;
        if (commentViewDelegate != null) {
            return commentViewDelegate.LIZJ();
        }
        return null;
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        List<Integer> list = C1043220d93.LIZ;
        Integer num = this.d.Z;
        if (num == null || num.intValue() != 2) {
            boolean z = C1044770dBY.LIZ;
            InterfaceC1044810dBc interfaceC1044810dBcLJIILL = LJIILL();
            CommentViewDelegate commentViewDelegate = this.d.F;
            if (C1044770dBY.LIZ) {
                if (interfaceC1044810dBcLJIILL != null) {
                    interfaceC1044810dBcLJIILL.showLoadMoreLoading();
                }
            } else if (commentViewDelegate != null) {
                commentViewDelegate.showLoadMoreLoading();
            }
        }
        C1289380jY5.LJIIJJI(0, 4, UGCMonitor.EVENT_COMMENT, "info");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ() {
        long jLJJ;
        boolean zLJLZ;
        CommentItemList commentItemList;
        if (LJIIZILJ()) {
            return false;
        }
        CommentFetchModel commentFetchModel = (CommentFetchModel) LJIIIZ().mModel;
        if (commentFetchModel != null) {
            jLJJ = commentFetchModel.LJJ();
        } else {
            jLJJ = 0;
        }
        if (C0G0D.LJII(Long.valueOf(jLJJ)) <= 0) {
            return false;
        }
        T t2 = LJIIIZ().mModel;
        if (t2 != 0 && (commentItemList = (CommentItemList) t2.mData) != null) {
            zLJLZ = commentItemList.LJLZ();
        } else {
            zLJLZ = false;
        }
        if (!C0G0D.LIZLLL(Boolean.valueOf(zLJLZ))) {
            return false;
        }
        return true;
    }

    public final long LJI() {
        long jLJJ;
        Aweme awemeLIZIZ;
        ICommentItem iCommentItem;
        CommentFetchModel commentFetchModel = (CommentFetchModel) LJIIIZ().mModel;
        if (commentFetchModel != null) {
            jLJJ = commentFetchModel.LJJ();
        } else {
            jLJJ = 0;
        }
        long jLJII = C0G0D.LJII(Long.valueOf(jLJJ));
        if (this.d.f2841J) {
            List<ICommentItem> listIm = im();
            if (!CollectionUtils.isEmpty(listIm) && C408470FtC.LIZ(C1052020dNF.LIZIZ(this.f)) == null) {
                if (listIm != null) {
                    iCommentItem = listIm.get(0);
                } else {
                    iCommentItem = null;
                }
                if (!(iCommentItem instanceof CommentStruct)) {
                    jLJII++;
                }
            }
            CommentRoot<?> commentRoot = this.f;
            if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && C1047110dFK.LIZ(awemeLIZIZ) && jLJII > 0) {
                return jLJII + 1;
            }
            return jLJII;
        }
        return jLJII;
    }

    public final void LJJIFFI() {
        String eventType;
        if (AnonymousClass0178.LIZ()) {
            VideoCommentPageParam videoCommentPageParamLJIIL = LJIIL();
            if (videoCommentPageParamLJIIL != null) {
                eventType = videoCommentPageParamLJIIL.getEventType();
            } else {
                eventType = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(eventType, "offline_mode", false, 2, null)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("video_play_order", OfflineReportEvent.LJJLIIIJJI);
                eventMapBuilderNewBuilder.appendParam("comment_load_num", OfflineReportEvent.LJJLIIIJJIZ);
                eventMapBuilderNewBuilder.appendParam("is_connect_net", OfflineReportEvent.LJJLIIIJL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_click_comment_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCommentDetail", "()V", "0");
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        List<Integer> list = C1043220d93.LIZ;
        Integer num = this.d.Z;
        if (num == null || num.intValue() != 2) {
            boolean z = C1044770dBY.LIZ;
            C1044770dBY.LJIILL(LJIILL(), this.d.F);
        }
        InterfaceC1049520dJD interfaceC1049520dJD = this.d.G;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.pd(1);
        }
        if (AwemeRawAdExtensions.LJIILIIL(C1052020dNF.LIZIZ(this.f))) {
            C1318760kJT c1318760kJT = this.d.D;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(0, "mannor_comment_ad_view_state");
            }
        } else {
            C1318760kJT c1318760kJT2 = this.d.D;
            if (c1318760kJT2 != null) {
                c1318760kJT2.bl1(0, "comment_ad_view_state");
            }
        }
        C1289380jY5.LJIIJJI(0, 1, UGCMonitor.EVENT_COMMENT, "info");
    }

    public final CommentFetchPresenter LJIIIZ() {
        long jLIZ;
        InterfaceC1033230csw dataRequest;
        String insertCids;
        int labelType;
        String labelText;
        String insertCids2;
        int commentLimitCount;
        NotLoginParam notLoginParam;
        final CommentFetchPresenter commentFetchPresenter = this.B;
        if (commentFetchPresenter == null) {
            commentFetchPresenter = new CommentFetchPresenter();
            final CommentFetchModel commentFetchModel = new CommentFetchModel();
            CommentRoot<?> commentRoot = this.f;
            if (commentRoot != null) {
                jLIZ = CommentRoot.LIZ(commentRoot);
            } else {
                jLIZ = 0;
            }
            commentFetchModel.g = jLIZ;
            commentFetchModel.i = this.f;
            VideoCommentPageParam videoCommentPageParamLJIIL = LJIIL();
            String labelText2 = null;
            if (videoCommentPageParamLJIIL != null) {
                dataRequest = videoCommentPageParamLJIIL.getDataRequest();
            } else {
                dataRequest = null;
            }
            commentFetchModel.z = dataRequest;
            if (C1052960dOl.LIZJ(LJIIL(), this.b)) {
                VideoCommentPageParam videoCommentPageParamLJIIL2 = LJIIL();
                if (videoCommentPageParamLJIIL2 != null && (notLoginParam = videoCommentPageParamLJIIL2.getNotLoginParam()) != null) {
                    commentLimitCount = notLoginParam.getCommentLimitCount();
                } else {
                    commentLimitCount = 0;
                }
                commentFetchModel.k = commentLimitCount;
            }
            InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL = LJIILIIL();
            if (interfaceC1043310d9CLJIILIIL != null) {
                VideoCommentPageParam videoCommentPageParamLJIIL3 = LJIIL();
                if (videoCommentPageParamLJIIL3 != null) {
                    insertCids2 = videoCommentPageParamLJIIL3.getInsertCids();
                } else {
                    insertCids2 = null;
                }
                interfaceC1043310d9CLJIILIIL.yq(insertCids2);
            }
            InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL2 = LJIILIIL();
            int labelType2 = -1;
            if (interfaceC1043310d9CLJIILIIL2 != null) {
                VideoCommentPageParam videoCommentPageParamLJIIL4 = LJIIL();
                if (videoCommentPageParamLJIIL4 != null) {
                    labelType = videoCommentPageParamLJIIL4.getLabelType();
                } else {
                    labelType = -1;
                }
                VideoCommentPageParam videoCommentPageParamLJIIL5 = LJIIL();
                if (videoCommentPageParamLJIIL5 != null) {
                    labelText = videoCommentPageParamLJIIL5.getLabelText();
                } else {
                    labelText = null;
                }
                interfaceC1043310d9CLJIILIIL2.u40(labelType, labelText);
            }
            InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL3 = LJIILIIL();
            if (interfaceC1043310d9CLJIILIIL3 != null) {
                VideoCommentPageParam videoCommentPageParamLJIIL6 = LJIIL();
                if (videoCommentPageParamLJIIL6 != null) {
                    insertCids = videoCommentPageParamLJIIL6.getInsertCids();
                } else {
                    insertCids = null;
                }
                interfaceC1043310d9CLJIILIIL3.yq(insertCids);
            }
            InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL4 = LJIILIIL();
            if (interfaceC1043310d9CLJIILIIL4 != null) {
                VideoCommentPageParam videoCommentPageParamLJIIL7 = LJIIL();
                if (videoCommentPageParamLJIIL7 != null) {
                    labelType2 = videoCommentPageParamLJIIL7.getLabelType();
                }
                VideoCommentPageParam videoCommentPageParamLJIIL8 = LJIIL();
                if (videoCommentPageParamLJIIL8 != null) {
                    labelText2 = videoCommentPageParamLJIIL8.getLabelText();
                }
                interfaceC1043310d9CLJIILIIL4.u40(labelType2, labelText2);
            }
            commentFetchModel.f = LJIILIIL();
            commentFetchPresenter.LJJ(this);
            commentFetchPresenter.c = this.C;
            commentFetchPresenter.d = this.D;
            commentFetchPresenter.e = new InterfaceC1046370dE8() { // from class: X.0dDM
                @Override // X.InterfaceC1046370dE8
                public final void LIZ() {
                }

                @Override // X.InterfaceC1046370dE8
                public final void LIZIZ(final CommentRoot<?> commentRoot2, long j) {
                    final Ref.LongRef longRef = new Ref.LongRef();
                    longRef.element = j;
                    CommentFetchModel commentFetchModel2 = commentFetchModel;
                    if (commentFetchModel2.r && !commentFetchModel2.s) {
                        return;
                    }
                    this.y.post(new Runnable() { // from class: X.0dDP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
                            C1048150dH0.LJFF(commentRoot2, Long.valueOf(longRef.element));
                        }
                    });
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1046370dE8
                public final void LIZJ(CommentRoot commentRoot2, long j, String str, boolean z) {
                    Object obj;
                    long jLongValue;
                    AbstractC1045160dCB abstractC1045160dCBS50;
                    int iLJIILJJIL;
                    InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL5;
                    CommentListVMData commentListVMDataFx;
                    int iLJIIIZ;
                    Boolean boolValueOf;
                    CommentListVMData commentListVMDataFx2;
                    CommentListVMData commentListVMDataFx3;
                    CommentListVMData commentListVMDataFx4;
                    AbstractC1045160dCB abstractC1045160dCB;
                    CommentListVMData commentListVMDataFx5;
                    boolean z2;
                    Integer num;
                    Integer num2;
                    Boolean boolValueOf2;
                    CommentListVMData commentListVMDataFx6;
                    Long l;
                    Map<String, Object> extra;
                    boolean z3 = true;
                    if (C012S.LIZ == 1) {
                        VideoCommentPageParam videoCommentPageParamLJIIL9 = this.LJIIL();
                        Boolean boolValueOf3 = null;
                        if (videoCommentPageParamLJIIL9 != null && (extra = videoCommentPageParamLJIIL9.getExtra()) != null) {
                            obj = extra.get("commentDisplayCountsInFeed");
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof Long) && (l = (Long) obj) != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        if (z) {
                            CommentListDataFetchHelper commentListDataFetchHelper = this;
                            if (commentListDataFetchHelper.w && jLongValue >= 0) {
                                InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL6 = commentListDataFetchHelper.LJIILIIL();
                                if (interfaceC1043310d9CLJIILIIL6 != null && (commentListVMDataFx6 = interfaceC1043310d9CLJIILIIL6.Fx()) != null) {
                                    boolValueOf2 = Boolean.valueOf(commentListVMDataFx6.LIZLLL);
                                } else {
                                    boolValueOf2 = null;
                                }
                                C1047080dFH.LIZIZ(new C1047070dFG("show_comment_count", commentRoot2, str, jLongValue, j, boolValueOf2));
                                this.w = false;
                            }
                        }
                        InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL7 = this.LJIILIIL();
                        if (interfaceC1043310d9CLJIILIIL7 != null && (abstractC1045160dCBS50 = interfaceC1043310d9CLJIILIIL7.s50()) != null && (iLJIILJJIL = abstractC1045160dCBS50.LJIILJJIL()) <= 40 && (interfaceC1043310d9CLJIILIIL5 = this.LJIILIIL()) != null && (commentListVMDataFx = interfaceC1043310d9CLJIILIIL5.Fx()) != null && commentListVMDataFx.LIZJ) {
                            InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL8 = this.LJIILIIL();
                            if (interfaceC1043310d9CLJIILIIL8 != null && (commentListVMDataFx5 = interfaceC1043310d9CLJIILIIL8.Fx()) != null) {
                                if (!((AbstractC1023460cdB) commentFetchPresenter.getModel()).isHasMore() && (((num = this.d.Z) == null || num.intValue() != 0) && ((num2 = this.d.Z) == null || num2.intValue() != 2))) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                commentListVMDataFx5.LIZIZ = z2;
                            }
                            InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL9 = this.LJIILIIL();
                            if (interfaceC1043310d9CLJIILIIL9 != null && interfaceC1043310d9CLJIILIIL9.JY()) {
                                InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL10 = this.LJIILIIL();
                                if (interfaceC1043310d9CLJIILIIL10 != null && (commentListVMDataFx4 = interfaceC1043310d9CLJIILIIL10.Fx()) != null && (abstractC1045160dCB = commentListVMDataFx4.LJJIIJ) != null) {
                                    iLJIIIZ = abstractC1045160dCB.LJIIIZ();
                                } else {
                                    iLJIIIZ = -1;
                                }
                                long j2 = iLJIIIZ;
                                InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL11 = this.LJIILIIL();
                                if (interfaceC1043310d9CLJIILIIL11 != null && (commentListVMDataFx3 = interfaceC1043310d9CLJIILIIL11.Fx()) != null) {
                                    boolValueOf = Boolean.valueOf(commentListVMDataFx3.LIZLLL);
                                } else {
                                    boolValueOf = null;
                                }
                                Integer numValueOf = Integer.valueOf(iLJIILJJIL);
                                if (this.d.Z == null) {
                                    z3 = false;
                                }
                                Boolean boolValueOf4 = Boolean.valueOf(z3);
                                VideoCommentPageParam videoCommentPageParamLJIIL10 = this.LJIIL();
                                if (videoCommentPageParamLJIIL10 != null) {
                                    boolValueOf3 = Boolean.valueOf(videoCommentPageParamLJIIL10.isSlidesDetail());
                                }
                                C1047080dFH.LIZIZ(new C1047070dFG("total_comment_count", commentRoot2, str, j, j2, boolValueOf, numValueOf, boolValueOf4, boolValueOf3));
                                InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL12 = this.LJIILIIL();
                                if (interfaceC1043310d9CLJIILIIL12 != null && (commentListVMDataFx2 = interfaceC1043310d9CLJIILIIL12.Fx()) != null) {
                                    commentListVMDataFx2.LIZJ = false;
                                }
                            }
                        }
                    }
                }
            };
            commentFetchPresenter.bindModel(commentFetchModel);
            this.d.C = commentFetchPresenter;
            this.B = commentFetchPresenter;
        }
        return commentFetchPresenter;
    }

    public final void LJJIIZI() {
        CommentListStatus commentListStatus;
        String str;
        if (!LJIJJLI()) {
            commentListStatus = CommentListStatus.FORBID_COMMENT;
        } else if (LJIJ()) {
            commentListStatus = CommentListStatus.CLOSE_COMMENT;
        } else {
            commentListStatus = CommentListStatus.EMPTY;
        }
        C1043270d98 c1043270d98 = new C1043270d98(commentListStatus);
        if (this.o == 1) {
            String string = this.p;
            if (string == null) {
                string = this.a.getString(R.string.__res_0x7f111672);
            }
            c1043270d98.LIZIZ = string;
            c1043270d98.LIZJ = false;
        } else if (LJIIZILJ()) {
            C0W2B c0w2b = C0W2B.LIZIZ;
            if (c0w2b.LIZIZ().booleanValue()) {
                c1043270d98.LIZIZ = C1045990dDW.LIZIZ.LIZ().LJ;
                c1043270d98.LIZJ = false;
            } else {
                c0w2b.getClass();
                c1043270d98.LIZIZ = C244600qH.LIZ;
                c1043270d98.LIZJ = false;
            }
        } else if (LIZ()) {
            c1043270d98.LIZIZ = C1045990dDW.LIZIZ.LIZ().LJFF;
            c1043270d98.LIZJ = false;
        } else {
            CommentFetchModel commentFetchModel = (CommentFetchModel) LJIIIZ().mModel;
            String str2 = null;
            if (commentFetchModel != null) {
                str = commentFetchModel.h;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                CommentFetchModel commentFetchModel2 = (CommentFetchModel) LJIIIZ().mModel;
                if (commentFetchModel2 != null) {
                    str2 = commentFetchModel2.h;
                }
                c1043270d98.LIZIZ = str2;
                c1043270d98.LIZJ = false;
            } else {
                c1043270d98.LIZIZ = C244600qH.LIZ;
                c1043270d98.LIZJ = false;
                c1043270d98.LIZLLL = this.f;
            }
        }
        this.d.d.setValue(c1043270d98);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e1  */
    @Override // X.InterfaceC1512505pI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadMore() {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper.loadMore():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cf  */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showLoadEmpty() {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper.showLoadEmpty():void");
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        SurveyViewModel surveyViewModelFS;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL = LJIILIIL();
        if (interfaceC1043310d9CLJIILIIL != null && (surveyViewModelFS = interfaceC1043310d9CLJIILIIL.fS()) != null) {
            surveyViewModelFS.onCommentDialogEvent(this.f, event);
        }
    }

    public final void LJJIIJZLJL(C1044910dBm c1044910dBm) {
        String str = this.d.f2843X;
        if (str != null) {
            if (C1043790d9y.LIZIZ(LJIIL(), this.f)) {
                C1043790d9y.LIZ(c1044910dBm, str, ((CommentColorViewModel) this.h.getValue()).Yk1(), new ALambdaS855S0100000_24(this, 284));
                return;
            }
        }
        c1044910dBm.LIZIZ = this.a.getString(R.string.__res_0x7f11226e);
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/comment/list/?", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v2/comment/list/?", false, 2, (Object) null)) {
                EventBusWrapper.cancelEventDelivery(event);
                LJJIII("retry");
                LJJIIJ();
            }
        }
    }

    @Subscribe
    public final void onEvent(C0W2I c0w2i) {
        LJJIJ(0, "", false);
        LJJIIZI();
        List<ICommentItem> listIm = im();
        if (listIm != null && listIm.isEmpty()) {
            this.d.d.setValue(new C1043270d98(CommentListStatus.EMPTY));
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        InterfaceC1046060dDd interfaceC1046060dDd = this.j;
        if (interfaceC1046060dDd != null) {
            interfaceC1046060dDd.onFail(exc);
        }
        boolean z = C1044770dBY.LIZ;
        InterfaceC1044810dBc interfaceC1044810dBcLJIILL = LJIILL();
        CommentViewDelegate commentViewDelegate = this.d.F;
        if (C1044770dBY.LIZ) {
            if (interfaceC1044810dBcLJIILL != null) {
                interfaceC1044810dBcLJIILL.showLoadMoreError(exc);
            }
        } else if (commentViewDelegate != null) {
            commentViewDelegate.showLoadMoreError(exc);
        }
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(this.a, exc), UGCMonitor.EVENT_COMMENT, "info", null);
        List<Integer> list = C1043220d93.LIZ;
        C1043220d93.LIZ(this.x, LJIILIIL(), 1);
    }

    public final void LJJ(String str) {
        Integer numValueOf;
        int iIntValue;
        List<ICommentItem> adapterData;
        CommentZeroPanelInfo commentZeroPanelInfo = this.d.V;
        InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL = LJIILIIL();
        String enterFrom = null;
        if (interfaceC1043310d9CLJIILIIL != null && (adapterData = interfaceC1043310d9CLJIILIIL.getAdapterData()) != null) {
            numValueOf = Integer.valueOf(C1043910dAA.LIZJ(adapterData));
        } else {
            numValueOf = null;
        }
        Integer num = this.d.W;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        CommentRoot<?> commentRoot = this.f;
        VideoCommentPageParam videoCommentPageParamLJIIL = LJIIL();
        if (videoCommentPageParamLJIIL != null) {
            enterFrom = videoCommentPageParamLJIIL.getEnterFrom();
        }
        C1043240d95.LIZ(new C1043250d96(str, "link", commentZeroPanelInfo, numValueOf, iIntValue, commentRoot, enterFrom, this.d.f2843X));
    }

    @Subscribe
    public final void onEvent(C1046100dDh changedEvent) {
        Intrinsics.checkNotNullParameter(changedEvent, "changedEvent");
        if (C012T.LIZ == 0 && TextUtils.equals(changedEvent.LIZ, LJIIIIZZ())) {
            if (C1044770dBY.LIZ) {
                InterfaceC1044830dBe interfaceC1044830dBeLJIILJJIL = LJIILJJIL();
                if (interfaceC1044830dBeLJIILJJIL != null) {
                    interfaceC1044830dBeLJIILJJIL.mi(0, false);
                    return;
                }
                return;
            }
            CommentViewDelegate commentViewDelegate = this.d.F;
            if (commentViewDelegate == null) {
                return;
            }
            commentViewDelegate.mi(0, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showLoadError(java.lang.Exception r7) {
        /*
            r6 = this;
            X.0dEW r3 = new X.0dEW
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r6.f
            r5 = 0
            if (r0 == 0) goto L96
            java.lang.String r1 = r0.LIZ
        L9:
            java.lang.String r0 = "CommentListDataFetchHelper showLoadError "
            r3.<init>(r0, r1)
            java.lang.String r2 = "commentlog_panel_show_list"
            X.0dh2 r1 = X.C1064340dh7.LIZIZ
            com.ss.android.ugc.aweme.log.ReportType r0 = com.ss.android.ugc.aweme.log.ReportType.NORMAL
            r1.LIZIZ(r2, r3, r0)
            r6.f8972t = r7
            androidx.fragment.app.FragmentActivity r0 = r6.a
            int r2 = X.C2178201A6l.LIZ(r0, r7)
            java.lang.String r1 = "comment"
            java.lang.String r0 = "info"
            X.C1289380jY5.LIZIZ(r2, r1, r0, r5)
            java.lang.String r0 = "comment_list"
            X.C19353610gt.LIZIZ(r0)
            r2 = 1
            r6.s = r2
            boolean r0 = X.C1044770dBY.LIZ
            X.0dBc r1 = r6.LJIILL()
            X.0d9u r0 = r6.d
            com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate r0 = r0.F
            X.C1044770dBY.LJIILJJIL(r1, r0, r7)
            X.0d9u r0 = r6.d
            X.0dJD r1 = r0.G
            if (r1 == 0) goto L45
            r0 = 2
            r1.pd(r0)
        L45:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            r3 = 0
            if (r0 == 0) goto L75
            X.0d9C r0 = r6.LJIILIIL()
            if (r0 == 0) goto L73
            java.util.List r0 = r0.getAdapterData()
        L55:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L75
            X.0dH0 r0 = X.C1048150dH0.LIZ
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r6.f
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            X.C1048150dH0.LJFF(r1, r0)
        L66:
            java.util.List<java.lang.Integer> r0 = X.C1043220d93.LIZ
            X.0d94 r2 = r6.x
            X.0d9C r1 = r6.LJIILIIL()
            r0 = 3
            X.C1043220d93.LIZ(r2, r1, r0)
            return
        L73:
            r0 = r5
            goto L55
        L75:
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "comment_abnormal_monitor"
            int r0 = r1.getIntValue(r0, r2)
            if (r0 != r2) goto L66
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.comment.util.CommentPreloadApiException
            if (r0 != 0) goto L66
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r6.f
            r0 = 6
            long r1 = X.C1048150dH0.LIZ(r1, r5, r3, r0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L66
            java.lang.String r0 = "comment_list_network_error"
            X.C1048140dGz.LIZ(r0, r5)
            goto L66
        L96:
            r1 = r5
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper.showLoadError(java.lang.Exception):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084 A[PHI: r8
      0x0084: PHI (r8v4 int) = (r8v3 int), (r8v6 int) binds: [B:17:0x0037, B:36:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper.LIZJ(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper.LJJIII(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0dDg] */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.0dDf] */
    @Override // X.InterfaceC1047420dFp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pa1(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r18) {
        /*
            Method dump skipped, instructions count: 1361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper.pa1(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Comment> list, boolean z) {
        int size;
        List<Comment> listYk1;
        InterfaceC1043310d9C interfaceC1043310d9C;
        InterfaceC1046060dDd interfaceC1046060dDd = this.j;
        if (interfaceC1046060dDd != null) {
            CommentFetchModel commentFetchModel = (CommentFetchModel) LJIIIZ().getModel();
            if (commentFetchModel != null && (interfaceC1043310d9C = commentFetchModel.f) != null) {
                listYk1 = interfaceC1043310d9C.yk1();
            } else {
                listYk1 = null;
            }
            interfaceC1046060dDd.onSuccess(listYk1);
        }
        C1289380jY5.LJI(UGCMonitor.EVENT_COMMENT, "info", null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListDataFetchHelper => onLoadMoreResult(), listSize = ");
        if (list != null) {
            size = list.size();
        } else {
            size = -1;
        }
        sb.append(size);
        sb.append(", hasMore = ");
        sb.append(z);
        C1053000dOp.LJII(StringBuilderCache.release(sb));
        if (list != null) {
            Iterator<Comment> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getCommentType() == 223) {
                    if (i >= 0 && list != null) {
                        list.remove(i);
                    }
                } else {
                    i++;
                }
            }
        }
        boolean z2 = C1044770dBY.LIZ;
        InterfaceC1044810dBc interfaceC1044810dBcLJIILL = LJIILL();
        CommentViewDelegate commentViewDelegate = this.d.F;
        if (C1044770dBY.LIZ) {
            if (interfaceC1044810dBcLJIILL != null) {
                interfaceC1044810dBcLJIILL.onLoadMoreResult(list, z);
            }
        } else if (commentViewDelegate != null) {
            commentViewDelegate.onLoadMoreResult(list, z);
        }
        List<Integer> list2 = C1043220d93.LIZ;
        C1043220d93.LIZ(this.x, LJIILIIL(), 1);
        if (C1043790d9y.LIZJ(this.d, this.f, LJIIL())) {
            C1043270d98 c1043270d98 = new C1043270d98(CommentListStatus.PUBLISH_GUIDE);
            c1043270d98.LIZLLL = this.f;
            this.d.d.setValue(c1043270d98);
            C1044770dBY.LJI(LJIILL(), this.d.F);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0G80] */
    @Override // X.C0XH9
    public final void onRefreshResult(final List<Comment> list, final boolean z) {
        String str;
        Object data;
        Integer numValueOf;
        boolean z2;
        int size;
        int size2;
        Integer numValueOf2;
        String insertCids;
        CommentSurprise commentSurprise;
        String str2;
        boolean zShowReplyWithInsertCid;
        boolean zIsForceOpenReply;
        boolean z3;
        CommentItemList commentItemList;
        CommentRoot<?> commentRoot = this.f;
        CommentEffectEgg commentEffectEgg = null;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        C1046610dEW c1046610dEW = new C1046610dEW("CommentListDataFetchHelper onRefreshResult ", str);
        ?? model = LJIIIZ().getModel();
        if (model != 0) {
            data = model.getData();
        } else {
            data = null;
        }
        if (data == null) {
            C1053000dOp.LJI("CommentListFragment: onRefreshResult() return because of data is null");
            c1046610dEW.LIZ.put("modelDataNull", "true");
            C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.ERROR);
        } else {
            Map<String, String> map = c1046610dEW.LIZ;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            map.put("loadSize", String.valueOf(numValueOf));
            Map<String, String> map2 = c1046610dEW.LIZ;
            CommentRoot<?> commentRoot2 = this.f;
            if (commentRoot2 != null && !C1042140d7J.LIZ(commentRoot2)) {
                z2 = true;
            } else {
                z2 = false;
            }
            map2.put("canCommentShow", String.valueOf(!z2));
            C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.NORMAL);
        }
        LJJIFFI();
        this.n = true;
        this.s = false;
        this.f8972t = null;
        C1289380jY5.LJI(UGCMonitor.EVENT_COMMENT, "info", null);
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("comment_list");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        interfaceC20123613hnLIZJ.LJII(size);
        ?? model2 = LJIIIZ().getModel();
        if (model2 != 0 && model2.getData() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentListDataFetchHelper: onRefreshResult(): aid = ");
            sb.append(LJIIIIZZ());
            sb.append(" load size = ");
            if (list != null) {
                size2 = list.size();
            } else {
                size2 = 0;
            }
            sb.append(size2);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            InterfaceC1046730dEi interfaceC1046730dEi = this.r;
            if (interfaceC1046730dEi != null && interfaceC1046730dEi.KJ()) {
                this.y.post(new Runnable() { // from class: X.0dDZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.onRefreshResult(list, z);
                    }
                });
                return;
            }
            InterfaceC1049520dJD interfaceC1049520dJD = this.d.G;
            if (interfaceC1049520dJD != null) {
                interfaceC1049520dJD.pd(0);
            }
            ?? model3 = LJIIIZ().getModel();
            if (model3 != 0 && (commentItemList = (CommentItemList) model3.getData()) != null) {
                numValueOf2 = Integer.valueOf(commentItemList.LJLL());
            } else {
                numValueOf2 = null;
            }
            int iLJI = C0G0D.LJI(numValueOf2);
            InterfaceC1049520dJD interfaceC1049520dJD2 = this.d.G;
            if (interfaceC1049520dJD2 != null) {
                interfaceC1049520dJD2.Ea(iLJI);
            }
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.a);
            if (c1045850dDILIZIZ != null) {
                if (iLJI == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c1045850dDILIZIZ.l = z3;
            }
            VideoCommentPageParam videoCommentPageParamLJIIL = LJIIL();
            if (videoCommentPageParamLJIIL != null) {
                insertCids = videoCommentPageParamLJIIL.getInsertCids();
            } else {
                insertCids = null;
            }
            VideoCommentPageParam videoCommentPageParamLJIIL2 = LJIIL();
            if (videoCommentPageParamLJIIL2 != null) {
                CommentFetchModel commentFetchModel = (CommentFetchModel) LJIIIZ().mModel;
                if (commentFetchModel == null || (str2 = commentFetchModel.d) == null) {
                    str2 = "";
                }
                VideoCommentPageParam videoCommentPageParamLJIIL3 = LJIIL();
                if (videoCommentPageParamLJIIL3 != null) {
                    zShowReplyWithInsertCid = videoCommentPageParamLJIIL3.showReplyWithInsertCid();
                } else {
                    zShowReplyWithInsertCid = false;
                }
                VideoCommentPageParam videoCommentPageParamLJIIL4 = LJIIL();
                if (videoCommentPageParamLJIIL4 != null) {
                    zIsForceOpenReply = videoCommentPageParamLJIIL4.isForceOpenReply();
                } else {
                    zIsForceOpenReply = false;
                }
                videoCommentPageParamLJIIL2.setInsertCids(str2, zShowReplyWithInsertCid, zIsForceOpenReply);
            }
            CommentRoot<?> commentRoot3 = this.f;
            if (commentRoot3 != null && !C1042140d7J.LIZ(commentRoot3)) {
                C1053000dOp.LJI("CommentListFragment: onRefreshResult() => showLoadEmpty() because canCommentShow == false");
                showLoadEmpty();
                C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
                C1048150dH0.LJFF(this.f, 0L);
            } else {
                boolean z4 = C1044770dBY.LIZ;
                C1044770dBY.LJIIIIZZ(LJIILL(), this.d.F, list, z);
                if (((Number) CommentInsertCidLandingFixSettings.LIZ.getValue()).intValue() != 1) {
                    insertCids = null;
                }
                LIZJ(insertCids);
                MutableLiveData<Boolean> mutableLiveData = this.d.y;
                Boolean bool = Boolean.TRUE;
                mutableLiveData.setValue(bool);
                CommentRoot<?> commentRoot4 = this.f;
                if (commentRoot4 != null && C1052020dNF.LJIILJJIL(commentRoot4) && !this.a.isFinishing() && !((CommentOrientationViewModel) this.e.getValue()).dl1() && !C1047100dFJ.LIZ(this.f)) {
                    C1046010dDY c1046010dDYLIZ = C1046000dDX.LIZ(this.a);
                    CommentFetchModel commentFetchModel2 = (CommentFetchModel) LJIIIZ().getModel();
                    if (commentFetchModel2 != null) {
                        commentSurprise = commentFetchModel2.f9004m;
                    } else {
                        commentSurprise = null;
                    }
                    CommentFetchModel commentFetchModel3 = (CommentFetchModel) LJIIIZ().getModel();
                    if (commentFetchModel3 != null) {
                        commentEffectEgg = commentFetchModel3.n;
                    }
                    if (commentSurprise != null) {
                        commentSurprise.setTriggerType(0);
                        c1046010dDYLIZ.a.setValue(commentSurprise);
                    } else if (commentEffectEgg != null) {
                        commentEffectEgg.setTriggerType(0);
                        MutableLiveData<CommentEffectEgg> mutableLiveData2 = c1046010dDYLIZ.b;
                        commentEffectEgg.setFromSender(Boolean.FALSE);
                        commentEffectEgg.setFromReceiver(bool);
                        mutableLiveData2.setValue(commentEffectEgg);
                    }
                }
            }
            InterfaceC1046730dEi interfaceC1046730dEi2 = this.r;
            if (interfaceC1046730dEi2 != null) {
                interfaceC1046730dEi2.onRefreshResult(list, z);
            }
            List<Integer> list2 = C1043220d93.LIZ;
            C1043220d93.LIZ(this.x, LJIILIIL(), 1);
            if (C1043790d9y.LIZJ(this.d, this.f, LJIIL())) {
                C1043270d98 c1043270d98 = new C1043270d98(CommentListStatus.PUBLISH_GUIDE);
                c1043270d98.LIZLLL = this.f;
                this.d.d.setValue(c1043270d98);
                boolean z5 = C1044770dBY.LIZ;
                C1044770dBY.LJIIL(LJIILL(), this.d.F, false);
            } else {
                this.z = true;
                boolean z6 = C1044770dBY.LIZ;
                C1044770dBY.LJIIL(LJIILL(), this.d.F, true);
            }
            if (C21327918Ru.LIZIZ && (this.a instanceof IMainActivity)) {
                C1053000dOp.LJI("checkClearLiveCache");
                Task.callInBackground(new Callable() { // from class: X.0dcK
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C21327918Ru.LIZ(new File(C21327918Ru.LJ()));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
                        String str3 = File.separator;
                        sb2.append(str3);
                        sb2.append("live_photo");
                        sb2.append(str3);
                        C21327918Ru.LIZ(new File(StringBuilderCache.release(sb2)));
                        C21327918Ru.LIZ(new File(C21327918Ru.LIZLLL()));
                        return Unit.INSTANCE;
                    }
                });
                C21327918Ru.LIZIZ = false;
                return;
            }
            return;
        }
        this.z = true;
        boolean z7 = C1044770dBY.LIZ;
        C1044770dBY.LJIIL(LJIILL(), this.d.F, true);
    }

    @Override // X.InterfaceC1047420dFp
    public final void cj0(Integer num, Integer num2, C1052010dNE response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.k = num;
        this.l = num2;
        this.j = response;
        loadMore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0dDb] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0dCv] */
    public CommentListDataFetchHelper(FragmentActivity activity, Fragment fragment, final C1047690dGG cmtContext) {
        FragmentActivity fragmentActivity;
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.a = activity;
        this.b = fragment;
        if (fragment != 0) {
            fragmentActivity = fragment;
        } else {
            fragmentActivity = activity;
        }
        this.c = fragmentActivity;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.d = c1043750d9uLIZIZ;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 283));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 281));
        C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(activity);
        this.f8971m = c1050390dKcLIZ;
        this.q = true;
        C782150UfS.b.getClass();
        C782150UfS c782150UfSLIZ = C782110UfO.LIZ(activity);
        this.v = true;
        this.w = true;
        WeakHandler weakHandler = new WeakHandler(null);
        QmiHandler.setName2(weakHandler, "CommentListDataFetchHelper_<init>_weakHandler");
        this.y = weakHandler;
        this.z = true;
        this.A = new CommentListReplyDataFetchHelper(activity, fragment);
        c1043750d9uLIZIZ.a.observe(fragmentActivity, new C508410Jq0(new ALambdaS908S0100000_24(this, 168)));
        c1043750d9uLIZIZ.b.observe(fragmentActivity, new C508410Jq0(new ALambdaS908S0100000_24(this, 169)));
        Fragment fragment2 = this.b;
        if (fragment2 != null) {
            C1056400dUJ.LIZLLL(InterfaceC1047420dFp.class, this, fragment2);
        }
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 31);
        c1050390dKcLIZ.getClass();
        c1050390dKcLIZ.i.observe(activity, aObjectS162S0100000_24);
        c1043750d9uLIZIZ.c.observe(fragmentActivity, new AObjectS162S0100000_24(this, 28));
        if (c782150UfSLIZ != null) {
            c782150UfSLIZ.a.observe(activity, new AObjectS162S0100000_24(this, 29));
        }
        EventBusWrapper.register(this);
        fragmentActivity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0KuF
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventBusWrapper.unregister(this.a);
                this.a.c.getLifecycle().removeObserver(this);
            }
        });
        if (WeakNetUISwitchABNew.LIZ()) {
            if (((Boolean) CommentFixImageComponentLeakSettings.LIZ.getValue()).booleanValue()) {
                C533500KpN.LIZIZ.observe(fragmentActivity, new Observer<Pair<? extends Integer, ? extends Integer>>(this) { // from class: X.0dDV
                    public final WeakReference<CommentListDataFetchHelper> a;

                    {
                        Intrinsics.checkNotNullParameter(this, "fetchHelper");
                        this.a = new WeakReference<>(this);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Pair state = (Pair) obj;
                        Intrinsics.checkNotNullParameter(state, "state");
                        CommentListDataFetchHelper commentListDataFetchHelper = this.a.get();
                        if (commentListDataFetchHelper == null) {
                            C533500KpN.LIZIZ.removeObserver(this);
                            return;
                        }
                        if (!commentListDataFetchHelper.s || ((Number) state.getSecond()).intValue() <= 4) {
                            return;
                        }
                        if (NetRecoverOptAB.LIZ()) {
                            commentListDataFetchHelper.LJJIII("retry");
                            commentListDataFetchHelper.LJJIIJ();
                            NetRecoverOptAB.LIZIZ(true);
                            return;
                        }
                        NetRecoverOptAB.LIZIZ(false);
                    }
                });
            } else {
                C533500KpN.LIZIZ.observe(fragmentActivity, new AObjectS162S0100000_24(this, 30));
            }
        }
        c1043750d9uLIZIZ.o.observe(fragmentActivity, new AObjectS162S0100000_24(this, 32));
        this.C = new InterfaceC1046440dEF() { // from class: X.0dDb
            @Override // X.InterfaceC1046440dEF
            public final void o0(int i, String str, boolean z) {
                this.a.LJJIJ(i, str, z);
            }
        };
        this.D = new InterfaceC1046380dE9() { // from class: X.0dCv
            @Override // X.InterfaceC1046380dE9
            public final void LIZ() {
                SurveyViewModel surveyViewModelFS;
                SurveyInfo surveyInfoLIZIZ;
                long jLongValue;
                InterfaceC1043310d9C interfaceC1043310d9CLJIILIIL = this.LJIILIIL();
                String eventType = null;
                if (interfaceC1043310d9CLJIILIIL != null && (surveyViewModelFS = interfaceC1043310d9CLJIILIIL.fS()) != null) {
                    CommentRoot<?> commentRoot = this.f;
                    if (surveyViewModelFS.LJ.getValue() != null && surveyViewModelFS.LIZIZ(commentRoot) && (surveyInfoLIZIZ = surveyViewModelFS.LIZJ.LIZIZ()) != null) {
                        Long stayDuration = surveyInfoLIZIZ.getStayDuration();
                        long jLongValue2 = 0;
                        if (stayDuration != null) {
                            jLongValue = stayDuration.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jLongValue > 0) {
                            Long stayDuration2 = surveyInfoLIZIZ.getStayDuration();
                            if (stayDuration2 != null) {
                                jLongValue2 = stayDuration2.longValue();
                            }
                            surveyViewModelFS.LIZJ(commentRoot, jLongValue2);
                            surveyViewModelFS.LJIIIIZZ = true;
                            return;
                        }
                        if (commentRoot == null || !C1052020dNF.LJIILJJIL(commentRoot)) {
                            return;
                        }
                        Fragment fragment3 = surveyViewModelFS.LIZ;
                        Intrinsics.checkNotNull(fragment3);
                        InterfaceC1038860d21 interfaceC1038860d21 = (InterfaceC1038860d21) C1056400dUJ.LIZ(InterfaceC1038860d21.class, fragment3);
                        if (interfaceC1038860d21 == null) {
                            return;
                        }
                        C1047690dGG c1047690dGG = (C1047690dGG) surveyViewModelFS.LJ.getValue();
                        Intrinsics.checkNotNull(c1047690dGG);
                        VideoCommentPageParam value = surveyViewModelFS.LJII.b.getValue();
                        if (value != null) {
                            eventType = value.getEventType();
                        }
                        interfaceC1038860d21.SQ0(new C1046860dEv(c1047690dGG, surveyInfoLIZIZ, eventType, C1052020dNF.LIZIZ(commentRoot)));
                    }
                }
            }

            @Override // X.InterfaceC1046380dE9
            public final void LIZIZ(CommentConfigStruct commentConfigStruct) {
                if (cmtContext == null) {
                    return;
                }
                Fragment fragment3 = this.b;
                Intrinsics.checkNotNull(fragment3);
                InterfaceC1038860d21 interfaceC1038860d21 = (InterfaceC1038860d21) C1056400dUJ.LIZ(InterfaceC1038860d21.class, fragment3);
                if (interfaceC1038860d21 != null) {
                    C1047690dGG c1047690dGG = cmtContext;
                    Intrinsics.checkNotNull(c1047690dGG);
                    RiskItem riskItem = new RiskItem(c1047690dGG);
                    riskItem.LJ = commentConfigStruct;
                    interfaceC1038860d21.SQ0(riskItem);
                }
            }

            @Override // X.InterfaceC1046380dE9
            public final void LIZJ(CommentFunctionNotice commentFunctionNotice) {
                String strLIZ;
                Integer numValueOf;
                Boolean boolValueOf;
                String strLIZ2;
                VideoCommentPageParam value = this.d.b.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentListDataFetchHelper updateFunctionNotice url:");
                Boolean boolValueOf2 = null;
                if (commentFunctionNotice != null) {
                    strLIZ = commentFunctionNotice.LIZ();
                } else {
                    strLIZ = null;
                }
                sb.append(strLIZ);
                sb.append(", type:");
                if (commentFunctionNotice != null) {
                    numValueOf = Integer.valueOf(commentFunctionNotice.LIZIZ());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", isLandScape: ");
                sb.append(cmtContext.f);
                sb.append(", isSlidesDetail: ");
                if (value != null) {
                    boolValueOf = Boolean.valueOf(value.isSlidesDetail());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                if (commentFunctionNotice != null && (strLIZ2 = commentFunctionNotice.LIZ()) != null && strLIZ2.length() != 0 && !cmtContext.f) {
                    if (value != null && value.isSlidesDetail()) {
                        return;
                    }
                    InterfaceC21443918pG interfaceC21443918pG = (InterfaceC21443918pG) ServiceManager.get().getService(InterfaceC21443918pG.class);
                    if (interfaceC21443918pG != null) {
                        boolValueOf2 = Boolean.valueOf(interfaceC21443918pG.LJFF(this.a));
                    }
                    if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                        return;
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(commentFunctionNotice.LIZ()).buildUpon();
                    IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                    if (iBulletServiceCreateIBulletServicebyMonsterPlugin == null) {
                        return;
                    }
                    FragmentActivity fragmentActivity2 = this.a;
                    String string = builderBuildUpon.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    iBulletServiceCreateIBulletServicebyMonsterPlugin.open(fragmentActivity2, string, new Bundle());
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v8, types: [T, java.lang.Object, java.lang.String] */
    public final void LJJIJ(int i, String str, boolean z) {
        boolean z2;
        String str2;
        String str3;
        CharSequence charSequence;
        C1044910dBm c1044910dBm = new C1044910dBm();
        LJJIIJZLJL(c1044910dBm);
        Boolean bool = Boolean.FALSE;
        c1044910dBm.LIZJ = bool;
        c1044910dBm.LIZLLL = bool;
        if (!TextUtils.isEmpty(str)) {
            this.p = str;
        }
        this.o = i;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.o = i;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ?? string = this.a.getString(R.string.__res_0x7f111670);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                callResult.value = string;
            }
            String str4 = (String) callScope.getCallResult().value;
            String str5 = this.p;
            if (str5 != null) {
                str4 = str5;
            }
            c1044910dBm.LIZIZ = str4;
            c1044910dBm.LIZJ = bool;
            c1044910dBm.LIZLLL = bool;
        } else {
            CommentFetchModel commentFetchModel = (CommentFetchModel) LJIIIZ().mModel;
            if (commentFetchModel != null) {
                str2 = commentFetchModel.h;
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                CommentFetchModel commentFetchModel2 = (CommentFetchModel) LJIIIZ().mModel;
                if (commentFetchModel2 != null) {
                    str3 = commentFetchModel2.h;
                } else {
                    str3 = null;
                }
                c1044910dBm.LIZIZ = str3;
                c1044910dBm.LIZJ = bool;
                c1044910dBm.LIZLLL = bool;
            } else if (!z && i == 0 && !((CommentOrientationViewModel) this.e.getValue()).dl1()) {
                if (LJIIZILJ()) {
                    C0W2B c0w2b = C0W2B.LIZIZ;
                    if (c0w2b.LIZIZ().booleanValue()) {
                        c1044910dBm.LIZIZ = C1045990dDW.LIZIZ.LIZ().LJ;
                        c1044910dBm.LIZJ = bool;
                        c1044910dBm.LIZLLL = bool;
                    } else {
                        c0w2b.getClass();
                        LJJIIJZLJL(c1044910dBm);
                        c1044910dBm.LIZJ = bool;
                        c1044910dBm.LIZLLL = bool;
                    }
                } else if (LIZ()) {
                    c1044910dBm.LIZIZ = C1045990dDW.LIZIZ.LIZ().LJFF;
                    c1044910dBm.LIZJ = bool;
                    c1044910dBm.LIZLLL = bool;
                }
            } else if (((CommentOrientationViewModel) this.e.getValue()).dl1()) {
                if (LJIIZILJ()) {
                    C0W2B c0w2b2 = C0W2B.LIZIZ;
                    if (c0w2b2.LIZIZ().booleanValue()) {
                        c1044910dBm.LIZIZ = C1045990dDW.LIZIZ.LIZ().LJ;
                        c1044910dBm.LIZJ = bool;
                        c1044910dBm.LIZLLL = bool;
                    } else {
                        c0w2b2.getClass();
                    }
                } else if (LIZ()) {
                    c1044910dBm.LIZIZ = C1045990dDW.LIZIZ.LIZ().LJFF;
                    c1044910dBm.LIZJ = bool;
                    c1044910dBm.LIZLLL = bool;
                }
            }
        }
        String str6 = this.d.f2843X;
        if (str6 != null && (charSequence = c1044910dBm.LIZIZ) != null && StringsKt__StringsKt.contains$default(charSequence, (CharSequence) str6, false, 2, (Object) null)) {
            LJJ("show");
        }
        this.d.e.setValue(c1044910dBm);
    }
}
