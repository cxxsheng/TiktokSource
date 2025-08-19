package com.ss.android.ugc.aweme.poi.bridge.helper;

import X.C0KLH;
import X.C0KLI;
import X.C520490KMq;
import X.C520610KNc;
import X.C520620KNd;
import Y.AActionS576S0100000_12;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS82S1100000_9;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.video.FileHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes5.dex */
public final class PoiCommentDraftHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(365));

    public static void LIZJ(Context context, String str) {
        if (str != null && !C520610KNc.LIZIZ()) {
            Intrinsics.checkNotNullParameter(context, "context");
            String packageName = context.getPackageName();
            Intrinsics.checkNotNull(packageName);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) packageName, false, 2, (Object) null)) {
                try {
                    FileHelper.LJIJI(str);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi39", "delcadir", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static Disposable LIZ(List materialPathList, String desDir, C0KLH c0klh) {
        Intrinsics.checkNotNullParameter(materialPathList, "materialPathList");
        Intrinsics.checkNotNullParameter(desDir, "desDir");
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS82S1100000_9(materialPathList, desDir, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0klh, 676), 75), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(556), 75), new AActionS576S0100000_12(c0klh, 6));
        Intrinsics.checkNotNull(disposableSubscribe);
        return disposableSubscribe;
    }

    public static Object LJ(AVPublishInfo aVPublishInfo, int i, int i2) {
        List<C520490KMq> imageList = aVPublishInfo.getImageList();
        if (imageList.isEmpty()) {
            Object objCreateFailure = ResultKt.createFailure(new IllegalStateException("publish info image list is empty"));
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
        if (i >= 0 && i < imageList.size() && i2 >= 0 && i2 < imageList.size()) {
            imageList.add(i2, imageList.remove(i));
            Boolean bool = Boolean.TRUE;
            Result.m1866constructorimpl(bool);
            return bool;
        }
        Object objCreateFailure2 = ResultKt.createFailure(new IllegalArgumentException("position out of bounds"));
        Result.m1866constructorimpl(objCreateFailure2);
        return objCreateFailure2;
    }

    public static void LIZIZ(List materialPathList, String desDir, C0KLI c0kli) {
        Intrinsics.checkNotNullParameter(materialPathList, "materialPathList");
        Intrinsics.checkNotNullParameter(desDir, "desDir");
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd != null && c520620KNd.LIZIZ() == 1) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materialPathList, 10));
            Iterator it = materialPathList.iterator();
            while (it.hasNext()) {
                arrayList.add(((Pair) it.next()).getFirst());
            }
            LIZ(arrayList, desDir, c0kli);
            return;
        }
        Intrinsics.checkNotNull(Observable.create(new AOSubscribeS82S1100000_9(materialPathList, desDir, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0kli, 675), 75), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(555), 75), new AActionS576S0100000_12(c0kli, 7)));
    }

    public static void LIZLLL(AVPublishInfo publishInfo, String creationId, int i, int i2, Function2 function2) {
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZ.getValue(), null, null, new PoiCommentDraftHelper$updateImageIndex$1(publishInfo, i, i2, function2, creationId, null), 3, null);
    }
}
