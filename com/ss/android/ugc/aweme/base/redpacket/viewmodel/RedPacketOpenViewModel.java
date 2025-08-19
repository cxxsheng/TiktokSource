package com.ss.android.ugc.aweme.base.redpacket.viewmodel;

import X.C940110aSk;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.ViewModel;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.redpacket.api.IRedPacketRequestApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS67S0100100_44;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes40.dex */
public final class RedPacketOpenViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(224));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(124));
    public volatile boolean c;

    public final void Yk1(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (this.c) {
            ALog.i("RedPacketOpenViewModel", "is requesting, return");
            return;
        }
        this.c = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IRedPacketRequestApi iRedPacketRequestApi = C940110aSk.LIZ;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("token", token);
        IRedPacketRequestApi iRedPacketRequestApi2 = C940110aSk.LIZ;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString());
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        iRedPacketRequestApi2.getRedPacketOpenApi(requestBodyCreate).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS67S0100100_44(this, jCurrentTimeMillis, 4), 30), new AConsumerS116S0100000_29((Function1) new ALambdaS67S0100100_44(this, jCurrentTimeMillis, 5), 30));
    }
}
