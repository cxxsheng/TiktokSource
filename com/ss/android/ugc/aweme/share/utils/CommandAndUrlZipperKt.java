package com.ss.android.ugc.aweme.share.utils;

import X.AbstractC20673315oG;
import X.C20680015pL;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommandAndUrlZipperKt {
    public static final <T> void LIZIZ(Observable<T> observable, Function1<? super T, Unit> onSuccess, Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Observable<T> observableObserveOn = observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        SubscribersKt.LIZ(observableObserveOn, new ALambdaS886S0100000_2(onEnd, (Function0<Unit>) 347), new ALambdaS873S0100000_42((Function0) onEnd, 573), new ALambdaS890S0100000_6(onSuccess, (Function1<? super RoomCreateInfo, Unit>) 708));
    }

    public static final Observable<Command> LIZ(Context context, SharePackage sharePackage, String shareScene) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(shareScene, "shareScene");
        C20680015pL c20680015pL = new C20680015pL(context);
        AbstractC20673315oG abstractC20673315oGSelectContent = sharePackage.selectContent(new QQChannel());
        String strLIZJ = abstractC20673315oGSelectContent.LIZJ("uri");
        if (strLIZJ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String string = Uri.parse(strLIZJ).buildUpon().appendQueryParameter("aweme_type", String.valueOf(abstractC20673315oGSelectContent.LIZ(1, "aweme_type"))).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "run(...)");
        Integer numValueOf = Integer.valueOf(abstractC20673315oGSelectContent.LIZ(0, "scheme_type"));
        if (numValueOf.intValue() == 0) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        String strLIZJ2 = abstractC20673315oGSelectContent.LIZJ("object_id");
        if (strLIZJ2.length() == 0) {
            return null;
        }
        return c20680015pL.LIZ(string, iIntValue, strLIZJ2, shareScene).LJIILLIIL();
    }
}
