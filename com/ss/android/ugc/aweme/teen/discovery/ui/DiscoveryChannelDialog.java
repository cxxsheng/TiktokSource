package com.ss.android.ugc.aweme.teen.discovery.ui;

import X.AbstractC1307960k23;
import X.C05PQ;
import X.C1295300jhd;
import X.C1305620jyH;
import X.C1306840k0F;
import X.C1306850k0G;
import X.C1307940k21;
import X.C1316304yk;
import X.C551890Ldw;
import X.InterfaceC549290LZk;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.discovery.helper.TeenDiscoveryUtilKt;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoveryChannelDialog;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DiscoveryChannelDialog extends DialogFragment {
    public static final C1306850k0G Companion = new Object() { // from class: X.0k0G
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy scrollSwitchViewModel$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 790));
    public final C551890Ldw adapter = new C551890Ldw();
    public final C1306840k0F userChangeListener = new AbstractC1307960k23() { // from class: X.0k0F
        @Override // X.AbstractC1307960k23
        public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
            Context context;
            Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
            Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
            if (oldUserSelf.getAge() != newUserSelf.getAge() && newUserSelf.getAge() >= 0 && (context = this.LIZ.getContext()) != null) {
                DiscoveryChannelDialog discoveryChannelDialog = this.LIZ;
                TeenDiscoveryUtilKt.LIZJ(newUserSelf.getAge(), context, (DmtTextView) discoveryChannelDialog._$_findCachedViewById(R.id.f7z), (ImageView) discoveryChannelDialog._$_findCachedViewById(R.id.f70));
            }
        }
    };

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final ScrollSwitchViewModel getScrollSwitchViewModel() {
        return (ScrollSwitchViewModel) this.scrollSwitchViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.userChangeListener);
        _$_clearFindViewByIdCache();
    }

    private final void fitsStatusBarOverlap() {
        boolean z = !TiktokSkinHelper.isNightMode();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z_p_res_0x7f0aaade);
        if (view_$_findCachedViewById != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with((DialogFragment) this);
            immersionBarWith.statusBarView(view_$_findCachedViewById);
            immersionBarWith.statusBarDarkFont(z);
            immersionBarWith.init();
        }
    }

    public final void setOnClickItemListener(final InterfaceC549290LZk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C551890Ldw c551890Ldw = this.adapter;
        InterfaceC549290LZk interfaceC549290LZk = new InterfaceC549290LZk() { // from class: X.0LaV
            @Override // X.InterfaceC549290LZk
            public final void onClick(int i) {
                this.LIZ.dismissAllowingStateLoss();
                listener.onClick(i);
            }
        };
        c551890Ldw.getClass();
        c551890Ldw.c = interfaceC549290LZk;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        fitsStatusBarOverlap();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.getAttributes().gravity = 48;
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(UiExtKt.LJIIIZ(R.drawable.__res_0x7f085d54));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            C05PQ.LIZ(dialog2);
        }
    }

    private final void initChannelRecyclerView(View view) {
        int i;
        ScrollSwitchViewModel scrollSwitchViewModel;
        LiveData<Integer> screenOrientation;
        LiveData<Integer> screenOrientation2;
        Integer value;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wl__res_0x7f0a940b);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapter);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.wl__res_0x7f0a940b);
        if (view_$_findCachedViewById != null) {
            UiExtKt.LJ(view_$_findCachedViewById, AFLambdaS356S0000000_4.get$arr$(597));
        }
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel2 = getScrollSwitchViewModel();
            if (scrollSwitchViewModel2 != null && (screenOrientation2 = scrollSwitchViewModel2.getScreenOrientation()) != null && (value = screenOrientation2.getValue()) != null && value.intValue() == 1) {
                i = 5;
            } else {
                i = 6;
            }
        } else {
            i = 4;
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.wl__res_0x7f0a940b);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(view.getContext(), i));
        }
        if (C1295300jhd.LIZ() && (scrollSwitchViewModel = getScrollSwitchViewModel()) != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null) {
            screenOrientation.observe(this, new C1316304yk(new ALambdaS912S0100000_28(this, 457)));
        }
    }

    public final void setChannels(List<Channel> dataList, int i) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        C551890Ldw c551890Ldw = this.adapter;
        c551890Ldw.getClass();
        c551890Ldw.a.clear();
        c551890Ldw.a.addAll(dataList);
        c551890Ldw.b = i;
        c551890Ldw.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenDiscoveryUtilKt.LIZ(_$_findCachedViewById(R.id.ooa), _$_findCachedViewById(R.id.v_h));
        C1307940k21.LIZIZ((SmartAvatarImageView) _$_findCachedViewById(R.id.bck), this, AFLambdaS386S0000000_28.get$arr$(169));
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        TeenDiscoveryUtilKt.LIZJ(c1305620jyH.getAge(), getContext(), (DmtTextView) _$_findCachedViewById(R.id.f7z), (ImageView) _$_findCachedViewById(R.id.f70));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.f71), new ACListenerS40S0100000_2(this, 4135));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.f72), new ACListenerS40S0100000_2(this, 4136));
        initChannelRecyclerView(view);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ja7);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 4137));
        }
        c1305620jyH.addTeenAccountChangeListener(this.userChangeListener);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3608, viewGroup, false);
    }
}
