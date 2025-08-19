package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.AbstractC1035410cwS;
import X.C1035480cwZ;
import X.C1035830cx8;
import X.C1036530cyG;
import X.C1036850cym;
import X.C1169104b0;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.CommentFeedTopNumberBugFixSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.FeedMedia;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedTopPagerNumberPresenter extends AbstractC1035410cwS {
    public Integer f;
    public Integer g;
    public boolean h;

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedTopPageNumberUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        C1036850cym c1036850cym = this.e;
        if (c1036850cym != null && C1035480cwZ.LIZIZ(c1036850cym)) {
            C1035830cx8 c1035830cx8 = this.d;
            if (c1035830cx8 == null) {
                return true;
            }
            return c1035830cx8.LJIILIIL;
        }
        return this.h;
    }

    @Override // X.AbstractC1035870cxC
    public final void W() {
        MutableLiveData<Integer> mutableLiveData;
        Integer numValueOf;
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        List<? extends Comment> list;
        super.W();
        C1036850cym c1036850cym = this.e;
        if (c1036850cym != null && C1035480cwZ.LIZIZ(c1036850cym)) {
            C1035830cx8 c1035830cx8 = this.d;
            if (c1035830cx8 != null && (list = c1035830cx8.LIZLLL) != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            this.f = numValueOf;
            C1036530cyG c1036530cyGV = V();
            if (c1036530cyGV != null && (mutableLiveData3 = c1036530cyGV.q) != null) {
                mutableLiveData3.observe(this.a, new C1169104b0(new ALambdaS903S0100000_19(this, 434)));
            }
            C1036530cyG c1036530cyGV2 = V();
            if (c1036530cyGV2 != null && (mutableLiveData2 = c1036530cyGV2.A) != null) {
                mutableLiveData2.observe(this.a, new C1169104b0(new ALambdaS903S0100000_19(this, 435)));
                return;
            }
            return;
        }
        C1036530cyG c1036530cyGV3 = V();
        if (c1036530cyGV3 == null || (mutableLiveData = c1036530cyGV3.B) == null) {
            return;
        }
        mutableLiveData.observe(this.a, new C1169104b0(new ALambdaS908S0100000_24(this, 324)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedTopPagerNumberPresenter(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void e0(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        getQuery().find(R.id.sy2).view().setVisibility(i);
    }

    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        C1036850cym c1036850cym = this.e;
        if (c1036850cym != null && C1035480cwZ.LIZIZ(c1036850cym)) {
            C1035830cx8 c1035830cx8 = this.d;
            if (c1035830cx8 != null && c1035830cx8.LJJIIJ) {
                return;
            }
            e0(0);
        }
    }

    public final void setText(String str) {
        ((TextView) getQuery().find(R.id.sy1).view()).setText(str);
    }

    @Override // X.AbstractC1035870cxC
    public final void d0(int i) {
        boolean z;
        C1035830cx8 c1035830cx8;
        List<? extends Comment> list;
        List<ImageUrlStruct> list2;
        List<ImageUrlStruct> list3;
        List<FeedMedia> list4;
        String str;
        if (((Number) CommentFeedTopNumberBugFixSettings.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (z) {
            C1035830cx8 c1035830cx82 = this.d;
            if (c1035830cx82 != null) {
                str = c1035830cx82.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "preview_image_comment")) {
                return;
            }
        }
        C1035830cx8 c1035830cx83 = this.d;
        if ((c1035830cx83 == null || (list4 = c1035830cx83.LJ) == null || list4.isEmpty()) && ((c1035830cx8 = this.d) == null || (list = c1035830cx8.LIZLLL) == null || list.isEmpty())) {
            return;
        }
        Aweme awemeT = T();
        if (awemeT != null && (list2 = awemeT.images) != null && list2.size() > 1) {
            Aweme awemeT2 = T();
            if (awemeT2 != null && (list3 = awemeT2.images) != null) {
                numValueOf = Integer.valueOf(list3.size());
            }
            this.f = numValueOf;
            e0(0);
            return;
        }
        e0(8);
    }
}
