package com.ss.android.ugc.aweme.specact.xtab.container;

import X.C1157360g79;
import X.C14O7;
import X.C14YI;
import X.C1AZR;
import X.C1FOC;
import X.C1FOE;
import X.C1FOF;
import X.C1FOG;
import X.C1FOH;
import X.C2329561G0p;
import X.InterfaceC1418980mv7;
import X.InterfaceC2270251Dmm;
import X.InterfaceC2270331Dmu;
import X.InterfaceC2310151FNy;
import X.InterfaceC462501kK;
import X.InterfaceC463101kQ;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.CardCustomMonitorKey;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor;
import com.ss.android.ugc.aweme.specact.xtab.container.FeedTabCampaignHelper;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class FeedTabCampaignHelper implements InterfaceC2310151FNy {
    public static final /* synthetic */ int LJJIII = 0;
    public final int LIZ;
    public final String LIZIZ;
    public HybridCard LIZJ;
    public Context LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public String LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final C1FOG LJIJ;
    public C1FOH LJIJI;
    public final C1FOF LJIJJ;
    public final C1FOE LJIJJLI;
    public int LJIL;
    public final C1FOC LJJ;
    public long LJJI;
    public int LJJIFFI;
    public boolean LJJII;

    public final boolean LJI() {
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard == null || hybridCard.getDestroyedFlag()) {
            return false;
        }
        return true;
    }

    public final Handler LJIIIIZZ() {
        return (Handler) this.LJIIZILJ.getValue();
    }

    @Override // X.InterfaceC2310151FNy
    public final void onDestroy() {
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.LIZJ = null;
    }

    public final void LJIILIIL() {
        LJIIIIZZ().postDelayed(this.LJIJJLI, 1000 * this.LJIILIIL);
    }

    @Override // X.InterfaceC2310151FNy
    public final HybridCard LIZJ() {
        int iHashCode;
        if (!LJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FeedTabStable] ");
            HybridCard hybridCard = this.LIZJ;
            if (hybridCard != null) {
                iHashCode = hybridCard.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            sb.append(" getHybridCard  hybrid不存在，重新创建 ");
            C1AZR.LIZIZ(StringBuilderCache.release(sb));
            Context context = this.LIZLLL;
            if (context != null) {
                LJII(context, false);
            }
        }
        return this.LIZJ;
    }

    public final void LJIILJJIL() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] ");
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            iHashCode = hybridCard.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" releaseHybridCard  开始销毁hybrid ");
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        HybridCard hybridCard2 = this.LIZJ;
        if (hybridCard2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(hybridCard2);
        }
        HybridCard hybridCard3 = this.LIZJ;
        if (hybridCard3 != null) {
            hybridCard3.release();
        }
        this.LIZJ = null;
    }

    @Override // X.InterfaceC2310151FNy
    public final void LIZIZ() {
        int iHashCode;
        if (!this.LJFF) {
            return;
        }
        int iHashCode2 = 0;
        this.LJFF = false;
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIILJJIL(FrameTabReporter.LIZJ(this.LIZ));
        C1FOG c1fog = this.LJIJ;
        CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
        CampaignPageReleaseMemoryMonitor.LIZ(c1fog);
        LJIIIIZZ().postDelayed(this.LJIJJ, 1000 * this.LJIILJJIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] ");
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            iHashCode = hybridCard.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" onPageHidden  页面不可见状态添加销毁页面内存监听 内存阈值");
        sb.append(this.LJIILL);
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[FeedTabStable] ");
        HybridCard hybridCard2 = this.LIZJ;
        if (hybridCard2 != null) {
            iHashCode2 = hybridCard2.hashCode();
        }
        sb2.append(iHashCode2);
        sb2.append(" onPageHidden  开始不可见销毁倒计时，时间阈值");
        sb2.append(this.LJIILJJIL);
        sb2.append(' ');
        C1AZR.LIZIZ(StringBuilderCache.release(sb2));
    }

    public final boolean LJFF() {
        String str;
        Object objLIZ = C1AZR.LIZ("live_tab_activity_schema");
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
        int iHashCode = 0;
        if (!Intrinsics.areEqual(objLIZ, this.LJIILLIIL)) {
            Object objLIZ2 = C1AZR.LIZ("live_tab_activity_schema");
            if (objLIZ2 instanceof String) {
                str = (String) objLIZ2;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[FeedTabStable] ");
                HybridCard hybridCard = this.LIZJ;
                if (hybridCard != null) {
                    iHashCode = hybridCard.hashCode();
                }
                sb.append(iHashCode);
                sb.append(" checkAndRefreshSchema  schema配置发生变化，更新schema");
                C1AZR.LIZIZ(StringBuilderCache.release(sb));
                Object objLIZ3 = C1AZR.LIZ("live_tab_activity_schema");
                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
                this.LJIILLIIL = (String) objLIZ3;
                return true;
            }
        }
        return false;
    }

    public final void LJIIL() {
        int iHashCode;
        if (!this.LJIIIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] ");
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            iHashCode = hybridCard.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" createHybridCard  插件加载成功");
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIJJ(this.LIZ, "success", null, 28);
        C1FOH c1foh = this.LJIJI;
        if (c1foh != null) {
            c1foh.LJ();
        }
        this.LJJIFFI = 0;
        this.LJIIIZ = false;
        Context context = this.LIZLLL;
        if (context != null) {
            LJIIIZ(context, !this.LJFF);
        } else {
            C1AZR.LIZIZ("schema is empty");
        }
    }

    @Override // X.InterfaceC2310151FNy
    public final void LIZ() {
        int iHashCode;
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        this.LJI = true;
        if (!this.LJIIIIZZ) {
            if (this.LJII) {
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJI(this.LIZ, "success", "", "", null);
            } else {
                Map<String, Boolean> map2 = FrameTabReporter.LIZ;
                FrameTabReporter.LJI(this.LIZ, "failed", "", "", null);
            }
        }
        QmiHandler.removeCallbacks2(LJIIIIZZ(), this.LJIJJ);
        C1FOG c1fog = this.LJIJ;
        CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
        CampaignPageReleaseMemoryMonitor.LJFF(c1fog);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] ");
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            iHashCode = hybridCard.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" onPageShow  取消页面不可见状态销毁页面内存监听 ");
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        LJIIJJI("live_activity_tab_container_show", new HashMap<>());
        HybridCard hybridCard2 = this.LIZJ;
        if (hybridCard2 != null) {
            hybridCard2.setCustomMonitorKey(CardCustomMonitorKey.IsUserOpen, ProfileManager.VERSION);
        }
        HybridCard hybridCard3 = this.LIZJ;
        if (hybridCard3 != null) {
            CardCustomMonitorKey cardCustomMonitorKey = CardCustomMonitorKey.RealOpenTime;
            long jCurrentTimeMillis = this.LJJI;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            hybridCard3.setCustomMonitorKey(cardCustomMonitorKey, Long.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // X.InterfaceC2310151FNy
    public final void LIZLLL(C1FOH hybridLifeCallback) {
        Intrinsics.checkNotNullParameter(hybridLifeCallback, "hybridLifeCallback");
        this.LJIJI = hybridLifeCallback;
    }

    @Override // X.InterfaceC2310151FNy
    public final void onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZLLL == null) {
            this.LIZLLL = context;
            C1AZR.LIZIZ("[FeedTabStable] onCreateView update context");
        }
    }

    @Override // X.InterfaceC2310151FNy
    public final void LJ(boolean z) {
        int iHashCode;
        int iHashCode2;
        this.LJIIJJI = System.currentTimeMillis();
        LJIIJJI("live_activity_tab_container_load", new HashMap<>());
        int iHashCode3 = 0;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FeedTabStable] ");
            HybridCard hybridCard = this.LIZJ;
            if (hybridCard != null) {
                iHashCode2 = hybridCard.hashCode();
            } else {
                iHashCode2 = 0;
            }
            sb.append(iHashCode2);
            sb.append(" loadHybrid  开始加载 非预加载方式");
            C1AZR.LIZIZ(StringBuilderCache.release(sb));
            QmiHandler.removeCallbacks2(LJIIIIZZ(), this.LJIJJLI);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[FeedTabStable] ");
            HybridCard hybridCard2 = this.LIZJ;
            if (hybridCard2 != null) {
                iHashCode = hybridCard2.hashCode();
            } else {
                iHashCode = 0;
            }
            sb2.append(iHashCode);
            sb2.append(" loadHybrid  开始加载 预加载方式 配置内存阈值");
            sb2.append(this.LJIIL);
            sb2.append(" &剩余可用内存");
            CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
            sb2.append(CampaignPageReleaseMemoryMonitor.LJ(false));
            C1AZR.LIZIZ(StringBuilderCache.release(sb2));
            CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor2 = CampaignPageReleaseMemoryMonitor.LIZ;
            if (CampaignPageReleaseMemoryMonitor.LJ(false) < this.LJIIL) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[FeedTabStable] ");
                HybridCard hybridCard3 = this.LIZJ;
                if (hybridCard3 != null) {
                    iHashCode3 = hybridCard3.hashCode();
                }
                sb3.append(iHashCode3);
                sb3.append(" loadHybrid  开始加载 不满足预加载条件 ");
                C1AZR.LIZIZ(StringBuilderCache.release(sb3));
                return;
            }
        }
        LJFF();
        Context context = this.LIZLLL;
        if (context != null) {
            LJII(context, z);
        }
    }

    @Override // X.InterfaceC2310151FNy
    public final void reload(boolean z) {
        this.LJIIJJI = System.currentTimeMillis();
        LJIIJJI("live_activity_tab_container_load", new HashMap<>());
        LJFF();
        Uri uri = Uri.parse(this.LJIILLIIL);
        new HashMap().put("refresh_type", String.valueOf(z ? 1 : 0));
        boolean z2 = true;
        if (!z) {
            String str = (String) C1AZR.LIZ("live_tab_activity_schema");
            if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, this.LJIILLIIL)) {
                this.LJIIIIZZ = true;
                LJIILJJIL();
                C1AZR.LIZIZ("[FeedTabStable] reLoad because schema changed");
                LJIIJ(2, uri);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LJ;
        if (j == 0 || jCurrentTimeMillis - j > 2000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FeedTabStable] isFastClick ");
            sb.append(jCurrentTimeMillis - this.LJ);
            sb.append("ms ");
            C1AZR.LIZIZ(StringBuilderCache.release(sb));
            z2 = false;
        }
        this.LJ = jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[FeedTabStable] isFastClick ");
        sb2.append(z2);
        C1AZR.LIZIZ(StringBuilderCache.release(sb2));
        if (z2) {
            return;
        }
        HybridCard hybridCardLIZJ = LIZJ();
        if (hybridCardLIZJ != null) {
            hybridCardLIZJ.updateParam("fromRefresh", ProfileManager.VERSION);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[FeedTabStable] reLoad fromRefresh 1 url:");
        sb3.append(uri);
        C1AZR.LIZIZ(StringBuilderCache.release(sb3));
    }

    public final void LJIIJJI(String str, HashMap<String, String> map) {
        String str2 = this.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        map.put("tab_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.specact.xtab.container.FeedTabCampaignHelper", "com.ss.android.ugc.aweme.specact.xtab.container.FeedTabCampaignHelper", "logEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    @Override // X.InterfaceC2310151FNy
    public final void updateScreenMetrics(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] updateScreenMetrics widthPixels");
        sb.append(i);
        sb.append(" heightPixels");
        sb.append(i2);
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        HybridCard hybridCardLIZJ = LIZJ();
        if (hybridCardLIZJ != null) {
            hybridCardLIZJ.updateScreenMetrics(i, i2);
        }
    }

    public final void LJIIJ(int i, Uri uri) {
        int iHashCode;
        if (uri == null) {
            return;
        }
        uri.getQueryParameter("url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] ");
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            iHashCode = hybridCard.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" loadUrl schema:");
        sb.append(uri);
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    map.put("load_type", "fromrefresh");
                }
            } else {
                map.put("load_type", "isPreload");
            }
        } else {
            map.put("load_type", "default");
        }
        HybridCard hybridCardLIZJ = LIZJ();
        if (hybridCardLIZJ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load-");
            sb2.append(uri);
            C1AZR.LIZIZ(StringBuilderCache.release(sb2));
            LJFF();
            hybridCardLIZJ.loadSchema(uri, null);
        }
    }

    public final void LJII(final Context context, final boolean z) {
        int iHashCode;
        long jCurrentTimeMillis;
        IHostBusiness iHostBusiness;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] ");
        HybridCard hybridCard = this.LIZJ;
        int iHashCode2 = 0;
        if (hybridCard != null) {
            iHashCode = hybridCard.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" createHybridCard  hybrid开始创建");
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        if (z) {
            jCurrentTimeMillis = 0;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.LJJI = jCurrentTimeMillis;
        LiveOuterService.LLLLLLIL().LLIILZL();
        C2329561G0p c2329561G0p = C2329561G0p.LIZ;
        if (LJI()) {
            if (this.LJI) {
                HybridCard hybridCard2 = this.LIZJ;
                if (hybridCard2 == null || hybridCard2.getParent() == null) {
                    try {
                        if (!SettingsManager.getInstance().getBooleanValue("live_login_container_check_setting", true)) {
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.ex.liv487", "enalivlogcon4ch", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.LJIIIIZZ = true;
        if (LiveOuterService.LLLLLLIL().LLF().LIZLLL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[FeedTabStable] ");
            HybridCard hybridCard3 = this.LIZJ;
            if (hybridCard3 != null) {
                iHashCode2 = hybridCard3.hashCode();
            }
            sb2.append(iHashCode2);
            sb2.append(" createHybridCard  lynx已初始化，开始下一步initHybridComponent");
            C1AZR.LIZIZ(StringBuilderCache.release(sb2));
            LJIIIZ(context, z);
            return;
        }
        if (c2329561G0p.LIZJ() && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null && !iHostBusiness.checkLynxPlugin()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[FeedTabStable] ");
            HybridCard hybridCard4 = this.LIZJ;
            if (hybridCard4 != null) {
                iHashCode2 = hybridCard4.hashCode();
            }
            sb3.append(iHashCode2);
            sb3.append(" createHybridCard  插件就绪，lynx未初始化");
            C1AZR.LIZIZ(StringBuilderCache.release(sb3));
            C1FOH c1foh = this.LJIJI;
            if (c1foh != null) {
                c1foh.LJIILJJIL();
            }
            if (this.LJJIFFI > 5) {
                C1FOH c1foh2 = this.LJIJI;
                if (c1foh2 != null) {
                    c1foh2.LIZLLL();
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("error_code", "102");
                map.put("error_msg", "lynx 初始化重试超阈值");
                LJIIJJI("live_activity_tab_container_show_error", map);
            }
            this.LJJIFFI++;
            LJIIIIZZ().postDelayed(new Runnable() { // from class: X.1FOI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII(context, z);
                }
            }, this.LJJIFFI * 2000);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[FeedTabStable] ");
        HybridCard hybridCard5 = this.LIZJ;
        if (hybridCard5 != null) {
            iHashCode2 = hybridCard5.hashCode();
        }
        sb4.append(iHashCode2);
        sb4.append(" createHybridCard  插件未就绪，尝试加载插件");
        C1AZR.LIZIZ(StringBuilderCache.release(sb4));
        C1FOH c1foh3 = this.LJIJI;
        if (c1foh3 != null) {
            c1foh3.LJIILJJIL();
        }
        if (!this.LJIIIZ) {
            this.LJIIIZ = true;
            Map<String, Boolean> map2 = FrameTabReporter.LIZ;
            FrameTabReporter.LJIJI(FrameTabReporter.LIZJ(this.LIZ), "start", null, null, null, "plugin_live");
        }
        c2329561G0p.LJFF(new InterfaceC2270251Dmm() { // from class: X.1FOD
            @Override // X.InterfaceC2270251Dmm
            public final void onDownloadProgressUpdate(int i) {
                int iHashCode3;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[FeedTabStable] ");
                HybridCard hybridCard6 = this.LIZ.LIZJ;
                if (hybridCard6 != null) {
                    iHashCode3 = hybridCard6.hashCode();
                } else {
                    iHashCode3 = 0;
                }
                sb5.append(iHashCode3);
                sb5.append(" createHybridCard  插件加载中");
                sb5.append(i);
                sb5.append(" %");
                C1AZR.LIZIZ(StringBuilderCache.release(sb5));
                C1FOH c1foh4 = this.LIZ.LJIJI;
                if (c1foh4 != null) {
                    c1foh4.LIZJ(i);
                }
                if (i == 100) {
                    FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                    if (!feedTabCampaignHelper.LJJII) {
                        feedTabCampaignHelper.LJJII = true;
                        feedTabCampaignHelper.LJIIIIZZ().post(this.LIZ.LJJ);
                    }
                }
            }
        }, new InterfaceC2270331Dmu() { // from class: X.1FOB
            @Override // X.InterfaceC2270331Dmu
            public final void onSuccess() {
                QmiHandler.removeCallbacks2(this.LIZ.LJIIIIZZ(), this.LIZ.LJJ);
                this.LIZ.LJIIL();
            }

            @Override // X.InterfaceC2270331Dmu
            public final void onFail(int i) {
                int iHashCode3;
                QmiHandler.removeCallbacks2(this.LIZ.LJIIIIZZ(), this.LIZ.LJJ);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[FeedTabStable] ");
                HybridCard hybridCard6 = this.LIZ.LIZJ;
                if (hybridCard6 != null) {
                    iHashCode3 = hybridCard6.hashCode();
                } else {
                    iHashCode3 = 0;
                }
                sb5.append(iHashCode3);
                sb5.append(" createHybridCard  插件加载失败");
                C1AZR.LIZIZ(StringBuilderCache.release(sb5));
                Map<String, Boolean> map3 = FrameTabReporter.LIZ;
                int i2 = this.LIZ.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("errorCode:");
                sb6.append(i);
                FrameTabReporter.LJIJJ(i2, "failed", StringBuilderCache.release(sb6), 24);
                int i3 = this.LIZ.LIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("errorCode:");
                sb7.append(i);
                FrameTabReporter.LJI(i3, "failed", null, null, StringBuilderCache.release(sb7));
                C1FOH c1foh4 = this.LIZ.LJIJI;
                if (c1foh4 != null) {
                    c1foh4.LJIIIZ();
                }
                FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                feedTabCampaignHelper.LJII = false;
                feedTabCampaignHelper.LJIIIIZZ = false;
                feedTabCampaignHelper.LJIIIZ = false;
                C1AZR.LIZIZ("lynx or live initialed failed");
                FeedTabCampaignHelper feedTabCampaignHelper2 = this.LIZ;
                HashMap<String, String> map4 = new HashMap<>();
                map4.put("error_code", "101");
                map4.put("error_msg", String.valueOf(i));
                feedTabCampaignHelper2.LJIIJJI("live_activity_tab_container_show_error", map4);
            }
        }, 2, new String[]{"m.l.lynx.svs.impl"});
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.14M3] */
    public final void LJIIIZ(Context context, final boolean z) {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedTabStable] ");
        HybridCard hybridCard = this.LIZJ;
        int iHashCode4 = 0;
        if (hybridCard != null) {
            iHashCode = hybridCard.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" initHybridComponent  开始初始化hybrid组件 url是");
        sb.append(this.LJIILLIIL);
        C1AZR.LIZIZ(StringBuilderCache.release(sb));
        if (LJI() && LJFF()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[FeedTabStable] ");
            HybridCard hybridCard2 = this.LIZJ;
            if (hybridCard2 != null) {
                iHashCode3 = hybridCard2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            sb2.append(iHashCode3);
            sb2.append(" initHybridComponent  hybrid已存在直接开始load");
            C1AZR.LIZIZ(StringBuilderCache.release(sb2));
            LJIIJ(0, Uri.parse(this.LJIILLIIL));
            return;
        }
        Uri element = Uri.parse(this.LJIILLIIL);
        if (z) {
            element = element.buildUpon().appendQueryParameter("inPrerender", ProfileManager.VERSION).build();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[FeedTabStable] ");
        HybridCard hybridCard3 = this.LIZJ;
        if (hybridCard3 != null) {
            iHashCode2 = hybridCard3.hashCode();
        } else {
            iHashCode2 = 0;
        }
        sb3.append(iHashCode2);
        sb3.append(" initHybridComponent  hybrid不存在开始创建hybrid");
        C1AZR.LIZIZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[FeedTabStable] ");
        HybridCard hybridCard4 = this.LIZJ;
        if (hybridCard4 != null) {
            iHashCode4 = hybridCard4.hashCode();
        }
        sb4.append(iHashCode4);
        sb4.append(' ');
        sb4.append(LiveOuterService.LLLLLLIL().LLF().getClass().getName());
        C1AZR.LIZIZ(StringBuilderCache.release(sb4));
        C14O7 c14o7LLF = LiveOuterService.LLLLLLIL().LLF();
        Intrinsics.checkNotNullExpressionValue(element, "element");
        HybridCard hybridCardLIZIZ = c14o7LLF.LIZIZ(context, element, new CommonLifecycle() { // from class: X.1FOA
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onRelease() {
                FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                feedTabCampaignHelper.LIZJ = null;
                C1FOH c1foh = feedTabCampaignHelper.LJIJI;
                if (c1foh != null) {
                    c1foh.LJFF();
                }
                C1AZR.LIZIZ("[FeedTabStable] livesdk_feedtab_page_lynx_release");
                super.onRelease();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(final View view) {
                super.onLoadSuccess(view);
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJIILL(this.LIZ.LIZ, "success", null, null, null);
                FrameTabReporter.LJI(this.LIZ.LIZ, "success", "", "", null);
                FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                HashMap<String, String> map2 = new HashMap<>();
                FeedTabCampaignHelper feedTabCampaignHelper2 = this.LIZ;
                map2.put("duration", String.valueOf(System.currentTimeMillis() - feedTabCampaignHelper2.LJIIJJI));
                feedTabCampaignHelper2.LJIIJJI = 0L;
                feedTabCampaignHelper.LJIIJJI("live_activity_tab_content_show_duration", map2);
                FeedTabCampaignHelper feedTabCampaignHelper3 = this.LIZ;
                int iHashCode5 = 0;
                feedTabCampaignHelper3.LJIIIIZZ = false;
                feedTabCampaignHelper3.LJII = true;
                feedTabCampaignHelper3.LJIIJ = false;
                if (view != null) {
                    if (z) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1Cb9
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                view.requestLayout();
                            }
                        });
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[FeedTabStable] ");
                    HybridCard hybridCard5 = feedTabCampaignHelper3.LIZJ;
                    if (hybridCard5 != null) {
                        iHashCode5 = hybridCard5.hashCode();
                    }
                    sb5.append(iHashCode5);
                    sb5.append(" annieService.getHybridCard.onLoadSuccess");
                    C1AZR.LIZIZ(StringBuilderCache.release(sb5));
                    C1FOH c1foh = feedTabCampaignHelper3.LJIJI;
                    if (c1foh != null) {
                        c1foh.LJIIIIZZ(feedTabCampaignHelper3.LIZJ);
                    }
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                int iHashCode5;
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[FeedTabStable] ");
                HybridCard hybridCard5 = this.LIZ.LIZJ;
                if (hybridCard5 != null) {
                    iHashCode5 = hybridCard5.hashCode();
                } else {
                    iHashCode5 = 0;
                }
                sb5.append(iHashCode5);
                sb5.append(" annieService.getHybridCard.onFallback  errorCode:");
                sb5.append(i);
                sb5.append(",errorMessage:");
                sb5.append(errorMessage);
                C1AZR.LIZIZ(StringBuilderCache.release(sb5));
                FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                C1FOH c1foh = feedTabCampaignHelper.LJIJI;
                if (c1foh != null) {
                    c1foh.LJIIL(feedTabCampaignHelper.LIZJ);
                }
                return super.onFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                int iHashCode5;
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[FeedTabStable] ");
                HybridCard hybridCard5 = this.LIZ.LIZJ;
                if (hybridCard5 != null) {
                    iHashCode5 = hybridCard5.hashCode();
                } else {
                    iHashCode5 = 0;
                }
                sb5.append(iHashCode5);
                sb5.append(" annieService.getHybridCard.onContainerError errorCode:");
                sb5.append(i);
                sb5.append(",errorMessage:");
                sb5.append(errorMessage);
                C1AZR.LIZIZ(StringBuilderCache.release(sb5));
                super.onContainerError(view, i, errorMessage);
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                int i2 = this.LIZ.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("errorCode:");
                sb6.append(i);
                sb6.append(",errorMessage:");
                sb6.append(errorMessage);
                FrameTabReporter.LJIILL(i2, "failed", StringBuilderCache.release(sb6), null, null);
                int i3 = this.LIZ.LIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("errorCode:");
                sb7.append(i);
                sb7.append(",errorMessage:");
                sb7.append(errorMessage);
                FrameTabReporter.LJI(i3, "failed", StringBuilderCache.release(sb7), "", null);
                FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                feedTabCampaignHelper.LJIIIIZZ = false;
                feedTabCampaignHelper.LJII = false;
                feedTabCampaignHelper.LJIIJ = false;
                C1FOH c1foh = feedTabCampaignHelper.LJIJI;
                if (c1foh != null) {
                    c1foh.LIZLLL();
                }
                FeedTabCampaignHelper feedTabCampaignHelper2 = this.LIZ;
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("error_code", String.valueOf(i));
                map2.put("error_msg", errorMessage);
                feedTabCampaignHelper2.LJIIJJI("live_activity_tab_container_show_error", map2);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                int iHashCode5;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[FeedTabStable] ");
                HybridCard hybridCard5 = this.LIZ.LIZJ;
                if (hybridCard5 != null) {
                    iHashCode5 = hybridCard5.hashCode();
                } else {
                    iHashCode5 = 0;
                }
                sb5.append(iHashCode5);
                sb5.append(" annieService.getHybridCard.onLoadFail reason:");
                sb5.append(str2);
                sb5.append(",url:");
                sb5.append(str);
                C1AZR.LIZIZ(StringBuilderCache.release(sb5));
                super.onLoadFail(view, str, str2);
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                int i = this.LIZ.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("reason:");
                sb6.append(str2);
                sb6.append(",url:");
                sb6.append(str);
                FrameTabReporter.LJIILL(i, "failed", StringBuilderCache.release(sb6), null, null);
                int i2 = this.LIZ.LIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("reason:");
                sb7.append(str2);
                sb7.append(",url:");
                sb7.append(str);
                FrameTabReporter.LJI(i2, "failed", StringBuilderCache.release(sb7), "", null);
                FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                feedTabCampaignHelper.LJIIIIZZ = false;
                feedTabCampaignHelper.LJII = false;
                feedTabCampaignHelper.LJIIJ = false;
                C1FOH c1foh = feedTabCampaignHelper.LJIJI;
                if (c1foh != null) {
                    c1foh.LIZLLL();
                }
                FeedTabCampaignHelper feedTabCampaignHelper2 = this.LIZ;
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("error_code", "103");
                if (str2 == null) {
                    str2 = "";
                }
                map2.put("error_msg", str2);
                feedTabCampaignHelper2.LJIIJJI("live_activity_tab_container_show_error", map2);
            }
        });
        this.LIZJ = hybridCardLIZIZ;
        if (hybridCardLIZIZ != null) {
            this.LJ = System.currentTimeMillis();
            if (!this.LJIIJ) {
                this.LJIIJ = true;
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJIILL(this.LIZ, "start", null, null, "annie");
            }
            LJIIJ(z ? 1 : 0, element);
            final ?? r2 = new BaseStatelessMethod<Object, Object>() { // from class: X.14M3
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final Object invoke(Object params, CallContext context2) throws JSONException {
                    Bundle routeParams;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
                    if (iHomePageRouteServiceLJIIIIZZ != null) {
                        routeParams = iHomePageRouteServiceLJIIIIZZ.getRouteParams();
                    } else {
                        routeParams = null;
                    }
                    String string = "";
                    if (routeParams != null) {
                        string = routeParams.getString("enter_from", "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("enter_from", string);
                    return jSONObject;
                }
            };
            HybridCard hybridCardLIZJ = LIZJ();
            if (hybridCardLIZJ != null) {
                hybridCardLIZJ.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.0mzD
                    public final /* synthetic */ String a = "getLandingEnv";

                    @Override // X.InterfaceC1418980mv7
                    public final void onJSBridgeCreated(IJSBridgeManager manager) {
                        Intrinsics.checkNotNullParameter(manager, "manager");
                        manager.registerMethod(this.a, r2);
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1FOG] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.1FOF] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.1FOE] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.1FOC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.07wr] */
    public FeedTabCampaignHelper(Context context, String schema, String containerType, int i, String tabId) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Integer num;
        int iIntValue4;
        String str;
        Integer num2;
        Integer num3;
        Integer num4;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = i;
        this.LIZIZ = tabId;
        this.LJIIIIZZ = true;
        Object objLIZ = C1AZR.LIZ("live_feed_recreate_remain_memory");
        if ((objLIZ instanceof Integer) && (num4 = (Integer) objLIZ) != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = 1024;
        }
        this.LJIIL = iIntValue;
        Object objLIZ2 = C1AZR.LIZ("live_cold_boot_delay_time");
        if ((objLIZ2 instanceof Integer) && (num3 = (Integer) objLIZ2) != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 30;
        }
        this.LJIILIIL = iIntValue2;
        Object objLIZ3 = C1AZR.LIZ("live_timeout_destroy_tab");
        if ((objLIZ3 instanceof Integer) && (num2 = (Integer) objLIZ3) != null) {
            iIntValue3 = num2.intValue();
        } else {
            iIntValue3 = 86400;
        }
        this.LJIILJJIL = iIntValue3;
        Object objLIZ4 = C1AZR.LIZ("live_remaining_memory_destroy_tab");
        if (objLIZ4 instanceof Integer) {
            num = (Integer) objLIZ4;
        } else {
            num = null;
        }
        if (num != null) {
            iIntValue4 = num.intValue();
        } else {
            iIntValue4 = 0;
        }
        this.LJIILL = iIntValue4;
        Object objLIZ5 = C1AZR.LIZ("live_tab_activity_schema");
        if (objLIZ5 instanceof String) {
            str = (String) objLIZ5;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            Object objLIZ6 = C1AZR.LIZ("live_tab_activity_schema");
            if (objLIZ6 instanceof String) {
                schema = (String) objLIZ6;
            } else {
                schema = null;
            }
        }
        this.LJIILLIIL = schema;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.specact.xtab.container.FeedTabCampaignHelper$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FeedTabCampaignHelper$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIJ = new C14YI() { // from class: X.1FOG
            @Override // X.C14YI
            public final void LIZ(int i2) {
                int iHashCode;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[FeedTabStable] ");
                HybridCard hybridCard = this.LIZ.LIZJ;
                if (hybridCard != null) {
                    iHashCode = hybridCard.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                sb.append(" onJavaFreeMemorySizeChanged  内存变化 当前可用");
                sb.append(i2);
                sb.append(" M；阈值");
                sb.append(this.LIZ.LJIILL);
                sb.append(" M");
                C1AZR.LIZIZ(StringBuilderCache.release(sb));
                FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                if (!feedTabCampaignHelper.LJFF && i2 < feedTabCampaignHelper.LJIILL) {
                    feedTabCampaignHelper.LJIILJJIL();
                }
            }
        };
        this.LJIJJ = new Runnable() { // from class: X.1FOF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iHashCode;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[FeedTabStable] ");
                HybridCard hybridCard = this.a.LIZJ;
                if (hybridCard != null) {
                    iHashCode = hybridCard.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                sb.append(" releaseHybridCard  开始销毁hybrid ");
                C1AZR.LIZIZ(StringBuilderCache.release(sb));
                this.a.LJIILJJIL();
            }
        };
        this.LJIJJLI = new Runnable() { // from class: X.1FOE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iHashCode;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[FeedTabStable] ");
                HybridCard hybridCard = this.a.LIZJ;
                int iHashCode2 = 0;
                if (hybridCard != null) {
                    iHashCode = hybridCard.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                sb.append(' ');
                HybridCard hybridCard2 = this.a.LIZJ;
                if (hybridCard2 != null) {
                    iHashCode2 = hybridCard2.hashCode();
                }
                sb.append(iHashCode2);
                sb.append(" loadHybrid  触发预加载");
                C1AZR.LIZIZ(StringBuilderCache.release(sb));
                this.a.LJ(true);
                HybridCard hybridCard3 = this.a.LIZJ;
                if (hybridCard3 != null) {
                    hybridCard3.setCustomMonitorKey(CardCustomMonitorKey.IsPrerender, ProfileManager.VERSION);
                }
            }
        };
        this.LJJ = new Runnable() { // from class: X.1FOC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IHostBusiness iHostBusiness;
                LiveOuterService.LLLLLLIL().LLIILZL();
                if (!C2329561G0p.LIZ.LIZJ() || ((iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null && !iHostBusiness.checkLynxPlugin())) {
                    if (this.a.LJIL < 5) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[FeedTabStable] sjb tab plugin checkPluginLoadDoneTimes  no.");
                        sb.append(this.a.LJIL);
                        sb.append(' ');
                        C1AZR.LIZIZ(StringBuilderCache.release(sb));
                        FeedTabCampaignHelper feedTabCampaignHelper = this.a;
                        feedTabCampaignHelper.LJIL++;
                        feedTabCampaignHelper.LJIIIIZZ().postDelayed(this, 2000L);
                        return;
                    }
                    C1AZR.LIZIZ("[FeedTabStable] sjb tab plugin checkPluginLoadDoneTimes exceed 5 ");
                    EnsureManager.ensureNotReachHere("sjb tab plugin checkPluginLoadDoneTimes exceed 5");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[FeedTabStable] sjb tab plugin checkPluginLoadDone Success no.");
                sb2.append(this.a.LJIL);
                sb2.append(' ');
                C1AZR.LIZIZ(StringBuilderCache.release(sb2));
                this.a.LJIIL();
            }
        };
        if (context == null) {
            ActivityUtil.INSTANCE.getClass();
            context = ActivityStack.getMainActivity();
            if (!(context instanceof Context)) {
                context = null;
            }
        }
        this.LIZLLL = context;
        if (context == null) {
            C1AZR.LIZIZ("FeedTabCampaignHelper init method: context is null");
        }
        if (TextUtils.isEmpty(this.LJIILLIIL)) {
            List<String> keys = CollectionsKt__CollectionsJVMKt.listOf("live_tab_activity_schema");
            final ?? r3 = new InterfaceC462501kK() { // from class: X.07wr
                @Override // X.InterfaceC462501kK
                public final void LIZ(Map<String, Object> map) {
                    Object obj;
                    FeedTabCampaignHelper feedTabCampaignHelper = this.LIZ;
                    if (map != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                            if (entry.getValue() != null) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        obj = linkedHashMap.get("live_tab_activity_schema");
                    } else {
                        obj = null;
                    }
                    feedTabCampaignHelper.LJIILLIIL = (String) obj;
                }
            };
            Intrinsics.checkNotNullParameter(keys, "keys");
            if (C1157360g79.LIZ().getSettingsService() == null) {
                C1AZR.LIZIZ("[FeedTabStable] syncUgSetting Exception: getSettingsService is null");
            } else {
                C1157360g79.LIZ().getSettingsService().getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, keys, new InterfaceC463101kQ() { // from class: X.19Vz
                    @Override // X.InterfaceC463101kQ
                    public final void LIZ(Map<String, ? extends Object> map) {
                        r3.LIZ(map);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[FeedTabStable] syncUgSetting onResult:STATIC callback is success");
                        sb.append(map);
                        C1AZR.LIZIZ(StringBuilderCache.release(sb));
                    }
                });
            }
        }
    }
}
