package com.ss.android.ugc.aweme.wavepublish;

import X.AbstractC753930Tb2;
import X.AbstractC754200TbT;
import X.C0CVT;
import X.C0M8M;
import X.C0R93;
import X.C0RK6;
import X.C0T41;
import X.C0T42;
import X.C0TMS;
import X.C1G59;
import X.C2268221DjV;
import X.C407180Fr7;
import X.C707802in;
import X.C754080TbH;
import X.C754210TbU;
import X.C754220TbV;
import X.C754230TbW;
import X.InterfaceC754260TbZ;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.bduploader.BDImageInfo;
import com.ss.ugc.aweme.ScanInteractionStruct;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class ScanSrcImageUploadTask extends AbstractC753930Tb2 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.String] */
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) throws Throwable {
        boolean z;
        String sourcePath;
        List<CanvasSegment> sourceInfo;
        CanvasSegment canvasSegment;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof UploadAuthKeyConfig) {
                if (next != null) {
                    UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0T41) {
                            if (next2 != null) {
                                VideoPublishEditModel videoPublishEditModel = ((C0T41) next2).LIZ;
                                final List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(videoPublishEditModel.getMainBusinessContext(), 21, InteractTrackPage.TRACK_PAGE_EDIT);
                                if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
                                    final long jCurrentTimeMillis = System.currentTimeMillis();
                                    String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
                                    if (creationId != null && !StringsKt__StringsKt.isBlank(creationId)) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        CreativeMonitorExperiment.LJII("shoot_scan_image_upload", new ScanSrcImageUploadTask$monitorUpload$1(1, System.currentTimeMillis() - jCurrentTimeMillis, 1001));
                                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(1001, new Throwable("no creationId"));
                                        C754080TbH.LIZ("no creationId");
                                        return;
                                    }
                                    CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
                                    if (canvasVideoData == null || (sourceInfo = canvasVideoData.getSourceInfo()) == null || (canvasSegment = sourceInfo.get(0)) == null || (sourcePath = canvasSegment.getSourcePath()) == null) {
                                        sourcePath = "";
                                    }
                                    File file = new File(sourcePath);
                                    if (!file.exists()) {
                                        CreativeMonitorExperiment.LJII("shoot_scan_image_upload", new ScanSrcImageUploadTask$monitorUpload$1(1, System.currentTimeMillis() - jCurrentTimeMillis, 1002));
                                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(1002, new Throwable("no image file"));
                                        C754080TbH.LIZ("no image file");
                                        return;
                                    }
                                    final String absolutePath = file.getAbsolutePath();
                                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    ScanUploadConfig scanUploadConfig = (ScanUploadConfig) SettingsManager.getInstance().getValueSafely("shoot_scan_image_upload_config", ScanUploadConfig.class, C407180Fr7.LIZ);
                                    if (scanUploadConfig != null && scanUploadConfig.getTargetResolution() > 0 && FileAdapterUtils.LJFF(absolutePath) > scanUploadConfig.getSizeLimit() * 1024) {
                                        Bitmap bitmapLIZ = C0M8M.LIZ(scanUploadConfig.getTargetResolution(), scanUploadConfig.getTargetResolution(), absolutePath);
                                        String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("scan_upload");
                                        Intrinsics.checkNotNull(bitmapLIZ);
                                        C707802in.LIZ(bitmapLIZ, strLJ, file.getName());
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(strLJ);
                                        sb.append('/');
                                        sb.append(file.getName());
                                        objectRef.element = StringBuilderCache.release(sb);
                                        if (!bitmapLIZ.isRecycled()) {
                                            bitmapLIZ.recycle();
                                        }
                                        ToolsLogUtil.d(C0RK6.LIZIZ, "upload", "compress end");
                                    }
                                    if (objectRef.element != 0 && new File((String) objectRef.element).exists()) {
                                        absolutePath = (String) objectRef.element;
                                    }
                                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(absolutePath);
                                    UploadImageConfig uploadImageConfig = uploadAuthKeyConfig.c;
                                    Intrinsics.checkNotNullExpressionValue(uploadImageConfig, "getUploadImageConfig(...)");
                                    UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
                                    Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
                                    final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                    new C754230TbW(listListOf, uploadImageConfig, uploadSettingConfig, "ScanSrcImageUploadTask", new InterfaceC754260TbZ() { // from class: com.ss.android.ugc.aweme.wavepublish.ScanSrcImageUploadTask$run$1
                                        @Override // X.InterfaceC754260TbZ
                                        public final void onProgress(int i) {
                                        }

                                        @Override // X.InterfaceC754260TbZ
                                        public final void LIZ(AbstractC754200TbT result) {
                                            Intrinsics.checkNotNullParameter(result, "result");
                                            if (result instanceof C754210TbU) {
                                                BDImageInfo bDImageInfo = ((C754210TbU) result).LIZ.get(absolutePath);
                                                Intrinsics.checkNotNull(bDImageInfo);
                                                String str = bDImageInfo.mImageTosKey;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("upload image success, uri=");
                                                sb2.append(str);
                                                String msg = StringBuilderCache.release(sb2);
                                                Intrinsics.checkNotNullParameter(msg, "msg");
                                                C0RK6 c0rk6 = C0RK6.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("ScanSrcImageUploadTask ");
                                                sb3.append(msg);
                                                C1G59.LIZJ(c0rk6, StringBuilderCache.release(sb3));
                                                Iterator<T> it3 = listLJIIJJI.iterator();
                                                while (it3.hasNext()) {
                                                    ScanInteractionStruct scanInteractionStruct = ((InteractStickerStruct) it3.next()).scanInteraction;
                                                    if (scanInteractionStruct != null) {
                                                        UrlModel urlModel = new UrlModel();
                                                        urlModel.setUri(str);
                                                        scanInteractionStruct.srcImage = urlModel;
                                                    }
                                                }
                                                ScanSrcImageUploadTask scanSrcImageUploadTask = this;
                                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                scanSrcImageUploadTask.getClass();
                                                CreativeMonitorExperiment.LJII("shoot_scan_image_upload", new ScanSrcImageUploadTask$monitorUpload$1(0, jCurrentTimeMillis2, null));
                                                startNodeCallback.LIZIZ(new C0CVT(str), false);
                                            } else if (result instanceof C754220TbV) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("upload image failed, e=");
                                                C754220TbV c754220TbV = (C754220TbV) result;
                                                sb4.append(c754220TbV.LIZ);
                                                C754080TbH.LIZ(StringBuilderCache.release(sb4));
                                                ScanSrcImageUploadTask scanSrcImageUploadTask2 = this;
                                                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                scanSrcImageUploadTask2.getClass();
                                                CreativeMonitorExperiment.LJII("shoot_scan_image_upload", new ScanSrcImageUploadTask$monitorUpload$1(1, jCurrentTimeMillis3, 1003));
                                                startNodeCallback.LIZJ(1003, c754220TbV.LIZ);
                                            } else {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            final Ref.ObjectRef<String> objectRef2 = objectRef;
                                            ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.ScanSrcImageUploadTask$run$1$onFinish$2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    if (objectRef2.element != null && new File(objectRef2.element).exists()) {
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(objectRef2.element));
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }
                                    }).LIZJ();
                                    return;
                                }
                                C0RK6 c0rk6 = C0RK6.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("ScanSrcImageUploadTask ");
                                sb2.append("no scan sticker, jump");
                                C1G59.LIZJ(c0rk6, StringBuilderCache.release(sb2));
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig");
    }
}
