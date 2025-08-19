package com.bytedance.user.engagement.widget.service.impl;

import X.C02ZK;
import X.C0HCR;
import X.C0HCT;
import X.C1987507ji;
import X.C446290HVg;
import X.C447570Ha4;
import X.C447580Ha5;
import X.C447660HaD;
import X.C460970Hvg;
import X.C462770Hya;
import X.C462840Hyh;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463180HzF;
import X.InterfaceC447640HaB;
import X.InterfaceC462800Hyd;
import X.InterfaceC462830Hyg;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.helper.ComponentLaunchMonitorHelper;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.widget.utils.MaxSizeHashMap;
import com.ss.android.common.util.ToolUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class WidgetEventServiceImpl extends BaseJson implements InterfaceC462800Hyd, InterfaceC447640HaB, InterfaceC462830Hyg {
    public static final WidgetEventServiceImpl a = new WidgetEventServiceImpl();
    public static final MaxSizeHashMap<Object, Object[]> b = new MaxSizeHashMap<>(30);
    public static final Lazy c = LazyKt__LazyJVMKt.lazy((WidgetEventServiceImpl$IIntentSenderConstructor$2) new Function0<Constructor<?>>() { // from class: com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$IIntentSenderConstructor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Constructor<?> invoke() {
            Class[] clsArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.IIntentSender")};
            Method method = C02ZK.LIZLLL;
            if (method != null) {
                try {
                    return (Constructor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, PendingIntent.class, new Object[]{clsArr});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "gcon32", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DoubleReflector");
                    sb.append(String.format("getConstructor %s<init>%s failed !!!", PendingIntent.class.getName(), 1));
                    Logger.e("DoubleReflector", StringBuilderCache.release(sb), th);
                    return null;
                }
            }
            return null;
        }
    });

    @Override // X.InterfaceC462830Hyg
    public final int getPriority() {
        return 0;
    }

    public static C1987507ji LJJI() {
        return SettingsServiceImpl.LIZ.LIZIZ().LJJJLL();
    }

    public final void LJJIII(HashMap<String, Integer> widgetInstallSizeMap) {
        Intrinsics.checkNotNullParameter(widgetInstallSizeMap, "widgetInstallSizeMap");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetEventServiceImpl$reportWidgetStatusEvent$1(widgetInstallSizeMap, null), 2, null);
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetAddDialogClickEvent$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetAddDialogClickEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $clickPosition;
        public final /* synthetic */ String $dialogType;
        public final /* synthetic */ JSONObject $extra;
        public final /* synthetic */ String $popType;
        public final /* synthetic */ String $showFrom;
        public final /* synthetic */ String $widgetName;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$extra = jSONObject;
            this.$widgetName = str;
            this.$popType = str2;
            this.$showFrom = str3;
            this.$dialogType = str4;
            this.$clickPosition = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$extra, this.$widgetName, this.$popType, this.$showFrom, this.$dialogType, this.$clickPosition, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = this.$extra;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                WidgetEventServiceImpl widgetEventServiceImpl = WidgetEventServiceImpl.a;
                widgetEventServiceImpl.add(jSONObject, "widget_type", this.$widgetName);
                widgetEventServiceImpl.add(jSONObject, "pop_type", this.$popType);
                String str = this.$showFrom;
                if (str != null) {
                    widgetEventServiceImpl.add(jSONObject, "show_from", str);
                }
                widgetEventServiceImpl.add(jSONObject, "dialog_type", this.$dialogType);
                widgetEventServiceImpl.add(jSONObject, "click_target", this.$clickPosition);
                C463110Hz8.LIZJ().LIZ("widget_auth_click", jSONObject);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetAddDialogShowEvent$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetAddDialogShowEvent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2429831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $dialogType;
        public final /* synthetic */ JSONObject $extra;
        public final /* synthetic */ String $popType;
        public final /* synthetic */ String $showFrom;
        public final /* synthetic */ String $widgetName;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2429831(JSONObject jSONObject, String str, String str2, String str3, String str4, Continuation<? super C2429831> continuation) {
            super(2, continuation);
            this.$extra = jSONObject;
            this.$widgetName = str;
            this.$popType = str2;
            this.$showFrom = str3;
            this.$dialogType = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2429831(this.$extra, this.$widgetName, this.$popType, this.$showFrom, this.$dialogType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = this.$extra;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                WidgetEventServiceImpl widgetEventServiceImpl = WidgetEventServiceImpl.a;
                widgetEventServiceImpl.add(jSONObject, "widget_type", this.$widgetName);
                widgetEventServiceImpl.add(jSONObject, "pop_type", this.$popType);
                String str = this.$showFrom;
                if (str != null) {
                    widgetEventServiceImpl.add(jSONObject, "show_from", str);
                }
                widgetEventServiceImpl.add(jSONObject, "dialog_type", this.$dialogType);
                C463110Hz8.LIZJ().LIZ("widget_auth_show", jSONObject);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC462830Hyg
    public final void LJI(C446290HVg launchComponent) {
        Intent intent;
        Intent intent2;
        Intrinsics.checkNotNullParameter(launchComponent, "launchComponent");
        if (LJJI().LIZJ() == 1 && (intent2 = launchComponent.LIZIZ) != null) {
            String stringExtra = intent2.getStringExtra("engagement_widget_payload");
            if (!TextUtils.isEmpty(stringExtra)) {
                C462770Hya c462770Hya = (C462770Hya) GsonUtils.LIZ(C462770Hya.class, stringExtra);
                C463080Hz5.LIZ("WidgetEventServiceImpl", Intrinsics.stringPlus("find widget click:", c462770Hya));
                if (c462770Hya != null) {
                    int[] iArrLIZ = c462770Hya.LIZ();
                    int length = iArrLIZ.length;
                    int i = 0;
                    while (i < length) {
                        int i2 = iArrLIZ[i];
                        i++;
                        a.getClass();
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetEventServiceImpl$onWidgetClick$1(i2, intent2, null), 2, null);
                    }
                }
            }
        }
        if (launchComponent.LIZ != 2 || (intent = launchComponent.LIZIZ) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetEventServiceImpl$onComponentLaunch$2$1(intent, null), 2, null);
    }

    public final void LJJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ToolUtils.isMainProcess(context)) {
            C463080Hz5.LIZ("WidgetEventServiceImpl", "[applicationOnCreate]do nothing because cur is not main process");
            return;
        }
        C463080Hz5.LIZ("WidgetEventServiceImpl", "[applicationOnCreate]hook ActivityThread for monitor widget click");
        if (C447570Ha4.g == null) {
            synchronized (C447570Ha4.class) {
                if (C447570Ha4.g == null) {
                    C447570Ha4.g = new C447570Ha4();
                }
            }
        }
        C447570Ha4.g.LIZ(this);
        C463080Hz5.LIZ("WidgetEventServiceImpl", "[applicationOnCreate]hook ActivityManagerService for monitor PendingIntent create");
        C447580Ha5.LIZLLL().LIZ(this);
        ComponentLaunchMonitorHelper.a.LIZ(this);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetEventServiceImpl$applicationOnCreate$1(null), 2, null);
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetUnInstallEvent$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetUnInstallEvent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2429841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $id;
        public final /* synthetic */ long $updateTime;
        public final /* synthetic */ String $widgetSource;
        public final /* synthetic */ String $widgetType;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2429841(String str, long j, String str2, int i, Continuation<? super C2429841> continuation) {
            super(2, continuation);
            this.$widgetType = str;
            this.$updateTime = j;
            this.$widgetSource = str2;
            this.$id = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2429841(this.$widgetType, this.$updateTime, this.$widgetSource, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = new JSONObject();
                WidgetEventServiceImpl widgetEventServiceImpl = WidgetEventServiceImpl.a;
                widgetEventServiceImpl.add(jSONObject, "widget_type", this.$widgetType);
                widgetEventServiceImpl.add(jSONObject, "event_type", "remove");
                widgetEventServiceImpl.add(jSONObject, "update_time", this.$updateTime);
                widgetEventServiceImpl.add(jSONObject, "widget_source", this.$widgetSource);
                C463110Hz8.LIZJ().LIZ("ug_widget", jSONObject);
                int i = this.$id;
                C463080Hz5.LIZ("WidgetStoreServiceImpl", Intrinsics.stringPlus("[onWidgetDelete]id:", Integer.valueOf(i)));
                try {
                    SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
                    C0HCR c0hcr = (C0HCR) ((C0HCT) SettingsServiceImpl.LIZIZ.getValue()).edit();
                    c0hcr.remove(Intrinsics.stringPlus("engagement_widget_", Integer.valueOf(i)));
                    c0hcr.apply();
                    C463080Hz5.LIZ("WidgetStoreServiceImpl", Intrinsics.stringPlus("[onWidgetDelete]finished delete :", Integer.valueOf(i)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.se.im.WidgetStoreServiceImpl", "onWidgetDelete", "java/lang/Throwable", ProfileManager.VERSION);
                    C463080Hz5.LIZJ("WidgetStoreServiceImpl", "[onWidgetDelete]error ", th);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetUpdateEvent$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetUpdateEvent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2429851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $hasForeGround;
        public final /* synthetic */ int $id;
        public final /* synthetic */ long $updateTime;
        public final /* synthetic */ String $widgetType;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2429851(int i, String str, long j, boolean z, Continuation<? super C2429851> continuation) {
            super(2, continuation);
            this.$id = i;
            this.$widgetType = str;
            this.$updateTime = j;
            this.$hasForeGround = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2429851(this.$id, this.$widgetType, this.$updateTime, this.$hasForeGround, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C462840Hyh c462840Hyh = C462840Hyh.LIZ;
                int i = this.$id;
                String componentName = this.$widgetType;
                long j = this.$updateTime;
                Intrinsics.checkNotNullParameter(componentName, "componentName");
                C463080Hz5.LIZ("WidgetStoreServiceImpl", Intrinsics.stringPlus("[onWidgetUpdate]id:", Integer.valueOf(i)));
                try {
                    C463180HzF c463180HzFLIZJ = c462840Hyh.LIZJ(i);
                    if (c463180HzFLIZJ == null) {
                        C463080Hz5.LJ("WidgetStoreServiceImpl", "[onWidgetUpdate]storeInfo for " + i + " is null,do nothing");
                    } else {
                        c463180HzFLIZJ.LIZJ(j);
                        String strStringPlus = Intrinsics.stringPlus("engagement_widget_", Integer.valueOf(i));
                        String strLIZIZ = GsonUtils.LIZIZ(c463180HzFLIZJ);
                        Intrinsics.checkNotNull(strLIZIZ);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(storeInfo)!!");
                        C0HCR c0hcr = (C0HCR) ((C0HCT) SettingsServiceImpl.LIZIZ.getValue()).edit();
                        c0hcr.putString(strStringPlus, strLIZIZ);
                        c0hcr.apply();
                        C463080Hz5.LIZ("WidgetStoreServiceImpl", Intrinsics.stringPlus("[onWidgetUpdate]finished update :", Integer.valueOf(i)));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.se.im.WidgetStoreServiceImpl", "onWidgetUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                    C463080Hz5.LIZJ("WidgetStoreServiceImpl", "[onWidgetUpdate]error ", th);
                }
                JSONObject jSONObject = new JSONObject();
                WidgetEventServiceImpl widgetEventServiceImpl = WidgetEventServiceImpl.a;
                widgetEventServiceImpl.add(jSONObject, "widget_type", this.$widgetType);
                widgetEventServiceImpl.add(jSONObject, "update_time", this.$updateTime);
                widgetEventServiceImpl.add(jSONObject, "has_foreground", this.$hasForeGround);
                C463110Hz8.LIZJ().LIZ("ug_widget_refresh", jSONObject);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC447640HaB
    public final C447660HaD LJIIIZ(Object obj, Method method, Object[] objArr) {
        if (method != null && objArr != null) {
            char c2 = 6;
            if (TextUtils.equals(method.getName(), "updateAppWidgetIds")) {
                a.getClass();
                C463080Hz5.LIZ("WidgetEventServiceImpl", Intrinsics.stringPlus("[modifyIntentIfNecessaryForWidgetClickMonitor]:", method.getName()));
                try {
                    if (TextUtils.equals(method.getName(), "updateAppWidgetIds")) {
                        if (LJJI().LIZJ() == 0) {
                            C463080Hz5.LIZ("WidgetEventServiceImpl", "[modifyIntentIfNecessaryForWidgetClickMonitor]:getWidgetEventConfig().widgetClickEventMonitorMode is WIDGET_CLICK_EVENT_MONITOR_MODE_DO_NOTHING, do nothing");
                            return null;
                        }
                        if (objArr.length == 3) {
                            int[] iArr = (int[]) objArr[1];
                            RemoteViews remoteViews = (RemoteViews) objArr[2];
                            if (!C460970Hvg.LIZ.LIZ()) {
                                C463080Hz5.LIZ("WidgetEventServiceImpl", "[modifyIntentIfNecessaryForWidgetClickMonitor]:monitor widget click failed because RemoteViewUtils init failed");
                                return null;
                            }
                            Field field = C460970Hvg.LIZIZ;
                            if (field == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mActionsField");
                                field = null;
                            }
                            Object obj2 = field.get(remoteViews);
                            if (obj2 != null) {
                                Iterator it = ((ArrayList) obj2).iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    Class<?> cls = next.getClass();
                                    Class<?> cls2 = C460970Hvg.LIZJ;
                                    if (cls2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("onClickResponseAction");
                                        cls2 = null;
                                    }
                                    if (Intrinsics.areEqual(cls, cls2)) {
                                        Field field2 = C460970Hvg.LIZLLL;
                                        if (field2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("responseField");
                                            field2 = null;
                                        }
                                        Object obj3 = field2.get(next);
                                        Field field3 = C460970Hvg.LJFF;
                                        if (field3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("pendingIntentField");
                                            field3 = null;
                                        }
                                        Object obj4 = field3.get(obj3);
                                        Field field4 = C460970Hvg.LJ;
                                        if (field4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mTargetField");
                                            field4 = null;
                                        }
                                        if (obj4 != null) {
                                            Object obj5 = field4.get(((PendingIntent) obj4).getIntentSender());
                                            Object[] objArr2 = b.get(obj5);
                                            if (objArr2 == null) {
                                                C463080Hz5.LJ("WidgetEventServiceImpl", Intrinsics.stringPlus("[modifyIntentIfNecessaryForWidgetClickMonitor]:can't find Intent for ", obj5));
                                            } else if (LJJI().LIZJ() == 1) {
                                                C463080Hz5.LIZ("WidgetEventServiceImpl", "[modifyIntentIfNecessaryForWidgetClickMonitor]:add widget params to intent and rebuild it");
                                                Object[] objArr3 = (Object[]) objArr2[c2];
                                                if (objArr3.length != 0) {
                                                    int length = objArr3.length;
                                                    int i = 0;
                                                    while (i < length) {
                                                        Object obj6 = objArr3[i];
                                                        i++;
                                                        if (obj6 instanceof Intent) {
                                                            ((Intent) obj6).putExtra("engagement_widget_payload", GsonUtils.LIZIZ(new C462770Hya(iArr)));
                                                            objArr2[5] = Integer.valueOf(((Integer) objArr2[5]).intValue() + 1);
                                                        }
                                                    }
                                                    if (C447580Ha5.f == null) {
                                                        synchronized (C447580Ha5.class) {
                                                            if (C447580Ha5.f == null) {
                                                                C447580Ha5.f = new C447580Ha5();
                                                            }
                                                        }
                                                    }
                                                    Object objLJFF = C447580Ha5.f.LJFF(objArr2);
                                                    if (objLJFF != null) {
                                                        Lazy lazy = c;
                                                        if (((Constructor) lazy.getValue()) != null) {
                                                            Object objNewInstance = ((Constructor) lazy.getValue()).newInstance(objLJFF);
                                                            Field field5 = C460970Hvg.LJFF;
                                                            if (field5 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("pendingIntentField");
                                                                field5 = null;
                                                            }
                                                            field5.set(obj3, objNewInstance);
                                                        }
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else if (LJJI().LIZJ() == 2) {
                                                int length2 = iArr.length;
                                                int i2 = 0;
                                                while (i2 < length2) {
                                                    int i3 = iArr[i2];
                                                    i2++;
                                                    C463080Hz5.LIZ("WidgetEventServiceImpl", "[modifyIntentIfNecessaryForWidgetClickMonitor]:add " + i3 + '-' + obj5 + " to widgetId2IntentMap");
                                                }
                                            }
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type android.app.PendingIntent");
                                        }
                                    }
                                    c2 = 6;
                                }
                                return null;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                        }
                        return null;
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.se.im.WidgetEventServiceImpl", "modifyIntentIfNecessaryForWidgetClickMonitor", "java/lang/Throwable", ProfileManager.VERSION);
                    C463080Hz5.LIZJ("WidgetEventServiceImpl", "[modifyIntentIfNecessaryForWidgetClickMonitor]:error ", th);
                    return null;
                }
            }
            if (TextUtils.equals(method.getName(), "getIntentSenderWithFeature")) {
                a.getClass();
                if (LJJI().LIZJ() != 0) {
                    try {
                        Object[] objArr4 = (Object[]) objArr[6];
                        if (objArr4.length != 0) {
                            if (((Intent) objArr4[0]) != null) {
                                Object result = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, Arrays.copyOf(objArr, objArr.length));
                                Intrinsics.checkNotNullExpressionValue(result, "result");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[onPendingIntentCreate]:");
                                sb.append(result);
                                sb.append('-');
                                sb.append(objArr);
                                C463080Hz5.LIZ("WidgetEventServiceImpl", StringBuilderCache.release(sb));
                                b.put(result, objArr);
                                C447660HaD c447660HaD = new C447660HaD();
                                c447660HaD.LIZ = true;
                                c447660HaD.LIZIZ = result;
                                return c447660HaD;
                            }
                            return null;
                        }
                        return null;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.us.eng1.w.se.im.WidgetEventServiceImpl", "cacheIntentRelationForWidgetClickMonitor", "java/lang/Throwable", ProfileManager.VERSION);
                        C463080Hz5.LIZJ("WidgetEventServiceImpl", "error when parse intent ", th2);
                        return null;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC462800Hyd
    public void onWidgetUpdateEvent(int i, String widgetType, long j, boolean z) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2429851(i, widgetType, j, z, null), 2, null);
    }

    @Override // X.InterfaceC462800Hyd
    public void onWidgetUnInstallEvent(int i, String widgetType, String widgetSource, long j) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2429841(widgetType, j, widgetSource, i, null), 2, null);
    }

    public final void LJJII(int i, String widgetName, String widgetSource, long j, String str) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetEventServiceImpl$onWidgetInstall$1(widgetName, widgetSource, str, i, null), 2, null);
    }

    @Override // X.InterfaceC462800Hyd
    public void onWidgetAddDialogShowEvent(String widgetName, String popType, String dialogType, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2429831(jSONObject, widgetName, popType, str, dialogType, null), 2, null);
    }

    @Override // X.InterfaceC462800Hyd
    public void onWidgetAddDialogClickEvent(String widgetName, String popType, String dialogType, String clickPosition, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(jSONObject, widgetName, popType, str, dialogType, clickPosition, null), 2, null);
    }
}
