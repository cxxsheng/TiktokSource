package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C532600Knv;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchExtractAudio$2", f = "ChooseMusicDataModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChooseMusicDataModel$fetchExtractAudio$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<C532600Knv>>, Object> {
    public int label;
    public final /* synthetic */ ChooseMusicDataModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicDataModel$fetchExtractAudio$2(ChooseMusicDataModel chooseMusicDataModel, Continuation<? super ChooseMusicDataModel$fetchExtractAudio$2> continuation) {
        super(2, continuation);
        this.this$0 = chooseMusicDataModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicDataModel$fetchExtractAudio$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<C532600Knv>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File[] fileArrListFiles;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            MusicProviderConfig.LIZ.getClass();
            File file = new File((String) MusicProviderConfig.LIZLLL.getValue());
            ChooseMusicDataModel chooseMusicDataModel = this.this$0;
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                if (fileArrListFiles.length > 1) {
                    ArraysKt___ArraysJvmKt.sortWith(fileArrListFiles, new Comparator() { // from class: X.02QS
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(-((File) t2).lastModified()), Long.valueOf(-((File) t3).lastModified()));
                        }
                    });
                }
                for (File file2 : fileArrListFiles) {
                    Intrinsics.checkNotNull(file2);
                    chooseMusicDataModel.getClass();
                    arrayList.add(ChooseMusicDataModel.Yk1(file2));
                }
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
