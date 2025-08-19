package com.ss.android.ugc.aweme.album.check;

import X.C0K3V;
import X.C1G59;
import X.C418110GKw;
import X.C501650Jf6;
import X.C501670Jf8;
import X.C515440K3f;
import X.C720260S6z;
import X.InterfaceC501660Jf7;
import Y.ACallableS109S0200000_12;
import Y.ACallableS399S0100000_12;
import android.content.Context;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEConstant$CODEC_ID;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS21S0310000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class LocalVideoLegalChecker implements InterfaceC501660Jf7 {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public final boolean LIZJ;
    public final HashSet<String> LIZLLL;

    @Override // X.InterfaceC501660Jf7
    public final void LIZ() {
    }

    public LocalVideoLegalChecker(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(60));
        this.LIZJ = true;
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("video/mp4");
        hashSet.add("video/quicktime");
        this.LIZLLL = hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
    public final boolean LIZJ(MediaModel mediaModel) {
        T t2;
        boolean z;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkMediaMimeType MediaModel origin ");
        sb.append(mediaModel.getMimeType());
        objectRef.element = StringBuilderCache.release(sb);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String mimeType = mediaModel.getMimeType();
        if (mimeType != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = mimeType.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            t2 = lowerCase;
        } else {
            t2 = "";
        }
        objectRef2.element = t2;
        String mimeType2 = mediaModel.getMimeType();
        boolean z2 = true;
        if (mimeType2 != null && StringsKt__StringsKt.contains$default((CharSequence) mimeType2, (CharSequence) "*", false, 2, (Object) null)) {
            z = true;
        } else {
            z = false;
        }
        if (TextUtils.isEmpty((CharSequence) objectRef2.element) || z) {
            ?? mimeType3 = VEUtils.getMimeType(mediaModel.getFileLocalUriPath());
            Intrinsics.checkNotNullExpressionValue(mimeType3, "getMimeType(...)");
            objectRef2.element = mimeType3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkMediaMimeType VEUtils getMimeType ");
            sb2.append((String) objectRef2.element);
            objectRef.element = StringBuilderCache.release(sb2);
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LocalVideoLegalChecker");
            sb3.append(" checkMediaMimeType VEUtils.getMimeType =");
            sb3.append((String) objectRef2.element);
            C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb3));
            if (z) {
                mediaModel.setMimeType((String) objectRef2.element);
            }
        }
        if (TextUtils.isEmpty((CharSequence) objectRef2.element) || !this.LIZLLL.contains(objectRef2.element)) {
            C418110GKw c418110GKw2 = C418110GKw.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("LocalVideoLegalChecker");
            sb4.append(" ImportVideoTypeError:");
            sb4.append((String) objectRef2.element);
            C1G59.LIZJ(c418110GKw2, StringBuilderCache.release(sb4));
            z2 = false;
        }
        CreativeMonitorExperiment.LJII("album_select_video_media_mime_check", new ALambdaS21S0310000_12(z2, (boolean) mediaModel, (MediaModel) objectRef2, (Ref.ObjectRef<String>) objectRef, (Ref.ObjectRef<String>) 0));
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    @Override // X.InterfaceC501660Jf7
    public final void LIZIZ(final MediaModel mediaModel, final long j, final long j2, boolean z, final HashMap<String, VEUtils.VEVideoFileInfo> map, final Function1<? super C0K3V, Unit> onSuccess, final Function1<? super C0K3V, Unit> onError) {
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        String lowerCase = "";
        if (!z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String fileLocalUriPath = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            String strLIZ = C501650Jf6.LIZ(fileLocalUriPath);
            if (!LIZJ(mediaModel)) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String mimeType = mediaModel.getMimeType();
                if (mimeType != null) {
                    Locale US = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(US, "US");
                    lowerCase = mimeType.toLowerCase(US);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", jCurrentTimeMillis2, strLIZ, -2, lowerCase));
                return;
            }
            if (mediaModel.getDuration() < j) {
                onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, -1, ""));
                return;
            }
            if (j2 != -1 && mediaModel.getDuration() > j2) {
                onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, -6, ""));
                return;
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(mediaModel.getWidth(), mediaModel.getHeight());
            int i = -1;
            if (mediaModel.getWidth() > 0 && mediaModel.getHeight() > 0 && iCoerceAtMost <= 1100) {
                VEConstant$CODEC_ID.AV_CODEC_ID_H264.ordinal();
            } else {
                String fileLocalUriPath2 = mediaModel.getFileLocalUriPath();
                Intrinsics.checkNotNullExpressionValue(fileLocalUriPath2, "getFileLocalUriPath(...)");
                VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ2 = C720260S6z.LIZIZ(fileLocalUriPath2);
                if (vEVideoFileInfoLIZIZ2 != null) {
                    AlbumExtensionKt.LJJ(mediaModel, vEVideoFileInfoLIZIZ2);
                } else {
                    C501670Jf8 c501670Jf8 = new C501670Jf8(this.LIZ);
                    c501670Jf8.LIZIZ = this.LIZJ;
                    c501670Jf8.LIZIZ(mediaModel, j, j2, true, map, onSuccess, onError);
                    return;
                }
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(mediaModel.getWidth(), mediaModel.getHeight());
            if (iCoerceAtMost > 1100 && (iCoerceAtMost > 2160 || iCoerceAtLeast > 4096)) {
                onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, -13, ""));
                return;
            }
            if (((map != null && (vEVideoFileInfoLIZIZ = map.get(mediaModel.getFileLocalUriPath())) != null) || (vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(mediaModel.getFileLocalUriPath())) != null) && vEVideoFileInfoLIZIZ.isSupportImport == 0) {
                onSuccess.invoke(new C0K3V(true, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, 0, "", vEVideoFileInfoLIZIZ));
                return;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (vEVideoFileInfoLIZIZ != null) {
                i = vEVideoFileInfoLIZIZ.isSupportImport;
            }
            onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", jCurrentTimeMillis3, strLIZ, i, "", vEVideoFileInfoLIZIZ));
            return;
        }
        final long jCurrentTimeMillis4 = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String fileLocalUriPath3 = mediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath3, "getFileLocalUriPath(...)");
        objectRef.element = C501650Jf6.LIZ(fileLocalUriPath3);
        if (!LIZJ(mediaModel)) {
            long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis4;
            String str = (String) objectRef.element;
            String mimeType2 = mediaModel.getMimeType();
            if (mimeType2 != null) {
                Locale US2 = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US2, "US");
                lowerCase = mimeType2.toLowerCase(US2);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", jCurrentTimeMillis5, str, -2, lowerCase));
            return;
        }
        if (mediaModel.getDuration() < j) {
            onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis4, (String) objectRef.element, -1, ""));
            return;
        }
        if (j2 != -1 && mediaModel.getDuration() > j2) {
            onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis4, (String) objectRef.element, -6, ""));
            return;
        }
        final Function2<Integer, Integer, Unit> function2 = new Function2<Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.album.check.LocalVideoLegalChecker$isCanImport$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                int iIntValue = num.intValue();
                num2.intValue();
                if (iIntValue != 0) {
                    C501670Jf8 c501670Jf82 = new C501670Jf8(this.this$0.LIZ);
                    c501670Jf82.LIZIZ = this.this$0.LIZJ;
                    c501670Jf82.LIZIZ(mediaModel, j, j2, true, map, onSuccess, onError);
                } else {
                    int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(mediaModel.getWidth(), mediaModel.getHeight());
                    int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(mediaModel.getWidth(), mediaModel.getHeight());
                    if (iCoerceAtMost2 > 1100 && ((iCoerceAtMost2 > 2160 || iCoerceAtLeast2 > 4096) && -13 != 0)) {
                        Function1<C0K3V, Unit> function1 = onError;
                        this.this$0.getClass();
                        function1.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis4, objectRef.element, -13, ""));
                    } else {
                        Task taskCall = Task.call(new ACallableS399S0100000_12(mediaModel, 5), (Executor) this.this$0.LIZIZ.getValue());
                        final Function1<C0K3V, Unit> function12 = onSuccess;
                        final LocalVideoLegalChecker localVideoLegalChecker = this.this$0;
                        final long j3 = jCurrentTimeMillis4;
                        final Ref.ObjectRef<String> objectRef2 = objectRef;
                        final Function1<C0K3V, Unit> function13 = onError;
                        taskCall.continueWith(new Continuation() { // from class: X.0Jdo
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                int i2;
                                VEUtils.VEVideoFileInfo vEVideoFileInfo = (VEUtils.VEVideoFileInfo) task.getResult();
                                if (vEVideoFileInfo != null && vEVideoFileInfo.isSupportImport == 0) {
                                    Function1<C0K3V, Unit> function14 = function12;
                                    localVideoLegalChecker.getClass();
                                    function14.invoke(new C0K3V(true, "LocalVideoLegalChecker", System.currentTimeMillis() - j3, objectRef2.element, 0, "", (VEUtils.VEVideoFileInfo) task.getResult()));
                                } else {
                                    Function1<C0K3V, Unit> function15 = function13;
                                    localVideoLegalChecker.getClass();
                                    long jCurrentTimeMillis6 = System.currentTimeMillis() - j3;
                                    String str2 = objectRef2.element;
                                    VEUtils.VEVideoFileInfo vEVideoFileInfo2 = (VEUtils.VEVideoFileInfo) task.getResult();
                                    if (vEVideoFileInfo2 != null) {
                                        i2 = vEVideoFileInfo2.isSupportImport;
                                    } else {
                                        i2 = -1;
                                    }
                                    function15.invoke(new C0K3V(false, "LocalVideoLegalChecker", jCurrentTimeMillis6, str2, i2, "", (VEUtils.VEVideoFileInfo) task.getResult()));
                                }
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(mediaModel.getWidth(), mediaModel.getHeight());
        if (mediaModel.getWidth() > 0 && mediaModel.getHeight() > 0 && iCoerceAtMost2 <= 1100) {
            function2.invoke(0, Integer.valueOf(VEConstant$CODEC_ID.AV_CODEC_ID_H264.ordinal()));
        } else {
            final Ref.IntRef intRef = new Ref.IntRef();
            Task.call(new ACallableS109S0200000_12(intRef, mediaModel, 2), (Executor) this.LIZIZ.getValue()).continueWith(new Continuation() { // from class: X.02e7
                /* JADX WARN: Multi-variable type inference failed */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Function2<Integer, Integer, Unit> function22 = function2;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    function22.invoke(result, Integer.valueOf(intRef.element));
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
