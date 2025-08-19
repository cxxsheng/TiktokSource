package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.frame;

import X.C0XAI;
import X.C1DE0;
import X.C2256591DDy;
import X.C553640Lgl;
import X.C829080WXn;
import X.C830420Wb7;
import X.C831970Wdc;
import X.InterfaceC2256481DDn;
import X.InterfaceC829090WXo;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightFrameLayout;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class DanmakuDetailPanel extends DuxBasicPanelFragment implements InterfaceC829090WXo, InterfaceC2256481DDn {
    public final C830420Wb7 delegate;
    public final C829080WXn params;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC829090WXo
    public void hidePanel() {
        dismissAllowingStateLoss();
    }

    public DanmakuDetailPanel() {
        this(null);
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060167, false, new C1DE0(0.0f, 16.0f, 0.0f, 0.0f), null, false, true, false, false, false, true, 3546);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        if (this.params != null) {
            C830420Wb7 c830420Wb7 = this.delegate;
            QUIManager qUIManager = c830420Wb7.LIZ;
            DanmakuDetailPanelRootModule danmakuDetailPanelRootModule = c830420Wb7.LIZIZ;
            if (danmakuDetailPanelRootModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootModule");
                danmakuDetailPanelRootModule = null;
            }
            qUIManager.unbind(danmakuDetailPanelRootModule.getClass());
        }
        super.onDestroy();
    }

    private final int getScreenHeight() {
        AhaUtil.Companion.getClass();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int iLIZ = C553640Lgl.LIZ(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        return Math.max(iLIZ, C553640Lgl.LIZIZ(contextRequireContext2));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    public DanmakuDetailPanel(C829080WXn c829080WXn) {
        this.params = c829080WXn;
        if (c829080WXn != null) {
            c829080WXn.d = this;
        }
        this.delegate = new C830420Wb7();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null || this.params == null) {
            dismiss();
        }
        setMaxPanelHeight((int) (getScreenHeight() * 0.6d));
        setUseToneBg(true);
        setAdaptNavBarColor(true);
        setNavBarColor(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8")));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, false));
    }

    public final void showPanel(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(tag, "tag");
        show(fragmentManager, tag);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String eventType;
        MaxHeightFrameLayout maxHeightFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DanmakuDetailPanelRootModule danmakuDetailPanelRootModule = null;
        if ((view instanceof MaxHeightFrameLayout) && (maxHeightFrameLayout = (MaxHeightFrameLayout) view) != null) {
            maxHeightFrameLayout.setMaxHeight(((int) (getScreenHeight() * 0.6d)) - MathKt__MathJVMKt.roundToInt(view.getContext().getResources().getDimension(R.dimen.__res_0x7f070079)));
            maxHeightFrameLayout.setMinimumHeight((int) (getScreenHeight() * 0.4d));
        }
        C829080WXn c829080WXn = this.params;
        if (c829080WXn != null) {
            C830420Wb7 c830420Wb7 = this.delegate;
            c830420Wb7.getClass();
            DanmakuDetailPanelRootModule danmakuDetailPanelRootModule2 = new DanmakuDetailPanelRootModule(view);
            c830420Wb7.LIZIZ = danmakuDetailPanelRootModule2;
            QUIManager qUIManager = c830420Wb7.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(danmakuDetailPanelRootModule2, context);
            C830420Wb7 c830420Wb72 = this.delegate;
            c830420Wb72.getClass();
            QUIManager qUIManager2 = c830420Wb72.LIZ;
            DanmakuDetailPanelRootModule danmakuDetailPanelRootModule3 = c830420Wb72.LIZIZ;
            if (danmakuDetailPanelRootModule3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootModule");
            } else {
                danmakuDetailPanelRootModule = danmakuDetailPanelRootModule3;
            }
            qUIManager2.bind(danmakuDetailPanelRootModule.getClass(), c829080WXn);
            C0XAI c0xaiLIZ = c829080WXn.LIZ();
            if (c0xaiLIZ == null || (eventType = c0xaiLIZ.getEventType()) == null) {
                eventType = "";
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_danmaku_interact_more_panel", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", eventType)), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "enterDanmakuDetailPanel", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d1138, viewGroup);
    }
}
