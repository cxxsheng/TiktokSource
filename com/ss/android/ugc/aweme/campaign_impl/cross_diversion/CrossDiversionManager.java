package com.ss.android.ugc.aweme.campaign_impl.cross_diversion;

import X.C03B7;
import X.C04CS;
import X.C1068800doJ;
import X.C1123470fEU;
import X.C1123550fEc;
import X.C1123560fEd;
import X.C14ED;
import X.C543580LDl;
import X.InterfaceC1992507kW;
import X.InterfaceC964403j5;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionBuoyExperiment;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes19.dex */
public final class CrossDiversionManager implements InterfaceC964403j5 {
    public static final ConcurrentHashMap<String, InterfaceC964403j5> LJIIJ = new ConcurrentHashMap<>();
    public C1123560fEd LIZ;
    public C1123470fEU LIZIZ;
    public C04CS<C1123470fEU> LIZJ;
    public float LIZLLL;
    public HashMap<String, String> LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final C1123550fEc LJIIIZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0fEc
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Integer num;
            C04CS<C1123470fEU> c04cs;
            Intrinsics.checkNotNullParameter(activity, "activity");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onDestroyed");
            campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb));
            C1123560fEd c1123560fEd = this.a.LIZ;
            if (c1123560fEd != null && (num = c1123560fEd.LJ) != null && num.intValue() == 2 && (activity instanceof FragmentActivity) && (c04cs = this.a.LIZJ) != null) {
                c04cs.LJFF((FragmentActivity) activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Integer num;
            C04CS<C1123470fEU> c04cs;
            Intrinsics.checkNotNullParameter(activity, "activity");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onPaused");
            campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb));
            C1123560fEd c1123560fEd = this.a.LIZ;
            if (c1123560fEd != null && (num = c1123560fEd.LJ) != null && num.intValue() == 2 && (activity instanceof FragmentActivity) && (c04cs = this.a.LIZJ) != null) {
                c04cs.LJI((FragmentActivity) activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onResumed");
            campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb));
            if (((Boolean) CrossDiversionBuoyExperiment.LIZ.getValue()).booleanValue() && (activity instanceof IMainActivity) && C1251150iYQ.LIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(activity);
                sb2.append(" onResumed, CrossDiversionBuoyExperiment enable");
                campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb2));
                return;
            }
            CrossDiversionManager crossDiversionManager = this.a;
            if (crossDiversionManager.LIZ == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(activity);
                sb3.append(" onResumed, crossDiversionParams == null");
                campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb3));
                return;
            }
            crossDiversionManager.LJII(activity, crossDiversionManager.LJII);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Integer num;
            CrossDiversionManager crossDiversionManager;
            C1123470fEU c1123470fEU;
            String localClassName;
            Intrinsics.checkNotNullParameter(activity, "activity");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onStopped");
            campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb));
            C1123560fEd c1123560fEd = this.a.LIZ;
            if (c1123560fEd != null && (num = c1123560fEd.LJ) != null && num.intValue() == 1 && (activity instanceof AmeActivity) && (c1123470fEU = (crossDiversionManager = this.a).LIZIZ) != null && crossDiversionManager.LJI) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    localClassName = currentActivity.getLocalClassName();
                } else {
                    localClassName = null;
                }
                crossDiversionManager.LJIIIZ(activity, c1123470fEU, "switch_scene", localClassName);
            }
            this.a.LJIIIIZZ = true;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onCreated");
            campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb));
        }
    };

    @Override // X.InterfaceC964403j5
    public final void LIZIZ() {
        C1123470fEU c1123470fEU;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (c1123470fEU = this.LIZIZ) != null) {
            LJIIIZ(currentActivity, c1123470fEU, "switch_scene", "sideBar");
        }
    }

    public final void LJIIIIZZ() {
        String str;
        CampaignLogger.INSTANCE.d("CrossDiversionManager", BuildConfig.BUILD_TYPE);
        this.LIZIZ = null;
        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this.LJIIIZ);
        ConcurrentHashMap<String, InterfaceC964403j5> concurrentHashMap = LJIIJ;
        C1123560fEd c1123560fEd = this.LIZ;
        if (c1123560fEd != null) {
            str = c1123560fEd.LIZJ;
        } else {
            str = null;
        }
        TypeIntrinsics.asMutableMap(concurrentHashMap).remove(str);
        this.LIZ = null;
        this.LIZLLL = 0.0f;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = false;
        this.LJIIIIZZ = false;
    }

    public final void LJI() {
        HashMap<String, String> mapLJFF;
        String str;
        Integer num;
        Integer num2;
        C1123560fEd c1123560fEd = this.LIZ;
        if (c1123560fEd != null && (num2 = c1123560fEd.LJ) != null && num2.intValue() == 0) {
            LJIIIIZZ();
            return;
        }
        CampaignLogger.INSTANCE.d("CrossDiversionManager", "init");
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(this.LJIIIZ);
        C1123560fEd c1123560fEd2 = this.LIZ;
        if (c1123560fEd2 != null && (num = c1123560fEd2.LJ) != null && num.intValue() == 2 && this.LIZJ == null) {
            this.LIZJ = new C04CS<>(new ALambdaS909S0100000_25(this, 54));
        }
        C1123560fEd c1123560fEd3 = this.LIZ;
        if (c1123560fEd3 != null && (str = c1123560fEd3.LJFF) != null) {
            mapLJFF = C543580LDl.LJFF(str);
        } else {
            mapLJFF = null;
        }
        this.LJ = mapLJFF;
    }

    @Override // X.InterfaceC964403j5
    public final void LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJII(activity, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC964403j5
    public final void LJFF(Uri uri) {
        Integer numValueOf;
        if (this.LIZ != null) {
            return;
        }
        if (uri != null) {
            try {
                C1123560fEd c1123560fEd = new C1123560fEd(0);
                c1123560fEd.LIZ = uri.getQueryParameter("cross_diversion_title");
                String queryParameter = uri.getQueryParameter("cross_diversion_is_close");
                Integer numValueOf2 = null;
                if (queryParameter != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(queryParameter));
                } else {
                    numValueOf = null;
                }
                c1123560fEd.LIZIZ = numValueOf;
                c1123560fEd.LIZJ = uri.getQueryParameter("cross_diversion");
                c1123560fEd.LIZLLL = uri.getQueryParameter("cross_diversion_back_schema");
                String queryParameter2 = uri.getQueryParameter("cross_diversion_show_type");
                if (queryParameter2 != null) {
                    numValueOf2 = Integer.valueOf(Integer.parseInt(queryParameter2));
                }
                c1123560fEd.LJ = numValueOf2;
                c1123560fEd.LJFF = uri.getQueryParameter("cross_diversion_log_extra");
                c1123560fEd.LJI = uri.getQueryParameter("gids");
                this.LIZ = c1123560fEd;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                this.LJII = ((Boolean) callScope.getCallResult().value).booleanValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.cro16", "pauri", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseUri error: ");
                sb.append(th.getMessage());
                campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb));
                return;
            }
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parseUri success, uri: ");
        sb2.append(uri);
        sb2.append(", crossDiversionParams: ");
        sb2.append(this.LIZ);
        campaignLogger2.d("CrossDiversionManager", StringBuilderCache.release(sb2));
        LJI();
    }

    @Override // X.InterfaceC964403j5
    public final void LIZLLL(String tabId, C14ED otherTabChangeInfo) {
        Activity currentActivity;
        C1123470fEU c1123470fEU;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
        if (!Intrinsics.areEqual(tabId, "homepage_hot") && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null && (c1123470fEU = this.LIZIZ) != null) {
            LJIIIZ(currentActivity, c1123470fEU, "switch_scene", tabId);
        }
    }

    @Override // X.InterfaceC964403j5
    public final void LIZJ(C03B7 params, Aweme aweme) {
        String str;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        String aid = aweme.getAid();
        C1123560fEd c1123560fEd = this.LIZ;
        if (c1123560fEd != null) {
            str = c1123560fEd.LJI;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(aid, str) && (map = this.LJ) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                C1068800doJ.LIZ(params, entry.getKey(), entry.getValue(), InterfaceC1992507kW.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095 A[PHI: r1
      0x0095: PHI (r1v10 X.0fEU) = (r1v9 X.0fEU), (r1v12 X.0fEU) binds: [B:29:0x007a, B:23:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final android.app.Activity r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionManager.LJII(android.app.Activity, boolean):void");
    }

    @Override // X.InterfaceC964403j5
    public final void LIZ(String str, String str2, List itemList) {
        String str3;
        int iNextIndex;
        String str4;
        Integer num;
        String str5;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        C1123560fEd c1123560fEd = this.LIZ;
        Integer num2 = null;
        if (c1123560fEd != null) {
            str3 = c1123560fEd.LJI;
        } else {
            str3 = null;
        }
        if (!Intrinsics.areEqual(str, str3) && !Intrinsics.areEqual(str, str2)) {
            ListIterator listIterator = itemList.listIterator(itemList.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    String aid = ((Aweme) listIterator.previous()).getAid();
                    C1123560fEd c1123560fEd2 = this.LIZ;
                    if (c1123560fEd2 != null) {
                        str5 = c1123560fEd2.LJI;
                    } else {
                        str5 = null;
                    }
                    if (Intrinsics.areEqual(aid, str5)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            if (iNextIndex == -1 && !this.LJIIIIZZ) {
                C1123560fEd c1123560fEd3 = this.LIZ;
                if (c1123560fEd3 != null) {
                    str4 = c1123560fEd3.LIZJ;
                } else {
                    str4 = null;
                }
                String str6 = this.LJFF;
                if (c1123560fEd3 != null) {
                    num = c1123560fEd3.LJ;
                } else {
                    num = null;
                }
                String strValueOf = String.valueOf(num);
                C1123560fEd c1123560fEd4 = this.LIZ;
                if (c1123560fEd4 != null) {
                    num2 = c1123560fEd4.LIZIZ;
                }
                C543580LDl.LIZJ("feed_pin_failed", str4, str6, null, strValueOf, String.valueOf(num2));
                this.LJIIIIZZ = true;
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                if (!(currentActivity instanceof IMainActivity)) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPageSelected, curActivity: ");
                    sb.append(currentActivity);
                    campaignLogger.d("CrossDiversionManager", StringBuilderCache.release(sb));
                    return;
                }
                C1123470fEU c1123470fEU = this.LIZIZ;
                if (c1123470fEU != null) {
                    LJIIIZ(currentActivity, c1123470fEU, "switch_scene", "scroll");
                }
            }
        }
    }

    public final void LJIIIZ(final Activity activity, final C1123470fEU c1123470fEU, final String str, final String str2) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0fEa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup;
                String str3;
                Integer num;
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                    Integer num2 = null;
                    if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                        View view = c1123470fEU;
                        CrossDiversionManager crossDiversionManager = this;
                        String str4 = str;
                        String str5 = str2;
                        if (viewGroup.indexOfChild(view) > 0) {
                            crossDiversionManager.LJI = false;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                            CampaignLogger.INSTANCE.d("CrossDiversionManager", "removeView");
                            C1123560fEd c1123560fEd = crossDiversionManager.LIZ;
                            if (c1123560fEd != null) {
                                str3 = c1123560fEd.LIZJ;
                            } else {
                                str3 = null;
                            }
                            String str6 = crossDiversionManager.LJFF;
                            if (c1123560fEd != null) {
                                num = c1123560fEd.LJ;
                            } else {
                                num = null;
                            }
                            String strValueOf = String.valueOf(num);
                            C1123560fEd c1123560fEd2 = crossDiversionManager.LIZ;
                            if (c1123560fEd2 != null) {
                                num2 = c1123560fEd2.LIZIZ;
                            }
                            C543580LDl.LIZJ(str4, str3, str6, str5, strValueOf, String.valueOf(num2));
                            crossDiversionManager.LJIIIIZZ();
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.CrossDiversionManager$removeBuoyView$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeBuoyView err: ");
                    sb.append(th.getMessage());
                    campaignLogger.e("CrossDiversionManager", StringBuilderCache.release(sb));
                }
            }
        });
    }
}
