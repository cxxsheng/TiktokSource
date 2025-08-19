package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class NovelSdkBaseAwp extends AppWidgetProvider {
    public static boolean LIZ;
    public AsyncContext _async_context;
    public static final Companion Companion = new Companion();
    public static final WidgetUIModel LIZIZ = new WidgetUIModel(new Book(null, null, null, "未成年人模式暂不支持看小说", "暂不支持", "未成年人模式暂不支持看小说", "", "暂不支持"), new Gold(null, null, null, "暂不支持", ""), null);

    static {
        QmiHandler.setName2(new b(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "NovelSdkBaseAwp_<clinit>_handler");
        ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), new a(), false, 2, null);
        Companion.LIZ(ComplianceServiceProvider.teenModeService().isTeenModeON());
    }

    public static final class b extends TransmitHandler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            try {
                StackCarrier.replay(msg);
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 101) {
                    Companion companion = NovelSdkBaseAwp.Companion;
                }
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public static final class a implements TeenModeStatusListener {
        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onReceiveServerStatus(boolean z) {
            NovelSdkBaseAwp.Companion.getClass();
            Companion.LIZ(z);
        }

        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onTeenModeStatusChange(boolean z) {
            NovelSdkBaseAwp.Companion.getClass();
            Companion.LIZ(z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static final class Companion {

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] LIZ;

            static {
                int[] iArr = new int[AwpScene.values().length];
                try {
                    iArr[AwpScene.BookAndCoin.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.nov1.app3.NovelSdkBaseAwp$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[AwpScene.Book.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.nov1.app3.NovelSdkBaseAwp$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[AwpScene.Coin.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.nov1.app3.NovelSdkBaseAwp$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                LIZ = iArr;
            }
        }

        public static void LIZ(boolean z) {
            boolean z2 = NovelSdkBaseAwp.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTeenMode current=");
            sb.append(z2);
            sb.append(" new=");
            sb.append(z);
            ALog.d("NovelSdkBaseAwp", StringBuilderCache.release(sb));
            if (z2 != z) {
                NovelSdkBaseAwp.LIZ = z;
                int length = AwpScene.values().length;
                for (int i = 0; i < length; i++) {
                    Companion companion = NovelSdkBaseAwp.Companion;
                }
            }
        }

        public final void onRealFacadeImpl(Context context, Function1<? super AwpScene, ? extends Observable<WidgetUIModel>> action) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            for (AwpScene awpScene : AwpScene.values()) {
                Observable observableLIZLLL = MiscKt.LIZLLL(action.invoke(awpScene), context);
                Intrinsics.checkNotNullParameter(observableLIZLLL, "<this>");
                Intrinsics.checkNotNullParameter(awpScene, "awpScene");
                Observable observableDoOnNext = observableLIZLLL.doOnNext(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(awpScene, 24), 16));
                Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
                LIZIZ(context, awpScene, observableDoOnNext);
            }
        }

        public static void LIZIZ(Context context, AwpScene awpScene, Observable observable) {
            Observable map = observable.map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(216), 1));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            Gson gson = MiscKt.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(awpScene, "awpScene");
            Observable map2 = map.map(new AFunctionS458S0100000_25(new ALambdaS498S0200000_25(context, awpScene, 7), 0));
            Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
            int i = a.LIZ[awpScene.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        int i2 = c.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(map2.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(context, 27), 17), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(213), 17)), "subscribe(...)");
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                int i3 = e.LIZJ;
                Intrinsics.checkNotNullExpressionValue(map2.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(context, 29), 19), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(215), 19)), "subscribe(...)");
                return;
            }
            int i4 = d.LIZJ;
            Intrinsics.checkNotNullExpressionValue(map2.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(context, 28), 18), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(214), 18)), "subscribe(...)");
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            super.onReceive(context, intent);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
