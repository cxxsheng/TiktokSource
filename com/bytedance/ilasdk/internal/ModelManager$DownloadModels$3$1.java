package com.bytedance.ilasdk.internal;

import com.bytedance.ilasdk.jni.ILASDKError;
import com.bytedance.ilasdk.jni.Model;
import com.bytedance.ilasdk.jni.ModelDownloadCallback;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ModelVector;
import com.ss.android.ugc.effectmanager.model.LocalModelInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ilasdk.internal.ModelManager$DownloadModels$3$1", f = "ModelManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ModelManager$DownloadModels$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ModelDownloadCallback $callback;
    public final /* synthetic */ Map<String, Pair<String, ModelType>> $infos;
    public final /* synthetic */ boolean $isCache;
    public final /* synthetic */ Map<String, LocalModelInfo> $localModelInfos;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ModelManager$DownloadModels$3$1(Map<String, Pair<String, ModelType>> map, ModelDownloadCallback modelDownloadCallback, boolean z, Map<String, ? extends LocalModelInfo> map2, Continuation<? super ModelManager$DownloadModels$3$1> continuation) {
        super(2, continuation);
        this.$infos = map;
        this.$callback = modelDownloadCallback;
        this.$isCache = z;
        this.$localModelInfos = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelManager$DownloadModels$3$1(this.$infos, this.$callback, this.$isCache, this.$localModelInfos, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ModelVector modelVector = new ModelVector();
            Set<Map.Entry<String, Pair<String, ModelType>>> setEntrySet = this.$infos.entrySet();
            Map<String, LocalModelInfo> map = this.$localModelInfos;
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                LocalModelInfo localModelInfo = map.get(entry.getKey());
                if (localModelInfo != null) {
                    String str = (String) entry.getKey();
                    ModelType modelType = (ModelType) ((Pair) entry.getValue()).getSecond();
                    String path = localModelInfo.getUri().getPath();
                    String md5 = localModelInfo.getMD5();
                    if (path != null && path.length() != 0) {
                        Intrinsics.checkNotNullExpressionValue(md5, "md5");
                        if (md5.length() > 0) {
                            Model model = new Model();
                            model.setModel_name_(str);
                            model.setModel_type_(modelType);
                            model.setModel_file_path_(path);
                            model.setMd5_(md5);
                            modelVector.add(model);
                        }
                    }
                }
            }
            if (modelVector.size() < this.$infos.size()) {
                ModelDownloadCallback modelDownloadCallback = this.$callback;
                if (modelDownloadCallback != null) {
                    modelDownloadCallback.Callback(ILASDKError.kILAModelDownloadFailure.swigValue(), modelVector, this.$isCache);
                }
            } else {
                ModelDownloadCallback modelDownloadCallback2 = this.$callback;
                if (modelDownloadCallback2 != null) {
                    modelDownloadCallback2.Callback(ILASDKError.kILASucc.swigValue(), modelVector, this.$isCache);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
