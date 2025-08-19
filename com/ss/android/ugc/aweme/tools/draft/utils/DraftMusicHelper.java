package com.ss.android.ugc.aweme.tools.draft.utils;

import X.C1901180zSr;
import X.C1AOH;
import X.C2317371Fga;
import X.C545340LKf;
import X.InterfaceC679930Qey;
import Y.AFunctionS451S0100000_18;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DraftMusicHelper {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Observable<C545340LKf> LIZ(Context context, AVMusic musicModel, InterfaceC679930Qey interfaceC679930Qey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        if (musicModel.getMid() == null) {
            Observable<C545340LKf> observableJust = Observable.just(new C545340LKf(null, null, null, null));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        String mid = musicModel.getMid();
        if (NetworkUtils.isNetworkAvailable(context)) {
            C1AOH c1aoh = C2317371Fga.LJII;
            Intrinsics.checkNotNull(mid);
            Observable<C545340LKf> map = c1aoh.queryMusicById(mid).subscribeOn(Schedulers.io()).map(new AFunctionS451S0100000_18(new ALambdaS241S0300000_18(context, musicModel, interfaceC679930Qey, 58), 9));
            Intrinsics.checkNotNull(map);
            return map;
        }
        Single singleCreate = Single.create(new C1901180zSr(context, musicModel, interfaceC679930Qey));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        Observable<C545340LKf> observable = singleCreate.toObservable();
        Intrinsics.checkNotNull(observable);
        return observable;
    }
}
