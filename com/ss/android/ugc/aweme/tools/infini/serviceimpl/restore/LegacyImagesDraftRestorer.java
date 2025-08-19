package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.AbstractC751790TUg;
import X.C0GFS;
import X.C0GJR;
import X.C0GJT;
import X.C0QW5;
import X.C0TMS;
import X.C0UAS;
import X.C1G59;
import X.C2276561Dwx;
import X.C421990GZu;
import X.C431970Gq0;
import X.C751800TUh;
import X.C756160Ted;
import X.C761230Tmo;
import X.C761400Tn5;
import X.C762070ToA;
import X.C762170ToK;
import X.C762410Toi;
import X.C762440Tol;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageFilterInfo;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPublishMobData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.MusicModel;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS13S0410000_18;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LegacyImagesDraftRestorer extends C0GJT {
    public final InfiniComposer LIZIZ;

    @Override // X.C0GJT
    public final void LIZJ(CreationData creationData, DraftRestorerFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.C0GJT
    public final boolean LIZ() {
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyImagesDraftRestorer(C0GJR params) {
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            objCreateFailure = LIZLLL(params.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ser3.res3.leg10", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            RuntimeException runtimeException = new RuntimeException("LegacyImageDraftRestore failed!", thM1869exceptionOrNullimpl);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(runtimeException, "LegacyImageDraftRestore failed!");
            AwemeDraft awemeDraft = params.LIZIZ;
            C751800TUh c751800TUh = new AbstractC751790TUg() { // from class: X.0TUh
                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof C751800TUh);
                }

                public final int hashCode() {
                    return -139706002;
                }

                public final String toString() {
                    return "LegacyImage";
                }
            };
            String message = thM1869exceptionOrNullimpl.getMessage();
            C431970Gq0.LIZ(awemeDraft, message == null ? "convert composer failed!" : message, c751800TUh, new ALambdaS902S0100000_18(thM1869exceptionOrNullimpl, 756));
        }
        this.LIZIZ = (InfiniComposer) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
    }

    @Override // X.C0GJT
    public final void LIZIZ(CreationData creationData) {
        String creationId;
        if (creationData == null || this.LIZIZ == null) {
            return;
        }
        C0GJR c0gjr = this.LIZ;
        Context context = c0gjr.LIZ;
        AwemeDraft awemeDraft = c0gjr.LIZIZ;
        InfiniPublishMobData publishMobData = creationData.getPublishMobData();
        if (publishMobData != null) {
            publishMobData.setUpgradeFromLegacy(true);
        }
        C1G59.LJIILIIL(C0GFS.LIZIZ, "open old image group draft to infini");
        Intent intent = new Intent(context, (Class<?>) InfiniEditActivity.class);
        EditContextModel editContextModel = creationData.getEditContextModel();
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        intent.putExtra("creation_id", creationId);
        intent.putExtra("creation_data", (Parcelable) creationData);
        intent.putExtra("infini_composer", this.LIZIZ);
        this.LIZIZ.setEnterFrom("image_group_old_draft");
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LJIIIIZZ(context, intent, false);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
        Lazy lazy = DraftMonitorLog.LJ;
        String strLJJIII = awemeDraft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        DraftMonitorLog.LJFF(strLJJIII);
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(this.LIZIZ.getFirstFrameStartTime(), 26));
    }

    public final InfiniComposer LIZLLL(final Context context) {
        String templateId;
        final ImageAlbumData imageAlbumDataLJJL = this.LIZ.LIZIZ.LJJL();
        InfiniComposer infiniComposer = new InfiniComposer();
        final Pair pairLIZJ = C2276561Dwx.LIZJ(false);
        List<ImageEditBean> imageAlbumItems = imageAlbumDataLJJL.getImageAlbumItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
        Iterator<T> it = imageAlbumItems.iterator();
        final int i = 0;
        while (true) {
            final boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final ImageEditBean imageEditBean = (ImageEditBean) next;
            ImageTemplateModel imageTemplateInfo = imageEditBean.getImageTemplateInfo();
            if (imageTemplateInfo == null || (templateId = imageTemplateInfo.getTemplateId()) == null || templateId.length() <= 0) {
                z = false;
            }
            arrayList.add(infiniComposer.pack(new Function1<PackComposer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyImagesDraftRestorer$convertOldModelToInfiniComposer$infiniComposer$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PackComposer packComposer) {
                    InfiniPackMode infiniPackMode;
                    float y;
                    ImageAdjustInfo imageAdjustInfo;
                    ImageFilterInfo filterInfo;
                    String filterId;
                    PackComposer pack = packComposer;
                    Intrinsics.checkNotNullParameter(pack, "$this$pack");
                    pack.clip(new ALambdaS13S0410000_18(z, imageEditBean, imageAlbumDataLJJL, this, context, 3));
                    if (pack.getClips().size() == 1) {
                        if (pack.getClips().get(0).getType() == InfiniResourceMode.VIDEO) {
                            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
                        } else {
                            infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
                        }
                    } else {
                        infiniPackMode = InfiniPackMode.MULTI;
                    }
                    pack.setType(infiniPackMode);
                    ArrayList arrayList2 = null;
                    if (!z && (filterInfo = imageEditBean.getFilterInfo()) != null && (filterId = filterInfo.getFilterId()) != null && filterId.length() != 0) {
                        pack.filter(new ALambdaS896S0100000_12(imageEditBean, 1067));
                    }
                    if (!z && (imageAdjustInfo = imageEditBean.getImageAdjustInfo()) != null && !imageAdjustInfo.isInit()) {
                        pack.imageAdjust(new ALambdaS902S0100000_18(imageEditBean, 757));
                    }
                    C762070ToA c762070ToA = C761400Tn5.LIZ;
                    PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("LegacyImagesDraftRestorerProvider.convertOldModelToInfiniComposer", C761230Tmo.LIZ(RenderBuz.DRAFT_COMPAT, RenderOp.RESTORE), new C762170ToK(new Pair(Integer.valueOf(pack.getClips().get(0).getOriginWidth()), Integer.valueOf(pack.getClips().get(0).getOriginHeight())), pairLIZJ, 4), false, 24), new C762440Tol());
                    Pair pair = new Pair(Integer.valueOf(previewRenderInfoLIZ.getCanvasWidthOnSurface()), Integer.valueOf(previewRenderInfoLIZ.getCanvasHeightOnSurface()));
                    LegacyImagesDraftRestorer legacyImagesDraftRestorer = this;
                    int i3 = i;
                    Pair<Integer, Integer> pair2 = pairLIZJ;
                    ImageEditBean imageEditBean2 = imageEditBean;
                    try {
                        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI((MainBusinessContext) CukaieManifest.LJ().fromJson(legacyImagesDraftRestorer.LIZ.LIZIZ.LJJLIIJ(), MainBusinessContext.class), 19, InteractTrackPage.TRACK_PAGE_EDIT);
                        if (listLJIIJJI != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : listLJIIJJI) {
                                Integer num = ((InteractStickerStruct) obj).imageIndex;
                                if (num != null && num.intValue() == i3) {
                                    arrayList3.add(obj);
                                }
                            }
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it2.next();
                                NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStruct);
                                Intrinsics.checkNotNullExpressionValue(normalTrackTimeStampLJ, "getInteractStickerLocation(...)");
                                float x = normalTrackTimeStampLJ.getX() * pair2.getFirst().floatValue();
                                int iIntValue = ((Number) pair.getFirst()).intValue();
                                Integer num2 = 1080;
                                normalTrackTimeStampLJ.setX(x / (iIntValue == 0 ? num2.floatValue() : iIntValue));
                                if (((Number) pair.getSecond()).intValue() > imageEditBean2.getHeight()) {
                                    float y2 = (normalTrackTimeStampLJ.getY() * imageEditBean2.getHeight()) + ((((Number) pair.getSecond()).intValue() - imageEditBean2.getHeight()) / 2);
                                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                                    Integer num3 = 1920;
                                    y = y2 / (iIntValue2 == 0 ? num3.floatValue() : iIntValue2);
                                } else {
                                    y = normalTrackTimeStampLJ.getY();
                                }
                                normalTrackTimeStampLJ.setY(y);
                                interactStickerStruct.setTrackList(CukaieManifest.LJ().toJson(CollectionsKt__CollectionsJVMKt.listOf(normalTrackTimeStampLJ)));
                                arrayList2.add(interactStickerStruct);
                            }
                        }
                        Result.m1866constructorimpl(arrayList2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ser3.res3.LegacyImagesDraftRestorer$convertOldModelToInfiniComposer$infiniComposer$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    try {
                        Result.m1866constructorimpl(pack.stickers(new ALambdaS95S0400000_17(this, (LegacyImagesDraftRestorer) imageEditBean, (ImageEditBean) pairLIZJ, (Pair<Integer, Integer>) pair, (Pair<Integer, Integer>) 14)));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.ser3.res3.LegacyImagesDraftRestorer$convertOldModelToInfiniComposer$infiniComposer$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    return Unit.INSTANCE;
                }
            }));
            i = i2;
        }
        AVMusic aVMusicLJJZ = this.LIZ.LIZIZ.LJJZ();
        MusicModel music = this.LIZ.LIZIZ.LJJIJ().getMusic();
        if (aVMusicLJJZ != null || music != null) {
            try {
                infiniComposer.audio(new ALambdaS241S0300000_18(aVMusicLJJZ, music, this, 113));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ser3.res3.leg10", "convertOldModelToInfiniComposer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        List<ImageEditBean> imageAlbumItems2 = imageAlbumDataLJJL.getImageAlbumItems();
        if (!(imageAlbumItems2 instanceof Collection) || !imageAlbumItems2.isEmpty()) {
            Iterator<T> it2 = imageAlbumItems2.iterator();
            while (it2.hasNext()) {
                if (((ImageEditBean) it2.next()).getHdrInfo().getEnableHDRNet()) {
                    infiniComposer.hdr(AFLambdaS365S0000000_12.get$arr$(883));
                    return infiniComposer;
                }
            }
        }
        return infiniComposer;
    }

    public static void LJ(Context context, Uri uri, C756160Ted c756160Ted) throws Throwable {
        InputStream inputStreamOpenInputStream;
        int i;
        try {
            System.currentTimeMillis();
            C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(3, C421990GZu.LIZ(uri), false);
            System.currentTimeMillis();
            int i2 = c0qw5LIZLLL.LJFF;
            if (i2 != 0 && (i = c0qw5LIZLLL.LJI) != 0) {
                c756160Ted.LIZ = i2;
                c756160Ted.LIZIZ = i;
                c756160Ted.LIZLLL = c0qw5LIZLLL.LJ;
                return;
            }
            InputStream inputStream = null;
            String name = null;
            inputStream = null;
            inputStream = null;
            try {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, options);
                            c756160Ted.LIZ = options.outWidth;
                            c756160Ted.LIZIZ = options.outHeight;
                            if (Build.VERSION.SDK_INT >= 26) {
                                ColorSpace colorSpace = options.outColorSpace;
                                if (colorSpace != null) {
                                    name = colorSpace.getName();
                                }
                                c756160Ted.LJIIZILJ = name;
                            }
                            inputStreamOpenInputStream.close();
                        } catch (Exception e) {
                            e = e;
                            inputStream = inputStreamOpenInputStream;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ser3.res3.leg10", "trpar5imi", "java/lang/Exception", ProfileManager.VERSION);
                            C0UAS c0uas = C0UAS.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("MetaDataUtils tryParserImageInfo return Exception with uri:");
                            sb.append(uri);
                            sb.append(" reason:");
                            sb.append(e);
                            ToolsLogUtil.e(c0uas, new IllegalStateException(StringBuilderCache.release(sb)));
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStreamOpenInputStream.close();
                            throw th;
                        }
                    }
                } finally {
                    th = th;
                    if (inputStreamOpenInputStream == null) {
                    }
                    inputStreamOpenInputStream.close();
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ser3.res3.leg10", "trpar5imi", "java/io/IOException", ProfileManager.VERSION);
            C0UAS c0uas2 = C0UAS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MetaDataUtils tryParserImageInfo return Exception with uri:");
            sb2.append(uri);
            sb2.append(" reason:");
            sb2.append(e3);
            ToolsLogUtil.e(c0uas2, new IllegalStateException(StringBuilderCache.release(sb2)));
        }
    }
}
