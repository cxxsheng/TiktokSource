package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C0G80;
import X.C562830Lva;
import Y.AConsumerS97S0100000_9;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FavoritesInfoModel extends C0G80<C562830Lva> {
    public Disposable a;

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length != 2 || !(params[0] instanceof Long) || !(params[1] instanceof Integer)) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... params) {
        Long l;
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.mIsLoading || params.length != 2) {
            return false;
        }
        Object obj = params[0];
        if ((obj instanceof Long) && (l = (Long) obj) != null) {
            long jLongValue = l.longValue();
            Object obj2 = params[1];
            if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                int iIntValue = num.intValue();
                this.mIsLoading = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(jLongValue));
                Disposable disposable = this.a;
                if (disposable != null) {
                    disposable.dispose();
                }
                Lazy lazy = FavoritesFolderApi.LIZ;
                StringBuilder sb = new StringBuilder("[");
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    long jLongValue2 = ((Number) it.next()).longValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('\"');
                    sb2.append(jLongValue2);
                    sb2.append('\"');
                    arrayList2.add(StringBuilderCache.release(sb2));
                }
                sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2));
                sb.append(']');
                Observable<C562830Lva> observableObserveOn = FavoritesFolderApi.LIZIZ().getFavoritesDetail(sb.toString(), iIntValue, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                this.a = observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 174), 20), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 175), 20));
                return true;
            }
        }
        return false;
    }
}
