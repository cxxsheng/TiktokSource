package com.ss.android.ugc.luckybird.pendant.core;

import X.AbstractC1136190fZ0;
import X.C0ITQ;
import X.C1107990epW;
import X.C1133690fUy;
import X.C1134280fVv;
import X.C1134320fVz;
import X.C1134330fW0;
import X.C1134400fW7;
import X.C1134720fWd;
import X.C1134810fWm;
import X.C1135730fYG;
import X.C1135780fYL;
import X.C1135790fYM;
import X.C1136090fYq;
import X.C1137150faY;
import X.C1137170faa;
import X.C790710UtG;
import X.InterfaceC1134780fWj;
import X.InterfaceC1135920fYZ;
import X.InterfaceC1137380fav;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.delegate.UPDATE_TYPE;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.IProxySchemaService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.core.usecase.DouyinPendantUseCase;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.core.view.PendantRelatedViewHolder;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FlameSubPendantView;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantProgressOptExp;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class IncentivePendantPresenter implements InterfaceC1137380fav<C1135780fYL> {
    public static volatile MainPendantView LIZIZ;
    public static FlameSubPendantView LIZJ;
    public static boolean LJI;
    public static C1135780fYL LJII;
    public static C1135780fYL LJIIIIZZ;
    public static String LJIIJJI;
    public static final DouyinPendantUseCase LJIIL;
    public static final IncentivePendantPresenter LIZ = new IncentivePendantPresenter();
    public static final PendantRelatedViewHolder LIZLLL = new PendantRelatedViewHolder();
    public static volatile boolean LJ = true;
    public static boolean LJFF = true;
    public static String LJIIIZ = "circle";
    public static final int LJIIJ = ((Number) PendantProgressOptExp.LIZ.getValue()).intValue();

    @Override // X.InterfaceC1137380fav
    public final C1134400fW7 LIZ() {
        return C1134400fW7.LIZ;
    }

    public static C1134720fWd LJIIJ() {
        MainPendantView mainPendantView = LIZIZ;
        if (mainPendantView != null) {
            return mainPendantView.getPermanentUIData();
        }
        return null;
    }

    static {
        new AbstractC1136190fZ0() { // from class: X.0fWF
            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void tryHandlePendant(C1136680fZn event) {
                String str;
                InterfaceC1137250fai interfaceC1137250faiLIZ;
                C790710UtG currentScene;
                Intrinsics.checkNotNullParameter(event, "event");
                C1137200fad c1137200fad = C1137210fae.LIZIZ;
                if (c1137200fad != null && (interfaceC1137250faiLIZ = c1137200fad.LIZ()) != null && (currentScene = interfaceC1137250faiLIZ.getCurrentScene()) != null) {
                    str = currentScene.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "playlet_center") || Intrinsics.areEqual(str, "playlet_detail")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onEventPlayletCountDownEvent is called, event = ");
                    sb.append(event);
                    sb.append('.');
                    C1137170faa.LIZ(4, "DylitePendantUseCase", StringBuilderCache.release(sb));
                    if (event.LIZ) {
                        C1137170faa.LIZ(4, "DylitePendantUseCase", "tryResumePendant");
                        IncentivePendantPresenter.LIZ.getClass();
                        IncentivePendantPresenter.LJIILLIIL("playlet", true);
                    } else {
                        C1137170faa.LIZ(4, "DylitePendantUseCase", "tryPausePendant");
                        IncentivePendantPresenter.LIZ.getClass();
                        IncentivePendantPresenter.LJIILLIIL("playlet", false);
                    }
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEventHandleExtentWithAntiBrushing(C1136360fZH event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C1137170faa.LIZ(4, "DylitePendantUseCase", "onEventHandleExtentWithAntiBrushing");
                LuckyBirdServiceImpl.LIZ().LJIIZILJ("anti_brush_playlet", new C1134720fWd(new C1133690fUy(null, null, null, new C1134310fVy("bubble", new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8("解锁本集继续计时", "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8("立即解锁", "#FFDB7F", false, null, 12.0f, null)), null, null, null, Boolean.FALSE, new C1126860fJx(null, 11, 11, 0, null, Integer.valueOf(R.drawable.__res_0x7f084b76), "#FFC531"), null, null, null, null, null, null, true, null), null, new C1126140fIn(5000, null), null, null, new C1134330fW0(null, "SEND_EVENT_FOR_PLAYLET", null, null, false, null, null), 0, null, null, null), null, null, null, 0, null), (List) null, 6), null);
            }
        };
        LJIIL = new DouyinPendantUseCase();
        new CopyOnWriteArrayList();
    }

    public static boolean LJIIJJI() {
        MainPendantView mainPendantView;
        ConstraintLayout pendantRootView;
        MainPendantView mainPendantView2 = LIZIZ;
        Context context = null;
        if ((mainPendantView2 instanceof View) && mainPendantView2 != null) {
            context = mainPendantView2.getContext();
        }
        if (context == null || (mainPendantView = LIZIZ) == null || (pendantRootView = mainPendantView.getPendantRootView()) == null || pendantRootView.getVisibility() != 0) {
            return false;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (!Intrinsics.areEqual(currentActivity, ContextExtKt.LIZ(context))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1137380fav
    public final void LJ(C1135780fYL c1135780fYL) {
        LJII(c1135780fYL);
    }

    public static void LJIILL(List list) {
        C0ITQ.LIZ(new ALambdaS856S0100000_25(list, (List<C1134810fWm>) 437), false);
    }

    @Override // X.InterfaceC1137380fav
    public final void LIZIZ(C1136090fYq c1136090fYq) {
        C0ITQ.LIZ(new ALambdaS856S0100000_25(c1136090fYq, 435), true);
    }

    @Override // X.InterfaceC1137380fav
    public final void LIZLLL(C1136090fYq c1136090fYq) {
        C0ITQ.LIZ(new ALambdaS856S0100000_25(c1136090fYq, 434), true);
    }

    public static void LJIILIIL(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removePendantView ");
        sb.append(activity);
        C1137170faa.LIZ(3, "PendantLifeManager", StringBuilderCache.release(sb));
        C0ITQ.LIZ(new ALambdaS856S0100000_25(activity, 436), true);
    }

    @Override // X.InterfaceC1137380fav
    public final void LJFF(C1135780fYL c1135780fYL) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindData ");
        if (c1135780fYL != null) {
            string = c1135780fYL.toString();
        } else {
            string = null;
        }
        sb.append(string);
        C1137170faa.LIZ(3, "PendantLifeManager", StringBuilderCache.release(sb));
        LJII(c1135780fYL);
    }

    @Override // X.InterfaceC1137380fav
    public final void LJI(C1136090fYq c1136090fYq) {
        Activity activity;
        C790710UtG c790710UtG;
        WeakReference<Activity> weakReference;
        C1137170faa.LIZ(3, "PendantLifeManager", "onDestroy");
        if (c1136090fYq != null && (c790710UtG = c1136090fYq.LIZ) != null && (weakReference = c790710UtG.LIZIZ) != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        LJIILIIL(activity);
        LIZJ = null;
        LIZIZ = null;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    public static void LJII(C1135780fYL c1135780fYL) {
        UPDATE_TYPE update_type;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJIIL.LIZIZ = c1135780fYL;
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (c1135780fYL != null) {
            update_type = c1135780fYL.LJI;
        } else {
            update_type = null;
        }
        if (update_type == UPDATE_TYPE.UPDATE_TYPE_PROGRESS) {
            float fSqrt = c1135780fYL.LJII;
            int i = LJIIJ;
            if (i == 1) {
                fSqrt = RangesKt___RangesKt.coerceAtMost(10 * ((float) Math.sqrt(fSqrt * 100)), 100.0f) / 100.0f;
            } else if (i == 2) {
                float f = 100;
                fSqrt = (float) Math.sqrt(10000 - Math.pow((fSqrt * f) - f, 2.0d));
            }
            MainPendantView mainPendantView = LIZIZ;
            if (mainPendantView != null) {
                mainPendantView.Z2(fSqrt);
                return;
            }
            return;
        }
        C0ITQ.LIZ(new ALambdaS856S0100000_25(c1135780fYL, 433), false);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public static void LJIILJJIL(String str) {
        String activityName;
        MainPendantView mainPendantView = LIZIZ;
        if (mainPendantView != null) {
            C1135730fYG.LJIIIIZZ = true;
            EventMapBuilder eventMapBuilderLIZ = C1135730fYG.LIZ(mainPendantView);
            eventMapBuilderLIZ.appendParam("is_cold_start", Boolean.valueOf(C1135730fYG.LIZ));
            if (C1135730fYG.LIZ) {
                C1135730fYG.LIZ = false;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("common_pendant_show", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "reportPendantShowEvent", "(Lcom/ss/android/ugc/luckybird/pendant/core/view/IPendantView;)V", "0");
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1135790fYM c1135790fYM = C1135790fYM.LIZIZ;
            c1135790fYM.reportOldPendantShowEvent(Intrinsics.areEqual(str, "extend"), LJII);
            FlameSubPendantView flameSubPendantView = LIZJ;
            if (flameSubPendantView != null && flameSubPendantView.LIZ(R.id.i9__res_0x7f0a3f35).getVisibility() == 0) {
                FlameSubPendantView flameSubPendantView2 = LIZJ;
                if (flameSubPendantView2 != null) {
                    activityName = flameSubPendantView2.getActivityName();
                } else {
                    activityName = null;
                }
                c1135790fYM.reportSubPendantShowEvent(activityName);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
    public static void LJIIL(C1134330fW0 c1134330fW0) {
        String strReplaceSchema;
        String strLIZIZ;
        LinkedHashMap linkedHashMap;
        String asString;
        String strLIZIZ2;
        IProxySchemaService iProxySchemaServiceLIZ;
        Context viewContext = null;
        if (c1134330fW0 != null && (strLIZIZ2 = c1134330fW0.LIZIZ()) != null && (iProxySchemaServiceLIZ = ProxySchemaDummyServiceImpl.LIZ()) != null) {
            strReplaceSchema = iProxySchemaServiceLIZ.replaceSchema(strLIZIZ2);
        } else {
            strReplaceSchema = null;
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strReplaceSchema)) {
            if (c1134330fW0 != null) {
                c1134330fW0.LIZJ(strReplaceSchema);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replace schema with ");
            sb.append(strReplaceSchema);
            C1137170faa.LIZ(4, "PendantLifeManager", StringBuilderCache.release(sb));
        }
        if (c1134330fW0 != null && (strLIZIZ = c1134330fW0.LIZIZ()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZIZ)) {
            Uri uri = Uri.parse(strLIZIZ);
            Uri.Builder uriBuilder = uri.buildUpon();
            String strLIZ = c1134330fW0.LIZ();
            if (strLIZ != null && !Intrinsics.areEqual(strLIZ, "")) {
                linkedHashMap = new LinkedHashMap();
                try {
                    JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(strLIZ, JsonObject.class);
                    Set<String> setKeySet = jsonObject.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    for (String str : setKeySet) {
                        JsonElement jsonElement = jsonObject.get(str);
                        if (jsonElement != null) {
                            asString = jsonElement.getAsString();
                        } else {
                            asString = null;
                        }
                        if (str != null && str.length() != 0 && asString != null && asString.length() != 0) {
                            linkedHashMap.put(str, asString);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.ut.PendantExtensionsKt", "str8mut1ma", "java/lang/Throwable", ProfileManager.VERSION);
                    C1137170faa.LIZ(6, "PendantExtensions", "str2Map, e=" + th);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    uriBuilder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            } else {
                linkedHashMap = null;
            }
            c1134330fW0.LJI = linkedHashMap;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                DouyinPendantUseCase douyinPendantUseCase = LJIIL;
                Intrinsics.checkNotNull(uriBuilder);
                Intrinsics.checkNotNull(uri);
                douyinPendantUseCase.getClass();
                Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            String string = uriBuilder.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("jump: schema ");
            sb2.append(string);
            C1137170faa.LIZ(4, "PendantLifeManager", StringBuilderCache.release(sb2));
            c1134330fW0.LIZJ(string);
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Boolean.valueOf(LJIIL.LIZ());
        }
        if (((Boolean) callScope2.getCallResult().value).booleanValue()) {
            C1137170faa.LIZ(4, "PendantLifeManager", "performPendantClick. consumed by usecase#beforePendantClick");
            return;
        }
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            CallResult callResult2 = callScope3.getCallResult();
            InterfaceC1135920fYZ interfaceC1135920fYZ = LJIIL.LIZ;
            if (interfaceC1135920fYZ != null) {
                viewContext = interfaceC1135920fYZ.getViewContext();
            }
            CallScope callScope4 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope4.getHasMatched()) {
                CallResult callResult3 = callScope4.getCallResult();
                C1135790fYM.LIZIZ.doOriginClick(viewContext);
                callResult3.value = Unit.INSTANCE;
            }
            callScope4.getCallResult();
            callResult2.value = Boolean.TRUE;
        }
        boolean zBooleanValue = ((Boolean) callScope3.getCallResult().value).booleanValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("performPendantClick. consumed=");
        sb3.append(zBooleanValue);
        C1137170faa.LIZ(4, "PendantLifeManager", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0356 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x029a A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02b0 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02b7 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02c7 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02d6 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02ec A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f3 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0303 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0312 A[Catch: Exception -> 0x03e8, TryCatch #0 {Exception -> 0x03e8, blocks: (B:30:0x0170, B:32:0x0181, B:36:0x0191, B:41:0x0283, B:42:0x0287, B:44:0x028b, B:46:0x028f, B:47:0x0296, B:49:0x029a, B:50:0x029e, B:55:0x02b0, B:56:0x02b3, B:58:0x02b7, B:62:0x02bf, B:63:0x02c3, B:65:0x02c7, B:67:0x02cb, B:68:0x02d2, B:70:0x02d6, B:71:0x02da, B:76:0x02ec, B:77:0x02ef, B:79:0x02f3, B:83:0x02fb, B:84:0x02ff, B:86:0x0303, B:88:0x0307, B:89:0x030e, B:91:0x0312, B:92:0x0316, B:107:0x034f, B:108:0x0352, B:110:0x0356, B:111:0x0359, B:113:0x039f, B:114:0x03a9, B:116:0x03ad, B:117:0x03b7, B:119:0x03bb, B:120:0x03c5, B:122:0x03c9, B:123:0x03d1, B:125:0x03d5, B:126:0x03df, B:97:0x0328, B:100:0x032e, B:101:0x0336, B:103:0x033a, B:104:0x0342, B:106:0x0346, B:34:0x0187), top: B:136:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0327  */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1137380fav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1136090fYq r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1095
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter.LIZJ(X.0fYq):void");
    }

    public static void LJIILLIIL(String str, boolean z) {
        PlayVideoTask playVideoTask;
        InterfaceC1134780fWj interfaceC1134780fWjLIZ = C1137150faY.LIZ();
        IBaseTask iBaseTaskLIZ = null;
        if (interfaceC1134780fWjLIZ != null) {
            iBaseTaskLIZ = interfaceC1134780fWjLIZ.LIZ();
        }
        if ((iBaseTaskLIZ instanceof PlayVideoTask) && (playVideoTask = (PlayVideoTask) iBaseTaskLIZ) != null) {
            playVideoTask.LJIIJ(str, z);
        }
    }

    public static void LJIIIZ(String str, boolean z) {
        LJIILJJIL(str);
        if (Intrinsics.areEqual(LiveAudienceAvatarConfig.DEFAULT, str) && z) {
            try {
                C1107990epW.LIZIZ();
                C1107990epW.LIZJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(622), 144), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(623), 144));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.co.IncentivePendantPresenter", "dealPendantViewShow", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                C1137170faa.LIZ(4, "PendantLifeManager", message);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    public static void LJIIIIZZ(C1134330fW0 c1134330fW0, String str) {
        String activityName;
        MainPendantView mainPendantView = LIZIZ;
        if (mainPendantView != null) {
            EventMapBuilder eventMapBuilderLIZ = C1135730fYG.LIZ(mainPendantView);
            eventMapBuilderLIZ.appendParam("is_cold_start", Boolean.valueOf(C1135730fYG.LIZIZ));
            if (C1135730fYG.LIZIZ) {
                C1135730fYG.LIZIZ = false;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("common_pendant_click", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "reportPendantClickEvent", "(Lcom/ss/android/ugc/luckybird/pendant/core/view/IPendantView;)V", "0");
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1135790fYM c1135790fYM = C1135790fYM.LIZIZ;
            c1135790fYM.reportOldPendantClickEvent(Intrinsics.areEqual(str, "extend"), LJII);
            FlameSubPendantView flameSubPendantView = LIZJ;
            if (flameSubPendantView != null && flameSubPendantView.LIZ(R.id.i9__res_0x7f0a3f35).getVisibility() == 0) {
                FlameSubPendantView flameSubPendantView2 = LIZJ;
                if (flameSubPendantView2 != null) {
                    activityName = flameSubPendantView2.getActivityName();
                } else {
                    activityName = null;
                }
                c1135790fYM.reportSubPendantClickEvent(activityName);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            LJIIL.getClass();
            callResult2.value = Boolean.FALSE;
        }
        if (((Boolean) callScope2.getCallResult().value).booleanValue()) {
            C1137170faa.LIZ(4, "PendantLifeManager", "dealPendantViewClick. intercepted");
            return;
        }
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope3.getCallResult().value).booleanValue()) {
            final ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(c1134330fW0, 273);
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "", "red_packet_page", null, new AccountProxyService.OnLoginCallback() { // from class: X.0fYX
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        C1137170faa.LIZ(4, "PendantExtensions", "ensureLogin onResultOK is called.");
                        aLambdaS909S0100000_25.invoke(Boolean.TRUE);
                    }
                });
                return;
            } else {
                aLambdaS909S0100000_25.invoke(Boolean.TRUE);
                return;
            }
        }
        LJIIL(c1134330fW0);
    }

    public static void LJIIZILJ(String scene, C1134720fWd uiData, Function0 function0) {
        String strLIZ;
        C1134280fVv c1134280fVvLIZJ;
        C1134320fVz c1134320fVzLIZLLL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        if (LIZIZ == null) {
            C1137170faa.LIZ(4, "PendantLifeManager", "mainPendantView is null");
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        C1133690fUy c1133690fUy = uiData.LIZ;
        if (c1133690fUy != null && (c1134280fVvLIZJ = c1133690fUy.LIZJ()) != null && (c1134320fVzLIZLLL = c1134280fVvLIZJ.LIZLLL()) != null) {
            strLIZ = c1134320fVzLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        if (Intrinsics.areEqual(strLIZ, "count_down")) {
            C1137170faa.LIZ(4, "PendantLifeManager", "stop timer due capsule count down ui data update");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("capsule_count_down_");
            sb.append(scene);
            LJIILLIIL(StringBuilderCache.release(sb), false);
        }
        LJIIIZ = scene;
        MainPendantView mainPendantView = LIZIZ;
        if (mainPendantView != null) {
            mainPendantView.r0(uiData, true, true, new ALambdaS550S0200000_25(uiData, (C1134720fWd) function0, (Function0<Unit>) 82));
        }
    }
}
