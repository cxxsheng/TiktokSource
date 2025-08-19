package com.bytedance.android.shopping.store.tabkit.container;

import X.AbstractC603220NeX;
import X.C603240NeZ;
import X.C603950Nfi;
import X.C604120Nfz;
import X.C604190Ng6;
import X.C604200Ng7;
import X.C604210Ng8;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitDialogFragment extends DialogFragment implements SceneInterface {
    public static final C604120Nfz Companion = new Object() { // from class: X.0Nfz
    };
    public static final boolean enableShowNow;
    public Bundle bizArgument;
    public AbstractC603220NeX fragment;
    public boolean hasAddDebugTag;
    public FrameLayout rootView;
    public TabKitRouterParams routerParams;
    public String uniqueId;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/container/TabKitDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TabKitDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f12052b;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDebugTag();
    }

    private final void initDebugTag() {
        if (this.hasAddDebugTag) {
            return;
        }
        C603950Nfi.LIZ(new ALambdaS832S0100000_1(this, 53));
    }

    private final void initListener() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Ng9
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        return this.a.onBackClicked();
                    }
                    return false;
                }
            });
        }
    }

    public final boolean onBackClicked() {
        AbstractC603220NeX abstractC603220NeX = this.fragment;
        if (abstractC603220NeX != null) {
            abstractC603220NeX.uV();
        }
        if (this.fragment != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C604200Ng7.LIZIZ(this.uniqueId, Type.FRAGMENT, Action.ON_DESTROY);
    }

    private final void onPreCreate() {
        TabkitFirstFramePref tabkitFirstFramePrefLIZ;
        Bundle bundle = this.bizArgument;
        if (bundle != null && (tabkitFirstFramePrefLIZ = C603240NeZ.LIZ(bundle.getLong("tabkit_monitor"))) != null) {
            TabkitFramePref.recordTime$default(tabkitFirstFramePrefLIZ, "t_on_create_fragment", null, 2, null);
        }
    }

    private final void onPreViewCreated() {
        TabkitFirstFramePref tabkitFirstFramePrefLIZ;
        Bundle bundle = this.bizArgument;
        if (bundle != null && (tabkitFirstFramePrefLIZ = C603240NeZ.LIZ(bundle.getLong("tabkit_monitor"))) != null) {
            TabkitFramePref.recordTime$default(tabkitFirstFramePrefLIZ, "t_on_view_created_fragment", null, 2, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C604210Ng8.LIZ(this, this.routerParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment onPause, unique id=");
        sb.append(this.uniqueId);
        C604200Ng7.LIZ(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment onResume, unique id=");
        sb.append(this.uniqueId);
        C604200Ng7.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Nfz] */
    static {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("tabkit_lite_page_enable_show_now", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("tabkit_lite_page_enable_show_now", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("tabkit_lite_page_enable_show_now", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        enableShowNow = ((Boolean) hostSettings).booleanValue();
    }

    private final void initFragment() {
        AbstractC603220NeX abstractC603220NeX;
        Serializable serializable;
        Class cls;
        Constructor declaredConstructor;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("tabkit_fragment");
        AbstractC603220NeX abstractC603220NeX2 = null;
        if (fragmentFindFragmentByTag instanceof AbstractC603220NeX) {
            abstractC603220NeX = (AbstractC603220NeX) fragmentFindFragmentByTag;
        } else {
            abstractC603220NeX = null;
        }
        this.fragment = abstractC603220NeX;
        if (abstractC603220NeX == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                serializable = arguments.getSerializable("tabkit_fragment_clazz");
            } else {
                serializable = null;
            }
            if ((serializable instanceof Class) && (cls = (Class) serializable) != null && (declaredConstructor = cls.getDeclaredConstructor(new Class[0])) != null) {
                abstractC603220NeX2 = (AbstractC603220NeX) declaredConstructor.newInstance(new Object[0]);
            }
            this.fragment = abstractC603220NeX2;
            if (abstractC603220NeX2 != null) {
                Bundle bundle = new Bundle();
                Bundle bundle2 = this.bizArgument;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                abstractC603220NeX2.setArguments(bundle);
            }
            AbstractC603220NeX abstractC603220NeX3 = this.fragment;
            if (abstractC603220NeX3 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.zwc, abstractC603220NeX3, "tabkit_fragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C604190Ng6.LIZ(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        Bundle bundle2;
        Object obj;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("key_tabkit_root_fragment_id")) == null) {
            string = "";
        }
        this.uniqueId = string;
        Context context = getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment onCreate, unique id=");
        sb.append(this.uniqueId);
        sb.append(", ctx=");
        sb.append(context);
        C604200Ng7.LIZ(StringBuilderCache.release(sb));
        C604200Ng7.LIZIZ(this.uniqueId, Type.FRAGMENT, Action.ON_CREATE);
        Bundle arguments2 = getArguments();
        TabKitRouterParams tabKitRouterParams = null;
        if (arguments2 != null) {
            bundle2 = arguments2.getBundle("biz_arguments");
        } else {
            bundle2 = null;
        }
        this.bizArgument = bundle2;
        if (bundle2 != null) {
            obj = bundle2.get("tabkit_router_params");
        } else {
            obj = null;
        }
        if (obj instanceof TabKitRouterParams) {
            tabKitRouterParams = (TabKitRouterParams) obj;
        }
        this.routerParams = tabKitRouterParams;
        onPreCreate();
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        String pageEnterAnim;
        int i;
        Dialog dialog;
        Window window2;
        Window window3;
        WindowManager.LayoutParams attributes;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        onPreViewCreated();
        super.onViewCreated(view, bundle);
        FrameLayout frameLayout = null;
        if (bundle == null) {
            TabKitRouterParams tabKitRouterParams = this.routerParams;
            if (tabKitRouterParams != null) {
                pageEnterAnim = tabKitRouterParams.getPageEnterAnim();
            } else {
                pageEnterAnim = null;
            }
            if (Intrinsics.areEqual(pageEnterAnim, "fade")) {
                i = R.style.__res_0x7f120529;
            } else {
                i = R.style.__res_0x7f120527;
            }
            Dialog dialog2 = getDialog();
            if ((dialog2 == null || (window3 = dialog2.getWindow()) == null || (attributes = window3.getAttributes()) == null || (numValueOf = Integer.valueOf(attributes.windowAnimations)) == null || numValueOf.intValue() != i) && (dialog = getDialog()) != null && (window2 = dialog.getWindow()) != null) {
                window2.setWindowAnimations(i);
            }
        } else {
            C604210Ng8.LIZ(this, this.routerParams);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zwc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        this.rootView = frameLayout;
        initFragment();
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            ECUIExtensionsKt.makeStatusBarTransparent(window);
        }
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d0eda, viewGroup);
    }
}
