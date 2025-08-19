package com.ss.android.ugc.aweme.sidebar.component.recentgame;

import X.AbstractC849680XEt;
import X.C0XD3;
import X.C0XEY;
import X.C0XEZ;
import X.C1258404pP;
import X.C829410WYu;
import X.C830200Wal;
import X.C830210Wam;
import X.C849740XEz;
import X.C849800XFf;
import X.C849860XFl;
import X.InterfaceC21628319du;
import X.InterfaceC829820Wa9;
import Y.ACallableS407S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS32S0110000_20;
import Y.AOSubscribeS86S1100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.SideBarGridLayoutManager;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RecommendGameComponent extends AbstractC849680XEt<C0XEY> {
    public boolean A;
    public String B;
    public DuxTextView C;
    public ViewStub D;
    public DuxTextView E;
    public FrameLayout F;
    public C830210Wam G;
    public boolean H;
    public final HashSet<String> I;

    /* renamed from: J, reason: collision with root package name */
    public AsyncListDiffer<C0XEY> f12682J;
    public final Lazy K;
    public int x;
    public int y;
    public int z;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        this.I.clear();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        if (this.A) {
            LJJL();
        }
        this.H = false;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        if (AccountProxyService.userService().isLogin() && this.z > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        View viewLJJJJLI;
        if (this.H && (viewLJJJJLI = LJJJJLI()) != null && viewLJJJJLI.getVisibility() == 0) {
            this.H = false;
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
            if (homeSideBarDataViewModel != null) {
                homeSideBarDataViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(this.a.LIZJ), true);
            }
        }
    }

    public final boolean LJJJZ() {
        C830210Wam c830210Wam;
        List<C830200Wal> listLJFF;
        C830210Wam c830210Wam2 = this.G;
        if (c830210Wam2 == null || !c830210Wam2.LJI() || (c830210Wam = this.G) == null || (listLJFF = c830210Wam.LJFF()) == null || listLJFF.size() <= 0 || this.D == null) {
            return false;
        }
        return true;
    }

    public final void LJJL() {
        if (LJJJZ()) {
            return;
        }
        this.A = false;
        this.r.a.clear();
        this.r.notifyDataSetChanged();
        this.I.clear();
        View viewLJJJJLI = LJJJJLI();
        if (viewLJJJJLI != null) {
            viewLJJJJLI.setVisibility(8);
        }
        C849800XFf c849800XFf = this.f;
        if (c849800XFf != null) {
            c849800XFf.LIZ(false);
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        String str;
        Double d;
        Double d2;
        super.LJJIIZI();
        Object obj = this.a.LJ.get("module_appear_apps");
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            this.y = (int) d2.doubleValue();
        }
        Object obj2 = this.a.LJ.get("max_show_count");
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            this.z = (int) d.doubleValue();
        }
        Object obj3 = this.a.LJ.get("schema_url");
        if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
            str = "";
        }
        this.B = str;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.K.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C0XEY> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<C0XEY>) asyncDifferConfigBuild);
        this.r.a = asyncListDiffer.getCurrentList();
        this.f12682J = asyncListDiffer;
        Disposable disposableSubscribe = Observable.fromCallable(new ACallableS407S0100000_20(this, 25)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 324), 71));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 117));
            homeSideBarDataViewModel.b.observe(this, new AObjectS158S0100000_20(this, 118));
            homeSideBarDataViewModel.c.observe(this, new AObjectS158S0100000_20(this, 119));
        }
    }

    public final void LJJLI() {
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        String aid;
        String strLJI;
        String strLJIIL;
        CharSequence text;
        String string;
        Aweme selectedAwemeInCurTab;
        this.H = true;
        Uri.Builder builderBuildUpon = Uri.parse(this.B).buildUpon();
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        String str = "";
        if (interfaceC829820Wa9LJJIII == null || (enterFrom = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
            enterFrom = "";
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("homepage_enter_from", enterFrom);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = LJJIII();
        if (interfaceC829820Wa9LJJIII2 == null || (enterMethod = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("homepage_enter_method", enterMethod);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = LJJIII();
        if (interfaceC829820Wa9LJJIII3 == null || (strLJJIIJZLJL = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) == null) {
            strLJJIIJZLJL = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("homepage_entrance_status", strLJJIIJZLJL);
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("homepage_group_id", aid);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII4 = LJJIII();
        if (interfaceC829820Wa9LJJIII4 == null || (strLJI = interfaceC829820Wa9LJJIII4.LJI()) == null) {
            strLJI = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("homepage_biz_id", strLJI);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII5 = LJJIII();
        if (interfaceC829820Wa9LJJIII5 == null || (strLJIIL = interfaceC829820Wa9LJJIII5.LJIIL()) == null) {
            strLJIIL = "";
        }
        SmartRouter.buildRoute(this.a.LIZ.requireContext(), builderAppendQueryParameter5.appendQueryParameter("homepage_component_id", strLJIIL).build().toString()).open();
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZIZ(this.a.LIZJ);
        c0xd3.LJ(this.B);
        DuxTextView duxTextView = this.C;
        if (duxTextView != null && (text = duxTextView.getText()) != null && (string = text.toString()) != null) {
            str = string;
        }
        c0xd3.LIZIZ = str;
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
    }

    public final void LJJLIIIIJ() {
        View viewLJJJJLI;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null && interfaceC829820Wa9LJJIII.LJIILIIL() && (viewLJJJJLI = LJJJJLI()) != null && viewLJJJJLI.getVisibility() == 0) {
            ArrayList arrayList = new ArrayList();
            List<?> list = this.r.a;
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            for (Object obj : list) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sidebar.component.recentgame.bean.RecentlyGameBean");
                C0XEY c0xey = (C0XEY) obj;
                if (!TextUtils.isEmpty(c0xey.LIZ())) {
                    HashSet<String> hashSet = this.I;
                    String strLIZ = c0xey.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    if (!hashSet.contains(strLIZ)) {
                        arrayList.add(c0xey);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C0XEY c0xey2 = (C0XEY) it.next();
                Intrinsics.checkNotNull(c0xey2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sidebar.component.recentgame.bean.RecentlyGameBean");
                HashSet<String> hashSet2 = this.I;
                String strLIZ2 = c0xey2.LIZ();
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                hashSet2.add(strLIZ2);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("game_id", c0xey2.LIZ());
                eventMapBuilderNewBuilder.appendParam("game_name", c0xey2.LIZIZ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_gamebar_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent", "com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent", "reportGameShow", "()V", "0");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0XE8] */
    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        adapter.LLLLJI(C0XEY.class, new RecommendGameViewBinder(LJJIII(), this.a.LIZIZ, new C0XEZ() { // from class: X.0XE8
            @Override // X.C0XEZ
            public final RecommendGameComponent getLifeCycleOwner() {
                return this.LIZ;
            }

            @Override // X.C0XEZ
            public final int LIZ() {
                return this.LIZ.x;
            }

            @Override // X.C0XEZ
            public final void LIZIZ(C0XEY c0xey) {
                String string;
                CharSequence text;
                if (c0xey != null) {
                    RecommendGameComponent recommendGameComponent = this.LIZ;
                    C0XD3 c0xd3 = new C0XD3();
                    c0xd3.LIZIZ(recommendGameComponent.a.LIZJ);
                    DuxTextView duxTextView = recommendGameComponent.C;
                    String str = "";
                    if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    c0xd3.LIZIZ = string;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appId:");
                    sb.append(c0xey.LIZ());
                    c0xd3.LJ(StringBuilderCache.release(sb));
                    String strLIZ = c0xey.LIZ();
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    c0xd3.LIZLLL = str;
                    SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("game_id", c0xey.LIZ());
                    eventMapBuilderNewBuilder.appendParam("game_name", c0xey.LIZIZ());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_gamebar_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent", "com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent", "mobGameClick", "(Lcom/ss/android/ugc/aweme/sidebar/component/recentgame/bean/RecentlyGameBean;)V", "0");
                }
            }
        }));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendGameComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.y = 1;
        this.z = 3;
        this.B = "";
        this.I = new HashSet<>();
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(617));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0WYu, android.view.View] */
    public final C829410WYu LJJJLZIJ(C830200Wal c830200Wal) {
        final Context contextRequireContext = this.a.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final boolean z = this.a.LIZIZ;
        final InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        ?? r3 = new LinearLayout(contextRequireContext, z, interfaceC829820Wa9LJJIII, this) { // from class: X.0WYu
            public final boolean a;
            public final InterfaceC829820Wa9 b;
            public final LifecycleOwner c;
            public final SmartImageView d;
            public final TextView e;
            public final HomeSideBarImgHelper f;

            @Override // android.view.ViewGroup, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                this.f.LIZIZ();
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.recentgame.RecommendBottomEntryView", "com_ss_android_ugc_aweme_sidebar_component_recentgame_RecommendBottomEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void setIcon(X.C829430WYw r5) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r1 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
                    boolean r0 = r4.a
                    int r3 = r1.getSideBarCellPlaceHolderRes(r0)
                    boolean r0 = r4.a
                    r2 = 0
                    if (r0 == 0) goto L35
                    if (r5 == 0) goto L3c
                    java.lang.String r0 = r5.LIZ()
                L13:
                    com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
                    com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
                    r1.actualImageScaleType(r0)
                    java.lang.String r0 = "HomeSideBar_RecentAppBottomEntryView"
                    r1.callerId(r0)
                    com.bytedance.lighten.loader.SmartImageView r0 = r4.d
                    r1.into(r0)
                    r1.placeholder(r3)
                    com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper r0 = r4.f
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    r0.getClass()
                    r0.LIZ(r1, r2)
                    return
                L35:
                    if (r5 == 0) goto L3c
                    java.lang.String r0 = r5.LIZIZ()
                    goto L13
                L3c:
                    r0 = r2
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C829410WYu.setIcon(X.0WYw):void");
            }

            public final void setTitle(String str) {
                int i;
                if (str == null) {
                    return;
                }
                if (str.length() > 5) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = str.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    str = StringBuilderCache.release(sb);
                }
                TextView textView = this.e;
                if (textView != null) {
                    Context context = getContext();
                    if (this.a) {
                        i = R.color.__res_0x7f060e26;
                    } else {
                        i = R.color.__res_0x7f060e27;
                    }
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                }
                TextView textView2 = this.e;
                if (textView2 != null) {
                    textView2.setText(str);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                int i;
                super(contextRequireContext, null, 0);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                this.a = z;
                this.b = interfaceC829820Wa9LJJIII;
                this.c = this;
                LayoutInflater.from(contextRequireContext).inflate(R.layout.__res_0x7f0d15b8, this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
                setPadding(DuxUnitExtensionKt.dp2px(3), DuxUnitExtensionKt.dp2px(9), DuxUnitExtensionKt.dp2px(3), DuxUnitExtensionKt.dp2px(9));
                setGravity(17);
                if (z) {
                    i = R.drawable.__res_0x7f0824c2;
                } else {
                    i = R.drawable.__res_0x7f0824c3;
                }
                setBackground(ContextCompat.getDrawable(contextRequireContext, i));
                this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kzk);
                this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0nu_res_0x7f0aad92);
                this.f = new HomeSideBarImgHelper(interfaceC829820Wa9LJJIII, this);
            }
        };
        r3.setTitle(c830200Wal.LJ());
        r3.setIcon(c830200Wal.LIZJ());
        C1258404pP.LIZJ(r3, new ALambdaS493S0200000_20(this, c830200Wal, 88));
        return r3;
    }

    public final void LJJLIIIJ(String str, boolean z) {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS86S1100000_20(this, str, 4)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS32S0110000_20(this, z, 2));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        List list;
        boolean z;
        Boolean bool;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String str = null;
        if (this.z == 0) {
            return null;
        }
        this.x = bundle.getInt("container_width") / 3;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        boolean zLIZ = HomeSideBarUiStyle.LIZ();
        Context contextRequireContext = this.a.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewLJJJJL = AbstractC849680XEt.LJJJJL(contextRequireContext, viewGroup, zLIZ, this.a.LIZIZ);
        this.q = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.recycler_view);
        if (viewLJJJJL != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.aj3);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.a3__res_0x7f0a0b53);
            Object obj = this.a.LJ.get("foot_entry");
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            if (list != null && list.size() > 0) {
                z = true;
            } else {
                z = false;
            }
            Object obj2 = this.a.LJ.get("unshow_more");
            if ((!(obj2 instanceof Boolean) || (bool = (Boolean) obj2) == null || !bool.booleanValue()) && !z) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS904S0100000_20(this, 322));
                }
                if (imageView != null) {
                    C1258404pP.LIZJ(imageView, new ALambdaS904S0100000_20(this, 323));
                }
            } else {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }
            this.C = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.rht);
            Object obj3 = this.a.LJ.get(MiPushMessage.KEY_TITLE);
            if (obj3 instanceof String) {
                str = (String) obj3;
            }
            DuxTextView duxTextView = this.C;
            if (duxTextView != null) {
                if (!StringUtilsKt.isNonNullOrEmpty(str)) {
                    str = "小游戏";
                }
                duxTextView.setText(str);
            }
            this.D = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.ho9);
        }
        RecyclerView recyclerView = this.q;
        if (recyclerView != null) {
            Context contextRequireContext2 = this.a.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            recyclerView.setLayoutManager(new SideBarGridLayoutManager(contextRequireContext2, 3));
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0WaB
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        if (HomeSideBarUiStyle.LIZ()) {
                            if (parent.getChildAdapterPosition(view) / 3 <= 0) {
                                outRect.top = DuxUnitExtensionKt.dp2px(16);
                                return;
                            } else {
                                outRect.top = DuxUnitExtensionKt.dp2px(20);
                                return;
                            }
                        }
                        if (parent.getChildAdapterPosition(view) / 3 <= 0) {
                            return;
                        }
                        outRect.top = DuxUnitExtensionKt.dp2px(16);
                    }
                });
            }
        }
        return viewLJJJJL;
    }
}
