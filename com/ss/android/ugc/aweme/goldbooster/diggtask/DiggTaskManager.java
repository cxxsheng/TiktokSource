package com.ss.android.ugc.aweme.goldbooster.diggtask;

import X.C1139710feg;
import X.C964100b5R;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.JsonObject;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.api.DiggTaskApi;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DiggTaskManager {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static Disposable LIZ(Aweme aweme, String token, Context context, Function1 callback) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("token", token);
        jsonObject.addProperty("author_id", aweme.getAuthorUid());
        jsonObject.addProperty("item_id", aweme.getAid());
        DiggTaskApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(DiggTaskApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Single<C1139710feg<C964100b5R>> singleObserveOn = ((DiggTaskApi) objCreate).requestDiggTaskDone(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final ALambdaS601S0200000_25 aLambdaS601S0200000_25 = new ALambdaS601S0200000_25(context, (Context) callback, (Function1<? super RemoteViews, Unit>) 7);
        return singleObserveOn.subscribe(new BiConsumer(aLambdaS601S0200000_25) { // from class: X.0ffC
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS601S0200000_25, "function");
                this.a = aLambdaS601S0200000_25;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        });
    }
}
