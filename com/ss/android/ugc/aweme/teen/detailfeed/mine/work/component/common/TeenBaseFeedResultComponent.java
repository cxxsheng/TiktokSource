package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.AbstractC1305930jym;
import X.AbstractC2139608Jr;
import X.C022B;
import X.C1304650jwi;
import X.C1305840jyd;
import X.C1306160jz9;
import X.InterfaceC1308480k2t;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes22.dex */
public final class TeenBaseFeedResultComponent extends TeenBaseFragmentComponent {
    public final Lazy b = TeenBaseFragmentComponent.LLIFFJFJJ(this, C1306160jz9.class);
    public final Lazy c = LLII(C1304650jwi.class);
    public final Lazy d = LLII(C1305840jyd.class);
    public final Lazy e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 756));

    public final C1304650jwi LLIIZ() {
        return (C1304650jwi) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        super.onDestroyView();
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.clear();
        }
    }

    public final void LLIL() {
        AbstractC1305930jym abstractC1305930jym;
        List<? extends Aweme> listEmptyList;
        MutableLiveData<List<Aweme>> mutableLiveData;
        List<Aweme> value;
        AbstractC2139608Jr abstractC2139608Jr = (AbstractC2139608Jr) this.e.getValue();
        PagerAdapter adapter = null;
        if (abstractC2139608Jr != null) {
            adapter = abstractC2139608Jr.getAdapter();
        }
        if ((adapter instanceof AbstractC1305930jym) && (abstractC1305930jym = (AbstractC1305930jym) adapter) != null) {
            C1304650jwi c1304650jwiLLIIZ = LLIIZ();
            if (c1304650jwiLLIIZ == null || (mutableLiveData = c1304650jwiLLIIZ.a) == null || (value = mutableLiveData.getValue()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(value)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            abstractC1305930jym.setData(listEmptyList);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        LifecycleOwner viewLifecycleOwner;
        C1304650jwi c1304650jwiLLIIZ = LLIIZ();
        if (c1304650jwiLLIIZ != null) {
            MutableLiveData<List<Aweme>> mutableLiveData = c1304650jwiLLIIZ.a;
            TeenBaseFeedResultComponent$initViewModel$1 teenBaseFeedResultComponent$initViewModel$1 = new TeenBaseFeedResultComponent$initViewModel$1(this);
            TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
            if (teenAmeBaseFragmentLLIIII != null && (viewLifecycleOwner = teenAmeBaseFragmentLLIIII.getViewLifecycleOwner()) != null && mutableLiveData != null) {
                mutableLiveData.observe(viewLifecycleOwner, new C022B(teenBaseFeedResultComponent$initViewModel$1));
            }
            LLIILZL(c1304650jwiLLIIZ.d, new TeenBaseFeedResultComponent$initViewModel$2(this));
            LLIILZL(c1304650jwiLLIIZ.e, new TeenBaseFeedResultComponent$initViewModel$3(this));
            LLIILZL(c1304650jwiLLIIZ.f, new TeenBaseFeedResultComponent$initViewModel$4(this));
        }
    }
}
