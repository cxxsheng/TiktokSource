package com.ss.android.ugc.campaign.coin.alienation.core.business;

import X.C04CG;
import X.C04CL;
import X.C1010003qR;
import X.C1010503qW;
import X.C1030803tn;
import X.C1033403uD;
import X.C1034103uK;
import X.C1039703vE;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
import X.InterfaceC1032203u1;
import X.InterfaceC1032403u3;
import X.InterfaceC1032503u4;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import X.InterfaceC1039503vC;
import X.InterfaceC1107320eoR;
import Y.ACallableS49S0101000_1;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$BusinessCloseType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$ExtendBackType;
import com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.core.origin.OriginPendantUIHandler;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantClientAiHelper;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes12.dex */
public final class BusinessStateManager implements IAlienationStateManager {
    public static volatile BusinessStateManager LJII;
    public boolean LIZ;
    public boolean LIZIZ;
    public float LIZJ;
    public final BusinessStateHandler LIZLLL = new BusinessStateHandler(this);
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(912));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(911));
    public final HashSet<InterfaceC1107320eoR> LJI = new HashSet<>();

    public static BusinessStateManager LIZIZ() {
        if (LJII == null) {
            synchronized (BusinessStateManager.class) {
                if (LJII == null) {
                    LJII = new BusinessStateManager();
                }
            }
        }
        return LJII;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void needDispatchUnLoginSlide() {
        this.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void needSlide() {
        this.LIZ = true;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final float dyProgress() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1028803tT eventHelper() {
        return new InterfaceC1028803tT() { // from class: X.0KH4
            @Override // X.InterfaceC1028803tT
            public final void LIZLLL() {
                C0KH3.LIZ = false;
            }

            @Override // X.InterfaceC1028803tT
            public final int LIZJ() {
                return C0KH3.LIZJ;
            }

            @Override // X.InterfaceC1028803tT
            public final JsonObject LJI() {
                return C0KH3.LIZLLL;
            }

            @Override // X.InterfaceC1028803tT
            public final boolean LJII() {
                return C0KH3.LIZ;
            }

            @Override // X.InterfaceC1028803tT
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1028803tT
            public final String LIZIZ() {
                String str = C0KH3.LIZIZ;
                if (str == null) {
                    return "";
                }
                return str;
            }

            @Override // X.InterfaceC1028803tT
            public final void LJ(final int i) {
                C0KH3.LIZ = true;
                C0KH3.LIZJ = i;
                Task.callInBackground(new Callable() { // from class: X.0KH6
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        CoinPendantManager coinPendantManager;
                        InterfaceC1107320eoR currentCoinManager = C04CE.LIZIZ.getCurrentCoinManager();
                        if ((currentCoinManager instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) currentCoinManager) != null) {
                            coinPendantManager.LJJIIJ(C0KH3.LIZLLL, C0KH3.LIZIZ, i);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // X.InterfaceC1028803tT
            public final void LJIIIZ(String content, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(content, "content");
                C0KH3.LIZIZ = content;
                C0KH3.LIZLLL = C0KH3.LIZ(map);
            }

            @Override // X.InterfaceC1028803tT
            public final void LJFF(final int i, final boolean z, final boolean z2) {
                Task.callInBackground(new Callable() { // from class: X.0eom
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        CoinPendantManager coinPendantManager;
                        int iIntValue;
                        String strLJI;
                        String bodyStatue;
                        String str;
                        String strLJIJ;
                        String str2;
                        String strLIZIZ;
                        InterfaceC1107500eoj interfaceC1107500eojInvoke;
                        Integer numLIZ;
                        int iIntValue2;
                        String strLJI2;
                        String bodyStatue2;
                        InterfaceC1107590eos interfaceC1107590eosInvoke;
                        Integer numLIZ2;
                        InterfaceC1107320eoR currentCoinManager = C04CE.LIZIZ.getCurrentCoinManager();
                        if ((currentCoinManager instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) currentCoinManager) != null) {
                            int i2 = i;
                            boolean z3 = z;
                            boolean z4 = z2;
                            JsonObject jsonObject = C0KH3.LIZLLL;
                            String str3 = C0KH3.LIZIZ;
                            if (!z4) {
                                C1039703vE.LIZ.getClass();
                                Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                                if (obj == null) {
                                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("inject not found: ");
                                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                                }
                                if (!(obj instanceof InterfaceC1106530enA)) {
                                    obj = null;
                                }
                                InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
                                if (interfaceC1106530enA != null && (numLIZ2 = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
                                    iIntValue2 = numLIZ2.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                Integer numValueOf = Integer.valueOf(iIntValue2);
                                C1107600eot c1107600eot = coinPendantManager.e;
                                if (c1107600eot != null) {
                                    strLJI2 = c1107600eot.LJI();
                                } else {
                                    strLJI2 = null;
                                }
                                String strLJIIIZ = coinPendantManager.LJIIIZ();
                                Function0<? extends InterfaceC1107590eos> function0 = coinPendantManager.f;
                                if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
                                    bodyStatue2 = interfaceC1107590eosInvoke.getBodyStatue();
                                } else {
                                    bodyStatue2 = null;
                                }
                                C1107610eou.LIZLLL(jsonObject, numValueOf, strLJI2, strLJIIIZ, bodyStatue2, str3, coinPendantManager.LJII(), coinPendantManager.Q, coinPendantManager.R, coinPendantManager.S, i2);
                            }
                            if (z3) {
                                C1039703vE.LIZ.getClass();
                                Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                                if (obj2 == null) {
                                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("inject not found: ");
                                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                                    campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                                }
                                if (!(obj2 instanceof InterfaceC1106530enA)) {
                                    obj2 = null;
                                }
                                InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
                                if (interfaceC1106530enA2 != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA2.isLogin()))) != null) {
                                    iIntValue = numLIZ.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                Integer numValueOf2 = Integer.valueOf(iIntValue);
                                C1107600eot c1107600eot2 = coinPendantManager.e;
                                if (c1107600eot2 != null) {
                                    strLJI = c1107600eot2.LJI();
                                } else {
                                    strLJI = null;
                                }
                                String strLJIIIZ2 = coinPendantManager.LJIIIZ();
                                Function0<? extends InterfaceC1107500eoj> function02 = coinPendantManager.f13764J;
                                if (function02 != null && (interfaceC1107500eojInvoke = function02.invoke()) != null) {
                                    bodyStatue = interfaceC1107500eojInvoke.getBodyStatue();
                                } else {
                                    bodyStatue = null;
                                }
                                String strLJI3 = coinPendantManager.LJI();
                                String strLJII = coinPendantManager.LJII();
                                String str4 = coinPendantManager.Q;
                                String str5 = coinPendantManager.R;
                                String str6 = coinPendantManager.S;
                                C1107600eot c1107600eot3 = coinPendantManager.e;
                                if (c1107600eot3 != null) {
                                    str = c1107600eot3.LJJIIJ;
                                    strLJIJ = c1107600eot3.LJIJ();
                                } else {
                                    str = null;
                                    strLJIJ = null;
                                }
                                CoinPendantClientAiHelper coinPendantClientAiHelper = coinPendantManager.f13767Y;
                                if (coinPendantClientAiHelper != null && coinPendantClientAiHelper.LJFF()) {
                                    str2 = ProfileManager.VERSION;
                                } else {
                                    str2 = "0";
                                }
                                CoinPendantClientAiHelper coinPendantClientAiHelper2 = coinPendantManager.f13767Y;
                                if (coinPendantClientAiHelper2 != null) {
                                    strLIZIZ = coinPendantClientAiHelper2.LIZIZ();
                                } else {
                                    strLIZIZ = null;
                                }
                                C1107610eou.LJFF(numValueOf2, strLJI, strLJIIIZ2, bodyStatue, strLJI3, strLJII, str4, str5, str6, str, strLJIJ, str2, strLIZIZ, i2, CoinPendantManager.LJJII(), Boolean.FALSE, jsonObject);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // X.InterfaceC1028803tT
            public final void LIZ(final int i, final String content, final Map logMap) {
                Intrinsics.checkNotNullParameter(logMap, "logMap");
                Intrinsics.checkNotNullParameter(content, "content");
                Task.callInBackground(new Callable() { // from class: X.0KH5
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        CoinPendantManager coinPendantManager;
                        InterfaceC1107320eoR currentCoinManager = C04CE.LIZIZ.getCurrentCoinManager();
                        if ((currentCoinManager instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) currentCoinManager) != null) {
                            coinPendantManager.LJJIIJ(C0KH3.LIZ(logMap), content, i);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1021603sJ extendAnimationHelper() {
        return C1010003qR.LIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1032403u3 pendantUIHelper() {
        return new InterfaceC1032403u3() { // from class: X.03uF
            public static View LJ(View view) {
                Object parent;
                View view2;
                ViewParent parent2;
                if (view != null && (parent2 = view.getParent()) != null) {
                    parent = parent2.getParent();
                } else {
                    parent = null;
                }
                if (!(parent instanceof View) || (view2 = (View) parent) == null || view2.getId() != R.id.d4d) {
                    return null;
                }
                return view2;
            }

            public static CoinPendantView LJFF(View view) {
                Object parent;
                View view2;
                ViewParent parent2;
                if (view != null && (parent2 = view.getParent()) != null) {
                    parent = parent2.getParent();
                } else {
                    parent = null;
                }
                if (!(parent instanceof View) || (view2 = (View) parent) == null || view2.getId() != R.id.gp_) {
                    return null;
                }
                ViewParent parent3 = view2.getParent();
                if (!(parent3 instanceof CoinPendantView)) {
                    return null;
                }
                return (CoinPendantView) parent3;
            }

            @Override // X.InterfaceC1032403u3
            public final void LIZ(View view, boolean z) {
                View view2;
                int i;
                CoinPendantView coinPendantViewLJFF = LJFF(LJ(view));
                Object expandProgressView = null;
                if (coinPendantViewLJFF != null) {
                    expandProgressView = coinPendantViewLJFF.getExpandProgressView();
                }
                if ((expandProgressView instanceof View) && (view2 = (View) expandProgressView) != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    UIUtils.setViewVisibility(view2, i);
                }
            }

            @Override // X.InterfaceC1032403u3
            public final void LIZIZ(View view, BusinessUICreatorConstants$ExtendBackType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                View viewLJ = LJ(view);
                if (viewLJ != null) {
                    int i = C1033503uE.LIZIZ[type.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                viewLJ.setBackgroundResource(R.drawable.__res_0x7f081078);
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        viewLJ.setBackgroundResource(R.drawable.__res_0x7f081077);
                        return;
                    }
                    viewLJ.setBackgroundColor(0);
                }
            }

            @Override // X.InterfaceC1032403u3
            public final void LIZJ(View view, BusinessUICreatorConstants$BusinessCloseType type) {
                ImageView imageView;
                Intrinsics.checkNotNullParameter(type, "type");
                CoinPendantView coinPendantViewLJFF = LJFF(LJ(view));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                if (coinPendantViewLJFF != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coinPendantViewLJFF, R.id.d2z);
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                    int i = C1033503uE.LIZJ[type.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            imageView.setImageResource(R.drawable.__res_0x7f08107b);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f08107c);
                }
            }

            @Override // X.InterfaceC1032403u3
            public final void LIZLLL(View view, BusinessUICreatorConstants$CenterBackType type) {
                View view2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewParent parent;
                Intrinsics.checkNotNullParameter(type, "type");
                Object parent2 = null;
                if (view != null && (parent = view.getParent()) != null) {
                    parent2 = parent.getParent();
                }
                if ((parent2 instanceof View) && (view2 = (View) parent2) != null && view2.getId() == R.id.d4d && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d4f)) != null) {
                    int i = C1033503uE.LIZ[type.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f08107d);
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f087361);
                        return;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
                }
            }
        };
    }

    public final HashSet<CoinPendantView> LIZJ() {
        HashSet<CoinPendantView> hashSet = new HashSet<>();
        LJFF(new ALambdaS526S0200000_1(this, (BusinessStateManager) hashSet, (HashSet<CoinPendantView>) 52));
        return hashSet;
    }

    public final BusinessUIProxy LIZLLL() {
        return (BusinessUIProxy) this.LJ.getValue();
    }

    public static IAlienationStateManager LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAlienationStateManager.class, false);
        if (serviceFromMap != null) {
            return (IAlienationStateManager) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1107320eoR getCurrentCoinManager() {
        InterfaceC1107320eoR next;
        Iterator<InterfaceC1107320eoR> it = this.LJI.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof CoinPendantManager) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean showCenterInExpand() {
        InterfaceC1034303uM interfaceC1034303uMLIZLLL;
        InterfaceC1033303uC interfaceC1033303uC = this.LIZLLL.f;
        if (interfaceC1033303uC == null || (interfaceC1034303uMLIZLLL = interfaceC1033303uC.LIZLLL()) == null || !interfaceC1034303uMLIZLLL.LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean showNoCloseInPreCenter() {
        InterfaceC1034303uM interfaceC1034303uMLIZLLL;
        InterfaceC1033303uC interfaceC1033303uC = this.LIZLLL.f;
        if (interfaceC1033303uC != null && (interfaceC1034303uMLIZLLL = interfaceC1033303uC.LIZLLL()) != null && interfaceC1034303uMLIZLLL.LIZIZ() && !interfaceC1034303uMLIZLLL.showCloseBtn()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1039503vC router() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1039503vC)) {
            obj = null;
        }
        return (InterfaceC1039503vC) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getPendantFoldState() {
        /*
            r3 = this;
            java.util.HashSet<X.0eoR> r0 = r3.LJI
            java.util.Iterator r2 = r0.iterator()
        L6:
            boolean r0 = r2.hasNext()
            r1 = 0
            if (r0 == 0) goto L15
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager
            if (r0 == 0) goto L6
        L15:
            X.0eoR r1 = (X.InterfaceC1107320eoR) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager
            if (r0 == 0) goto L52
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r1 = (com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager) r1
            if (r1 == 0) goto L52
            X.0eoP r0 = r1.I
            if (r0 == 0) goto L35
            java.lang.Integer r0 = r0.LJI
            if (r0 == 0) goto L35
        L27:
            int r2 = r0.intValue()
        L2b:
            java.lang.String r1 = "0"
            if (r2 == 0) goto L34
            r0 = 3
            if (r2 != r0) goto L34
            java.lang.String r1 = "1"
        L34:
            return r1
        L35:
            X.0eoP r0 = r1.I
            if (r0 == 0) goto L3f
            java.lang.Integer r0 = r0.LJFF
            if (r0 != 0) goto L27
            if (r1 == 0) goto L52
        L3f:
            X.0eoP r0 = r1.I
            if (r0 == 0) goto L52
            int r0 = r0.LIZIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L52
            int r2 = r0.intValue()
            goto L2b
        L52:
            r2 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager.getPendantFoldState():java.lang.String");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyDYCoinSlideFinish() {
        InterfaceC1032203u1 interfaceC1032203u1;
        InterfaceC1032203u1 interfaceC1032203u12;
        InterfaceC1032203u1 interfaceC1032203u13;
        InterfaceC1032203u1 interfaceC1032203u14;
        if (this.LIZIZ) {
            InterfaceC1033303uC interfaceC1033303uCLIZ = this.LIZLLL.LIZ(101000);
            if ((interfaceC1033303uCLIZ instanceof InterfaceC1032203u1) && (interfaceC1032203u14 = (InterfaceC1032203u1) interfaceC1033303uCLIZ) != null) {
                interfaceC1032203u14.LIZJ();
            }
        }
        if (this.LIZ) {
            InterfaceC1033303uC interfaceC1033303uCLIZ2 = this.LIZLLL.LIZ(100000);
            if ((interfaceC1033303uCLIZ2 instanceof InterfaceC1032203u1) && (interfaceC1032203u13 = (InterfaceC1032203u1) interfaceC1033303uCLIZ2) != null) {
                interfaceC1032203u13.LIZJ();
            }
            InterfaceC1033303uC interfaceC1033303uCLIZ3 = this.LIZLLL.LIZ(90000);
            if ((interfaceC1033303uCLIZ3 instanceof InterfaceC1032203u1) && (interfaceC1032203u12 = (InterfaceC1032203u1) interfaceC1033303uCLIZ3) != null) {
                interfaceC1032203u12.LIZJ();
            }
        }
        InterfaceC1033303uC interfaceC1033303uCLIZ4 = this.LIZLLL.LIZ(180000);
        if ((interfaceC1033303uCLIZ4 instanceof InterfaceC1032203u1) && (interfaceC1032203u1 = (InterfaceC1032203u1) interfaceC1033303uCLIZ4) != null) {
            interfaceC1032203u1.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final Object findOwnerByPriority(int i) {
        return this.LIZLLL.LIZ(i);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void tryRequestBusinessReplace(int i) {
        this.LIZLLL.LIZIZ(i);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void addManager(InterfaceC1107320eoR coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        LJFF(new ALambdaS526S0200000_1(this, coinManager, 50));
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyCoinViewDragChange(int i) {
        BusinessStateHandler businessStateHandler = this.LIZLLL;
        businessStateHandler.getClass();
        Task.callInBackground(new ACallableS49S0101000_1(i, businessStateHandler, 0));
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyCoinViewStateChange(int i) {
        BusinessStateHandler businessStateHandler = this.LIZLLL;
        businessStateHandler.getClass();
        Task.callInBackground(new ACallableS49S0101000_1(i, businessStateHandler, 1));
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void removeManager(InterfaceC1107320eoR coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        LJFF(new ALambdaS526S0200000_1(this, coinManager, 54));
    }

    public static void LJFF(Function0 function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.co.bu.bus18", "trcat1", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("BusinessStateManager", "tryCatch e:" + th + " stack:" + Log.getStackTraceString(th));
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean interceptCloseClick(View view) {
        InterfaceC1033303uC interfaceC1033303uC = this.LIZLLL.f;
        if (interfaceC1033303uC == null) {
            return false;
        }
        boolean zInterceptCloseClick = interfaceC1033303uC.LJIIIIZZ().interceptCloseClick(view);
        if (!zInterceptCloseClick) {
            return zInterceptCloseClick;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptCloseClick :");
        sb.append(interfaceC1033303uC);
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        return zInterceptCloseClick;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean interceptPendantClick(View view) {
        InterfaceC1033303uC interfaceC1033303uC = this.LIZLLL.f;
        if (interfaceC1033303uC == null) {
            return false;
        }
        boolean zInterceptPendantClick = interfaceC1033303uC.LJIIIIZZ().interceptPendantClick(view);
        if (!zInterceptPendantClick) {
            return zInterceptPendantClick;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptPendantClick :");
        sb.append(interfaceC1033303uC);
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        return zInterceptPendantClick;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyDYCoinVisible(boolean z) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDYCoinVisible show:");
        sb.append(z);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        sb.append('}');
        campaignLogger.i("BusinessStateManager", StringBuilderCache.release(sb));
        BusinessStateHandler businessStateHandler = this.LIZLLL;
        if (!Intrinsics.areEqual(businessStateHandler.c.getValue(), Boolean.valueOf(z))) {
            businessStateHandler.c.onNext(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void progressChange(float f) {
        this.LIZJ = f;
        InterfaceC1033303uC interfaceC1033303uC = this.LIZLLL.f;
        if (interfaceC1033303uC != null) {
            Iterator<CoinPendantView> it = LIZJ().iterator();
            while (it.hasNext()) {
                CoinPendantView pendantView = it.next();
                LIZLLL().getClass();
                Intrinsics.checkNotNullParameter(pendantView, "pendantView");
                View viewLJ = BusinessUIProxy.LJ(pendantView, BusinessUIProxy.LJIIIIZZ(interfaceC1033303uC));
                BusinessUIProxy.LJII(pendantView, BusinessUIProxy.LJIIJJI(interfaceC1033303uC));
                View viewLJI = BusinessUIProxy.LJI(pendantView, BusinessUIProxy.LJIIIZ(interfaceC1033303uC));
                C04CL c04clLJIIIIZZ = interfaceC1033303uC.LJIIIIZZ();
                if (c04clLJIIIIZZ != null) {
                    c04clLJIIIIZZ.LIZJ(f, viewLJ, viewLJI);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void startTimerByBusiness(long j) {
        CoinPendantManager coinPendantManager;
        CoinTaskManager coinTaskManager;
        try {
            Iterator<InterfaceC1107320eoR> it = this.LJI.iterator();
            while (it.hasNext()) {
                InterfaceC1107320eoR next = it.next();
                if ((next instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) next) != null && (coinTaskManager = coinPendantManager.h) != null) {
                    coinTaskManager.LIZLLL(j);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.co.bu.bus18", "startTimerByBusiness", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("BusinessStateManager", "startTimerByBusiness e:" + th);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void syncViewStateTo(C04CG view) {
        Integer numValueOf;
        boolean z;
        CoinPendantView coinPendantView;
        int childCount;
        int childCount2;
        int childCount3;
        InterfaceC1034303uM interfaceC1034303uMLIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        CoinPendantView pendantView = (CoinPendantView) view;
        BusinessUIProxy businessUIProxyLIZLLL = LIZLLL();
        boolean zAreEqual = Intrinsics.areEqual(this.LIZLLL.c.getValue(), Boolean.TRUE);
        InterfaceC1033303uC interfaceC1033303uC = this.LIZLLL.f;
        businessUIProxyLIZLLL.getClass();
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCurBusinessSyncViewState owner:");
        Integer numValueOf2 = null;
        if (interfaceC1033303uC != null) {
            numValueOf = Integer.valueOf(interfaceC1033303uC.priority());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" pendantView:");
        sb.append(pendantView);
        campaignLogger.i("BusinessUIProxy", StringBuilderCache.release(sb));
        WeakReference<CoinPendantView> weakReference = businessUIProxyLIZLLL.LIZ;
        if (weakReference == null) {
            if (interfaceC1033303uC == null) {
                campaignLogger.i("BusinessUIProxy", "handleCurBusinessSyncViewState businessViewWR null,return");
                return;
            }
        } else if (Intrinsics.areEqual(weakReference.get(), pendantView)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleCurBusinessSyncViewState owner:");
            if (interfaceC1033303uC != null) {
                numValueOf2 = Integer.valueOf(interfaceC1033303uC.priority());
            }
            sb2.append(numValueOf2);
            sb2.append(" same pendant,return");
            campaignLogger.i("BusinessUIProxy", StringBuilderCache.release(sb2));
            return;
        }
        OriginPendantUIHandler originPendantUIHandlerLJIIJ = businessUIProxyLIZLLL.LJIIJ();
        if (interfaceC1033303uC != null && (interfaceC1034303uMLIZLLL = interfaceC1033303uC.LIZLLL()) != null && interfaceC1034303uMLIZLLL.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        originPendantUIHandlerLJIIJ.LIZLLL(pendantView, false, true, !z);
        C1030803tn c1030803tn = new C1030803tn(4);
        if (interfaceC1033303uC == null) {
            FrameLayout frameLayoutLJFF = BusinessUIProxy.LJFF(pendantView);
            if (frameLayoutLJFF != null) {
                childCount = frameLayoutLJFF.getChildCount();
            } else {
                childCount = 0;
            }
            FrameLayout frameLayoutLIZLLL = BusinessUIProxy.LIZLLL(pendantView);
            if (frameLayoutLIZLLL != null) {
                childCount2 = frameLayoutLIZLLL.getChildCount();
            } else {
                childCount2 = 0;
            }
            FrameLayout pendantBusinessPreContainer$coin_release = pendantView.getPendantBusinessPreContainer$coin_release();
            if (pendantBusinessPreContainer$coin_release != null) {
                childCount3 = pendantBusinessPreContainer$coin_release.getChildCount();
            } else {
                childCount3 = 0;
            }
            if (childCount + childCount2 + childCount3 > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleCurBusinessSyncViewState remove all business veiw pendant:");
                sb3.append(pendantView);
                sb3.append(" extendCount:");
                sb3.append(childCount);
                sb3.append(" centerCount:");
                sb3.append(childCount2);
                campaignLogger.i("BusinessUIProxy", StringBuilderCache.release(sb3));
                FrameLayout frameLayoutLJFF2 = BusinessUIProxy.LJFF(pendantView);
                if (frameLayoutLJFF2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLJFF2);
                }
                FrameLayout frameLayoutLIZLLL2 = BusinessUIProxy.LIZLLL(pendantView);
                if (frameLayoutLIZLLL2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLIZLLL2);
                }
                FrameLayout pendantBusinessPreContainer$coin_release2 = pendantView.getPendantBusinessPreContainer$coin_release();
                if (pendantBusinessPreContainer$coin_release2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(pendantBusinessPreContainer$coin_release2);
                }
                businessUIProxyLIZLLL.LJIIJ().LIZLLL(pendantView, true, true, false);
            }
        } else {
            WeakReference<CoinPendantView> weakReference2 = businessUIProxyLIZLLL.LIZ;
            if (weakReference2 != null && (coinPendantView = weakReference2.get()) != null) {
                businessUIProxyLIZLLL.LJIIJ().LIZLLL(coinPendantView, true, true, !interfaceC1033303uC.LIZLLL().LIZLLL());
                interfaceC1033303uC.LJIIIIZZ().LIZIZ(BusinessUIProxy.LJ(coinPendantView, BusinessUIProxy.LJIIIIZZ(interfaceC1033303uC)), BusinessUIProxy.LJII(coinPendantView, BusinessUIProxy.LJIIJJI(interfaceC1033303uC)), BusinessUIProxy.LJI(coinPendantView, BusinessUIProxy.LJIIIZ(interfaceC1033303uC)), c1030803tn, coinPendantView.LJIL());
            }
            View viewLJ = BusinessUIProxy.LJ(pendantView, BusinessUIProxy.LJIIIIZZ(interfaceC1033303uC));
            View viewLJII = BusinessUIProxy.LJII(pendantView, BusinessUIProxy.LJIIJJI(interfaceC1033303uC));
            View viewLJI = BusinessUIProxy.LJI(pendantView, BusinessUIProxy.LJIIIZ(interfaceC1033303uC));
            C1034103uK c1034103uKLJIL = pendantView.LJIL();
            if (zAreEqual) {
                C1010503qW.LIZIZ(pendantView);
                if (viewLJ == null) {
                    viewLJ = BusinessUIProxy.LIZ(interfaceC1033303uC, pendantView);
                }
                if (viewLJII == null) {
                    viewLJII = BusinessUIProxy.LIZJ(interfaceC1033303uC, pendantView);
                }
                if (viewLJI == null) {
                    viewLJI = BusinessUIProxy.LIZIZ(interfaceC1033303uC, pendantView);
                }
                interfaceC1033303uC.LJIIIIZZ().LIZ(viewLJ, viewLJII, viewLJI, c1030803tn, c1034103uKLJIL);
                OriginPendantUIHandler originPendantUIHandlerLJIIJ2 = businessUIProxyLIZLLL.LJIIJ();
                originPendantUIHandlerLJIIJ2.getClass();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("handleCurBusinessSyncViewState ");
                sb4.append(pendantView);
                sb4.append(" curOwner:");
                sb4.append(interfaceC1033303uC);
                sb4.append(" pendantView:");
                sb4.append(pendantView);
                campaignLogger.i("OriginPendantUIHandler", StringBuilderCache.release(sb4));
                originPendantUIHandlerLJIIJ2.LIZ().LIZ();
                originPendantUIHandlerLJIIJ2.LJ(c1030803tn, interfaceC1033303uC, pendantView, zAreEqual);
            } else {
                interfaceC1033303uC.LJIIIIZZ().LIZIZ(viewLJ, viewLJII, viewLJI, c1030803tn, c1034103uKLJIL);
            }
        }
        businessUIProxyLIZLLL.LIZ = new WeakReference<>(pendantView);
    }

    public final void LJ(final C1033403uD coinResponse, final int i) {
        Intrinsics.checkNotNullParameter(coinResponse, "coinResponse");
        LJFF(new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager$taskResponse$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BusinessStateHandler businessStateHandler = this.this$0.LIZLLL;
                C1033403uD coinResponse2 = coinResponse;
                int i2 = i;
                businessStateHandler.getClass();
                Intrinsics.checkNotNullParameter(coinResponse2, "coinResponse");
                CoinPendantConf coinPendantConfLIZIZ = coinResponse2.LIZ().LIZIZ();
                Collection<InterfaceC1033303uC> collectionValues = ((BusinessOwnerHandler) businessStateHandler.b.getValue()).LIZ().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (InterfaceC1033303uC interfaceC1033303uC : collectionValues) {
                    if (coinPendantConfLIZIZ != null) {
                        interfaceC1033303uC.LJIIJ(coinPendantConfLIZIZ, false);
                    }
                    if (i2 == 0 && (interfaceC1033303uC instanceof InterfaceC1032503u4)) {
                        ((InterfaceC1032503u4) interfaceC1033303uC).LJIIIZ(coinResponse2);
                    }
                }
                this.this$0.LIZLLL.LIZIZ(i);
                return Unit.INSTANCE;
            }
        });
    }
}
