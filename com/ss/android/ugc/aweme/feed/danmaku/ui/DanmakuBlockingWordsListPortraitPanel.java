package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C05C4;
import X.C0WOY;
import X.C0X8N;
import X.C0X8P;
import X.C0X8Q;
import X.C0X8R;
import X.C0X8S;
import X.C0X9Y;
import X.C1245604nL;
import X.C1273204rn;
import X.C2256591DDy;
import X.C830540WbJ;
import X.C831970Wdc;
import X.InterfaceC2232808iB;
import X.InterfaceC2256481DDn;
import X.InterfaceC830320Wax;
import Y.ACListenerS33S0200000_20;
import Y.ADListenerS708S0100000_20;
import Y.AObjectS158S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleListAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.blocking.ShieldPosition;
import com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuShieldLimitSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DanmakuBlockingWordsListPortraitPanel extends DuxBasicPanelFragment implements InterfaceC2256481DDn {
    public static final C0WOY Companion = new C0WOY();
    public Aweme aweme;
    public String enterFrom;
    public boolean showRecommend;
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 335));
    public final String mDanmakuConfigType = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS318S0000000_20.get$arr$(309), AFLambdaS318S0000000_20.get$arr$(310));
    public final Lazy danConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 333));
    public final Lazy danConfigAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 334));
    public final Lazy listAdapter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(308));

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    private final SimpleListAdapter getListAdapter() {
        return (SimpleListAdapter) this.listAdapter$delegate.getValue();
    }

    public final DanmakuConfig getDanConfig() {
        return (DanmakuConfig) this.danConfig$delegate.getValue();
    }

    public final InterfaceC830320Wax getDanConfigAdapter() {
        return (InterfaceC830320Wax) this.danConfigAdapter$delegate.getValue();
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView;
        View view = getView();
        if (view != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x7i)) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setItemAnimator(null);
            recyclerView.setAdapter(getListAdapter());
        }
    }

    private final void initAddButton() {
        DuxButton duxButton;
        View view = getView();
        if (view != null && (duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._58_res_0x7f0a055b)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("添加屏蔽词（");
            sb.append(getDanConfig().LJIIL.LIZIZ.size());
            sb.append('/');
            sb.append(DanmakuShieldLimitSetting.LIZ());
            sb.append((char) 65289);
            duxButton.setText(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS33S0200000_20(this, duxButton, 42));
        }
    }

    public final void setButtonEnable() {
        boolean z;
        TextView textView;
        float f;
        if (getDanConfig().LJIIL.LIZ && getDanConfig().LJIIL.LIZIZ.size() < DanmakuShieldLimitSetting.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._58_res_0x7f0a055b)) != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            textView.setAlpha(f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("添加屏蔽词（");
            sb.append(getDanConfig().LJIIL.LIZIZ.size());
            sb.append('/');
            sb.append(DanmakuShieldLimitSetting.LIZ());
            sb.append((char) 65289);
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewLIZLLL;
        FrameLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        int iDp2px = UnitUtils.dp2px(14.0d);
        View view = getView();
        if (view != null) {
            view.setPadding(0, iDp2px, 0, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x7i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams3 == null || !(layoutParams3 instanceof LinearLayout.LayoutParams) || (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) == null) {
                    layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
                }
                layoutParams2.height = 0;
                layoutParams2.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._59_res_0x7f0a055c);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._58_res_0x7f0a055b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if (layoutParams4 == null || !(layoutParams4 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams4) == null) {
                    layoutParams = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
            }
        }
        BasicPanelHeader panelHeader = getPanelHeader();
        if (panelHeader != null && (viewLIZLLL = panelHeader.LIZLLL()) != null) {
            viewLIZLLL.setVisibility(8);
        }
    }

    public final void processShieldWord() {
        ShieldPosition shieldPosition;
        int i = 0;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C0X8S(getDanConfig().LJIIL.LIZ, false, new ALambdaS904S0100000_20(this, 140)));
        if (C1245604nL.LIZLLL != null && this.showRecommend) {
            listMutableListOf.add(new C1245604nL(getDanConfig().LJIIL.LIZ, new ALambdaS851S0100000_20(this, 336), new ALambdaS904S0100000_20(this, 138)));
        }
        if (!getDanConfig().LJIIL.LIZIZ.isEmpty()) {
            int size = getDanConfig().LJIIL.LIZIZ.size();
            Set<String> set = getDanConfig().LJIIL.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            for (Object obj : set) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i == 0) {
                    if (size == 1) {
                        shieldPosition = ShieldPosition.SOLO;
                    } else {
                        shieldPosition = ShieldPosition.TOP;
                    }
                } else if (i == size - 1) {
                    shieldPosition = ShieldPosition.BOTTOM;
                } else {
                    shieldPosition = ShieldPosition.MIDDLE;
                }
                arrayList.add(new C05C4(str, shieldPosition, false, getDanConfig().LJIIL.LIZ, new ALambdaS904S0100000_20(this, 139), new ALambdaS145S1100000_20(this, str, 4)));
                i = i2;
            }
            listMutableListOf.addAll(arrayList);
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                listMutableListOf.add(C0X8R.LIZ);
            }
        } else {
            listMutableListOf.add(C0X8Q.LIZ);
        }
        getListAdapter().submitList(CollectionsKt___CollectionsKt.toList(listMutableListOf));
        setButtonEnable();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmakuShieldPanelShowing(true);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return (Dialog) PadCommonServiceImpl.LIZJ().LJJIFFI(new ALambdaS545S0200000_20(this, bundle, 44), new ALambdaS545S0200000_20(this, bundle, 46));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmakuShieldPanelShowing(false);
        }
    }

    public final void openInputFragment(C0X8N c0x8n) {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        InterfaceC2232808iB interfaceC2232808iBN = iDanmakuServiceLIZ.N(C0X8P.LIZ(this.aweme, new ALambdaS493S0200000_20(c0x8n, this, 42)));
        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
        iDanmakuServiceLIZ2.Z(interfaceC2232808iBN, this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMaxPanelHeight((int) UIUtils.dip2Px(getContext(), 487.0f));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C831970Wdc c831970Wdc = new C831970Wdc(contextRequireContext, false);
        c831970Wdc.LJII.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(contextRequireContext.getResources(), R.color.__res_0x7f060167));
        setPanelHeader(c831970Wdc);
        setBackgroundDimEnable(C830540WbJ.LIZ());
        setAdaptNavBarColor(true);
        setExpandable(false);
        setOnDismissListener(new ADListenerS708S0100000_20(this, 4));
        CrashlyticsWrapper.log("DanmakuBlockingWordsListPortraitPanel", "onCreate");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((C0X9Y) ViewModelProviders.of(this).get(C0X9Y.class)).b.observe(this, new AObjectS158S0100000_20(this, 25));
        if (getDanConfig().LJIIL.LIZIZ.size() < DanmakuShieldLimitSetting.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.showRecommend = z;
        initAddButton();
        initRecyclerView();
        processShieldWord();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1156, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
