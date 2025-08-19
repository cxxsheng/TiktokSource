package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.AbstractC1035410cwS;
import X.C1035830cx8;
import X.C1036530cyG;
import X.C1036850cym;
import X.C1037030cz4;
import X.C508650JqO;
import X.InterfaceC1052820dOX;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedViewPagerPresenter extends AbstractC1035410cwS {
    public int f;
    public ViewPager2 g;
    public int h;
    public boolean i;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return false;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedViewPagerUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final void a0() {
        ViewPager2 viewPager2;
        if (!C1037030cz4.LIZJ() && (viewPager2 = this.g) != null) {
            viewPager2.setUserInputEnabled(true);
        }
    }

    @Override // X.AbstractC1035870cxC
    public final void b0() {
        ViewPager2 viewPager2;
        if (!C1037030cz4.LIZJ() && (viewPager2 = this.g) != null) {
            viewPager2.setUserInputEnabled(false);
        }
    }

    @Override // X.AbstractC1035870cxC
    public final void W() {
        MutableLiveData<Integer> mutableLiveData;
        super.W();
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.C) != null) {
            mutableLiveData.observe(this.a, new C508650JqO(new ALambdaS908S0100000_24(this, 325)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedViewPagerPresenter(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = true;
    }

    public final void e0(Integer num) {
        int itemCount;
        int iIntValue;
        C1036530cyG c1036530cyGV;
        MutableLiveData<Boolean> mutableLiveData;
        C1036530cyG c1036530cyGV2;
        MutableLiveData<String> mutableLiveData2;
        Integer num2;
        RecyclerView.Adapter adapter;
        InterfaceC1052820dOX interfaceC1052820dOX;
        Aweme aweme;
        MutableLiveData<Integer> mutableLiveData3;
        Aweme aweme2;
        List<Aweme> listZk1;
        if (num != null) {
            num.intValue();
            C1036850cym c1036850cym = this.e;
            Integer numValueOf = null;
            if (c1036850cym != null) {
                C1036530cyG c1036530cyGV3 = V();
                if (c1036530cyGV3 != null && (listZk1 = c1036530cyGV3.Zk1()) != null) {
                    aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listZk1, num.intValue());
                } else {
                    aweme2 = null;
                }
                c1036850cym.a = aweme2;
            }
            C1036530cyG c1036530cyGV4 = V();
            if (c1036530cyGV4 != null && (mutableLiveData3 = c1036530cyGV4.q) != null) {
                mutableLiveData3.setValue(num);
            }
            C1036530cyG c1036530cyGV5 = V();
            if (c1036530cyGV5 != null && (interfaceC1052820dOX = c1036530cyGV5.g) != null) {
                C1036850cym c1036850cym2 = this.e;
                if (c1036850cym2 != null) {
                    aweme = c1036850cym2.a;
                } else {
                    aweme = null;
                }
                interfaceC1052820dOX.LJIIJJI(aweme);
            }
            int iIntValue2 = num.intValue();
            ViewPager2 viewPager2 = this.g;
            if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            this.f = itemCount;
            C1036850cym c1036850cym3 = this.e;
            if (c1036850cym3 != null && (num2 = c1036850cym3.b) != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 5;
            }
            if (iIntValue2 >= itemCount - iIntValue && (c1036530cyGV2 = V()) != null && (mutableLiveData2 = c1036530cyGV2.o) != null) {
                mutableLiveData2.setValue("load_more");
            }
            C1035830cx8 c1035830cx8 = this.d;
            if (c1035830cx8 != null) {
                numValueOf = Integer.valueOf(c1035830cx8.LJIIIZ);
            }
            if (!Intrinsics.areEqual(num, numValueOf) && !this.i && (c1036530cyGV = V()) != null && (mutableLiveData = c1036530cyGV.s) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            this.i = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d7 A[PHI: r4
      0x00d7: PHI (r4v1 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v2 java.lang.Integer) binds: [B:56:0x00cb, B:59:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0cxE, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r6) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedViewPagerPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
