package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C1037980d0b;
import X.C1041120d5f;
import X.C1041440d6B;
import X.C1043750d9u;
import X.C1043800d9z;
import X.C1044620dBJ;
import X.C1044760dBX;
import X.C1044770dBY;
import X.C1047100dFJ;
import X.C1049960dJv;
import X.C1050350dKY;
import X.C1051100dLl;
import X.C1052020dNF;
import X.C1054680dRX;
import X.C1289380jY5;
import X.C2178201A6l;
import X.C408470FtC;
import X.C508540JqD;
import X.C819590Vyk;
import X.InterfaceC1035860cxB;
import X.InterfaceC1039750d3S;
import X.InterfaceC1040120d43;
import X.InterfaceC1044810dBc;
import X.InterfaceC1050380dKb;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.helper.CommentBuryHelper;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentBuryPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListBuryListener;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class CommentListBuryListener implements InterfaceC1039750d3S, InterfaceC1050380dKb {
    public final FragmentActivity a;
    public final Fragment b;
    public final C1043750d9u c;
    public CommentRoot<?> d;
    public VideoCommentPageParam e;
    public final LifecycleOwner f;
    public CommentBuryPresenter g;
    public C1049960dJv h;

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListBuryListener(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.c = c1043750d9uLIZIZ;
        activity = fragment != 0 ? fragment : activity;
        this.f = activity;
        this.h = new C1049960dJv();
        c1043750d9uLIZIZ.a.observe(activity, new C508540JqD(new ALambdaS908S0100000_24(this, 292)));
        c1043750d9uLIZIZ.b.observe(activity, new C508540JqD(new ALambdaS908S0100000_24(this, 293)));
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0d9j
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                CommentListBuryListener commentListBuryListener = this.a;
                CommentBuryPresenter commentBuryPresenter = commentListBuryListener.g;
                if (commentBuryPresenter != null) {
                    commentBuryPresenter.unBindModel();
                    commentBuryPresenter.unBindView();
                }
                commentListBuryListener.g = null;
                EventBusWrapper.unregister(commentListBuryListener);
                this.a.f.getLifecycle().removeObserver(this);
            }
        });
    }

    @Override // X.InterfaceC1050380dKb
    public final void Ra(String str, String str2) throws JSONException {
        CommentRoot<?> commentRootLLLZ;
        String authorUid;
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX;
        String enterFrom = null;
        C1289380jY5.LJI("like", UGCMonitor.EVENT_COMMENT, null);
        if (C1044770dBY.LIZ) {
            C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1041120d5f.getClass();
            InterfaceC1044810dBc interfaceC1044810dBcLIZ = C1041120d5f.LIZ(lifecycleOwner);
            if (interfaceC1044810dBcLIZ != null) {
                interfaceC1044810dBcLIZ.Ra(str, str2);
            }
        } else {
            CommentViewDelegate commentViewDelegate2 = this.c.F;
            if (commentViewDelegate2 != null) {
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ = commentViewDelegate2.LIZIZ();
                if (baseCommentAdapterLIZIZ != null && (commentRootLLLZ = baseCommentAdapterLIZIZ.LLLZ()) != null && C1052020dNF.LJIILJJIL(commentRootLLLZ) && Intrinsics.areEqual(str, "10")) {
                    Aweme awemeLIZ = commentViewDelegate2.LIZ();
                    if (awemeLIZ != null) {
                        authorUid = awemeLIZ.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    if (!TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId())) {
                        C1043750d9u c1043750d9u = commentViewDelegate2.g;
                        if (c1043750d9u != null && (commentViewDelegate = c1043750d9u.F) != null && (c1044760dBX = commentViewDelegate.k) != null) {
                            c1044760dBX.JI(10);
                        }
                        DuxToast.showToast(commentViewDelegate2.a, R.string.__res_0x7f110946, 0);
                        VideoCommentPageParam videoCommentPageParamLIZLLL = commentViewDelegate2.LIZLLL();
                        if (videoCommentPageParamLIZLLL != null) {
                            enterFrom = videoCommentPageParamLIZLLL.getEnterFrom();
                        }
                        C1054680dRX.LIZIZ(enterFrom);
                        commentViewDelegate2.LJIILIIL();
                    }
                    commentViewDelegate2.LJ(false);
                }
                C1044760dBX c1044760dBX2 = commentViewDelegate2.k;
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX2.LJJIIJ();
                if (baseCommentAdapterLJJIIJ != null) {
                    baseCommentAdapterLJJIIJ.c(str);
                }
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = c1044760dBX2.LJJIIJ();
                if (baseCommentAdapterLJJIIJ2 != null) {
                    baseCommentAdapterLJJIIJ2.LLZIL(str);
                }
                EventBusWrapper.post(new C1051100dLl(9, new Object[]{str, str2, commentViewDelegate2.e, commentViewDelegate2.a}));
                C1043800d9z.LIZIZ(str2, str);
                commentViewDelegate2.f9016m.LJI(str);
            }
        }
        if (Intrinsics.areEqual("3", str2)) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (!CommentBuryHelper.LIZ(curUserId) && !Intrinsics.areEqual(str, "10")) {
                DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f110937, 1).show();
                CommentBuryHelper.LIZIZ(curUserId);
            }
        }
    }

    @Override // X.InterfaceC1050380dKb
    public final void tP0(String str, Exception exc) {
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        int i;
        String cid;
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(this.a, exc), "like", UGCMonitor.EVENT_COMMENT, null);
        if (C1044770dBY.LIZ) {
            C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1041120d5f.getClass();
            InterfaceC1044810dBc interfaceC1044810dBcLIZ = C1041120d5f.LIZ(lifecycleOwner);
            if (interfaceC1044810dBcLIZ != null) {
                interfaceC1044810dBcLIZ.qy(exc, str);
                return;
            }
            return;
        }
        CommentViewDelegate commentViewDelegate = this.c.F;
        if (commentViewDelegate == null || (baseCommentAdapterLJJIIJ = (c1044760dBX = commentViewDelegate.k).LJJIIJ()) == null) {
            return;
        }
        List<ICommentItem> list = ((CommentListModuleState) c1044760dBX.a.bl1()).LIZ;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = R.string.__res_0x7f110ea9;
            if (i2 >= size) {
                break;
            }
            ICommentItem iCommentItem = list.get(i2);
            if (iCommentItem instanceof InterfaceC1040120d43) {
                InterfaceC1040120d43 interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem;
                Comment comment = interfaceC1040120d43.getComment();
                if (comment != null) {
                    cid = comment.getCid();
                } else {
                    cid = null;
                }
                if (TextUtils.equals(str, cid)) {
                    Comment comment2 = interfaceC1040120d43.getComment();
                    if (comment2 != null && comment2.getUserBuried()) {
                        i = R.string.__res_0x7f11b4d1;
                    }
                    baseCommentAdapterLJJIIJ.notifyItemChanged(i2);
                }
            }
            i2++;
        }
        C819590Vyk.LJFF(c1044760dBX.f, exc, i);
    }

    @Override // X.InterfaceC1039750d3S
    public final void LJJII(int i, Comment comment) {
        String str;
        String strValueOf;
        String str2;
        String commentTag;
        InterfaceC1035860cxB interfaceC1035860cxBLIZIZ;
        Long l;
        String eventType;
        CommentVHHelper.LIZIZ(this.b);
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            DmtToast.makeNegativeToast(this.a, R.string.network_unavailable).show();
            return;
        }
        String str3 = "";
        if (DiggNotCheckLoginExperiment.LJ() && !AccountProxyService.userService().isLogin()) {
            FragmentActivity fragmentActivity = this.a;
            VideoCommentPageParam value = this.e;
            if ((value != null || (value = this.c.b.getValue()) != null) && (eventType = value.getEventType()) != null) {
                str3 = eventType;
            }
            AccountProxyService.showLogin(fragmentActivity, str3, "like_comment");
            return;
        }
        if (comment == null) {
            return;
        }
        if (comment.getUserBuried()) {
            str = "4";
        } else {
            str = "3";
        }
        if (this.g == null) {
            this.g = new CommentBuryPresenter();
            this.h = new C1049960dJv();
            CommentBuryPresenter commentBuryPresenter = this.g;
            Intrinsics.checkNotNull(commentBuryPresenter);
            commentBuryPresenter.bindModel(this.h);
            CommentBuryPresenter commentBuryPresenter2 = this.g;
            Intrinsics.checkNotNull(commentBuryPresenter2);
            commentBuryPresenter2.LJJ(this);
        }
        String previousPage = null;
        if (C1044620dBJ.LJJIIZI(comment)) {
            LinkData linkDataLIZ = C408470FtC.LIZ(C1052020dNF.LIZIZ(this.d));
            if (linkDataLIZ != null) {
                l = linkDataLIZ.componentId;
            } else {
                l = null;
            }
            strValueOf = String.valueOf(l);
        } else {
            strValueOf = null;
        }
        CommentBuryPresenter commentBuryPresenter3 = this.g;
        if (commentBuryPresenter3 == null) {
            return;
        }
        Intrinsics.checkNotNull(commentBuryPresenter3);
        if (!commentBuryPresenter3.isBindView()) {
            return;
        }
        CommentBuryPresenter commentBuryPresenter4 = this.g;
        Intrinsics.checkNotNull(commentBuryPresenter4);
        C1041440d6B c1041440d6B = new C1041440d6B();
        CommentRoot<?> commentRoot = this.d;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        c1041440d6B.LIZLLL = str2;
        c1041440d6B.LJ = commentRoot;
        c1041440d6B.LIZIZ = comment.getCid();
        c1041440d6B.LIZJ = comment;
        c1041440d6B.LJFF = str;
        VideoCommentPageParam value2 = this.e;
        if ((value2 != null || (value2 = this.c.b.getValue()) != null) && (commentTag = value2.getCommentTag()) != null) {
            str3 = commentTag;
        }
        c1041440d6B.LIZ = str3;
        c1041440d6B.LJII = C1047100dFJ.LJII(this.d) ? 1 : 0;
        c1041440d6B.LJIIIIZZ = C1044620dBJ.LJIIJJI(comment);
        VideoCommentPageParam value3 = this.e;
        if (value3 != null || (value3 = this.c.b.getValue()) != null) {
            previousPage = value3.getPreviousPage();
        }
        c1041440d6B.LJIIIZ = previousPage;
        c1041440d6B.LJIILIIL = C1044620dBJ.LJJIIZI(comment);
        c1041440d6B.LJIILJJIL = strValueOf;
        if (CommentFeatureSettingsForCommentMerge.LIZ() && CommentListMergeManager.LJFF(comment) && (interfaceC1035860cxBLIZIZ = CommentListMergeManager.LIZIZ(comment)) != null && interfaceC1035860cxBLIZIZ.LIZ(comment)) {
            c1041440d6B.LJIIL = ProfileManager.VERSION;
            c1041440d6B.LJIJ = ProfileManager.VERSION;
            Integer numQ2 = interfaceC1035860cxBLIZIZ.q2();
            if (numQ2 != null) {
                c1041440d6B.LJI = numQ2.intValue();
            }
            interfaceC1035860cxBLIZIZ.LJ();
            c1041440d6B.LJIIJJI = "1201";
            Long groupId = comment.getGroupId();
            if (groupId != null) {
                c1041440d6B.LJIIZILJ = String.valueOf(groupId.longValue());
            }
        }
        commentBuryPresenter4.LJJJJL(new C1050350dKY(c1041440d6B));
    }
}
