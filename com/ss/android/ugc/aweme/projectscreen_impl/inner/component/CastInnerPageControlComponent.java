package com.ss.android.ugc.aweme.projectscreen_impl.inner.component;

import X.C0LMC;
import X.C1690660tzJ;
import X.C2264801Ddz;
import X.C2264821De1;
import X.C2264901De9;
import X.C460300Hub;
import X.C511500Juz;
import X.C546090LNc;
import X.InterfaceC1659530tB6;
import X.InterfaceC460310Huc;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CastInnerPageControlComponent extends AbsFeedComponent implements InterfaceC460310Huc {
    public final C2264801Ddz j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CastInnerPageControlComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastInnerPageControlComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = C2264801Ddz.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C460300Hub.LIZ.remove(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        BaseListFragmentPanel baseListFragmentPanel;
        VerticalViewPager viewPager;
        C0LMC c0lmc;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        ArrayList<InterfaceC460310Huc> arrayList = C460300Hub.LIZ;
        arrayList.remove(this);
        arrayList.add(this);
        if (C2264821De1.LIZ()) {
            this.a.feedViewPagerContext().LJIILLIIL(true);
        }
        this.j.getClass();
        C2264901De9 value = C2264801Ddz.LIZLLL.getValue();
        Aweme aweme = null;
        if (value != null) {
            aweme = value.LIZ;
        }
        List<Aweme> list = CastInnerDataHelper.LIZJ;
        if (list != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if ((interfaceC1659530tB6 instanceof C546090LNc) && (c0lmc = (C0LMC) interfaceC1659530tB6) != null) {
                c0lmc.LLZILL(list, false, false);
            }
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) list, aweme);
            if (iIndexOf != -1) {
                InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
                if ((interfaceC1659530tB62 instanceof C546090LNc) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB62) != null && (viewPager = baseListFragmentPanel.getViewPager()) != null) {
                    viewPager.setCurrentItem(iIndexOf);
                }
            }
        }
    }

    @Override // X.InterfaceC460310Huc
    public final boolean onKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getKeyCode() == 25 && event.getAction() == 0) {
            CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
            ICastSourceImpl castSourceImpl = castSourceUIManager.getCastSourceImpl();
            if (castSourceImpl != null) {
                castSourceImpl.subVolume(0);
            }
            ICastSourcePlayControlListener hostPlayControlListener = castSourceUIManager.getHostPlayControlListener();
            if (hostPlayControlListener != null) {
                hostPlayControlListener.onAdjustVolumeFromHost(false);
            }
            return true;
        }
        if (event.getKeyCode() != 24 || event.getAction() != 0) {
            return false;
        }
        CastSourceUIManager castSourceUIManager2 = CastSourceUIManager.INSTANCE;
        ICastSourceImpl castSourceImpl2 = castSourceUIManager2.getCastSourceImpl();
        if (castSourceImpl2 != null) {
            castSourceImpl2.addVolume(0);
        }
        ICastSourcePlayControlListener hostPlayControlListener2 = castSourceUIManager2.getHostPlayControlListener();
        if (hostPlayControlListener2 != null) {
            hostPlayControlListener2.onAdjustVolumeFromHost(true);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP == null) {
            return;
        }
        C460300Hub.LIZ(this.a.getActivityP());
        C2264801Ddz.LJIIJ.observe(fragmentP, new C511500Juz(new ALambdaS932S0100000_48(this, 402)));
        this.j.getClass();
        C2264801Ddz.LJIIIZ.observe(fragmentP, new C511500Juz(new ALambdaS917S0100000_33(this, 603)));
        this.j.getClass();
        C2264801Ddz.LJI.observe(fragmentP, new C511500Juz(new ALambdaS913S0100000_29(this, 480)));
    }
}
