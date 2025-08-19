package com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand;

import X.C1G59;
import X.C425020Gen;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$2", f = "ContentUnderstandingUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ContentUnderstandingUtils$getImageBytesData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<List<C425020Gen>> $imageDatas;
    public final /* synthetic */ List<String> $resultFileList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentUnderstandingUtils$getImageBytesData$2(List<String> list, Ref.ObjectRef<List<C425020Gen>> objectRef, Continuation<? super ContentUnderstandingUtils$getImageBytesData$2> continuation) {
        super(2, continuation);
        this.$resultFileList = list;
        this.$imageDatas = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContentUnderstandingUtils$getImageBytesData$2(this.$resultFileList, this.$imageDatas, continuation);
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
            List<String> list = this.$resultFileList;
            if (list != null) {
                Ref.ObjectRef<List<C425020Gen>> objectRef = this.$imageDatas;
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj2;
                    try {
                        ContentUnderstandingUtils contentUnderstandingUtils = ContentUnderstandingUtils.LIZ;
                        String strLIZ = ContentUnderstandingUtils.LIZ(str);
                        byte[] bytes = FilesKt__FileReadWriteKt.readBytes(CukaieManifest.LIZLLL().getFile(strLIZ));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file_");
                        sb.append(i);
                        final String strRelease = StringBuilderCache.release(sb);
                        final String strEncodeToString = Base64.encodeToString(bytes, 0);
                        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                        objectRef.element.add(new Object(strRelease, strEncodeToString) { // from class: X.0Gen

                            @SerializedName("file_name")
                            public final String LIZ;

                            @SerializedName("file_data")
                            public final String LIZIZ;

                            public final Object[] LIZ() {
                                return new Object[]{this.LIZ, this.LIZIZ};
                            }

                            public final boolean equals(Object obj3) {
                                if (this == obj3) {
                                    return true;
                                }
                                if (obj3 instanceof C425020Gen) {
                                    return CheckNpe.checkEqual(((C425020Gen) obj3).LIZ(), LIZ());
                                }
                                return false;
                            }

                            public final int hashCode() {
                                return Objects.hash(LIZ());
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("ImageData:%s,%s", LIZ());
                            }

                            {
                                Intrinsics.checkNotNullParameter(strRelease, "fileName");
                                Intrinsics.checkNotNullParameter(strEncodeToString, "fileData");
                                this.LIZ = strRelease;
                                this.LIZIZ = strEncodeToString;
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(CukaieManifest.LIZLLL().getFile(strLIZ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec2.contentunderstand.ContentUnderstandingUtils$getImageBytesData$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Base64编码失败 index:");
                        sb2.append(i);
                        C1G59.LJI(featureAnalysis, StringBuilderCache.release(sb2));
                    }
                    i = i2;
                }
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
