package com.ss.android.ugc.aweme.sidebar.component.assetinfo;

import O.O;
import X.AbstractC829770Wa4;
import X.AbstractC849680XEt;
import X.C0WY6;
import X.C0WYL;
import X.C0XE7;
import X.C0XEC;
import X.C0XED;
import X.C0XEP;
import X.C0XF0;
import X.C0XF2;
import X.C1BQX;
import X.C829490WZc;
import X.C829660WZt;
import X.C829780Wa5;
import X.C849740XEz;
import X.C849800XFf;
import X.C849860XFl;
import X.InterfaceC828850WWq;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS86S1100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.SideBarGridLayoutManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS71S1000000_20;
import kotlin.jvm.internal.ALambdaS90S0110000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AssetInfoComponent<Data extends C0WYL> extends AbstractC849680XEt<Data> implements InterfaceC828850WWq {
    public boolean A;
    public AsyncListDiffer<C0WY6> B;
    public final Lazy C;
    public String x;
    public C0XEC y;
    public Data z;

    public void LJJLI(Data data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC828850WWq
    public final LifecycleOwner getLifeCycleOwner() {
        return this;
    }

    @Override // X.InterfaceC828850WWq
    public final C849860XFl LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC828850WWq
    public final boolean isDarkMode() {
        return this.a.LIZIZ;
    }

    public final InterfaceC849650XEq<C829490WZc> LJJJZ() {
        KeyEvent.Callback callbackLJJ = BaseSideBarCellComponent.LJJ(this);
        if (callbackLJJ instanceof InterfaceC849650XEq) {
            return (InterfaceC849650XEq) callbackLJJ;
        }
        return null;
    }

    public Type LJJLIIIJILLIZJL() {
        Type type = new TypeToken<C0WYL>() { // from class: X.0XEH
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        String str;
        super.LJJIIZI();
        Object obj = this.a.LJ.get("schema");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        this.x = str;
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
        if (viewLJJJJLI != null && viewLJJJJLI.getVisibility() == 0 && this.A) {
            this.A = false;
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
            if (homeSideBarDataViewModel != null) {
                homeSideBarDataViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(this.a.LIZJ), true);
            }
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        String strZk1;
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.C.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C0WY6> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<C0WY6>) asyncDifferConfigBuild);
        this.r.a = new ArrayList();
        this.B = asyncListDiffer;
        if (this.p != null && (strZk1 = HomeSideBarDataViewModel.Zk1(this.a.LIZJ)) != null && strZk1.length() != 0) {
            LJJLIIIIJ(strZk1, true);
        }
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 113));
        }
    }

    @Override // X.InterfaceC828850WWq
    public final void LJIILLIIL(String toPageSchema) {
        Intrinsics.checkNotNullParameter(toPageSchema, "toPageSchema");
        LJJLIIIJJI(toPageSchema);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetInfoComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.x = "";
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(611));
    }

    @Override // X.InterfaceC828850WWq
    public final RecyclerView.ViewHolder LJIIJ(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        try {
            RecyclerView recyclerView = this.q;
            if (recyclerView == null) {
                return null;
            }
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            return viewHolderFindViewHolderForAdapterPosition;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.ass29.ass30", "gvhol", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZIZ("AssetInfoComponent", "getViewHolder error", e);
            return viewHolderFindViewHolderForAdapterPosition;
        }
    }

    public static boolean LJJJLZIJ(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C0WY6 c0wy6 = (C0WY6) next;
                if (TextUtils.isEmpty(c0wy6.LJFF()) || ((TextUtils.isEmpty(c0wy6.LIZJ()) && c0wy6.LIZIZ() == null) || TextUtils.isEmpty(c0wy6.LJI()))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!list.isEmpty() && next == null) {
            return true;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data check failed. error entry:");
        sb.append(next);
        sb.append(". entry size:");
        sb.append(list.size());
        c1bqx.LIZ("AssetInfoComponent", StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        ((C0XEP) adapter.b).LIZIZ(C0WY6.class);
        C0XED c0xed = new C0XED(adapter, C0WY6.class);
        C0XF0[] c0xf0Arr = {new AssetInfoTextViewBinder(this), new AssetInfoImgViewBinder(this)};
        C0XF2 c0xf2 = new C0XF2() { // from class: X.0XEE
            @Override // X.C0XF2
            public final int LIZ(Object obj) {
                C0WY6 entryInfo = (C0WY6) obj;
                Intrinsics.checkNotNullParameter(entryInfo, "entryInfo");
                if (entryInfo.LIZLLL() == 1) {
                    return 1;
                }
                return 0;
            }
        };
        for (C0XF0 c0xf0 : c0xf0Arr) {
            C849740XEz c849740XEz = c0xed.LIZ;
            GenericDeclaration genericDeclaration = c0xed.LIZIZ;
            C0XEP c0xep = (C0XEP) c849740XEz.b;
            ((ArrayList) c0xep.LIZ).add(genericDeclaration);
            ((ArrayList) c0xep.LIZIZ).add(c0xf0);
            ((ArrayList) c0xep.LIZJ).add(c0xf2);
        }
    }

    public final void LJJLIIIJJI(String str) {
        String str2;
        Keva kevaAl1;
        this.A = true;
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEqLJJJZ = LJJJZ();
        if (interfaceC849650XEqLJJJZ != null) {
            interfaceC849650XEqLJJJZ.LJJLIIIJJIZ(null, str);
        }
        C0XEC c0xec = this.y;
        if (c0xec != null) {
            if (!TextUtils.isEmpty(c0xec.LIZLLL()) || c0xec.LIZIZ() != 0) {
                C849860XFl c849860XFl = this.a;
                String str3 = c849860XFl.LIZJ;
                Object obj = c849860XFl.LJ.get(MiPushMessage.KEY_TITLE);
                if (obj instanceof String) {
                    str2 = (String) obj;
                } else {
                    str2 = null;
                }
                String str4 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String strLIZLLL = c0xec.LIZLLL();
                if (strLIZLLL != null) {
                    str4 = strLIZLLL;
                }
                SideBarMobHelper.LJIILJJIL(c0xec.LIZIZ(), "click", str3, str2, str4);
            }
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
            if (homeSideBarDataViewModel != null && (kevaAl1 = homeSideBarDataViewModel.al1()) != null) {
                kevaAl1.storeString(O.C("tip_version_", this.a.LIZJ), c0xec.LIZJ());
            }
            LJJLIIIJ(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJ(String businessId) {
        View viewLJJJJLI;
        C0WY6 c0wy6;
        String string;
        String enterMethod;
        AbstractC829770Wa4 abstractC829770Wa4LLJJJ;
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
                if ((obj instanceof C0WY6) && (c0wy6 = (C0WY6) obj) != null) {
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
                    InterfaceC849650XEq<C829490WZc> interfaceC849650XEqLJJJZ = LJJJZ();
                    if (interfaceC849650XEqLJJJZ == null || (abstractC829770Wa4LLJJJ = interfaceC849650XEqLJJJZ.LLJJJ()) == null) {
                        abstractC829770Wa4LLJJJ = C829780Wa5.LIZ;
                    }
                    SideBarMobHelper.LJIJ(str, string, enterMethod, str2, abstractC829770Wa4LLJJJ, c0wy6.LJ(), c0wy6.LJFF(), i);
                }
                i = i2;
            }
        }
    }

    public final void LJJLIIIJ(C0XEC c0xec) {
        Keva kevaAl1;
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEqLJJJZ = LJJJZ();
        String strLIZLLL = "全部";
        int intSafely = 0;
        String str = null;
        if (c0xec == null) {
            if (interfaceC849650XEqLJJJZ != null) {
                interfaceC849650XEqLJJJZ.updateSubTitle("全部");
                interfaceC849650XEqLJJJZ.updateDotTip(false);
                interfaceC849650XEqLJJJZ.LLI(0, null);
            }
        } else {
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
            String str2 = "default";
            if (homeSideBarDataViewModel != null && (kevaAl1 = homeSideBarDataViewModel.al1()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tip_version_");
                sb.append(this.a.LIZJ);
                String string = kevaAl1.getString(StringBuilderCache.release(sb), "default");
                if (string != null) {
                    str2 = string;
                }
            }
            if (!Intrinsics.areEqual(str2, c0xec.LIZJ())) {
                if (interfaceC849650XEqLJJJZ != null) {
                    if (!TextUtils.isEmpty(c0xec.LIZLLL())) {
                        strLIZLLL = c0xec.LIZLLL();
                    }
                    interfaceC849650XEqLJJJZ.updateSubTitle(strLIZLLL);
                }
                if (c0xec.LIZIZ() == 1) {
                    if (interfaceC849650XEqLJJJZ != null) {
                        interfaceC849650XEqLJJJZ.updateDotTip(true);
                    }
                } else if (c0xec.LIZIZ() == 2) {
                    if (interfaceC849650XEqLJJJZ != null) {
                        String strLIZ = c0xec.LIZ();
                        if (strLIZ != null) {
                            intSafely = DataTransferHelperKt.toIntSafely(strLIZ);
                        }
                        interfaceC849650XEqLJJJZ.LLI(intSafely, null);
                    }
                } else if (interfaceC849650XEqLJJJZ != null) {
                    interfaceC849650XEqLJJJZ.updateDotTip(false);
                    interfaceC849650XEqLJJJZ.LLI(0, null);
                }
                if (!TextUtils.isEmpty(c0xec.LIZLLL()) || c0xec.LIZIZ() != 0) {
                    C849860XFl c849860XFl = this.a;
                    String str3 = c849860XFl.LIZJ;
                    Object obj = c849860XFl.LJ.get(MiPushMessage.KEY_TITLE);
                    if (obj instanceof String) {
                        str = (String) obj;
                    }
                    String str4 = "";
                    if (str == null) {
                        str = "";
                    }
                    String strLIZLLL2 = c0xec.LIZLLL();
                    if (strLIZLLL2 != null) {
                        str4 = strLIZLLL2;
                    }
                    SideBarMobHelper.LJIILJJIL(c0xec.LIZIZ(), "show", str3, str, str4);
                }
            }
        }
        this.y = c0xec;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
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
            marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(8);
        }
        RecyclerView recyclerView3 = this.q;
        if (recyclerView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, marginLayoutParams);
        }
        c829660WZtLIZ.setClickListener(new ACListenerS41S0100000_3(this, 409));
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

    public void LJJL(Data data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<C0WY6> listLIZ = data.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listLIZ.isEmpty()) {
            C1BQX.LIZIZ.LIZLLL("AssetInfoComponent", "entrys empty");
            return;
        }
        View viewLJJJJLI = LJJJJLI();
        if (viewLJJJJLI == null || viewLJJJJLI.getVisibility() != 0) {
            View viewLJJJJLI2 = LJJJJLI();
            if (viewLJJJJLI2 != null) {
                viewLJJJJLI2.setVisibility(0);
            }
            C849800XFf c849800XFf = this.f;
            if (c849800XFf != null) {
                c849800XFf.LIZ(true);
            }
        }
        if (listLIZ.size() > 3) {
            listLIZ = listLIZ.subList(0, 3);
        }
        this.r.a = listLIZ;
        AsyncListDiffer<C0WY6> asyncListDiffer = this.B;
        if (asyncListDiffer == null) {
            return;
        }
        asyncListDiffer.submitList(listLIZ);
    }

    public final void LJJLIIIIJ(String str, boolean z) {
        if (str.length() == 0) {
            return;
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS86S1100000_20(this, str, 2)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS90S0110000_20((AssetInfoComponent) this, z, true), 64), new AConsumerS107S0100000_20((Function1) new ALambdaS71S1000000_20(str, 11), 64));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
    }
}
