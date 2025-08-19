package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.AbstractC623910OSk;
import X.C0OVP;
import X.C0OVR;
import X.C0OVS;
import X.C2330211G3c;
import X.C2344911Gju;
import X.C2346761Gmt;
import X.C623950OSo;
import Y.ACListenerS51S0100000_14;
import Y.AComparatorS59S0000000_5;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.live.api.commerce.event.ECInteractionStatusEvent;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTopPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes7.dex */
public final class LivePromotionListTopPresenter extends AbstractC2345521Gkt {
    public final List<C0OVR> e;
    public C0OVP f;
    public boolean g;
    public final C0OVS h;

    public final void LLJLIL() {
        this.g = true;
        C0OVP c0ovp = this.f;
        if (c0ovp != null) {
            c0ovp.getRootLayout().setVisibility(8);
            c0ovp.LJIIZILJ = true;
            c0ovp.cancel();
        }
    }

    public final void clear() {
        ((ArrayList) this.e).clear();
        C0OVP c0ovp = this.f;
        if (c0ovp != null) {
            c0ovp.cancel();
        }
        this.f = null;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
    }

    @Override // X.AbstractC2345521Gkt, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        clear();
        HalfPageFloatContainerManager.INSTANCE.removeContainerListener(this.h);
    }

    @Override // X.AbstractC2345521Gkt
    public final void LLJL() {
        C623950OSo c623950OSo;
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2346761Gmt.class), new ALambdaS898S0100000_14(this, 154));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344911Gju.class), new ALambdaS898S0100000_14(this, 155));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS51S0100000_14(this, 9));
        EventBusWrapper.register(this);
        AbstractC623910OSk abstractC623910OSk = LLJJL().n;
        if ((abstractC623910OSk instanceof C623950OSo) && (c623950OSo = (C623950OSo) abstractC623910OSk) != null && c623950OSo.LIZIZ) {
            LLJLIL();
            HalfPageFloatContainerManager halfPageFloatContainerManager = HalfPageFloatContainerManager.INSTANCE;
            C0OVS listener = this.h;
            halfPageFloatContainerManager.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) HalfPageFloatContainerManager.LIZ).add(Math.max(0, r1.size() - 1), listener);
            return;
        }
        HalfPageFloatContainerManager.INSTANCE.requireToShow(this.h);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveTopFragmentStatusChanged(ECInteractionStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ECInteractionStatusEvent.Status status = event.getStatus();
        if (Intrinsics.areEqual(status, ECInteractionStatusEvent.Status.Show.INSTANCE)) {
            this.g = false;
            C0OVP c0ovp = this.f;
            if (c0ovp != null) {
                if (!c0ovp.LJIILLIIL) {
                    c0ovp.start();
                }
                c0ovp.LJIIZILJ = false;
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(status, ECInteractionStatusEvent.Status.Hide.INSTANCE)) {
            LLJLIL();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0OVS] */
    public LivePromotionListTopPresenter(Fragment fragment, String str) {
        super(fragment, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = new ArrayList();
        this.h = new IHalfPageFloatContainerListener() { // from class: X.0OVS
            @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
            public final void showResult(boolean z) {
                if (z) {
                    LivePromotionListTopPresenter livePromotionListTopPresenter = this.LIZ;
                    livePromotionListTopPresenter.g = false;
                    C0OVP c0ovp = livePromotionListTopPresenter.f;
                    if (c0ovp != null) {
                        if (!c0ovp.LJIILLIIL) {
                            c0ovp.start();
                        }
                        c0ovp.LJIIZILJ = false;
                        return;
                    }
                    return;
                }
                this.LIZ.LLJLIL();
            }
        };
    }

    public final void LLJLILLLLZIIL(List list, boolean z) {
        C0OVP c0ovp = this.f;
        if (c0ovp != null && !c0ovp.LJIILLIIL) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0OVR((ECPromotionInterationData) it.next()));
            }
            C0OVP c0ovp2 = this.f;
            if (c0ovp2 != null) {
                c0ovp2.LJIJI = z;
                if (z) {
                    ((ArrayList) c0ovp2.LJIJ).clear();
                }
                ((ArrayList) c0ovp2.LJIJ).addAll(arrayList);
                return;
            }
            return;
        }
        clear();
        List<C0OVR> list2 = this.e;
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS59S0000000_5(11));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C0OVR((ECPromotionInterationData) it2.next()));
        }
        ((ArrayList) list2).addAll(arrayList2);
        List<C0OVR> list3 = this.e;
        if (list3 != null && !((ArrayList) list3).isEmpty()) {
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
            C0OVP c0ovp3 = new C0OVP((FrameLayout) view, LLJJL().hl1(), LLJJL().o);
            this.f = c0ovp3;
            List<C0OVR> barrages = this.e;
            Intrinsics.checkNotNullParameter(barrages, "barrages");
            c0ovp3.setRotationData(barrages);
            c0ovp3.cancel();
            if (!this.g) {
                c0ovp3.start();
            }
        }
    }
}
