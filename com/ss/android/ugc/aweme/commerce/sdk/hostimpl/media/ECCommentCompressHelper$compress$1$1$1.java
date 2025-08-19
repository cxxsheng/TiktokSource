package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import X.C453100Hiz;
import X.C530810Kl2;
import X.C530930KlE;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCompressReadSrcAdjust;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper$compress$1$1$1", f = "ECCommentCompressHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ECCommentCompressHelper$compress$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dstDir;
    public final /* synthetic */ Fragment $fragment;
    public final /* synthetic */ HashMap<String, C530930KlE> $imageInfos;
    public final /* synthetic */ ArrayList<String> $images;
    public final /* synthetic */ int $index;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCommentCompressHelper$compress$1$1$1(ArrayList<String> arrayList, int i, String str, Fragment fragment, HashMap<String, C530930KlE> map, Continuation<? super ECCommentCompressHelper$compress$1$1$1> continuation) {
        super(2, continuation);
        this.$images = arrayList;
        this.$index = i;
        this.$dstDir = str;
        this.$fragment = fragment;
        this.$imageInfos = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECCommentCompressHelper$compress$1$1$1(this.$images, this.$index, this.$dstDir, this.$fragment, this.$imageInfos, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<Boolean, String> pairLIZ;
        C530930KlE c530930KlE;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$images.get(this.$index);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String str2 = str;
            String strLIZ = C453100Hiz.LIZ(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.$dstDir);
            sb.append(File.separator);
            sb.append(this.$index);
            String strRelease = StringBuilderCache.release(sb);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (((Boolean) ECCompressReadSrcAdjust.LIZ.getValue()).booleanValue()) {
                Fragment fragment = this.$fragment;
                ECCommentCompressHelper.ECCommentUploadCompressConfig eCCommentUploadCompressConfig = ECCommentCompressHelper.LIZ;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                try {
                    Pair pairLIZLLL = ECCommentCompressHelper.LIZLLL(fragment.requireContext(), str2);
                    Bitmap bitmap = (Bitmap) pairLIZLLL.getFirst();
                    if (bitmap == null) {
                        pairLIZ = new Pair<>(Boolean.FALSE, pairLIZLLL.getSecond());
                    } else {
                        File fileLIZJ = FileHelper.LIZJ(strRelease, true);
                        if (fileLIZJ == null) {
                            pairLIZ = new Pair<>(Boolean.FALSE, "createFile_fail");
                        } else {
                            pairLIZ = new Pair<>(Boolean.valueOf(bitmap.compress(ECCommentCompressHelper.LJ(), ECCommentCompressHelper.LJFF().getQuality(), new FileOutputStream(fileLIZJ))), "compress_complete");
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.ECCommentCompressHelper", "compressV2", "java/lang/Exception", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                    ALog.e("MediaUtils-compress", e);
                    Boolean bool = Boolean.FALSE;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    pairLIZ = new Pair<>(bool, message);
                }
            } else {
                pairLIZ = ECCommentCompressHelper.LIZ(strLIZ, strRelease);
            }
            if (pairLIZ.getFirst().booleanValue()) {
                c530930KlE = new C530930KlE(C530810Kl2.LIZ(strRelease), C530810Kl2.LIZ(strLIZ), System.currentTimeMillis() - jCurrentTimeMillis, C530810Kl2.LIZJ(str2), strRelease, "", true, true);
            } else {
                String strLIZJ = C530810Kl2.LIZJ(str2);
                Intrinsics.checkNotNull(strLIZ);
                c530930KlE = new C530930KlE(C530810Kl2.LIZ(strLIZ), C530810Kl2.LIZ(strLIZ), System.currentTimeMillis() - jCurrentTimeMillis, strLIZJ, strLIZ, pairLIZ.getSecond(), true, false);
            }
            this.$imageInfos.put(str2, c530930KlE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
