package com.ss.android.ugc.aweme.template;

import X.AbstractC677400Qat;
import X.C1879550yty;
import X.C2317371Fga;
import X.C2325508x8;
import X.C677380Qar;
import X.C677390Qas;
import X.C756170Tee;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.EnableReadNleFeatureCache;
import com.ss.android.ugc.aweme.property.EnableVideoTemplateProceedEditOfOneClickFilm;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.LivePhotoInfo;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class ExtensionKt {
    public static final Map<CKGenericTemplateModel, List<String>> LIZ = Collections.synchronizedMap(new WeakHashMap());

    public static final boolean LIZLLL(int i) {
        return i == 61 || i == 62;
    }

    public static final boolean LJII(int i) {
        return i == 56;
    }

    public static final boolean LJIIIIZZ(int i) {
        return i == 49;
    }

    public static final boolean LJIIJ() {
        Lazy lazy = EnableVideoTemplateProceedEditOfOneClickFilm.LIZ;
        return ((Boolean) EnableVideoTemplateProceedEditOfOneClickFilm.LIZ.getValue()).booleanValue();
    }

    public static final boolean LIZIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        if (cKGenericTemplateModel == null || cKGenericTemplateModel.getSub_type() != GenericTemplateSubType.MusicBeat.getType()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r4) {
        /*
            if (r4 == 0) goto L3
            goto L5
        L3:
            r0 = 0
            goto L16
        L5:
            java.lang.String r2 = X.C1879550yty.LIZIZ(r4)     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L3
            java.lang.String r1 = "keyframe"
            r0 = 1
            boolean r0 = kotlin.text.StringsKt.contains(r2, r1, r0)     // Catch: java.lang.Throwable -> L1b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L1b
        L16:
            boolean r0 = X.C759160TjT.LIZLLL(r0)     // Catch: java.lang.Throwable -> L1b
            return r0
        L1b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.tem.ext14"
            java.lang.String r0 = "isKeyFrameTemplate"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L37
            r2 = r1
        L37:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.ExtensionKt.LIZJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r4) {
        /*
            if (r4 == 0) goto L3
            goto L5
        L3:
            r0 = 0
            goto L11
        L5:
            java.util.Map r1 = r4.getBusiness_data()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L3
            java.lang.String r0 = "segment_info"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L1a
        L11:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L1a
            boolean r0 = LJFF(r0)     // Catch: java.lang.Throwable -> L1a
            return r0
        L1a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.tem.ext14"
            java.lang.String r0 = "isMultiPixelTemplate"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L36
            r2 = r1
        L36:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.ExtensionKt.LJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel):boolean");
    }

    public static final boolean LJI(CKGenericTemplateModel cKGenericTemplateModel) {
        List<PixelRequireMaterial> listLJIILL;
        if (cKGenericTemplateModel == null || (listLJIILL = LJIILL(cKGenericTemplateModel)) == null || listLJIILL.isEmpty()) {
            return false;
        }
        Iterator<PixelRequireMaterial> it = listLJIILL.iterator();
        while (it.hasNext()) {
            if (it.next().getPrepare()) {
                return true;
            }
        }
        return false;
    }

    public static final CKGenericTemplateModel LJIILLIIL(PixelPlasticModel pixelPlasticModel) {
        Intrinsics.checkNotNullParameter(pixelPlasticModel, "<this>");
        try {
            String sdkModel = pixelPlasticModel.getSdkModel();
            if (sdkModel == null) {
                sdkModel = "";
            }
            return (CKGenericTemplateModel) C2325508x8.LIZ(sdkModel, CKGenericTemplateModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.ext14", "toSDKModel", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LJII("pixel_plastic_gson_convert", new ALambdaS900S0100000_16(pixelPlasticModel, 929));
            return null;
        }
    }

    public static final boolean LJFF(String str) {
        try {
            if (new JSONArray(new JSONObject(new JSONObject(str).optString("template_summary")).optString("slots")).length() > 1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.ext14", "isMultiSlot", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIJJI(java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial> r5) {
        /*
            r2 = 0
            if (r5 == 0) goto L76
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.TemplateSlotHintMainSwitch.LIZ()
            if (r0 == 0) goto L16
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L4c
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4c
        L16:
            r4 = 0
        L17:
            java.util.Iterator r3 = r5.iterator()
        L1b:
            r2 = 0
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r1 = r3.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r1 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r1
            if (r2 != 0) goto L4a
            boolean r0 = r1.isGamePlay()
            if (r0 != 0) goto L4a
            boolean r0 = r1.isAigc()
            if (r0 == 0) goto L3c
            boolean r0 = r1.getAigci2t()
            if (r0 == 0) goto L4a
        L3c:
            boolean r0 = r1.isFreezeFrame()
            if (r0 != 0) goto L4a
            if (r4 != 0) goto L4a
            boolean r0 = r1.getNotTemplate()
            if (r0 == 0) goto L1b
        L4a:
            r2 = 1
            goto L1c
        L4c:
            java.util.Iterator r3 = r5.iterator()
        L50:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r3.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            com.ss.ugc.aweme.pixelplastic.MaterialConfig r0 = r0.getMaterialConfig()
            if (r0 == 0) goto L50
            java.lang.Integer r2 = r0.getSlotType()
            com.bytedance.creationkit.jni.NPDynamicSlotType r0 = com.bytedance.creationkit.jni.NPDynamicSlotType.Image
            int r1 = r0.ordinal()
            if (r2 == 0) goto L50
            int r0 = r2.intValue()
            if (r0 != r1) goto L50
            r4 = 1
            goto L17
        L76:
            r0 = r2 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.ExtensionKt.LJIIJJI(java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial> LJIILL(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r7) {
        /*
            if (r7 == 0) goto L8
            java.lang.String r6 = r7.getTemplate_id()
            if (r6 != 0) goto La
        L8:
            java.lang.String r6 = ""
        La:
            r5 = 0
            if (r7 == 0) goto Le
            goto L10
        Le:
            r0 = r5
            goto L1c
        L10:
            java.util.Map r1 = r7.getBusiness_data()     // Catch: java.lang.Exception -> L2e
            if (r1 == 0) goto Le
            java.lang.String r0 = "segment_info"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L2e
        L1c:
            java.lang.String r2 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L2e
            if (r7 == 0) goto L2b
            long r0 = r7.getSub_type()     // Catch: java.lang.Exception -> L2e
        L26:
            java.util.List r0 = LJIILJJIL(r0, r2, r6)     // Catch: java.lang.Exception -> L2e
            return r0
        L2b:
            r0 = 0
            goto L26
        L2e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.tem.ext14"
            java.lang.String r0 = "toRequirePixelMaterial"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            kotlin.jvm.internal.ALambdaS67S1000000_16 r1 = new kotlin.jvm.internal.ALambdaS67S1000000_16
            r0 = 32
            r1.<init>(r6, r0)
            java.lang.String r0 = "pixel_plastic_gson_convert"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.ExtensionKt.LJIILL(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel):java.util.List");
    }

    public static final List<String> LIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        Object obj;
        ArrayList arrayList;
        JsonArray asJsonArray;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        Map<CKGenericTemplateModel, List<String>> featureMap = LIZ;
        Intrinsics.checkNotNullExpressionValue(featureMap, "featureMap");
        List<String> listEmptyList = featureMap.get(cKGenericTemplateModel);
        if (listEmptyList == null) {
            Object obj2 = null;
            try {
                JsonElement jsonElement = ((JsonObject) C2317371Fga.LIZIZ.fromJson(C1879550yty.LIZIZ(cKGenericTemplateModel), JsonObject.class)).get("features");
                if (jsonElement != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                    Iterator<JsonElement> it = asJsonArray.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getAsString());
                    }
                } else {
                    arrayList = null;
                }
                Result.m1866constructorimpl(arrayList);
                obj = arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.ext14", "getFeatures", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj2 = obj;
            }
            listEmptyList = (List) obj2;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            featureMap.put(cKGenericTemplateModel, listEmptyList);
        }
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "getOrPut(...)");
        return listEmptyList;
    }

    public static final String LJIIIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        String strLIZIZ;
        boolean z;
        List<String> listLIZ;
        if (((Boolean) EnableReadNleFeatureCache.LIZ.getValue()).booleanValue()) {
            if (cKGenericTemplateModel == null || (listLIZ = LIZ(cKGenericTemplateModel)) == null) {
                return null;
            }
            if (!(!listLIZ.isEmpty())) {
                listLIZ = null;
            }
            if (listLIZ == null) {
                return null;
            }
            return CollectionsKt___CollectionsKt.joinToString$default(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        if (cKGenericTemplateModel != null && (strLIZIZ = C1879550yty.LIZIZ(cKGenericTemplateModel)) != null) {
            if (strLIZIZ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                strLIZIZ = null;
            }
            if (strLIZIZ != null) {
                try {
                    String strOptString = new JSONObject(strLIZIZ).optString("features", "");
                    if (strOptString.length() > 2) {
                        Intrinsics.checkNotNull(strOptString);
                        String strSubstring = strOptString.substring(1, strOptString.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        return CollectionsKt___CollectionsKt.joinToString$default(StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (ExtensionKt$parseFeatures$3$1) new Function1<String, CharSequence>() { // from class: com.ss.android.ugc.aweme.template.ExtensionKt$parseFeatures$3$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                                String it = str;
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trim((CharSequence) it).toString(), "\"", "", false, 4, (Object) null);
                            }
                        }, 30, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.ext14", "parseFeatures", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return null;
    }

    public static final C756170Tee LJIIL(MediaModel mediaModel, PixelRequireMaterial pixelRequireMaterial) {
        int duration;
        AbstractC677400Qat abstractC677400Qat;
        boolean prepare;
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        if (mediaModel.isVideoType()) {
            duration = (int) mediaModel.getDuration();
        } else if (pixelRequireMaterial != null) {
            duration = pixelRequireMaterial.getDuration();
        } else {
            duration = 3000;
        }
        String fileLocalUriPath = mediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        String fileLocalUriPath2 = mediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath2, "getFileLocalUriPath(...)");
        int width = mediaModel.getWidth();
        int height = mediaModel.getHeight();
        if (mediaModel.isVideoType()) {
            abstractC677400Qat = C677390Qas.LIZ;
        } else {
            abstractC677400Qat = C677380Qar.LIZ;
        }
        if (pixelRequireMaterial != null) {
            prepare = pixelRequireMaterial.getPrepare();
        } else {
            prepare = false;
        }
        return new C756170Tee(fileLocalUriPath, fileLocalUriPath2, prepare, width, height, duration, mediaModel.getRotateDegree(), abstractC677400Qat, null, null, 6408);
    }

    public static final MediaItem LJIILIIL(MediaModel mediaModel, PixelRequireMaterial requireMaterial, LivePhotoInfo livePhotoInfo) {
        long duration;
        int width;
        int height;
        String str;
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        Intrinsics.checkNotNullParameter(requireMaterial, "requireMaterial");
        String element = mediaModel.getFileLocalUriPath();
        if (mediaModel.isVideoType()) {
            duration = mediaModel.getDuration();
        } else {
            duration = requireMaterial.getDuration();
        }
        if (livePhotoInfo != null) {
            if (livePhotoInfo.isLiveMode()) {
                element = livePhotoInfo.getLivePhotoVideoPath();
            } else {
                element = livePhotoInfo.getLivePhotoStaticPath();
            }
            duration = livePhotoInfo.getVideoDuration();
        }
        String fileLocalUriPath = mediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        Intrinsics.checkNotNullExpressionValue(element, "element");
        int width2 = mediaModel.getWidth();
        int height2 = mediaModel.getHeight();
        Integer slotWidth = requireMaterial.getSlotWidth();
        if (slotWidth != null) {
            width = slotWidth.intValue();
        } else {
            width = mediaModel.getWidth();
        }
        Integer slotHeight = requireMaterial.getSlotHeight();
        if (slotHeight != null) {
            height = slotHeight.intValue();
        } else {
            height = mediaModel.getHeight();
        }
        long duration2 = requireMaterial.getDuration();
        long sourceStartTime = requireMaterial.getSourceStartTime();
        if (mediaModel.isVideoType() || (livePhotoInfo != null && livePhotoInfo.isLiveMode())) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = UGCMonitor.TYPE_PHOTO;
        }
        ItemCrop crop = requireMaterial.getCrop();
        if (crop == null) {
            crop = new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f);
        }
        return new MediaItem(fileLocalUriPath, "align_video", width2, height2, width, height, duration, duration2, sourceStartTime, 1.0f, crop, str, element, livePhotoInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:2:0x0000, B:4:0x0029, B:6:0x003d, B:8:0x0058, B:9:0x006d, B:11:0x0079, B:12:0x007d, B:14:0x00b2, B:21:0x00c0, B:23:0x00cc, B:37:0x00e7, B:41:0x00f5, B:43:0x010d, B:52:0x0126, B:53:0x0164, B:54:0x0168), top: B:61:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0164 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List LJIILJJIL(long r43, java.lang.String r45, java.lang.String r46) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.ExtensionKt.LJIILJJIL(long, java.lang.String, java.lang.String):java.util.List");
    }
}
