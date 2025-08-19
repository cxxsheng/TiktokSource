package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.AbstractC1045160dCB;
import X.C0CVR;
import X.C1037980d0b;
import X.C1043750d9u;
import X.C1044770dBY;
import X.C1045090dC4;
import X.C1049940dJt;
import X.C1050390dKc;
import X.C1051100dLl;
import X.C1063240dfL;
import X.C508570JqG;
import X.InterfaceC1043310d9C;
import X.InterfaceC1046740dEj;
import X.InterfaceC1049990dJy;
import X.InterfaceC1051180dLt;
import Y.ACListenerS255S0200000_24;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDeletePresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class CommentListOnDeleteListener implements InterfaceC1046740dEj, InterfaceC1049990dJy {
    public final FragmentActivity a;
    public final Fragment b;
    public final C1043750d9u c;
    public CommentRoot<?> d;
    public VideoCommentPageParam e;
    public final LifecycleOwner f;
    public CommentDeletePresenter g;
    public C1049940dJt h;
    public boolean i;

    @Override // X.InterfaceC1049990dJy
    public /* synthetic */ void FD() {
    }

    @Override // X.InterfaceC1049990dJy
    public /* synthetic */ void J61(Map map) {
    }

    public String LJJIIZI() {
        return "";
    }

    public String LJJIJIIJI() {
        return null;
    }

    @Override // X.InterfaceC1049990dJy
    public /* synthetic */ void RN0() {
    }

    @Override // X.InterfaceC1049990dJy
    public /* synthetic */ void Sl0(Map map, String str, CommentDeleteData commentDeleteData, Boolean bool) {
    }

    public final VideoCommentPageParam LJJIJ() {
        VideoCommentPageParam videoCommentPageParam = this.e;
        if (videoCommentPageParam == null) {
            return this.c.b.getValue();
        }
        return videoCommentPageParam;
    }

    public final void LJJIJIIJIL() {
        C1049940dJt model;
        if (this.g == null) {
            this.g = new CommentDeletePresenter();
            C1049940dJt c1049940dJt = new C1049940dJt();
            this.h = c1049940dJt;
            CommentDeletePresenter commentDeletePresenter = this.g;
            if (commentDeletePresenter != null) {
                commentDeletePresenter.bindModel(c1049940dJt);
            }
            CommentDeletePresenter commentDeletePresenter2 = this.g;
            if (commentDeletePresenter2 != null) {
                commentDeletePresenter2.LJJ(this);
            }
            CommentDeletePresenter commentDeletePresenter3 = this.g;
            if (commentDeletePresenter3 != null && (model = commentDeletePresenter3.getModel()) != null) {
                model.d = LJJIJ();
            }
        }
    }

    @Override // X.InterfaceC1049990dJy
    public final void p90(Exception exc) {
        InterfaceC1051180dLt externalAbility;
        Function0<Unit> function0F;
        DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f11232c, 0).show();
        VideoCommentPageParam videoCommentPageParamLJJIJ = LJJIJ();
        if (videoCommentPageParamLJJIJ != null && (externalAbility = videoCommentPageParamLJJIJ.getExternalAbility()) != null && (function0F = externalAbility.f()) != null) {
            function0F.invoke();
        }
    }

    @Override // X.InterfaceC1046740dEj
    public final void LJJ(Comment comment) {
        CommentRoot<?> commentRoot;
        if (!CommentHelper.LJI(comment) || ((commentRoot = this.d) != null && commentRoot.LJ())) {
            LJJIIZ(comment);
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(this.a);
        builder.setMessage(R.string.__res_0x7f110951);
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.setThemeRes(R.style.Theme_AppCompat_Light_Dialog_Alert);
        builder.setPositiveButton(R.string.__res_0x7f110a91, new ACListenerS255S0200000_24(this, comment, 1));
        builder.create().showDmtDialog();
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIIZ(com.ss.android.ugc.aweme.comment.model.Comment r52) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener.LJJIIZ(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListOnDeleteListener(FragmentActivity activity, Fragment fragment) {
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
        this.h = new C1049940dJt();
        c1043750d9uLIZIZ.a.observe(activity, new C508570JqG(new ALambdaS908S0100000_24(this, 298)));
        c1043750d9uLIZIZ.b.observe(activity, new C508570JqG(new ALambdaS908S0100000_24(this, 299)));
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dGJ
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                CommentListOnDeleteListener commentListOnDeleteListener = this.a;
                CommentDeletePresenter commentDeletePresenter = commentListOnDeleteListener.g;
                if (commentDeletePresenter != null) {
                    commentDeletePresenter.unBindModel();
                    commentDeletePresenter.unBindView();
                }
                commentListOnDeleteListener.g = null;
                this.a.f.getLifecycle().removeObserver(this);
            }
        });
    }

    @Override // X.InterfaceC1049990dJy
    public void GI(String str, CommentGuideInfo commentGuideInfo) {
        String sessionId;
        String groupId;
        int iHashCode;
        InterfaceC1051180dLt externalAbility;
        Function1<C0CVR, Unit> function1LLLLJ;
        AbstractC1045160dCB abstractC1045160dCBS50;
        boolean z = C1044770dBY.LIZ;
        InterfaceC1043310d9C interfaceC1043310d9CLIZLLL = C1044770dBY.LIZLLL(this.f, this.c.F);
        if (interfaceC1043310d9CLIZLLL != null && (abstractC1045160dCBS50 = interfaceC1043310d9CLIZLLL.s50()) != null) {
            sessionId = abstractC1045160dCBS50.getSessionId();
        } else {
            sessionId = null;
        }
        new C1045090dC4(str, null, sessionId, commentGuideInfo, 2).LIZ();
        Object[] objArr = new Object[2];
        VideoCommentPageParam videoCommentPageParamLJJIJ = LJJIJ();
        if (videoCommentPageParamLJJIJ == null || (groupId = videoCommentPageParamLJJIJ.getGroupId()) == null) {
            groupId = "";
        }
        objArr[0] = groupId;
        Intrinsics.checkNotNull(str);
        objArr[1] = str;
        EventBusWrapper.post(new C1051100dLl(4, objArr));
        C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(this.a);
        Fragment fragment = this.b;
        if (fragment != null) {
            iHashCode = fragment.hashCode();
        } else {
            iHashCode = 0;
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        c1050390dKcLIZ.getClass();
        if (str != null && str.length() != 0) {
            c1050390dKcLIZ.n.setValue(new Pair<>(str, numValueOf));
        }
        VideoCommentPageParam videoCommentPageParamLJJIJ2 = LJJIJ();
        if (videoCommentPageParamLJJIJ2 != null && (externalAbility = videoCommentPageParamLJJIJ2.getExternalAbility()) != null && (function1LLLLJ = externalAbility.LLLLJ()) != null) {
            function1LLLLJ.invoke(new C0CVR(str));
        }
    }
}
