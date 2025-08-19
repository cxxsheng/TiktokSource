package com.ss.android.ugc.aweme.sticker.types.upload_image;

import X.C0JX1;
import X.C1382910lyw;
import X.C1G59;
import X.C21442218oz;
import X.C2268221DjV;
import X.C418520GMl;
import X.C532740Ko9;
import X.InterfaceC500160Jch;
import X.InterfaceC687550QrG;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class StickerUploadImageProcessorImpl implements IStickerUploadImageProcessor, CoroutineScope {
    public final IEffectController a;
    public final InterfaceC687550QrG b;
    public final ShortVideoContext c;
    public final CoroutineContext d;
    public final Map<String, BDImageInfo> e;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor
    public final void createEffectCachePath(Effect effect) {
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IEffectController effectController;
        if (effect == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(this.c.F, DraftResourceType.ROOT));
        sb.append(effect.getEffectId());
        sb.append("/effect_cache/");
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease != null) {
            File file = new File(strRelease);
            if (!file.exists()) {
                file.mkdirs();
            }
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createEffectCachePath operateGlobalAllowedPaths add path=");
            sb2.append(strRelease);
            C1G59.LJIILJJIL(c418520GMl, "RealTimeDuetSticker", StringBuilderCache.release(sb2));
            InterfaceC687550QrG interfaceC687550QrG = this.b;
            if (interfaceC687550QrG != null && (iCaptureSessionProtoServiceL0 = interfaceC687550QrG.l0()) != null && (effectController = iCaptureSessionProtoServiceL0.getEffectController()) != null) {
                effectController.setRenderCacheString(effect.getUnzipPath(), strRelease);
            }
            VEUtils.setGlobalAllowedPaths(new String[]{strRelease});
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl$uploadImageList$1", f = "StickerUploadImageProcessorImpl.kt", i = {0}, l = {170}, m = "invokeSuspend", n = {"uploadConfig"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl$uploadImageList$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $arg1;
        public final /* synthetic */ String $effectId;
        public final /* synthetic */ List<String> $imageList;
        public final /* synthetic */ long $receivedTime;
        public final /* synthetic */ int $taskId;
        public Object L$0;
        public int label;
        public final /* synthetic */ StickerUploadImageProcessorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl, int i, int i2, String str, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageList = list;
            this.this$0 = stickerUploadImageProcessorImpl;
            this.$arg1 = i;
            this.$taskId = i2;
            this.$effectId = str;
            this.$receivedTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageList, this.this$0, this.$arg1, this.$taskId, this.$effectId, this.$receivedTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Ref.ObjectRef objectRef;
            StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl;
            Object objUpdateKey = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            try {
                if (i != 0) {
                    if (i == 1) {
                        objectRef = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(objUpdateKey);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(objUpdateKey);
                    if (this.$imageList.isEmpty()) {
                        this.this$0.sendUriListToEffect(this.$arg1, this.$taskId, new ArrayList());
                        IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(this.this$0, false, this.$effectId, null, Boxing.boxInt(10003), "RealTimeDuetSticker onMessageReceived path list empty", 4, null);
                        return Unit.INSTANCE;
                    }
                    List<String> list = this.$imageList;
                    StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl2 = this.this$0;
                    int i2 = this.$arg1;
                    int i3 = this.$taskId;
                    String str = this.$effectId;
                    for (String str2 : list) {
                        if (!FileUtils.LIZJ(str2)) {
                            stickerUploadImageProcessorImpl2.sendUriListToEffect(i2, i3, new ArrayList());
                            Integer numBoxInt = Boxing.boxInt(10005);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("RealTimeDuetSticker onMessageReceived file not exsit: ");
                            sb.append(str2);
                            stickerUploadImageProcessorImpl = stickerUploadImageProcessorImpl2;
                            IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl2, false, str, null, numBoxInt, StringBuilderCache.release(sb), 4, null);
                        } else {
                            stickerUploadImageProcessorImpl = stickerUploadImageProcessorImpl2;
                        }
                        stickerUploadImageProcessorImpl2 = stickerUploadImageProcessorImpl;
                    }
                    objectRef = new Ref.ObjectRef();
                    C0JX1 c0jx1RecommendFrameService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService();
                    this.L$0 = objectRef;
                    this.label = 1;
                    objUpdateKey = c0jx1RecommendFrameService.updateKey(this);
                    if (objUpdateKey == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                String str3 = (String) objUpdateKey;
                if (str3 != null && str3.length() != 0) {
                    z = false;
                }
                if (z) {
                    C1382910lyw.LJI(new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 935), AFLambdaS365S0000000_12.get$arr$(695), false);
                } else {
                    objectRef.element = new GsonBuilder().create().fromJson(str3, UploadAuthKeyConfig.class);
                }
                final UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) objectRef.element;
                if (uploadAuthKeyConfig != null) {
                    try {
                        final List<String> list2 = this.$imageList;
                        final StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl3 = this.this$0;
                        final int i4 = this.$arg1;
                        final int i5 = this.$taskId;
                        final String str4 = this.$effectId;
                        final long j = this.$receivedTime;
                        UploadImageConfig frameUploadConfig = uploadAuthKeyConfig.d;
                        Intrinsics.checkNotNullExpressionValue(frameUploadConfig, "frameUploadConfig");
                        UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
                        Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
                        final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(frameUploadConfig, uploadSettingConfig, "RealTimeDuetSticker");
                        bDImageUploaderLJ.setFilePath(list2.size(), (String[]) list2.toArray(new String[0]));
                        bDImageUploaderLJ.setListener(new BDImageUploaderListener() { // from class: com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl$uploadImageList$1$3$1
                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final int imageUploadCheckNetState(int i6, int i7) {
                                return C532740Ko9.LIZIZ("RealTimeDuetSticker");
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onLog(int i6, int i7, String str5) {
                                C1G59.LJIILJJIL(C418520GMl.LIZIZ, "RealTimeDuetSticker", str5);
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onNotify(int i6, long j2, BDImageInfo bDImageInfo) throws JSONException {
                                String str5;
                                String str6;
                                Long lValueOf;
                                Long lValueOf2;
                                Long lValueOf3;
                                String str7 = null;
                                if (i6 != 0) {
                                    if (i6 != 3) {
                                        if (i6 != 101) {
                                            if (i6 != 6) {
                                                if (i6 == 7) {
                                                    C418520GMl c418520GMl = C418520GMl.LIZIZ;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("uploadFail: ");
                                                    if (bDImageInfo != null) {
                                                        lValueOf3 = Long.valueOf(bDImageInfo.mErrorCode);
                                                    } else {
                                                        lValueOf3 = null;
                                                    }
                                                    sb2.append(lValueOf3);
                                                    C1G59.LJIILJJIL(c418520GMl, "RealTimeDuetSticker", StringBuilderCache.release(sb2));
                                                    stickerUploadImageProcessorImpl3.sendUriListToEffect(i4, i5, new ArrayList());
                                                    StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl4 = stickerUploadImageProcessorImpl3;
                                                    String str8 = str4;
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("RealTimeDuetSticker onMessageReceived upload single error: ");
                                                    if (bDImageInfo != null) {
                                                        str7 = bDImageInfo.mErrorMsg;
                                                    }
                                                    sb3.append(str7);
                                                    IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl4, false, str8, null, 10007, StringBuilderCache.release(sb3), 4, null);
                                                    bDImageUploaderLJ.cancelUpload();
                                                    bDImageUploaderLJ.close();
                                                    return;
                                                }
                                                return;
                                            }
                                            StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl5 = stickerUploadImageProcessorImpl3;
                                            int i7 = i4;
                                            int i8 = i5;
                                            ALambdaS588S0200000_12 aLambdaS588S0200000_12 = new ALambdaS588S0200000_12(stickerUploadImageProcessorImpl5, (StickerUploadImageProcessorImpl) list2, (List<String>) 32);
                                            if (bDImageInfo == null) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("MSG_NOTIFY_UPLOAD_SINGLE_COMPLETE");
                                                sb4.append(" and Null info RealTimeDuetSticker");
                                                String strRelease = StringBuilderCache.release(sb4);
                                                stickerUploadImageProcessorImpl5.sendUriListToEffect(i7, i8, new ArrayList());
                                                CreativeMonitorExperiment.LIZLLL(null, 1, strRelease);
                                                return;
                                            }
                                            aLambdaS588S0200000_12.invoke(Integer.valueOf(bDImageInfo.mFileIndex), bDImageInfo);
                                            return;
                                        }
                                        C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("uploadFail: ");
                                        if (bDImageInfo != null) {
                                            lValueOf2 = Long.valueOf(bDImageInfo.mErrorCode);
                                        } else {
                                            lValueOf2 = null;
                                        }
                                        sb5.append(lValueOf2);
                                        C1G59.LJIILJJIL(c418520GMl2, "RealTimeDuetSticker", StringBuilderCache.release(sb5));
                                        stickerUploadImageProcessorImpl3.sendUriListToEffect(i4, i5, new ArrayList());
                                        StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl6 = stickerUploadImageProcessorImpl3;
                                        String str9 = str4;
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("RealTimeDuetSticker onMessageReceived upload error: ");
                                        if (bDImageInfo != null) {
                                            str7 = bDImageInfo.mErrorMsg;
                                        }
                                        sb6.append(str7);
                                        IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl6, false, str9, null, 10007, StringBuilderCache.release(sb6), 4, null);
                                        bDImageUploaderLJ.close();
                                        return;
                                    }
                                    C418520GMl c418520GMl3 = C418520GMl.LIZIZ;
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("uploadFail: ");
                                    if (bDImageInfo != null) {
                                        lValueOf = Long.valueOf(bDImageInfo.mErrorCode);
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb7.append(lValueOf);
                                    C1G59.LJIILJJIL(c418520GMl3, "RealTimeDuetSticker", StringBuilderCache.release(sb7));
                                    stickerUploadImageProcessorImpl3.sendUriListToEffect(i4, i5, new ArrayList());
                                    StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl7 = stickerUploadImageProcessorImpl3;
                                    String str10 = str4;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("RealTimeDuetSticker onMessageReceived upload cancel: ");
                                    if (bDImageInfo != null) {
                                        str7 = bDImageInfo.mErrorMsg;
                                    }
                                    sb8.append(str7);
                                    IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl7, false, str10, null, 10007, StringBuilderCache.release(sb8), 4, null);
                                    bDImageUploaderLJ.close();
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(list2);
                                List<String> list3 = list2;
                                StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl8 = stickerUploadImageProcessorImpl3;
                                int i9 = i4;
                                int i10 = i5;
                                String str11 = str4;
                                int i11 = 0;
                                for (Object obj2 : list3) {
                                    int i12 = i11 + 1;
                                    if (i11 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    String str12 = (String) obj2;
                                    BDImageInfo bDImageInfo2 = (BDImageInfo) ((LinkedHashMap) stickerUploadImageProcessorImpl8.e).get(str12);
                                    if (bDImageInfo2 != null && (str5 = bDImageInfo2.mImageTosKey) != null && str5.length() != 0) {
                                        arrayList.set(i11, str5);
                                        C418520GMl c418520GMl4 = C418520GMl.LIZIZ;
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("current index:");
                                        sb9.append(i11);
                                        sb9.append(", localPath:");
                                        sb9.append(str12);
                                        sb9.append(", set uri:");
                                        if (bDImageInfo != null) {
                                            str6 = bDImageInfo.mImageTosKey;
                                        } else {
                                            str6 = null;
                                        }
                                        sb9.append(str6);
                                        C1G59.LJIILJJIL(c418520GMl4, "RealTimeDuetSticker", StringBuilderCache.release(sb9));
                                        i11 = i12;
                                    } else {
                                        stickerUploadImageProcessorImpl8.sendUriListToEffect(i9, i10, new ArrayList());
                                        IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl8, false, str11, null, 10007, "RealTimeDuetSticker onMessageReceived upload tos key error", 4, null);
                                        return;
                                    }
                                }
                                stickerUploadImageProcessorImpl3.sendUriListToEffect(i4, i5, arrayList);
                                IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl3, true, str4, Long.valueOf(j), null, null, 24, null);
                                bDImageUploaderLJ.close();
                            }
                        });
                        try {
                            bDImageUploaderLJ.start();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.upl19.StickerUploadImageProcessorImpl$uploadImageList$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                            bDImageUploaderLJ.close();
                            stickerUploadImageProcessorImpl3.sendUriListToEffect(i4, i5, new ArrayList());
                            Integer numBoxInt2 = Boxing.boxInt(10004);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("RealTimeDuetSticker onMessageReceived upload start failed: ");
                            sb2.append(e.getMessage());
                            IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl3, false, str4, null, numBoxInt2, StringBuilderCache.release(sb2), 4, null);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.upl19.StickerUploadImageProcessorImpl$uploadImageList$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        this.this$0.sendUriListToEffect(this.$arg1, this.$taskId, new ArrayList());
                        StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl4 = this.this$0;
                        String str5 = this.$effectId;
                        Integer numBoxInt3 = Boxing.boxInt(10004);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("RealTimeDuetSticker onMessageReceived upload init failed: ");
                        sb3.append(e.getMessage());
                        IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl4, false, str5, null, numBoxInt3, StringBuilderCache.release(sb3), 4, null);
                        return Unit.INSTANCE;
                    }
                } else {
                    StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl5 = this.this$0;
                    int i6 = this.$arg1;
                    int i7 = this.$taskId;
                    String str6 = this.$effectId;
                    stickerUploadImageProcessorImpl5.sendUriListToEffect(i6, i7, new ArrayList());
                    IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(stickerUploadImageProcessorImpl5, false, str6, null, Boxing.boxInt(10004), "RealTimeDuetSticker onMessageReceived upload init failed", 4, null);
                }
            } catch (Exception e3) {
                e = e3;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor
    public final void LIZIZ(int i, int i2, String str) {
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StickerUploadImageProcessorImpl$uploadImageZip$1(this, i2, str, i, null), 2, null);
    }

    public StickerUploadImageProcessorImpl(IEffectController effectProcessor, InterfaceC687550QrG cameraApi, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = effectProcessor;
        this.b = cameraApi;
        this.c = shortVideoContext;
        this.d = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.e = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor
    public final void sendUriListToEffect(int i, int i2, List<String> uriList) throws JSONException {
        Intrinsics.checkNotNullParameter(uriList, "uriList");
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = uriList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            JSONObject jSONObjectPut = new JSONObject().put("url", jSONArray);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            this.b.l0().getEffectController().LIZJ(69, i, i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendUriListToEffect: message = 69, arg1 = ");
            sb.append(i);
            sb.append(", url = ");
            sb.append(jSONObjectPut);
            C1G59.LIZLLL(c418520GMl, "RealTimeDuetSticker", StringBuilderCache.release(sb));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.upl19.sti15", "senurilitef", "org/json/JSONException", ProfileManager.VERSION);
            C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendUriListToEffect: exception: ");
            sb2.append(e.getMessage());
            C1G59.LIZLLL(c418520GMl2, "RealTimeDuetSticker", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor
    public final void uploadImageList(int i, int i2, List<String> imageList, String str) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(imageList, this, i, i2, str, System.currentTimeMillis(), null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(int r12, java.lang.String r13, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl.LIZJ(int, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor
    public final void LIZ(final Integer num, Long l, final String str, final String str2, final boolean z) {
        final long jCurrentTimeMillis;
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        CreativeMonitorExperiment.LJII("tools_pitaya_duet_prop_upload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl$mobPitayaDuetEffectUpload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("sticker_id", str3);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                Integer num2 = num;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("error_code", iIntValue);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                creativeMobEvent.appendParam("error_msg", str4);
                return Unit.INSTANCE;
            }
        });
    }
}
