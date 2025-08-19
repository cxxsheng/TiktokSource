package com.ss.android.ugc.aweme.ad.feed.detail;

import X.InterfaceC1658140t8r;
import Y.AConsumerS120S0100000_33;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.SeriesBasicInfo;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletApiHelper {
    public final ArrayList<Disposable> LIZ = new ArrayList<>();
    public final IRetrofit LIZIZ;
    public final PlayletAdApi LIZJ;

    public PlayletApiHelper() {
        IRetrofit iRetrofitBuild = RetrofitFactoryExtKt.createRetrofitBuilder("https://ad.zijieapi.com").build();
        this.LIZIZ = iRetrofitBuild;
        Object objCreate = iRetrofitBuild.create(PlayletAdApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZJ = (PlayletAdApi) objCreate;
    }

    public final void LIZ() {
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(this.LIZ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!((Disposable) obj).isDisposed()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        this.LIZ.clear();
    }

    public final void LIZIZ(Aweme aweme, Integer num, String str, Function1<? super PlayletResponse, Unit> onResult) {
        boolean z;
        String str2;
        int notBlockAdRit;
        List<SeriesContentStruct> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        JsonObject jsonObject = new JsonObject();
        String str3 = null;
        try {
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null) {
                list = seriesStructV2.seriesContentTypes;
            } else {
                list = null;
            }
            jsonObject.add("series_content_types", GsonUtil.toJsonElement(list).getAsJsonArray());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.de.PlayletApiHelper", "getPlayletAd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        PlayletAdApi playletAdApi = this.LIZJ;
        String strValueOf = String.valueOf(aweme.getSeriesId());
        if (strValueOf.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || Intrinsics.areEqual(strValueOf, "null")) {
            SeriesBasicInfo seriesBasicInfo = aweme.seriesBasicInfo;
            if (seriesBasicInfo != null) {
                str2 = seriesBasicInfo.seriesId;
            } else {
                str2 = null;
            }
            strValueOf = String.valueOf(str2);
        }
        String strValueOf2 = String.valueOf(aweme.getAuthorUid());
        if (strValueOf2.length() == 0 || Intrinsics.areEqual(strValueOf2, "null")) {
            SeriesBasicInfo seriesBasicInfo2 = aweme.seriesBasicInfo;
            if (seriesBasicInfo2 != null) {
                str3 = seriesBasicInfo2.seriesAuthorId;
            }
            strValueOf2 = String.valueOf(str3);
        }
        String aid = aweme.getAid();
        int i = PlayletRitSettings.LIZ;
        if (num != null && num.intValue() == 1) {
            notBlockAdRit = ((PlayletRit) PlayletRitSettings.LIZLLL.getValue()).getBlockAdRit();
        } else {
            notBlockAdRit = ((PlayletRit) PlayletRitSettings.LIZLLL.getValue()).getNotBlockAdRit();
        }
        this.LIZ.add(playletAdApi.getPlayletAdInner(strValueOf, strValueOf2, aid, Integer.valueOf(notBlockAdRit), str, "playlet_aweme", string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(onResult, (Function1<? super InterfaceC1658140t8r, Unit>) 130), 18), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(onResult, (Function1<? super InterfaceC1658140t8r, Unit>) 131), 18)));
    }
}
