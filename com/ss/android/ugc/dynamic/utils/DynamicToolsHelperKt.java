package com.ss.android.ugc.dynamic.utils;

import X.C0RZS;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C739390Ssg;
import X.C765500Tth;
import X.InterfaceC679930Qey;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class DynamicToolsHelperKt {
    public static final void LIZJ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        CreativeMonitorExperiment.LJII("ic_shoot_launch", new ALambdaS896S0100000_12(intent, 1116));
    }

    public static final void LIZLLL(int i, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activity_id", str);
            jSONObject.put("error", str2);
            TerminalMonitor.monitorStatusRate("aweme_commercial_shooter_activity_info", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.dy.ut.dyn22", "moacire", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LJ(int i, String activityId, String str) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activity_id", activityId);
            jSONObject.put("error", str);
            TerminalMonitor.monitorStatusRate("aweme_commercial_shooter_activity_info_v2", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.dy.ut.dyn22", "moacirev2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZ(String activityId, String schemaModeID, Function1 onSuccess, Function2 onFailed) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(schemaModeID, "schemaModeID");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        Lazy lazy = ActivityInfoApi.LIZ;
        Intrinsics.checkNotNull(strLIZIZ);
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(ActivityInfoApi.LIZ(activityId, strLIZIZ, schemaModeID).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS137S1100000_12(onSuccess, (Function1<? super ActivityInfoApi.ActivityInfo, Unit>) activityId, (String) 108), 113), new AConsumerS99S0100000_12((Function1) new ALambdaS137S1100000_12(onFailed, (Function2<? super Integer, ? super String, Unit>) activityId, (String) 109), 113)), "subscribe(...)");
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [T, io.reactivex.disposables.Disposable] */
    public static final void LIZIZ(boolean z, final DynamicRecordPermissionActivity activity, final Intent intent, Function1 successCallback, Function0 failCallback) {
        Observable observableDoOnError;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        if (!NetworkUtils.isNetworkAvailable(C765500Tth.LIZIZ())) {
            CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), C739390Ssg.LIZJ(R.string.__res_0x7f1126fc));
            failCallback.invoke();
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS16S0200000_2(booleanRef, objectRef, 1197);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1524, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        String stringExtra = intent.getStringExtra("dynamic_activity_id");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("schema_mode_id");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        final ArrayList arrayList = new ArrayList();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt$fetchData$4
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<Bundle>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0RZS c0rzsLJIILLIIL = C2268221DjV.LIZ().LJIILLIIL();
                Activity activity2 = activity;
                Intent intent2 = intent;
                final List<Bundle> list = arrayList;
                c0rzsLJIILLIIL.fetchData(activity2, intent2, new Function1<List<? extends Bundle>, Unit>() { // from class: com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt$fetchData$4.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Bundle> list2) {
                        List<? extends Bundle> list3 = list2;
                        if (list3 != null) {
                            list.addAll(list3);
                        }
                        emitter.onNext(list);
                        emitter.onComplete();
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        if (z) {
            String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
            Lazy lazy = ActivityInfoApi.LIZ;
            Intrinsics.checkNotNull(strLIZIZ);
            Application application = C2317371Fga.LIZ;
            observableDoOnError = ActivityInfoApi.LIZ(stringExtra, strLIZIZ, str).map(new AFunctionS445S0100000_12((Function1) new ALambdaS63S1000000_12(stringExtra, 185), 43)).doOnError(new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(stringExtra, 186), 113));
            Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        } else {
            String strLIZIZ2 = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
            ActivityInfoApi.Api api = (ActivityInfoApi.Api) ActivityInfoApi.LIZ.getValue();
            Intrinsics.checkNotNull(strLIZIZ2);
            observableDoOnError = api.queryActivityInfoV1(stringExtra, strLIZIZ2).map(new AFunctionS445S0100000_12((Function1) new ALambdaS63S1000000_12(stringExtra, 183), 43)).doOnError(new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(stringExtra, 184), 113));
            Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        }
        final DynamicToolsHelperKt$fetchData$1 dynamicToolsHelperKt$fetchData$1 = (DynamicToolsHelperKt$fetchData$1) new Function2<List<? extends Bundle>, List<? extends Bundle>, List<? extends Bundle>>() { // from class: com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt$fetchData$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends Bundle> invoke(List<? extends Bundle> list, List<? extends Bundle> list2) {
                List<? extends Bundle> bundles1 = list;
                List<? extends Bundle> bundles2 = list2;
                Intrinsics.checkNotNullParameter(bundles1, "bundles1");
                Intrinsics.checkNotNullParameter(bundles2, "bundles2");
                return CollectionsKt___CollectionsKt.plus((Collection) bundles1, (Iterable) bundles2);
            }
        };
        objectRef.element = Observable.zip(observableCreate, observableDoOnError, new BiFunction(dynamicToolsHelperKt$fetchData$1) { // from class: X.0Krl
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(dynamicToolsHelperKt$fetchData$1, "function");
                this.LIZ = dynamicToolsHelperKt$fetchData$1;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS227S0300000_4(booleanRef, (Ref.BooleanRef) interfaceC679930QeyLIZ, (InterfaceC679930Qey) successCallback, (Function1<? super List<Bundle>, Unit>) 37), 113), new AConsumerS99S0100000_12((Function1) new ALambdaS227S0300000_4(booleanRef, (Ref.BooleanRef) interfaceC679930QeyLIZ, (InterfaceC679930Qey) failCallback, (Function0<Unit>) 38), 113));
    }
}
