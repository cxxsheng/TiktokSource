package com.ss.android.ugc.pendant.atom.impl;

import X.AbstractC1128060fLt;
import X.AbstractC21647719h2;
import X.C0M1D;
import X.C1039703vE;
import X.C1101980efp;
import X.C1102220egD;
import X.C1127460fKv;
import X.C1128280fMF;
import X.C1232410i4C;
import X.C1BN0;
import X.C1BQH;
import X.C513680JyV;
import X.C565630M0g;
import X.InterfaceC1102200egB;
import X.InterfaceC1107450eoe;
import X.InterfaceC1127930fLg;
import X.InterfaceC1128020fLp;
import X.InterfaceC1128070fLu;
import X.InterfaceC1234520i7b;
import X.InterfaceC2209471BSs;
import X.InterfaceC994480bsR;
import Y.AConsumerS112S0100000_25;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import android.os.Bundle;
import android.os.Looper;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.runtime.thread.ThreadUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.setting.ToolVideoRecordFragmentOpti;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.pendant.atom.impl.BasePageService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class BasePageService implements InterfaceC1128070fLu, ByteXGenericLifecycleObserver {
    public static final String s;
    public C1127460fKv a;
    public C1127460fKv b;
    public FragmentActivity e;
    public AbstractC21647719h2 f;
    public C1BQH g;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14055m;
    public boolean q;
    public boolean r;
    public final HashMap<String, ArrayList<AbstractC1128060fLt>> c = new HashMap<>();
    public final CopyOnWriteArrayList<InterfaceC1128020fLp> d = new CopyOnWriteArrayList<>();
    public String h = "HOME";
    public Integer i = 0;
    public String j = "FeedRecommendFragment";
    public final ICloseFriendsExternalService l = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService();
    public String n = "";
    public final AtomicBoolean o = new AtomicBoolean(false);
    public final AtomicBoolean p = new AtomicBoolean(false);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1128070fLu
    public final C1127460fKv getCurrentScene() {
        return this.a;
    }

    static {
        Object obj = new Object() { // from class: X.0fLw
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasePageService_");
        sb.append(obj.hashCode());
        s = StringBuilderCache.release(sb);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        String str = s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy:");
        sb.append(hashCode());
        C1102220egD.LIZ(str, StringBuilderCache.release(sb));
        this.f14055m = true;
        this.f = null;
        this.g = null;
        this.e = null;
    }

    public final void LJI() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LJII();
            return;
        }
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1107450eoe)) {
            obj = null;
        }
        InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
        if (interfaceC1107450eoe == null) {
            return;
        }
        interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 448));
    }

    public final void LJII() {
        if (this.o.get()) {
            C1102220egD.LIZ("PlayerStateAtomService", "already init");
            return;
        }
        this.o.set(true);
        String str = s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init inner:");
        sb.append(hashCode());
        C1102220egD.LIZ(str, StringBuilderCache.release(sb));
        EventBusWrapper.register(this);
        Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj instanceof InterfaceC1127930fLg)) {
            obj = null;
        }
        InterfaceC1127930fLg interfaceC1127930fLg = (InterfaceC1127930fLg) obj;
        if (interfaceC1127930fLg != null) {
            interfaceC1127930fLg.LIZ(new InterfaceC1102200egB() { // from class: X.0fLo
                @Override // X.InterfaceC1102200egB
                public final void LIZIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1102200egB
                public final void LIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if ((activity instanceof AnonymousClass1463) && (activity instanceof FragmentActivity)) {
                        AbstractC21647719h2.w.getClass();
                        C565630M0g.LIZ((FragmentActivity) activity).ul1((LifecycleOwner) activity, new AObjectS163S0100000_25(this.LIZ, 39));
                    }
                    if (activity instanceof IMainActivity) {
                        this.LIZ.f14055m = true;
                    }
                }

                @Override // X.InterfaceC1102200egB
                public final void LIZJ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1102220egD.LIZ(BasePageService.s, "activity resume");
                    if (activity instanceof IMainActivity) {
                        this.LIZ.LIZJ();
                    }
                    Iterator<InterfaceC1128020fLp> it = this.LIZ.d.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().onActivityResume(activity);
                    }
                    C1102220egD.LIZ(BasePageService.s, "call in resume");
                    this.LIZ.LJFF();
                }

                @Override // X.InterfaceC1102200egB
                public final void LIZLLL(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1128020fLp> it = this.LIZ.d.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().onActivityDestroyed(activity);
                    }
                }

                @Override // X.InterfaceC1102200egB
                public final void LJ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1128020fLp> it = this.LIZ.d.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().onActivityStarted(activity);
                    }
                }
            });
        }
        GoldBoosterDowngradeImpl.LIZ().luckyCatVisibleChange().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 279), 149), new AConsumerS112S0100000_25((Function1) AFLambdaS358S0000000_6.get$arr$(299), 149));
        AbstractC1128060fLt abstractC1128060fLt = new AbstractC1128060fLt() { // from class: X.0fLx
            public String LIZ = "recommend";
            public final int LIZIZ = 100;

            @Override // X.AbstractC1128060fLt
            public final void LIZIZ() {
            }

            @Override // X.AbstractC1128060fLt
            public final String LIZJ() {
                return null;
            }

            @Override // X.AbstractC1128060fLt
            public final int LIZLLL() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC1128060fLt
            public final String LJ() {
                return this.LIZ;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.AbstractC1128060fLt
            public final boolean LIZ(Activity activity) {
                String pagerNameByIndex;
                Boolean boolValueOf;
                IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
                if (this.LIZJ.k) {
                    this.LIZ = "lucky_cat";
                    String str2 = BasePageService.s;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mainFirstJudge:");
                    sb3.append(this.LIZ);
                    C1102220egD.LIZJ(str2, StringBuilderCache.release(sb3));
                    return true;
                }
                int iIntValue = 0;
                if (activity instanceof IMainActivity) {
                    String pagerNameByIndex2 = null;
                    if (!ToolVideoRecordFragmentOpti.enable()) {
                        IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
                        if (orDefault$default != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null) {
                            boolValueOf = Boolean.valueOf(iRecordPageFragmentServiceRecordPageFragmentService.isRecordActivity(activity));
                        } else {
                            boolValueOf = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            this.LIZ = "record";
                            String str3 = BasePageService.s;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("mainFirstJudge:");
                            sb4.append(this.LIZ);
                            C1102220egD.LIZJ(str3, StringBuilderCache.release(sb4));
                            return true;
                        }
                    }
                    BasePageService basePageService = this.LIZJ;
                    AbstractC21647719h2 abstractC21647719h2 = basePageService.f;
                    if (abstractC21647719h2 != null) {
                        Integer num = basePageService.i;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        pagerNameByIndex = abstractC21647719h2.getPagerNameByIndex(iIntValue);
                    } else {
                        pagerNameByIndex = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(pagerNameByIndex, "page_feed");
                    String str4 = BasePageService.s;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("is current feed page: ");
                    sb5.append(zAreEqual);
                    C1102220egD.LIZJ(str4, StringBuilderCache.release(sb5));
                    if (zAreEqual) {
                        String str5 = this.LIZJ.h;
                        switch (str5.hashCode()) {
                            case -1996153217:
                                if (str5.equals("NEARBY")) {
                                    this.LIZ = "nearby";
                                    break;
                                }
                                break;
                            case -1382453013:
                                if (str5.equals("NOTIFICATION")) {
                                    this.LIZ = "message";
                                    break;
                                }
                                break;
                            case -632060943:
                                if (str5.equals("THEATER")) {
                                    this.LIZ = "theater";
                                    break;
                                }
                                break;
                            case -572154146:
                                if (str5.equals("LEGOU_TASK_PAGE")) {
                                    this.LIZ = "legouTaskPage";
                                    break;
                                }
                                break;
                            case -547082767:
                                if (str5.equals("LUCKY_BAG")) {
                                    this.LIZ = "luckyBag";
                                    break;
                                }
                                break;
                            case 2223327:
                                if (str5.equals("HOME")) {
                                    this.LIZ = "homepage";
                                    break;
                                }
                                break;
                            case 2358804:
                                if (str5.equals("MALL")) {
                                    this.LIZ = "shoppingMall";
                                    break;
                                }
                                break;
                            case 2614219:
                                if (str5.equals("USER")) {
                                    this.LIZ = "self";
                                    break;
                                }
                                break;
                            case 1496902551:
                                if (str5.equals("SHOPPING_CART")) {
                                    this.LIZ = "shoppingCart";
                                    break;
                                }
                                break;
                            case 1570034309:
                                if (str5.equals("FAMILIAR")) {
                                    this.LIZ = "friend";
                                    break;
                                }
                                break;
                        }
                    } else {
                        BasePageService basePageService2 = this.LIZJ;
                        Integer num2 = basePageService2.i;
                        if (num2 != null) {
                            int iIntValue2 = num2.intValue();
                            AbstractC21647719h2 abstractC21647719h22 = basePageService2.f;
                            if (abstractC21647719h22 != null) {
                                pagerNameByIndex2 = abstractC21647719h22.getPagerNameByIndex(iIntValue2);
                            }
                        }
                        if (Intrinsics.areEqual(pagerNameByIndex2, "page_profile")) {
                            this.LIZ = "personal";
                        } else if (Intrinsics.areEqual(pagerNameByIndex2, "page_side_bar")) {
                            this.LIZ = "side_bar";
                        } else {
                            if (pagerNameByIndex2 == null) {
                                pagerNameByIndex2 = "other";
                            }
                            this.LIZ = pagerNameByIndex2;
                        }
                    }
                    C1102220egD.LIZJ(str4, "mainFirstJudge:" + this.LIZ);
                    return true;
                }
                if (activity instanceof AnonymousClass1463) {
                    if (activity instanceof InterfaceC1129310fNu) {
                        this.LIZ = "playlet";
                    } else if (activity instanceof InterfaceC1135470fXq) {
                        this.LIZ = "playlet_center";
                    } else if (activity instanceof FragmentActivity) {
                        AbstractC21647719h2.w.getClass();
                        if (C565630M0g.LIZ((FragmentActivity) activity).isCurrentPager("page_feed")) {
                            this.LIZ = "detail";
                        } else {
                            this.LIZ = "personal";
                        }
                    } else {
                        this.LIZ = "detail";
                    }
                    String str6 = BasePageService.s;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("mainFirstJudge:");
                    sb6.append(this.LIZ);
                    C1102220egD.LIZJ(str6, StringBuilderCache.release(sb6));
                    return true;
                }
                if (activity instanceof InterfaceC1977607i7) {
                    this.LIZ = "landscapeVideo";
                    String str7 = BasePageService.s;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("mainFirstJudge:");
                    sb7.append(this.LIZ);
                    C1102220egD.LIZJ(str7, StringBuilderCache.release(sb7));
                    return true;
                }
                if (activity instanceof DYLoginActivity) {
                    this.LIZ = "login";
                    String str8 = BasePageService.s;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("mainFirstJudge:");
                    sb8.append(this.LIZ);
                    C1102220egD.LIZJ(str8, StringBuilderCache.release(sb8));
                    return true;
                }
                if (activity instanceof InterfaceC1181330gjo) {
                    this.LIZ = "search";
                    String str9 = BasePageService.s;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("mainFirstJudge:");
                    sb9.append(this.LIZ);
                    C1102220egD.LIZJ(str9, StringBuilderCache.release(sb9));
                    return true;
                }
                if (activity instanceof InterfaceC1003830c7W) {
                    this.LIZ = "groupbuy";
                    return true;
                }
                if (!(activity instanceof InterfaceC20520815Bj)) {
                    return false;
                }
                this.LIZ = "live_inner_flow";
                return true;
            }
        };
        AbstractC1128060fLt abstractC1128060fLt2 = new AbstractC1128060fLt() { // from class: X.0fLv
            public final String LIZ = "homepage";
            public String LIZIZ = "recommend";
            public final int LIZJ = 100;

            @Override // X.AbstractC1128060fLt
            public final void LIZIZ() {
            }

            @Override // X.AbstractC1128060fLt
            public final String LIZJ() {
                return this.LIZ;
            }

            @Override // X.AbstractC1128060fLt
            public final int LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.AbstractC1128060fLt
            public final String LJ() {
                return this.LIZIZ;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
            /* JADX WARN: Type inference failed for: r0v12, types: [X.1BKR] */
            /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.playlet.service.IPlayletTabService] */
            /* JADX WARN: Type inference failed for: r3v13 */
            /* JADX WARN: Type inference failed for: r3v14 */
            /* JADX WARN: Type inference failed for: r3v2, types: [androidx.fragment.app.Fragment] */
            @Override // X.AbstractC1128060fLt
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(android.app.Activity r11) {
                /*
                    Method dump skipped, instructions count: 642
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1128080fLv.LIZ(android.app.Activity):boolean");
            }
        };
        AbstractC1128060fLt abstractC1128060fLt3 = new AbstractC1128060fLt() { // from class: X.0fLr
            public final String LIZ = "search";
            public String LIZIZ = "";
            public final int LIZJ = 100;

            @Override // X.AbstractC1128060fLt
            public final void LIZIZ() {
            }

            @Override // X.AbstractC1128060fLt
            public final String LIZJ() {
                return this.LIZ;
            }

            @Override // X.AbstractC1128060fLt
            public final int LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.AbstractC1128060fLt
            public final String LJ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC1128060fLt
            public final boolean LIZ(Activity activity) {
                if (activity instanceof InterfaceC1181330gjo) {
                    String str2 = this.LIZLLL.n;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    this.LIZIZ = str2;
                    String str3 = BasePageService.s;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("search judge:");
                    sb3.append(this.LIZIZ);
                    C1102220egD.LIZJ(str3, StringBuilderCache.release(sb3));
                    return true;
                }
                return false;
            }
        };
        AbstractC1128060fLt abstractC1128060fLt4 = new AbstractC1128060fLt() { // from class: X.0fLs
            public final String LIZ = "groupbuy";
            public String LIZIZ = "";
            public final int LIZJ = 100;

            @Override // X.AbstractC1128060fLt
            public final void LIZIZ() {
            }

            @Override // X.AbstractC1128060fLt
            public final String LIZJ() {
                return this.LIZ;
            }

            @Override // X.AbstractC1128060fLt
            public final int LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.AbstractC1128060fLt
            public final String LJ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC1128060fLt
            public final boolean LIZ(Activity activity) {
                if (activity instanceof InterfaceC1003830c7W) {
                    this.LIZIZ = "nearby_groupbuy_idpt";
                    String str2 = BasePageService.s;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("nearby_groupbuy judge:");
                    sb3.append(this.LIZIZ);
                    C1102220egD.LIZJ(str2, StringBuilderCache.release(sb3));
                    return true;
                }
                return false;
            }
        };
        LJ(abstractC1128060fLt);
        LJ(abstractC1128060fLt2);
        LJ(abstractC1128060fLt3);
        LJ(abstractC1128060fLt4);
        LIZJ();
        C1102220egD.LIZJ(str, "init judge");
        LJFF();
    }

    public final void LIZJ() {
        FragmentActivity fragmentActivity;
        Integer numValueOf;
        String strSc;
        ActivityResultCaller activityResultCallerSl1;
        String str = s;
        C1102220egD.LIZJ(str, "initForMainPageCreate");
        if (this.e != null) {
            C1102220egD.LIZJ(str, "mainPageFragment not destory");
            return;
        }
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            this.e = fragmentActivity;
            AbstractC21647719h2.w.getClass();
            this.f = C565630M0g.LIZ(fragmentActivity);
            this.g = C0M1D.LIZ(fragmentActivity);
            AbstractC21647719h2 abstractC21647719h2 = this.f;
            if (abstractC21647719h2 != null) {
                numValueOf = Integer.valueOf(abstractC21647719h2.Zk1());
            } else {
                numValueOf = null;
            }
            this.i = numValueOf;
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                fragmentActivity.getLifecycle().addObserver(this);
            } else {
                C1039703vE.LIZ.getClass();
                Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
                if (obj == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inject not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                }
                if (!(obj instanceof InterfaceC1107450eoe)) {
                    obj = null;
                }
                InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
                if (interfaceC1107450eoe != null) {
                    interfaceC1107450eoe.LIZJ(0L, new ALambdaS537S0200000_12(fragmentActivity, this, 104));
                }
            }
            C1BQH c1bqh = this.g;
            if (c1bqh != null) {
                c1bqh.x7(new InterfaceC2209471BSs() { // from class: X.0fLq
                    public final void LIZ(String str2, String str3, boolean z, boolean z2) {
                        String strSc2;
                        BasePageService basePageService = this.a;
                        C1BQH c1bqh2 = basePageService.g;
                        if (c1bqh2 == null || (strSc2 = c1bqh2.sc()) == null) {
                            strSc2 = "HOME";
                        }
                        basePageService.h = strSc2;
                        if ("HOME".equals(this.a.h)) {
                            this.a.f14055m = true;
                        }
                        String str4 = BasePageService.s;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("called in tab change manager, current bottomTab is: ");
                        sb2.append(this.a.h);
                        C1102220egD.LIZJ(str4, StringBuilderCache.release(sb2));
                        this.a.LJFF();
                    }

                    @Override // X.InterfaceC2209471BSs
                    public final void LJJLJLI(String str2, String str3, boolean z, boolean z2, Bundle bundle) {
                        LIZ(str2, str3, z, z2);
                    }
                });
            }
            AbstractC21647719h2 abstractC21647719h22 = this.f;
            if (abstractC21647719h22 != null) {
                abstractC21647719h22.ul1(fragmentActivity, new AObjectS163S0100000_25(this, 37));
            }
            C1BQH c1bqh2 = this.g;
            if (c1bqh2 == null || (strSc = c1bqh2.sc()) == null) {
                strSc = "HOME";
            }
            this.h = strSc;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set bottomTab when init:");
            sb2.append(this.h);
            C1102220egD.LIZJ(str, StringBuilderCache.release(sb2));
            AbstractC21647719h2 abstractC21647719h23 = this.f;
            if (abstractC21647719h23 != null && (activityResultCallerSl1 = abstractC21647719h23.Sl1(false)) != null) {
                if (activityResultCallerSl1 instanceof InterfaceC994480bsR) {
                    this.j = ((InterfaceC994480bsR) activityResultCallerSl1).f1();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setTopPage when init:");
                    sb3.append(this.j);
                    C1102220egD.LIZJ(str, StringBuilderCache.release(sb3));
                } else {
                    C1102220egD.LIZJ(str, "setTopPage when init: is not IFragmentProperty");
                }
            } else {
                MapModeKtxKt.runOnUiThread(ThreadUtils.LIZ, 100L, new ALambdaS856S0100000_25(this, 447));
            }
            AbstractC21647719h2 abstractC21647719h24 = this.f;
            if (abstractC21647719h24 != null) {
                abstractC21647719h24.Cl1(fragmentActivity, new AObjectS163S0100000_25(this, 38));
            }
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0fLn
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Activity currentActivity;
                        Activity currentActivity2;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        String str2 = BasePageService.s;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("call in ITabChangeListener:");
                        sb4.append(otherTabChangeInfo.LIZJ);
                        C1102220egD.LIZJ(str2, StringBuilderCache.release(sb4));
                        if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                            Object obj2 = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
                            if (obj2 == null) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("getService not found: ");
                                sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class).getQualifiedName());
                                C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb5));
                            }
                            if (!(obj2 instanceof InterfaceC1127930fLg)) {
                                obj2 = null;
                            }
                            InterfaceC1127930fLg interfaceC1127930fLg = (InterfaceC1127930fLg) obj2;
                            if (interfaceC1127930fLg != null) {
                                currentActivity2 = interfaceC1127930fLg.getCurrentActivity();
                            } else {
                                currentActivity2 = null;
                            }
                            this.a.LIZLLL(new C1127460fKv("homepage", "recommend", (String) null, (WeakReference<Activity>) new WeakReference(currentActivity2)));
                            return;
                        }
                        if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                            return;
                        }
                        Object obj3 = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
                        if (obj3 == null) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("getService not found: ");
                            sb6.append(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class).getQualifiedName());
                            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb6));
                        }
                        if (!(obj3 instanceof InterfaceC1127930fLg)) {
                            obj3 = null;
                        }
                        InterfaceC1127930fLg interfaceC1127930fLg2 = (InterfaceC1127930fLg) obj3;
                        if (interfaceC1127930fLg2 != null) {
                            currentActivity = interfaceC1127930fLg2.getCurrentActivity();
                        } else {
                            currentActivity = null;
                        }
                        this.a.LIZLLL(new C1127460fKv("homepage", "recommend_c2", (String) null, (WeakReference<Activity>) new WeakReference(currentActivity)));
                    }
                }, "homepage_hot_container");
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        C1102220egD.LIZJ(str, "getMainActivity null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008d, code lost:
    
        if (r4 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        r6 = r4.getClass().getSimpleName();
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012d A[PHI: r6
      0x012d: PHI (r6v4 java.lang.String) = 
      (r6v0 java.lang.String)
      (r6v2 java.lang.String)
      (r6v2 java.lang.String)
      (r6v5 java.lang.String)
      (r6v7 java.lang.String)
     binds: [B:50:0x012c, B:27:0x00a1, B:58:0x012d, B:25:0x0097, B:23:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant.atom.impl.BasePageService.LJFF():void");
    }

    @Override // X.InterfaceC1128070fLu
    public final void LIZ(InterfaceC1128020fLp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
        LJI();
    }

    @Override // X.InterfaceC1128070fLu
    public final void LIZIZ(InterfaceC1128020fLp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
    }

    @Subscribe
    public final void onSerachTabChange(C1128280fMF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        this.n = str;
        String str2 = s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onenter SearchTab ");
        sb.append(str);
        C1102220egD.LIZJ(str2, StringBuilderCache.release(sb));
        LJFF();
    }

    public final void LIZLLL(C1127460fKv scene) {
        String simpleName;
        WeakReference<Activity> weakReference;
        Activity activity;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = this.a;
        this.a = scene;
        String str = s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSceneChange old scene is ");
        sb.append(this.b);
        sb.append(",new scene is:");
        sb.append(this.a);
        sb.append(",currentActivity is ");
        C1127460fKv c1127460fKv = this.a;
        if (c1127460fKv != null && (weakReference = c1127460fKv.LIZLLL) != null && (activity = weakReference.get()) != null) {
            simpleName = activity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSceneChange:");
        sb2.append(scene);
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb2));
        Iterator<InterfaceC1128020fLp> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ(scene, this.b);
        }
    }

    public final void LJ(AbstractC1128060fLt judger) {
        Intrinsics.checkNotNullParameter(judger, "judger");
        LJI();
        if (this.c.containsKey(judger.LIZJ())) {
            ArrayList<AbstractC1128060fLt> arrayList = this.c.get(judger.LIZJ());
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (arrayList.get(i).LIZLLL() < judger.LIZLLL()) {
                        arrayList.add(i, judger);
                        return;
                    } else {
                        if (i == arrayList.size() - 1) {
                            arrayList.add(judger);
                        }
                    }
                }
                return;
            }
            return;
        }
        ArrayList<AbstractC1128060fLt> arrayList2 = new ArrayList<>();
        arrayList2.add(judger);
        this.c.put(judger.LIZJ(), arrayList2);
    }

    @Subscribe
    public final void onEnterRecordFragment(C1232410i4C event) {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = s;
        C1102220egD.LIZJ(str, "onEnterRecordFragment");
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) mainActivity) != null && !this.p.get()) {
            LiveData<Boolean> liveDataVideoRecordFragmentState = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recordPageFragmentService().videoRecordFragmentState();
            if (liveDataVideoRecordFragmentState != null) {
                C1102220egD.LIZJ(str, "recordPageFragmentService not null");
                this.p.set(true);
                liveDataVideoRecordFragmentState.observe(componentActivity, new C513680JyV(new ALambdaS909S0100000_25(this, 280)));
            } else {
                C1102220egD.LIZJ(str, "recordPageFragmentService is null");
            }
        }
        LJFF();
    }
}
