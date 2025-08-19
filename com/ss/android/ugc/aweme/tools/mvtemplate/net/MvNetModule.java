package com.ss.android.ugc.aweme.tools.mvtemplate.net;

import X.C1G59;
import X.C433190Gry;
import X.C708800RkR;
import X.InterfaceC708740RkL;
import Y.AActionS580S0100000_16;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.data.MVAlgorithmConfigsWithMultiImage;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaGoNextImpl$serverExecute$1;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS24S0600000_16;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class MvNetModule {
    public Disposable LIZJ;
    public long LIZLLL;
    public MvCreateVideoData LJFF;
    public String LJII;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(654));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(800));
    public List<String> LJ = CollectionsKt__CollectionsKt.emptyList();
    public final ArrayList<MvNetFileBean> LJI = new ArrayList<>();

    public final C708800RkR LIZIZ() {
        return (C708800RkR) this.LIZIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x008e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<io.reactivex.Observable<? extends com.ss.android.ugc.effectmanager.common.model.BaseNetResponse>> LIZJ(com.ss.android.vesdk.VEMVAlgorithmConfig r27) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.net.MvNetModule.LIZJ(com.ss.android.vesdk.VEMVAlgorithmConfig):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(String str, List apiList, MvMediaGoNextImpl$serverExecute$1 callback) {
        Intrinsics.checkNotNullParameter(apiList, "apiList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        this.LIZLLL = System.currentTimeMillis();
        this.LJII = str;
        if (((ArrayList) apiList).isEmpty()) {
            if (this.LJI.isEmpty()) {
                C1G59.LJII(C433190Gry.LIZIZ, "MvNetModule", "submitRequest: apiList.isEmpty() && cache is empty");
                callback.LIZIZ(this.LJI, (String) objectRef.element, -4, null);
                return;
            } else {
                C1G59.LJIILJJIL(C433190Gry.LIZIZ, "MvNetModule", "submitRequest: apiList.isEmpty() but cache is useful");
                callback.LIZ(this.LJI);
                return;
            }
        }
        this.LIZJ = Observable.zip(apiList, new AFunctionS449S0100000_16((Function1) new Function1<Object[], Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.net.MvNetModule$submitRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:114:0x0304  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x01dc  */
            /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v33, types: [T, com.google.gson.JsonObject] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Object[] r28) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 787
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.net.MvNetModule$submitRequest$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 13)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS24S0600000_16(intRef, (Ref.IntRef) callback, (InterfaceC708740RkL) this, (MvNetModule) objectRef, (Ref.ObjectRef<String>) intRef2, (Ref.IntRef) objectRef2, (Ref.ObjectRef<Throwable>) 2), 70), new AConsumerS103S0100000_16((Function1) new ALambdaS28S0500000_16((InterfaceC708740RkL) callback, (InterfaceC708740RkL) this, (MvNetModule) objectRef, (Ref.ObjectRef<String>) intRef2, (Ref.IntRef) objectRef2, (Ref.ObjectRef<Throwable>) 13), 70), new AActionS580S0100000_16(this, 0));
    }

    public final List LIZ(int i, String str, String str2, List list) {
        boolean z;
        JsonElement jsonElement;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String strLIZIZ = LIZIZ().LIZIZ(list);
        MvNetFileBean mvNetFileBeanLIZ = LIZIZ().LIZ(strLIZIZ, str);
        if (mvNetFileBeanLIZ != null) {
            this.LJI.add(mvNetFileBeanLIZ);
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new File((String) it.next()));
        }
        Observable<VideoResponse> observableSubscribeOn = null;
        try {
            jsonElement = GsonProtectorUtils.parse(new JsonParser(), str2);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.ne.mvn", "gapiibmulfil3", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            jsonElement = null;
        }
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("conf", new TypedString(String.valueOf(jsonElement)));
        multipartTypedOutput.addPart("input_img_type", new TypedString("multiple_files"));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            multipartTypedOutput.addPart("files[]", new TypedFile("image/*", (File) it2.next()));
        }
        if (i == MVAlgorithmConfigsWithMultiImage.MV_RESULT_OUT_TYPE.MV_RESULT_OUT_TYPE_IMAGE.ordinal()) {
            observableSubscribeOn = ((AfrApi) this.LIZ.getValue()).getImageInfoByMultipartTypedOutput(str, strLIZIZ, i, multipartTypedOutput).onErrorReturn(new AFunctionS449S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(486), 13)).subscribeOn(Schedulers.io());
        } else if (i == MVAlgorithmConfigsWithMultiImage.MV_RESULT_OUT_TYPE.MV_RESULT_OUT_TYPE_VIDEO.ordinal()) {
            observableSubscribeOn = ((AfrApi) this.LIZ.getValue()).getVideoInfoByMultipartTypedOutput(str, strLIZIZ, i, multipartTypedOutput).onErrorReturn(new AFunctionS449S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(487), 13)).subscribeOn(Schedulers.io());
        } else {
            C1G59.LJII(C433190Gry.LIZIZ, "MvNetModule", "algorithmType not match");
        }
        if (observableSubscribeOn != null) {
            arrayList.add(observableSubscribeOn);
        }
        return arrayList;
    }
}
