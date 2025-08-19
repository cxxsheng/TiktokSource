package com.bytedance.android.shopping.anchorv3.commentv2.title;

import X.C0DMN;
import X.C15PA;
import X.C15PE;
import X.C15PM;
import X.C15PQ;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS123S1200000_42;

/* loaded from: classes38.dex */
public final class CommentTitleLogic extends BaseCommentLogic<C15PM> {
    @Override // X.C15PP
    public final void LIZ() {
        int i;
        String string;
        CommentParams commentParams;
        ActivityResultCaller parentFragment;
        KeyEventDispatcher.Component activity;
        C15PE c15pe;
        Fragment fragment;
        CommentViewModelV2 commentViewModelV2LJI;
        Fragment fragment2;
        Context contextLJFF = LJFF();
        if (contextLJFF == null) {
            string = "";
        } else {
            C0DMN.LIZ.getClass();
            if (C0DMN.LIZIZ()) {
                CommentViewModelV2 commentViewModelV2LJI2 = LJI();
                if (commentViewModelV2LJI2 != null && commentViewModelV2LJI2.getDataType() == 1) {
                    CommentViewModelV2 commentViewModelV2LJI3 = LJI();
                    if (commentViewModelV2LJI3 != null && (commentParams = commentViewModelV2LJI3.u) != null && commentParams.enableTagRevision()) {
                        i = R.string.__res_0x7f1118e2;
                    } else {
                        i = R.string.__res_0x7f1118e1;
                    }
                } else {
                    i = R.string.__res_0x7f111760;
                }
            } else {
                i = R.string.__res_0x7f1118d9;
            }
            string = ResourceHelper.Companion.getString(contextLJFF, i, new Object[0]);
        }
        C15PQ c15pq = this.LIZJ;
        View viewProvideTopRightViews = null;
        if (c15pq != null && (fragment2 = c15pq.LIZIZ) != null) {
            parentFragment = fragment2.getParentFragment();
        } else {
            parentFragment = null;
        }
        if (parentFragment instanceof C15PE) {
            viewProvideTopRightViews = ((C15PE) parentFragment).provideTopRightViews();
        } else {
            C15PQ c15pq2 = this.LIZJ;
            if (c15pq2 != null) {
                activity = c15pq2.LIZIZ.getActivity();
            } else {
                activity = null;
            }
            if ((activity instanceof C15PE) && (c15pe = (C15PE) activity) != null) {
                viewProvideTopRightViews = c15pe.provideTopRightViews();
            }
        }
        LJ(new ALambdaS123S1200000_42(string, viewProvideTopRightViews, this, 1));
        C15PQ c15pq3 = this.LIZJ;
        if (c15pq3 != null && (fragment = c15pq3.LIZIZ) != null && (commentViewModelV2LJI = LJI()) != null) {
            commentViewModelV2LJI.w.observe(fragment, new AObjectS179S0100000_42(this, 46));
        }
    }

    public final boolean LJII(C15PA c15pa) {
        if (c15pa == null) {
            return false;
        }
        Iterator<T> it = c15pa.LIZ.iterator();
        while (it.hasNext()) {
            List<String> specNameList = ((PromotionProductSkuStruct) it.next()).getSpecNameList();
            if (specNameList != null && specNameList.size() > 1) {
                return true;
            }
        }
        return false;
    }
}
