package com.bytedance.user.engagement.widget.service.impl;

import X.C462840Hyh;
import X.C462940Hyr;
import X.C463080Hz5;
import X.C463180HzF;
import X.InterfaceC462930Hyq;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onComponentLaunch$2$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class WidgetEventServiceImpl$onComponentLaunch$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetEventServiceImpl$onComponentLaunch$2$1(Intent intent, Continuation<? super WidgetEventServiceImpl$onComponentLaunch$2$1> continuation) {
        super(2, continuation);
        this.$it = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WidgetEventServiceImpl$onComponentLaunch$2$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bundle extras;
        String strStringPlus;
        String strLIZIZ;
        Bundle extras2;
        int[] intArray;
        Bundle extras3;
        int[] intArray2;
        String strFlattenToString;
        String strFlattenToString2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C463080Hz5.LIZ("WidgetEventServiceImpl", Intrinsics.stringPlus("[onComponentLaunch]action:", this.$it.getAction()));
            InterfaceC462930Hyq.LIZ.getClass();
            String str = "default";
            String strFlattenToString3 = null;
            if (ArraysKt___ArraysKt.contains(C462940Hyr.LIZIZ, this.$it.getAction())) {
                WidgetEventServiceImpl.a.getClass();
                int i = 0;
                if (WidgetEventServiceImpl.LJJI().LIZ().contains("ug_widget") && (extras3 = this.$it.getExtras()) != null && (intArray2 = extras3.getIntArray("appWidgetIds")) != null) {
                    Intent intent = this.$it;
                    int length = intArray2.length;
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = intArray2[i2];
                        i2++;
                        C462840Hyh c462840Hyh = C462840Hyh.LIZ;
                        if (c462840Hyh.LIZJ(i3) == null) {
                            if (c462840Hyh.LIZ()) {
                                WidgetEventServiceImpl widgetEventServiceImpl = WidgetEventServiceImpl.a;
                                ComponentName component = intent.getComponent();
                                if (component == null) {
                                    strFlattenToString = null;
                                } else {
                                    strFlattenToString = component.flattenToString();
                                }
                                widgetEventServiceImpl.LJJII(i3, String.valueOf(strFlattenToString), "auto_add", System.currentTimeMillis(), "default");
                            } else {
                                WidgetEventServiceImpl widgetEventServiceImpl2 = WidgetEventServiceImpl.a;
                                ComponentName component2 = intent.getComponent();
                                if (component2 == null) {
                                    strFlattenToString2 = null;
                                } else {
                                    strFlattenToString2 = component2.flattenToString();
                                }
                                widgetEventServiceImpl2.LJJII(i3, String.valueOf(strFlattenToString2), "stock", System.currentTimeMillis(), "default");
                            }
                        }
                    }
                }
                WidgetEventServiceImpl.a.getClass();
                if (WidgetEventServiceImpl.LJJI().LIZ().contains("ug_widget_refresh") && (extras2 = this.$it.getExtras()) != null && (intArray = extras2.getIntArray("appWidgetIds")) != null) {
                    Intent intent2 = this.$it;
                    int length2 = intArray.length;
                    while (i < length2) {
                        int i4 = intArray[i];
                        i++;
                        C462840Hyh c462840Hyh2 = C462840Hyh.LIZ;
                        if (c462840Hyh2.LIZJ(i4) == null) {
                            ComponentName component3 = intent2.getComponent();
                            Intrinsics.checkNotNull(component3);
                            String strFlattenToString4 = component3.flattenToString();
                            Intrinsics.checkNotNullExpressionValue(strFlattenToString4, "it.component!!.flattenToString()");
                            c462840Hyh2.LIZIZ(i4, strFlattenToString4, "default");
                        }
                        WidgetEventServiceImpl.a.getClass();
                        Intrinsics.checkNotNullParameter(intent2, "intent");
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetEventServiceImpl$onWidgetUpdate$1(i4, null), 2, null);
                    }
                }
            } else if (TextUtils.equals(this.$it.getAction(), "android.appwidget.action.APPWIDGET_DELETED")) {
                WidgetEventServiceImpl widgetEventServiceImpl3 = WidgetEventServiceImpl.a;
                widgetEventServiceImpl3.getClass();
                if (WidgetEventServiceImpl.LJJI().LIZ().contains("ug_widget") && (extras = this.$it.getExtras()) != null) {
                    int i5 = extras.getInt("appWidgetId");
                    Intent intent3 = this.$it;
                    C463180HzF c463180HzFLIZJ = C462840Hyh.LIZ.LIZJ(i5);
                    if (c463180HzFLIZJ == null || (strStringPlus = c463180HzFLIZJ.LIZ()) == null) {
                        ComponentName component4 = intent3.getComponent();
                        if (component4 != null) {
                            strFlattenToString3 = component4.flattenToString();
                        }
                        strStringPlus = Intrinsics.stringPlus("unknown-", strFlattenToString3);
                    }
                    if (c463180HzFLIZJ != null && (strLIZIZ = c463180HzFLIZJ.LIZIZ()) != null) {
                        str = strLIZIZ;
                    }
                    widgetEventServiceImpl3.onWidgetUnInstallEvent(i5, strStringPlus, str, System.currentTimeMillis());
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
