package com.ss.android.ugc.pendant_base.normalize.component;

import X.AbstractC1130440fPj;
import X.C1010403qV;
import X.C1126400fJD;
import X.C1126490fJM;
import X.C1127330fKi;
import X.C1127350fKk;
import X.C1132100fSP;
import X.C1132440fSx;
import X.C1132830fTa;
import X.C1132840fTb;
import X.C1132900fTh;
import X.C1132930fTk;
import X.C1132940fTl;
import X.C1132950fTm;
import X.C1132960fTn;
import X.C1132970fTo;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133010fTs;
import X.C1133100fU1;
import X.C1133120fU3;
import X.C1133130fU4;
import X.C1133210fUC;
import X.C1133220fUD;
import X.C1134430fWA;
import X.C1135130fXI;
import X.C1516505pw;
import X.C779860Ubl;
import X.InterfaceC1130140fPF;
import X.InterfaceC1131950fSA;
import X.InterfaceC1132130fSS;
import X.InterfaceC1132230fSc;
import X.InterfaceC1132550fT8;
import X.InterfaceC1132560fT9;
import X.InterfaceC1133180fU9;
import X.InterfaceC1133260fUH;
import X.InterfaceC1133320fUN;
import X.InterfaceC1133380fUT;
import X.InterfaceC1133390fUU;
import X.InterfaceC1134120fVf;
import X.InterfaceC1136760fZv;
import X.ViewOnClickListenerC1127090fKK;
import X.ViewOnClickListenerC1127110fKM;
import Y.AConsumerS112S0100000_25;
import Y.AObserverS255S0100000_25;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.GoldConstants$PendantBizType;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$BubbleBizType;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$ClickLandingType;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$Mob$BarType;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$PendantClickArea;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import com.ss.android.ugc.pendant_base.presenter.RedPacketComponent;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS43S0310000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class NormalizedPendantAdapter extends AbsBlockComponent<AbstractC1130440fPj> implements InterfaceC1132230fSc {
    public C1132990fTq c;
    public final Set<String> d;
    public final Set<String> e;
    public final NormalizedExtendComponent f;
    public final NormalizedExtendComponent g;
    public final C1132840fTb h;
    public final Lazy i;
    public final TransmitHandler j;
    public Disposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public AObserverS255S0100000_25 f14059m;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "normalized_pendant_manager";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return null;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    @Override // X.InterfaceC1132230fSc
    public final C1132990fTq LLLZI() {
        return this.c;
    }

    @Override // X.InterfaceC1132230fSc
    public final void LLLIIIIL() {
        LLZZZIL(null, null);
    }

    public final InterfaceC1133180fU9 LLZLLLL() {
        return (InterfaceC1133180fU9) this.i.getValue();
    }

    @Override // X.InterfaceC1132230fSc
    public final void LIZ() {
        this.b = false;
        NormalizedExtendComponent normalizedExtendComponent = this.g;
        normalizedExtendComponent.b = false;
        normalizedExtendComponent.LLI(null, null);
        LLZZLLIL();
        a();
        LLFII();
    }

    @Override // X.InterfaceC1132230fSc
    public final void LJJI() {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1134120fVf.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1134120fVf) it.next()).LJJI();
            }
        }
    }

    @Override // X.InterfaceC1132230fSc
    public final void LJJIFFI() {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1134120fVf.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1134120fVf) it.next()).LJJIFFI();
            }
        }
    }

    @Override // X.InterfaceC1132230fSc
    public final void LJJIIJ() {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1132560fT9.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1132560fT9) it.next()).LJJIIJ();
            }
        }
    }

    @Override // X.InterfaceC1132230fSc
    public final void LJJIIZ() {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1132560fT9.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1132560fT9) it.next()).LJJIIZ();
            }
        }
    }

    public final boolean LJLLL() {
        if (!this.f.LJLLL() && !this.g.LJLLL()) {
            return false;
        }
        return true;
    }

    public final void LLLLLL() {
        Iterator<String> it = this.e.iterator();
        while (it.hasNext()) {
            LLI(it.next(), null);
        }
        this.e.clear();
    }

    public final void LLZZLLIL() {
        if (!this.g.LJLLL() && this.b) {
            this.f.enable();
            return;
        }
        NormalizedExtendComponent normalizedExtendComponent = this.f;
        normalizedExtendComponent.b = false;
        normalizedExtendComponent.LLI(null, null);
    }

    @Override // X.InterfaceC1132230fSc
    public final void enable() {
        this.b = true;
        this.g.enable();
        LLZZLLIL();
        a();
        LLFII();
    }

    public final float LLZZ() {
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.pendantScale() > 1.0f) {
            IUgLargeFontService iUgLargeFontServiceLIZ2 = UgLargeFontServiceDefaultImpl.LIZ();
            if (iUgLargeFontServiceLIZ2 == null) {
                return 1.0f;
            }
            return iUgLargeFontServiceLIZ2.pendantScale();
        }
        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS == null || !interfaceC1132130fSS.LLIIIZ()) {
            return 1.0f;
        }
        return 1.1666666f;
    }

    public final void a() {
        InterfaceC1133180fU9 interfaceC1133180fU9LLZLLLL;
        if (!LJLLL() && this.b) {
            this.h.enable();
        } else {
            C1132840fTb c1132840fTb = this.h;
            c1132840fTb.b = false;
            c1132840fTb.LJIJI(null);
        }
        NormalizedExtendData normalizedExtendData = this.f.d;
        if ((normalizedExtendData != null && normalizedExtendData.LIZIZ()) || (interfaceC1133180fU9LLZLLLL = LLZLLLL()) == null) {
            return;
        }
        interfaceC1133180fU9LLZLLLL.LLJJ(false, true);
    }

    @Override // X.InterfaceC1132230fSc
    public final void LLFII() {
        boolean z;
        int i;
        String strCurrentShowTab;
        InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) this.a.LJJ(InterfaceC1132550fT8.class);
        if (interfaceC1132550fT8 != null && interfaceC1132550fT8.getRealStayOnRight()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 8388613;
        } else {
            i = 8388611;
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LIZ() && C2RecommendFeedNewEntryExp.LJFF() && C2RecommendNewEntryLongPressDragExp.LIZJ() && C1516505pw.LIZ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container")) {
                i = 8388611;
            }
        }
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.isShowAlienationPendant()) {
            i = 8388611;
        }
        if (this.b) {
            InterfaceC1133180fU9 interfaceC1133180fU9LLZLLLL = LLZLLLL();
            if (interfaceC1133180fU9LLZLLLL != null) {
                interfaceC1133180fU9LLZLLLL.LIZIZ(i);
            }
        } else {
            InterfaceC1133180fU9 interfaceC1133180fU9LLZLLLL2 = LLZLLLL();
            if (interfaceC1133180fU9LLZLLLL2 != null) {
                interfaceC1133180fU9LLZLLLL2.LIZIZ(8388611);
            }
        }
        this.f.LIZIZ(i);
        this.g.LIZIZ(i);
    }

    @Override // X.InterfaceC1132230fSc
    public final void LJIJI(String str) {
        this.h.LJIJI(str);
    }

    public static boolean h(C1132990fTq c1132990fTq) {
        String strLJIIIZ;
        C1132970fTo c1132970fToLJFF;
        if (c1132990fTq != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null) {
            strLJIIIZ = c1132970fToLJFF.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        return Intrinsics.areEqual(strLJIIIZ, "playlet");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalizedPendantAdapter(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.d = new LinkedHashSet();
        this.e = new LinkedHashSet();
        this.f = new NormalizedExtendComponent(this.a, "normalized_extend");
        this.g = new NormalizedExtendComponent(this.a, "bubble_normalized_extend");
        this.h = new C1132840fTb(this.a, "normalized_capsule");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 462));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NormalizedPendantAdapter_<init>_handler");
        this.j = transmitHandler;
    }

    public final void c(final C1132990fTq c1132990fTq) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleExtendWithListener, isShowExtend = ");
        sb.append(LJLLL());
        ALog.i("NormalizedPendantAdapter", StringBuilderCache.release(sb));
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIILIIL.set(false);
        C1134430fWA.LJIILJJIL.set(false);
        if (LJLLL()) {
            LLI(null, null);
        }
        if (h(c1132990fTq)) {
            return;
        }
        b(c1132990fTq, new InterfaceC1133390fUU() { // from class: X.0fUP
            @Override // X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC1133320fUN
            public final void LJFF(int i) {
            }

            @Override // X.InterfaceC1133390fUU
            public final void LIZ() {
                this.LIZ.LLZZZZ(c1132990fTq);
            }

            @Override // X.InterfaceC1133320fUN
            public final void onFailed() {
                this.LIZ.LLZZZZ(c1132990fTq);
            }

            @Override // X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LIZLLL() {
                final NormalizedPendantAdapter normalizedPendantAdapter = this.LIZ;
                final C1132990fTq c1132990fTq2 = c1132990fTq;
                return new C1010403qV() { // from class: X.0fUQ
                    @Override // X.C1010403qV, X.InterfaceC1133320fUN
                    public final void onFailed() {
                        normalizedPendantAdapter.LLZZZZ(c1132990fTq2);
                    }

                    @Override // X.C1010403qV, X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z) {
                        normalizedPendantAdapter.LLZZZZ(c1132990fTq2);
                    }
                };
            }

            @Override // X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LJ() {
                final NormalizedPendantAdapter normalizedPendantAdapter = this.LIZ;
                final C1132990fTq c1132990fTq2 = c1132990fTq;
                return new C1010403qV() { // from class: X.0fUR
                    @Override // X.C1010403qV, X.InterfaceC1133320fUN
                    public final void onFailed() {
                        normalizedPendantAdapter.LLZZZZ(c1132990fTq2);
                    }
                };
            }

            @Override // X.InterfaceC1133320fUN
            public final void LIZJ(boolean z) {
                this.LIZ.LLZZZZ(c1132990fTq);
            }
        });
    }

    public final void d(C1132990fTq c1132990fTq) {
        String strLIZIZ;
        InterfaceC1133260fUH interfaceC1133260fUH;
        C1133000fTr c1133000fTrLJ;
        C1133100fU1 c1133100fU1LIZ;
        DylitePendantIcon dylitePendantIconLIZJ;
        C1133000fTr c1133000fTrLJ2;
        if (FloatViewActiveStatusManager.a.LJJIJL()) {
            String strLJFF = null;
            if (c1132990fTq != null && (c1133000fTrLJ2 = c1132990fTq.LJ()) != null) {
                strLIZIZ = c1133000fTrLJ2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!Intrinsics.areEqual(strLIZIZ, GoldConstants$PendantBizType.UN_ACTIVATE.getType())) {
                InterfaceC1131950fSA interfaceC1131950fSA = (InterfaceC1131950fSA) this.a.query(InterfaceC1131950fSA.class);
                if ((interfaceC1131950fSA != null && interfaceC1131950fSA.LLF()) || (interfaceC1133260fUH = (InterfaceC1133260fUH) this.a.LJJ(InterfaceC1133260fUH.class)) == null) {
                    return;
                }
                if (c1132990fTq != null && (c1133000fTrLJ = c1132990fTq.LJ()) != null && (c1133100fU1LIZ = c1133000fTrLJ.LIZ()) != null && (dylitePendantIconLIZJ = c1133100fU1LIZ.LIZJ()) != null) {
                    strLJFF = dylitePendantIconLIZJ.LJFF();
                }
                interfaceC1133260fUH.LLLLLZ(strLJFF);
            }
        }
    }

    public final boolean g(C1132990fTq c1132990fTq) {
        String strLJIIIIZZ;
        C1133210fUC c1133210fUC = null;
        if (c1132990fTq != null) {
            strLJIIIIZZ = c1132990fTq.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIIZZ, "newbie_long_node_video")) {
            C1133220fUD c1133220fUDLIZLLL = C1132830fTa.LIZLLL(c1132990fTq);
            if (c1133220fUDLIZLLL != null && c1133220fUDLIZLLL.LIZ != null) {
                C1133220fUD c1133220fUDLIZLLL2 = C1132830fTa.LIZLLL(c1132990fTq);
                if (c1133220fUDLIZLLL2 != null) {
                    c1133210fUC = c1133220fUDLIZLLL2.LIZ;
                }
                Intrinsics.checkNotNull(c1133210fUC);
                ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25(this, c1132990fTq, 78);
                if (c1133210fUC.LIZ != null) {
                    String str = c1133210fUC.LIZ;
                    Intrinsics.checkNotNull(str);
                    new LottieFileManager("normalized_guide_lottie", str, c1133210fUC.LIZIZ()).LJIIJ(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS498S0200000_25);
                    return true;
                }
                aLambdaS498S0200000_25.invoke(Boolean.TRUE);
                return true;
            }
            LLZ(c1132990fTq);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // X.InterfaceC1132230fSc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(X.C1127330fKi r6) {
        /*
            r5 = this;
            r4 = 1
            r3 = 0
            if (r6 == 0) goto L4a
            X.0fTb r0 = r5.h
            X.0fKi r0 = r0.e
            if (r0 == 0) goto Lb3
            java.lang.String r1 = r0.LIZIZ
        Lc:
            java.lang.String r0 = r6.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L21
            X.0fWA r0 = X.C1134430fWA.LIZ
            r0.getClass()
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C1134430fWA.LJIILLIIL
            boolean r0 = r0.get()
            if (r0 == 0) goto L4a
        L21:
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = r6.LIZIZ
            java.lang.String r0 = "activity_name"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r3] = r0
            com.ss.android.ugc.pendant.normalize.NormalizedConstants$Mob$BarType r0 = com.ss.android.ugc.pendant.normalize.NormalizedConstants$Mob$BarType.CAPSULE
            java.lang.String r1 = r0.getType()
            java.lang.String r0 = "bar_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r4] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r2)
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.LIZLLL
            if (r0 == 0) goto L47
            r1.putAll(r0)
        L47:
            X.C1132100fSP.LJIIIZ(r1)
        L4a:
            X.0fK1 r0 = com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService r0 = com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl.LIZ()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto Lb0
            float r0 = r0.pendantScale()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lb0
            if (r6 == 0) goto L7f
            X.0fKk r1 = r6.LIZ
            if (r1 == 0) goto L69
            r0 = 42
            r1.LJ = r0
        L69:
            X.0fKk r1 = r6.LIZ
            if (r1 == 0) goto L7f
            com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService r0 = com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl.LIZ()
            if (r0 == 0) goto Lad
            float r0 = r0.pendantScale()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lad
            r0 = 79
        L7d:
            r1.LJIIJ = r0
        L7f:
            X.0fTb r0 = r5.h
            float r3 = r5.LLZZ()
            r0.f = r3
            java.util.List r0 = r0.LLLLLIL()
            if (r0 == 0) goto Lb6
            java.util.Iterator r2 = r0.iterator()
        L91:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r1 = r2.next()
            X.0fU5 r1 = (X.C1133140fU5) r1
            float r0 = r1.d
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L91
            r1.d = r3
            com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView r0 = r1.c
            if (r0 == 0) goto L91
            r0.setPendantSizeScale(r3)
            goto L91
        Lad:
            r0 = 72
            goto L7d
        Lb0:
            if (r6 == 0) goto L7f
            goto L69
        Lb3:
            r1 = 0
            goto Lc
        Lb6:
            X.0fTb r0 = r5.h
            r0.LJIILJJIL(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter.LJIILJJIL(X.0fKi):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0101 A[PHI: r2
      0x0101: PHI (r2v2 long) = (r2v1 long), (r2v5 long), (r2v5 long), (r2v5 long) binds: [B:66:0x00fe, B:55:0x00cf, B:57:0x00d5, B:59:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1133610fUq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIII(X.C1133650fUu r10) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter.LLJJIII(X.0fUu):void");
    }

    /* JADX WARN: Type inference failed for: r0v41, types: [T, X.0fVg] */
    public final void LLZ(final C1132990fTq c1132990fTq) {
        C1127350fKk c1127350fKk;
        int iIntValue;
        C1126490fJM c1126490fJM;
        Integer numLIZIZ;
        C1133010fTs c1133010fTsLJI;
        C1132930fTk c1132930fTkLJFF;
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI2;
        C1132930fTk c1132930fTkLJIIIZ;
        C1132960fTn c1132960fTnLIZLLL;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (C1132830fTa.LJI(c1132990fTq, null, true) != null) {
            objectRef.element = new InterfaceC1133380fUT() { // from class: X.0fVg
                @Override // X.InterfaceC1133320fUN
                public final void LIZIZ(boolean z) {
                }

                @Override // X.InterfaceC1133320fUN
                public final void LIZJ(boolean z) {
                }

                @Override // X.InterfaceC1133380fUT
                public final InterfaceC1133320fUN LIZLLL() {
                    return null;
                }

                @Override // X.InterfaceC1133380fUT
                public final InterfaceC1133320fUN LJ() {
                    return null;
                }

                @Override // X.InterfaceC1133320fUN
                public final void LJFF(int i) {
                }

                @Override // X.InterfaceC1133320fUN
                public final void onFailed() {
                }
            };
        }
        C1132960fTn c1132960fTnLIZLLL2 = c1132990fTq.LIZLLL();
        if (c1132960fTnLIZLLL2 != null && (c1132930fTkLJIIIZ = c1132960fTnLIZLLL2.LJIIIZ()) != null && c1132930fTkLJIIIZ.LJI() != null && (c1132960fTnLIZLLL = c1132990fTq.LIZLLL()) != null) {
            c1132960fTnLIZLLL.LJIILIIL(1);
        }
        C1132970fTo c1132970fToLJFF2 = c1132990fTq.LJFF();
        if (c1132970fToLJFF2 != null && (c1133010fTsLJI = c1132970fToLJFF2.LJI()) != null && (c1132930fTkLJFF = c1133010fTsLJI.LJFF()) != null && c1132930fTkLJFF.LJI() != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null && (c1133010fTsLJI2 = c1132970fToLJFF.LJI()) != null) {
            c1133010fTsLJI2.LJIIIIZZ(1);
        }
        ALambdaS299S0300000_25 aLambdaS299S0300000_25 = new ALambdaS299S0300000_25(c1132990fTq, (C1132990fTq) this, (NormalizedPendantAdapter) objectRef, (Ref.ObjectRef<InterfaceC1133380fUT>) 17);
        ALog.i("NormalizedPendantAdapter", "handleNewPreCapsule");
        C1127330fKi c1127330fKiLJ = C1132830fTa.LJ(c1132990fTq, null, true);
        if (c1127330fKiLJ != null && (c1127350fKk = c1127330fKiLJ.LIZ) != null && c1127350fKk.LIZJ != null) {
            LJIILJJIL(c1127330fKiLJ);
            String str = c1127330fKiLJ.LIZIZ;
            this.d.add(str);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", str), TuplesKt.to("bar_type", NormalizedConstants$Mob$BarType.CAPSULE.getType()));
            Map<String, String> map = c1127330fKiLJ.LIZLLL;
            if (map != null) {
                mapMutableMapOf.putAll(map);
            }
            C1132100fSP.LJIIIZ(mapMutableMapOf);
            C1127350fKk c1127350fKk2 = c1127330fKiLJ.LIZ;
            if (c1127350fKk2 != null && (c1126490fJM = c1127350fKk2.LIZLLL) != null && (numLIZIZ = c1126490fJM.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 5000;
            }
            this.k = Observable.timer(iIntValue / 1000, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS248S0300000_25(this, (NormalizedPendantAdapter) c1127330fKiLJ, (C1127330fKi) aLambdaS299S0300000_25, (Function0<Unit>) 22), 159), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(660), 159));
        } else {
            aLambdaS299S0300000_25.invoke();
        }
        ALog.i("NormalizedPendantAdapter", "123dealLongNodeVideoLogic");
        InterfaceC1133180fU9 interfaceC1133180fU9LLZLLLL = LLZLLLL();
        if (interfaceC1133180fU9LLZLLLL != null) {
            interfaceC1133180fU9LLZLLLL.LJIJJ(C1132830fTa.LIZLLL(c1132990fTq));
        }
        ThreadUtils.LIZJ(750L, new Runnable() { // from class: X.0fTf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1133020fTt c1133020fTtLJFF;
                List<C1133140fU5> listLLLLLIL;
                C1132930fTk c1132930fTkLJIIIIZZ;
                C1133020fTt c1133020fTtLJ;
                C1133020fTt c1133020fTtLJFF2;
                InterfaceC1133180fU9 interfaceC1133180fU9LLZLLLL2 = this.a.LLZLLLL();
                if (interfaceC1133180fU9LLZLLLL2 != null) {
                    C1133000fTr c1133000fTrLJ = c1132990fTq.LJ();
                    if (c1133000fTrLJ != null && (c1133020fTtLJFF2 = c1133000fTrLJ.LJFF()) != null) {
                        c1132930fTkLJIIIIZZ = c1133020fTtLJFF2.LJIIIIZZ();
                    } else {
                        c1132930fTkLJIIIIZZ = null;
                    }
                    C1132960fTn c1132960fTnLIZLLL3 = c1132990fTq.LIZLLL();
                    if (c1132960fTnLIZLLL3 == null || (c1133020fTtLJ = c1132960fTnLIZLLL3.LJII()) == null) {
                        C1132970fTo c1132970fToLJFF3 = c1132990fTq.LJFF();
                        if (c1132970fToLJFF3 != null) {
                            c1133020fTtLJ = c1132970fToLJFF3.LJ();
                        } else {
                            c1133020fTtLJ = null;
                        }
                    }
                    interfaceC1133180fU9LLZLLLL2.LJIILLIIL(true, c1132930fTkLJIIIIZZ, c1133020fTtLJ);
                }
                C1133000fTr c1133000fTrLJ2 = c1132990fTq.LJ();
                if (c1133000fTrLJ2 != null && (c1133020fTtLJFF = c1133000fTrLJ2.LJFF()) != null && c1133020fTtLJFF.LJIIIIZZ() != null && (listLLLLLIL = this.a.h.LLLLLIL()) != null) {
                    Iterator<T> it = listLLLLLIL.iterator();
                    while (it.hasNext()) {
                        PendantCapsuleView pendantCapsuleView = ((C1133140fU5) it.next()).c;
                        if (pendantCapsuleView != null) {
                            pendantCapsuleView.playCoinCollectAnimation();
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, java.lang.Object, java.lang.String] */
    public final void LLZZZZ(final C1132990fTq c1132990fTq) {
        C1132980fTp c1132980fTpLIZJ;
        String strLJ;
        float f;
        int iIntValue;
        C1132900fTh c1132900fThLIZJ;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        long jIntValue;
        C1132950fTm c1132950fTmLIZLLL;
        C1126490fJM c1126490fJMLJFF;
        Integer numLIZJ;
        C1132950fTm c1132950fTmLIZLLL2;
        Integer numLIZJ2;
        C1132950fTm c1132950fTmLIZLLL3;
        Integer numLIZ;
        C1132950fTm c1132950fTmLIZLLL4;
        Integer numLJI;
        C1132950fTm c1132950fTmLIZLLL5;
        C1132930fTk c1132930fTkLJIIIIZZ;
        Integer numLJII;
        C1132950fTm c1132950fTmLIZLLL6;
        Integer numLIZ2;
        Map<String, String> mapLJ;
        C1132950fTm c1132950fTmLIZLLL7;
        C1132970fTo c1132970fToLJFF;
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            return;
        }
        AtomicBoolean atomicBoolean = C1134430fWA.LJIILIIL;
        if ((atomicBoolean.get() && c1132990fTq != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null && Intrinsics.areEqual(c1132970fToLJFF.LJIIIIZZ(), Boolean.TRUE)) || atomicBoolean.get() || c1132990fTq == null || (c1132980fTpLIZJ = c1132990fTq.LIZJ()) == null || c1132980fTpLIZJ.LIZLLL() == null) {
            LLZZZIL(c1132990fTq, null);
            return;
        }
        C1132980fTp c1132980fTpLIZJ2 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ2 != null && (c1132950fTmLIZLLL7 = c1132980fTpLIZJ2.LIZLLL()) != null) {
            strLJ = c1132950fTmLIZLLL7.LJ();
        } else {
            strLJ = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
            try {
                ?? OptString = new JSONObject(strLJ).optString("biz_type", "playlet_hand_award");
                Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
                objectRef.element = OptString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pen.nor3.com3.NormalizedPendantAdapter", "handleInterruptCapsule", "java/lang/Throwable", ProfileManager.VERSION);
                C779860Ubl.LIZIZ("NormalizedPendantAdapter", th.getMessage());
            }
        }
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", objectRef.element), TuplesKt.to("bar_type", NormalizedConstants$Mob$BarType.CAPSULE.getType()));
        C1132980fTp c1132980fTpLIZJ3 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ3 != null && (mapLJ = c1132980fTpLIZJ3.LJ()) != null) {
            mapMutableMapOf.putAll(mapLJ);
        }
        C1132980fTp c1132980fTpLIZJ4 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ4 != null && (c1132950fTmLIZLLL6 = c1132980fTpLIZJ4.LIZLLL()) != null && (numLIZ2 = c1132950fTmLIZLLL6.LIZ()) != null && numLIZ2.intValue() > 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        String str = (String) objectRef.element;
        C1132980fTp c1132980fTpLIZJ5 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ5 != null && (numLJII = c1132980fTpLIZJ5.LJII()) != null) {
            iIntValue = numLJII.intValue();
        } else {
            iIntValue = 100;
        }
        C1135130fXI c1135130fXI = C1135130fXI.LJII;
        C1132980fTp c1132980fTpLIZJ6 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ6 != null && (c1132950fTmLIZLLL5 = c1132980fTpLIZJ6.LIZLLL()) != null && (c1132930fTkLJIIIIZZ = c1132950fTmLIZLLL5.LJIIIIZZ()) != null) {
            c1132900fThLIZJ = C1132830fTa.LIZJ(c1132930fTkLJIIIIZZ, false);
        } else {
            c1132900fThLIZJ = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.0fKX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1127220fKX.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC1127220fKX r14, android.view.View r15) {
                /*
                    Method dump skipped, instructions count: 348
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1127220fKX.LIZ(X.0fKX, android.view.View):void");
            }
        };
        C1132980fTp c1132980fTpLIZJ7 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ7 != null && (c1132950fTmLIZLLL4 = c1132980fTpLIZJ7.LIZLLL()) != null && (numLJI = c1132950fTmLIZLLL4.LJI()) != null) {
            iIntValue2 = numLJI.intValue();
        } else {
            iIntValue2 = 36;
        }
        C1132980fTp c1132980fTpLIZJ8 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ8 != null && (c1132950fTmLIZLLL3 = c1132980fTpLIZJ8.LIZLLL()) != null && (numLIZ = c1132950fTmLIZLLL3.LIZ()) != null) {
            iIntValue3 = numLIZ.intValue();
        } else {
            iIntValue3 = -2;
        }
        C1132980fTp c1132980fTpLIZJ9 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ9 != null && (c1132950fTmLIZLLL2 = c1132980fTpLIZJ9.LIZLLL()) != null && (numLIZJ2 = c1132950fTmLIZLLL2.LIZJ()) != null) {
            iIntValue4 = numLIZJ2.intValue();
        } else {
            iIntValue4 = -2;
        }
        C1127330fKi c1127330fKi = new C1127330fKi(new C1127350fKk(c1135130fXI, c1132900fThLIZJ, null, null, iIntValue2, iIntValue4, iIntValue3, 0.0f, f, f, 0, onClickListener, null, 11404), str, iIntValue, (Map<String, String>) mapMutableMapOf);
        this.d.add(objectRef.element);
        LJIILJJIL(c1127330fKi);
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIILJJIL.set(true);
        C1132980fTp c1132980fTpLIZJ10 = c1132990fTq.LIZJ();
        if (c1132980fTpLIZJ10 != null && (c1132950fTmLIZLLL = c1132980fTpLIZJ10.LIZLLL()) != null && (c1126490fJMLJFF = c1132950fTmLIZLLL.LJFF()) != null && (numLIZJ = c1126490fJMLJFF.LIZJ()) != null) {
            jIntValue = numLIZJ.intValue();
        } else {
            jIntValue = 5;
        }
        this.l = Observable.timer(jIntValue, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, c1132990fTq, 77), 159), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(659), 159));
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0193 A[PHI: r0
      0x0193: PHI (r0v41 long) = (r0v40 long), (r0v44 long), (r0v44 long), (r0v44 long) binds: [B:115:0x0190, B:103:0x015e, B:105:0x0164, B:107:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d2  */
    @Override // X.AbstractC1133610fUq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLJ(X.C1133640fUt r14) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter.LJLLJ(X.0fUt):void");
    }

    public static void LLZZJLIL(NormalizedPendantAdapter normalizedPendantAdapter, C1132990fTq c1132990fTq) {
        normalizedPendantAdapter.getClass();
        NormalizedExtendData normalizedExtendDataLIZIZ = C1132830fTa.LIZIZ(c1132990fTq, null, true);
        if (normalizedExtendDataLIZIZ != null) {
            normalizedPendantAdapter.LLLLZLL(normalizedExtendDataLIZIZ, null);
        }
    }

    @Override // X.InterfaceC1132230fSc
    public final void LLI(String str, final InterfaceC1133320fUN interfaceC1133320fUN) {
        this.f.LLI(str, new InterfaceC1133320fUN() { // from class: X.0fUK
            @Override // X.InterfaceC1133320fUN
            public final void LJFF(int i) {
            }

            @Override // X.InterfaceC1133320fUN
            public final void onFailed() {
                this.LIZ.a();
                InterfaceC1133320fUN interfaceC1133320fUN2 = interfaceC1133320fUN;
                if (interfaceC1133320fUN2 != null) {
                    interfaceC1133320fUN2.onFailed();
                }
            }

            @Override // X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z) {
                this.LIZ.a();
                InterfaceC1133320fUN interfaceC1133320fUN2 = interfaceC1133320fUN;
                if (interfaceC1133320fUN2 != null) {
                    interfaceC1133320fUN2.LIZIZ(z);
                }
            }

            @Override // X.InterfaceC1133320fUN
            public final void LIZJ(boolean z) {
                this.LIZ.a();
                InterfaceC1133320fUN interfaceC1133320fUN2 = interfaceC1133320fUN;
                if (interfaceC1133320fUN2 != null) {
                    interfaceC1133320fUN2.LIZJ(z);
                }
            }
        });
    }

    @Override // X.InterfaceC1132230fSc
    public final void LJJJJJL(C1132990fTq c1132990fTq, InterfaceC1133380fUT interfaceC1133380fUT) {
        String strLJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendant, pendant is ");
        if (c1132990fTq != null) {
            strLJIIIIZZ = c1132990fTq.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        sb.append(strLJIIIIZZ);
        C779860Ubl.LIZ("NormalizedPendantAdapter", StringBuilderCache.release(sb));
        this.c = c1132990fTq;
        LLZZJLIL(this, c1132990fTq);
        if (!h(c1132990fTq)) {
            b(c1132990fTq, interfaceC1133380fUT);
        }
        LLZZZIL(c1132990fTq, null);
    }

    @Override // X.InterfaceC1132230fSc
    public final boolean LLLZIL(String str, String str2) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        NormalizedExtendComponent normalizedExtendComponent = this.f;
        NormalizedExtendData normalizedExtendData = normalizedExtendComponent.d;
        if (normalizedExtendData != null) {
            boolValueOf = Boolean.valueOf(normalizedExtendData.LJ("update_newbie", str, str2));
        } else {
            boolValueOf = null;
        }
        NormalizedExtendData normalizedExtendData2 = normalizedExtendComponent.e;
        if (normalizedExtendData2 != null) {
            boolValueOf2 = Boolean.valueOf(normalizedExtendData2.LJ("update_newbie", str, str2));
        } else {
            boolValueOf2 = null;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            normalizedExtendComponent.LLLLZLLLI(null, null);
        }
        if (!Intrinsics.areEqual(boolValueOf, bool) && !Intrinsics.areEqual(boolValueOf2, bool)) {
            return false;
        }
        return true;
    }

    public final C1127330fKi LLZZZIL(C1132990fTq c1132990fTq, View.OnClickListener onClickListener) {
        C1127330fKi c1127330fKiLJ;
        if (c1132990fTq != null) {
            c1127330fKiLJ = C1132830fTa.LJ(c1132990fTq, onClickListener, true);
            if (c1127330fKiLJ != null) {
                this.d.add(c1127330fKiLJ.LIZIZ);
                LJIILJJIL(c1127330fKiLJ);
                return c1127330fKiLJ;
            }
        } else {
            c1127330fKiLJ = null;
        }
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            LJIJI(it.next());
        }
        this.d.clear();
        return c1127330fKiLJ;
    }

    @Override // X.InterfaceC1132230fSc
    public final void LLLLLLL(C1132990fTq c1132990fTq, InterfaceC1133380fUT interfaceC1133380fUT) {
        String strLJIIIIZZ;
        String strLJIIIIZZ2;
        C1132440fSx c1132440fSx;
        String strLJIIIIZZ3;
        if (c1132990fTq != null) {
            strLJIIIIZZ = c1132990fTq.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIIZZ, "newbie_long_node_video")) {
            RedPacketComponent.h = c1132990fTq.LJIIIIZZ();
            InterfaceC1133180fU9 interfaceC1133180fU9LLZLLLL = LLZLLLL();
            if (interfaceC1133180fU9LLZLLLL != null) {
                interfaceC1133180fU9LLZLLLL.enable();
            }
        }
        if (g(c1132990fTq)) {
            return;
        }
        C1132990fTq c1132990fTq2 = this.c;
        if (c1132990fTq2 != null) {
            strLJIIIIZZ2 = c1132990fTq2.LJIIIIZZ();
        } else {
            strLJIIIIZZ2 = null;
        }
        if (Intrinsics.areEqual(strLJIIIIZZ2, "newbie_long_node_video")) {
            LJIJI(null);
            if (c1132990fTq != null) {
                strLJIIIIZZ3 = c1132990fTq.LJIIIIZZ();
            } else {
                strLJIIIIZZ3 = null;
            }
            RedPacketComponent.h = strLJIIIIZZ3;
            InterfaceC1133180fU9 interfaceC1133180fU9LLZLLLL2 = LLZLLLL();
            if (interfaceC1133180fU9LLZLLLL2 != null) {
                interfaceC1133180fU9LLZLLLL2.enable();
            }
        }
        IGoldPendantAbility iGoldPendantAbilityQuery = GoldPendantService.INSTANCE.query(InterfaceC1130140fPF.class);
        if ((iGoldPendantAbilityQuery instanceof C1132440fSx) && (c1132440fSx = (C1132440fSx) iGoldPendantAbilityQuery) != null) {
            c1132440fSx.c = c1132990fTq;
        }
        this.c = c1132990fTq;
        LLZZJLIL(this, c1132990fTq);
        if (!h(c1132990fTq)) {
            b(c1132990fTq, interfaceC1133380fUT);
        }
        LLZZZIL(c1132990fTq, null);
        d(c1132990fTq);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    @Override // X.InterfaceC1132230fSc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLZ(final com.ss.android.ugc.aweme.normalize.NormalizedExtendData r4, final X.InterfaceC1133380fUT r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L47
            boolean r0 = r4.LIZ()
            if (r0 != 0) goto L47
            boolean r0 = r4.LIZIZ()
            if (r0 != 0) goto L47
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = r3.f
            com.ss.android.ugc.aweme.normalize.NormalizedExtendData r0 = r0.d
            if (r0 == 0) goto L45
            java.lang.String r1 = r0.LIZIZ
        L16:
            java.lang.String r0 = r4.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L43
            X.0fWA r0 = X.C1134430fWA.LIZ
            r0.getClass()
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C1134430fWA.LJIILLIIL
            boolean r0 = r0.get()
            if (r0 != 0) goto L43
            r2 = 0
        L2c:
            r3.LLFII()
            float r1 = r3.LLZZ()
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = r3.f
            r0.LJIIJJI(r1)
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r1 = r3.f
            X.0fTe r0 = new X.0fTe
            r0.<init>(r3, r4, r5, r2)
            r1.LLLLZLLLI(r4, r0)
        L42:
            return
        L43:
            r2 = 1
            goto L2c
        L45:
            r1 = 0
            goto L16
        L47:
            if (r5 == 0) goto L42
            r5.onFailed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter.LLLLZ(com.ss.android.ugc.aweme.normalize.NormalizedExtendData, X.0fUT):void");
    }

    @Override // X.InterfaceC1132230fSc
    public final void LLLLZLL(NormalizedExtendData normalizedExtendData, InterfaceC1133380fUT interfaceC1133380fUT) {
        String str;
        boolean z = true;
        if (normalizedExtendData.LIZ()) {
            NormalizedExtendData normalizedExtendData2 = this.g.d;
            if (normalizedExtendData2 != null) {
                str = normalizedExtendData2.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, normalizedExtendData.LIZIZ)) {
                C1134430fWA.LIZ.getClass();
                if (!C1134430fWA.LJIILLIIL.get()) {
                    z = false;
                }
            }
            LLFII();
            final ALambdaS43S0310000_25 aLambdaS43S0310000_25 = new ALambdaS43S0310000_25(this, normalizedExtendData, interfaceC1133380fUT, z, 5);
            if (this.f.LJLLL()) {
                this.f.LLI(null, new C1010403qV() { // from class: X.0fUS
                    @Override // X.C1010403qV, X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z2) {
                        aLambdaS43S0310000_25.invoke();
                    }
                });
                return;
            } else {
                aLambdaS43S0310000_25.invoke();
                return;
            }
        }
        if (interfaceC1133380fUT == null) {
            return;
        }
        interfaceC1133380fUT.onFailed();
    }

    public final NormalizedExtendData b(C1132990fTq c1132990fTq, InterfaceC1133380fUT interfaceC1133380fUT) {
        InterfaceC1133390fUU interfaceC1133390fUU;
        NormalizedExtendData normalizedExtendDataLJI = null;
        if (c1132990fTq != null && (normalizedExtendDataLJI = C1132830fTa.LJI(c1132990fTq, null, true)) != null) {
            if (normalizedExtendDataLJI.LIZIZ()) {
                LLLLLZIL(normalizedExtendDataLJI, C1132830fTa.LJII(c1132990fTq), true, true, interfaceC1133380fUT);
                return normalizedExtendDataLJI;
            }
            if (normalizedExtendDataLJI.LIZLLL()) {
                this.e.add(normalizedExtendDataLJI.LIZIZ);
                LLLLZ(normalizedExtendDataLJI, interfaceC1133380fUT);
                return normalizedExtendDataLJI;
            }
            LLLLZ(normalizedExtendDataLJI, interfaceC1133380fUT);
            return normalizedExtendDataLJI;
        }
        if (interfaceC1133380fUT != null && (interfaceC1133380fUT instanceof InterfaceC1133390fUU) && (interfaceC1133390fUU = (InterfaceC1133390fUU) interfaceC1133380fUT) != null) {
            interfaceC1133390fUU.LIZ();
        }
        LLLLLL();
        return normalizedExtendDataLJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1132230fSc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLLLL(X.C1132990fTq r9, android.animation.Animator.AnimatorListener r10) {
        /*
            r8 = this;
            r2 = 1
            r6 = 0
            if (r9 == 0) goto La5
            boolean r0 = r9.LJIIIZ()
            if (r0 != r2) goto La5
            X.0fTo r0 = r9.LJFF()
            r4 = 0
            if (r0 == 0) goto La1
            java.lang.String r5 = r0.LIZIZ()
            X.0fTs r0 = r0.LJI()
            if (r0 == 0) goto La2
            X.0fTt r1 = r0.LJ()
        L1f:
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = r8.f
            com.ss.android.ugc.aweme.normalize.NormalizedExtendData r0 = r0.d
            if (r0 == 0) goto L9f
            java.lang.String r7 = r0.LIZIZ
        L27:
            if (r1 == 0) goto L9d
            X.0fTk r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L9d
            X.0fTh r2 = X.C1132830fTa.LIZJ(r0, r2)
            if (r2 == 0) goto L9d
            X.0fK1 r0 = com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService r0 = com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl.LIZ()
            if (r0 == 0) goto L9a
            float r1 = r0.pendantScale()
        L44:
            java.util.List<X.0fTl> r0 = r2.LIZ
            if (r0 == 0) goto L9d
            java.lang.CharSequence r3 = com.ss.android.ugc.aweme.ui.UIExtKt.LIZ(r1, r0)
        L4c:
            if (r5 == 0) goto L8e
            int r0 = r5.length()
            if (r0 == 0) goto L8e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r0 == 0) goto L8e
            if (r3 == 0) goto L8e
            int r0 = r3.length()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r1 = r8.f
            X.0fUE r0 = new X.0fUE
            r0.<init>()
            android.view.View r2 = r1.LLLLLL(r5, r0)
            X.0fJ2 r1 = r8.a
            java.lang.Class<X.0fJF> r0 = X.InterfaceC1126420fJF.class
            X.0fHO r0 = r1.query(r0)
            X.0fJF r0 = (X.InterfaceC1126420fJF) r0
            if (r0 == 0) goto L83
            X.0fJO r0 = r0.getTopView()
            if (r0 == 0) goto L83
            android.view.View r4 = r0.getView()
        L83:
            X.0fTc r1 = new X.0fTc
            X.0fJ2 r0 = r8.a
            r1.<init>(r0, r4, r2)
            r1.LIZIZ(r3, r10)
        L8d:
            return
        L8e:
            if (r10 == 0) goto L8d
            int[] r0 = new int[r6]
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r10.onAnimationEnd(r0)
            return
        L9a:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L9d:
            r3 = r4
            goto L4c
        L9f:
            r7 = r4
            goto L27
        La1:
            r5 = r4
        La2:
            r1 = r4
            goto L1f
        La5:
            if (r10 == 0) goto L8d
            int[] r0 = new int[r6]
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r10.onAnimationEnd(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter.LJLLLLLL(X.0fTq, android.animation.Animator$AnimatorListener):void");
    }

    @Override // X.InterfaceC1132230fSc
    public final void LLLLLLLLL(String str, Map map) {
        if ("计时暂停".length() == 0 && str.length() == 0) {
            ALog.i("NormalizedPendantAdapter", "showClientBubble failed, no text show");
            return;
        }
        NormalizedConstants$BubbleBizType normalizedConstants$BubbleBizType = NormalizedConstants$BubbleBizType.DEFAULT;
        String type = normalizedConstants$BubbleBizType.getType();
        int priority = normalizedConstants$BubbleBizType.getPriority();
        String type2 = NormalizedExtendData.ExtendType.BUBBLE.getType();
        ViewOnClickListenerC1127110fKM viewOnClickListenerC1127110fKM = new ViewOnClickListenerC1127110fKM(type, type2, new C1133120fU3(null, NormalizedConstants$ClickLandingType.TASK_PAGE.getType(), null, null, null), null);
        LLLLZLL(new NormalizedExtendData(new C1133130fU4(new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("计时暂停", "#FFFFFF", true, null, 15.0f, null)), null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(str, "#FFFFFF", false, null, 12.0f, null)), null, null, null, null, false, null, null, 254), 0, 0, 0, viewOnClickListenerC1127110fKM, viewOnClickListenerC1127110fKM, 124), type, 5000L, priority, type2, map), null);
    }

    public final void f(C1132990fTq c1132990fTq, Function0<Unit> function0) {
        C1127350fKk c1127350fKk;
        int iIntValue;
        C1126490fJM c1126490fJM;
        Integer numLIZIZ;
        ALog.i("NormalizedPendantAdapter", "handlePreCapsule");
        C1127330fKi c1127330fKiLJ = null;
        if (c1132990fTq != null) {
            c1127330fKiLJ = C1132830fTa.LJ(c1132990fTq, null, true);
        }
        if (PlayletIncentiveAb.LIZ()) {
            C1134430fWA.LIZ.getClass();
            if (C1134430fWA.LJIILLIIL.get() && c1127330fKiLJ != null && (c1127350fKk = c1127330fKiLJ.LIZ) != null && c1127350fKk.LIZJ != null) {
                LJIILJJIL(c1127330fKiLJ);
                this.d.add(c1127330fKiLJ.LIZIZ);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", c1127330fKiLJ.LIZIZ), TuplesKt.to("bar_type", NormalizedConstants$Mob$BarType.CAPSULE.getType()));
                Map<String, String> map = c1127330fKiLJ.LIZLLL;
                if (map != null) {
                    mapMutableMapOf.putAll(map);
                }
                C1132100fSP.LJIIIZ(mapMutableMapOf);
                C1127350fKk c1127350fKk2 = c1127330fKiLJ.LIZ;
                if (c1127350fKk2 != null && (c1126490fJM = c1127350fKk2.LIZLLL) != null && (numLIZIZ = c1126490fJM.LIZIZ()) != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = 5000;
                }
                this.k = Observable.timer(iIntValue / 1000, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS248S0300000_25(this, (NormalizedPendantAdapter) c1127330fKiLJ, (C1127330fKi) function0, (Function0<Unit>) 23), 159), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(661), 159));
                return;
            }
        }
        ALog.i("NormalizedPendantAdapter", "handlePreCapsule not show");
        function0.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0fKK] */
    @Override // X.InterfaceC1132230fSc
    public final ViewOnClickListenerC1127090fKK LJJLIIIJJIZ(String str, C1133120fU3 c1133120fU3, Map map) {
        return new View.OnClickListener(str, c1133120fU3, map) { // from class: X.0fKK
            public final String a;
            public final C1133120fU3 c;
            public final Map<String, String> d;
            public final String b = null;
            public final C1132360fSp e = new C1132360fSp();

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1127090fKK.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1127090fKK viewOnClickListenerC1127090fKK, View view) {
                boolean z;
                String enterFrom;
                String simpleName;
                String str2 = viewOnClickListenerC1127090fKK.b;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String str3 = "";
                if (z) {
                    InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) GoldPendantService.INSTANCE.query(InterfaceC1128920fNH.class);
                    if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                } else {
                    enterFrom = viewOnClickListenerC1127090fKK.b;
                }
                Pair[] pairArr = new Pair[2];
                String str4 = viewOnClickListenerC1127090fKK.a;
                if (str4 != null) {
                    str3 = str4;
                }
                pairArr[0] = TuplesKt.to("activity_name", str3);
                pairArr[1] = TuplesKt.to("bar_type", NormalizedConstants$Mob$BarType.CAPSULE.getType());
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Map<String, String> map2 = viewOnClickListenerC1127090fKK.d;
                if (map2 != null) {
                    mapMutableMapOf.putAll(map2);
                }
                C1132100fSP.LJI(enterFrom, mapMutableMapOf, false);
                viewOnClickListenerC1127090fKK.e.LIZ(view, viewOnClickListenerC1127090fKK.c, NormalizedConstants$PendantClickArea.CLICK_AREA_CAPSULE, enterFrom);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1127090fKK.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen.nor3.com3.NormalizedCapsuleClickListener", "com_ss_android_ugc_pendant_base_normalize_component_NormalizedCapsuleClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                this.a = str;
                this.c = c1133120fU3;
                this.d = map;
            }
        };
    }

    @Override // X.InterfaceC1132230fSc
    public final boolean LJJII(String str, String str2, String str3) {
        return this.h.LJJII(str, "text", str3);
    }

    @Override // X.InterfaceC1132230fSc
    public final void LLJJJJLIIL(C1132990fTq c1132990fTq, boolean z, InterfaceC1133380fUT interfaceC1133380fUT) {
        C1127350fKk c1127350fKk;
        C1132440fSx c1132440fSx;
        if (c1132990fTq == null) {
            ALog.d("NormalizedPendantAdapter", "updatePendantV3, pendant is null");
            return;
        }
        if (this.f14059m == null) {
            final AObserverS255S0100000_25 aObserverS255S0100000_25 = new AObserverS255S0100000_25(this, 9);
            this.f14059m = aObserverS255S0100000_25;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C1134430fWA.LIZ.getClass();
                C1134430fWA.LJIJ.observeForever(aObserverS255S0100000_25);
            } else {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NormalizedPendantAdapter_observerQuitPlaylet");
                transmitHandler.post(new Runnable() { // from class: X.0fKY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1134430fWA.LIZ.getClass();
                        C1134430fWA.LJIJ.observeForever(aObserverS255S0100000_25);
                    }
                });
            }
        }
        IGoldPendantAbility iGoldPendantAbilityQuery = GoldPendantService.INSTANCE.query(InterfaceC1130140fPF.class);
        if ((iGoldPendantAbilityQuery instanceof C1132440fSx) && (c1132440fSx = (C1132440fSx) iGoldPendantAbilityQuery) != null) {
            c1132440fSx.c = c1132990fTq;
        }
        this.c = c1132990fTq;
        LLZZJLIL(this, c1132990fTq);
        C1127330fKi c1127330fKiLJ = C1132830fTa.LJ(c1132990fTq, null, true);
        if (PlayletIncentiveAb.LIZ()) {
            C1134430fWA.LIZ.getClass();
            if (C1134430fWA.LJIILLIIL.get() && c1127330fKiLJ != null && (c1127350fKk = c1127330fKiLJ.LIZ) != null && c1127350fKk.LIZJ != null) {
                f(c1132990fTq, new ALambdaS43S0310000_25(c1132990fTq, z, this, interfaceC1133380fUT, 6));
                return;
            }
        }
        if (z && !h(c1132990fTq)) {
            b(c1132990fTq, interfaceC1133380fUT);
        }
        LLZZZIL(c1132990fTq, null);
        d(c1132990fTq);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(final X.C1132990fTq r10, final boolean r11, final com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService r12) {
        /*
            r9 = this;
            X.0fUB r3 = new X.0fUB
            r3.<init>()
            r8 = 1
            r6 = 0
            if (r10 == 0) goto Lc3
            boolean r0 = r10.LJIIIZ()
            if (r0 != r8) goto Lc3
            X.0fTo r0 = r10.LJFF()
            r5 = 0
            if (r0 == 0) goto Laa
            java.lang.String r2 = r0.LIZIZ()
            X.0fTs r0 = r0.LJI()
            if (r0 == 0) goto Lab
            X.0fTt r4 = r0.LJ()
            if (r4 == 0) goto Lac
            java.lang.String r1 = r4.LIZIZ()
        L2a:
            com.ss.android.ugc.pendant.normalize.NormalizedConstants$AnimationType r0 = com.ss.android.ugc.pendant.normalize.NormalizedConstants$AnimationType.NEW_USER
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = r9.f
            com.ss.android.ugc.aweme.normalize.NormalizedExtendData r0 = r0.d
            if (r0 == 0) goto La8
            java.lang.String r7 = r0.LIZIZ
        L3e:
            X.0fTk r0 = r4.LJIIIIZZ()
            if (r0 == 0) goto La6
            X.0fTh r4 = X.C1132830fTa.LIZJ(r0, r8)
            if (r4 == 0) goto La6
            X.0fK1 r0 = com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService r0 = com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl.LIZ()
            if (r0 == 0) goto La3
            float r1 = r0.pendantScale()
        L59:
            java.util.List<X.0fTl> r0 = r4.LIZ
            if (r0 == 0) goto La6
            java.lang.CharSequence r4 = com.ss.android.ugc.aweme.ui.UIExtKt.LIZ(r1, r0)
        L61:
            if (r2 == 0) goto Laf
            int r0 = r2.length()
            if (r0 == 0) goto Laf
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
            if (r0 == 0) goto Laf
            if (r4 == 0) goto Laf
            int r0 = r4.length()
            if (r0 == 0) goto Laf
            X.0fJ2 r1 = r9.a
            java.lang.Class<X.0fJF> r0 = X.InterfaceC1126420fJF.class
            X.0fHO r0 = r1.query(r0)
            X.0fJF r0 = (X.InterfaceC1126420fJF) r0
            if (r0 == 0) goto L8d
            X.0fJO r0 = r0.getTopView()
            if (r0 == 0) goto L8d
            android.view.View r5 = r0.getView()
        L8d:
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r1 = r9.f
            X.0fUE r0 = new X.0fUE
            r0.<init>()
            android.view.View r2 = r1.LLLLLL(r2, r0)
            X.0fTc r1 = new X.0fTc
            X.0fJ2 r0 = r9.a
            r1.<init>(r0, r5, r2)
            r1.LIZIZ(r4, r3)
            return
        La3:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L59
        La6:
            r4 = r5
            goto L61
        La8:
            r7 = r5
            goto L3e
        Laa:
            r2 = r5
        Lab:
            r4 = r5
        Lac:
            r1 = r5
            goto L2a
        Laf:
            int[] r0 = new int[r6]
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r3.onAnimationEnd(r0)
            return
        Lb9:
            int[] r0 = new int[r6]
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r3.onAnimationEnd(r0)
            return
        Lc3:
            int[] r0 = new int[r6]
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r3.onAnimationEnd(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter.e(X.0fTq, boolean, com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService):void");
    }

    @Override // X.InterfaceC1132230fSc
    public final ViewOnClickListenerC1127110fKM LLLI(String str, String str2, C1133120fU3 c1133120fU3, Map map) {
        return new ViewOnClickListenerC1127110fKM(str, str2, c1133120fU3, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    @Override // X.InterfaceC1132230fSc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLZIL(final com.ss.android.ugc.aweme.normalize.NormalizedExtendData r10, final X.C1133220fUD r11, final boolean r12, final boolean r13, final X.InterfaceC1133320fUN r14) {
        /*
            r9 = this;
            r1 = 1
            r8 = r14
            r7 = r10
            if (r7 == 0) goto L4a
            boolean r0 = r7.LIZIZ()
            if (r0 != r1) goto L4a
            r3 = r11
            if (r3 == 0) goto L4a
            r2 = r9
            r2.LLFII()
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = r2.f
            com.ss.android.ugc.aweme.normalize.NormalizedExtendData r0 = r0.d
            if (r0 == 0) goto L48
            java.lang.String r1 = r0.LIZIZ
        L1a:
            java.lang.String r0 = r7.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
            X.0fWA r0 = X.C1134430fWA.LIZ
            r0.getClass()
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C1134430fWA.LJIILLIIL
            boolean r0 = r0.get()
            if (r0 != 0) goto L46
            r6 = 0
        L30:
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r1 = r2.f
            float r0 = r2.LLZZ()
            r1.LJIIJJI(r0)
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = r2.f
            X.0fTz r1 = new X.0fTz
            r5 = r13
            r4 = r12
            r1.<init>(r3, r4, r5, r6, r7, r8)
            r0.LLLLZLLLI(r7, r1)
        L45:
            return
        L46:
            r6 = 1
            goto L30
        L48:
            r1 = 0
            goto L1a
        L4a:
            if (r8 == 0) goto L45
            r8.onFailed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter.LLLLLZIL(com.ss.android.ugc.aweme.normalize.NormalizedExtendData, X.0fUD, boolean, boolean, X.0fUN):void");
    }
}
