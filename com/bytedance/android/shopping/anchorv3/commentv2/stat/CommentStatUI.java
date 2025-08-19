package com.bytedance.android.shopping.anchorv3.commentv2.stat;

import X.C0QT7;
import X.C15PC;
import X.C15PQ;
import X.C20557715Po;
import X.C20557915Pq;
import X.C20558215Pt;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.stat.CommentStatUI;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class CommentStatUI extends BaseCommentUI<C20557915Pq, C20557715Po> {
    public final C20558215Pt j = new C20558215Pt(new C0QT7() { // from class: X.15Ps
        @Override // X.C0QT7
        public final void LIZ(StatTagItem statTagItem, int i) {
            C15Q7 c15q7LJIL;
            boolean z;
            String strLJJJJIZL;
            Map map;
            C15Q7 c15q7LJIL2;
            Map<String, String> map2;
            C15Q7 c15q7LJIL3;
            StatTagItem statTagItem2;
            StatTagItem statTagItem3 = statTagItem;
            if (statTagItem3 != null) {
                CommentStatUI commentStatUI = this.LIZ;
                CommentViewModelV2 commentViewModelV2 = commentStatUI.f;
                if (commentViewModelV2 == null || (c15q7LJIL3 = commentViewModelV2.LJIL()) == null || (statTagItem2 = c15q7LJIL3.LIZ) == null || statTagItem3.getId() != statTagItem2.getId()) {
                    C20558215Pt c20558215Pt = commentStatUI.j;
                    c20558215Pt.c = statTagItem3;
                    c20558215Pt.notifyDataSetChanged();
                }
                CommentViewModelV2 commentViewModelV22 = commentStatUI.f;
                if (commentViewModelV22 != null && (map2 = commentViewModelV22.q) != null && (!map2.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = commentStatUI.e;
                CommentViewModelV2 commentViewModelV23 = commentStatUI.f;
                if (commentViewModelV23 == null || (strLJJJJIZL = commentViewModelV23.LJJJJIZL()) == null) {
                    strLJJJJIZL = "";
                }
                CommentViewModelV2 commentViewModelV24 = commentStatUI.f;
                if (commentViewModelV24 == null || (c15q7LJIL2 = commentViewModelV24.LJIL()) == null || (map = c15q7LJIL2.LJII) == null) {
                    map = new HashMap();
                }
                C20557615Pn.LIZ(statTagItem3, i, context, z, "0", strLJJJJIZL, map);
            }
            BaseCommentLogic baseCommentLogic = this.LIZ.b;
            if (baseCommentLogic != null) {
                if (statTagItem3 == null) {
                    statTagItem3 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                }
                CommentViewModelV2 commentViewModelV2LJI = baseCommentLogic.LJI();
                if (commentViewModelV2LJI != null && (c15q7LJIL = commentViewModelV2LJI.LJIL()) != null && statTagItem3.getId() != c15q7LJIL.LIZ.getId()) {
                    c15q7LJIL.LIZ = statTagItem3;
                    CommentViewModelV2 commentViewModelV2LJI2 = baseCommentLogic.LJI();
                    if (commentViewModelV2LJI2 != null) {
                        commentViewModelV2LJI2.LJJJJL(c15q7LJIL);
                    }
                    CommentViewModelV2 commentViewModelV2LJI3 = baseCommentLogic.LJI();
                    if (commentViewModelV2LJI3 != null) {
                        StatTagItem statTagItem4 = c15q7LJIL.LIZ;
                        StatTagItem statTagItem5 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                        CommentRefreshFrom commentRefreshFrom = CommentRefreshFrom.STAT_CHANGED;
                        CommentRefreshFrom.monitorInteractionStart$default(commentRefreshFrom, statTagItem3, false, 2, null);
                        commentViewModelV2LJI3.LJJIIZI(statTagItem4, statTagItem5, true, commentRefreshFrom, null);
                    }
                }
            }
        }
    });
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 33));

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI
    public final int LJJJJZI() {
        return R.layout.__res_0x7f0d0c8b;
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C20557915Pq(null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.15Ps] */
    public CommentStatUI() {
        new ArrayList();
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        RecyclerView recyclerView;
        Fragment fragment;
        super.onCreate();
        View view = this.d;
        String productId = null;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yzs);
        } else {
            recyclerView = null;
        }
        Context context = this.e;
        if (context != null && recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            recyclerView.setAdapter(this.j);
            C20558215Pt c20558215Pt = this.j;
            CommentViewModelV2 commentViewModelV2 = this.f;
            if (commentViewModelV2 != null) {
                productId = commentViewModelV2.getProductId();
            }
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 34);
            c20558215Pt.getClass();
            c20558215Pt.e = recyclerView;
            c20558215Pt.f = productId;
            c20558215Pt.g = aLambdaS873S0100000_42;
        }
        C15PQ c15pq = this.h;
        if (c15pq != null && (fragment = c15pq.LIZIZ) != null) {
            LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.stat.CommentStatUI.onCreate.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C20557915Pq) obj).LIZ;
                }
            }).observe(fragment, new AObjectS179S0100000_42(this, 33));
        }
    }
}
