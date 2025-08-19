package com.bytedance.ilasdk.internal;

import X.C1775490wC8;
import X.C1776020wCz;
import X.C1776040wD1;
import X.C1776050wD2;
import X.InterfaceC1776030wD0;
import X.InterfaceC1776060wD3;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.ABSettingManager;
import com.bytedance.ilasdk.jni.ILASDKError;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.Model;
import com.bytedance.ilasdk.jni.ModelDelegate;
import com.bytedance.ilasdk.jni.ModelDownloadCallback;
import com.bytedance.ilasdk.jni.ModelNameInfoVector;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ModelVector;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.model.LocalModelInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS592S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class ModelManager extends ModelDelegate implements InterfaceC1776030wD0, InterfaceC1776060wD3 {
    public static final /* synthetic */ int LJI = 0;
    public final InterfaceC1776030wD0 LIZ = null;
    public final C1776040wD1 LIZIZ;
    public Map<String, ? extends LocalModelInfo> LIZJ;
    public final List<C1776020wCz> LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    @Override // com.bytedance.ilasdk.jni.ModelDelegate
    public final ModelVector ModelInfos() {
        ModelVector modelVectorLIZJ;
        InterfaceC1776030wD0 interfaceC1776030wD0 = this.LIZ;
        if (interfaceC1776030wD0 == null || (modelVectorLIZJ = interfaceC1776030wD0.LIZJ()) == null) {
            return LIZJ();
        }
        return modelVectorLIZJ;
    }

    @Override // X.InterfaceC1776060wD3
    public final void LIZ() {
        ILASDKImpl.LIZIZ.getClass();
        C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
        if (c1775490wC8 != null) {
            c1775490wC8.print(LogSeverity.kLogError.swigValue(), "ILA-ModelManager", "onModelDownloadFail");
        }
        C1776040wD1 c1776040wD1 = this.LIZIZ;
        if (c1776040wD1 != null) {
            c1776040wD1.LIZ();
        }
    }

    @Override // X.InterfaceC1776030wD0
    public final int LIZIZ() {
        Map<String, ? extends LocalModelInfo> mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZJ);
        Iterator<Map.Entry<String, ? extends LocalModelInfo>> it = mutableMap.entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            String path = it.next().getValue().getUri().getPath();
            if (path == null) {
                path = "";
            }
            if (!new File(path).exists()) {
                it.remove();
                z = false;
            }
        }
        this.LIZJ = mutableMap;
        if (this.LJ) {
            return ILASDKError.kILAModelDownloading.swigValue();
        }
        if (!z) {
            return ILASDKError.kILAModelInvalidate.swigValue();
        }
        if (mutableMap.isEmpty()) {
            return ILASDKError.kILAModelDownloadFailure.swigValue();
        }
        return ILASDKError.kILASucc.swigValue();
    }

    @Override // X.InterfaceC1776030wD0
    public final ModelVector LIZJ() {
        String md5;
        Uri uri;
        Map<String, ? extends LocalModelInfo> map = this.LIZJ;
        Intrinsics.checkNotNullParameter(map, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends LocalModelInfo> entry : map.entrySet()) {
            Model model = new Model();
            model.setModel_name_(entry.getKey());
            LocalModelInfo localModelInfo = map.get(model.getModel_name_());
            String path = null;
            if (localModelInfo != null && (uri = localModelInfo.getUri()) != null) {
                path = uri.getPath();
            }
            String str = "";
            if (path == null) {
                path = "";
            }
            model.setModel_file_path_(path);
            LocalModelInfo localModelInfo2 = map.get(model.getModel_name_());
            if (localModelInfo2 != null && (md5 = localModelInfo2.getMD5()) != null) {
                str = md5;
            }
            model.setMd5_(str);
            arrayList.add(model);
            entry.getValue().getName();
        }
        return new ModelVector(arrayList);
    }

    @Override // X.InterfaceC1776060wD3
    public final void LJFF() {
        ILASDKImpl.LIZIZ.getClass();
        C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
        if (c1775490wC8 != null) {
            c1775490wC8.print(LogSeverity.kLogInfo.swigValue(), "ILA-ModelManager", "onModelDownloadComplete");
        }
        try {
            C1776050wD2.LIZ.getClass();
            if (ABSettingManager.instance().BeginScanOptimize()) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILASDKImpl$newBeginScan$1(null), 2, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.ModelManager", "onModelDownloadComplete", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1776040wD1 c1776040wD1 = this.LIZIZ;
        if (c1776040wD1 != null) {
            c1776040wD1.LJFF();
        }
    }

    @Override // com.bytedance.ilasdk.jni.ModelDelegate
    public final int VerifyIntegrity() {
        int iSwigValue;
        Integer numValueOf;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.LJ) {
            iSwigValue = ILASDKError.kILAModelDownloading.swigValue();
        } else if (!this.LJFF) {
            InterfaceC1776030wD0 interfaceC1776030wD0 = this.LIZ;
            if (interfaceC1776030wD0 != null && (numValueOf = Integer.valueOf(interfaceC1776030wD0.LIZIZ())) != null) {
                iSwigValue = numValueOf.intValue();
            } else {
                iSwigValue = LIZIZ();
            }
            if (iSwigValue == ILASDKError.kILASucc.swigValue()) {
                this.LJFF = true;
            }
        } else {
            iSwigValue = ILASDKError.kILASucc.swigValue();
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        ILASDKImpl.LIZIZ.getClass();
        C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
        if (c1775490wC8 != null) {
            int iSwigValue2 = LogSeverity.kLogInfo.swigValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VerifyIntegrity 耗时：");
            sb.append(jElapsedRealtime2);
            sb.append(" ms");
            c1775490wC8.print(iSwigValue2, "ILA-ModelManager", StringBuilderCache.release(sb));
        }
        return iSwigValue;
    }

    public ModelManager(C1776040wD1 c1776040wD1) {
        this.LIZIZ = c1776040wD1;
        ModelFetcher.LIZ = new ALambdaS919S0100000_35(this, 111);
        this.LIZJ = MapsKt__MapsKt.emptyMap();
        this.LIZLLL = new ArrayList();
    }

    @Override // com.bytedance.ilasdk.jni.ModelDelegate
    public final void PreloadModels(String str, ModelNameInfoVector modelNameInfoVector) {
        if (str == null) {
            str = "";
        }
        Intrinsics.checkNotNull(modelNameInfoVector);
        LIZLLL(str, modelNameInfoVector, null, null);
    }

    @Override // com.bytedance.ilasdk.jni.ModelDelegate
    public final StringVector JudgeUpdateAlgorithm(ModelVector old_models, ModelVector new_models) {
        StringVector stringVectorLJ;
        Intrinsics.checkNotNullParameter(old_models, "old_models");
        Intrinsics.checkNotNullParameter(new_models, "new_models");
        InterfaceC1776030wD0 interfaceC1776030wD0 = this.LIZ;
        if (interfaceC1776030wD0 == null || (stringVectorLJ = interfaceC1776030wD0.LJ(old_models, new_models)) == null) {
            return LJ(old_models, new_models);
        }
        return stringVectorLJ;
    }

    public final synchronized void LJI(boolean z, Exception exc) {
        if (!((ArrayList) this.LIZLLL).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                C1776020wCz c1776020wCz = (C1776020wCz) it.next();
                if (z) {
                    Function0<Unit> function0 = c1776020wCz.LIZ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    Function1<Exception, Unit> function1 = c1776020wCz.LIZIZ;
                    if (function1 != null) {
                        function1.invoke(exc);
                    }
                }
                it.remove();
            }
        }
    }

    @Override // com.bytedance.ilasdk.jni.ModelDelegate
    public final void DownloadModels(ModelVector modelVector, ModelDownloadCallback modelDownloadCallback) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (modelVector != null) {
            Iterator<Model> it = modelVector.iterator();
            while (it.hasNext()) {
                Model next = it.next();
                String model_name_ = next.getModel_name_();
                Intrinsics.checkNotNullExpressionValue(model_name_, "it.model_name_");
                linkedHashMap.put(model_name_, TuplesKt.to(next.getModel_name_(), next.getModel_type_()));
            }
        }
        Object[] array = linkedHashMap.keySet().toArray(new String[0]);
        if (array != null) {
            String[] modelNames = (String[]) array;
            ALambdaS592S0200000_16 aLambdaS592S0200000_16 = new ALambdaS592S0200000_16((Map) linkedHashMap, (Map<String, Pair<String, ModelType>>) modelDownloadCallback, (ModelDownloadCallback) 0);
            ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(modelDownloadCallback, 29);
            Intrinsics.checkNotNullParameter(modelNames, "modelNames");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ModelFetcher$fetchModelsV2$1(modelNames, SystemClock.elapsedRealtime(), aLambdaS592S0200000_16, aLambdaS900S0100000_16, null), 2, null);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // X.InterfaceC1776030wD0
    public final StringVector LJ(ModelVector oldModels, ModelVector newModels) {
        Intrinsics.checkNotNullParameter(oldModels, "oldModels");
        Intrinsics.checkNotNullParameter(newModels, "newModels");
        StringVector stringVector = new StringVector();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Model> it = newModels.iterator();
        while (it.hasNext()) {
            Model next = it.next();
            String model_name_ = next.getModel_name_();
            Intrinsics.checkNotNullExpressionValue(model_name_, "it.model_name_");
            String md5_ = next.getMd5_();
            Intrinsics.checkNotNullExpressionValue(md5_, "it.md5_");
            linkedHashMap.put(model_name_, md5_);
        }
        Iterator<Model> it2 = oldModels.iterator();
        while (it2.hasNext()) {
            Model next2 = it2.next();
            if (linkedHashMap.containsKey(next2.getModel_name_()) && !Intrinsics.areEqual(linkedHashMap.get(next2.getModel_name_()), next2.getMd5_())) {
                stringVector.add(next2.getModel_name_());
            }
        }
        ILASDKImpl.LIZIZ.getClass();
        C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
        if (c1775490wC8 != null) {
            c1775490wC8.Log(LogSeverity.kLogDebug.swigValue(), "judgeUpdateAlgorithm", stringVector.toString());
        }
        return stringVector;
    }

    @Override // X.InterfaceC1776030wD0
    public final void LIZLLL(String modelPath, ModelNameInfoVector model_names, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(modelPath, "modelPath");
        Intrinsics.checkNotNullParameter(model_names, "model_names");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ModelManager$downloadModels$1(this, model_names, modelPath, function02, function0, null), 2, null);
    }
}
