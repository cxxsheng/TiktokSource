package com.ss.android.ugc.aweme.external;

import X.C010D;
import X.C1396410mKi;
import X.C1G59;
import X.C21445318pU;
import X.C2268221DjV;
import X.C530450KkS;
import X.C532680Ko3;
import X.InterfaceC1760420vnp;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity;
import com.ss.android.ugc.aweme.ecommerce.im.record.ECommerceIMRecordActivity;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import com.ss.android.ugc.aweme.services.external.ChooseMediaConfig;
import com.ss.android.ugc.aweme.services.external.IECommerceIMService;
import com.ss.android.ugc.aweme.services.external.ImageUploadOptions;
import com.ss.android.ugc.aweme.services.external.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import java.io.File;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ECommerceIMServiceImpl implements IECommerceIMService {
    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final String getCameraCacheDir(String str) {
        return C2268221DjV.LIZ().LIZ().getFileProvider().LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final String getCameraShootDir(String str) {
        return C2268221DjV.LIZ().LIZ().getFileProvider().LJI(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final double getOriginalImageSizeToMB(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new File(path).length() / 1048576;
    }

    public static String LIZ(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl$uploadImage$1", f = "ECommerceIMServiceImpl.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl$uploadImage$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<JSONObject, Unit> $allCompleteCallback;
        public final /* synthetic */ List<String> $fileList;
        public final /* synthetic */ UploadImageConfig $imageConfig;
        public final /* synthetic */ ImageUploadOptions $imageUploadOptions;
        public final /* synthetic */ Function1<JSONObject, Unit> $singleCompleteCallback;
        public final /* synthetic */ Function1<JSONObject, Unit> $singleFailedCallback;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ ECommerceIMServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<String> list, ECommerceIMServiceImpl eCommerceIMServiceImpl, UploadImageConfig uploadImageConfig, ImageUploadOptions imageUploadOptions, Function1<? super JSONObject, Unit> function1, Function1<? super JSONObject, Unit> function12, Function1<? super JSONObject, Unit> function13, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fileList = list;
            this.this$0 = eCommerceIMServiceImpl;
            this.$imageConfig = uploadImageConfig;
            this.$imageUploadOptions = imageUploadOptions;
            this.$singleCompleteCallback = function1;
            this.$allCompleteCallback = function12;
            this.$singleFailedCallback = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fileList, this.this$0, this.$imageConfig, this.$imageUploadOptions, this.$singleCompleteCallback, this.$allCompleteCallback, this.$singleFailedCallback, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ArrayList arrayList = new ArrayList();
                AtomicInteger atomicInteger = new AtomicInteger(this.$fileList.size());
                List<String> list = this.$fileList;
                ECommerceIMServiceImpl eCommerceIMServiceImpl = this.this$0;
                UploadImageConfig uploadImageConfig = this.$imageConfig;
                ImageUploadOptions imageUploadOptions = this.$imageUploadOptions;
                Function1<JSONObject, Unit> function1 = this.$singleCompleteCallback;
                Function1<JSONObject, Unit> function12 = this.$allCompleteCallback;
                Function1<JSONObject, Unit> function13 = this.$singleFailedCallback;
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ECommerceIMServiceImpl$uploadImage$1$1$1(eCommerceIMServiceImpl, (String) obj2, uploadImageConfig, imageUploadOptions, function1, atomicInteger, function12, function13, null), 2, null));
                    i2 = i3;
                }
                it = arrayList.iterator();
            }
            while (it.hasNext()) {
                Deferred deferred = (Deferred) it.next();
                this.L$0 = it;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public static final void invokeSuspend$decrementCount(AtomicInteger atomicInteger, Function1<? super JSONObject, Unit> function1) {
            if (atomicInteger.decrementAndGet() == 0) {
                function1.invoke(new JSONObject());
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl$uploadImage$2", f = "ECommerceIMServiceImpl.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl$uploadImage$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<JSONObject, Unit> $allCompleteCallback;
        public final /* synthetic */ List<String> $fileList;
        public final /* synthetic */ UploadImageConfig $imageConfig;
        public final /* synthetic */ Function1<JSONObject, Unit> $singleCompleteCallback;
        public final /* synthetic */ Function1<JSONObject, Unit> $singleFailedCallback;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ ECommerceIMServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<String> list, ECommerceIMServiceImpl eCommerceIMServiceImpl, UploadImageConfig uploadImageConfig, Function1<? super JSONObject, Unit> function1, Function1<? super JSONObject, Unit> function12, Function1<? super JSONObject, Unit> function13, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fileList = list;
            this.this$0 = eCommerceIMServiceImpl;
            this.$imageConfig = uploadImageConfig;
            this.$singleCompleteCallback = function1;
            this.$allCompleteCallback = function12;
            this.$singleFailedCallback = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$fileList, this.this$0, this.$imageConfig, this.$singleCompleteCallback, this.$allCompleteCallback, this.$singleFailedCallback, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ArrayList arrayList = new ArrayList();
                AtomicInteger atomicInteger = new AtomicInteger(this.$fileList.size());
                List<String> list = this.$fileList;
                ECommerceIMServiceImpl eCommerceIMServiceImpl = this.this$0;
                UploadImageConfig uploadImageConfig = this.$imageConfig;
                Function1<JSONObject, Unit> function1 = this.$singleCompleteCallback;
                Function1<JSONObject, Unit> function12 = this.$allCompleteCallback;
                Function1<JSONObject, Unit> function13 = this.$singleFailedCallback;
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ECommerceIMServiceImpl$uploadImage$2$1$1(eCommerceIMServiceImpl, (String) obj2, uploadImageConfig, function1, atomicInteger, function12, function13, null), 2, null));
                    i2 = i3;
                }
                it = arrayList.iterator();
            }
            while (it.hasNext()) {
                Deferred deferred = (Deferred) it.next();
                this.L$0 = it;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public static final void invokeSuspend$decrementCount(AtomicInteger atomicInteger, Function1<? super JSONObject, Unit> function1) {
            if (atomicInteger.decrementAndGet() == 0) {
                function1.invoke(new JSONObject());
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl$uploadVideo$2", f = "ECommerceIMServiceImpl.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl$uploadVideo$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes30.dex */
    public static final class C2430882 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $bitrate;
        public final /* synthetic */ Function1<JSONObject, Unit> $failCallback;
        public final /* synthetic */ String $videoPath;
        public final /* synthetic */ BDVideoUploader $videoUploader;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2430882(String str, int i, BDVideoUploader bDVideoUploader, Function1<? super JSONObject, Unit> function1, Continuation<? super C2430882> continuation) {
            super(2, continuation);
            this.$videoPath = str;
            this.$bitrate = i;
            this.$videoUploader = bDVideoUploader;
            this.$failCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ECommerceIMServiceImpl.this.new C2430882(this.$videoPath, this.$bitrate, this.$videoUploader, this.$failCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ECommerceIMServiceImpl eCommerceIMServiceImpl = ECommerceIMServiceImpl.this;
                String str = this.$videoPath;
                int i2 = this.$bitrate;
                this.label = 1;
                eCommerceIMServiceImpl.getClass();
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("ecommerce-im-video");
                FileUtils.ensureDirExists(new File(strLJ));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Md5Utils.hexDigest(str));
                sb.append(".mp4");
                final File file = new File(strLJ, ECommerceIMServiceImpl.LIZ(StringBuilderCache.release(sb)));
                final VEEditor vEEditor = new VEEditor(strLJ);
                int iInit = vEEditor.init(new String[]{str}, null, null, VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
                if (iInit != 0) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("compressVideo: VEEditor init failed[");
                    sb2.append(iInit);
                    sb2.append(']');
                    Pair pair = TuplesKt.to(boolBoxBoolean, StringBuilderCache.release(sb2));
                    Result.m1866constructorimpl(pair);
                    safeContinuation.resumeWith(pair);
                } else {
                    vEEditor.setPageMode(0);
                    VEListener.VEEditorCompileListener vEEditorCompileListener = new VEListener.VEEditorCompileListener() { // from class: X.0Kt4
                        public boolean LIZ;

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileProgress(float f) {
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileDone() {
                            Continuation<Pair<Boolean, String>> continuation = safeContinuation;
                            Pair pair2 = TuplesKt.to(Boolean.TRUE, file.getAbsolutePath());
                            Result.m1866constructorimpl(pair2);
                            continuation.resumeWith(pair2);
                            vEEditor.destroy();
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileError(int i3, int i4, float f, String str2) {
                            if (!this.LIZ) {
                                this.LIZ = true;
                                Continuation<Pair<Boolean, String>> continuation = safeContinuation;
                                Boolean bool = Boolean.FALSE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("VEEditor onCompileError:[");
                                sb3.append(i3);
                                sb3.append(", ");
                                sb3.append(i4);
                                sb3.append(", ");
                                sb3.append(f);
                                sb3.append(", ");
                                sb3.append(str2);
                                sb3.append(']');
                                Pair pair2 = TuplesKt.to(bool, StringBuilderCache.release(sb3));
                                Result.m1866constructorimpl(pair2);
                                continuation.resumeWith(pair2);
                                vEEditor.destroy();
                            }
                        }
                    };
                    VEUtils.VEVideoFileInfo vEVideoFileInfoLIZ = C532680Ko3.LIZ(str);
                    if (vEVideoFileInfoLIZ == null) {
                        Pair pair2 = TuplesKt.to(Boxing.boxBoolean(false), "compressVideo: videoFileInfo is null");
                        Result.m1866constructorimpl(pair2);
                        safeContinuation.resumeWith(pair2);
                    } else {
                        String absolutePath = file.getAbsolutePath();
                        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
                        builder.setBps(i2);
                        builder.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_MP4);
                        builder.setSupportHwEnc(true);
                        builder.setEncodeStandard(VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264);
                        builder.setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_HIGH);
                        builder.setResizeMode(1);
                        builder.setVideoBitrateMode(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR);
                        builder.setVideoRes(vEVideoFileInfoLIZ.width, vEVideoFileInfoLIZ.height);
                        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
                        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
                        vEEditor.compile(absolutePath, null, vEVideoEncodeSettingsBuild, vEEditorCompileListener);
                    }
                }
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Pair pair3 = (Pair) obj;
            if (((Boolean) pair3.getFirst()).booleanValue()) {
                this.$videoUploader.setPathName((String) pair3.getSecond());
                this.$videoUploader.start();
            } else {
                Function1<JSONObject, Unit> function1 = this.$failCallback;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_code", -1);
                jSONObject.put("error_msg", pair3.getSecond());
                function1.invoke(jSONObject);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final void startECommerceIMRecordActivity(Fragment fragment, Activity activity, RecordConfig config, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intent intent = new Intent(activity, (Class<?>) ECommerceIMRecordActivity.class);
        intent.putExtra("key.max.record.duration.seconds", config.getMaxDurationSeconds());
        intent.putExtra("key.save.to.album", config.getSaveToAlbum());
        intent.putExtra("key.shoot.picture.only", config.isShootPictureOnly());
        if (fragment != null) {
            fragment.startActivityForResult(intent, i);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
        }
        activity.overridePendingTransition(R.anim.bottom_in, R.anim.activity_no_anim);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final void startECommerceIMMediaChooseActivity(Fragment fragment, Activity activity, ChooseMediaConfig config, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intent intent = new Intent(activity, (Class<?>) ECommerceIMMediaChooseActivity.class);
        intent.putExtra("key.max.choose.count", config.getMaxChooseCount());
        intent.putExtra("key.max.album.duration.seconds", config.getMaxDurationSeconds());
        intent.putExtra("key.next.button.title", config.getNextButtonTitle());
        intent.putExtra("key.pick.image.only", config.isPickImageOnly());
        if (fragment != null) {
            fragment.startActivityForResult(intent, i);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
        }
        activity.overridePendingTransition(R.anim.bottom_in, R.anim.activity_no_anim);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final Object generateVideoCover(String str, final String str2, final Bitmap.CompressFormat compressFormat, final Bitmap.Config config, Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (VEUtils.getVideoFrames(str, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gks
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                if (C1120920fAN.LIZLLL(75, compressFormat, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(str2))) {
                    Continuation<Boolean> continuation2 = safeContinuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                    return false;
                }
                Continuation<Boolean> continuation3 = safeContinuation;
                Boolean bool2 = Boolean.FALSE;
                Result.m1866constructorimpl(bool2);
                continuation3.resumeWith(bool2);
                return false;
            }
        }) != 0) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            safeContinuation.resumeWith(boolBoxBoolean);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final void startECommerceIMMediaChooseActivity(Fragment fragment, Activity activity, ChooseMediaConfig config, int i, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intent intent = new Intent(activity, (Class<?>) ECommerceIMMediaChooseActivity.class);
        intent.putExtra("key.max.choose.count", config.getMaxChooseCount());
        intent.putExtra("key.max.album.duration.seconds", config.getMaxDurationSeconds());
        intent.putExtra("key.next.button.title", config.getNextButtonTitle());
        intent.putExtra("key.pick.image.only", config.isPickImageOnly());
        intent.putExtra("key.choose.media.monitor.scene", config.getChooseMediaScene());
        intent.putExtra("key.pick.use.upload.original.new.ui", z);
        if (fragment != null) {
            fragment.startActivityForResult(intent, i);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
        }
        activity.overridePendingTransition(R.anim.bottom_in, R.anim.activity_no_anim);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final void uploadVideo(final String videoPath, int i, AuthConfig config, final Function1<? super JSONObject, Unit> completeCallback, final Function1<? super JSONObject, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        final UploadVideoConfig uploadVideoConfig = new UploadVideoConfig();
        STSAuthConfig sTSAuthConfig = new STSAuthConfig();
        sTSAuthConfig.setAccessKeyId(config.getAccessKey());
        sTSAuthConfig.setSecretAccessKey(config.getSecretKey());
        sTSAuthConfig.setSessionToken(config.getToken());
        sTSAuthConfig.setSpaceName(config.getSpaceName());
        uploadVideoConfig.c = sTSAuthConfig;
        uploadVideoConfig.d = config.getDomain();
        UploadAuthKeyConfig uploadAuthKeyConfig = new UploadAuthKeyConfig();
        uploadAuthKeyConfig.a = uploadVideoConfig;
        int i2 = C1396410mKi.LIZ;
        BDVideoUploader bDVideoUploader = new BDVideoUploader();
        UploadVideoConfig uploadVideoConfig2 = uploadAuthKeyConfig.a;
        bDVideoUploader.setTopAccessKey(uploadVideoConfig2.c.getAccessKeyId());
        bDVideoUploader.setTopSecretKey(uploadVideoConfig2.c.getSecretAccessKey());
        bDVideoUploader.setTopSessionToken(uploadVideoConfig2.c.getSessionToken());
        bDVideoUploader.setSpaceName(uploadVideoConfig2.c.getSpaceName());
        bDVideoUploader.setUploadDomain(uploadVideoConfig2.d);
        bDVideoUploader.setAliveMaxFailTime(6);
        bDVideoUploader.setTcpOpenTimeOutMilliSec(5000);
        bDVideoUploader.setResponseTimeOut(ABManager.getInstance().getIntValue(true, "tt_uploader_response_time_out", 31744, 0));
        Intrinsics.checkNotNull(uploadVideoConfig2);
        C21445318pU c21445318pU = new C21445318pU();
        c21445318pU.LIZIZ();
        c21445318pU.LIZ(uploadVideoConfig2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c21445318pU.LIZLLL());
        sb.append(C010D.LIZ());
        bDVideoUploader.setServerParameter(StringBuilderCache.release(sb));
        boolean zIsBOEEnable = C2268221DjV.LIZ().LJLI().isBOEEnable();
        bDVideoUploader.setOpenBoe(zIsBOEEnable);
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BDVideoUploader enableBoe:");
        sb2.append(zIsBOEEnable);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb2));
        bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0Knx
            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final String getStringFromExtern(int i3) {
                return "";
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onLog(int i3, int i4, String str) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onUploadVideoStage(int i3, long j) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final int videoUploadCheckNetState(int i3, int i4) {
                return C532740Ko9.LIZ(uploadVideoConfig, "ECommerceIMServiceImpl");
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onNotify(int i3, long j, BDVideoInfo bDVideoInfo) throws JSONException {
                String str;
                String str2;
                String str3;
                Integer numValueOf;
                int i4;
                Object objValueOf = null;
                if (i3 != 0) {
                    if (i3 == 2) {
                        Function1<JSONObject, Unit> function1 = failCallback;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("error_code", -2);
                        if (bDVideoInfo != null) {
                            objValueOf = bDVideoInfo.mErrorMsg;
                        }
                        jSONObject.put("error_msg", objValueOf);
                        function1.invoke(jSONObject);
                        return;
                    }
                    return;
                }
                VEUtils.VEVideoFileInfo vEVideoFileInfoLIZ = C532680Ko3.LIZ(videoPath);
                Function1<JSONObject, Unit> function12 = completeCallback;
                JSONObject jSONObject2 = new JSONObject();
                if (bDVideoInfo != null) {
                    str = bDVideoInfo.mTosKey;
                } else {
                    str = null;
                }
                jSONObject2.put("tos_key", str);
                if (bDVideoInfo != null) {
                    str2 = bDVideoInfo.mVideoId;
                } else {
                    str2 = null;
                }
                jSONObject2.put("video_id", str2);
                if (bDVideoInfo != null) {
                    str3 = bDVideoInfo.mCoverUri;
                } else {
                    str3 = null;
                }
                jSONObject2.put("cover_uri", str3);
                if (vEVideoFileInfoLIZ != null) {
                    numValueOf = Integer.valueOf(vEVideoFileInfoLIZ.width);
                } else {
                    numValueOf = null;
                }
                jSONObject2.put("video_width", numValueOf);
                if (vEVideoFileInfoLIZ != null) {
                    objValueOf = Integer.valueOf(vEVideoFileInfoLIZ.height);
                }
                jSONObject2.put("video_height", objValueOf);
                if (vEVideoFileInfoLIZ != null) {
                    i4 = vEVideoFileInfoLIZ.duration / 1000;
                } else {
                    i4 = 0;
                }
                jSONObject2.put("duration", i4);
                function12.invoke(jSONObject2);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2430882(videoPath, i, bDVideoUploader, failCallback, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final java.lang.String r16, final com.ss.android.ugc.aweme.shortvideo.UploadImageConfig r17, com.ss.android.ugc.aweme.services.external.ImageUploadOptions r18, final kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> r19, final kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> r20) throws org.json.JSONException, java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl.LIZIZ(java.lang.String, com.ss.android.ugc.aweme.shortvideo.UploadImageConfig, com.ss.android.ugc.aweme.services.external.ImageUploadOptions, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final void uploadImage(List<String> fileList, int i, AuthConfig config, Function1<? super JSONObject, Unit> singleCompleteCallback, Function1<? super JSONObject, Unit> singleFailedCallback, Function1<? super JSONObject, Unit> allCompleteCallback) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(singleCompleteCallback, "singleCompleteCallback");
        Intrinsics.checkNotNullParameter(singleFailedCallback, "singleFailedCallback");
        Intrinsics.checkNotNullParameter(allCompleteCallback, "allCompleteCallback");
        UploadImageConfig uploadImageConfig = new UploadImageConfig();
        STSAuthConfig sTSAuthConfig = new STSAuthConfig();
        sTSAuthConfig.setAccessKeyId(config.getAccessKey());
        sTSAuthConfig.setSecretAccessKey(config.getSecretKey());
        sTSAuthConfig.setSessionToken(config.getToken());
        sTSAuthConfig.setSpaceName(config.getSpaceName());
        uploadImageConfig.j = sTSAuthConfig;
        uploadImageConfig.c = config.getDomain();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass2(fileList, this, uploadImageConfig, singleCompleteCallback, allCompleteCallback, singleFailedCallback, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public final void uploadImage(List<String> fileList, int i, AuthConfig config, ImageUploadOptions imageUploadOptions, Function1<? super JSONObject, Unit> singleCompleteCallback, Function1<? super JSONObject, Unit> singleFailedCallback, Function1<? super JSONObject, Unit> allCompleteCallback) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(imageUploadOptions, "imageUploadOptions");
        Intrinsics.checkNotNullParameter(singleCompleteCallback, "singleCompleteCallback");
        Intrinsics.checkNotNullParameter(singleFailedCallback, "singleFailedCallback");
        Intrinsics.checkNotNullParameter(allCompleteCallback, "allCompleteCallback");
        UploadImageConfig uploadImageConfig = new UploadImageConfig();
        STSAuthConfig sTSAuthConfig = new STSAuthConfig();
        sTSAuthConfig.setAccessKeyId(config.getAccessKey());
        sTSAuthConfig.setSecretAccessKey(config.getSecretKey());
        sTSAuthConfig.setSessionToken(config.getToken());
        sTSAuthConfig.setSpaceName(config.getSpaceName());
        uploadImageConfig.j = sTSAuthConfig;
        uploadImageConfig.c = config.getDomain();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(fileList, this, uploadImageConfig, imageUploadOptions, singleCompleteCallback, allCompleteCallback, singleFailedCallback, null), 2, null);
    }
}
