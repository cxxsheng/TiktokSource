package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.AbstractC1035410cwS;
import X.C1036530cyG;
import X.C1036920cyt;
import X.C508640JqN;
import X.RunnableC1036890cyq;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedImageBottomPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommentEditOutData;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedImageBottomPresenter extends AbstractC1035410cwS {
    public final ViewGroup f;
    public C1036920cyt g;
    public DuxPopover h;
    public final RunnableC1036890cyq i;
    public List<ImageModel> j;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return false;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedImageBottomUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final void W() {
        MutableLiveData<Pair<Integer, CommentEditOutData>> mutableLiveData;
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveData2;
        MutableLiveData<String> mutableLiveData3;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5;
        super.W();
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData5 = c1036530cyGV.q) != null) {
            mutableLiveData5.observe(this.a, new C508640JqN(new ALambdaS908S0100000_24(this, 320)));
        }
        C1036530cyG c1036530cyGV2 = V();
        if (c1036530cyGV2 != null && (mutableLiveData4 = c1036530cyGV2.y) != null) {
            mutableLiveData4.observe(this.a, new C508640JqN(new ALambdaS896S0100000_12(this, 186)));
        }
        C1036530cyG c1036530cyGV3 = V();
        if (c1036530cyGV3 != null && (mutableLiveData3 = c1036530cyGV3.E) != null) {
            mutableLiveData3.observe(this.a, new C508640JqN(new ALambdaS896S0100000_12(this, 187)));
        }
        C1036530cyG c1036530cyGV4 = V();
        if (c1036530cyGV4 != null && (mutableLiveData2 = c1036530cyGV4.A) != null) {
            mutableLiveData2.observe(this.a, new C508640JqN(new ALambdaS908S0100000_24(this, 321)));
        }
        C1036530cyG c1036530cyGV5 = V();
        if (c1036530cyGV5 != null && (mutableLiveData = c1036530cyGV5.D) != null) {
            mutableLiveData.observe(this.a, new C508640JqN(new ALambdaS908S0100000_24(this, 322)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r10) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedImageBottomPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0cyq] */
    public CommentFeedImageBottomPresenter(ViewGroup bottomImageView, CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bottomImageView, "bottomImageView");
        this.f = bottomImageView;
        this.i = new Runnable() { // from class: X.0cyq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CommentFeedImageBottomPresenter commentFeedImageBottomPresenter = this.a;
                DuxPopover duxPopover = commentFeedImageBottomPresenter.h;
                if (duxPopover != null) {
                    duxPopover.show(commentFeedImageBottomPresenter.f, 48, false);
                }
            }
        };
    }
}
