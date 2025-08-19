package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import O.O;
import X.C0CWO;
import X.C0D60;
import X.C323890Cg4;
import X.C326810Ckm;
import X.C333640Cvn;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import X.InterfaceC327120ClH;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4LogisticsAndCouponVH extends C0D60<C0CWO> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4Adapter e;
    public final AnchorV4VM f;
    public C0CWO g;
    public final Lazy h;
    public C0CWO i;
    public TextElement j;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta;
        String couponMeta;
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ;
        AnchorV4TrackerImpl anchorV4TrackerImplLJFF;
        JSONObject jSONObjectOptJSONObject;
        AnchorV4TrackerImpl anchorV4TrackerImplLJFF2;
        String serviceTypes;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta2;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta2;
        ViewGroup viewGroup;
        View view = this.itemView;
        Map<String, String> map = null;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            ExtensionsKt.LJFF(viewGroup, new ALambdaS891S0100000_7(this, 264));
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.f;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ2 != null && (anchorV4TrackerImplLJFF2 = anchorV4TrackerImplLIZIZ2.LJFF("show_product_service")) != null) {
            C0CWO c0cwo = this.g;
            if (c0cwo != null && (anchorV4LogisticsAndCouponMeta2 = c0cwo.c) != null && (businessMeta2 = anchorV4LogisticsAndCouponMeta2.getBusinessMeta()) != null) {
                serviceTypes = businessMeta2.getServiceTypes();
            } else {
                serviceTypes = null;
            }
            anchorV4TrackerImplLJFF2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("service_type", serviceTypes));
            anchorV4TrackerImplLJFF2.LIZ("show_product_service", false, "", false, null);
        }
        C0CWO c0cwo2 = this.g;
        if (c0cwo2 != null && (anchorV4LogisticsAndCouponMeta = c0cwo2.c) != null && (businessMeta = anchorV4LogisticsAndCouponMeta.getBusinessMeta()) != null && (couponMeta = businessMeta.getCouponMeta()) != null && (anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(this.f)) != null && (anchorV4TrackerImplLJFF = anchorV4TrackerImplLIZIZ.LJFF("product_coupon_show")) != null) {
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(couponMeta);
            if (jSONObjectLJIJI != null && (jSONObjectOptJSONObject = jSONObjectLJIJI.optJSONObject("track_meta")) != null) {
                map = StringExtensionsKt.toMap(jSONObjectOptJSONObject);
            }
            anchorV4TrackerImplLJFF.LIZLLL = map;
            anchorV4TrackerImplLJFF.LIZ("product_coupon_show", false, "", false, null);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final void i2(String str) {
        TextElementView textElementView;
        new StringBuilder();
        String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f118232);
        View viewFindViewWithTag = this.itemView.findViewWithTag("choose_panel_text");
        if ((viewFindViewWithTag instanceof TextElementView) && (textElementView = (TextElementView) viewFindViewWithTag) != null) {
            this.j = textElementView.getDescriptionVO();
            textElementView.setText(O.C(strLIZJ, str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C0CWO r22, int r23) {
        /*
            Method dump skipped, instructions count: 1482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsAndCouponVH.h2(X.0CWO, int):void");
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj, int i, List list) {
        C0CWO item = (C0CWO) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (BusinessSample.getIESEC_NEW_GOODS_DETAIL_VIEW_CACHE()) {
            if (!Intrinsics.areEqual(this.i, item)) {
                this.i = item;
                h2(item, i);
                return;
            }
            return;
        }
        h2(item, i);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            ((AnchorV4LogisticsAndCouponClickHandler) this.h.getValue()).h0(view, action, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.log11.anc90", "hactthub", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4LogisticsAndCouponVH(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4Adapter anchorV4Adapter, AnchorV4VM viewModel) {
        super(new C323890Cg4(viewGroup.getContext()), true);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4Adapter, "anchorV4Adapter");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = anchorV4Adapter;
        this.f = viewModel;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 480));
    }
}
