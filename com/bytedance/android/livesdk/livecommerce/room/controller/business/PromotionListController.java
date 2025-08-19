package com.bytedance.android.livesdk.livecommerce.room.controller.business;

import X.AbstractC623910OSk;
import X.C0G8C;
import X.C0OP6;
import X.C0OP7;
import X.C0OQ2;
import X.C0OV6;
import X.C0OWG;
import X.C0OWM;
import X.C0OXR;
import X.C0OY4;
import X.C1354970lFs;
import X.C1E84;
import X.C1E86;
import X.C1E87;
import X.C1H0X;
import X.C2219541BnB;
import X.C2236491CYq;
import X.C2271271DoQ;
import X.C2344151Gig;
import X.C2345401Gkh;
import X.C2345431Gkk;
import X.C2345451Gkm;
import X.C2345541Gkv;
import X.C2346411GmK;
import X.C2346421GmL;
import X.C2346451GmO;
import X.C2346531GmW;
import X.C2346561GmZ;
import X.C2400341Ir7;
import X.C623840OSd;
import X.C623880OSh;
import X.InterfaceC1702306eo;
import X.InterfaceC2344971Gk0;
import X.InterfaceC2345951Gla;
import X.InterfaceC621790OKg;
import X.InterfaceC622080OLj;
import X.InterfaceC625260OXp;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.IronListTaskStrategy;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.NodeType;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.model.ShortTouchCouponMsgEvent;
import com.bytedance.android.livesdk.livecommerce.skin.ECLiveListSkinUIHelper;
import com.bytedance.android.livesdk.livecommerce.skin.ECLiveSkinUtil;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveLayoutConfig;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dagger.internal.Preconditions;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class PromotionListController extends C0OXR {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f6861Y = 0;
    public String A;
    public String B;
    public String C;
    public boolean D;
    public Pair<Integer, Integer> E;
    public Pair<Integer, Integer> F;
    public C0OP6 G;
    public boolean H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f6862J;
    public LivePromotionListCacheCenter K;
    public InterfaceC2345951Gla L;
    public C0OQ2 M;
    public InterfaceC2344971Gk0 N;

    /* renamed from: O, reason: collision with root package name */
    public Boolean f6863O;
    public C2219541BnB<?> P;
    public final Map<String, Object> Q;
    public JSONArray R;
    public boolean S;
    public Function1<? super C2345451Gkm, Unit> T;
    public Function0<Unit> U;
    public String V;
    public C1E84 W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f6864X;
    public C0OWG c;
    public List<C0OY4> d;
    public boolean e;
    public String f;
    public String g;
    public long h;
    public int i;
    public int j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6865m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String q;
    public Runnable r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6866t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;
    public String y;
    public String z;

    @JvmStatic
    public static final C0OWG LJJJJJL() {
        return C623840OSd.LIZ();
    }

    @Deprecated(message = "减少使用此属性获取ligoContext, 在可以获取到PromotionListParams的地方请使用PromotionListParams.ligoContext")
    public static /* synthetic */ void LJJLIIIIJ() {
    }

    @JvmStatic
    public static final C0OWG LJLIIL(String str, String str2) {
        return C623840OSd.LIZIZ(str, str2);
    }

    @Deprecated(message = "Try to avoid using this directly out of XXXController, because it's strongly bound to the lifecycle of live room.", replaceWith = @ReplaceWith(expression = "getCurrentPromotionListFragment()", imports = {}))
    public static /* synthetic */ void LJLIL() {
    }

    public final String LJJIZ() {
        return this.C;
    }

    public final String LJJJ() {
        return this.B;
    }

    public final LivePromotionListCacheCenter LJJJI() {
        return this.K;
    }

    public final View LJJJIL() {
        return this.I;
    }

    public final View LJJJJ() {
        return this.f6862J;
    }

    public final String LJJJJI() {
        return this.V;
    }

    public final boolean LJJJJJ() {
        return this.v;
    }

    public final Runnable LJJJJL() {
        return this.r;
    }

    public final long LJJJJLI() {
        return this.h;
    }

    public final int LJJJJLL() {
        return this.f6866t;
    }

    public final boolean LJJJJZ() {
        return this.n;
    }

    public final boolean LJJJJZI() {
        return this.o;
    }

    public final boolean LJJJLIIL() {
        return this.H;
    }

    public final boolean LJJJLL() {
        return this.x;
    }

    public final String LJJJLZIJ() {
        return this.y;
    }

    public final String LJJJZ() {
        return this.f;
    }

    public final String LJJL() {
        return this.g;
    }

    public final C2219541BnB<?> LJJLI() {
        return this.P;
    }

    public final Map<String, Object> LJJLIIIJ() {
        return this.Q;
    }

    public final long LJJLIIIJILLIZJL() {
        return this.k;
    }

    public final C0OQ2 LJJLIIIJJI() {
        return this.M;
    }

    public final InterfaceC2344971Gk0 LJJLIIIJJIZ() {
        return this.N;
    }

    public final int LJJLIIIJL() {
        return this.j;
    }

    public final int LJJLIIIJLJLI() {
        return this.i;
    }

    public final InterfaceC2345951Gla LJJLIIIJLLLLLLLZ() {
        return this.L;
    }

    public final C1E84 LJJLIIJ() {
        return this.W;
    }

    public final List<C0OY4> LJJLIL() {
        return this.d;
    }

    public final boolean LJJLJ() {
        return this.f6864X;
    }

    public final C0OP6 LJJLJLI() {
        return this.G;
    }

    public final Function0<Unit> LJJLL() {
        return this.U;
    }

    public final Function1<C2345451Gkm, Unit> LJJZ() {
        return this.T;
    }

    public final boolean LJJZZI() {
        return this.l;
    }

    public final boolean LJJZZIII() {
        return this.f6865m;
    }

    public final String LJL() {
        return this.q;
    }

    public final JSONArray LJLI() {
        return this.R;
    }

    public final C0OWG LJLIIIL() {
        return this.c;
    }

    public final String LJLILLLLZI() {
        return this.A;
    }

    public final boolean LJLJI() {
        return this.e;
    }

    public final int LJLJJI() {
        return this.s;
    }

    public final Pair<Integer, Integer> LJLJJL() {
        return this.E;
    }

    public final Pair<Integer, Integer> LJLJJLL() {
        return this.F;
    }

    public final boolean LJLJLJ() {
        return this.w;
    }

    public final String LJLJLLL() {
        return this.z;
    }

    public final int LJLL() {
        return this.u;
    }

    public final boolean LJLLI() {
        return this.p;
    }

    public final boolean LJLLJ() {
        return this.D;
    }

    public final Boolean LJLZ() {
        return this.f6863O;
    }

    public final boolean LJZ() {
        return this.S;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onCreate() {
        super.onCreate();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroy() {
        super.onDestroy();
    }

    @JvmStatic
    public static final PromotionListController LJJIJL() {
        return ControllerCenter.LJIIIIZZ(null, null);
    }

    public final boolean LJJIJIL() {
        return LJIIZILJ();
    }

    private final ShortTouchCouponMsgEvent LJLJL() {
        return LJIIJJI().ql1().getValue();
    }

    public final boolean LJLLLLLL() {
        if (this.s == 2) {
            return true;
        }
        return false;
    }

    public final boolean LLJJLIIIJLLLLLLLZ() {
        if (this.w && !this.x) {
            return true;
        }
        return false;
    }

    private final boolean LJZI() {
        return LJIIJJI().kl1().getValue().booleanValue();
    }

    public final void LLJJJJ() {
        Map<String, String> mapLJIIL;
        String strTakeIfNotEmpty;
        if (LJJ() && (mapLJIIL = LJIIL()) != null && !this.H && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(mapLJIIL.get("store_id"))) != null) {
            this.z = strTakeIfNotEmpty;
            this.H = true;
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveAddress");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleEnterStoreInfo: storeId=");
            sb.append(strTakeIfNotEmpty);
            eCLoggerTag.d(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onWidgetLoadFinished() {
        super.onWidgetLoadFinished();
        int iLIZ = C1E87.LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                Runnable runnable = new Runnable() { // from class: X.1Gm8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LLJLLIL("first_comment_show_delay");
                    }
                };
                this.r = runnable;
                C0OP7.LIZ.postDelayed(runnable, PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        LLJLLIL("widget_load_finished");
    }

    private final void LJJJJIZL() {
        C1H0X c1h0x;
        if (C1E86.LIZ() > 0) {
            if (LJJIIJ().LJJIIJZLJL().LJJLIIIJLLLLLLLZ().LJI(IRelatedInfoManager$Scene.PROMOTION_LIST) == null && (c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class)) != null) {
                c1h0x.getSingleDictFeatureAsync("product_list_for_live_room_last_1cl_concat", "ecom_feature_infra", new ALambdaS935S0100000_51(this, 115), new JSONObject().put("author_id", LJJII()).put("room_id", LJJIIJZLJL()));
                return;
            }
            return;
        }
        this.R = null;
    }

    @Override // X.C0OXR
    public void LJIIJ() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        super.LJIIJ();
        this.I = null;
        this.f6862J = null;
        this.P = null;
        this.R = null;
        this.v = false;
        C0OWG c0owg = this.c;
        if (c0owg != null) {
            c0owg.dismissAllowingStateLoss();
        } else if (LJIJI()) {
            try {
                Context contextLJIIIZ = LJIIIZ();
                if ((contextLJIIIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIIIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("live_promotion_fragment")) != null) {
                    LLD(supportFragmentManager, fragmentFindFragmentByTag);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.pro98", "deswid2", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        this.c = null;
        InterfaceC622080OLj interfaceC622080OLj = (InterfaceC622080OLj) ECSdk.INSTANCE.getService(InterfaceC622080OLj.class);
        if (interfaceC622080OLj != null) {
            interfaceC622080OLj.onExitRoom();
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() {
        final long jElapsedRealtime;
        this.I = null;
        this.f6862J = null;
        this.P = null;
        Runnable runnable = this.r;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(C0OP7.LIZ, runnable);
        }
        this.r = null;
        if (this.h > 0) {
            final String strLJJIIJZLJL = LJJIIJZLJL();
            final String strLJJII = LJJII();
            final int i = this.i;
            final long j = this.k;
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.h;
            final boolean z = this.l;
            final boolean z2 = this.f6865m;
            final boolean z3 = this.n;
            final boolean z4 = this.o;
            final String str = this.q;
            Long l = LJIIJJI().el1().getValue().LIZ;
            if (l != null) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
            } else {
                jElapsedRealtime = -1;
            }
            new ECEventV3(strLJJIIJZLJL, strLJJII, i, j, jElapsedRealtime2, z, z2, z3, z4, str, jElapsedRealtime) { // from class: X.0OKj
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    String str2;
                    String str3;
                    String str4;
                    super("livesdk_room_promotion_list_trace");
                    Intrinsics.checkNotNullParameter(strLJJIIJZLJL, "roomId");
                    Intrinsics.checkNotNullParameter(strLJJII, "anchorId");
                    Intrinsics.checkNotNullParameter(str, "preloadTiming");
                    LIZLLL("room_id", strLJJIIJZLJL);
                    LIZLLL("anchor_id", strLJJII);
                    LIZIZ(i, "list_showed_times");
                    if (j > 0) {
                        LIZJ(j, "list_first_show_time");
                    }
                    LIZJ(jElapsedRealtime2, "live_room_duration");
                    String str5 = ProfileManager.VERSION;
                    if (!z) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    LIZLLL("preload_list_data", str2);
                    if (!z2) {
                        str3 = "0";
                    } else {
                        str3 = ProfileManager.VERSION;
                    }
                    LIZLLL("preload_list_layout", str3);
                    if (!z3) {
                        str4 = "0";
                    } else {
                        str4 = ProfileManager.VERSION;
                    }
                    LIZLLL("first_show_hit_cache_data", str4);
                    LIZLLL("first_show_hit_cache_layout", z4 ? str5 : "0");
                    LIZLLL("preload_timing", str);
                    if (jElapsedRealtime > 0) {
                        LIZJ(jElapsedRealtime, "preload_time_after_entering_room");
                    }
                }
            }.LJII();
        }
        this.h = -1L;
        this.i = 0;
        this.j = 0;
        this.k = -1L;
        this.l = false;
        this.f6865m = false;
        this.p = false;
        this.n = false;
        this.o = false;
        this.G = null;
        this.q = "";
        LivePromotionListCacheCenter livePromotionListCacheCenter = this.K;
        if (livePromotionListCacheCenter != null) {
            livePromotionListCacheCenter.LJIILIIL();
        }
        this.K = null;
        this.e = false;
        this.V = null;
        ((LinkedHashMap) this.Q).clear();
        C1E84 c1e84 = this.W;
        if (c1e84 != null) {
            ECLogService.INSTANCE.tag("LiveHover").i("Clear fragmentLifecycleCallback");
            FragmentManager fragmentManager = c1e84.LJIIIIZZ;
            if (fragmentManager != null) {
                fragmentManager.unregisterFragmentLifecycleCallbacks(c1e84.LJII);
            }
            ((ArrayList) c1e84.LJFF).clear();
            ((ArrayList) c1e84.LJ).clear();
            ((ArrayList) c1e84.LJI).clear();
        }
        this.f6864X = false;
        super.onExitRoom();
    }

    public final void LLFF(String str) {
        this.C = str;
    }

    public final void LLFFF(String str) {
        this.B = str;
    }

    public final void LLFII(LivePromotionListCacheCenter livePromotionListCacheCenter) {
        this.K = livePromotionListCacheCenter;
    }

    public final void LLFZ(View view) {
        this.I = view;
    }

    public final void LLI(View view) {
        this.f6862J = view;
    }

    public final void LLIFFJFJJ(String str) {
        this.V = str;
    }

    public final void LLII(boolean z) {
        this.v = z;
    }

    public final void LLIIII(Runnable runnable) {
        this.r = runnable;
    }

    public final void LLIIIILZ(long j) {
        this.h = j;
    }

    public final void LLIIIJ(int i) {
        this.f6866t = i;
    }

    public final void LLIIIL(boolean z) {
        this.n = z;
    }

    public final void LLIIIZ(boolean z) {
        this.o = z;
    }

    public final void LLIIJI(boolean z) {
        this.H = z;
    }

    public final void LLIIJLIL(boolean z) {
        this.x = z;
    }

    public final void LLIILII(String str) {
        this.f = str;
    }

    public final void LLIILZL(String str) {
        this.g = str;
    }

    public final void LLIIZ(C2219541BnB<?> c2219541BnB) {
        this.P = c2219541BnB;
    }

    public final void LLIL(Boolean bool) {
        this.f6863O = bool;
    }

    public final void LLILII(long j) {
        this.k = j;
    }

    public final void LLILIL(C0OQ2 c0oq2) {
        this.M = c0oq2;
    }

    public final void LLILL(InterfaceC2344971Gk0 interfaceC2344971Gk0) {
        this.N = interfaceC2344971Gk0;
    }

    public final void LLILLIZIL(int i) {
        this.j = i;
    }

    public final void LLILLJJLI(int i) {
        this.i = i;
    }

    public final void LLILLL(InterfaceC2345951Gla interfaceC2345951Gla) {
        this.L = interfaceC2345951Gla;
    }

    public final void LLILZ(C1E84 c1e84) {
        this.W = c1e84;
    }

    public final void LLILZLL(boolean z) {
        this.f6864X = z;
    }

    public final void LLIZ(boolean z) {
        this.S = z;
    }

    public final void LLIZLLLIL(C0OP6 c0op6) {
        this.G = c0op6;
    }

    public final void LLJIJIL(boolean z) {
        this.l = z;
    }

    public final void LLJILJIL(boolean z) {
        this.f6865m = z;
    }

    public final void LLJILLL(JSONArray jSONArray) {
        this.R = jSONArray;
    }

    public final void LLJJ(C0OWG c0owg) {
        this.c = c0owg;
    }

    public final void LLJJI(String str) {
        this.A = str;
    }

    public final void LLJJIII(boolean z) {
        this.e = z;
    }

    public final void LLJJIJI(int i) {
        this.s = i;
    }

    public final void LLJJIJIIJIL(Pair<Integer, Integer> pair) {
        this.E = pair;
    }

    public final void LLJJIJIL(Pair<Integer, Integer> pair) {
        this.F = pair;
    }

    public final void LLJJJ(boolean z) {
        this.w = z;
    }

    public final void LLJJJJJIL(int i) {
        this.u = i;
    }

    public final void LLJJJJLIIL(boolean z) {
        this.p = z;
    }

    public final void LLJJL(boolean z) {
        this.D = z;
    }

    public final void LLIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.y = str;
    }

    public final void LLILZIL(List<C0OY4> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.d = list;
    }

    public final void LLJ(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.U = function0;
    }

    public final void LLJI(Function1<? super C2345451Gkm, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.T = function1;
    }

    public final void LLJILJILJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q = str;
    }

    public final void LLJJJIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.z = str;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
    }

    public final void LJLLL(final List<String> list) {
        C0OQ2 c0oq2 = this.M;
        if (c0oq2 != null) {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            c0oq2.LIZIZ(list);
        } else {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            this.M = new C0OQ2(list) { // from class: X.0OPX
                public List<String> LIZ;
                public Map<String, ECLiveLayoutConfig> LIZIZ;
                public final C0OPY LIZJ;

                @Override // X.C0OQ2
                public final C0OPY LIZ() {
                    return this.LIZJ;
                }

                {
                    Intrinsics.checkNotNullParameter(list, "layoutTypes");
                    this.LIZ = list;
                    ECLiveSkinUtil.LIZ.getClass();
                    this.LIZIZ = ECLiveSkinUtil.LJ("list", list);
                    this.LIZJ = new C0OPY(this.LIZ);
                }

                @Override // X.C0OQ2
                public final void LIZIZ(List<String> layoutTypes) {
                    Intrinsics.checkNotNullParameter(layoutTypes, "layoutTypes");
                    ECLiveSkinUtil eCLiveSkinUtil = ECLiveSkinUtil.LIZ;
                    List<String> list2 = this.LIZ;
                    eCLiveSkinUtil.getClass();
                    if (!Intrinsics.areEqual(ECLiveSkinUtil.LJII(list2), ECLiveSkinUtil.LJII(layoutTypes))) {
                        this.LIZ = layoutTypes;
                        this.LIZIZ = ECLiveSkinUtil.LJ("list", layoutTypes);
                        C0OPY c0opy = this.LIZJ;
                        c0opy.getClass();
                        if (!Intrinsics.areEqual(ECLiveSkinUtil.LJII(c0opy.LIZ), ECLiveSkinUtil.LJII(layoutTypes))) {
                            c0opy.LIZ = layoutTypes;
                            c0opy.LIZIZ = ECLiveSkinUtil.LJ("promotion_card", layoutTypes);
                        }
                    }
                }
            };
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        super.onSpecificViewAttached(viewClassName);
        if (Intrinsics.areEqual(viewClassName, "cmd_first_chat_view_loaded") && C1E87.LIZ() == 2) {
            LLJLLIL("first_comment_show");
            LJJJJIZL();
        }
    }

    private final void LL(C2345401Gkh c2345401Gkh) {
        C2345431Gkk c2345431GkkLJJIJLIJ = LJJIJLIJ(c2345401Gkh);
        this.T = new ALambdaS523S0200000_51(this, c2345431GkkLJJIJLIJ, 11);
        this.U = AFLambdaS349S0000000_51.get$arr$(32);
        ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 116);
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(this, 130);
        LivePromotionListCacheCenter livePromotionListCacheCenter = this.K;
        if (livePromotionListCacheCenter != null) {
            livePromotionListCacheCenter.LJIILLIIL(c2345431GkkLJJIJLIJ, aLambdaS935S0100000_51, aLambdaS882S0100000_51);
        }
    }

    public final void LJLLLL(List<String> list) {
        InterfaceC2345951Gla interfaceC2345951Gla = this.L;
        if (interfaceC2345951Gla != null) {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            interfaceC2345951Gla.LIZIZ(list);
        } else {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            this.L = new ECLiveListSkinUIHelper(list, LJJIIJ().LJJIIJZLJL().LJJLIIIJ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionListController(InterfaceC625260OXp roomResources) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        this.d = new ArrayList();
        this.h = -1L;
        this.k = -1L;
        this.q = "";
        this.s = -1;
        this.f6866t = -1;
        this.u = -1;
        this.y = "";
        this.z = "";
        this.Q = new LinkedHashMap();
        this.T = AFLambdaS411S0000000_51.get$arr$(35);
        this.U = AFLambdaS349S0000000_51.get$arr$(31);
        C0OWM c0owmLIZ = C2400341Ir7.LIZ();
        Intrinsics.checkNotNullExpressionValue(c0owmLIZ, "create(...)");
        c0owmLIZ.LJII.LJFF.getClass();
        IronListTaskStrategy ironListTaskStrategy = new IronListTaskStrategy();
        Preconditions.checkNotNullFromProvides(ironListTaskStrategy);
        LLILL(ironListTaskStrategy);
        if (!ECAppInfoService.INSTANCE.isDyLite()) {
            this.N = null;
        }
    }

    private final void LLF(String str) {
        C2346411GmK c2346411GmKLJIILLIIL;
        String str2;
        C2346421GmL value;
        ECLivePerformanceMonitor value2;
        C2346421GmL value3;
        if (EComABUtils.isArsEnable() && (c2346411GmKLJIILLIIL = C2344151Gig.LIZJ(LJJIIJ().LJJII(), str).LJIILLIIL()) != null) {
            InterfaceC1702306eo<C2346421GmL> interfaceC1702306eoDl1 = c2346411GmKLJIILLIIL.dl1();
            if (interfaceC1702306eoDl1 != null && (value3 = interfaceC1702306eoDl1.getValue()) != null) {
                final Action action = Action.SHOP_LIST_OPEN;
                value3.LIZLLL(new C2346561GmZ(action) { // from class: X.1Gma
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(action, NodeType.START);
                        Intrinsics.checkNotNullParameter(action, "action");
                    }
                });
            }
            InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1();
            if (interfaceC1702306eoEl1 != null && (value2 = interfaceC1702306eoEl1.getValue()) != null) {
                str2 = value2.LIZJ;
            } else {
                str2 = null;
                if (c2346411GmKLJIILLIIL == null) {
                    return;
                }
            }
            InterfaceC1702306eo<C2346421GmL> interfaceC1702306eoDl12 = c2346411GmKLJIILLIIL.dl1();
            if (interfaceC1702306eoDl12 != null && (value = interfaceC1702306eoDl12.getValue()) != null) {
                value.LIZLLL(new C2346531GmW(Action.SHOP_LIST_OPEN, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_from", str2))));
            }
        }
    }

    private final C2345431Gkk LJJIJLIJ(C2345401Gkh c2345401Gkh) {
        String str;
        String strLJJIIZI;
        Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
        LiveListTabResortAbility liveListTabResortAbility = (LiveListTabResortAbility) C623880OSh.LIZ().LIZ().get("tab_resort");
        if (liveListTabResortAbility != null && liveListTabResortAbility.LIZLLL().LJFF() == 2) {
            str = liveListTabResortAbility.LIZJ;
        } else {
            str = null;
        }
        RealRoomController realRoomControllerLJJIIJ = LJJIIJ();
        String strLJJIIJZLJL = LJJIIJZLJL();
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            if (realRoomControllerLJJIIJ == null) {
                realRoomControllerLJJIIJ = ControllerCenter.LIZJ(null, null);
            }
        } else {
            realRoomControllerLJJIIJ = ControllerCenter.LIZJ(strLJJIIJZLJL, null);
        }
        JSONObject jSONObjectLJ = realRoomControllerLJJIIJ.LJJIIJZLJL().LJJLIIIJLLLLLLLZ().LJ(IRelatedInfoManager$Scene.PROMOTION_LIST);
        String str2 = c2345401Gkh.LIZJ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = c2345401Gkh.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = c2345401Gkh.LJ;
        if (str5 == null) {
            str5 = "";
        }
        C0OV6 c0ov6 = c2345401Gkh.LJJIII;
        if (c0ov6 == null || (strLJJIIZI = c0ov6.LJJIIZI()) == null) {
            strLJJIIZI = "";
        }
        String str6 = c2345401Gkh.LJIL;
        if (str6 != null) {
            str3 = str6;
        }
        boolean zIsLinkmic = c2345401Gkh.LIZ.isLinkmic();
        String str7 = c2345401Gkh.LJIIIIZZ;
        boolean z = c2345401Gkh.LJI;
        int i = c2345401Gkh.LJII;
        String str8 = c2345401Gkh.LJIILJJIL;
        C2236491CYq c2236491CYq = new C2236491CYq();
        C2271271DoQ c2271271DoQ = ControllerCenter.LIZ;
        String string = c2236491CYq.toString();
        ((HashMap) C2236491CYq.LIZIZ).put(string, c2236491CYq);
        return new C2345431Gkk(str2, str4, str5, str3, strLJJIIZI, zIsLinkmic, true, str7, z, i, str8, string, this.v, LJJIL(str, jSONObjectLJ, c2345401Gkh.LJIIIZ, c2345401Gkh.LJIIJ), this.e, null, 229376);
    }

    public final void LLJLLIL(String timing) {
        InterfaceC622080OLj interfaceC622080OLj;
        int iIntValue;
        IStrategyService strategyService;
        LiveData decision;
        Integer num;
        Intrinsics.checkNotNullParameter(timing, "timing");
        if (!this.p && LJJIIJ().LJJIIJZLJL().LJLJLJ() && !LJIIZILJ() && !LJIJJ() && LJJIIJ().LJJII().LJJJZ()) {
            this.q = timing;
            this.p = true;
            boolean zLIZIZ = C1E87.LIZIZ();
            Integer num2 = (Integer) EComABUtils.getLiveSettingValue("ec_live_list_cache_opt_client_ai", 0);
            if (num2 != null && num2.intValue() == 2) {
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null && (decision = strategyService.getDecision("ecom_live_list_preload_data", 1)) != null && (num = (Integer) decision.getValue()) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 1;
                }
                if (!zLIZIZ || iIntValue != 1) {
                    return;
                }
            } else if (!zLIZIZ) {
                return;
            }
            if (this.c == null && !this.l && !this.f6865m && (interfaceC622080OLj = (InterfaceC622080OLj) ECSdk.INSTANCE.getService(InterfaceC622080OLj.class)) != null) {
                interfaceC622080OLj.LIZ(LJJIIZ().getReportParams(), new ALambdaS935S0100000_51(this, 117));
            }
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onRoomStatusChanged(ECRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onRoomStatusChanged(state);
        if (LJJ() && LJIJI()) {
            InterfaceC621790OKg interfaceC621790OKgLJJIJLIJ = LJJIIJ().LJJII().LJJIJLIJ();
            if (interfaceC621790OKgLJJIJLIJ != null) {
                interfaceC621790OKgLJJIJLIJ.setRoomId(LJJIIJZLJL());
            }
            boolean zLIZ = C1354970lFs.LIZ(LJJIIJ().LJJIIJZLJL().LJJLIIIIJ());
            if (this.W == null && (zLIZ || ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_CARD_ADAPTATION() == 1)) {
                this.W = new C1E84(LJIIIZ(), LJJIIJZLJL(), LJJIIZI(), zLIZ);
            }
        }
        if (!LJIIZILJ() && this.K == null) {
            this.K = new LivePromotionListCacheCenter(LJJII(), LJJIII(), LJJIIJZLJL(), new ALambdaS845S0100000_14(this, BuildConfig.VERSION_CODE), new ALambdaS882S0100000_51(this, 129), LJJIIJ().LJJII());
        }
    }

    @JvmStatic
    public static final PromotionListController LJZL(String str, String str2) {
        return ControllerCenter.LJIIIIZZ(str, str2);
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
        this.G = null;
    }

    private final void LLD(FragmentManager fragmentManager, Fragment fragment) {
        if (fragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(fragment);
        fragmentTransactionBeginTransaction.commitNow();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String LJJIL(java.lang.String r3, org.json.JSONObject r4, java.lang.String r5, boolean r6) throws org.json.JSONException {
        /*
            r2 = this;
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r3)
            if (r0 != 0) goto L15
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r5)
            if (r0 != 0) goto L15
            if (r4 == 0) goto L13
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)
            return r0
        L13:
            r0 = 0
            return r0
        L15:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            if (r5 == 0) goto L26
            if (r6 == 0) goto L37
            java.lang.String r0 = "anchor_promotion_id"
        L20:
            org.json.JSONObject r0 = r1.put(r0, r5)
            if (r0 != 0) goto L2b
        L26:
            if (r4 == 0) goto L2b
            com.bytedance.android.ec.core.utils.StringExtensionsKt.LIZIZ(r1, r4)
        L2b:
            if (r3 == 0) goto L32
            java.lang.String r0 = "resort_promotion_category"
            r1.put(r0, r3)
        L32:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            return r0
        L37:
            java.lang.String r0 = "anchor_product_id"
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController.LJJIL(java.lang.String, org.json.JSONObject, java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x035b A[PHI: r33
      0x035b: PHI (r33v1 boolean) = (r33v0 boolean), (r33v6 boolean) binds: [B:108:0x029d, B:113:0x02ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06cc A[PHI: r29
      0x06cc: PHI (r29v3 java.lang.String) = (r29v2 java.lang.String), (r29v7 java.lang.String) binds: [B:247:0x06c8, B:165:0x0451] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06d2 A[PHI: r29 r30
      0x06d2: PHI (r29v4 java.lang.String) = (r29v3 java.lang.String), (r29v6 java.lang.String) binds: [B:250:0x06ce, B:168:0x0459] A[DONT_GENERATE, DONT_INLINE]
      0x06d2: PHI (r30v3 java.lang.String) = (r30v2 java.lang.String), (r30v5 java.lang.String) binds: [B:250:0x06ce, B:168:0x0459] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0756 A[Catch: all -> 0x0764, TryCatch #1 {all -> 0x0764, blocks: (B:258:0x074e, B:260:0x0756, B:261:0x0760), top: B:290:0x074e }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment LLJL(android.content.Context r76, final java.lang.String r77, com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams r78, boolean r79, X.C2345541Gkv r80, X.AbstractC623910OSk r81) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2151
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController.LLJL(android.content.Context, java.lang.String, com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams, boolean, X.1Gkv, X.0OSk):androidx.fragment.app.Fragment");
    }

    public final void LLJLILLLLZIIL(final Context context, final String openMethod, final IOpenPromotionListParams livePromotionListParams, final C2345541Gkv c2345541Gkv, final boolean z, final AbstractC623910OSk abstractC623910OSk, final Function0<Unit> function0, final Function1<? super Fragment, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openMethod, "openMethod");
        Intrinsics.checkNotNullParameter(livePromotionListParams, "livePromotionListParams");
        boolean zLJJJZ = LJJIIJ().LJJII().LJJJZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLivePromotionListFragment hasLogin=");
        sb.append(zLJJJZ);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "PromotionListController", false);
        if (!zLJJJZ) {
            ECLoginParams.Builder builder = ECLoginParams.Companion.builder();
            builder.setFromType(-1);
            builder.setEnterFrom("live_detail");
            builder.setActionType("livesdk_click_product");
            builder.setSource("live_list_card");
            C2346451GmO.LIZ(context, builder.build(), new C0G8C<ECIUser>() { // from class: X.1Gkx
                @Override // X.C0G8C, io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // X.C0G8C, io.reactivex.Observer
                public final void onNext(Object iUser) throws JSONException {
                    Intrinsics.checkNotNullParameter(iUser, "iUser");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    Fragment fragmentLLJL = this.LLJL(context, openMethod, livePromotionListParams, z, c2345541Gkv, abstractC623910OSk);
                    Function1<Fragment, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(fragmentLLJL);
                    }
                }
            });
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
        Fragment fragmentLLJL = LLJL(context, openMethod, livePromotionListParams, z, c2345541Gkv, abstractC623910OSk);
        if (function1 == null) {
            return;
        }
        function1.invoke(fragmentLLJL);
    }
}
