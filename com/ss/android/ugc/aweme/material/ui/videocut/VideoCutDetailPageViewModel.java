package com.ss.android.ugc.aweme.material.ui.videocut;

import X.C1006140cBF;
import X.C1324910kTO;
import X.C1325050kTc;
import X.C1325190kTq;
import X.C19815712Ye;
import X.C366801Nv;
import X.C382701Ty;
import X.C423120Gbj;
import X.C897603Vz;
import Y.AConsumerS106S0100000_19;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S0310000_28;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes22.dex */
public final class VideoCutDetailPageViewModel extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public final CompositeDisposable a = new CompositeDisposable();
    public final MutableLiveData<C1325190kTq> b;
    public final MutableLiveData c;
    public final MutableLiveData<C19815712Ye> d;
    public final MutableLiveData e;
    public final MutableLiveData<C423120Gbj> f;
    public final MutableLiveData<C423120Gbj> g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (!this.a.isDisposed()) {
            this.a.dispose();
        }
    }

    public VideoCutDetailPageViewModel() {
        MutableLiveData<C1325190kTq> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        MutableLiveData<C19815712Ye> mutableLiveData2 = new MutableLiveData<>();
        this.d = mutableLiveData2;
        this.e = mutableLiveData2;
        MutableLiveData<C423120Gbj> mutableLiveData3 = new MutableLiveData<>();
        this.f = mutableLiveData3;
        this.g = mutableLiveData3;
    }

    public final void al1() {
        VideoCutDetailApi.LIZ.getClass();
        this.a.add(C1325050kTc.LIZ("douyin_dl_lv2_tr").subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS912S0100000_28(this, 199), 177), new AConsumerS106S0100000_19((Function1) new ALambdaS912S0100000_28(this, CameraPositionSearchWaitTime.DEFAULT), 177)));
    }

    public final void bl1(List<C897603Vz> requestTemplates) {
        Intrinsics.checkNotNullParameter(requestTemplates, "requestTemplates");
        C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
        String json = GsonProtectorUtils.toJson(new Gson(), requestTemplates);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.a.add(C1325050kTc.LIZIZ(c1325050kTc, json, C1324910kTO.LIZIZ(), C1006140cBF.LIZJ(), IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 521), 177), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 522), 177)));
    }

    public final void Yk1(MaterialStruct material, Function1<? super Boolean, Unit> function1) {
        Long longOrNull;
        Observable<C423120Gbj> observableCollectTemplate;
        Observable<C423120Gbj> observableSubscribeOn;
        Observable<C423120Gbj> observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(material, "material");
        boolean z = !material.LJIILJJIL();
        String strLJFF = material.LJFF();
        if (strLJFF != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF)) != null) {
            long jLongValue = longOrNull.longValue();
            IToolsTemplateService iToolsTemplateService = (IToolsTemplateService) ServiceManagerExt.getOrNull(IToolsTemplateService.class);
            if (iToolsTemplateService != null && (observableCollectTemplate = iToolsTemplateService.collectTemplate(jLongValue, 13, z ? 1 : 0)) != null && (observableSubscribeOn = observableCollectTemplate.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS29S0310000_28(this, (VideoCutDetailPageViewModel) function1, (Function1<? super Boolean, Unit>) material, (MaterialStruct) z, true), 177), new AConsumerS106S0100000_19((Function1) new ALambdaS29S0310000_28(this, (VideoCutDetailPageViewModel) function1, (Function1<? super Boolean, Unit>) material, (MaterialStruct) z, true), 177))) != null) {
                this.a.add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0kTe] */
    public final void Zk1(final String originToken, final Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(originToken, "originToken");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        VideoCutDetailApi.LIZ.getClass();
        VideoCutDetailApi videoCutDetailApi = C1325050kTc.LIZIZ;
        final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(originToken);
        final String str = "aweme";
        final boolean z = false;
        Observable<C366801Nv> observableObserveOn = videoCutDetailApi.getQueryToken(new Object(str, z, listListOf) { // from class: X.0kTe

            @SerializedName("belong")
            public final String LIZ;

            @SerializedName("persist")
            public final boolean LIZIZ;

            @SerializedName("targets")
            public final List<String> LIZJ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C1325070kTe) {
                    return CheckNpe.checkEqual(((C1325070kTe) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("TokenRequest:%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(str, "belong");
                Intrinsics.checkNotNullParameter(listListOf, "targets");
                this.LIZ = str;
                this.LIZIZ = z;
                this.LIZJ = listListOf;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.a.add(observableObserveOn.subscribe(new AConsumerS106S0100000_19((Function1) new Function1<C366801Nv, Unit>() { // from class: com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel$getQueryToken$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C366801Nv c366801Nv) {
                List<C382701Ty> listLIZIZ;
                Object objLIZIZ;
                C366801Nv c366801Nv2 = c366801Nv;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getQueryToken success ");
                sb.append(c366801Nv2);
                CrashlyticsWrapper.log("VideoCutDetailPageViewModel", StringBuilderCache.release(sb));
                if (c366801Nv2 != null && c366801Nv2.LIZ() == 0 && (listLIZIZ = c366801Nv2.LIZIZ()) != null) {
                    String str2 = originToken;
                    Iterator<T> it = listLIZIZ.iterator();
                    while (true) {
                        objLIZIZ = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        C382701Ty c382701Ty = (C382701Ty) next;
                        if (c382701Ty != null) {
                            objLIZIZ = c382701Ty.LIZIZ();
                        }
                        if (Intrinsics.areEqual(objLIZIZ, str2)) {
                            objLIZIZ = next;
                            break;
                        }
                    }
                    C382701Ty c382701Ty2 = (C382701Ty) objLIZIZ;
                    if (c382701Ty2 != null) {
                        onSuccess.invoke(c382701Ty2.LIZJ());
                    }
                }
                return Unit.INSTANCE;
            }
        }, 177), new AConsumerS106S0100000_19(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel$getQueryToken$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getQueryToken failed ");
                sb.append(th);
                CrashlyticsWrapper.log("VideoCutDetailPageViewModel", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 177)));
    }

    public final void cl1(boolean z, Integer num, String mvId, String str, String str2, int i, boolean z2) {
        String str3;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = "0";
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("status", str3);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("error_code", num);
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            eventMapBuilderNewBuilder.appendParam("log_id", str2);
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", mvId);
        eventMapBuilderNewBuilder.appendParam("type", 13);
        if (z2) {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("operation_type", str4);
        TrackerAttributionWrapper.LIZJ("mv_template_collection_error_state", "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel", "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel", "monitorCollect", "(ZLjava/lang/String;IZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0", eventMapBuilderNewBuilder.builder());
    }
}
