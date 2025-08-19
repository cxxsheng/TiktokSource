package com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall;

import X.C0NEV;
import X.C1334050ki8;
import X.C1334060ki9;
import X.C2187441AcV;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class HalfMallPopupFragment extends HalfMallToggleBottomSheetFragment {
    public static final C2187441AcV Companion = new Object() { // from class: X.1AcV
    };
    public int heightPercent;
    public boolean isReachTopMark = true;
    public boolean lastIsExpanded;
    public float maskAlpha;
    public float radius;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d075f;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0750;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/halfmall/HalfMallPopupFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HalfMallPopupFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment
    public String getTAG() {
        return "HALF_MALL";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment
    public int getPeekHeight() {
        return this.heightPercent;
    }

    private final void hideFloatWindow() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.stopShowFloat();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment
    public int getMaskColor() {
        return ColorUtil.getColorWithAlpha(this.maskAlpha, ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        hideFloatWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.lastIsExpanded) {
            showFloatWindow();
        } else {
            hideFloatWindow();
        }
    }

    public HalfMallPopupFragment() {
        if (C1334050ki8.LIZIZ == 0) {
            C1334060ki9.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        this.heightPercent = C1334050ki8.LIZIZ;
    }

    private final void addMallContent() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Bundle arguments = getArguments();
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
            ShoppingMallWholePageFragment shoppingMallWholePageFragment = new ShoppingMallWholePageFragment(true, "popup");
            if (arguments != null) {
                arguments.putString("page_name", "popup_mall_homepage");
                arguments.putString("schema", arguments.getString("schema"));
            } else {
                arguments = null;
            }
            shoppingMallWholePageFragment.setArguments(arguments);
            fragmentTransactionBeginTransaction.add(R.id.hkp, shoppingMallWholePageFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private final void showFloatWindow() {
        View view;
        FrameLayout frameLayout;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null && (view = getView()) != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp)) != null) {
            iLiveVideoFloatWindowService.startShowFloat(this, frameLayout, new InnerContextEntity.InnerFloatExtra());
        }
    }

    private final void buildParamsFromArg() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("routerParams")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schema://mall/xtab?");
            sb.append(string);
            Uri uri = Uri.parse(StringBuilderCache.release(sb));
            String queryParameter = uri.getQueryParameter("height_percent");
            if (queryParameter != null) {
                this.heightPercent = (ScreenUtils.getScreenHeight(getContext()) * Integer.parseInt(queryParameter)) / 100;
                if (Integer.parseInt(queryParameter) == 100) {
                    this.lastIsExpanded = true;
                }
            }
            String queryParameter2 = uri.getQueryParameter("pull_down_close");
            if (queryParameter2 != null) {
                setEnablePullDownClose(Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION));
            }
            String queryParameter3 = uri.getQueryParameter("up_to_fullscreen");
            if (queryParameter3 != null) {
                setEnablePullUpExpand(Intrinsics.areEqual(queryParameter3, ProfileManager.VERSION));
            }
            String queryParameter4 = uri.getQueryParameter("mask_alpha");
            if (queryParameter4 != null) {
                this.maskAlpha = Float.parseFloat(queryParameter4);
            }
        }
    }

    private final void initUI() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("routerParams")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schema://mall/xtab?");
            sb.append(string);
            String queryParameter = Uri.parse(StringBuilderCache.release(sb)).getQueryParameter("radius");
            if (queryParameter != null) {
                float fDp2px = DuxUnitExtensionKt.dp2px(Float.parseFloat(queryParameter));
                this.radius = fDp2px;
                setRadius(fDp2px);
                return;
            }
            this.radius = DuxUnitExtensionKt.dp2px(12.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        buildParamsFromArg();
    }

    @Subscribe
    public void onEvent(C0NEV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
    }

    private final void setRadius(float f) {
        View view = getView();
        RadiusLayout radiusLayout = null;
        if (view != null) {
            radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp);
        }
        if ((radiusLayout instanceof RadiusLayout) && radiusLayout != null) {
            radiusLayout.LJIIIIZZ(f, f, 0.0f, 0.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment
    public void onExpandStateChanged(boolean z) throws IllegalAccessException, IllegalArgumentException {
        super.onExpandStateChanged(z);
        if (z == this.lastIsExpanded) {
            return;
        }
        this.lastIsExpanded = z;
        if (z) {
            setRadius(0.0f);
            showFloatWindow();
        } else {
            setRadius(this.radius);
            hideFloatWindow();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment
    public void onOffset(float f) {
        super.onOffset(f);
        if (Math.abs(f) > 0.0f) {
            setRadius(this.radius);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initUI();
        addMallContent();
    }
}
