package com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward;

import X.C1104370ejg;
import X.C1104580ek1;
import X.C1104600ek3;
import X.C2338508zE;
import Y.AConsumerS89S0100000_1;
import Y.AFunctionS458S0100000_25;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.ALambdaS25S0410000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public final class TaskSubmitter {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public C1104370ejg LIZ;
    public ITask LIZIZ;
    public Function1<? super C1104600ek3, Unit> LIZJ;
    public Function1<? super Integer, Unit> LIZLLL;
    public String LJ;
    public boolean LJFF;
    public final ITaskSubmitterApi LJI = (ITaskSubmitterApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://activity-ag.awemeughun.com").create(ITaskSubmitterApi.class);
    public ITaskSubmitterApi LJII;

    public interface ITaskSubmitterApi {
        @FormUrlEncoded
        @POST
        Observable<C1104580ek1> post(@Url String str, @FieldMap Map<String, Object> map);

        @FormUrlEncoded
        @POST
        Observable<C2338508zE> postCoinTask(@Url String str, @FieldMap Map<String, Object> map);
    }

    public final void LIZ(C1104370ejg data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        String strLIZ = data.LIZ();
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (strLIZ == null) {
            strLIZ = "https://activity-ag.awemeughun.com";
        }
        this.LJII = (ITaskSubmitterApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(strLIZ).create(ITaskSubmitterApi.class);
    }

    public final void LIZLLL(Function1<? super C1104600ek3, Unit> function1, Function2<? super Integer, ? super String, Unit> function2, Map<Object, ? extends Object> paramsMap, boolean z) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS25S0410000_25 aLambdaS25S0410000_25 = new ALambdaS25S0410000_25(this, (TaskSubmitter) z, (boolean) paramsMap, (Map<Object, ? extends Object>) function1, (Function1<? super C1104600ek3, Unit>) function2, (Function2<? super Integer, ? super String, Unit>) 1);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS25S0410000_25);
    }

    public static void LIZJ(Map map, final Function1 function1, final Function2 function2, final Function0 function0, final Function0 function02) {
        ALog.d("TaskSubmitter", "submitInnerWithLuckDog: start");
        Object obj = map.get("token");
        Object obj2 = map.get("unique_id");
        if ((obj instanceof String) && (obj2 instanceof String)) {
            LuckyDogSDK.doActionWithToken((String) obj, (String) obj2, "", null, new IDoActionRequestCallback() { // from class: com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter$submitInnerWithLuckDog$1
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
                public final void onSuccess(JSONObject jSONObject) {
                    ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                    ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(jSONObject, (JSONObject) function1, (Function1<? super C1104600ek3, Unit>) 50);
                    threadPoolUtils.getClass();
                    ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
                public final void onFailed(final int i, final String str) {
                    ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                    final Function0<Unit> function03 = function02;
                    final Function0<Unit> function04 = function0;
                    final Function2<Integer, String, Unit> function22 = function2;
                    Function0<Unit> function05 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter$submitInnerWithLuckDog$1$onFailed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("submitInnerWithLuckDog: on task fail:");
                            sb.append(i);
                            sb.append(" message:");
                            sb.append(str);
                            ALog.d("TaskSubmitter", StringBuilderCache.release(sb));
                            int i2 = i;
                            if (i2 != -1) {
                                if (i2 != 1300002) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("submitInnerWithLuckDog:post task fail code:");
                                    sb2.append(i);
                                    sb2.append(" message:");
                                    sb2.append(str);
                                    ALog.e("TaskSubmitter", StringBuilderCache.release(sb2));
                                    function22.invoke(Integer.valueOf(i), str);
                                } else {
                                    function04.invoke();
                                }
                            } else {
                                ALog.e("TaskSubmitter", "submitInnerWithLuckDog: not impl retry");
                                function03.invoke();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    threadPoolUtils.getClass();
                    ThreadPoolUtils.LIZJ(function05);
                }
            });
        } else {
            ALog.d("TaskSubmitter", "submitInnerWithLuckDog: params error");
            function2.invoke(null, null);
        }
    }

    public static void LIZIZ(Map map, final Function1 function1, final Function2 function2, final Function0 function0, String str, ITaskSubmitterApi iTaskSubmitterApi) {
        ALog.d("TaskSubmitter", "submitInner: start");
        Consumer<? super C1104580ek1> consumer = new Consumer() { // from class: X.0ejz
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                ALambdaS144S0400000_25 aLambdaS144S0400000_25 = new ALambdaS144S0400000_25((C1104580ek1) obj, (C1104580ek1) function1, (Function1<? super C1104600ek3, Unit>) function0, (Function0<Unit>) function2, (Function2<? super Integer, ? super String, Unit>) 3);
                threadPoolUtils.getClass();
                ThreadPoolUtils.LIZJ(aLambdaS144S0400000_25);
            }
        };
        Consumer<? super Throwable> aConsumerS89S0100000_1 = new AConsumerS89S0100000_1(function2, (Observer<Boolean>) 26);
        if (Intrinsics.areEqual(str, "aweme/ughun/incentive/popup/task_lottery/")) {
            iTaskSubmitterApi.postCoinTask(str, map).map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(550), 15)).subscribe(consumer, aConsumerS89S0100000_1);
        } else {
            iTaskSubmitterApi.post(str, map).subscribe(consumer, aConsumerS89S0100000_1);
        }
    }
}
