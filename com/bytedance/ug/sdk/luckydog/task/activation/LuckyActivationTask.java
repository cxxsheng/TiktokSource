package com.bytedance.ug.sdk.luckydog.task.activation;

import O.O;
import X.AnonymousClass1503;
import X.C05GF;
import X.C05GG;
import X.C0H7E;
import X.C1162220gEz;
import X.C12ZA;
import X.C14JL;
import X.C14R7;
import X.C150C;
import X.C150E;
import X.C150F;
import X.C150H;
import X.C150K;
import X.C151N;
import X.C151S;
import X.C151U;
import X.C2031007qj;
import X.C2191981Ajp;
import X.C462320Hxr;
import X.C536601wH;
import X.C801402xt;
import X.C961450b1A;
import X.InterfaceC20471114wk;
import X.InterfaceC20471314wm;
import X.InterfaceC2192011Ajs;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.task.activation.LuckyActivationState;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask;
import com.bytedance.ug.sdk.luckydog.task.activation.utils.PopupType;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS152S0110000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyActivationTask implements InterfaceC2192011Ajs {
    public C14R7 LIZJ;
    public AnonymousClass1503 LIZLLL;
    public Activity LJ;
    public C150E LJFF;
    public C05GF LJIIIIZZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public C2031007qj LJIILJJIL;
    public volatile boolean LJIILL;
    public String LIZ = "";
    public volatile LuckyActivationState LIZIZ = LuckyActivationState.NOT_BEGIN;
    public int LJI = 3000;
    public String LJII = "";
    public final CopyOnWriteArrayList<C150C> LJIIIZ = new CopyOnWriteArrayList<>();
    public final C150K LJIILLIIL = new ByteXGenericLifecycleObserver() { // from class: X.150K
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onActivityResume();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onActivityResume() {
            this.a.LJIILIIL();
        }
    };

    @Override // X.InterfaceC2192011Ajs
    public final LuckyActivationState LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LIZJ() {
        LJIJJ(LuckyActivationState.DOWNLOADING);
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LIZ() {
        String strLIZLLL;
        C150F c150fLIZJ;
        C14JL c14jlLIZIZ;
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        Activity activity = this.LJ;
        AnonymousClass1503 anonymousClass1503 = this.LIZLLL;
        if (anonymousClass1503 == null || (c150fLIZJ = anonymousClass1503.LIZJ()) == null || (c14jlLIZIZ = c150fLIZJ.LIZIZ()) == null || (strLIZLLL = c14jlLIZIZ.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        luckyDogApiConfigManager.openHostSchema(activity, LJIILLIIL(strLIZLLL));
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LJFF() {
        this.LIZ = "";
        this.LJIIIIZZ = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = 3000;
        this.LIZLLL = null;
        this.LJIIJ = false;
        this.LJIIL = 0.0f;
        this.LJIILIIL = 0.0f;
        this.LJIIJJI = 0L;
        this.LJII = "";
        this.LIZJ = null;
        this.LIZIZ = LuckyActivationState.NOT_BEGIN;
        this.LJIIIZ.clear();
        this.LJIILJJIL = null;
        this.LJIILL = false;
    }

    @Override // X.InterfaceC2192011Ajs
    public final Long LJII() {
        C150F c150fLIZJ;
        C801402xt c801402xtLJ;
        List<C536601wH> listLIZ;
        C536601wH c536601wH;
        AnonymousClass1503 anonymousClass1503 = this.LIZLLL;
        if (anonymousClass1503 != null && (c150fLIZJ = anonymousClass1503.LIZJ()) != null && (c801402xtLJ = c150fLIZJ.LJ()) != null && (listLIZ = c801402xtLJ.LIZ()) != null && (c536601wH = (C536601wH) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
            return c536601wH.LIZ();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.14ys] */
    public final void LJIIZILJ() {
        final String strLJFF;
        final String str;
        C150F c150fLIZJ;
        AnonymousClass1503 anonymousClass1503 = this.LIZLLL;
        final String str2 = null;
        if (anonymousClass1503 != null && (c150fLIZJ = anonymousClass1503.LIZJ()) != null) {
            strLJFF = c150fLIZJ.LJFF();
        } else {
            strLJFF = null;
        }
        C14R7 c14r7 = this.LIZJ;
        if (c14r7 != null) {
            str = c14r7.LIZIZ;
            str2 = c14r7.LIZJ;
        } else {
            str = null;
        }
        final ?? r2 = new InterfaceC20471314wm() { // from class: X.14ys
            @Override // X.InterfaceC20471314wm
            public final void onFail() {
                Activity activity = this.LIZ.LJ;
                if (activity != null) {
                    ToastUtil.showToast(activity, activity.getResources().getString(R.string.__res_0x7f1155f9));
                }
            }

            @Override // X.InterfaceC20471314wm
            public final void onSuccess() {
                Activity activity = this.LIZ.LJ;
                if (activity != null) {
                    ToastUtil.showToast(activity, activity.getResources().getString(R.string.__res_0x7f1155fd));
                }
            }
        };
        LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.14wl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strOptString;
                int iOptInt;
                try {
                    JSONObject jSONObject = new JSONObject();
                    String str3 = strLJFF;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject.put("token", str3);
                    String str5 = str;
                    if (str5 == null) {
                        str5 = "";
                    }
                    jSONObject.put("group", str5);
                    String str6 = str2;
                    if (str6 != null) {
                        str4 = str6;
                    }
                    jSONObject.put("task_id", str4);
                    String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/polaris/task/reward_task", jSONObject, true).body();
                    iOptInt = -1;
                    if (!TextUtils.isEmpty(strBody)) {
                        JSONObject jSONObject2 = new JSONObject(strBody);
                        iOptInt = jSONObject2.optInt("status_code", -1);
                        if (iOptInt == 0) {
                            InterfaceC20471314wm interfaceC20471314wm = r2;
                            if (interfaceC20471314wm != null) {
                                interfaceC20471314wm.onSuccess();
                                return;
                            }
                            return;
                        }
                        strOptString = jSONObject2.optString("err_tips");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "res.optString(\"err_tips\")");
                    } else {
                        strOptString = "response is empty";
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.LuckyActivationReqManager$requestAwardTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    strOptString = "throw " + e.getMessage();
                    iOptInt = -2;
                }
                LuckyDogLogger.i("ActivationReqManager", "uploadTime callback errCode = " + iOptInt + ", errMsg = " + strOptString);
                InterfaceC20471314wm interfaceC20471314wm2 = r2;
                if (interfaceC20471314wm2 != null) {
                    interfaceC20471314wm2.onFail();
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.150G] */
    public final void LJIIJ() {
        int i;
        FrameLayout.LayoutParams layoutParamsLJIIL;
        if (this.LJIILJJIL != null && this.LJIIIIZZ == null) {
            Activity activity = this.LJ;
            if (activity != null) {
                this.LJIIIIZZ = new C05GF(activity, new C05GG() { // from class: X.150G
                    @Override // X.C05GG
                    public final void onClick() throws JSONException {
                        if (this.LIZ.LIZIZ.compareTo(LuckyActivationState.TASK_FINISH) >= 0) {
                            this.LIZ.LJIJI(false);
                        } else if (this.LIZ.LIZIZ.compareTo(LuckyActivationState.DOWNLOAD_FINISH) >= 0) {
                            this.LIZ.LJIJ(false);
                        }
                        AnonymousClass1502.LIZ.onActivationPopupOrPendantClickEvent(this.LIZ.LJIIJJI("widget_collapsed", "finish"));
                    }
                });
                FrameLayout frameLayoutLJIJ = LuckyDogPendantManager.p.LJIJ(activity);
                if (frameLayoutLJIJ != null) {
                    C2031007qj c2031007qj = this.LJIILJJIL;
                    if (c2031007qj != null && c2031007qj.LIZIZ == -1) {
                        C05GF c05gf = this.LJIIIIZZ;
                        FrameLayout.LayoutParams layoutParamsLJIIL2 = c2031007qj.LIZ;
                        if (layoutParamsLJIIL2 == null) {
                            layoutParamsLJIIL2 = LJIIL(this.LJII);
                        }
                        frameLayoutLJIJ.addView(c05gf, layoutParamsLJIIL2);
                    } else {
                        C05GF c05gf2 = this.LJIIIIZZ;
                        if (c2031007qj != null) {
                            i = c2031007qj.LIZIZ;
                            layoutParamsLJIIL = c2031007qj.LIZ;
                            if (layoutParamsLJIIL == null) {
                            }
                            frameLayoutLJIJ.addView(c05gf2, i, layoutParamsLJIIL);
                        } else {
                            i = 0;
                        }
                        layoutParamsLJIIL = LJIIL(this.LJII);
                        frameLayoutLJIJ.addView(c05gf2, i, layoutParamsLJIIL);
                    }
                    C05GF c05gf3 = this.LJIIIIZZ;
                    if (c05gf3 != null) {
                        c05gf3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.150I
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                float width;
                                C05GF c05gf4;
                                C05GF c05gf5 = this.a.LJIIIIZZ;
                                if (c05gf5 != null) {
                                    c05gf5.removeOnLayoutChangeListener(this);
                                }
                                LuckyActivationTask luckyActivationTask = this.a;
                                C05GF c05gf6 = luckyActivationTask.LJIIIIZZ;
                                float height = 0.0f;
                                if (c05gf6 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c05gf6, new int[2]);
                                    width = r2[0] + (c05gf6.getWidth() / 2.0f);
                                } else {
                                    width = 0.0f;
                                }
                                luckyActivationTask.LJIIL = width;
                                LuckyActivationTask luckyActivationTask2 = this.a;
                                C05GF c05gf7 = luckyActivationTask2.LJIIIIZZ;
                                if (c05gf7 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c05gf7, new int[2]);
                                    height = r1[1] + (c05gf7.getHeight() / 2.0f);
                                }
                                luckyActivationTask2.LJIILIIL = height;
                                if (!this.a.LJIILL && (c05gf4 = this.a.LJIIIIZZ) != null) {
                                    c05gf4.setVisibility(8);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        LuckyDogALog.i("ActivationManager", "showActivationViewWithAdd, host no add view");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.150B] */
    public final void LJIILIIL() {
        if (this.LIZIZ.compareTo(LuckyActivationState.REWARD_FINISH) >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doInBeginState fail ,curActivationStatus = ");
            sb.append(this.LIZIZ);
            LuckyDogALog.i("ActivationManager", StringBuilderCache.release(sb));
            return;
        }
        final C14R7 c14r7 = this.LIZJ;
        final ?? r3 = new InterfaceC20471114wk() { // from class: X.150B
            @Override // X.InterfaceC20471114wk
            public final void LIZ(C633402Sj c633402Sj) {
                AnonymousClass1503 anonymousClass1503;
                Integer numLJ;
                C150F c150fLIZJ;
                String strLIZJ;
                C633302Si c633302SiLIZ;
                List<AnonymousClass1503> listLIZ;
                Object next;
                String str;
                LuckyActivationTask luckyActivationTask = this.LIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (c633402Sj != null && (c633302SiLIZ = c633402Sj.LIZ()) != null && (listLIZ = c633302SiLIZ.LIZ()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            AnonymousClass1503 anonymousClass15032 = (AnonymousClass1503) next;
                            if (anonymousClass15032 != null) {
                                String strLIZLLL = anonymousClass15032.LIZLLL();
                                C14R7 c14r72 = this.LIZ.LIZJ;
                                if (c14r72 != null) {
                                    str = c14r72.LIZJ;
                                } else {
                                    str = null;
                                }
                                if (Intrinsics.areEqual(strLIZLLL, str)) {
                                    break;
                                }
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    anonymousClass1503 = (AnonymousClass1503) next;
                } else {
                    anonymousClass1503 = null;
                }
                luckyActivationTask.LIZLLL = anonymousClass1503;
                try {
                    LuckyActivationTask luckyActivationTask2 = this.LIZ;
                    Gson gson = new Gson();
                    AnonymousClass1503 anonymousClass15033 = this.LIZ.LIZLLL;
                    if (anonymousClass15033 != null && (c150fLIZJ = anonymousClass15033.LIZJ()) != null && (strLIZJ = c150fLIZJ.LIZJ()) != null) {
                        JSONObject jSONObject = new JSONObject(strLIZJ);
                        this.LIZ.LJI = jSONObject.optInt("cz_popup_show_interval");
                        LuckyActivationTask luckyActivationTask3 = this.LIZ;
                        String strOptString = jSONObject.optString("cz_pendant_pos");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"cz_pendant_pos\")");
                        luckyActivationTask3.LJII = strOptString;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cz_extra");
                        if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                    }
                    luckyActivationTask2.LJFF = (C150E) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C150E.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.LuckyActivationTask$doInBeginState$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogALog.e("ActivationManager", O.C("crossZoneExtra parse fail, ", e.getMessage()));
                }
                AnonymousClass1503 anonymousClass15034 = this.LIZ.LIZLLL;
                if (anonymousClass15034 != null && (numLJ = anonymousClass15034.LJ()) != null) {
                    if (numLJ.intValue() == 1) {
                        String strLJIILL = this.LIZ.LJIILL();
                        if (!TextUtils.isEmpty(strLJIILL) && C0H7E.LIZ(this.LIZ.LJ, strLJIILL)) {
                            this.LIZ.LJIJJ(LuckyActivationState.DOWNLOAD_FINISH);
                        }
                    } else if (numLJ.intValue() == 2) {
                        this.LIZ.LJIJJ(LuckyActivationState.TASK_FINISH);
                    } else if (numLJ.intValue() == 3) {
                        this.LIZ.LJIJJ(LuckyActivationState.REWARD_FINISH);
                    }
                }
                Iterator<C150C> it2 = this.LIZ.LJIIIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ();
                }
            }

            @Override // X.InterfaceC20471114wk
            public final void onFail(int i, String str) {
                Iterator<C150C> it = this.LIZ.LJIIIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(str);
                }
            }
        };
        if (c14r7 == null) {
            LuckyDogALog.i("ActivationReqManager", "getActivationTaskInfo activationTaskModel == null");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getActivationTaskInfo taskID=");
        sb2.append(c14r7.LIZJ);
        sb2.append(", ");
        sb2.append("chainId=");
        sb2.append(c14r7.LIZ);
        sb2.append(", activityName=");
        sb2.append(c14r7.LIZIZ);
        LuckyDogALog.i("ActivationReqManager", StringBuilderCache.release(sb2));
        LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.14wj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strOptString;
                int iOptInt;
                long jLongValue;
                String strReplace$default;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                try {
                    JSONObject jSONObject = new JSONObject();
                    Long l = c14r7.LIZ;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    jSONObject.put("chain_id", jLongValue);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str = c14r7.LIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put("activity_name", str);
                    if (TextUtils.isEmpty(c14r7.LIZIZ)) {
                        strReplace$default = "https://polaris.zijieapi.com/luckycat/activity/i/api/v1/:activity_name/gcall/task_pack-show/";
                    } else {
                        String str2 = c14r7.LIZIZ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        strReplace$default = StringsKt__StringsJVMKt.replace$default("https://polaris.zijieapi.com/luckycat/activity/i/api/v1/:activity_name/gcall/task_pack-show/", ":activity_name", str2, false, 4, (Object) null);
                    }
                    String str3 = (String) NetworkWrapper.LIZJ(strReplace$default, linkedHashMap, jSONObject).body();
                    iOptInt = -1;
                    if (!TextUtils.isEmpty(str3)) {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        iOptInt = jSONObject2.optInt("err_no", -1);
                        if (iOptInt == 0) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                            Gson gson = new Gson();
                            if (jSONObjectOptJSONObject == null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            }
                            r3.LIZ((C633402Sj) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C633402Sj.class));
                            return;
                        }
                        strOptString = jSONObject2.optString("err_tips");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "res.optString(\"err_tips\")");
                    } else {
                        strOptString = "response is empty";
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.LuckyActivationReqManager$getActivationTaskInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    strOptString = "throw " + e.getMessage();
                    iOptInt = -2;
                }
                LuckyDogLogger.i("ActivationReqManager", "uploadTime callback errCode = " + iOptInt + ", errMsg = " + strOptString);
                r3.onFail(iOptInt, strOptString);
            }
        });
    }

    public final String LJIILJJIL() {
        C150F c150fLIZJ;
        C14JL c14jlLIZIZ;
        String strLIZJ;
        Object objLJIIIZ;
        AnonymousClass1503 anonymousClass1503 = this.LIZLLL;
        if (anonymousClass1503 != null && (c150fLIZJ = anonymousClass1503.LIZJ()) != null && (c14jlLIZIZ = c150fLIZJ.LIZIZ()) != null && (strLIZJ = c14jlLIZIZ.LIZJ()) != null) {
            C151U c151u = C151N.LIZ;
            C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.STATIC);
            if (c151sLIZIZ != null && (objLJIIIZ = c151sLIZIZ.LJIIIZ("data.common_info.extra.fe_mojito")) != null) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(new JSONObject(objLJIIIZ.toString()).optString("crosszone_app_info", "")).optJSONObject(strLIZJ);
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject.optString("enName");
                }
                return null;
            }
        }
        return "";
    }

    public final String LJIILL() {
        C150F c150fLIZJ;
        C14JL c14jlLIZIZ;
        String strLIZJ;
        Object objLJIIIZ;
        JSONObject jSONObjectOptJSONObject;
        AnonymousClass1503 anonymousClass1503 = this.LIZLLL;
        if (anonymousClass1503 != null && (c150fLIZJ = anonymousClass1503.LIZJ()) != null && (c14jlLIZIZ = c150fLIZJ.LIZIZ()) != null && (strLIZJ = c14jlLIZIZ.LIZJ()) != null) {
            C151U c151u = C151N.LIZ;
            C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.STATIC);
            if (c151sLIZIZ != null && (objLJIIIZ = c151sLIZIZ.LJIIIZ("data.common_info.extra.fe_mojito")) != null) {
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(new JSONObject(objLJIIIZ.toString()).optString("crosszone_app_info", "")).optJSONObject(strLIZJ);
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("android")) != null) {
                    return jSONObjectOptJSONObject.optString("pkgName");
                }
                return null;
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
        /*
            r5 = this;
            X.05GF r4 = r5.LJIIIIZZ
            if (r4 == 0) goto L44
            com.bytedance.ug.sdk.luckydog.api.task.activation.LuckyActivationState r0 = r5.LIZIZ
            int[] r1 = X.C12ZA.LIZIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            java.lang.String r3 = ""
            if (r1 == r0) goto L51
            r0 = 2
            if (r1 == r0) goto L45
            r2 = r3
        L17:
            r0 = 2131362741(0x7f0a03b5, float:1.8345271E38)
            android.view.View r1 = r4.LIZ(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = "activation_pendant_bottom_tv"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            if (r2 == 0) goto L28
            r3 = r2
        L28:
            r1.setText(r3)
            java.lang.Long r2 = r5.LJII()
            r0 = 2131362743(0x7f0a03b7, float:1.8345275E38)
            android.view.View r1 = r4.LIZ(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = "activation_pendant_top_coin_num_tv"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r1.setText(r0)
        L44:
            return
        L45:
            android.app.Activity r1 = r5.LJ
            if (r1 == 0) goto L5d
            r0 = 2131842560(0x7f115600, float:1.931846E38)
            java.lang.String r2 = r1.getString(r0)
            goto L17
        L51:
            android.app.Activity r1 = r5.LJ
            if (r1 == 0) goto L5d
            r0 = 2131842559(0x7f1155ff, float:1.9318458E38)
            java.lang.String r2 = r1.getString(r0)
            goto L17
        L5d:
            r2 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask.LJIJJLI():void");
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LJI(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LIZIZ(C150C c150c) {
        this.LJIIIZ.remove(c150c);
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LJ(C2191981Ajp c2191981Ajp) {
        this.LJIIIZ.add(c2191981Ajp);
    }

    public final void LJIL(boolean z) {
        if (z) {
            this.LJIIJ = true;
        } else {
            this.LJIIJ = false;
            this.LJIIJJI = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LJIIIZ(Activity activity) {
        if (activity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addActivationPendant fail, activity=");
            sb.append(activity);
            sb.append(", params=");
            sb.append((Object) null);
            LuckyDogALog.i("ActivationManager", StringBuilderCache.release(sb));
            return;
        }
        this.LJIILJJIL = new C2031007qj();
    }

    public final void LJIJ(boolean z) {
        if (!z || (!this.LJIIJ && System.currentTimeMillis() - this.LJIIJJI >= this.LJI)) {
            Activity activity = this.LJ;
            if (activity != null) {
                UIExtKt.ensureMainThread(new ALambdaS566S0200000_41(activity, this, 65));
                return;
            }
            return;
        }
        LuckyDogALog.i("ActivationManager", "showActivationDialog fail, canShowPopup = false");
    }

    public final void LJIJI(boolean z) {
        if (!z || (!this.LJIIJ && System.currentTimeMillis() - this.LJIIJJI >= this.LJI)) {
            Activity activity = this.LJ;
            if (activity != null) {
                UIExtKt.ensureMainThread(new ALambdaS566S0200000_41(activity, this, 66));
                return;
            }
            return;
        }
        LuckyDogALog.i("ActivationManager", "showAwardDialog fail, canShowPopup = false");
    }

    public final String LJIILLIIL(String str) {
        LuckyDogALog.i("ActivationManager", O.C("replaceLuckyDogTargetPage, schema: ", str, ", \n anchorSchema=", this.LIZ));
        String str2 = this.LIZ;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            if (TextUtils.equals(Uri.parse(str).getQueryParameter("need_replace_luckydog_target_page"), ProfileManager.VERSION) && !TextUtils.isEmpty(str2)) {
                str = C1162220gEz.LIZ(str, "luckydog_target_page", str2);
                return str;
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.LuckyActivationTask", "replaceLuckyDogTargetPage", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static FrameLayout.LayoutParams LJIIL(String str) {
        List listSplit$default;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next()));
            }
            if (arrayList.size() == 4) {
                int i = 0;
                Integer num = (Integer) arrayList.get(0);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = (Integer) arrayList.get(1);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num3 = (Integer) arrayList.get(2);
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Integer num4 = (Integer) arrayList.get(3);
                if (num4 != null) {
                    iIntValue4 = num4.intValue();
                } else {
                    iIntValue4 = 0;
                }
                if (iIntValue != -1) {
                    layoutParams.gravity = 48;
                    iIntValue3 = 0;
                } else if (iIntValue3 != -1) {
                    layoutParams.gravity = 80;
                    iIntValue = 0;
                } else {
                    layoutParams.gravity = 48;
                    iIntValue = 0;
                    iIntValue3 = 0;
                }
                if (iIntValue4 != -1) {
                    layoutParams.gravity |= 3;
                    iIntValue2 = 0;
                    i = iIntValue4;
                } else if (iIntValue2 != -1) {
                    layoutParams.gravity |= 5;
                } else {
                    layoutParams.gravity |= 3;
                    iIntValue2 = 0;
                }
                Activity topActivity = LifecycleSDK.getTopActivity();
                layoutParams.setMargins((int) UIUtils.dip2Px(topActivity, i), (int) UIUtils.dip2Px(topActivity, iIntValue), (int) UIUtils.dip2Px(topActivity, iIntValue2), (int) UIUtils.dip2Px(topActivity, iIntValue3));
            }
        }
        return layoutParams;
    }

    public final void LJIJJ(LuckyActivationState luckyActivationState) {
        boolean z;
        final String strLIZLLL;
        final String strLJ;
        final Integer numLJFF;
        final String strLJIIIZ;
        String strLJIIJ;
        String str;
        String strLIZJ;
        String strLIZLLL2;
        String strLIZLLL3;
        C961450b1A c961450b1ALIZ;
        C150E c150e;
        C961450b1A c961450b1ALIZ2;
        C961450b1A c961450b1ALIZ3;
        C961450b1A c961450b1ALIZ4;
        C150F c150fLIZJ;
        C14JL c14jlLIZIZ;
        C150F c150fLIZJ2;
        C14JL c14jlLIZIZ2;
        Integer numLJ;
        AnonymousClass1503 anonymousClass1503;
        Integer numLJ2;
        AnonymousClass1503 anonymousClass15032;
        AnonymousClass1503 anonymousClass15033;
        Integer numLJ3;
        Integer numLJ4;
        String strLIZLLL4 = null;
        int iLIZJ = 0;
        if (this.LIZIZ == LuckyActivationState.NOT_BEGIN || (this.LIZJ != null && (anonymousClass1503 = this.LIZLLL) != null && (((numLJ2 = anonymousClass1503.LJ()) != null && numLJ2.intValue() == 2) || (((anonymousClass15032 = this.LIZLLL) != null && (numLJ4 = anonymousClass15032.LJ()) != null && numLJ4.intValue() == 3) || ((anonymousClass15033 = this.LIZLLL) != null && (numLJ3 = anonymousClass15033.LJ()) != null && numLJ3.intValue() == 1))))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            LuckyDogALog.i("ActivationManager", "not canUpdateActivationStatus");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cur state=");
        sb.append(this.LIZIZ.getState());
        sb.append(", updatestate=");
        sb.append(luckyActivationState.getState());
        LuckyDogALog.i("ActivationManager", StringBuilderCache.release(sb));
        if (this.LIZIZ.getState() >= luckyActivationState.getState()) {
            LuckyDogALog.i("ActivationManager", "updateActivationStatus, state can not go back");
            return;
        }
        this.LIZIZ = luckyActivationState;
        int i = C12ZA.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 126));
                            return;
                        }
                        return;
                    }
                    C150E c150e2 = this.LJFF;
                    if (c150e2 != null && c150e2.LIZJ()) {
                        C14R7 c14r7 = this.LIZJ;
                        if (c14r7 != null) {
                            strLIZLLL4 = c14r7.LIZJ;
                        }
                        if (!C150H.LIZ(strLIZLLL4, PopupType.AWARD)) {
                            UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 125));
                            LJIJI(true);
                            return;
                        }
                    }
                    UIExtKt.ensureMainThread(new ALambdaS152S0110000_41(this, false, 2));
                    return;
                }
                C150E c150e3 = this.LJFF;
                if (c150e3 != null && c150e3.LIZIZ()) {
                    C14R7 c14r72 = this.LIZJ;
                    if (c14r72 != null) {
                        strLIZLLL4 = c14r72.LIZJ;
                    }
                    if (!C150H.LIZ(strLIZLLL4, PopupType.ACTIVATION)) {
                        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 124));
                        LJIJ(true);
                        return;
                    }
                }
                UIExtKt.ensureMainThread(new ALambdaS152S0110000_41(this, false, 2));
                return;
            }
            C150E c150e4 = this.LJFF;
            if (c150e4 != null) {
                strLIZLLL = c150e4.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            C150E c150e5 = this.LJFF;
            if (c150e5 != null) {
                strLJ = c150e5.LJ();
            } else {
                strLJ = null;
            }
            C150E c150e6 = this.LJFF;
            if (c150e6 == null || (numLJFF = c150e6.LJIIIIZZ()) == null) {
                C150E c150e7 = this.LJFF;
                if (c150e7 != null) {
                    numLJFF = c150e7.LJFF();
                } else {
                    numLJFF = null;
                }
            }
            C150E c150e8 = this.LJFF;
            if (c150e8 != null) {
                strLJIIIZ = c150e8.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.14wi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String strOptString;
                    int iOptInt;
                    int iIntValue;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String str2 = strLIZLLL;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        jSONObject.put("crosszone_activity_name", str2);
                        String str4 = strLJ;
                        if (str4 == null) {
                            str4 = "";
                        }
                        jSONObject.put("crosszone_scene", str4);
                        Integer num = numLJFF;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        jSONObject.put("task_id", iIntValue);
                        String str5 = strLJIIIZ;
                        if (str5 != null) {
                            str3 = str5;
                        }
                        jSONObject.put("task_scene", str3);
                        String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/crosszone_task_click/", jSONObject, true).body();
                        iOptInt = -1;
                        if (!TextUtils.isEmpty(strBody)) {
                            JSONObject jSONObject2 = new JSONObject(strBody);
                            iOptInt = jSONObject2.optInt("status_code", -1);
                            if (iOptInt == 0) {
                                return;
                            }
                            strOptString = jSONObject2.optString("err_tips");
                            Intrinsics.checkExpressionValueIsNotNull(strOptString, "res.optString(\"err_tips\")");
                        } else {
                            strOptString = "response is empty";
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.LuckyActivationReqManager$requestCrossZoneTaskClick$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        strOptString = "throw " + e.getMessage();
                        iOptInt = -2;
                    }
                    LuckyDogLogger.i("ActivationReqManager", "uploadTime callback errCode = " + iOptInt + ", errMsg = " + strOptString);
                }
            });
            AnonymousClass1503 anonymousClass15034 = this.LIZLLL;
            if (anonymousClass15034 == null || (numLJ = anonymousClass15034.LJ()) == null || numLJ.intValue() != 1) {
                C150E c150e9 = this.LJFF;
                if (c150e9 != null) {
                    strLJIIJ = c150e9.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                if (!Intrinsics.areEqual(strLJIIJ, "acquisition")) {
                    return;
                }
            }
            AnonymousClass1503 anonymousClass15035 = this.LIZLLL;
            if (anonymousClass15035 != null && (c150fLIZJ2 = anonymousClass15035.LIZJ()) != null && (c14jlLIZIZ2 = c150fLIZJ2.LIZIZ()) != null) {
                strLIZLLL4 = c14jlLIZIZ2.LIZLLL();
            }
            String queryParameter = Uri.parse(strLIZLLL4).getQueryParameter("luckydog_cross_token");
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (C0H7E.LIZ(this.LJ, LJIILL())) {
                str = "installed";
            } else {
                str = "not_installed";
            }
            AnonymousClass1503 anonymousClass15036 = this.LIZLLL;
            if (anonymousClass15036 == null || (c150fLIZJ = anonymousClass15036.LIZJ()) == null || (c14jlLIZIZ = c150fLIZJ.LIZIZ()) == null || (strLIZJ = c14jlLIZIZ.LIZJ()) == null) {
                strLIZJ = "";
            }
            C150E c150e10 = this.LJFF;
            if (c150e10 == null || (c961450b1ALIZ4 = c150e10.LIZ()) == null || (strLIZLLL2 = c961450b1ALIZ4.LIZLLL()) == null) {
                strLIZLLL2 = "";
            }
            C150E c150e11 = this.LJFF;
            if (c150e11 != null && (c961450b1ALIZ3 = c150e11.LIZ()) != null) {
                iLIZJ = c961450b1ALIZ3.LIZJ();
            }
            C150E c150e12 = this.LJFF;
            if (c150e12 == null || (c961450b1ALIZ = c150e12.LIZ()) == null || !c961450b1ALIZ.LIZIZ() || (c150e = this.LJFF) == null || (c961450b1ALIZ2 = c150e.LIZ()) == null || (strLIZLLL3 = c961450b1ALIZ2.LIZLLL()) == null) {
                strLIZLLL3 = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doActivationOpt, installStatus=");
            sb2.append(str);
            sb2.append(", crossToken=");
            sb2.append(queryParameter);
            sb2.append(',');
            sb2.append(" importerAid=");
            sb2.append(strLIZJ);
            sb2.append(", patternToken=");
            sb2.append(strLIZLLL2);
            sb2.append(", writeClipboardToast= ");
            sb2.append(strLIZLLL3);
            sb2.append(", optimizeType=");
            sb2.append(iLIZJ);
            LuckyDogALog.i("ActivationManager", StringBuilderCache.release(sb2));
            C462320Hxr.LIZ(iLIZJ, str, strLIZJ, queryParameter, strLIZLLL2, strLIZLLL3);
            return;
        }
        LJIILIIL();
        Activity activity = this.LJ;
        if (!(activity instanceof FragmentActivity)) {
            return;
        }
        if (activity != null) {
            ((ComponentActivity) activity).getLifecycle().removeObserver(this.LJIILLIIL);
            Activity activity2 = this.LJ;
            if (activity2 != null) {
                ((ComponentActivity) activity2).getLifecycle().addObserver(this.LJIILLIIL);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }

    @Override // X.InterfaceC2192011Ajs
    public final void LJIIIIZZ(Activity activity, C14R7 c14r7) {
        this.LIZJ = c14r7;
        this.LJ = activity;
        LJIJJ(LuckyActivationState.BEGIN);
    }

    public final JSONObject LJIIJJI(String str, String str2) throws JSONException {
        String str3;
        String strLIZLLL;
        String strLJ;
        String strLIZLLL2;
        String str4;
        String strLIZ;
        String str5;
        String strLJIIJ;
        String str6;
        C150F c150fLIZJ;
        C14JL c14jlLIZIZ;
        String strLIZJ;
        String strLJII;
        String strOptString;
        C150F c150fLIZJ2;
        JSONObject jSONObject = new JSONObject();
        try {
            C14R7 c14r7 = this.LIZJ;
            String str7 = "";
            if (c14r7 == null || (str3 = c14r7.LIZIZ) == null) {
                str3 = "";
            }
            jSONObject.put("activity_name", str3);
            C150E c150e = this.LJFF;
            Integer intOrNull = null;
            if (c150e != null) {
                strLIZLLL = c150e.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('_');
            C150E c150e2 = this.LJFF;
            if (c150e2 != null) {
                strLJ = c150e2.LJ();
            } else {
                strLJ = null;
            }
            sb.append(strLJ);
            jSONObject.put("daoliang_activity_name", Intrinsics.stringPlus(strLIZLLL, StringBuilderCache.release(sb)));
            AnonymousClass1503 anonymousClass1503 = this.LIZLLL;
            if (anonymousClass1503 != null) {
                strLIZLLL2 = anonymousClass1503.LIZLLL();
            } else {
                strLIZLLL2 = null;
            }
            jSONObject.put("task_id", strLIZLLL2);
            jSONObject.put("app_name", LJIILJJIL());
            if (this.LIZIZ.getState() >= LuckyActivationState.REWARD_FINISH.getState()) {
                str4 = "3";
            } else if (this.LIZIZ.getState() >= LuckyActivationState.TASK_FINISH.getState()) {
                str4 = "2";
            } else {
                str4 = ProfileManager.VERSION;
            }
            jSONObject.put("task_status", str4);
            jSONObject.put("type", LiveAudienceAvatarConfig.DEFAULT);
            AnonymousClass1503 anonymousClass15032 = this.LIZLLL;
            if (anonymousClass15032 != null && (c150fLIZJ2 = anonymousClass15032.LIZJ()) != null) {
                strLIZ = c150fLIZJ2.LIZ();
            } else {
                strLIZ = null;
            }
            jSONObject.put("task_content", strLIZ);
            jSONObject.put("position", str);
            C150E c150e3 = this.LJFF;
            if (c150e3 != null && (strLJII = c150e3.LJII()) != null && (strOptString = new JSONObject(strLJII).optString("user_lt_level")) != null) {
                str7 = strOptString;
            }
            jSONObject.put("active_label", str7);
            if (C0H7E.LIZ(this.LJ, LJIILL())) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            jSONObject.put("is_install_app", str5);
            C150E c150e4 = this.LJFF;
            if (c150e4 != null) {
                strLJIIJ = c150e4.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            if (Intrinsics.areEqual(strLJIIJ, "activation")) {
                str6 = "active";
            } else {
                str6 = "new";
            }
            jSONObject.put("duration", str6);
            AnonymousClass1503 anonymousClass15033 = this.LIZLLL;
            if (anonymousClass15033 != null && (c150fLIZJ = anonymousClass15033.LIZJ()) != null && (c14jlLIZIZ = c150fLIZJ.LIZIZ()) != null && (strLIZJ = c14jlLIZIZ.LIZJ()) != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZJ);
            }
            jSONObject.put("to_app_id", intOrNull);
            jSONObject.put("button_name", str2);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.LuckyActivationTask", "createDPlanTaskJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
