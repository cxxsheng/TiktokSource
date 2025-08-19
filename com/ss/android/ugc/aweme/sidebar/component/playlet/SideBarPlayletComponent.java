package com.ss.android.ugc.aweme.sidebar.component.playlet;

import X.AbstractC829770Wa4;
import X.AbstractC849680XEt;
import X.C0WY3;
import X.C0WY4;
import X.C0XE7;
import X.C829660WZt;
import X.C829780Wa5;
import X.C849740XEz;
import X.C849860XFl;
import X.InterfaceC828840WWp;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.SideBarGridLayoutManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarPlayletComponent extends AbstractC849680XEt<C0WY4> implements InterfaceC828840WWp {
    public AsyncListDiffer<C0WY4> A;
    public final Lazy B;
    public HomeSideBarPlayletViewModel C;
    public String x;
    public boolean y;
    public int z;

    @Override // X.InterfaceC828840WWp
    public final C849860XFl LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC828840WWp
    public final int getItemWidth() {
        return (this.z - DuxUnitExtensionKt.dp2px(18)) / 3;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        Boolean bool;
        Object obj = this.a.LJ.get("need_login");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && !bool.booleanValue()) {
            return true;
        }
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        View viewLJJJJLI = LJJJJLI();
        if (viewLJJJJLI != null && viewLJJJJLI.getVisibility() == 0 && this.y) {
            this.y = false;
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
            if (homeSideBarDataViewModel != null) {
                homeSideBarDataViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(this.a.LIZJ), true);
            }
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        String str;
        super.LJJIIZI();
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            HomeSideBarPlayletViewModel homeSideBarPlayletViewModel = (HomeSideBarPlayletViewModel) ViewModelProviders.of(activity).get(HomeSideBarPlayletViewModel.class);
            C849860XFl c849860XFl = this.a;
            homeSideBarPlayletViewModel.al1(c849860XFl.LIZJ, c849860XFl.LJ);
            this.C = homeSideBarPlayletViewModel;
        }
        Object obj = this.a.LJ.get("schema");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        this.x = str;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        String strZk1;
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.B.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C0WY4> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<C0WY4>) asyncDifferConfigBuild);
        this.r.a = new ArrayList();
        this.A = asyncListDiffer;
        if (this.p != null && (strZk1 = HomeSideBarDataViewModel.Zk1(this.a.LIZJ)) != null && strZk1.length() != 0) {
            LJJJLZIJ(strZk1);
        }
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 116));
        }
    }

    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        adapter.LLLLJI(C0WY4.class, new C0WY3(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarPlayletComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.x = "";
        this.z = 276;
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(616));
    }

    @Override // X.InterfaceC828840WWp
    public final void LJIIZILJ(String schema) {
        InterfaceC828980WXd interfaceC828980WXd;
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.y = true;
        KeyEvent.Callback callbackLJJ = BaseSideBarCellComponent.LJJ(this);
        if ((callbackLJJ instanceof InterfaceC849650XEq) && (interfaceC828980WXd = (InterfaceC828980WXd) callbackLJJ) != null) {
            interfaceC828980WXd.LJJLIIIJJIZ(null, schema);
        }
    }

    public final void LJJJLZIJ(String str) {
        Disposable disposableZk1;
        if (str.length() != 0 && this.C != null && (disposableZk1 = HomeSideBarPlayletViewModel.Zk1(str, new ALambdaS904S0100000_20(this, 320))) != null) {
            LJJJJJ(disposableZk1);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJ(String businessId) {
        View viewLJJJJLI;
        C0WY4 c0wy4;
        String string;
        String enterMethod;
        AbstractC829770Wa4 abstractC829770Wa4LLJJJ;
        InterfaceC828980WXd interfaceC828980WXd;
        String strLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (Intrinsics.areEqual(businessId, this.a.LIZJ) && (viewLJJJJLI = LJJJJLI()) != null && viewLJJJJLI.getVisibility() == 0) {
            List<?> list = this.r.a;
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if ((obj instanceof C0WY4) && (c0wy4 = (C0WY4) obj) != null) {
                    C849860XFl c849860XFl = this.a;
                    String str = c849860XFl.LIZJ;
                    Object obj2 = c849860XFl.LJ.get(MiPushMessage.KEY_TITLE);
                    String str2 = "";
                    if (obj2 == null || (string = obj2.toString()) == null) {
                        string = "";
                    }
                    InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
                    if (interfaceC829820Wa9LJJIII == null || (enterMethod = interfaceC829820Wa9LJJIII.getEnterMethod()) == null) {
                        enterMethod = "";
                    }
                    InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = LJJIII();
                    if (interfaceC829820Wa9LJJIII2 != null && (strLJJIIJZLJL = interfaceC829820Wa9LJJIII2.LJJIIJZLJL()) != null) {
                        str2 = strLJJIIJZLJL;
                    }
                    KeyEvent.Callback callbackLJJ = BaseSideBarCellComponent.LJJ(this);
                    if (!(callbackLJJ instanceof InterfaceC849650XEq) || (interfaceC828980WXd = (InterfaceC828980WXd) callbackLJJ) == null || (abstractC829770Wa4LLJJJ = interfaceC828980WXd.LLJJJ()) == null) {
                        abstractC829770Wa4LLJJJ = C829780Wa5.LIZ;
                    }
                    SideBarMobHelper.LJIJ(str, string, enterMethod, str2, abstractC829770Wa4LLJJJ, c0wy4.LIZJ(), c0wy4.LIZLLL(), i);
                }
                i = i2;
            }
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.z = DuxUnitExtensionKt.dp2px(bundle.getInt("container_width", this.z));
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        C829660WZt c829660WZtLIZ = C0XE7.LIZ(this.a);
        RecyclerView recyclerView = new RecyclerView(this.a.LIZ.requireContext());
        this.q = recyclerView;
        c829660WZtLIZ.LLLIL(recyclerView, "");
        RecyclerView recyclerView2 = this.q;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (recyclerView2 != null) {
            layoutParams = recyclerView2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(16);
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(9));
                marginLayoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(9));
            }
        }
        RecyclerView recyclerView3 = this.q;
        if (recyclerView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, marginLayoutParams);
        }
        c829660WZtLIZ.setClickListener(new ACListenerS57S0100000_20(this, 170));
        RecyclerView recyclerView4 = this.q;
        if (recyclerView4 != null) {
            Context context = recyclerView4.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView4.setLayoutManager(new SideBarGridLayoutManager(context, 3));
        }
        if (!TextUtils.isEmpty(this.x)) {
            c829660WZtLIZ.updateSubTitle("全部");
        }
        return c829660WZtLIZ;
    }
}
