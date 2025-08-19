package com.ss.android.ugc.aweme.album.utils;

import X.C1748690vUu;
import X.C1879550yty;
import X.C675960QWp;
import X.C676110QXe;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotPreprocessType;
import com.bytedance.creationkit.jni.NPDynamicSlotType;
import com.bytedance.creationkit.jni.NPDynamicSlotUtil;
import com.bytedance.creationkit.jni.NPSlotExtraType;
import com.bytedance.creationkit.jni.NPTemplateInfoContext;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.api.MediaSubType;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.template.TemplateExtensionKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.MaterialConfig;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MediaItemUtilsKt {
    public static final Pair<Integer, Integer> LIZJ(NPDynamicSlotInfo nPDynamicSlotInfo) {
        Intrinsics.checkNotNullParameter(nPDynamicSlotInfo, "<this>");
        if (!Intrinsics.areEqual(nPDynamicSlotInfo.getAlignMode(), "align_video")) {
            String alignMode = nPDynamicSlotInfo.getAlignMode();
            Intrinsics.checkNotNullExpressionValue(alignMode, "getAlignMode(...)");
            if (alignMode.length() != 0) {
                return new Pair<>(null, null);
            }
        }
        return new Pair<>(Integer.valueOf(nPDynamicSlotInfo.getFillWidth()), Integer.valueOf(nPDynamicSlotInfo.getFillHeight()));
    }

    public static final ItemCrop LIZIZ(NPDynamicSlotInfo nPDynamicSlotInfo) {
        ItemCrop itemCrop = new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f);
        NLEStyClip clip = nPDynamicSlotInfo.getClip();
        if (clip != null) {
            Pair pairLIZ = C675960QWp.LIZ(clip.LIZJ().LIZIZ(), clip.LIZJ().LIZJ());
            Pair pairLIZ2 = C675960QWp.LIZ(clip.LIZLLL().LIZIZ(), clip.LIZLLL().LIZJ());
            return new ItemCrop(((Number) pairLIZ.getFirst()).floatValue(), ((Number) pairLIZ.getSecond()).floatValue(), ((Number) pairLIZ2.getFirst()).floatValue(), ((Number) pairLIZ2.getSecond()).floatValue());
        }
        return itemCrop;
    }

    public static final MyMediaModel LIZLLL(IMediaItem iMediaItem) {
        int i;
        String path;
        String strRelease;
        Object obj;
        String strRelease2;
        String str;
        Intrinsics.checkNotNullParameter(iMediaItem, "<this>");
        System.currentTimeMillis();
        MediaModelObjectPool mediaModelObjectPool = MediaModelObjectPool.a;
        MyMediaModel myMediaModelLIZJ = MediaModelObjectPool.LIZJ(iMediaItem.getId());
        myMediaModelLIZJ.setFileLocalUriPath(iMediaItem.getPath());
        myMediaModelLIZJ.setDate(iMediaItem.LIZJ());
        myMediaModelLIZJ.setHeight(iMediaItem.getHeight());
        myMediaModelLIZJ.setWidth(iMediaItem.getWidth());
        myMediaModelLIZJ.setFileSize(iMediaItem.getSize());
        if (iMediaItem.getType() == MediaType.IMAGE) {
            i = 1;
        } else {
            i = 4;
        }
        myMediaModelLIZJ.setType(i);
        myMediaModelLIZJ.setModify(iMediaItem.LIZJ());
        myMediaModelLIZJ.setDateToken(iMediaItem.LIZIZ());
        myMediaModelLIZJ.setDuration(iMediaItem.getDuration());
        myMediaModelLIZJ.setFileName(iMediaItem.getName());
        myMediaModelLIZJ.setMimeType(iMediaItem.getFormat());
        myMediaModelLIZJ.setRotateDegree(iMediaItem.getRotation());
        if (FileAdapterUtils.LJIL()) {
            path = iMediaItem.getRelativePath();
        } else {
            path = iMediaItem.getPath();
        }
        myMediaModelLIZJ.setRelativePath(path);
        String str2 = "";
        if (!MediaModelObjectPool.e) {
            strRelease = "";
        } else {
            if (myMediaModelLIZJ.getType() != 1) {
                obj = MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f1123aa);
            } else {
                obj = MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f1123a8);
            }
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            String str3 = (String) obj;
            if (!Intrinsics.areEqual(str3, MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f1123aa))) {
                strRelease2 = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f1123ae));
                int iRound = Math.round((myMediaModelLIZJ.getDuration() * 1.0f) / 1000);
                int i2 = iRound % 60;
                int i3 = iRound / 60;
                int i4 = i3 / 60;
                int i5 = i3 % 60;
                if (i5 == 0) {
                    Locale locale = Locale.CHINA;
                    Object obj2 = MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f112399);
                    Objects.requireNonNull(obj2);
                    Intrinsics.checkNotNullExpressionValue(obj2, "requireNonNull(...)");
                    str = String.format(locale, (String) obj2, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else if (i4 == 0) {
                    Locale locale2 = Locale.CHINA;
                    Object obj3 = MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f112384);
                    Objects.requireNonNull(obj3);
                    Intrinsics.checkNotNullExpressionValue(obj3, "requireNonNull(...)");
                    str = String.format(locale2, (String) obj3, Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i2)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    Locale locale3 = Locale.CHINA;
                    Object obj4 = MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f112380);
                    Objects.requireNonNull(obj4);
                    Intrinsics.checkNotNullExpressionValue(obj4, "requireNonNull(...)");
                    str = String.format(locale3, (String) obj4, Arrays.copyOf(new Object[]{Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i2)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                sb.append(str);
                strRelease2 = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) MediaModelObjectPool.LIZIZ().get(R.string.__res_0x7f1123a7));
            long date = myMediaModelLIZJ.getDate() * 1000;
            int i6 = C676110QXe.LIZ;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(date);
            sb2.append(new SimpleDateFormat("yyyy年MM月dd日HH时mm分", Locale.CHINA).format(calendar.getTime()));
            String strRelease3 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str3);
            sb3.append(", ");
            sb3.append(strRelease2);
            sb3.append(", ");
            sb3.append(strRelease3);
            strRelease = StringBuilderCache.release(sb3);
        }
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        myMediaModelLIZJ.n = strRelease;
        String folderName = iMediaItem.getFolderName();
        if (folderName != null) {
            str2 = folderName;
        }
        myMediaModelLIZJ.o = str2;
        if (iMediaItem.getSubType() == MediaSubType.LIVE_PHOTO) {
            myMediaModelLIZJ.setSubtype(6);
        }
        System.currentTimeMillis();
        return myMediaModelLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.Collection, java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial>] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.Collection, java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial>] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r34v4, types: [java.lang.Boolean] */
    public static final List<PixelRequireMaterial> LJ(CKGenericTemplateModel cKGenericTemplateModel, boolean z) {
        boolean z2;
        ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromLVExtra;
        ?? EmptyList;
        ?? ValueOf;
        ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary;
        ?? EmptyList2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        String strLIZIZ = C1879550yty.LIZIZ(cKGenericTemplateModel);
        int i = 0;
        if (strLIZIZ.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        List<PixelRequireMaterial> list = null;
        list = null;
        List<PixelRequireMaterial> list2 = null;
        if (!z2) {
            strLIZIZ = null;
        }
        if (strLIZIZ != null) {
            if (z) {
                NPTemplateInfoContext nPTemplateInfoContext = new NPTemplateInfoContext();
                nPTemplateInfoContext.setEnableCloneSlots(true);
                dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getNonRecommendDynamicSlotInfosFromSummary(strLIZIZ, nPTemplateInfoContext, NPSlotExtraType.NLE_SUMMARY);
            } else {
                dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ);
            }
            if (dynamicSlotInfosFromSummary != null) {
                EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dynamicSlotInfosFromSummary, 10));
                Iterator<NPDynamicSlotInfo> it = dynamicSlotInfosFromSummary.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    NPDynamicSlotInfo next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NPDynamicSlotInfo nPDynamicSlotInfo = next;
                    int duration = (int) nPDynamicSlotInfo.getDuration();
                    boolean needPreprocess = nPDynamicSlotInfo.getNeedPreprocess();
                    boolean zContains = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Gameplay);
                    boolean zContains2 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Matting);
                    boolean zContains3 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Rewind);
                    boolean zContains4 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Frozen);
                    String reproductionId = nPDynamicSlotInfo.getReproductionId();
                    String uuid = nPDynamicSlotInfo.getUUID();
                    String mutableSlotId = nPDynamicSlotInfo.getMutableSlotId();
                    Intrinsics.checkNotNull(nPDynamicSlotInfo);
                    AigcSlotParams aigcSlotParamsLIZLLL = TemplateExtensionKt.LIZLLL(nPDynamicSlotInfo, i2);
                    String strLIZJ = TemplateExtensionKt.LIZJ(nPDynamicSlotInfo);
                    boolean zContains5 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T);
                    boolean zContains6 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC);
                    NPDynamicSlotType slotType = nPDynamicSlotInfo.getSlotType();
                    if (slotType != null) {
                        numValueOf = Integer.valueOf(slotType.ordinal());
                    } else {
                        numValueOf = null;
                    }
                    EmptyList2.add(new PixelRequireMaterial(duration, needPreprocess, zContains, zContains2, zContains3, reproductionId, uuid, mutableSlotId, strLIZJ, aigcSlotParamsLIZLLL, zContains4, zContains5, zContains6, new MaterialConfig(numValueOf, Integer.valueOf(nPDynamicSlotInfo.getSlotTypeHint())), false, false, false, LIZJ(nPDynamicSlotInfo).getFirst(), LIZJ(nPDynamicSlotInfo).getSecond(), nPDynamicSlotInfo.getResourceClipStart(), LIZIZ(nPDynamicSlotInfo), null, C1748690vUu.LIZIZ(nPDynamicSlotInfo.getPreAIGCAsyncRequests()), false, new PixelPlasticMob(false, false, false, false, false)));
                    i2 = i3;
                }
            } else {
                EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!EmptyList2.isEmpty()) {
                return EmptyList2;
            }
        }
        String strLIZ = C1879550yty.LIZ(cKGenericTemplateModel);
        if (strLIZ.length() > 0) {
            if (z) {
                NPTemplateInfoContext nPTemplateInfoContext2 = new NPTemplateInfoContext();
                nPTemplateInfoContext2.setEnableCloneSlots(true);
                dynamicSlotInfosFromLVExtra = NPDynamicSlotUtil.getNonRecommendDynamicSlotInfosFromSummary(strLIZ, nPTemplateInfoContext2, NPSlotExtraType.LV_EXTRA);
            } else {
                dynamicSlotInfosFromLVExtra = NPDynamicSlotUtil.getDynamicSlotInfosFromLVExtra(strLIZ);
            }
            if (dynamicSlotInfosFromLVExtra != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dynamicSlotInfosFromLVExtra, 10));
                Iterator<NPDynamicSlotInfo> it2 = dynamicSlotInfosFromLVExtra.iterator();
                while (it2.hasNext()) {
                    NPDynamicSlotInfo next2 = it2.next();
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NPDynamicSlotInfo nPDynamicSlotInfo2 = next2;
                    int duration2 = (int) nPDynamicSlotInfo2.getDuration();
                    boolean needPreprocess2 = nPDynamicSlotInfo2.getNeedPreprocess();
                    boolean zContains7 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Gameplay);
                    boolean zContains8 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Frozen);
                    Intrinsics.checkNotNull(nPDynamicSlotInfo2);
                    AigcSlotParams aigcSlotParamsLIZLLL2 = TemplateExtensionKt.LIZLLL(nPDynamicSlotInfo2, i);
                    String strLIZJ2 = TemplateExtensionKt.LIZJ(nPDynamicSlotInfo2);
                    boolean zContains9 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T);
                    boolean zContains10 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC);
                    NPDynamicSlotType slotType2 = nPDynamicSlotInfo2.getSlotType();
                    if (slotType2 != null) {
                        ValueOf = Integer.valueOf(slotType2.ordinal());
                    } else {
                        ValueOf = list2;
                    }
                    ?? r17 = list2;
                    ?? r18 = list2;
                    ?? r34 = list2;
                    EmptyList.add(new PixelRequireMaterial(duration2, needPreprocess2, zContains7, false, false, r17, r18, nPDynamicSlotInfo2.getMutableSlotId(), strLIZJ2, aigcSlotParamsLIZLLL2, zContains8, zContains9, zContains10, new MaterialConfig(ValueOf, Integer.valueOf(nPDynamicSlotInfo2.getSlotTypeHint())), false, false, false, LIZJ(nPDynamicSlotInfo2).getFirst(), LIZJ(nPDynamicSlotInfo2).getSecond(), nPDynamicSlotInfo2.getResourceClipStart(), LIZIZ(nPDynamicSlotInfo2), r34, C1748690vUu.LIZIZ(nPDynamicSlotInfo2.getPreAIGCAsyncRequests()), false, new PixelPlasticMob(false, false, false, false, false)));
                    i = i4;
                    list2 = r34;
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list = list2;
            if (!EmptyList.isEmpty()) {
                return EmptyList;
            }
        }
        CreativeMonitorExperiment.LJII("pixel_plastic_gson_convert", new ALambdaS900S0100000_16(cKGenericTemplateModel, 217));
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Boolean, com.bytedance.creationkit.jni.NPFollowShootParam> LIZ(com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r13, X.C1879630yu6 r14, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.utils.MediaItemUtilsKt.LIZ(com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial, X.0yu6, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel, boolean):kotlin.Pair");
    }
}
