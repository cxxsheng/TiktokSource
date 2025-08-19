package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C05C4;
import X.C0WOZ;
import X.C0X8N;
import X.C0X8P;
import X.C0X8Q;
import X.C0X8S;
import X.C0X9Y;
import X.C830390Wb4;
import X.InterfaceC2232808iB;
import X.InterfaceC830320Wax;
import Y.ACListenerS33S0200000_20;
import Y.AObjectS158S0100000_20;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleListAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.blocking.ShieldPosition;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuShieldLimitSetting;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuNoNavigationDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DanmakuBlockingWordsListLandscapePanel extends DialogFragment {
    public static final C0WOZ Companion = new C0WOZ();
    public Aweme aweme;
    public String enterFrom;
    public ConfigContentBean snapshotBefore;
    public final Lazy mDanmakuConfigType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(307));
    public final Lazy danConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 331));
    public final Lazy danConfigAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 332));
    public final Lazy listAdapter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(304));

    private final SimpleListAdapter getListAdapter() {
        return (SimpleListAdapter) this.listAdapter$delegate.getValue();
    }

    public final DanmakuConfig getDanConfig() {
        return (DanmakuConfig) this.danConfig$delegate.getValue();
    }

    public final InterfaceC830320Wax getDanConfigAdapter() {
        return (InterfaceC830320Wax) this.danConfigAdapter$delegate.getValue();
    }

    public final String getMDanmakuConfigType() {
        return (String) this.mDanmakuConfigType$delegate.getValue();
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS33S0200000_20(this, duxButton, 41));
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

    public final void processShieldWord() {
        ShieldPosition shieldPosition;
        int i = 0;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C0X8S(getDanConfig().LJIIL.LIZ, true, new ALambdaS904S0100000_20(this, 137)));
        if (!getDanConfig().LJIIL.LIZIZ.isEmpty()) {
            Set<String> set = getDanConfig().LJIIL.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            for (Object obj : set) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i == getDanConfig().LJIIL.LIZIZ.size() - 1) {
                    shieldPosition = ShieldPosition.BOTTOM;
                } else {
                    shieldPosition = ShieldPosition.MIDDLE;
                }
                arrayList.add(new C05C4(str, shieldPosition, true, getDanConfig().LJIIL.LIZ, new ALambdaS904S0100000_20(this, 135), new ALambdaS904S0100000_20(this, 136)));
                i = i2;
            }
            listMutableListOf.addAll(arrayList);
        } else {
            listMutableListOf.add(C0X8Q.LIZ);
        }
        getListAdapter().submitList(CollectionsKt___CollectionsKt.toList(listMutableListOf));
        setButtonEnable();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CrashlyticsWrapper.log("DanmakuListPortraitPanel", "onCreate");
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DanmakuNoNavigationDialog danmakuNoNavigationDialog = new DanmakuNoNavigationDialog(fragmentActivityRequireActivity, R.style.__res_0x7f12079a);
        danmakuNoNavigationDialog.setCanceledOnTouchOutside(true);
        Window window = danmakuNoNavigationDialog.getWindow();
        if (window != null) {
            window.setGravity(5);
            window.setLayout(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(window.getContext(), 315.0f)), -1);
        }
        return danmakuNoNavigationDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        getDanConfigAdapter().LJFF();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C830390Wb4.LIZ(activity).b.setValue(Boolean.FALSE);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity2);
            immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
            immersionBarWith.init();
        }
    }

    public final void openInputFragment(C0X8N c0x8n) {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        InterfaceC2232808iB interfaceC2232808iBN = iDanmakuServiceLIZ.N(C0X8P.LIZ(this.aweme, new ALambdaS493S0200000_20(c0x8n, this, 41)));
        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
        iDanmakuServiceLIZ2.Z(interfaceC2232808iBN, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.snapshotBefore = getDanConfigAdapter().LJIIZILJ();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C830390Wb4.LIZ(activity).b.setValue(Boolean.TRUE);
        ((C0X9Y) ViewModelProviders.of(this).get(C0X9Y.class)).b.observe(this, new AObjectS158S0100000_20(this, 24));
        initAddButton();
        initRecyclerView();
        processShieldWord();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1155, viewGroup, false);
    }
}
