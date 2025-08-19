package kotlin.jvm.internal;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ALambdaS28S0310000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0310000_26 aLambdaS28S0310000_26, Object obj) {
        View view;
        if (!aLambdaS28S0310000_26.z3 && ((Ref.ObjectRef) aLambdaS28S0310000_26.l0).element != DetailPagePanelLifecycle.HIDING && (view = (View) aLambdaS28S0310000_26.l1) != null) {
            final DPPSCTitleBarPresenter dPPSCTitleBarPresenter = (DPPSCTitleBarPresenter) aLambdaS28S0310000_26.l2;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hsT
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r13 = this;
                        com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter r7 = r1
                        android.view.View r2 = r7.s
                        if (r2 == 0) goto L49
                        android.view.View r10 = r7.getView()
                        if (r10 == 0) goto L49
                        com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams r0 = r7.q
                        if (r0 == 0) goto L49
                        int r3 = r0.LLIILZL()
                        com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel r0 = r7.LJJJJZ()
                        r9 = 0
                        if (r0 == 0) goto L4a
                        com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle> r0 = r0.b
                        if (r0 == 0) goto L4a
                        java.lang.Object r1 = r0.getValue()
                    L23:
                        com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle.SHOW
                        if (r1 != r0) goto L29
                        android.widget.FrameLayout r9 = r7.u
                    L29:
                        int r2 = r2.getTop()
                        int r2 = r2 - r3
                        if (r2 < 0) goto L49
                        float r12 = (float) r2
                        float r1 = com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter.x
                        int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
                        r11 = 1065353216(0x3f800000, float:1.0)
                        r8 = 8
                        if (r0 <= 0) goto L4c
                        int r0 = r10.getVisibility()
                        if (r0 == r8) goto L44
                        r10.setVisibility(r8)
                    L44:
                        if (r9 == 0) goto L49
                        r9.setAlpha(r11)
                    L49:
                        return
                    L4a:
                        r1 = r9
                        goto L23
                    L4c:
                        r0 = 1
                        r6 = 0
                        if (r2 != 0) goto L65
                        r5 = 1065353216(0x3f800000, float:1.0)
                        r12 = 0
                    L53:
                        r2 = r12
                    L54:
                        r10.setAlpha(r5)
                        if (r9 == 0) goto L5c
                        r9.setAlpha(r12)
                    L5c:
                        int r0 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                        r1 = 0
                        if (r0 != 0) goto L75
                        r10.setVisibility(r8)
                        return
                    L65:
                        float r12 = r12 / r1
                        float r5 = (float) r0
                        float r5 = r5 - r12
                        double r3 = (double) r12
                        r1 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 >= 0) goto L53
                        r2 = r12
                        r12 = 0
                        goto L54
                    L75:
                        int r0 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
                        if (r0 != 0) goto L82
                        if (r9 == 0) goto L7e
                        r9.setVisibility(r8)
                    L7e:
                        r10.setVisibility(r1)
                        return
                    L82:
                        r10.setVisibility(r1)
                        if (r9 == 0) goto L8a
                        r9.setVisibility(r1)
                    L8a:
                        int r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter.y
                        float r0 = (float) r0
                        float r2 = r2 * r0
                        int r0 = (int) r2
                        r7.LJJJLL(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1225140hsT.run():void");
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS28S0310000_26 r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS28S0310000_26.invoke$0(kotlin.jvm.internal.ALambdaS28S0310000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0310000_26(Fragment fragment, SelectItemStatus selectItemStatus, boolean z, LinearLayout linearLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragment;
        this.l2 = selectItemStatus;
        this.z3 = z;
        this.l0 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0310000_26(boolean z, boolean z2, Ref.ObjectRef<DetailPagePanelLifecycle> objectRef, View view, DPPSCTitleBarPresenter dPPSCTitleBarPresenter) {
        super(1);
        this.$t = dPPSCTitleBarPresenter;
        this.z3 = z;
        this.l0 = z2;
        this.l1 = objectRef;
        this.l2 = view;
    }
}
