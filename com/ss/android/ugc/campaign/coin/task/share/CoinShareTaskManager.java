package com.ss.android.ugc.campaign.coin.task.share;

import X.C0LBI;
import X.C1039703vE;
import X.C1102040efv;
import X.C1102860ehF;
import X.C1103130ehg;
import X.C1103140ehh;
import X.C1104410ejk;
import X.C1104420ejl;
import X.C1104430ejm;
import X.C1104440ejn;
import X.C1104450ejo;
import X.C1104980ekf;
import X.C1104990ekg;
import X.C1105000ekh;
import X.C527330KfQ;
import X.InterfaceC1103330ei0;
import X.InterfaceC1105040ekl;
import X.InterfaceC1106530enA;
import X.InterfaceC1107040enz;
import X.InterfaceC1107450eoe;
import Y.ACallableS58S0300000_25;
import Y.AObjectS163S0100000_25;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.api.coin.common.type.CoinReplaceTaskStatus;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class CoinShareTaskManager implements InterfaceC1105040ekl {
    public final C1102860ehF a;
    public final int b;
    public int c;
    public final C1104990ekg d;
    public Context e;
    public String f;
    public C1102040efv g;
    public final Lazy h;

    public final C527330KfQ LJ() {
        return (C527330KfQ) this.h.getValue();
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJIIIZ() {
        CampaignLogger.INSTANCE.d("CoinShareTaskManager", "onShareCancelled");
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJIIL() {
        CampaignLogger.INSTANCE.d("CoinShareTaskManager", "onShareFailed");
    }

    public final void LJFF() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinShareTaskManager", "onDestroy");
        C1102040efv c1102040efv = this.g;
        if (c1102040efv != null) {
            campaignLogger.d("CoinShareEvadeComponent", "VideoTimerGroup onDestroy");
            C1103140ehh c1103140ehh = c1102040efv.LIZ;
            if (c1103140ehh != null) {
                c1103140ehh.LIZJ();
            }
        }
        this.g = null;
        C1104990ekg c1104990ekg = this.d;
        if (c1104990ekg != null) {
            c1104990ekg.a = null;
        }
        this.e = null;
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJIJJLI() {
        C1105000ekh c1105000ekh;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinShareTaskManager", "onShareSuccess");
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null && (c1105000ekh = (C1105000ekh) iTaskServiceLJJII.LJI(C1105000ekh.class, false)) != null && !c1105000ekh.LJIIIZ) {
            ALog.i("CoinShareTaskManager", "has finished today");
            return;
        }
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 426);
        AFLambdaS383S0000000_25 onFailed = AFLambdaS383S0000000_25.get$arr$(616);
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        campaignLogger.d("CoinShareTaskManager", "shareTaskDone");
        Task.callInBackground(new ACallableS58S0300000_25(this, aLambdaS856S0100000_25, onFailed, 4));
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJII(CoinReplaceTaskData coinShareTaskData) {
        Intrinsics.checkNotNullParameter(coinShareTaskData, "coinShareTaskData");
        LJIILIIL(coinShareTaskData);
    }

    public final void LJIILL(String toastString) {
        Intrinsics.checkNotNullParameter(toastString, "toastString");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinShareTaskManager", "showNormalToast");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj == null) {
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
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS201S1100000_25(this, toastString, 19));
        }
    }

    public final void LJIILIIL(final CoinReplaceTaskData coinShareTaskData) {
        String strLJIIJ;
        C1103140ehh c1103140ehh;
        C1104420ejl c1104420ejl;
        String string;
        List<String> listLIZJ;
        ArrayList arrayList;
        List<String> listArrayListOf;
        C1104410ejk c1104410ejkLIZIZ;
        List<String> listLIZIZ;
        C1104410ejk c1104410ejkLIZIZ2;
        C1104410ejk c1104410ejkLIZJ;
        C1104410ejk c1104410ejkLIZIZ3;
        C1104430ejm c1104430ejmLJ;
        String strLIZ;
        String str;
        C1104430ejm c1104430ejmLJ2;
        String strLIZIZ;
        String str2;
        String strLIZIZ2;
        String str3;
        String strLJI;
        String str4;
        String strLIZJ;
        String str5;
        Intrinsics.checkNotNullParameter(coinShareTaskData, "coinShareTaskData");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShareTaskReceived, ");
        C1104980ekf c1104980ekfLJ = coinShareTaskData.LJ();
        C1104450ejo c1104450ejoLIZ = null;
        if (c1104980ekfLJ != null) {
            strLJIIJ = c1104980ekfLJ.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        campaignLogger.d("CoinShareTaskManager", StringBuilderCache.release(sb));
        C1104980ekf c1104980ekfLJ2 = coinShareTaskData.LJ();
        if (c1104980ekfLJ2 != null && c1104980ekfLJ2.LJIIJ() != null) {
            C1104980ekf c1104980ekfLJ3 = coinShareTaskData.LJ();
            if (c1104980ekfLJ3 != null && (strLIZJ = c1104980ekfLJ3.LIZJ()) != null) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{"/"}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    str5 = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
                } else {
                    str5 = "feedIcon";
                }
                C527330KfQ c527330KfQLJ = LJ();
                Context context = UGFileUtilsKt.getContext();
                C0LBI c0lbi = new C0LBI() { // from class: X.0ej6
                    @Override // X.C0LBI
                    public final void LIZJ(Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "onShareCoinDownloadSuccess feedIcon");
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIJIIJIL(drawable);
                    }

                    @Override // X.C0LBI
                    public final void LIZIZ(Drawable drawable) {
                        boolean z;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onShareCoinDownloadFailed feedIcon is null: ");
                        if (drawable == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb2.append(z);
                        campaignLogger2.d("ShareCoinTaskDownloadListener", StringBuilderCache.release(sb2));
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIJIIJIL(drawable);
                    }
                };
                c527330KfQLJ.getClass();
                C527330KfQ.LIZ(context, c0lbi, strLIZJ, str5);
            }
            C1104980ekf c1104980ekfLJ4 = coinShareTaskData.LJ();
            if (c1104980ekfLJ4 != null && (strLJI = c1104980ekfLJ4.LJI()) != null) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strLJI, new String[]{"/"}, false, 0, 6, (Object) null);
                if (!listSplit$default2.isEmpty()) {
                    str4 = (String) CollectionsKt___CollectionsKt.last(listSplit$default2);
                } else {
                    str4 = "shareIcon";
                }
                C527330KfQ c527330KfQLJ2 = LJ();
                Context context2 = UGFileUtilsKt.getContext();
                C0LBI c0lbi2 = new C0LBI() { // from class: X.0ejC
                    @Override // X.C0LBI
                    public final void LIZIZ(Drawable drawable) {
                        boolean z;
                        C1104980ekf c1104980ekfLJ5;
                        String strLIZIZ3;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onShareCoinDownloadFailed shareIcon is null: ");
                        if (drawable == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb2.append(z);
                        campaignLogger2.d("ShareCoinTaskDownloadListener", StringBuilderCache.release(sb2));
                        CoinReplaceTaskData coinReplaceTaskData = coinShareTaskData;
                        Drawable drawable2 = null;
                        if (coinReplaceTaskData == null || (c1104980ekfLJ5 = coinReplaceTaskData.LJ()) == null || (strLIZIZ3 = c1104980ekfLJ5.LIZIZ()) == null || strLIZIZ3.length() == 0) {
                            drawable2 = drawable;
                        }
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJIILLIIL(drawable, drawable2);
                    }

                    @Override // X.C0LBI
                    public final void LIZJ(Drawable drawable) {
                        C1104980ekf c1104980ekfLJ5;
                        String strLIZIZ3;
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "onShareCoinDownloadSuccess shareIcon");
                        CoinReplaceTaskData coinReplaceTaskData = coinShareTaskData;
                        Drawable drawable2 = null;
                        if (coinReplaceTaskData == null || (c1104980ekfLJ5 = coinReplaceTaskData.LJ()) == null || (strLIZIZ3 = c1104980ekfLJ5.LIZIZ()) == null || strLIZIZ3.length() == 0) {
                            drawable2 = drawable;
                        }
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJIILLIIL(drawable, drawable2);
                    }
                };
                c527330KfQLJ2.getClass();
                C527330KfQ.LIZ(context2, c0lbi2, strLJI, str4);
            }
            C1104980ekf c1104980ekfLJ5 = coinShareTaskData.LJ();
            if (c1104980ekfLJ5 != null && (strLIZIZ2 = c1104980ekfLJ5.LIZIZ()) != null) {
                List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ2, new String[]{"/"}, false, 0, 6, (Object) null);
                if (!listSplit$default3.isEmpty()) {
                    str3 = (String) CollectionsKt___CollectionsKt.last(listSplit$default3);
                } else {
                    str3 = "dark_share_icon";
                }
                C527330KfQ c527330KfQLJ3 = LJ();
                Context context3 = UGFileUtilsKt.getContext();
                C0LBI c0lbi3 = new C0LBI() { // from class: X.0ejB
                    @Override // X.C0LBI
                    public final void LIZJ(Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "onShareCoinDownloadSuccess shareIcon");
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJIILLIIL(null, drawable);
                    }

                    @Override // X.C0LBI
                    public final void LIZIZ(Drawable drawable) {
                        boolean z;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onShareCoinDownloadFailed shareIcon is null: ");
                        if (drawable == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb2.append(z);
                        campaignLogger2.d("ShareCoinTaskDownloadListener", StringBuilderCache.release(sb2));
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJIILLIIL(null, drawable);
                    }
                };
                c527330KfQLJ3.getClass();
                C527330KfQ.LIZ(context3, c0lbi3, strLIZIZ2, str3);
            }
            C1104980ekf c1104980ekfLJ6 = coinShareTaskData.LJ();
            if (c1104980ekfLJ6 != null && (c1104430ejmLJ2 = c1104980ekfLJ6.LJ()) != null && (strLIZIZ = c1104430ejmLJ2.LIZIZ()) != null) {
                List listSplit$default4 = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ, new String[]{"/"}, false, 0, 6, (Object) null);
                if (!listSplit$default4.isEmpty()) {
                    str2 = (String) CollectionsKt___CollectionsKt.last(listSplit$default4);
                } else {
                    str2 = "light_share_bg";
                }
                C527330KfQ c527330KfQLJ4 = LJ();
                Context context4 = UGFileUtilsKt.getContext();
                C0LBI c0lbi4 = new C0LBI() { // from class: X.0ej9
                    @Override // X.C0LBI
                    public final void LIZIZ(Drawable drawable) {
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "light share bg download fail");
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIZI(drawable, null);
                    }

                    @Override // X.C0LBI
                    public final void LIZJ(Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "light share bg download success");
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIZI(drawable, null);
                    }
                };
                c527330KfQLJ4.getClass();
                C527330KfQ.LIZ(context4, c0lbi4, strLIZIZ, str2);
            }
            C1104980ekf c1104980ekfLJ7 = coinShareTaskData.LJ();
            if (c1104980ekfLJ7 != null && (c1104430ejmLJ = c1104980ekfLJ7.LJ()) != null && (strLIZ = c1104430ejmLJ.LIZ()) != null) {
                List listSplit$default5 = StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{"/"}, false, 0, 6, (Object) null);
                if (!listSplit$default5.isEmpty()) {
                    str = (String) CollectionsKt___CollectionsKt.last(listSplit$default5);
                } else {
                    str = "dark_share_bg";
                }
                C527330KfQ c527330KfQLJ5 = LJ();
                Context context5 = UGFileUtilsKt.getContext();
                C0LBI c0lbi5 = new C0LBI() { // from class: X.0ejA
                    @Override // X.C0LBI
                    public final void LIZIZ(Drawable drawable) {
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "dark share bg download fail");
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIZI(null, drawable);
                    }

                    @Override // X.C0LBI
                    public final void LIZJ(Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "dark share bg download success");
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIZI(null, drawable);
                    }
                };
                c527330KfQLJ5.getClass();
                C527330KfQ.LIZ(context5, c0lbi5, strLIZ, str);
            }
            final C1102040efv c1102040efv = this.g;
            if (c1102040efv != null) {
                C1104980ekf c1104980ekfLJ8 = coinShareTaskData.LJ();
                if (c1104980ekfLJ8 != null) {
                    c1104420ejl = c1104980ekfLJ8.LJIIL;
                } else {
                    c1104420ejl = null;
                }
                campaignLogger.d("CoinShareEvadeComponent", "onConfigChangeInner");
                C1103140ehh c1103140ehh2 = c1102040efv.LIZ;
                if (c1103140ehh2 != null) {
                    c1103140ehh2.LIZJ();
                }
                final ICommercializeFeedService iCommercializeFeedServiceLJJJJZI = CommercializeFeedServiceImpl.LJJJJZI();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onConfigChange rule: ");
                if (c1104420ejl != null) {
                    string = c1104420ejl.toString();
                } else {
                    string = null;
                }
                sb2.append(string);
                sb2.append('}');
                campaignLogger.i("CoinShareEvadeComponent", StringBuilderCache.release(sb2));
                if (c1104420ejl != null && (c1104410ejkLIZIZ3 = c1104420ejl.LIZIZ()) != null) {
                    listLIZJ = c1104410ejkLIZIZ3.LIZJ();
                } else {
                    listLIZJ = null;
                }
                if (listLIZJ == null) {
                    arrayList = CollectionsKt__CollectionsKt.arrayListOf("live", "non_block_opening", "ad_brand_opening");
                } else {
                    if (c1104420ejl == null || (c1104410ejkLIZIZ = c1104420ejl.LIZIZ()) == null || (listArrayListOf = c1104410ejkLIZIZ.LIZJ()) == null) {
                        listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("live", "non_block_opening", "ad_brand_opening");
                    }
                    arrayList = new ArrayList(listArrayListOf);
                    if (!arrayList.contains("live")) {
                        arrayList.add("live");
                    }
                    if (!arrayList.contains("non_block_opening")) {
                        arrayList.add("non_block_opening");
                    }
                    if (!arrayList.contains("ad_brand_opening")) {
                        arrayList.add("ad_brand_opening");
                    }
                }
                if (c1104420ejl != null && (c1104410ejkLIZJ = c1104420ejl.LIZJ()) != null) {
                    listLIZIZ = c1104410ejkLIZJ.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                if (c1104420ejl != null && (c1104410ejkLIZIZ2 = c1104420ejl.LIZIZ()) != null) {
                    c1104450ejoLIZ = c1104410ejkLIZIZ2.LIZ();
                }
                C1103130ehg c1103130ehg = new C1103130ehg(arrayList, listLIZIZ, null, C1104440ejn.LIZ(c1104450ejoLIZ));
                campaignLogger.i("CoinShareEvadeComponent", "showRule=" + c1103130ehg);
                c1102040efv.LIZ = new C1103140ehh(c1103130ehg, new Function5<Boolean, Boolean, Boolean, Boolean, Boolean, Boolean>() { // from class: com.ss.android.ugc.campaign.coin.task.share.CoinShareEvadeComponent$onConfigChangeInner$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
                        boolean z;
                        boolean zBooleanValue = bool.booleanValue();
                        bool2.booleanValue();
                        boolean zBooleanValue2 = bool3.booleanValue();
                        boolean zBooleanValue3 = bool4.booleanValue();
                        boolean zBooleanValue4 = bool5.booleanValue();
                        boolean zLJJJJLI = iCommercializeFeedServiceLJJJJZI.LJJJJLI();
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("evade rule host=");
                        sb3.append(zBooleanValue);
                        sb3.append(",page=");
                        sb3.append(zBooleanValue2);
                        sb3.append(",videoInfo=");
                        sb3.append(zBooleanValue3);
                        sb3.append(",isSplashShowing=");
                        sb3.append(zLJJJJLI);
                        sb3.append(", fCoinEvade:");
                        sb3.append(zBooleanValue4);
                        campaignLogger2.d("CoinShareEvadeComponent", StringBuilderCache.release(sb3));
                        if (!zBooleanValue && zBooleanValue2 && !zBooleanValue3 && !zLJJJJLI) {
                            z = false;
                        } else {
                            z = true;
                        }
                        c1102040efv.getClass();
                        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIII(!z);
                        return Boolean.valueOf(z);
                    }
                });
            }
            C1102040efv c1102040efv2 = this.g;
            if (c1102040efv2 != null && (c1103140ehh = c1102040efv2.LIZ) != null) {
                c1103140ehh.LIZIZ();
            }
            CoinShareManagerServiceImpl.LJJIJLIJ().LJIIIIZZ(coinShareTaskData);
        }
    }

    public CoinShareTaskManager(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = new C1102860ehF();
        this.b = 3;
        this.c = -1;
        this.g = new C1102040efv();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(536));
        this.e = context;
        CoinShareManagerServiceImpl.LJJIJLIJ().LJIJJ(CoinReplaceTaskStatus.UNDEFINED);
        try {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) (obj instanceof InterfaceC1107040enz ? obj : null);
            if (interfaceC1103330ei0 != null) {
                interfaceC1103330ei0.LJIIL(lifecycleOwner, new AObjectS163S0100000_25(this, 34));
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.sha.coi19", "<i", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("illegalArgumentException: ");
            sb2.append(e);
            campaignLogger2.e("CoinShareTaskManager", StringBuilderCache.release(sb2));
        }
        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIJZLJL(new ALambdaS909S0100000_25(this, 262));
        C1104990ekg c1104990ekg = new C1104990ekg(this);
        this.d = c1104990ekg;
        SmartRouter.addInterceptor(c1104990ekg);
        CoinShareManagerServiceImpl.LJJIJLIJ().LJJII(this);
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("inject not found: ");
            sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb3));
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) (obj2 instanceof InterfaceC1106530enA ? obj2 : null);
        if (interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) {
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            campaignLogger4.d("CoinShareTaskManager", "startShareTask");
            Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj3 == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("inject not found: ");
                sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb4));
            }
            InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) (obj3 instanceof InterfaceC1107450eoe ? obj3 : null);
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZLLL(0L, AFLambdaS383S0000000_25.get$arr$(618), new ALambdaS856S0100000_25(this, 427));
            }
        }
    }
}
